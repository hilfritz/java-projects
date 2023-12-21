package itransport.oim.oie.ip;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;

import itransport.EMAS_VMS_Msg;
import itransport.EMAS_VMS_Page;
import itransport.IP_WithGlideCmd;
import itransport.IR;
import itransport.RemoteControl;
import itransport.SitePlan_Status;
import itransport.structIPCmd;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_IP;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_EQP_Status_Before_IP;
import itransport.oim.oie.db.ope.DB_IP;
import itransport.oim.oie.db.ope.DB_Site_Plan_Status;
import itransport.oim.oie.db.ope.DB_VMS_Default_Msg;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.intf.emas.T3Handling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.pp.PP_Item;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.site.SiteHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.vms.VMSTemplate;
import itransport.utils.DB_Connection;
import itransport.utils.run.Runn;
import itransportEA.RemoteCtrlData;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This is a wrap class to represent an IP (inference plan)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003 modified, April 22, 2004, Chen Gang
 */
public class IP_Item implements Runnable {
	private static Logger log = Logger.getLogger(IP_Item.class);
	private static Map<String, String> _emas_types = new HashMap<String, String>();
	private static Map<String, String> _ea_types = new HashMap<String, String>();
	private static Map<String, Integer> _glide_types = new HashMap<String, Integer>();
	private static Map<String, String> _st_types = new HashMap<String, String>();

	private static final int SP = 0;
	private static final int CL = 1;
	private static final int LP = 2;

	private static final int OP = 3;
	private static final int APS = 4;
	private static final int AL = 5;

	private static final int GWR = 6;
	private static String _default_action = "R";

	static {
		// IP control type hashtable for EMAS
		_emas_types.put("TID", "cdd");
		_emas_types.put("TMD", "cdd");
		_emas_types.put("TED", "cdd");
		_emas_types.put("TTD", "cdl");
		_emas_types.put("TSD", "cdd");
		_emas_types.put("LUS", "cdd");

		_emas_types.put("TIP", "cdd");
		_emas_types.put("TEP", "cdd");
		_emas_types.put("TTP", "cdd");
		_emas_types.put("TSP", "cdd");
		_emas_types.put("TIC", "cdd");

		// ea cmd types
		_ea_types.put("RVMS", "DISP_TXT_MSG");
		_ea_types.put("CVMS", "DISP_TXT_MSG");

		// glide cmd types
		_glide_types.put("SP", new Integer(SP));
		_glide_types.put("CL", new Integer(CL));
		_glide_types.put("LP", new Integer(LP));

		_glide_types.put("OP", new Integer(OP));
		_glide_types.put("APS", new Integer(APS));
		_glide_types.put("AL", new Integer(AL));

		_glide_types.put("GWR", new Integer(GWR));

		_st_types.put("ACM", "AC-STATE");
		_st_types.put("ACM", "RES-CONT-RH");
		_st_types.put("ACM", "RES-MAINT-RH");

		_st_types.put("AVMS", "SET_DIM_LVL");
		_st_types.put("AVMS", "DISP_AH_MSG");

		_st_types.put("BEA", "STATE");
		_st_types.put("BEA", "STATE-CTRL");

		_st_types.put("CB", "CB-STATE");

		_st_types.put("DCT", "TIMER-STOP");

		_st_types.put("DLY", "SET_DLY");

		_st_types.put("DOR", "DISABLE-DOOR-ALARM");

		_st_types.put("DRTM", "DOOR-ALARM-TIME");

		_st_types.put("DSV", "STATE-CTRL");

		_st_types.put("ELDR", "DISABLE-DOOR-ALARM");

		_st_types.put("ERBG", "BARRIER-CONTROL");

		_st_types.put("EVMS", "SET_DIM_LVL");
		_st_types.put("EVMS", "DISP_AH_MSG");

		_st_types.put("FAF", "RES-CONT-RH");
		_st_types.put("FAF", "RES-MAINT-RH");

		_st_types.put("FEDR", "DISABLE-DOOR-ALARM");

		_st_types.put("FOP", "RES-CONT-RH");
		_st_types.put("FOP", "RES-MAINT-RH");

		_st_types.put("GEN", "RES-CONT-RH");
		_st_types.put("GEN", "RES-MAINT-RH");
		_st_types.put("GEN", "STATE");

		_st_types.put("JFN", "RES-CONT-RH");
		_st_types.put("JFN", "RES-MAINT-RH");
		_st_types.put("JFN", "CMD-STATE");

		_st_types.put("JFNG", "DIRECTION");
		_st_types.put("JFNG", "CTRL-MODE");
		_st_types.put("JFNG", "MAINT-MODE");
		_st_types.put("JFNG", "VENTILATION-MODE");

		_st_types.put("IASC", "DISABLE-INTRUSION-ALARM");

		_st_types.put("ITDR", "DISABLE-DOOR-ALARM");

		_st_types.put("LSC", "ITPMS-MODE-SELECT");
		_st_types.put("LSC", "EMER-MODE-SELECT");
		_st_types.put("LSC", "GRANT-REQUEST");

		_st_types.put("LUS", "SET_DIM_LVL");
		_st_types.put("LUS", "DISP_ASP");

		_st_types.put("MVF", "RES-CONT-RH");
		_st_types.put("MVF", "RES-MAINT-RH");

		_st_types.put("NES", "STATE");
		_st_types.put("NLTS", "STATE");

		_st_types.put("RBBI", "MSG_LIST");
		_st_types.put("RBBI", "STOP_PLAY");

		_st_types.put("RBIW", "MSG_LIST");
		_st_types.put("RBIW", "STOP_PLAY");

		_st_types.put("TLC", "STATE");

		_st_types.put("TLS", "OVERRIDE-MODE");

		_st_types.put("TMD", "SET_DIM_LVL");
		_st_types.put("TMD", "DISP_AH_MSG");

		_st_types.put("TS", "STATE");

		_st_types.put("WWFL", "ALL-PUMPS-CONTROL");

	}

	private final String _iw_id;
	private final int _ir_id;
	private final int _ip_id;
	private int _glideRelatedIPFlag; // added by CG, Sep. 09, 2004

	private String _exec_id;
	private final long _issue_date;
	private final structIPCmd[] _cmds;// all cmds in this IP
	private final Set<Integer> _ackedIDs = new HashSet<Integer>();// remember all acked cmd ID

	/**
	 * When a cmd of this IP 1) get ack from EMAS, or 2) get return value from
	 * GLIDE, or 3) is a delay cmd and got executed, or 4) not executed for some
	 * reason (eg, non operational) save the ack value into _ackValues
	 * 
	 * @param cmd_id   int
	 * @param ackValue int
	 * @return true if all cmd got acked, else false
	 */
	public void saveAckValue(int cmd_id, int ackValue) {
		for (int i = 0; i < _cmds.length; i++) {
			if (_cmds[i].cmd_id == cmd_id) {
				_cmds[i].ack = ackValue;
				synchronized (_ackedIDs) {
					_ackedIDs.add(new Integer(cmd_id));
				}
				break;
			}
		}

		// update ack values into db if all cmd got acked
		if (isAllGotAcked()) {
			updateAckValuesToDB();
			IP_Executing_Buffer.remove(_iw_id, _exec_id);
		}
	}

	/**
	 * return true if all cmd in this IP got ack values
	 * 
	 * @return boolean
	 */
	private boolean isAllGotAcked() {
		int ackNum = 0;
		synchronized (_ackedIDs) {
			ackNum = _ackedIDs.size();
		}
		log.debug("IP_Item.isAllGotAcked(), Total Cmd=" + _cmds.length + ", Acked Cmd=" + ackNum);
		return ackNum == _cmds.length;
	}

	/**
	 * update ack values to database after all cmd in this IP got ack values
	 */
	private void updateAckValuesToDB() {
		log.debug("IP_Item.updateAckValuesToDB() Start");
		// update current db
		try {
			DB_IP.updateDetails(_ir_id, _ip_id, _cmds);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		// and history db
		try {
			DB_His_IP.updateDetails(_ir_id, _ip_id, _cmds);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		log.debug("IP_Item.updateAckValuesToDB() End");
	}

	public String getID() {
		return _ir_id + "_" + _ip_id;
	}

	public static String getID(int ir_id, int ip_id) {
		return ir_id + "_" + ip_id;
	}

	public boolean noPlan() {
		return _ip_id < 0;
	}

	public void setDefaultAction() {
		for (int i = 0; i < _cmds.length; i++) {
			if (_cmds[i].cmd_status.length() == 2) {
				_default_action = _cmds[i].cmd_status.charAt(1) + "";
				return;
			}
		}
	}

	public String getDefaultAction() {
		return _default_action;
	}

	public int getIR_ID() {
		return _ir_id;
	}

	public int getIP_ID() {
		return _ip_id;
	}

	public String getExecID() {
		return _exec_id;
	}

	public String getIWID() {
		return _iw_id;
	}

	public int getIP_Size() {
		return _cmds.length;
	}

	// added by CG, Sep. 09, 2004--start
	public int getGlideRelatedIPFlag() {
		return _glideRelatedIPFlag;
	}

	public void setGlideRelatedIPFlag(int value) {
		_glideRelatedIPFlag = value;
	}

	// added by CG, Sep. 09, 2004--end

	public long getIssue_Date() {
		return _issue_date;
	}

	public structIPCmd[] getCMDList() {
		setStatus();
		return _cmds;
	}

	/* ver 6.30 - RT Monitoring : change privte to public */
	public static String changeToEMASCMDType(String ctrl_type) {
		String temp = _emas_types.get(ctrl_type);
		if (temp == null) {
			Exception e = new Exception("Not Valide CMD Type:" + ctrl_type);
			ErrorHandling.MiscError(e);
			return "";
		} else {
			return temp;
		}
	}

	private static String changeToSTCMDType(String ctrl_type) {
		String temp = _st_types.get(ctrl_type);
		if (temp == null) {
			Exception e = new Exception("Not Valide CMD Type:" + ctrl_type);
			ErrorHandling.MiscError(e);
			return "";
		} else {
			return temp;
		}
	}

	public static String changeToEMASFormat(String ctrlParam) {
		return ctrlParam.replace('|', ',');
	}

	public void logIPCmd(UserProfile user_profile, IR ir) {
		DB_His_Log.logIPCmd(user_profile, (short) _ip_id, ir, _cmds, _issue_date);
	}

	// For delay cmd, sleep for specific number of seconds
	private void delayCMD(structIPCmd cmd) {
		log.debug("IP_Item.delayCMD() Start, CMD=" + cmd.toString());
		try {
			int seconds = Integer.parseInt(cmd.cmd_parameter_list);
			Thread.sleep(seconds * 1000);

			replyAckToIW(cmd, EMAS_RC_Base.ACK_OK);
		} catch (java.lang.NumberFormatException e) {
			replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
			ErrorHandling.MiscError(e);
		} catch (InterruptedException e) {
			// ignore
		}
		log.debug("IP_Item.delayCMD() End, CMD=" + cmd.toString());
	}

	public static boolean isDelayCMD(structIPCmd cmd) {
		// for IP cmd, system id="DL" stands for delay cmd
		if (!cmd.sys_id.equals(PP_Item.CMD_TYPE_DELAY)) {
			return false;
		} else {
			try {
				int seconds = Integer.parseInt(cmd.cmd_parameter_list);
				if (seconds >= 0) {
					return true;
				} else {
					throw new NumberFormatException("Wrong Parameter Of Delay Cmd, CMD=" + cmd.toString());
				}
			} catch (java.lang.NumberFormatException e) {
				ErrorHandling.MiscError(e);
				return false;
			}
		}
	}

	public static boolean isEMASCMD(structIPCmd cmd) {
		return (PP_Item.CMD_TYPE_EMAS.equals(cmd.sys_id)) && (cmd.eqt_site_id.length() >= 5)
				&& (cmd.eqt_site_id.indexOf("_") != -1) && (_emas_types.containsKey(cmd.eqt_ctrl_type));
	}

	public static boolean isITCMD(structIPCmd cmd) {
		return PP_Item.CMD_TYPE_IT.equals(cmd.sys_id);
	}

	public static boolean isGLIDECMD(structIPCmd cmd) {
		return cmd.sys_id.equals(PP_Item.CMD_TYPE_GLIDE) && _glide_types.containsKey(cmd.eqt_ctrl_type);
	}

	public static boolean isSTCMD(structIPCmd cmd) {
		return cmd.sys_id.equals(PP_Item.CMD_TYPE_ST) && _st_types.containsKey(cmd.eqt_ctrl_type);
	}

	// added for KPE, Sep.08, Chen Gang
	// return ture if the IP has a KPE cmd
	public boolean containsKPECmd() {
		for (int i = 0; i < _cmds.length; i++) {
			if (isKPECMD(_cmds[i]))
				return true;
		}
		return false;
	}

	public static boolean isKPECMD(structIPCmd cmd) {
		return PP_Item.CMD_TYPE_KPE.equals(cmd.sys_id) || PP_Item.CMD_TYPE_MCE.equals(cmd.sys_id);
	}

	public static boolean isEACMD(structIPCmd cmd) {
		return PP_Item.CMD_TYPE_EA.equals(cmd.sys_id);
	}

	// return the first (and only) one KPE cmd in the cmd list
	public structIPCmd getKPECmd() {
		for (int i = 0; i < _cmds.length; i++) {
			if (isKPECMD(_cmds[i]))
				return _cmds[i];
		}
		return null;
	}

	private int sendCmdToKPE(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToKPE() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		// fist send to cmd to KPE, get the return value from KPE interface as ack
		// vlaue, just like
		// GLIDE, but the real ack value will return from KPE interface after KPE use
		// actually choose
		// (like EMAS) so the real ack value may come back very late
		int ret = CorbaClientKPE.OK_IR_Recommended_Action(_ir_id, _ip_id, cmd.cmd_parameter_list);
		log.debug("IP_Item.sendCmdToKPE(), IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", Reply TO IW With Ret=" + ret);
		replyAckToIW(cmd, ret);
		log.debug("IP_Item.sendCmdToKPE() End, IR ID=" + _ir_id + ", IP IP=" + _ip_id);
		return ret;
	}

	private int sendCmdToKPE_Fake(structIPCmd cmd) {
		IP_Logger.logToFile(
				"IP_Item.sendCmdToKPE_Fake() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());
		IP_Logger.logToFile("IP_Item.sendCmdToKPE_Fake() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	// added for KPE, Sep.08, end

	private static void setStatus_EMAS(structIPCmd cmd, String defaultAction, boolean changeRejectedTAStatus) {
		log.info("setStatus_EMAS() Start, cmd_status=" + cmd.cmd_status + ", defaultAction=" + defaultAction
				+ ", changeRejectedTAStatus=" + changeRejectedTAStatus);
		String originalStatus = cmd.cmd_status;
		String reason = "";

		try {
			cmd.eqt_ope_status = RTAttribute_OPE_Buffer.getOpeStatus(cmd.eqt_site_id);
			cmd.eqt_tagging_status = TaggingHandling.getTaggingValue(cmd.eqt_site_id);
		} catch (Exception e) {
			log.error(e);
			cmd.eqt_ope_status = "";
			cmd.eqt_tagging_status = "";
		}

		boolean EMASDown = !SystemStatusHandling.isEMASStatusGood();
		boolean operational = RTAttribute_OPE_Buffer.isOperational(cmd.eqt_site_id);
		boolean haveAlarm = TechAlarmHandling.hasEMASAlarm(cmd.eqt_site_id);
		boolean isTagged = TaggingHandling.isTagged(cmd.eqt_site_id);

		if (EMASDown) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "L";
			reason = "IP_Status.setStatus_EMAS(), EMAS Status Not Good";
		} else if (!operational) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "U"; // the equipment is un-usable
			reason = "IP_Status.setStatus_EMAS(), Eqt " + cmd.eqt_site_id + " Un-usable (NOT OPERATIONAL)";
			log.debug(reason);
		} else if (isTagged) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "U"; // the equipment is un-usable
			reason = "IP_Status.setStatus_EMAS(), Eqt " + cmd.eqt_site_id + " Un-usable (IS Tagged)";
			log.debug(reason);
		} else if (haveAlarm && changeRejectedTAStatus) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "T"; // the equipment is un-usable
			reason = "IP_Status.setStatus_EMAS(), Eqt " + cmd.eqt_site_id + " with alarm";
			log.debug(reason);
		} else if (isAccepted(cmd) || isDuplicated(cmd)) {
			// Remain unchanged
		} else {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;
			reason = "Change To Default Action";
		}

		if (!originalStatus.equals(cmd.cmd_status)) {
			log.debug("IP_Status.setStatus_EMAS(), Status=" + originalStatus + " Changed To " + cmd.cmd_status
					+ ", Reason=" + reason);
		}
		log.info("setStatus_EMAS() End, cmd_status=" + cmd.cmd_status + ", reason=" + reason);
	}

	private static void setStatus_GLIDE(structIPCmd cmd, String defaultAction) {
		log.info("setStatus_GLIDE() Start, cmd_status=" + cmd.cmd_status + ", defaultAction=" + defaultAction);
		String originalStatus = cmd.cmd_status;

		if (!SystemStatusHandling.isGlideStatusGood()) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "L";
		} else {
			if (cmd.cmd_status.endsWith("L")) {
				cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;

				// if glide cmd, read status from db
			}
			try {
				int site_id = Integer.parseInt(cmd.eqt_site_id);
				if (TechAlarmHandling.hasGlideEquipFailure(site_id)
						|| SiteHandling.isStretchPhase(site_id, paramListToArray(cmd.cmd_parameter_list)[0])) {
					cmd.cmd_status = cmd.cmd_status.charAt(0) + "U";
				} else {
					if (cmd.cmd_status.endsWith("U")) {
						cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;
					}
				}
			} catch (Exception e) {
				cmd.eqt_ope_status = cmd.cmd_status.charAt(0) + "U";
				ErrorHandling.MiscError(e);
			}
		}

		if (!originalStatus.equals(cmd.cmd_status)) {
			log.debug("IP_Status.setStatus_GLIDE(), Status=" + originalStatus + " Changed To " + cmd.cmd_status);
		}
		log.info("setStatus_GLIDE() End, cmd_status=" + cmd.cmd_status);
	}

	private static void setStatus_ST(structIPCmd cmd, String defaultAction, boolean changeRejectedTAStatus) {
		log.info("setStatus_ST() Start, cmd_status=" + cmd.cmd_status + ", defaultAction=" + defaultAction
				+ ", changeRejectedTAStatus=" + changeRejectedTAStatus);
		String originalStatus = cmd.cmd_status;
		String reason = "";

		try {
			cmd.eqt_ope_status = RTAttribute_OPE_Buffer.getOpeStatus(cmd.eqt_site_id);
			cmd.eqt_tagging_status = TaggingHandling.getTaggingValue(cmd.eqt_site_id);
		} catch (Exception e) {
			log.error(e);
			cmd.eqt_ope_status = "";
			cmd.eqt_tagging_status = "";
		}

		boolean STDown = !SystemStatusHandling.isSTStatusGood();
		boolean haveAlarm = TechAlarmHandling.hasSTAlarm(cmd.eqt_site_id);
		boolean isTagged = TaggingHandling.isTagged(cmd.eqt_site_id);

		if (STDown) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "L";
			reason = "IP_Status.setStatus_ST(), ST Status Not Good";
		} else if (isTagged) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "U"; // the equipment is un-usable
			reason = "IP_Status.setStatus_ST(), Eqt " + cmd.eqt_site_id + " Un-usable (IS Tagged)";
			log.info(reason);
		} else if (haveAlarm && changeRejectedTAStatus) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "T"; // the equipment is un-usable
			reason = "IP_Status.setStatus_ST(), Eqt " + cmd.eqt_site_id + " with alarm";
			log.info(reason);
		} else if (isAccepted(cmd) || isDuplicated(cmd)) {
			// Remain unchanged
		} else {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;
			reason = "Change To Default Action";
		}

		if (!originalStatus.equals(cmd.cmd_status)) {
			log.debug("IP_Status.setStatus_ST(), Status=" + originalStatus + " Changed To " + cmd.cmd_status
					+ ", Reason=" + reason);
		}
		log.info("setStatus_ST() End, cmd_status=" + cmd.cmd_status + ", reason=" + reason);
	}

	private static void setStatus_KPE(structIPCmd cmd, String defaultAction) {
		log.info("setStatus_KPE() Start, cmd_status=" + cmd.cmd_status + ", defaultAction=" + defaultAction);
		String originalStatus = cmd.cmd_status;

		// log.debug("IP_Item.setStatus_KPE() Start, cmd="+cmd.toString()+",
		// defaultAction="+defaultAction);
		if (!SystemStatusHandling.isKPEStatusGood()) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "L";
		} else {
			if (cmd.cmd_status.endsWith("L")) {
				cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;
			}
		}
		// log.debug("IP_Item.setStatus_KPE() End, cmd="+cmd.toString()+",
		// defaultAction="+defaultAction);

		if (!originalStatus.equals(cmd.cmd_status)) {
			log.debug("IP_Status.setStatus_KPE(), Status=" + originalStatus + " Changed To " + cmd.cmd_status);
		}
		log.info("setStatus_KPE() End, cmd_status=" + cmd.cmd_status);
	}

	public static void setStatus(structIPCmd[] cmd, String defaultAction, int ir_id, int ip_id,
			boolean changeRejectedTAStatus) {
		// for equipment status, use the buffer containing current status
		// equipment; for site status, use database table SITE_PLAN_STATUS*/
		// for an un-healthy equipemnt or a tagged equipment, set the status="OU" if it
		// is un-operational
		log.debug("IP_Item.setStatus() IR ID=" + ir_id + ", IP ID=" + ip_id);
		for (int i = 0; i < cmd.length; i++) {
			// log.debug("IP_Item.setStatus(), Original cmd[" + i + "]=" +
			// cmd[i].toString());
			if (cmd[i].cmd_status.length() != 2) {
				log.debug("IP_Item.setStatus(), Warning, Wrong CMD Status Will Be Set To O" + defaultAction + ", CMD="
						+ cmd[i].toString());
				cmd[i].cmd_status = "O" + defaultAction;
			}
			if (isDelayCMD(cmd[i])) {
				; // no status for delay cmd
			} else if (isEMASCMD(cmd[i])) {
				setStatus_EMAS(cmd[i], defaultAction, changeRejectedTAStatus);
			} else if (isEACMD(cmd[i])) {
				setStatus_EA(cmd[i], defaultAction, changeRejectedTAStatus);
			} else if (isGLIDECMD(cmd[i])) {
				setStatus_GLIDE(cmd[i], defaultAction);
			} else if (isKPECMD(cmd[i])) {
				setStatus_KPE(cmd[i], defaultAction);
			} else if (isSTCMD(cmd[i])) {
				setStatus_ST(cmd[i], defaultAction, changeRejectedTAStatus);
			} else if (isITCMD(cmd[i])) {
				// do nothing
			} else {
				Exception e = new Exception("Wrong CMD Type, CMD=" + cmd[i].toString());
				ErrorHandling.MiscError(e);
			}
			// log.debug("IP_Item.setStatus(), Changed cmd[" + i + "]=" +
			// cmd[i].toString());
		} // for
	}

	private static void setStatus_EA(structIPCmd cmd, String defaultAction, boolean changeRejectedTAStatus) {
		log.info("setStatus_EA() Start, cmd_status=" + cmd.cmd_status + ", defaultAction=" + defaultAction
				+ ", changeRejectedTAStatus=" + changeRejectedTAStatus);
		String originalStatus = cmd.cmd_status;
		String reason = "";

		if (!SystemStatusHandling.isEAStatusGood()) {
			cmd.cmd_status = cmd.cmd_status.charAt(0) + "L";
			reason = "IP_Status.setStatus_EA(), EA Status Not Good";
		} else {
			if (cmd.cmd_status.endsWith("L")) {
				cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;
				reason = "IP_Status.setStatus_EA(), EA Status Now Good";

			}
			try {
				cmd.eqt_ope_status = "" + EA_Equip_Status_Buffer.get(cmd.eqt_site_id).status;
				cmd.eqt_tagging_status = "" + EA_Equip_Status_Buffer.get(cmd.eqt_site_id).tagging;
			} catch (Exception e) {
				log.error(e);
				cmd.eqt_ope_status = "";
				cmd.eqt_tagging_status = "";
			}

			if (EA_Equip_Status_Buffer.isOperational(cmd.eqt_site_id) && TechAlarmHandling.hasEAAlarm(cmd.eqt_site_id)
					&& changeRejectedTAStatus) {
				cmd.cmd_status = cmd.cmd_status.charAt(0) + "T"; // the equipment is un-usable
				reason = "IP_Status.setStatus_EA(), Eqt " + cmd.eqt_site_id + " with alarm";
				log.debug(reason);
			} else if (!EA_Equip_Status_Buffer.isOperational(cmd.eqt_site_id)
					|| EA_Equip_Status_Buffer.isTagged(cmd.eqt_site_id)
					|| TechAlarmHandling.hasEAAlarm(cmd.eqt_site_id)) {
				cmd.cmd_status = cmd.cmd_status.charAt(0) + "U"; // the equipment is un-usable
				reason = "IP_Status.setStatus_EA(), Eqt " + cmd.eqt_site_id + " Un-usable";
			} else {
				if (cmd.cmd_status.endsWith("U")) {
					cmd.cmd_status = cmd.cmd_status.charAt(0) + defaultAction;
					reason = "Change To Default Action";
				}
			}
		}

		if (!originalStatus.equals(cmd.cmd_status)) {
			log.debug("IP_Status.setStatus_EA(), Status=" + originalStatus + " Changed To " + cmd.cmd_status
					+ ", Reason=" + reason);
		}
		log.info("setStatus_EMAS() End, cmd_status=" + cmd.cmd_status + ", reason=" + reason);
	}

	public void setStatus() {
		boolean changeRejectedTAStatus = true;
		setStatus(changeRejectedTAStatus);
	}

	public void setStatus(boolean changeRejectedTAStatus) {
		IP_Item.setStatus(_cmds, _default_action, _ir_id, _ip_id, changeRejectedTAStatus);
	}

	// read glide status from db
	private static SitePlan_Status getCurrentGLIDESiteStatus(String site_id) {
		try {
			int temp = Integer.parseInt(site_id);
			return DB_Site_Plan_Status.readSitePlanStatus(temp);
		} catch (java.lang.NumberFormatException e) {
			ErrorHandling.MiscError(e);
			return null;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	private void saveEqtStatusBeforeIP() {
		log.debug("IP_Item.saveEqtStatusBeforeIP() Start, cmds.length=" + _cmds.length);
		// save to db for each accepted cmd (modified or not) (for both emas and glide,
		// to the same table)
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			for (int i = 0; i < _cmds.length; i++) {
				if (isAccepted(_cmds[i]) || isDuplicated(_cmds[i])) {
					if (IP_Item.isEMASCMD(_cmds[i])) { // save EMAS VMS
						saveEqtStatusBeforeIP_EMAS(conn, _cmds[i].eqt_site_id);
					} else if (IP_Item.isGLIDECMD(_cmds[i])) { // save Glide status
						saveEqtStatusBeforeIP_GLIDE(conn, _cmds[i]);
					} else if (IP_Item.isSTCMD(_cmds[i])) { // save ST status
						saveEqtStatusBeforeIP_ST(conn, _cmds[i].eqt_site_id);
					} else if (IP_Item.isEACMD(_cmds[i])) { // save EA status
						saveEqtStatusBeforeIP_EA(conn, _cmds[i].eqt_site_id);
					} else {
						log.info("Skipping saveEqtStatusBeforeIP due to not EMAS/GLIDE/ST/EA commands: ID=" + getID()
								+ ", cmd_id=" + _cmds[i].cmd_id);
					}
				} else {
					log.info("Skipping saveEqtStatusBeforeIP due to !isAccepted and !isDuplicated: ID=" + getID()
							+ ", cmd_id=" + _cmds[i].cmd_id);
				}
			} // for
			log.debug("IP_Item.saveEqtStatusBeforeIP() End");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(conn);
		}
	}

	private void saveEqtStatusBeforeIP_EA(Connection conn, String eqt_id) {
		String msg = null;
		try {
			// if there is record in EQUIP_STATUS_BEF_IP

			msg = IP_VMSMsg_Buffer.getEAMsg(eqt_id);
			if (msg == null) {

				log.debug("IP_Item.saveEqtStatusBeforeIP_EA. Current status is null.");
				// Get from the database default msg table
				msg = DB_VMS_Default_Msg.getDefaultMsg(eqt_id); // read defautl
				// msg from db
				if (msg != null) {
					msg = EAVMSMsgHandling.changeFromEAToIFMFormat(eqt_id, msg);
				} else {
					log.debug("IP_Item.saveEqtStatusBeforeIP_EA. Default msg for this EqtID is null.");

					msg = IP_VMSMsg_Buffer.getDefaultEAMsg(eqt_id); // then read
					// from
					// buffer
				}
			}

			log.debug("IP_Item.saveEqtStatusBeforeIP_EA=" + eqt_id + " ,msg=" + msg);
			DB_EQP_Status_Before_IP.saveEA_Attr_Value(conn, _ir_id, _ip_id, eqt_id, msg);
			log.info("saveEqtStatusBeforeIP for ID=" + getID() + ", eqt_id=" + eqt_id);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

	private void saveEqtStatusBeforeIP_EMAS(Connection conn, String eqt_id) {
		String msg = null;
		try {
			if (existsInDB(conn, eqt_id)) {
				msg = IP_VMSMsg_Buffer.getMsg(eqt_id);
			} else {
				msg = DB_VMS_Default_Msg.getDefaultMsg(eqt_id); // read defautl msg from db
				if (msg != null) {
					msg = changeToIFMFormat(eqt_id, msg);
				} else {
					msg = IP_VMSMsg_Buffer.getDefaultMsg(eqt_id); // then read from buffer
				}
			}
			DB_EQP_Status_Before_IP.saveEMAS_Attr_Value(conn, _ir_id, _ip_id, eqt_id, msg);
			log.info("saveEqtStatusBeforeIP for ID=" + getID() + ", eqt_id=" + eqt_id);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

	private void saveEqtStatusBeforeIP_ST(Connection conn, String eqt_id) {
		String msg = null;
		try {
			if (existsInDB(conn, eqt_id)) {
				msg = IP_VMSMsg_Buffer.getMsg(eqt_id);
			} else {
				msg = DB_VMS_Default_Msg.getDefaultMsg(eqt_id); // read defautl msg from db
				if (msg != null) {

					// msg = changeToIFMFormat(eqt_id, msg);
					// no need to change for ST
				} else {
					msg = IP_VMSMsg_Buffer.getDefaultSTMsg(eqt_id); // then read from buffer
				}
			}
			DB_EQP_Status_Before_IP.saveST_Attr_Value(conn, _ir_id, _ip_id, eqt_id, msg);
			log.info("saveEqtStatusBeforeIP for ID=" + getID() + ", eqt_id=" + eqt_id);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

	// return position of the xth comma in the string
	static private int indexOfComma(String msg, int num) {
		for (int i = 0; i < msg.length(); i++) {
			char temp = msg.charAt(i);
			if (temp == ',') {
				num--;
			}
			if (num == 0) {
				return i;
			}
		}
		return -1;
	}

	static private String changeToIFMFormat(String eqt_id, String msg) throws Exception {
		int pos;
		try {
			String class_id = GlobalVars.getClassID(eqt_id);
			if (class_id.equals("vms")) { // TID
				pos = indexOfComma(msg, 2); // the position of second comma
			} else if (class_id.equals("ted")) { // TED
				pos = 0; // format dose not change for TED
			} else if (class_id.equals("tmd")) { // TMD
				pos = indexOfComma(msg, 2); // the position of second comma
			} else if (class_id.equals("ttd")) { // TTD
				pos = indexOfComma(msg, 1); // the position of first comma
			} else if (class_id.equals("asi")) { // TSD
				pos = indexOfComma(msg, 1); // the position of first comma
			} else if (class_id.equals("lus")) { // LUS
				pos = 0; // format dose not change for LUS
			} else if (class_id.equals("tip")) { // TIP
				return changeFromEMASFGToIFMFormat(eqt_id, msg);
			} else if (class_id.equals("tep")) { // TEP
				return changeFromEMASFGToIFMFormat(eqt_id, msg);
			} else if (class_id.equals("tsp")) { // TSP
				return changeFromEMASFGToIFMFormat(eqt_id, msg);
			} else if (class_id.equals("ttp")) { // TTP
				return changeFromEMASFGToIFMFormat(eqt_id, msg);
			} else if (class_id.equals("tic")) { // TIC
				return changeFromEMASFGToIFMFormat(eqt_id, msg);
			} else {
				throw new Exception("Invalid VMS Format For Equipment ID=" + eqt_id + ", MSG=" + msg);
			}

			if (pos == 0) {
				return msg;
			} else {
				String part1 = msg.substring(0, pos + 1);
				String part2 = msg.substring(pos + 1);
				return part1.replace(',', '|') + part2;
			}
		} catch (Exception e) {
			throw e;
		}
	}

	private static String changeFromEMASFGToIFMFormat(String eqtId, String msg) throws Exception {
		String[] splitStr = msg.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (splitStr.length != 11) {
			throw new Exception("changeFromEMASFGToIFMFormat EMAS FG message format is invalid: " + msg);
		} else {
			int i = 2;
			String delim = GlobalVars.getTokenDelimiter();

			return splitStr[i++] + delim + splitStr[i++] + delim + splitStr[i++] + delim + splitStr[i++] + delim
					+ splitStr[i++] + delim + splitStr[i++] + delim + splitStr[i++] + delim + splitStr[i++] + delim
					+ splitStr[i++];
		}
	}

	private boolean existsInDB(Connection conn, String equip_id) {
		return DB_EQP_Status_Before_IP.exists(conn, equip_id);
	}

	private void saveEqtStatusBeforeIP_GLIDE(Connection conn, structIPCmd cmd) {
		SitePlan_Status site_status = getCurrentGLIDESiteStatus(cmd.eqt_site_id);
		if (site_status != null) {
			DB_EQP_Status_Before_IP.saveGLIDE_Status(conn, _ir_id, _ip_id, cmd, site_status);
			log.info("saveEqtStatusBeforeIP for ID=" + getID() + ", eqt_site_id=" + cmd.eqt_site_id);
		} else {
			log.info("Skipping saveEqtStatusBeforeIP due to no GLIDE Site Status: ID=" + getID() + ", eqt_site_id="
					+ cmd.eqt_site_id);
			log.debug("IP_Item.saveEqtStatusBeforeIP_GLIDE(), Siste Status Not Found For IP CMD=" + _cmds.toString());
		}
	}

	public void exec(String execID) {
		_exec_id = execID;
		Runn.run(this);
	}

	private static boolean isAccepted(structIPCmd cmd) {
		// cmd status indicates a cmd is accepted or rejected by IW user.
		// it can be one of: OA;OR;MA;MR;NA;NR (O-original M-modified, N-New,
		// R-Rejected, A-Accept, D--duplicated)
		return cmd.cmd_status.endsWith("A") || cmd.cmd_status.endsWith("T");
	}

	private static boolean isDuplicated(structIPCmd cmd) {
		// cmd status indicates a cmd is accepted or rejected by IW user.
		// it can be one of: OA;OR;MA;MR;NA;NR (O-original M-modified, N-New,
		// R-Rejected, A-Accept, D--duplicated)
		return cmd.cmd_status.startsWith("OD");
	}

	private boolean isTagged(structIPCmd cmd) {
		// see if the equipment in this cmd is tagged
		return TaggingHandling.isTagged(cmd.eqt_site_id);
	}

	private static boolean isLinkDown(structIPCmd cmd) {
		return cmd.cmd_status.endsWith("L");
	}

	private boolean isOperational(structIPCmd cmd) {
		// see if the equipment id in this cmd is operational
		return RTAttribute_OPE_Buffer.isOperational(cmd.eqt_site_id);
	}

	@Override
	public void run() {
		log.debug("IP_Item.run(), IP ID=" + _ip_id + ", Len=" + _cmds.length);

		try {
			saveEqtStatusBeforeIP();// save eqt status to db before execute IP, so IFM can reverse when IR finished
			// begin to execute the cmd one by one
			for (int i = 0; i < _cmds.length; i++) {
				log.debug("CMD[" + i + "]=" + _cmds[i].toString());
				if (isAccepted(_cmds[i])) { // to excute cmd if accepted
					if (isDelayCMD(_cmds[i])) {
						delayCMD(_cmds[i]);
					} else if (isEMASCMD(_cmds[i])) {
						if (GlobalVars.IPSendout()) {
							sendCmdToEMAS(_cmds[i]);
						} else {
							sendCmdToEMAS_Fake(_cmds[i]);
						}
					} else if (isEACMD(_cmds[i])) {
						if (GlobalVars.IPSendout()) {
							sendCmdToEA(_cmds[i]);
						} else {
							sendCmdToEA_Fake(_cmds[i]);
						}
					} else if (isGLIDECMD(_cmds[i])) {
						if (GlobalVars.IPSendout()) {
							sendCmdToGlide(_cmds[i]);
						} else {
							sendCmdToGlide_Fake(_cmds[i]);
						}
					} else if (isKPECMD(_cmds[i])) {// added for KPE, Sep. 08, Chen Gang
						if (GlobalVars.IPSendout()) {
							sendCmdToKPE(_cmds[i]);
						} else {
							sendCmdToKPE_Fake(_cmds[i]);
						}
					} // added for KPE, Sep. 08, End
					else if (isSTCMD(_cmds[i])) {
						if (GlobalVars.IPSendout()) {
							sendCmdToST(_cmds[i]);
						} else {
							sendCmdToST_Fake(_cmds[i]);
						}
					} // for short tunnel
					else if (isITCMD(_cmds[i])) {
						ITCMD(_cmds[i]);
					} else {
						Exception e = new Exception("Wrong CMD Type Found, i=" + i);
						ErrorHandling.MiscError(e);
						replyAckToIW(_cmds[i], EMAS_RC_Base.ACK_INVALIDE);
					}
				} // if(isAccepted)
				else {
					log.debug("Un-Accepted CMD Skipped, i=" + i);
					replyAckToIW(_cmds[i], EMAS_RC_Base.ACK_NOACTION);
				}
			} // for
		} catch (Exception e) {
			log.error("Error:", e);
		}
	}

	private int sendCmdToEA_Fake(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToEA() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		if (isLinkDown(cmd)) {
			log.debug("IP_Item.sendCmdToEA(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (!isOperational(cmd)) {
			log.debug("IP_Item.sendCmdToEA(), CMD Will Not Be Sent Out For Non-OPE, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (isTagged(cmd)) { // this cmd is trying to control a tagged equipment, return error
			log.debug("IP_Item.sendCmdToEA(), CMD Will Not Be Sent Out For Tagged Equip Equip, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		// for checking time out and getting ack from EA, we keep ip info in buffer
		IP_CMD_Info ip_cmd = new IP_CMD_Info(_ip_id, _ir_id, _exec_id, _iw_id, cmd);

		// put the cmd in buffer with key of cmd_id
		log.debug("IP_Item.sendCmdToEA(), putIntoIPCMDBuffer");
		IPHandling.putIntoIPCMDBuffer(ip_cmd.getID(), ip_cmd);

		// Prepare the remote control data structure
		itransportEA.RemoteCtrlData ctrlDetail = new itransportEA.RemoteCtrlData();
		ctrlDetail.equipID = cmd.eqt_site_id;
		ctrlDetail.cmdCode = changeToEACMDType(cmd.eqt_ctrl_type);
		ctrlDetail.equipType = cmd.eqt_ctrl_type;
		ctrlDetail.cmdvalue = GlobalVars.createCorbaAny();
		try {
			// short displayMode = 1, toggleMode = 0;
			// if (ctrlDetail.equipType.equals("RVMS")) {
			// displayMode =
			// EA_Equip_Status_Buffer.getRVMSStatus(ctrlDetail.equipID).displayMode;
			// toggleMode =
			// EA_Equip_Status_Buffer.getRVMSStatus(ctrlDetail.equipID).toggleMode;
			// }
			// else if (ctrlDetail.equipType.equals("CVMS")) {
			// displayMode =
			// EA_Equip_Status_Buffer.getCVMSStatus(ctrlDetail.equipID).displayMode;
			// toggleMode =
			// EA_Equip_Status_Buffer.getCVMSStatus(ctrlDetail.equipID).toggleMode;
			// }
			// changeToEAFormat(cmd.cmd_parameter_list, displayMode, toggleMode,
			// ctrlDetail);
			changeToEAFormat(cmd.cmd_parameter_list, ctrlDetail);
		} catch (Exception e) {
			log.error(e);
			return GlobalVars.RETURN_FAILED;
		}

		// send to EA by calling remote control function
		log.debug("IP_Item.sendCmdToEA(), OI_EA_RemoteControl");
		log.debug("IP_Item.sendCmdToEA() Ends");
		return GlobalVars.RETURN_SUCCESS;
	}

	private int sendCmdToEA(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToEA() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		if (isLinkDown(cmd)) {
			log.debug("IP_Item.sendCmdToEA(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (!isOperational(cmd)) {
			log.debug("IP_Item.sendCmdToEA(), CMD Will Not Be Sent Out For Non-OPE, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (isTagged(cmd)) { // this cmd is trying to control a tagged
			// equipment, return error
			log.debug("IP_Item.sendCmdToEA(), CMD Will Not Be Sent Out For Tagged Equip Equip, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		// for checking time out and getting ack from EA, we keep ip info in
		// buffer
		IP_CMD_Info ip_cmd = new IP_CMD_Info(_ip_id, _ir_id, _exec_id, _iw_id, cmd);

		// put the cmd in buffer with key of cmd_id
		log.debug("IP_Item.sendCmdToEA(), putIntoIPCMDBuffer");
		IPHandling.putIntoIPCMDBuffer(ip_cmd.getID(), ip_cmd);

		// Prepare the remote control data structure
		itransportEA.RemoteCtrlData ctrlDetail = new itransportEA.RemoteCtrlData();
		ctrlDetail.equipID = cmd.eqt_site_id;
		ctrlDetail.cmdCode = changeToEACMDType(cmd.eqt_ctrl_type);
		ctrlDetail.equipType = cmd.eqt_ctrl_type;
		ctrlDetail.cmdvalue = GlobalVars.createCorbaAny();
		try {

			changeToEAFormat(cmd.cmd_parameter_list, ctrlDetail);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return GlobalVars.RETURN_FAILED;
		}

		// send to EA by calling remote control function
		log.debug("IP_Item.sendCmdToEA(), OI_EA_RemoteControl");
		int ret = CorbaClientEA.OI_EA_RemoteControl(GlobalVars.ITS_EA, ip_cmd.getID(), ip_cmd.getID(), ctrlDetail);

		log.debug("IP_Item.sendCmdToEA() Ends");
		return ret;
	}

	/**
	 * Format for IP display_mode ^ toggle mode ^ template id (for each page) ^
	 * picto id (for each page) ^ flash mode (page mode, flashing, non-flashing,
	 * scroll)(for each page) ^ color code (for each page) ^ text line (for each
	 * page)
	 * 
	 * @param cmd
	 * @return
	 * @throws Exception
	 */

	private void changeToEAFormat(String cmd, RemoteCtrlData ctrlDetail) throws Exception {
		log.debug("IP_Item.changeToEAFormat() Start; cmd str = " + cmd);
		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		int noOfPage = 0;
		if (strList.length != 7) {
			throw new Exception("IP cmd format is invalid: " + cmd + ", strList.length=" + strList.length);
		} else {
			int i = 0;
			// Extract display mode
			String displayMode = strList[i++];

			// Extract toggle mode
			String toggleMode = strList[i++];

			// Extract template ids
			String templateCodes = strList[i++];
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			String picCodes = strList[i++];
			String[] picList = picCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract flash codes
			String flashCodes = strList[i++];
			String[] flashList = flashCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract color codes
			String colorCodes = strList[i++];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[i++];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			noOfPage = templateList.length;
			if ((noOfPage != colorList.length) || (noOfPage != textList.length)) {
				throw new Exception("IP cmd format invalid. Number of pages do not match: " + cmd + "\n pic = "
						+ picList.length + "\n color = " + colorList.length + "\n text = " + textList.length);
			}

			itransportEA.EAPageData[] eaPageStruct = new itransportEA.EAPageData[noOfPage];

			for (i = 0; i < noOfPage; ++i) {
				itransportEA.EAPageData page = new itransportEA.EAPageData();
				page.templateID = Short.valueOf(templateList[i]);
				page.pageMode = flashList[i].length() == 0 ? (byte) 0 : Byte.valueOf(flashList[i]);

				// to make sure that we do not send pictoId or any line text for blank message
				VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page.templateID);

				if (template == null) {
					throw new Exception(
							"EAVMSMsgHandling.convertCmdToEAMsg() TemplateID not found in VMS_TEMPLATE_CONFIG="
									+ page.templateID);
				}

				page.pictoID = new short[template.no_pic_id];

				if (template.no_pic_id > 0) {
					String[] pictoIDs = picList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
					ArrayList<Short> shPictoIDs = new ArrayList<Short>();
					for (int j = 0; j < pictoIDs.length; ++j) {
						if (!pictoIDs[j].equals(""))
							shPictoIDs.add(Short.valueOf(pictoIDs[j]));
					}

					if (template.no_pic_id < shPictoIDs.size()) {
						throw new Exception(
								"EAVMSMsgHandling.convertCmdToEAMsg() TemplateID not found in PicCode does not match. template="
										+ template.no_pic_id + ", picCodeIds= " + shPictoIDs.size());
					}

					for (int j = 0; j < template.no_pic_id; ++j)
						page.pictoID[j] = shPictoIDs.get(j);
				}

				itransportEA.LineTextData[] lines = new itransportEA.LineTextData[template.no_line_text];

				if (template.no_line_text > 0) {
					String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
					String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
					if (texts.length != colors.length)
						throw new Exception(
								"IP cmd format invalid. Number of text lines and colors do not match: " + cmd);

					if (template.no_line_text < texts.length) {
						throw new Exception(
								"EAVMSMsgHandling.convertCmdToEAMsg() TemplateID not found in textlines does not match. lines="
										+ template.no_line_text + ", textList= " + texts.length);
					}

					if (template.no_line_text < colors.length) {
						throw new Exception(
								"EAVMSMsgHandling.convertCmdToEAMsg() TemplateID not found in colors does not match. lines="
										+ template.no_line_text + ", colors= " + colors.length);
					}

					for (int k = 0; k < lines.length; ++k) {
						String colorCode = colors.length > k ? colors[k] : "";
						String text = texts.length > k ? texts[k] : "";
						lines[k] = new itransportEA.LineTextData(colorCode, text);
					}
				}

				page.lineSeq = lines;
				page.graphicContents = new byte[0];
				eaPageStruct[i] = page;
			}
			itransportEA.EAMsgPageData data = new itransportEA.EAMsgPageData();
			data.displayMode = Byte.valueOf(displayMode);
			data.toggleMode = Byte.valueOf(toggleMode);
			data.eaPageDatSeq = eaPageStruct;

			if (log.isDebugEnabled())
				log.debug(data.toString());
			itransportEA.EAMsgPageDataHelper.insert(ctrlDetail.cmdvalue, data);
		}

		log.debug("IP_Item.changeToEAFormat() End");
	}

	/*
	 * Convert from TEM command format to CORBA struct
	 */
	int ret = GlobalVars.RETURN_FAILED;

	public static void changeToEAFormat(String cmd, short displayMode, short toggleMode,
			itransportEA.RemoteCtrlData ctrlDetail) throws Exception {
		log.debug("IP_Item.changeToEAFormat() Start; cmd str = " + cmd);
		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		int noOfPage = 0;
		if (strList.length != 5) {
			throw new Exception("IP cmd format is invalid: " + cmd);
		} else {
			// Extract template ids
			String templateCodes = strList[0];
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			String picCodes = strList[1];
			String[] picList = picCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract flash codes
			String flashCodes = strList[2];
			String[] flashList = flashCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract color codes
			String colorCodes = strList[3];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[4];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			noOfPage = picList.length;
			if ((noOfPage != colorList.length) || (noOfPage != textList.length)) {
				throw new Exception("IP cmd format invalid. Number of pages do not match: " + cmd + "\n pic = "
						+ picList.length + "\n color = " + colorList.length + "\n text = " + textList.length);
			}

			itransportEA.EAPageData[] eaPageStruct = new itransportEA.EAPageData[noOfPage];

			for (int i = 0; i < noOfPage; ++i) {
				itransportEA.EAPageData page = new itransportEA.EAPageData();
				page.templateID = Short.valueOf(templateList[i]);
				page.pageMode = Byte.valueOf(flashList[0]);

				String[] pictoIDs = picList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				ArrayList<Short> shPictoIDs = new ArrayList<Short>();
				for (int j = 0; j < pictoIDs.length; ++j) {
					if (!pictoIDs[j].equals(""))
						shPictoIDs.add(Short.valueOf(pictoIDs[j]));
				}
				page.pictoID = new short[shPictoIDs.size()];
				for (int j = 0; j < shPictoIDs.size(); ++j)
					page.pictoID[j] = shPictoIDs.get(j);

				String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				if (texts.length != colors.length)
					throw new Exception("IP cmd format invalid. Number of text lines and colors do not match: " + cmd);

				itransportEA.LineTextData[] lines = new itransportEA.LineTextData[texts.length];
				for (int k = 0; k < lines.length; ++k) {
					lines[k] = new itransportEA.LineTextData(colors[k], texts[k]);
				}

				page.lineSeq = lines;
				page.graphicContents = new byte[0];
				eaPageStruct[i] = page;
			}
			itransportEA.EAMsgPageData data = new itransportEA.EAMsgPageData();
			if (displayMode == 1) { // Currently show travel time
				data.displayMode = (noOfPage < 3) ? (byte) 1 : (byte) 2; // Show travel time if still have room
				data.toggleMode = 1; // Toggle
			} else { // Currently does not show travel time
				data.displayMode = 2; // No travel time
				data.toggleMode = (noOfPage == 1) ? (byte) 0 : (byte) 1; // Toggle if more than 1 page
			}
			data.eaPageDatSeq = eaPageStruct;

			if (log.isDebugEnabled())
				log.debug(data.toString());
			itransportEA.EAMsgPageDataHelper.insert(ctrlDetail.cmdvalue, data);
		}

		log.debug("IP_Item.changeToEAFormat() End");
	}

	private String changeToEACMDType(String eqtCtrlType) {
		String temp = _ea_types.get(eqtCtrlType);
		if (temp == null) {
			Exception e = new Exception("Not Valid CMD Type:" + eqtCtrlType);
			ErrorHandling.MiscError(e);
			return "";
		} else {
			return temp;
		}
	}

	private void ITCMD(structIPCmd cmd) {
		// do nothing for IT cmd but send ack NOACTION
		replyAckToIW(cmd, EMAS_RC_Base.ACK_NOACTION);
	}

	private int sendCmdToEMAS_Fake(structIPCmd cmd) {
		IP_Logger.logToFile("IP_Item.sendCmdToEMAS_Fake() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd="
				+ cmd.toString());

		// create a unique id for this cmd
		if (isLinkDown(cmd)) {
			IP_Logger.logToFile(
					"IP_Item.sendCmdToEMAS_Fake(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (!isOperational(cmd)) {
			IP_Logger.logToFile(
					"IP_Item.sendCmdToEMAS_Fake(), CMD Will Not Be Sent Out For Non-OPE, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (isTagged(cmd)) { // this cmd is trying to control a tagged equipment, return error
			IP_Logger.logToFile("IP_Item.sendCmdToEMAS_Fake(), CMD Will Not Be Sent Out For Tagged Equip Equip, CMD="
					+ cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		// for checking time out and getting ack from EMAS, we keep ip info in buffer
		IP_CMD_Info ip_cmd = new IP_CMD_Info(_ip_id, _ir_id, _exec_id, _iw_id, cmd);

		// put the cmd in buffer with key of cmd_id
		IP_Logger.logToFile("IP_Item.sendCmdToEMAS_Fake(), putIntoIPCMDBuffer");
		IPHandling.putIntoIPCMDBuffer(ip_cmd.getID(), ip_cmd);

		// and set T3 status
		IP_Logger.logToFile("IP_Item.sendCmdToEMAS_Fake(), controlled");
		T3Handling.controlled(cmd.eqt_site_id, cmd.eqt_ctrl_type);

		// send to EMAS by calling remote control function
		IP_Logger.logToFile("IP_Item.sendCmdToEMAS_Fake(), OE_Remote_Control");
		IP_Logger.logToFile("IP_Item.sendCmdToEMAS_Fake() Ends");

		return GlobalVars.RETURN_SUCCESS;
	}

	private int sendCmdToGlide_Fake(structIPCmd cmd) {
		IP_Logger.logToFile("IP_Item.sendCmdToGlide_Fake() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd="
				+ cmd.toString());

		int site_id;
		try {
			site_id = Integer.parseInt(cmd.eqt_site_id);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
			return GlobalVars.RETURN_FAILED;
		}

		Integer temp = _glide_types.get(cmd.eqt_ctrl_type);
		if (temp != null) {
			String[] param = paramListToArray(cmd.cmd_parameter_list);

			if (TechAlarmHandling.hasGlideEquipFailure(site_id)) {
				IP_Logger.logToFile(
						"IP_Item.sendCmdToGlide_Fake(), CMD Will Not Send For Failed Equipment, Site ID=" + site_id);
			} else {
				switch (temp.intValue()) {
				case SP: // param: split_plan_no|duration
					IP_Logger.logToFile("sendCmdToGlide_Fake(), call CorbaClientGLIDE.OG_setSplitPlanLock()"
							+ ", site_id=" + site_id + ", splitPlan=" + Short.parseShort(param[0]) + ", lockTime="
							+ Short.parseShort(param[1]));
					break;
				case CL: // param: cycle_length|duration
					IP_Logger.logToFile("sendCmdToGlide_Fake(), call CorbaClientGLIDE.OG_setCycleTimeLock()"
							+ ", site_id=" + site_id + ", cycleTime=" + Short.parseShort(param[0]) + ", lockTime="
							+ Short.parseShort(param[1]));
					break;
				case LP: // param: link_plan_no|duration
					IP_Logger.logToFile("sendCmdToGlide_Fake(), call CorbaClientGLIDE.OG_setLinkPlanLock()"
							+ ", site_id=" + site_id + ", linkPlan=" + Short.parseShort(param[0]) + ", offset="
							+ Short.parseShort(param[1]) + "lockTime" + Short.parseShort(param[2]));
					break;
				case OP: // param: offset_plan_no|duration
					IP_Logger.logToFile("sendCmdToGlide_Fake(), call CorbaClientGLIDE.OG_setOffsetPlanLock()"
							+ ", site_id=" + site_id + ", offsetPlan=" + Short.parseShort(param[0]) + ", lockTime="
							+ Short.parseShort(param[2]));
					break;
				case APS: // param: pahse_id|split_change|change_type|duration
					IP_Logger.logToFile("sendCmdToGlide_Fake(), call CorbaClientGLIDE.OG_setActivePhaseSplitLock()"
							+ ", site_id=" + site_id + ", phaseID=" + param[0].charAt(0) + ", splitChange="
							+ Short.parseShort(param[1]) + ", changeType=" + Short.parseShort(param[2]) + ", lockTime="
							+ Short.parseShort(param[2]));
					break;
				default:
					ErrorHandling.MiscError(new Exception("Invalid CMD Type, CMD=" + cmd.toString()));
					replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
					return GlobalVars.RETURN_FAILED;
				} // switch
			}

			// inform IW of the return value of GLIDE remote control
			IP_Logger.logToFile("IP_Item.sendCmdToGlide_Fake(), IP IP=" + _ip_id + ", CMD ID=" + cmd.cmd_id);
			replyAckToIW(cmd, GlobalVars.RETURN_SUCCESS);

			IP_Logger.logToFile("IP_Item.sendCmdToGlide_Fake() End");
			return GlobalVars.RETURN_SUCCESS;
		} // if
		else {
			ErrorHandling.MiscError(new Exception("Invalid CMD Type, CMD=" + cmd.toString()));
			replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private int sendCmdToEMAS(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToEMAS() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		if (isLinkDown(cmd)) {
			log.debug("IP_Item.sendCmdToEMAS(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (!isOperational(cmd)) {
			log.debug("IP_Item.sendCmdToEMAS(), CMD Will Not Be Sent Out For Non-OPE, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (isTagged(cmd)) { // this cmd is trying to control a tagged equipment, return error
			log.debug(
					"IP_Item.sendCmdToEMAS(), CMD Will Not Be Sent Out For Tagged Equip Equip, CMD=" + cmd.toString());
			replyAckToIW(cmd, EMAS_RC_Base.ACK_TAGGED);
			return GlobalVars.RETURN_FAILED;
		}

		// for checking time out and getting ack from EMAS, we keep ip info in buffer
		IP_CMD_Info ip_cmd = new IP_CMD_Info(_ip_id, _ir_id, _exec_id, _iw_id, cmd);

		// put the cmd in buffer with key of cmd_id
		log.debug("IP_Item.sendCmdToEMAS(), putIntoIPCMDBuffer");
		IPHandling.putIntoIPCMDBuffer(ip_cmd.getID(), ip_cmd);

		// and set T3 status
		log.debug("IP_Item.sendCmdToEMAS(), controlled");
		T3Handling.controlled(cmd.eqt_site_id, cmd.eqt_ctrl_type);

		// change cmd control type to emas cmd type
		log.debug("IP_Item.sendCmdToEMAS(), changeToEMASCMDType");

		String control_type = changeToEMASCMDType(cmd.eqt_ctrl_type);

		if (isEmasFullGraphic(cmd.eqt_ctrl_type)) {
			RemoteControl data = new RemoteControl();
			data.equipID = cmd.eqt_site_id;
			data.cmdCode = control_type;

			try {
				changeToEMASFullGraphicFormat(cmd.cmd_parameter_list, data);
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				return GlobalVars.RETURN_FAILED;
			}

			// send to EMAS by calling full graphic remote control function
			log.debug("IP_Item.sendCmdToEMAS(), OE_Full_Graphic_Remote_Control");
			int ret = CorbaClientEMAS.OE_Full_Graphic_Remote_Control(ip_cmd.getID(), data);
			log.debug("IP_Item.sendCmdToEMAS() Ends");
			return ret;
		} else {
			String cmdParam = changeToEMASFormat(cmd.cmd_parameter_list);

			// send to EMAS by calling remote control function
			log.debug("IP_Item.sendCmdToEMAS(), OE_Remote_Control");
			int ret = CorbaClientEMAS.OE_Remote_Control(ip_cmd.getID(), cmd.eqt_site_id, control_type, cmdParam);
			log.debug("IP_Item.sendCmdToEMAS() Ends");
			return ret;
		}

	}

	public static void changeToEMASFullGraphicFormat(String cmd, RemoteControl data) throws Exception {
		log.debug("IP_Item.changeToEMASFullGraphicFormat() Start; cmd str = " + cmd);
		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		int noOfPage = 0;
		if (strList.length != 9) {
			throw new Exception("IP cmd format is invalid: " + cmd + ", strList.length=" + strList.length);
		} else {
			int i = 0;
			// Extract display mode
			String displayMode = strList[i++];

			// Extract toggle mode
			String toggleMode = strList[i++];

			// Extract message priority
			String msgPriority = strList[i++];

			// Extract flash codes
			String flashCodes = strList[i++];
			String[] flashList = flashCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract template ids
			String templateCodes = strList[i++];
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract toggle duration
			String toggleDurations = strList[i++];
			String[] toggleList = toggleDurations.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			String picCodes = strList[i++];
			String[] picList = picCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract color codes
			String colorCodes = strList[i++];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[i++];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			noOfPage = templateList.length;
			if ((noOfPage != colorList.length) || (noOfPage != textList.length)) {
				throw new Exception("IP cmd format invalid. Number of pages do not match with colors and text: " + cmd
						+ "\n pages = " + noOfPage + "\n color = " + colorList.length + "\n text = " + textList.length);
			}

			EMAS_VMS_Page[] emasPageStruct = new EMAS_VMS_Page[noOfPage];

			for (i = 0; i < noOfPage; ++i) {
				EMAS_VMS_Page page = new EMAS_VMS_Page();
				page.PicCode1 = -1;
				page.PicCode2 = -1;
				page.PicCode3 = -1;
				page.PicCode4 = -1;
				page.PicCode5 = -1;
				page.templateId = Short.valueOf(templateList[i]);
				page.pageMode = flashList[i].length() == 0 ? 0 : Short.parseShort(flashList[i]);
				page.toggleTime = Short.parseShort(toggleList[i]);

				// to make sure that we do not send pictoId or any line text for blank message
				VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page.templateId);

				if (template == null) {
					throw new Exception("TemplateID not found in VMS_TEMPLATE_CONFIG=" + page.templateId);
				}

				if (template.no_pic_id > 0) {
					String[] pictoIDs = picList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
					ArrayList<Short> shPictoIDs = new ArrayList<Short>();
					for (int j = 0; j < pictoIDs.length; ++j) {
						if (!pictoIDs[j].equals(""))
							shPictoIDs.add(Short.valueOf(pictoIDs[j]));
					}

					if (template.no_pic_id < shPictoIDs.size()) {
						throw new Exception("Number of PicCodes exceeded for template. template=" + template.no_pic_id
								+ ", picCodeIds= " + shPictoIDs.size());
					}

					for (int j = 0; j < shPictoIDs.size(); ++j) {
						switch (j) {
						case 0:
							page.PicCode1 = shPictoIDs.get(j);
							break;
						case 1:
							page.PicCode2 = shPictoIDs.get(j);
							break;
						case 2:
							page.PicCode3 = shPictoIDs.get(j);
							break;
						case 3:
							page.PicCode4 = shPictoIDs.get(j);
							break;
						case 4:
							page.PicCode5 = shPictoIDs.get(j);
							break;
						}
					}
				}

				if (template.no_line_text > 0) {
					String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
					String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
					if (texts.length != colors.length)
						throw new Exception("Number of text lines and colors do not match: texts=" + texts.length
								+ ", colors=" + colors.length);

					if (template.no_line_text < texts.length) {
						throw new Exception("Number of text lines exceeded for template. template="
								+ template.no_line_text + ", texts= " + texts.length);
					}

					if (template.no_line_text < colors.length) {
						throw new Exception("Number of colors lines exceeded for template. template="
								+ template.no_line_text + ", colors= " + colors.length);
					}

					for (int k = 0; k < texts.length; ++k) {
						switch (k) {
						case 0:
							page.Line1 = texts[k];
							page.LineColor1 = colors[k];
							break;
						case 1:
							page.Line2 = texts[k];
							page.LineColor2 = colors[k];
							break;
						case 2:
							page.Line3 = texts[k];
							page.LineColor3 = colors[k];
							break;
						case 3:
							page.Line4 = texts[k];
							page.LineColor4 = colors[k];
							break;
						case 4:
							page.Line5 = texts[k];
							page.LineColor5 = colors[k];
							break;
						case 5:
							page.Line6 = texts[k];
							page.LineColor6 = colors[k];
							break;
						}
					}
				}

				emasPageStruct[i] = page;
			}

			data.cmdvalue = new EMAS_VMS_Msg();
			data.cmdvalue.displayMode = Short.parseShort(displayMode);
			data.cmdvalue.toggleMode = Short.parseShort(toggleMode);
			data.cmdvalue.msgPriority = Short.parseShort(msgPriority);
			data.cmdvalue.pages = emasPageStruct;

			if (log.isDebugEnabled())
				log.debug(data.toString());
		}

		log.debug("IP_Item.changeToEMASFullGraphicFormat() End");
	}

	private static String[] paramListToArray(String cmd_parameter_list) {
		StringTokenizer st = new StringTokenizer(cmd_parameter_list, "|");
		List<String> list = new LinkedList<String>();
		while (st.hasMoreTokens()) {
			list.add(st.nextToken());
		}
		return list.toArray(new String[0]);
	}

	private int sendCmdToGlide(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToGlide() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		int site_id;
		try {
			site_id = Integer.parseInt(cmd.eqt_site_id);
		} catch (Exception e) {
			replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		Integer temp = _glide_types.get(cmd.eqt_ctrl_type);
		int ret;
		if (temp != null) {
			String[] param = paramListToArray(cmd.cmd_parameter_list);

			if (TechAlarmHandling.hasGlideEquipFailure(site_id)) {
				log.debug("IP_Item.sendCmdToGlide(), CMD Will Not Send For Failed Equipment, Site ID=" + site_id);
				replyAckToIW(cmd, EMAS_RC_Base.ACK_NONOPE);
				ret = GlobalVars.RETURN_FAILED;
			} else {
				switch (temp.intValue()) {
				case SP: // param: split_plan_no|duration
					ret = CorbaClientGLIDE.OG_setSplitPlanLock(site_id, Short.parseShort(param[0]),
							Short.parseShort(param[1])); // lockTime
					break;
				case CL: // param: cycle_length|duration
					ret = CorbaClientGLIDE.OG_setCycleTimeLock(site_id, Short.parseShort(param[0]),
							Short.parseShort(param[1])); // lockTime
					break;
				case LP: // param: link_plan_no|duration
					ret = CorbaClientGLIDE.OG_setLinkPlanLock(site_id, Short.parseShort(param[0]),
							Short.parseShort(param[1]), Short.parseShort(param[2])); // lockTime
					break;
				case OP: // param: offset_plan_no|duration
					ret = CorbaClientGLIDE.OG_setOffsetPlanLock(site_id, Short.parseShort(param[0]),
							Short.parseShort(param[2])); // lockTime
					break;
				case APS: // param: pahse_id|split_change|change_type|duration
					ret = CorbaClientGLIDE.OG_setActivePhaseSplitLock(site_id, param[0].charAt(0),
							Short.parseShort(param[1]), Short.parseShort(param[2]), // changeType,
							Short.parseShort(param[3])); // lockTime
					break;
				default:
					ErrorHandling.MiscError(new Exception("Invalid CMD Type, CMD=" + cmd.toString()));
					replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
					return GlobalVars.RETURN_FAILED;
				} // switch
			}

			// inform IW of the return value of GLIDE remote control
			log.debug("IP_Item.sendCmdToGlide() End, IP IP=" + _ip_id + ", CMD ID=" + cmd.cmd_id
					+ ", Return From Glide=" + ret);
			replyAckToIW(cmd, ret);
			return GlobalVars.RETURN_SUCCESS;

		} // if
		else {
			ErrorHandling.MiscError(new Exception("Invalid CMD Type, CMD=" + cmd.toString()));
			replyAckToIW(cmd, EMAS_RC_Base.ACK_INVALIDE);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private void replyAckToIW(structIPCmd cmd, int retCode) {
		log.debug("IP_Item.replyAckToIW() Start, IW=" + _iw_id + ", IR ID=" + _ir_id + ", IP ID=" + _ip_id + ", CMD ID="
				+ cmd.cmd_id + ", Ret=" + retCode);
		IP_CMD_Info.replyAckToIW(_iw_id, _ir_id, _ip_id, _exec_id, cmd.cmd_id, retCode);
		log.debug("IP_Item.replyAckToIW() End, IW=" + _iw_id + ", IR ID=" + _ir_id + ", IP ID=" + _ip_id + ", CMD ID="
				+ cmd.cmd_id);
	}

	public void informIW() {
		// when OI get an IP from DEM, inform IW
		log.debug("IP_Item.informIW() Start For IR ID=" + _ir_id + ", IP ID=" + _ip_id + ", IW ID=" + _iw_id);
		CorbaClientIWs.OC_IP(_iw_id, _ir_id, _ip_id, _cmds, _glideRelatedIPFlag);
		IP_WithGlideCmd data = new IP_WithGlideCmd(_ir_id, _ip_id, _glideRelatedIPFlag);
		CorbaEventChannel.notifyIPWithGlideCmd(data);
		log.debug("IP_Item.informIW() End For IR ID=" + _ir_id + ", IP ID=" + _ip_id + ", IW ID=" + _iw_id);
	}

	public void sendToDEM() {
		// when IW want to activate an IP, tell DEM
		if (GlobalVars.isPlatformMode()) {
			log.debug("IP_Item.sendToDEM() Start For IR ID=" + _ir_id + ", IP ID=" + _ip_id);
			CorbaClientDEM.OD_Activated_IP(_ir_id, _ip_id, _issue_date, _cmds);
			log.debug("IP_Item.sendToDEM() End For IR ID=" + _ir_id + ", IP ID=" + _ip_id);
		}
	}

	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Inference_Plan_Item\n");
		sb.append("\nir=");
		sb.append(_ir_id);
		sb.append("\n_ap_id=");
		sb.append(_ip_id);
		sb.append("\n_gen_date=");

		if (_cmds == null) {
			sb.append("\nInference_Plan_Cmd[] _cmd=null\n");
		} else {
			for (int i = 0; i < _cmds.length; i++) {
				sb.append(_cmds[i].toString());
			}
		}
		return sb.toString();
	}

	public void saveToDB() {
		try {
			DB_IP.delete(_ir_id, _ip_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		try {
			DB_IP.save(_ir_id, _ip_id, _glideRelatedIPFlag, _issue_date, _cmds);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void updateDB() {
		try {
			DB_IP.update(_ir_id, _ip_id, _cmds);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public IP_Item(int ir_id, int ip_id, String iw_id, int glideRelatedIPFlag, structIPCmd[] cmd) {
		_ir_id = ir_id;
		_ip_id = ip_id;
		_iw_id = iw_id;
		_glideRelatedIPFlag = glideRelatedIPFlag;

		_cmds = cmd;
		_exec_id = "";
		_issue_date = System.currentTimeMillis();
	}

//	public static void main(String[] args) {
//		try {
//			String temp;
//			String msg = "0,0,DO NOT STOP VEH,IN TUNNEL"; // tmd
//			temp = changeToIFMFormat("antmd_vs25", msg);
//
//			msg = "0,0"; // asi(TSD)
//			temp = changeToIFMFormat("asasi_a8401", msg);
//
//			msg = "0,0,SLE(BKE),KEEP RIGHT"; // vms
//			temp = changeToIFMFormat("amvms_v5194", msg);
//			msg = "0,0,,"; // vms
//			temp = changeToIFMFormat("amvms_v5194", msg);
//
//			msg = "SPEED,LIMIT,80 KPH"; // ted
//			temp = changeToIFMFormat("abted_vs31", msg);
//
//			msg = "0,"; // ttd
//			temp = changeToIFMFormat("aattd_v4327", msg);
//			log.info(temp);
//		} catch (Exception e) {
//			log.error(e);
//		}
//
//	}

	private int sendCmdToST(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToST() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		if (isLinkDown(cmd)) {
			log.debug("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.toString());
			return GlobalVars.RETURN_FAILED;
		}
		// else if (!isOperational(cmd)) {
		// log.debug("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out For Non-OPE, CMD="
		// + cmd.toString());
		// return GlobalVars.RETURN_FAILED;
		// / }
		else if (isTagged(cmd)) { // this cmd is trying to control a tagged equipment, return error
			log.debug("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out For Tagged Equip Equip, CMD=" + cmd.toString());
			return GlobalVars.RETURN_FAILED;
		}

		// change cmd control type to ST cmd type
		log.debug("IP_Item.sendCmdToST(), changeToSTCMDType");
		String control_type = changeToSTCMDType(cmd.eqt_ctrl_type);

		String[] equipIDList = new String[1];
		String[] cmdCodeList = new String[1];
		String[] ctrlValueList = new String[1];
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();

		equipIDList[0] = cmd.eqt_site_id;
		cmdCodeList[0] = control_type;
		ctrlValueList[0] = cmd.cmd_parameter_list;

		// for checking time out and getting ack from EMAS, we keep ip info in buffer
		IP_CMD_Info ip_cmd = new IP_CMD_Info(_ip_id, _ir_id, _exec_id, _iw_id, cmd);
		// put the cmd in buffer with key of cmd_id, ver 6.21 by H.B.
		log.debug("IP_Item.sendCmdToST(), putIntoIPCMDBuffer");
		IPHandling.putIntoIPCMDBuffer(ip_cmd.getID(), ip_cmd);

		log.debug("IP_Item.sendCmdToST(), OS_Remote_Control");
		// int ret = CorbaClientST.OS_Remote_Control(getExecID(),equipIDList,
		// cmdCodeList,ctrlValueList, retList);
		int ret = CorbaClientST.OS_Remote_Control(ip_cmd.getID(), equipIDList, cmdCodeList, ctrlValueList, retList);

		log.debug("IP_Item.sendCmdToST(), OS_Remote_Control, Ends");
		// replyAckToIW(cmd, ret);

		// inform IW of the return value of ST remote control
		log.debug("IP_Item.sendCmdToST() End, IP IP=" + _ip_id + ", CMD ID=" + cmd.cmd_id + ", Return From ST=" + ret);

		return GlobalVars.RETURN_SUCCESS;

	}

	private int sendCmdToST_Fake(structIPCmd cmd) {
		log.debug("IP_Item.sendCmdToST() Start, IR ID=" + _ir_id + ", IP IP=" + _ip_id + ", cmd=" + cmd.toString());

		if (isLinkDown(cmd)) {
			log.debug("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.toString());
			return GlobalVars.RETURN_FAILED;
		}
		// else if (!isOperational(cmd)) {
		// log.debug("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out For Non-OPE, CMD="
		// + cmd.toString());
		// return GlobalVars.RETURN_FAILED;
		// / }
		else if (isTagged(cmd)) { // this cmd is trying to control a tagged equipment, return error
			log.debug("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out For Tagged Equip Equip, CMD=" + cmd.toString());
			return GlobalVars.RETURN_FAILED;
		}

		log.debug("IP_Item.sendCmdToST(), OS_Remote_Control");
		log.debug("IP_Item.sendCmdToST() Ends");

		return GlobalVars.RETURN_SUCCESS;

	}

	private static boolean isEmasFullGraphic(String equipId) {
		if (equipId.equals("TTP") || equipId.equals("TEP") || equipId.equals("TIP") || equipId.equals("TSP")
				|| equipId.equals("TIC")) {
			return true;
		} else {
			return false;
		}
	}
}
