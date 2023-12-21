package itransport.oim.oie.pp;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;

/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Represents an Predefined Plan. Every time an IW activate a PP, OIE will
 * create and PP_Item to wrap the PP and assign a specific thread to execute this PP</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 * Update: Add release control, 13,Sep. 2003
 * Update: For cmd for an equipment that being tagged, do not send it to EMAS, instead,
 * inform IW, 15,Sep. 2003
 */
import itransport.PPCmdStruct;
import itransport.PrdPlanHeaderStruct;
import itransport.PrdPlanStruct;
import itransport.RemoteControl;
import itransport.T_CMD;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Predefined_Plan;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.intf.emas.T3Handling;
import itransport.oim.oie.intf.glide.GlideRemoteControl;
import itransport.oim.oie.ip.IP_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.logging.LogString;
import itransport.utils.run.Runn;
import itransportEA.PPCmdData;
import itransportEA.PredefPlanData;
import itransportEA.RemoteCtrlData;

public class PP_Item implements Runnable {
	private static Logger log = Logger.getLogger(PP_Item.class);
	public static int PLAN_TYPE_EMAS = 0;
	public static int PLAN_TYPE_GLIDE = 1;
	public static int PLAN_TYPE_ST = 2;
	public static int PLAN_TYPE_MIXED = 3;
	public static int PLAN_TYPE_EA = 4;
	public static int PLAN_TYPE_PGS = 5;

	public static String CMD_TYPE_EMAS = "EM";
	public static String CMD_TYPE_GLIDE = "GL";
	public static String CMD_TYPE_ST = "ST";
	public static String CMD_TYPE_IT = "IT";
	public static String CMD_TYPE_DELAY = "DL";
	public static String CMD_TYPE_KPE = "KP";
	public static String CMD_TYPE_MCE = "MC";
	public static String CMD_TYPE_EA = "EA";
	public static String CMD_TYPE_PGS = "PG";

	public static int FIRE_MODE_YES = 1;
	public static int FIRE_MODE_NO = 0;

	public static final String LOG_PREDEFINED_PLAN_ADD = "Create"; // PP_A";
	// //ADD
	// A
	// PREDEFINED
	// PLAN
	public static final String LOG_PREDEFINED_PLAN_UPDATE = "Update"; // PP_U";
	// //UPDATE
	// A
	// PREDEFINED
	// PLAN
	public static final String LOG_PREDEFINED_PLAN_DELETE = "Delete"; // PP_D";
	// //DELETE
	// A
	// PREDEFINED
	// PLAN
	public static final String LOG_PREDEFINED_PLAN_EXECUTE = "Execute"; // PP_E";
	// //EXECUTE
	// A
	// PREDEFINED
	// PLAN
	public static final String LOG_PREDEFINED_PLAN_RELEASE = "Release"; // Release
	// A
	// PREDEFINED
	// PLAN

	private final PrdPlanStruct _data;
	private final UserProfile _user_profile;
	private String _exec_id;
	private boolean _isRelease;

	private final Map<String, Integer> _ackValues = new HashMap<String, Integer>(); // hold all ack values of every cmd

	// in

	// this PP, cmd id the key

	/**
	 * When a cmd of this PP 1) get ack from EMAS, or 2) get return value from
	 * GLIDE, or 3) is a delay cmd and got executed, or 4) not executed for some
	 * reason (eg, non operational) save the ack value into _ackValues
	 * 
	 * @param cmd_id   int
	 * @param ackValue int return true if all cmd got acked, else false
	 */
	public void saveAckValue(int cmd_id, int ackValue) {
		synchronized (_ackValues) {
			String key = String.valueOf(cmd_id);
			_ackValues.put(key, new Integer(ackValue));
		}

		// update ack values into db if all cmd got acked
		if (isAllAcked()) {
			updateAckValuesToDB();
			PP_Executing_Buffer.remove(_user_profile.getIwID(), _exec_id);
		}
	}

	/**
	 * return true if all cmd in this PP got ack values
	 * 
	 * @return boolean
	 */
	private boolean isAllAcked() {
		synchronized (_ackValues) {
			int c = _ackValues.size();
			log.debug("PP_Item.isAllAcked(), Total Cmd=" + _data.PP_CMD_LIST.length + ", Acked Cmd=" + c);
			return c == _data.PP_CMD_LIST.length;
		}
	}

	/**
	 * update ack values to database after all cmd in this PP got ack values
	 */
	private void updateAckValuesToDB() {
		log.debug("PP_Item.updateAckValuesToDB() Start");
		synchronized (_ackValues) {
			for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
				String key = String.valueOf(_data.PP_CMD_LIST[i].CMD_ID);
				Integer ackValue = _ackValues.remove(key);
				if (ackValue != null) {
					_data.PP_CMD_LIST[i].ack = ackValue.intValue();
				} else {
					log.error("PP_Item.updateAckValuesToDB(), PP ID=" + _data.PP_HEADER.PP_ID + ", CMD ID="
							+ _data.PP_CMD_LIST[i].CMD_ID + ", Not Found In Buffer, Ack Value Set As Invalidate");
					_data.PP_CMD_LIST[i].ack = EMAS_RC_Base.ACK_INVALIDE;
				}
			} // for
		}

		try {
			DB_Predefined_Plan.updateDetails(_data.PP_HEADER.PP_ID, _data.PP_CMD_LIST);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PP_Item.updateAckValuesToDB() End");
	}

	public int saveToDB() throws Exception {
		return DB_Predefined_Plan.savePrdPlan(_data);
	}

	public void log(String cmdType) {
		DB_His_Log.logPPCmd(_user_profile, _data, cmdType);
	}

	public int updateDB() throws Exception {
		return DB_Predefined_Plan.updatePrdPlan(_data);
	}

	public int deleteFromDB() throws Exception {
		return DB_Predefined_Plan.deletePrdPlan(_data);
	}

	private boolean isEMASCMD(PPCmdStruct cmd) {
		try {
			String sys_id = cmd.SYS_ID.trim();
			String equip_id = cmd.EQT_SITE_ID.trim();
			String ctrl_type = cmd.CTRL_TYPE.trim();

			return (PP_Item.CMD_TYPE_EMAS.equals(sys_id)) && (equip_id.length() >= 5) && (equip_id.indexOf("_") != -1)
					&& (ctrl_type.length() == 3) && (ctrl_type.startsWith("cd"));
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	private boolean isEACMD(PPCmdStruct cmd) {
		try {
			String sys_id = cmd.SYS_ID.trim();
			String equip_id = cmd.EQT_SITE_ID.trim();

			return (PP_Item.CMD_TYPE_EA.equals(sys_id)) && (equip_id.length() >= 5) && (equip_id.indexOf("_") != -1);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	private boolean isPGSCMD(PPCmdStruct cmd) {
		try {
			String sys_id = cmd.SYS_ID.trim();
			String equip_id = cmd.EQT_SITE_ID.trim();

			return (PP_Item.CMD_TYPE_PGS.equals(sys_id)) && (equip_id.length() >= 5) && (equip_id.indexOf("_") != -1);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	private boolean isTagged(PPCmdStruct cmd) {
		// see if the equipment id in this cmd is tagged
		return TaggingHandling.isTagged(cmd.EQT_SITE_ID);
	}

	private boolean isOperational(PPCmdStruct cmd) {
		// see if the equipment id in this cmd is tagged
		if (cmd.SYS_ID.equals("EA") || (cmd.SYS_ID.equals("PG")))
			return EA_Equip_Status_Buffer.isOperational(cmd.EQT_SITE_ID);
		else
			return RTAttribute_OPE_Buffer.isOperational(cmd.EQT_SITE_ID);
	}

	private boolean isGLIDECMD(PPCmdStruct cmd) {
		return cmd.SYS_ID.equals(PP_Item.CMD_TYPE_GLIDE);
	}

	private boolean isSTCMD(PPCmdStruct cmd) {
		return cmd.SYS_ID.equals(PP_Item.CMD_TYPE_ST);
	}

	private static boolean isDelayCMD(PPCmdStruct cmd) {
		// for pp cmd, now the system id, cmd type all equals "DL"
		if (cmd.CTRL_TYPE.equals(PP_Item.CMD_TYPE_DELAY)) {
			try {
				int seconds = Integer.parseInt(cmd.CMD_PARA);
				if (seconds >= 0) {
					return true;
				} else {
					throw new NumberFormatException("Wrong Parameter Of Delay Cmd, CMD=" + cmd.toString());
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
				return false;
			}
		}
		return false;
	}

	public boolean isEMASOnlyPlan() {
		return _data.PP_HEADER.PP_TYPE == PLAN_TYPE_EMAS;
	}

	public static boolean isEMASOnlyPlan(PrdPlanStruct data) {
		return data.PP_HEADER.PP_TYPE == PLAN_TYPE_EMAS;
	}

	public static boolean isEMASOnlyPlan(PrdPlanHeaderStruct data) {
		return data.PP_TYPE == PLAN_TYPE_EMAS;
	}

	public boolean isEAOnlyPlan() {
		return _data.PP_HEADER.PP_TYPE == PLAN_TYPE_EA;
	}

	public static boolean isEAOnlyPlan(PrdPlanStruct data) {
		return data.PP_HEADER.PP_TYPE == PLAN_TYPE_EA;
	}

	public static boolean isEAOnlyPlan(PrdPlanHeaderStruct data) {
		return data.PP_TYPE == PLAN_TYPE_EA;
	}

	public boolean isPGSOnlyPlan() {
		return _data.PP_HEADER.PP_TYPE == PLAN_TYPE_PGS;
	}

	public static boolean isPGSOnlyPlan(PrdPlanStruct data) {
		return data.PP_HEADER.PP_TYPE == PLAN_TYPE_PGS;
	}

	public static boolean isPGSOnlyPlan(PrdPlanHeaderStruct data) {
		return data.PP_TYPE == PLAN_TYPE_PGS;
	}

	public boolean isSTOnlyPlan() {
		return _data.PP_HEADER.PP_TYPE == PLAN_TYPE_ST;
	}

	public static boolean isSTOnlyPlan(PrdPlanStruct data) {
		return data.PP_HEADER.PP_TYPE == PLAN_TYPE_ST;
	}

	public static boolean isSTOnlyPlan(PrdPlanHeaderStruct data) {
		return data.PP_TYPE == PLAN_TYPE_ST;
	}

	public static boolean isGLIDEOnlyPlan(PrdPlanStruct data) {
		return data.PP_HEADER.PP_TYPE == PLAN_TYPE_GLIDE;
	}

	public static boolean isMixedPlan(PrdPlanStruct data) {
		return data.PP_HEADER.PP_TYPE == PLAN_TYPE_MIXED;
	}

	protected int getPP_Type() {
		return _data.PP_HEADER.PP_TYPE;
	}

	protected PPCmdStruct[] getPP_CMD() {
		return _data.PP_CMD_LIST;
	}

	// translate ONE cmd (used by OIE) to T_CMD (used by EMAS)
	private T_CMD getT_CMD(int i) {
		short delay = 0;
		if (isDelayCMD(_data.PP_CMD_LIST[i])) {
			try {
				delay = (short) Integer.parseInt(_data.PP_CMD_LIST[i].CMD_PARA);
				// for delay cmd, this is number of seconds
			} catch (Exception e) {
				ErrorHandling.MiscError("Delay Command With Wrong Parameter, Default Value (0) Will Be Used.", e);
				delay = 0;
			}
			return new T_CMD(_data.PP_HEADER.EXTERNAL_ID, "", "", "", delay, (short) 0);
			// this external id will be 0 at first time
		} else {
			return new T_CMD(_data.PP_HEADER.EXTERNAL_ID, _data.PP_CMD_LIST[i].EQT_SITE_ID,
					_data.PP_CMD_LIST[i].CTRL_TYPE, _data.PP_CMD_LIST[i].CMD_PARA,
					// this external id will be 0 at first time
					(short) 0, _data.PP_CMD_LIST[i].CONFIRM); // delay,
		}
	}

	protected T_CMD[] getT_CMDs() {
		// translate PPCmdStruct to T_CMD for passing to EMAS interface2
		int len = _data.PP_CMD_LIST.length;
		T_CMD[] cmds = new T_CMD[len];
		for (int i = 0; i < len; i++) {
			cmds[i] = getT_CMD(i);
		}
		return cmds;
	}

	// version 6.19
	public int savePlanToEMAS(UserProfile userProfile) {
		// send to emas via EMAS interface2 and get the return value as
		// EXTERNAL_ID
		// and save it to db
		int fireMode;
		if (_data.PP_HEADER.FIRE_MODE == 1) {
			fireMode = PP_Item.FIRE_MODE_YES;
		} else {
			fireMode = PP_Item.FIRE_MODE_NO;

		}
		int ret = CorbaClientEMAS2.OE_InsertScenario(fireMode, _data.PP_HEADER.DEACTIVATION, _data.PP_HEADER.INHIBITION,
				_data.PP_HEADER.PP, getT_CMDs());
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_InsertScenario", LogString.toString(_data));
		} else {
			// update ID as returned by EMAS
			setExtID(ret);
			try {
				// and save to database
				DB_Predefined_Plan.updateExternalID(_data, ret);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}

		return ret;
	}

	// version 6.19
	public int savePlanToST(UserProfile userProfile) {
		// send to ST via ST interface and get the return value as EXTERNAL_ID
		// and
		// save it to db
		int fireMode;
		if (_data.PP_HEADER.FIRE_MODE == 1) {
			fireMode = PP_Item.FIRE_MODE_YES;
		} else {
			fireMode = PP_Item.FIRE_MODE_NO;

		}
		int ret = CorbaClientST.OS_PP_Insert(fireMode, _data.PP_HEADER.DEACTIVATION, _data.PP_HEADER.INHIBITION,
				_data.PP_HEADER.PP, getT_CMDs());
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.ST_DBSync_Error(userProfile, "OE_InsertScenario", LogString.toString(_data));
			ret = GlobalVars.RETURN_FAILED;
		} else {
			// update ID as returned by ST
			setExtID(ret);
			try {
				// and save to database
				DB_Predefined_Plan.updateExternalID(_data, ret);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}

		return ret;

	}

	public int savePlanToEA(UserProfile userProfile) {
		// send to EA via EA interface and get the return value as EXTERNAL_ID
		// and
		// save it to db
		log.debug("PP_Item.savePlanToEA() starts");
		PredefPlanData plan;
		try {
			plan = ConvertToEAPredefPlanStruct(_data);
		} catch (Exception e1) {
			log.warn(e1);

			return GlobalVars.RETURN_FAILED;
		}

		IntHolder eaPlanID = new IntHolder();
		int ret = CorbaClientEA.OI_EA_PP_Insert(plan, eaPlanID);
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EA_DBSync_Error(userProfile, "OE_InsertScenario", LogString.toString(_data));
			ret = GlobalVars.RETURN_FAILED;
		} else {
			// update ID as returned by EA

			setExtID(eaPlanID.value);
			log.debug("PP_Item.savePlanToEA() ends, ret = " + eaPlanID.value);
			ret = eaPlanID.value;
			try {
				// and save to database
				DB_Predefined_Plan.updateExternalID(_data, eaPlanID.value);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}

		log.debug("PP_Item.savePlanToEA() ends, ret = " + ret);
		return ret;
	}

	private PredefPlanData ConvertToEAPredefPlanStruct(PrdPlanStruct data) throws Exception {
		log.debug("PP_Item.ConvertToEAPredefPlanStruct cmdList.size =" + data.PP_CMD_LIST.length);

		PPCmdData[] cmdList = new PPCmdData[data.PP_CMD_LIST.length];

		short v_pp_type = -1;
		short pp_type_mixed = PPHandling.PP_TYPE_MIXED;
		short pp_type_ea = PPHandling.PP_TYPE_EA;
		short pp_type_pgs = PPHandling.PP_TYPE_PGS;

		int ea_count = 0;
		int pgs_count = 0;

		for (int i = 0; i < cmdList.length; ++i) {
			cmdList[i] = new PPCmdData();
			log.debug("PP_Item.ConvertToEAPredefPlanStruct cmdList. data=" + data.PP_CMD_LIST[i].toString());
			cmdList[i].cmdID = data.PP_CMD_LIST[i].CMD_ID;
			cmdList[i].sysID = data.PP_CMD_LIST[i].SYS_ID;
			RemoteCtrlData ctrlDetail = new RemoteCtrlData();
			ctrlDetail.equipID = data.PP_CMD_LIST[i].EQT_SITE_ID;
			ctrlDetail.cmdCode = data.PP_CMD_LIST[i].CTRL_TYPE;
			ctrlDetail.equipType = GlobalVars.getClassID_EA(data.PP_CMD_LIST[i].EQT_SITE_ID);

			ctrlDetail.cmdvalue = GlobalVars.createCorbaAny();

			if (data.PP_CMD_LIST[i].SYS_ID.equals("EA")) {
				cmdList[i].sysID = GlobalVars.ITS_EA;
				changeToEAFormat(data.PP_CMD_LIST[i].CMD_PARA, ctrlDetail);
				ea_count++;
			} else if (data.PP_CMD_LIST[i].SYS_ID.equals("PG")) {
				cmdList[i].sysID = GlobalVars.ITS_PGS;
				changeToPGSFormat(data.PP_CMD_LIST[i].CMD_PARA, ctrlDetail);
				pgs_count++;
			} else {
				log.debug("PP_Item.ConvertToEAPredefPlanStruct Not a EA or PGS plan");
			}

			cmdList[i].ctrl = ctrlDetail;
		}

		if (ea_count > 0 && pgs_count > 0)
			v_pp_type = pp_type_mixed;
		else if (ea_count > 0)
			v_pp_type = pp_type_ea;
		else if (pgs_count > 0)
			v_pp_type = pp_type_pgs;
		else
			v_pp_type = pp_type_ea;

		log.debug("PP_Item.ConvertToEAPredefPlanStruct, ea_count=" + ea_count + ", pgs_count=" + pgs_count
				+ ", pp_type=" + v_pp_type);

		PredefPlanData plan = new PredefPlanData(data.PP_HEADER.PP_ID, data.PP_HEADER.PP, v_pp_type,
				data.PP_HEADER.EXTERNAL_ID, data.PP_HEADER.INHIBITION, data.PP_HEADER.FIRE_MODE,
				data.PP_HEADER.DEACTIVATION, cmdList);
		return plan;
	}

	public void updatePlanEMAS(UserProfile userProfile) {
		// update plan via EMAS interface2
		int ret = CorbaClientEMAS2.OE_UpdateScenario(_data.PP_HEADER.EXTERNAL_ID, _data.PP_HEADER.FIRE_MODE,
				_data.PP_HEADER.DEACTIVATION, _data.PP_HEADER.INHIBITION, _data.PP_HEADER.PP, getT_CMDs());
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_UpdateScenario", LogString.toString(_data));
		}
	}

	public void updatePlanEA(UserProfile userProfile) {
		log.debug("PP_Item.updatePlanEA() Starts");
		PredefPlanData plan = new PredefPlanData();
		try {
			plan = ConvertToEAPredefPlanStruct(_data);
		} catch (Exception e1) {
			log.error(e1);
			ErrorHandling.EA_DBSync_Error(userProfile, "OE_UpdateScenario", LogString.toString(_data));
			return;
		}
		// update plan via EA interface
		int ret = CorbaClientEA.OI_EA_PP_Update(plan);
		log.debug("PP_Item.updatePlanEA() Ends");
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EA_DBSync_Error(userProfile, "OE_UpdateScenario", LogString.toString(_data));
		}
	}

	public void updatePlanST(UserProfile userProfile) {
		// update plan via ST interface
		int ret = CorbaClientST.OS_PP_Update(_data.PP_HEADER.EXTERNAL_ID, _data.PP_HEADER.FIRE_MODE,
				_data.PP_HEADER.DEACTIVATION, _data.PP_HEADER.INHIBITION, _data.PP_HEADER.PP, getT_CMDs());
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.ST_DBSync_Error(userProfile, "OS_PP_Update", LogString.toString(_data));
		}
	}

	public void deletePlanFromEMAS(UserProfile userProfile) {
		// delete plan via EMAS interface2
		int ret = CorbaClientEMAS2.OE_DeleteScenario(_data.PP_HEADER.EXTERNAL_ID);
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_DeleteScenario", LogString.toString(_data));
		}
	}

	public void deletePlanFromEA(UserProfile userProfile) {
		// delete plan via EMAS interface2
		int ret = CorbaClientEA.OI_EA_PP_Delete(_data.PP_HEADER.EXTERNAL_ID);
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_DeleteScenario", LogString.toString(_data));
		}
	}

	public void deletePlanFromST(UserProfile userProfile) {
		// delete plan via ST interface
		int ret = CorbaClientST.OS_PP_Delete(_data.PP_HEADER.EXTERNAL_ID);
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.ST_DBSync_Error(userProfile, "OS_PP_Delete", LogString.toString(_data));
		}
	}

	private void setExtID(int ext_id) {
		// when get return value from EMAS interface2, set external id
		_data.PP_HEADER.EXTERNAL_ID = ext_id;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	// start the thread to execute this predefine plan
	public void exec(String exec_id) {
		_exec_id = exec_id;
		Runn.run(this);
	}

	@Override
	public void run() {
		try {
			// begin to exec a Predefined plan.
			log.debug("Execute Predefined Plan Begins, Plan ID=" + _data.PP_HEADER.PP_ID + ",Exec ID=" + _exec_id);
			if (_isRelease) {
				runForRelease(); // execute a release PP
			} else {
				runNormal(); // excute a normal PP
			}
		} catch (Exception e) {
			log.error("Error:", e);
		}
	}

	/**
	 * For PP activate
	 */
	public void runNormal() {
		if (PP_Item.isEMASOnlyPlan(_data)) {
			// translate the Predefined plan to EMAS remote control
			execPlanForEMAS();
		} else if (PP_Item.isEAOnlyPlan(_data)) {
			// translate the Predefined plan to EA remote control
			execPlanForEA();
		} else if (PP_Item.isPGSOnlyPlan(_data)) {
			// translate the Predefined plan to EA remote control
			execPlanForPGS();
		} else if (PP_Item.isGLIDEOnlyPlan(_data)) {
			// translate the predefined plan to GLIDE remote control
			execPlanForGLIDE();
		} else if (PP_Item.isMixedPlan(_data)) {
			// mixed with EMAS and GLIDE remote control
			execPlanMixed();
		} else if (PP_Item.isSTOnlyPlan(_data)) {
			// translate the predefined plan to ST remote control
			execPlanForST();
		} else {
			log.debug("Invalid PP Type=" + _data.PP_HEADER.PP_TYPE);
		}
		log.debug("execute predefined plan ends");
	}

	private void execPlanForPGS() {
		// TODO Auto-generated method
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execPlanForPGS(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
			// check cmd to see if it is valide
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isPGSCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToPGS(_data.PP_CMD_LIST[i]);
			} // isEMASCMD
			else {
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		}
	}

	/**
	 * For PP release
	 */
	public void runForRelease() {
		if (PP_Item.isEMASOnlyPlan(_data)) {
			// translate the Predefined plan to EMAS remote control
			execReleasePlanForEMAS();
		} else if (PP_Item.isSTOnlyPlan(_data)) {
			// translate the Predefined plan to ST remote control
			execReleasePlanForST();
		} else if (PP_Item.isGLIDEOnlyPlan(_data)) {
			// for release, only EMAS cmd and delay cmd will be executed, so
			// GLIDE
			// only PP will be ignored
			log.debug("Warnning, There is no Release Plan for GLIDE");
		} else {
			// mixed with EMAS and GLIDE remote control
			execReleasePlanMixed();
		}
		log.debug("execute predefined plan ends");
	}

	// if a plan (its cmd list) contains cmd only for EMAS
	private void execPlanForEMAS() {
		// in platform mode, execute the cmd one by one.
		// in fallback mode, a scenario will be launched (in
		// PredefinedPlanHandling)
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execPlanForEMAS(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
			// check cmd to see if it is valide
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isEMASCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToEMAS(_data.PP_CMD_LIST[i]);
			} // isEMASCMD
			else {
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		}
	}

	private void execPlanForEA() {
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execPlanForEA(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
			// check cmd to see if it is valide
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isEACMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToEA(_data.PP_CMD_LIST[i]);
			} // isEMASCMD
			else if (isPGSCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToEA(_data.PP_CMD_LIST[i]);
			} // isEMASCMD
			else {
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		}

	}

	// if a plan (its cmd list) contains cmd only for EMAS
	private void execReleasePlanForEMAS() {
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execReleasePlanForEMAS(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID="
					+ _data.PP_CMD_LIST[i].CMD_ID);
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isEMASReleaseCMD(_data.PP_CMD_LIST[i])) { // this is a
				// normal
				// EMAS remote
				// control command
				// see if it is valid release cmd, , for release PP, send it via
				// emas
				// default remote control
				sendDefaultCmdToEMAS(_data.PP_CMD_LIST[i]);
			} else { // this shouldn't happen
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		} // for
	}

	// if a plan (its cmd list) contains cmd only for ST
	private void execReleasePlanForST() {
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execReleasePlanForST(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID="
					+ _data.PP_CMD_LIST[i].CMD_ID);
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isSTReleaseCMD(_data.PP_CMD_LIST[i])) { // this is a
				// normal ST
				// remote control
				// command
				// see if it is valid release cmd, , for release PP, send it via
				// emas
				// default remote control
				sendDefaultCmdToST(_data.PP_CMD_LIST[i]);
			} else { // this shouldn't happen
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		} // for

	}

	private boolean isEMASReleaseCMD(PPCmdStruct cmd) {
		if (isEMASCMD(cmd)) {
			// release cmd only for delay cmd or class id ==lus, tid
			// (==vms),ted,tmd,ttd
			String class_id = GlobalVars.getClassID(cmd.EQT_SITE_ID);
			return class_id.equals("lus") || class_id.equals("vms") || class_id.equals("ted") || class_id.equals("tmd")
					|| class_id.equals("asi") || class_id.equals("ttd") || class_id.equals("ttp")
					|| class_id.equals("tep") || class_id.equals("tip") || class_id.equals("tsp")
					|| class_id.equals("tic");
		} else {
			return false;
		}
	}

	private boolean isSTReleaseCMD(PPCmdStruct cmd) {
		if (isSTCMD(cmd)) {
			// release cmd only for delay cmd or class id
			String class_id = GlobalVars.getClassID_ST(cmd.EQT_SITE_ID);
			return class_id.equalsIgnoreCase("DLY") || class_id.equalsIgnoreCase("LUS")
					|| class_id.equalsIgnoreCase("TMD") || class_id.equalsIgnoreCase("AVMS")
					|| class_id.equalsIgnoreCase("NTLS") || class_id.equalsIgnoreCase("NES")
					|| class_id.equalsIgnoreCase("EVMS");
		} else {
			return false;
		}
	}

	// When a plan (its cmd list) only contains cmd for GLIDE
	private void execPlanForGLIDE() {
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug(
					"execPlanForGLIDE(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isGLIDECMD(_data.PP_CMD_LIST[i])) {
				// this is a normal GLIDE remote control command
				int ret = sendCmdToGLIDE(_data.PP_CMD_LIST[i]);
				// inform IW immediatly of the return value
				log.debug("PP_Item.execPlanForGLIDE(), call replyAckToIW() to inform IW");
				replyAckToIW(_data.PP_CMD_LIST[i], ret);
			} else { // this shouldn't happen
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		} // for
	}

	// When a plan (its cmd list) contains both cmd for EMAS and GLIDE, use this
	// function
	private void execPlanMixed() {
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execPlanMixed(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isEMASCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToEMAS(_data.PP_CMD_LIST[i]);
			} else if (isEACMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToEA(_data.PP_CMD_LIST[i]);
			} else if (isPGSCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas remote
				// control
				sendCmdToPGS(_data.PP_CMD_LIST[i]);
			} else if (isGLIDECMD(_data.PP_CMD_LIST[i])) {
				int ret = sendCmdToGLIDE(_data.PP_CMD_LIST[i]);
				log.debug("PP_Item.execPlanMixed(), Call replyAckToIW() to inform IW");
				replyAckToIW(_data.PP_CMD_LIST[i], ret);
			} else { // this shouldn't happen
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		} // for
	}

	private int sendCmdToPGS(PPCmdStruct cmd) {
		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToPGS(), pp id="
				+ _data.PP_HEADER.PP_ID + ", cmd=" + cmd.toString());

		if (isTagged(cmd)) { // if this cmd trying to control a tagged equipment
			log.debug("PP_Item.sendCmdToPGS(), Equipment is Tagged, Do Not Send, pp id=" + _data.PP_HEADER.PP_ID
					+ "CMD ID=" + cmd.CMD_ID);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		if (!isOperational(cmd)) { // a non-operational equipment
			log.debug("PP_Item.sendCmdToEA(), Equipment is Non-Operational, Do Not Send, pp id=" + _data.PP_HEADER.PP_ID
					+ "CMD ID=" + cmd.CMD_ID);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		}

		// 1 contruct a unique id, which will be the key of
		// Predefined_Plan_Buffer
		// and the cmd id to send to ea
		String iw_id = _user_profile.getIwID();

		// 2 save the command into buffer for time-out checking and ack
		// receiving
		// from EA
		PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id, iw_id, cmd);
		PPHandling.addIntoPPCmdBuffer(info.getID(), info);

		// 3 Convert the command to EA corba struct
		itransportEA.RemoteCtrlData ctrlDetail = new itransportEA.RemoteCtrlData();
		ctrlDetail.equipID = cmd.EQT_SITE_ID;
		ctrlDetail.cmdCode = cmd.CTRL_TYPE;
		ctrlDetail.equipType = GlobalVars.getClassID_EA(cmd.EQT_SITE_ID);
		ctrlDetail.cmdvalue = GlobalVars.createCorbaAny();
		try {
			changeToPGSFormat(cmd.CMD_PARA, ctrlDetail);
		} catch (Exception e) {
			log.error(e);
			return GlobalVars.RETURN_FAILED;
		}

		// 4 call EA remote control
		int ret = CorbaClientEA.OI_EA_RemoteControl(GlobalVars.ITS_PGS, _exec_id, info.getID(), ctrlDetail);

		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToPGS() ends");
		return ret;
	}

	private void changeToPGSFormat(String cmd, RemoteCtrlData ctrlDetail) throws Exception {
		log.debug("PP_Item.changeToPGSFormat() Start; cmd str = " + cmd);
		if (ctrlDetail.cmdCode.equals("DISP_TXT_MSG")) {

			itransportEA.PGSMsgPageData data = EAVMSMsgHandling.convertCmdToPGSMsg(cmd);
			itransportEA.PGSMsgPageDataHelper.insert(ctrlDetail.cmdvalue, data);

		} else if (ctrlDetail.cmdCode.equals("SET_DIM_LVL")) {
			String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()));
			if (strList.length != 2) {
				throw new Exception("IP cmd format is invalid: " + cmd);
			} else {
				itransportEA.DimLvl data = new itransportEA.DimLvl();
				data.dimMode = Byte.valueOf(strList[0]);
				data.dimLevel = Short.valueOf(strList[1]);

				itransportEA.DimLvlHelper.insert(ctrlDetail.cmdvalue, data);
			}
		}

		log.debug("PP_Item.changeToPGSFormat() End");
	}

	// When a plan (its cmd list) contains both cmd for EMAS and GLIDE, use this
	// function
	private void execReleasePlanMixed() {
		for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
			log.debug("execReleasePlanMixed(), plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID="
					+ _data.PP_CMD_LIST[i].CMD_ID);
			if (isDelayCMD(_data.PP_CMD_LIST[i])) {
				// if this is a delay command
				delay(_data.PP_CMD_LIST[i]);
			} else if (isEMASReleaseCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal EMAS remote control command, send it via
				// emas
				// default remote control
				sendDefaultCmdToEMAS(_data.PP_CMD_LIST[i]);
			} else if (isSTReleaseCMD(_data.PP_CMD_LIST[i])) {
				// this is a normal ST remote control command, send it via emas
				// default
				// remote control
				sendDefaultCmdToST(_data.PP_CMD_LIST[i]);
			} else if (isGLIDECMD(_data.PP_CMD_LIST[i])) {
				// for release PP, all GLIDE cmd will be ignored
				log.debug("For Release PP, All GLIDE CMD Will Be Ignored, plan ID=" + _data.PP_HEADER.PP_ID + ",CMD ID="
						+ _data.PP_CMD_LIST[i].CMD_ID);
				replyAckToIW(_data.PP_CMD_LIST[i], EMAS_RC_Base.ACK_NOACTION);
			} else { // this shouldn't happen
				Exception e = new Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter, plan ID="
						+ _data.PP_HEADER.PP_ID + ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
				ErrorHandling.MiscError(e);
			}
		} // for
	}

	private int sendCmdToEA(PPCmdStruct cmd) {
		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToEA(), pp id="
				+ _data.PP_HEADER.PP_ID + ", cmd=" + cmd.toString());

		if (isTagged(cmd)) { // if this cmd trying to control a tagged equipment
			log.debug("PP_Item.sendCmdToEA(), Equipment is Tagged, Do Not Send, pp id=" + _data.PP_HEADER.PP_ID
					+ "CMD ID=" + cmd.CMD_ID);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		if (!isOperational(cmd)) { // a non-operational equipment
			log.debug("PP_Item.sendCmdToEA(), Equipment is Non-Operational, Do Not Send, pp id=" + _data.PP_HEADER.PP_ID
					+ "CMD ID=" + cmd.CMD_ID);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		}

		// 1 contruct a unique id, which will be the key of
		// Predefined_Plan_Buffer
		// and the cmd id to send to ea
		String iw_id = _user_profile.getIwID();

		// 2 save the command into buffer for time-out checking and ack
		// receiving
		// from EA
		PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id, iw_id, cmd);
		PPHandling.addIntoPPCmdBuffer(info.getID(), info);

		// 3 convert cmd string to EA corba format
		itransportEA.RemoteCtrlData ctrlDetail = new itransportEA.RemoteCtrlData();
		ctrlDetail.equipID = cmd.EQT_SITE_ID;
		ctrlDetail.cmdCode = cmd.CTRL_TYPE;
		ctrlDetail.equipType = GlobalVars.getClassID_EA(cmd.EQT_SITE_ID);
		ctrlDetail.cmdvalue = GlobalVars.createCorbaAny();
		String systemID = GlobalVars.ITS_EA;
		try {
			if (cmd.SYS_ID.equals("EA")) {
				changeToEAFormat(cmd.CMD_PARA, ctrlDetail);
				systemID = GlobalVars.ITS_EA;
			} else if (cmd.SYS_ID.equals("PG")) {
				changeToPGSFormat(cmd.CMD_PARA, ctrlDetail);
				systemID = GlobalVars.ITS_PGS;
			}
		} catch (Exception e) {
			log.warn("Error occured!", e);
			return GlobalVars.RETURN_FAILED;
		}

		// 4 call EA remote control
		int ret = CorbaClientEA.OI_EA_RemoteControl(systemID, _exec_id, info.getID(), ctrlDetail);

		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToEA() ends");
		return ret;
	}

	private void changeToEAFormat(String cmd, RemoteCtrlData ctrlDetail) throws Exception {
		log.debug("PP_Item.changeToEAFormat() Start; cmd str = " + cmd + ", ctrlDetail = " + ctrlDetail);
		if (ctrlDetail.cmdCode.equals("DISP_TXT_MSG")) {
			itransportEA.EAMsgPageData data = EAVMSMsgHandling.convertCmdToEAMsg(cmd);

			itransportEA.EAMsgPageDataHelper.insert(ctrlDetail.cmdvalue, data);
			log.debug("PP_Item. DISP_TXT_MSG= " + ctrlDetail.cmdvalue);

		} else if (ctrlDetail.cmdCode.equals("SET_DIM_LVL")) {
			String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()));
			if (strList.length != 2) {
				throw new Exception("IP cmd format is invalid: " + cmd);
			} else {
				itransportEA.DimLvl data = new itransportEA.DimLvl();
				data.dimMode = Byte.valueOf(strList[0]);
				data.dimLevel = Short.valueOf(strList[1]);

				itransportEA.DimLvlHelper.insert(ctrlDetail.cmdvalue, data);
				log.debug("PP_Item. SET_DIM_LVL= " + ctrlDetail.cmdvalue);
			}
		}

		log.debug("PP_Item.changeToEAFormat() End");
	}

	// send ONE cmd in cmd list to EMAS
	private int sendCmdToEMAS(PPCmdStruct cmd) {
		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToEMAS(), pp id="
				+ _data.PP_HEADER.PP_ID + ", cmd=" + cmd.toString());

		if (isTagged(cmd)) { // if this cmd trying to control a tagged equipment
			// tell IW this is not allowed
			log.debug("PP_Item.sendCmdToEMAS(), Equipment is Tagged, Do Not Send, pp id=" + _data.PP_HEADER.PP_ID
					+ "CMD ID=" + cmd.CMD_ID);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		if (!isOperational(cmd)) { // a non-operational equipment
			log.debug("PP_Item.sendCmdToEMAS(), Equipment is Non-Operational, Do Not Send, pp id="
					+ _data.PP_HEADER.PP_ID + "CMD ID=" + cmd.CMD_ID);
			// tell IW this is not allowed
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		}

		// 1 contruct a unique id, which will be the key of
		// Predefined_Plan_Buffer
		// and the cmd id to send to emas
		String iw_id = _user_profile.getIwID();

		// 2 save the command into buffer for time-out checking and ack
		// receiving
		// from EMAS
		PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id, iw_id, cmd);

		PPHandling.addIntoPPCmdBuffer(info.getID(), info);

		// set T3 status
		T3Handling.controlled(cmd.EQT_SITE_ID, cmd.CTRL_TYPE);

		// 3 call EMAS remote control
		int ret;
		if (isEmasFullGraphic(cmd.EQT_SITE_ID) && "cdd".equals(cmd.CTRL_TYPE)) {
			RemoteControl data = new RemoteControl();
			data.equipID = cmd.EQT_SITE_ID;
			data.cmdCode = cmd.CTRL_TYPE;

			try {
				IP_Item.changeToEMASFullGraphicFormat(cmd.CMD_PARA, data);
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				return GlobalVars.RETURN_FAILED;
			}

			// send to EMAS by calling full graphic remote control function
			log.debug("PP_Item.sendCmdToEMAS(), OE_Full_Graphic_Remote_Control");
			ret = CorbaClientEMAS.OE_Full_Graphic_Remote_Control(info.getID(), data);
			log.debug("PP_Item.sendCmdToEMAS() Ends");
			return ret;
		} else {
			ret = CorbaClientEMAS.OE_Remote_Control(info.getID(), cmd.EQT_SITE_ID, cmd.CTRL_TYPE, cmd.CMD_PARA); // command
																													// value
		}

		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToEMAS() ends");
		return ret;
	}

	// send ONE cmd in cmd list to EMAS default control
	private int sendDefaultCmdToEMAS(PPCmdStruct cmd) {
		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendDefaultCmdToEMAS(), pp id="
				+ _data.PP_HEADER.PP_ID + ", cmd=" + cmd.toString());
		// if (isTagged(cmd)) { //if this cmd trying to control a tagged
		// equipment
		// //tell IW this is not allowed
		// log.debug("Equipment is Tagged, Do Not Send, pp id=" +
		// _data.PP_HEADER.PP_ID+"CMD ID="+cmd.CMD_ID);
		// CorbaClientIWs.OC_Reply_PP_Command(
		// _user_profile.getIwID(),
		// _data.PP_HEADER.PP_ID,
		// _exec_id,
		// cmd.CMD_ID,
		// EMAS_RC_Base.TAGGED);
		// return GlobalVars.RETURN_FAILED;
		// }

		if (!isOperational(cmd)) { // a non-operational equipment
			// tell IW this is not allowed
			log.debug("PP_Item.sendDefaultCmdToEMAS(), Equipment is Non-Operational, Do Not Send, pp id="
					+ _data.PP_HEADER.PP_ID + "CMD ID=" + cmd.CMD_ID);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		}

		// 1 contruct a unique id, which will be the key of
		// Predefined_Plan_Buffer
		// and the cmd id to send to emas
		String iw_id = _user_profile.getIwID();

		// 2 save the command into buffer for time-out checking and ack
		// receiving
		// from EMAS
		PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id, iw_id, cmd);

		PPHandling.addIntoPPCmdBuffer(info.getID(), info);

		// 3 call EMAS default remote control or normal remote control depends
		// on
		// equipment type
		if (isVMSEquipment(cmd.EQT_SITE_ID)) {
			// for vms equipment, get the default value from database
			String default_value = GlobalVars.getDefaultMsg(cmd.EQT_SITE_ID);

			return CorbaClientEMAS.OE_Remote_Control(info.getID(), cmd.EQT_SITE_ID, cmd.CTRL_TYPE, default_value);
		} else if (isEmasFullGraphic(cmd.EQT_SITE_ID)) {
			RemoteControl data = new RemoteControl();
			data.equipID = cmd.EQT_SITE_ID;
			data.cmdCode = cmd.CTRL_TYPE;

			try {
				// for vms equipment, get the default value from database
				String default_value = GlobalVars.getDefaultMsg(cmd.EQT_SITE_ID);
				default_value = default_value.substring(default_value.indexOf(GlobalVars.getTokenDelimiter(),
						default_value.indexOf(GlobalVars.getTokenDelimiter()) + 1) + 1);

				IP_Item.changeToEMASFullGraphicFormat(default_value, data);
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				return GlobalVars.RETURN_FAILED;
			}

			// send to EMAS by calling full graphic remote control function
			return CorbaClientEMAS.OE_Full_Graphic_Remote_Control(info.getID(), data);
		} else {
			// for other equipment call default control
			return CorbaClientEMAS.OE_Default_Remote_Control(info.getID(), cmd.EQT_SITE_ID, cmd.CTRL_TYPE); // remote
			// control
			// type
		}
	}

	// send ONE cmd in cmd list to ST default control
	private int sendDefaultCmdToST(PPCmdStruct cmd) {

		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendDefaultCmdToST(), pp id="
				+ _data.PP_HEADER.PP_ID + ", cmd=" + cmd.toString());

		/*
		 * if (!isOperational(cmd)) { //a non-operational equipment //tell IW this is
		 * not allowedlog.debug(
		 * "PP_Item.sendDefaultCmdToST(), Equipment is Non-Operational, Do Not Send, pp id="
		 * + _data.PP_HEADER.PP_ID + "CMD ID=" + cmd.CMD_ID); replyAckToIW(cmd,
		 * EMAS_RC_Base.ACK_NONOPE); return GlobalVars.RETURN_FAILED; }
		 */

		// 1 contruct a unique id, which will be the key of
		// Predefined_Plan_Buffer
		// and the cmd id to send to ST
		String iw_id = _user_profile.getIwID();

		// 2 save the command into buffer for time-out checking and ack
		// receiving
		// from ST
		PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id, iw_id, cmd);

		PPHandling.addIntoPPCmdBuffer(info.getID(), info);

		// 3 call ST default remote control or normal remote control depends on
		// equipment type
		if (isVMSEquipmentST(cmd.EQT_SITE_ID)) {
			// for vms equipment, get the default value from database
			String default_value = GlobalVars.getDefaultMsgST(cmd.EQT_SITE_ID);

			String[] equipIDList = new String[1];
			String[] cmdCodeList = new String[1];
			String[] ctrlValueList = new String[1];
			itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();

			equipIDList[0] = cmd.EQT_SITE_ID;
			cmdCodeList[0] = cmd.CTRL_TYPE;
			ctrlValueList[0] = default_value;

			// String execID = iw_id + '_' + _exec_id + '_' +
			// _data.PP_HEADER.PP_ID +
			// + '_' + cmd.CMD_ID;

			return CorbaClientST.OS_Remote_Control(info.getID(), equipIDList, cmdCodeList, ctrlValueList, retList);

		}

		return GlobalVars.RETURN_FAILED;

	}

	private boolean isVMSEquipment(String equipID) {
		if (equipID.length() < 5) {
			Exception e = new Exception("Wrong Equipment ID=" + equipID);
			ErrorHandling.MiscError(e);
			return false;
		}

		String class_id = GlobalVars.getClassID(equipID);
		return class_id.equals("vms") || class_id.equals("ted") || class_id.equals("tmd") || class_id.equals("ttd")
				|| class_id.equals("asi");
	}

	private boolean isVMSEquipmentST(String equipID) {

		String class_id = GlobalVars.getClassID_ST(equipID);
		return class_id.equalsIgnoreCase("LUS") || class_id.equalsIgnoreCase("AVMS") || class_id.equalsIgnoreCase("TMD")
				|| class_id.equalsIgnoreCase("NTLS") || class_id.equalsIgnoreCase("NES");
	}

	// send ONE cmd in cmd list to GLIDE
	private int sendCmdToGLIDE(PPCmdStruct cmd) {
		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToGLIDE(), cmd=" + cmd.toString());
		// send to glide is by calling corba function
		int ret = GlideRemoteControl.sendToGLIDE(cmd);
		log.debug(new java.util.Date().toString()
				+ ",Predefined_Plan_Item.sendCmdToGLIDE() ends, Return Value Got From GLIDE=" + ret);
		return ret;
	}

	// For delay cmd, sleep for specific number of seconds
	private void delay(PPCmdStruct cmd) {
		try {
			int seconds = Integer.parseInt(cmd.CMD_PARA);
			Thread.sleep(seconds * 1000);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_OK);
		} catch (java.lang.NumberFormatException e) {
			replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
			ErrorHandling.MiscError(e);
			return;
		} catch (InterruptedException ex) {
		}
	}

	public void setRelease(boolean isRelease) {
		_isRelease = isRelease;
	}

	private void replyAckToIW(PPCmdStruct cmd, int retCode) {
		log.debug("PP_Item.replyAckToIW() Start, IW=" + _user_profile.getIwID() + ", IP ID=" + _data.PP_HEADER.PP_ID
				+ ", CMD ID=" + cmd.CMD_ID + ", Ret=" + retCode);
		PP_CMD_Info.replyAckToIW(_user_profile.getIwID(), _data.PP_HEADER.PP_ID, _exec_id, cmd.CMD_ID, retCode);
		log.debug("PP_Item.replyAckToIW() End");
	}

	public PP_Item(UserProfile user_profile, itransport.PrdPlanStruct data) {
		_user_profile = user_profile;
		_data = data;
	}

	// if a plan (its cmd list) contains cmd only for Short Tunnel
	private void execPlanForST() {
		// in platform mode, execute the cmd one by one.
		// in fallback mode, a scenario will be launched (in
		// PredefinedPlanHandling)
		// for (int i = 0; i < _data.PP_CMD_LIST.length; i++) {
		// log.debug("execPlanForST(), plan ID=" + _data.PP_HEADER.PP_ID +
		// ",CMD ID=" + _data.PP_CMD_LIST[i].CMD_ID);
		// check cmd to see if it is valide
		// if (isDelayCMD(_data.PP_CMD_LIST[i])) {
		// if this is a delay command
		// delay(_data.PP_CMD_LIST[i]);
		// }
		// if (isSTCMD(_data.PP_CMD_LIST[i])) {
		// this is a normal ST remote control command, send it via st remote
		// control
		// sendCmdToST(_data.PP_CMD_LIST[i]);
		// } //isSTCMD
		// else {
		// Exception e = new
		// Exception("Wrong Command Type Found in Predefine Plan or Wrong Parameter,
		// plan ID="
		// + _data.PP_HEADER.PP_ID + ",CMD ID=" +
		// _data.PP_CMD_LIST[i].CMD_ID);
		// ErrorHandling.MiscError(e);
		// }
		// }
		log.debug("execPlanForST(), plan ID=" + _data.PP_HEADER.PP_ID);
		sendCmdListToST(_data.PP_CMD_LIST);

	}

	// send ONE cmd in cmd list to ST
	/*
	 * private int sendCmdToST(PPCmdStruct cmd) { log.debug(new
	 * java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToST(), pp id=" +
	 * _data.PP_HEADER.PP_ID + ", cmd=" + cmd.toString()); if (isTagged(cmd)) { //if
	 * this cmd trying to control a tagged equipment //tell IW this is not
	 * allowedlog.debug(
	 * "PP_Item.sendCmdToST(), Equipment is Tagged, Do Not Send, pp id=" +
	 * _data.PP_HEADER.PP_ID + "CMD ID=" + cmd.CMD_ID); replyAckToIW(cmd,
	 * EMAS_RC_Base.ACK_TAGGED); return GlobalVars.RETURN_FAILED; } if
	 * (!isOperational(cmd)) { //a non-operational equipmentlog.debug(
	 * "PP_Item.sendCmdToST(), Equipment is Non-Operational, Do Not Send, pp id=" +
	 * _data.PP_HEADER.PP_ID + "CMD ID=" + cmd.CMD_ID); //tell IW this is not
	 * allowed replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE); return
	 * GlobalVars.RETURN_FAILED; } StringBuffer sb = new StringBuffer();
	 * sb.append(_exec_id); sb.append('_'); sb.append(cmd.CMD_ID); sb.append('/');
	 * sb.append(_data.PP_CMD_LIST.length); String cmd_id_st = sb.toString(); //1
	 * contruct a unique id, which will be the key of Predefined_Plan_Buffer //and
	 * the cmd id to send to emas // String iw_id = _user_profile.getIwID(); //2
	 * save the command into buffer for time-out checking and ack receiving from
	 * EMAS //PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id,
	 * iw_id, cmd); //PPHandling.addIntoPPCmdBuffer(info.getID(), info); //set T3
	 * status //T3Handling.controlled(cmd.EQT_SITE_ID, cmd.CTRL_TYPE); //3 call ST
	 * remote control int ret = CorbaClientST.OS_Remote_Control(cmd_id_st,
	 * cmd.EQT_SITE_ID, cmd.CTRL_TYPE, cmd.CMD_PARA); //command value log.debug(new
	 * java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToST() ends");
	 * return ret; }
	 */

	// send cmd list to ST
	private int sendCmdListToST(PPCmdStruct[] cmd) {

		if (log.isDebugEnabled()) {
			StringBuffer sb = new StringBuffer();
			sb.append(new java.util.Date().toString()).append(",Predefined_Plan_Item.sendCmdToST(), pp id=");
			sb.append(_data.PP_HEADER.PP_ID);
			for (int i = 0; i < cmd.length; i++) {
				sb.append(", cmd[").append(i).append("]=").append(cmd[i]);
			}
			log.debug(sb.toString());
		}

		String[] equipIDList = new String[cmd.length];
		String[] cmdCodeList = new String[cmd.length];
		String[] ctrlValueList = new String[cmd.length];
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();

		// 1 contruct a unique id, which will be the key of
		// Predefined_Plan_Buffer
		// and the cmd id to send to emas
		String iw_id = _user_profile.getIwID();
		String execID = iw_id + '_' + _exec_id + '_' + _data.PP_HEADER.PP_ID;

		for (int i = 0; i < cmd.length; i++) {
			if (isTagged(cmd[i])) { // if this cmd trying to control a tagged
				// equipment
				// tell IW this is not allowed
				log.debug("PP_Item.sendCmdToST(), Equipment is Tagged, Do Not Send, pp id=" + _data.PP_HEADER.PP_ID
						+ "CMD ID=" + cmd[i].CMD_ID);
				replyAckToIW(cmd[i], EMAS_RC_Base.ACK_TAGGED);
				return GlobalVars.RETURN_FAILED;
			}

			/*
			 * if (!isOperational(cmd[i])) { //a non-operational equipment // log.debug(
			 * "PP_Item.sendCmdToST(), Equipment is Non-Operational, Do Not Send, pp id=" +
			 * _data.PP_HEADER.PP_ID + "CMD ID=" + // cmd[i].CMD_ID); //tell IW this is not
			 * allowed
			 * 
			 * // replyAckToIW(cmd[i], EMAS_RC_Base.ACK_NONOPE); // return
			 * GlobalVars.RETURN_FAILED; }
			 */
			equipIDList[i] = new String(cmd[i].EQT_SITE_ID);
			cmdCodeList[i] = new String(cmd[i].CTRL_TYPE);
			ctrlValueList[i] = new String(cmd[i].CMD_PARA);

			// 2 save the command into buffer for time-out checking and ack
			// receiving
			// from ITS
			PP_CMD_Info info = new PP_CMD_Info(_data.PP_HEADER.PP_ID, _exec_id, iw_id, cmd[i]);

			PPHandling.addIntoPPCmdBuffer(execID + '_' + cmd[i].CMD_ID, info);
		}

		// 3 call ST remote control
		int ret = CorbaClientST.OS_Remote_Control(execID, equipIDList, cmdCodeList, ctrlValueList, retList); // command
																												// value
		log.debug(new java.util.Date().toString() + ",Predefined_Plan_Item.sendCmdToST() ends");
		return ret;
	}

	public void updatePlanPGS(UserProfile userProfile) {
		log.debug("PP_Item.updatePlanPGS() Starts");

		PredefPlanData plan = new PredefPlanData();
		try {
			plan = ConvertToPGSPredefPlanStruct(_data);
		} catch (Exception e1) {
			log.error(e1);
			ErrorHandling.EA_DBSync_Error(userProfile, "OE_UpdateScenario", LogString.toString(_data));
			return;
		}
		// update plan via EA interface
		int ret = CorbaClientEA.OI_EA_PP_Update(plan);
		log.debug("PP_Item.updatePlanEA() Ends");
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EA_DBSync_Error(userProfile, "OE_UpdateScenario", LogString.toString(_data));
		}
	}

	private PredefPlanData ConvertToPGSPredefPlanStruct(PrdPlanStruct data) throws Exception {
		log.debug("PP_Item.ConvertToPGSPredefPlanStruct cmdList.size =" + data.PP_CMD_LIST.length);
		PPCmdData[] cmdList = new PPCmdData[data.PP_CMD_LIST.length];
		for (int i = 0; i < cmdList.length; ++i) {
			cmdList[i] = new PPCmdData();
			cmdList[i].cmdID = data.PP_CMD_LIST[i].CMD_ID;
			cmdList[i].sysID = data.PP_CMD_LIST[i].SYS_ID;
			RemoteCtrlData ctrlDetail = new RemoteCtrlData();
			ctrlDetail.equipID = data.PP_CMD_LIST[i].EQT_SITE_ID;
			ctrlDetail.cmdCode = data.PP_CMD_LIST[i].CTRL_TYPE;
			ctrlDetail.equipType = GlobalVars.getClassID_EA(data.PP_CMD_LIST[i].EQT_SITE_ID);
			ctrlDetail.cmdvalue = GlobalVars.createCorbaAny();
			changeToPGSFormat(data.PP_CMD_LIST[i].CMD_PARA, ctrlDetail);
			cmdList[i].ctrl = ctrlDetail;
		}
		PredefPlanData plan = new PredefPlanData(data.PP_HEADER.PP_ID, data.PP_HEADER.PP, data.PP_HEADER.PP_TYPE,
				data.PP_HEADER.EXTERNAL_ID, data.PP_HEADER.INHIBITION, data.PP_HEADER.FIRE_MODE,
				data.PP_HEADER.DEACTIVATION, cmdList);
		return plan;
	}

	public int savePlanToPGS(UserProfile userProfile) {
		log.debug("PP_Item.savePlanToPGS() starts");
		PredefPlanData plan;
		try {
			plan = ConvertToPGSPredefPlanStruct(_data);
		} catch (Exception e1) {
			log.warn(e1);

			return GlobalVars.RETURN_FAILED;
		}

		IntHolder eaPlanID = new IntHolder();
		int ret = CorbaClientEA.OI_EA_PP_Insert(plan, eaPlanID);
		// on failure, record error
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EA_DBSync_Error(userProfile, "OE_InsertScenario", LogString.toString(_data));
			ret = GlobalVars.RETURN_FAILED;
		} else {
			// update ID as returned by EA
			setExtID(eaPlanID.value);
			try {
				// and save to database
				DB_Predefined_Plan.updateExternalID(_data, eaPlanID.value);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}

		log.debug("PP_Item.savePlanToEA() ends, ret = " + ret);
		return ret;
	}

	private static boolean isEmasFullGraphic(String equipId) {
		if (equipId.contains("ttp") || equipId.contains("tep") || equipId.contains("tip") || equipId.contains("tsp")
				|| equipId.contains("tic")) {
			return true;
		} else {
			return false;
		}
	}
}
