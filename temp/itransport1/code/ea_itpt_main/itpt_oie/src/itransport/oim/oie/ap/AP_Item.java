package itransport.oim.oie.ap;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.structAPCmd;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.pp.PP_Item;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.utils.run.Runn;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This class represents an AP comes from EMAS
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class AP_Item implements Runnable {
	private static Logger log = Logger.getLogger(AP_Item.class);

	public static final String CMD_TYPE_DELAY = "cckbd_delay";
	public static final String CMD_TYPE_PAGE = "PAGE";
	public static final String CMD_TYPE_FAX = "FAX";
	public static final String CMD_TYPE_PHONE = "PHONE";

	public static final String CMD_TYPE_ST_LUS = "DISP_ASP";
	public static final String CMD_TYPE_ST_VMS = "DISP_AH_MSG";
	public static final String CMD_TYPE_ST_DLY = "SET_DLY";

	private static Set<String> _it_types = new HashSet<String>();
	static {
		_it_types.add(CMD_TYPE_PAGE);
		_it_types.add(CMD_TYPE_FAX);
		_it_types.add(CMD_TYPE_PHONE);

		_it_types.add(CMD_TYPE_ST_LUS);
		_it_types.add(CMD_TYPE_ST_VMS);
		_it_types.add(CMD_TYPE_ST_DLY);
	}

	private String _iw_id;
	private int _ir_id;
	private String _exec_id;

	private final int _ap_id1;
	private final int _els_id1;
	structAPCmd[] _cmd1;

	private final int _ap_id2;
	private final int _els_id2;
	structAPCmd[] _cmd2;

	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("IR ID=");
		sb.append(_ir_id);
		sb.append("\n");

		sb.append("Exec ID=");
		sb.append(_exec_id);
		sb.append("\n");

		sb.append("AP ID=");
		sb.append(_ap_id1);
		sb.append("\n");

		sb.append("ELS ID1=");
		sb.append(_els_id1);
		sb.append("\n");

		sb.append("CMD List1=");
		sb.append("\n");
		for (int i = 0; i < _cmd1.length; i++) {
			sb.append(_cmd1[i]);
			sb.append("\n");
		}

		sb.append("AP ID2=");
		sb.append(_ap_id2);
		sb.append("\n");

		sb.append("ELS ID2=");
		sb.append(_els_id2);
		sb.append("\n");

		sb.append("CMD List2=");
		sb.append("\n");
		for (int i = 0; i < _cmd2.length; i++) {
			sb.append(_cmd2[i]);
			sb.append("\n");
		}
		return sb.toString();
	}

	public String getID() {
		return AP_Item.getID(_ir_id, _ap_id1, _ap_id2);
	}

	public static String getID(int ir_id, int ap_id1, int ap_id2) {
		StringBuffer sb = new StringBuffer();
		sb.append(ir_id);
		sb.append("_");

		sb.append(ap_id1);
		sb.append("_");

		sb.append(ap_id2);
		return sb.toString();
	}

	public int get_elsID1() {
		return _els_id1;
	}

	public int get_elsID2() {
		return _els_id2;
	}

	public int get_irID() {
		return _ir_id;
	}

	public void set_irID(int ir_id) {
		_ir_id = ir_id;
	}

	public int get_apID1() {
		return _ap_id1;
	}

	public int get_apID2() {
		return _ap_id2;
	}

	// private String getIWID() throws Exception {
	// IR_Item ir_item = IRHandling.getIR_Item(_ir_id);
	// if (ir_item != null) {
	// UserProfile user_profile = ir_item.getUserProfile();
	// return user_profile.getIwID();
	// }
	// else {
	// Exception e = new Exception("No IR Item Found In Buffer For IR ID=" +
	// _ir_id);
	// throw e;
	// }
	// }

	public void informIW() {
		// when OI get an IP from DEM, inform IW
		log.info("AP_Item.informIW() For IR ID=" + _ir_id + "ELS ID1=" + _els_id1 + ", ELS ID2=" + _els_id2);
		CorbaClientIWs.OC_AP(_iw_id, _ir_id, _els_id1, _ap_id1, _cmd1, _els_id2, _ap_id2, _cmd2);
		log.info("AP_Item.informIW() End");
	}

	public boolean noPlan() {
		return _ap_id1 == APHandling.AP_INVALIDE_ID && _ap_id2 == APHandling.AP_INVALIDE_ID;
	}

	public structAPCmd[] getCMDList1() {
		setStatus(_cmd1);
		return _cmd1;
	}

	public structAPCmd[] getCMDList2() {
		setStatus(_cmd2);
		return _cmd2;
	}

	public static void setStatus(structAPCmd[] cmd1, structAPCmd[] cmd2) {
		setStatus(cmd1);
		setStatus(cmd2);
	}

	public void setStatus() {
		setStatus(_cmd1);
		setStatus(_cmd2);
	}

	private static void setStatus(structAPCmd[] cmd) {
		// for equipment status, use the buffer containing current status
		// equipment; for site status, use database table SITE_PLAN_STATUS*/
		// for an un-healthy equipemnt or a tagged equipment, set the
		// status="OU" if it is un-operational
		for (int i = 0; i < cmd.length; i++) {
			if (cmd[i].cmd_status.length() != 2) {
				log.warn("Warning, Wrong CMD Status Will Be Set To \"OA\", CMD=" + cmd[i].toString().replace("\n", ""));
				cmd[i].cmd_status = "OA";
			}
			if (isDelayCMD(cmd[i])) {
				; // no status for delay cmd
			} else if (isEMASCMD(cmd[i])) {
				if (!SystemStatusHandling.isEMASStatusGood()) {
					cmd[i].cmd_status = "OL";
				} else {
					if (cmd[i].cmd_status.endsWith("L")) {
						cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "A";

					}
					cmd[i].eqt_ope_status = RTAttribute_OPE_Buffer.getOpeStatus(cmd[i].eqt_site_id);
					cmd[i].eqt_tagging_status = TaggingHandling.getTaggingValue(cmd[i].eqt_site_id);

					if (RTAttribute_OPE_Buffer.isOperational(cmd[i].eqt_site_id)
							&& TechAlarmHandling.hasEMASAlarm(cmd[i].eqt_site_id)) {
						cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "T";

					} else if (!RTAttribute_OPE_Buffer.isOperational(cmd[i].eqt_site_id)
							|| TaggingHandling.isTagged(cmd[i].eqt_site_id)
							|| TechAlarmHandling.hasEMASAlarm(cmd[i].eqt_site_id)) {
						cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "U";
					} else {
						if (cmd[i].cmd_status.endsWith("U")) {
							cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "A";
						}
					}
				}
			} else if (isSTCMD(cmd[i])) {
				if (!SystemStatusHandling.isSTStatusGood()) {
					cmd[i].cmd_status = "OL";
				} else {
					if (cmd[i].cmd_status.endsWith("L")) {
						cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "A";

					}
					// cmd[i].eqt_ope_status =
					// RTAttribute_OPE_Buffer.getOpeStatus(cmd[i].eqt_site_id);
					cmd[i].eqt_tagging_status = TaggingHandling.getTaggingValue(cmd[i].eqt_site_id);

					// if
					// (!RTAttribute_OPE_Buffer.isOperational(cmd[i].eqt_site_id)
					// || TaggingHandling.isTagged(cmd[i].eqt_site_id) ||
					if (TaggingHandling.isTagged(cmd[i].eqt_site_id)
							|| TechAlarmHandling.hasSTAlarm(cmd[i].eqt_site_id)) {
						cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "U";
					} else {
						if (cmd[i].cmd_status.endsWith("U")) {
							cmd[i].cmd_status = cmd[i].cmd_status.charAt(0) + "A";
						}
					}
				}
			} // for short tunnel

			else if (isITCMD(cmd[i])) {
				// do nothing
			} else {
				Exception e = new Exception("Wrong cmd type, cmd=" + cmd[i].toString());
				ErrorHandling.MiscError(e);
			}
		}
	}

	public void exec(String iw_id, String execID) {
		_iw_id = iw_id;
		_exec_id = execID;
		Runn.run(this);
	}

	@Override
	public void run() {
		try {
			run1();
			run2();
		} catch (Exception e) {
			log.error("Error:", e);
		}
	}

	private void run1() {
		log.debug("AP_Item.run1(), CMD1 Len=" + _cmd1.length);
		// begin to execute the cmd one by one
		for (int i = 0; i < _cmd1.length; i++) {
			// log.debug("AP_Item.run1(), CMD1="+_cmd1[i].toString());
			if (isDelayCMD(_cmd1[i])) {
				delayCMD(_els_id1, _ap_id1, _cmd1[i]);
			} else if (isEMASCMD(_cmd1[i])) {
				sendCmdToEMAS_ELS1(_cmd1[i]);
			}

			else if (isSTCMD(_cmd1[i])) {
				sendCmdToST_ELS1(_cmd1[i]);
			} // for short tunnel

			else if (isITCMD(_cmd1[i])) {
				sendAckForITCmd_ELS1(_cmd1[i]);
			} else {
				Exception e = new Exception("Wrong CMD Type Found, CMD=" + _cmd1[i].toString());
				ErrorHandling.MiscError(e);
			}
		} // for
	}

	private void run2() {
		log.debug("AP_Item.run2(), CMD2 Len=" + _cmd2.length);
		// begin to execute the cmd one by one
		for (int i = 0; i < _cmd2.length; i++) {
			// log.debug("AP_Item.run2(), CMD2="+_cmd2[i].toString());
			if (isDelayCMD(_cmd2[i])) {
				delayCMD(_els_id2, _ap_id2, _cmd2[i]);
			} else if (isEMASCMD(_cmd2[i])) {
				sendCmdToEMAS_ELS2(_cmd2[i]);
			} else if (isSTCMD(_cmd2[i])) {
				sendCmdToST_ELS2(_cmd2[i]);
			} // for short tunnel
			else if (isITCMD(_cmd2[i])) {
				sendAckForITCmd_ELS2(_cmd2[i]);
			} else {
				Exception e = new Exception("Wrong CMD Type Found, CMD=" + _cmd2[i].toString());
				ErrorHandling.MiscError(e);
			}
		} // for
	}

	private void sendAckForITCmd_ELS1(structAPCmd cmd) {
		// if(isAccepted_Original(cmd))
		sendAPAck("A", _els_id1, _ap_id1, cmd.req_id); // send ack to EMAS for
														// IT cmd
	}

	private void sendAckForITCmd_ELS2(structAPCmd cmd) {
		// if(isAccepted_Original(cmd))
		sendAPAck("A", _els_id2, _ap_id2, cmd.req_id); // send ack to EMAS for
														// IT cmd
	}

	// For delay cmd, sleep for specific number of seconds
	private int delayCMD(int els_id, int ap_id, structAPCmd cmd) {
		if (isRejected_Original(cmd)) {
			return sendAPAck("R", els_id, ap_id, cmd.req_id);
		} else if (isAccepted_Original(cmd)) {
			delay(cmd);
			return sendAPAck("A", els_id, ap_id, cmd.req_id);
		} else if (isAccepted_Modified(cmd)) {
			delay(cmd);
			return sendAPAck("M", els_id, ap_id, cmd.req_id);
		} else if (isAccepted_New(cmd)) {
			delay(cmd);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.info("IP_Item.delayCMD(), CMD Skipped For Status=" + cmd.cmd_status);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	private static void delay(structAPCmd cmd) {
		log.debug("AP_Item.delay()");
		try {
			int seconds = Integer.parseInt(cmd.cmd_parameter_list);
			Thread.sleep(seconds * 1000);
		} catch (java.lang.NumberFormatException e) {
			ErrorHandling.MiscError(e);
		} catch (InterruptedException ex) {
			// ignore
		}
	}

	public static boolean isDelayCMD(structAPCmd cmd) {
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

	public static boolean isEMASCMD(structAPCmd cmd) {
		return !_it_types.contains(cmd.eqt_ctrl_type) && (PP_Item.CMD_TYPE_EMAS.equals(cmd.sys_id))
				&& (cmd.eqt_site_id.length() >= 5) && (cmd.eqt_site_id.indexOf("_") != -1);
	}

	public static boolean isSTCMD(structAPCmd cmd) {
		return cmd.sys_id.equals(PP_Item.CMD_TYPE_ST) && _it_types.contains(cmd.eqt_ctrl_type);
	}

	public static boolean isITCMD(structAPCmd cmd) {
		return _it_types.contains(cmd.eqt_ctrl_type) && PP_Item.CMD_TYPE_EMAS.equals(cmd.sys_id); // PP_Item.CMD_TYPE_IT.equals(cmd.sys_id);
	}

	private int sendCmdToEMAS_ELS1(structAPCmd cmd) {
		log.debug("AP_Item.sendCmdToEMAS_ELS1()");
		return sendCmdToEMAS(_iw_id, _ir_id, _els_id1, _ap_id1, _exec_id, cmd);
	}

	private int sendCmdToST_ELS1(structAPCmd cmd) {
		log.debug("AP_Item.sendCmdToST_ELS1()");
		return sendCmdToST(_iw_id, _ir_id, _els_id1, _ap_id1, _exec_id, cmd);
	}

	private int sendCmdToEMAS_ELS2(structAPCmd cmd) {
		log.debug("AP_Item.sendCmdToEMAS_ELS2()");
		return sendCmdToEMAS(_iw_id, _ir_id, _els_id2, _ap_id2, _exec_id, cmd);
	}

	private int sendCmdToST_ELS2(structAPCmd cmd) {
		log.debug("AP_Item.sendCmdToST_ELS2()");
		return sendCmdToST(_iw_id, _ir_id, _els_id2, _ap_id2, _exec_id, cmd);
	}

	private static int sendCmdToEMAS(String iw_id, int ir_id, int els_id, int ap_id, String exec_id, structAPCmd cmd) {
		log.info("AP_Item.sendCmdToEMAS(), cmd=" + cmd.cmd_id);
		// create a unique id for this cmd
		// the return value from emas will return asynchronously from EMAS ack
		// msg
		if (isLinkDown(cmd)) {
			log.warn("IP_Item.sendCmdToEMAS(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.cmd_id);
			CorbaClientIWs.OC_Reply_AP_Command(iw_id, els_id, ap_id, exec_id, cmd.cmd_id, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		} else if (!isOperational(cmd)) {
			log.warn("IP_Item.sendCmdToEMAS(), CMD Will Not Be Sent Out For Non-OPE, CMD=" + cmd.cmd_id);
			CorbaClientIWs.OC_Reply_AP_Command(iw_id, els_id, ap_id, exec_id, cmd.cmd_id, EMAS_RC_Base.ACK_NONOPE);
			// none ope equipment still need ack back to emas (rejected)
			sendAPAck("R", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		} else if (isTagged(cmd)) { // this cmd is trying to control a tagged
									// equipment, return error
			log.warn("IP_Item.sendCmdToEMAS(), CMD Will Not Be Sent Out For Tagged Equip, CMD=" + cmd.cmd_id);
			CorbaClientIWs.OC_Reply_AP_Command(iw_id, els_id, ap_id, exec_id, cmd.cmd_id, EMAS_RC_Base.ACK_TAGGED);
			sendAPAck("R", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		} else if (isRejected_Original(cmd)) { // OR
			return sendAPAck("R", els_id, ap_id, cmd.req_id);
		} else if (isAccepted_Original(cmd)) { // OA
			sendRemoteControl(iw_id, els_id, ap_id, exec_id, cmd);
			return sendAPAck("A", els_id, ap_id, cmd.req_id);
		} else if (isAccepted_Modified(cmd)) { // MA
			sendRemoteControl(iw_id, els_id, ap_id, exec_id, cmd);
			return sendAPAck("M", els_id, ap_id, cmd.req_id);
		} else if (isAccepted_New(cmd)) { // NA
			return sendRemoteControl(iw_id, els_id, ap_id, exec_id, cmd);
		} else if (isRejected_New(cmd)) { // NR
			return GlobalVars.RETURN_SUCCESS; // do nothing
		} else {
			log.info("IP_Item.sendCmdToEMAS(), CMD Skipped For CMD Status=" + cmd.cmd_status);
			return sendAPAck("R", els_id, ap_id, cmd.req_id);
		}
	}

	private static int sendCmdToST(String iw_id, int ir_id, int els_id, int ap_id, String exec_id, structAPCmd cmd) {
		log.info("AP_Item.sendCmdToST(), cmd=" + cmd.cmd_id);
		// create a unique id for this cmd
		// the return value from emas will return asynchronously from ST ack msg
		if (isLinkDown(cmd)) {
			log.warn("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out While Link Down, CMD=" + cmd.cmd_id);
			CorbaClientIWs.OC_Reply_AP_Command(iw_id, els_id, ap_id, exec_id, cmd.cmd_id, EMAS_RC_Base.ACK_NONOPE);
			return GlobalVars.RETURN_FAILED;
		}
		/*
		 * else if (!isOperational(cmd)) { log.debug(
		 * "IP_Item.sendCmdToST(), CMD Will Not Be Sent Out For Non-OPE, CMD=" +
		 * cmd.toString()); CorbaClientIWs.OC_Reply_AP_Command(iw_id, els_id, ap_id,
		 * exec_id, cmd.cmd_id, EMAS_RC_Base.ACK_NONOPE); //none ope equipment still
		 * need ack back to (rejected) // sendAPAck("R", els_id, ap_id, cmd.req_id);
		 * return GlobalVars.RETURN_FAILED; }
		 */
		else if (isTagged(cmd)) { // this cmd is trying to control a tagged
									// equipment, return error
			log.warn("IP_Item.sendCmdToST(), CMD Will Not Be Sent Out For Tagged Equip, CMD=" + cmd.cmd_id);
			CorbaClientIWs.OC_Reply_AP_Command(iw_id, els_id, ap_id, exec_id, cmd.cmd_id, EMAS_RC_Base.ACK_TAGGED);
			// sendAPAck("R", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		} else if (isRejected_Original(cmd)) { // OR
			// return sendAPAck("R", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		} else if (isAccepted_Original(cmd)) { // OA
			sendRemoteControlST(iw_id, els_id, ap_id, exec_id, cmd);
			// return sendAPAck("A", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		} else if (isAccepted_Modified(cmd)) { // MA
			sendRemoteControlST(iw_id, els_id, ap_id, exec_id, cmd);
			// return sendAPAck("M", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		} else if (isAccepted_New(cmd)) { // NA
			return sendRemoteControlST(iw_id, els_id, ap_id, exec_id, cmd);
		} else if (isRejected_New(cmd)) { // NR
			return GlobalVars.RETURN_SUCCESS; // do nothing
		} else {
			log.info("IP_Item.sendCmdToST(), CMD Skipped For CMD Status=" + cmd.cmd_status);
			// return sendAPAck("R", els_id, ap_id, cmd.req_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int sendRemoteControl(String iw_id, int els_id, int ap_id, String exec_id, structAPCmd cmd) {
		// for checking time out and getting ack from EMAS, we keep ip info in
		// buffer
		AP_CMD_Info ap_cmd = new AP_CMD_Info(ap_id, els_id, exec_id, iw_id, cmd);

		// put the cmd in buffer with key of cmd_id
		APHandling.putIntoAPCMDBuffer(ap_cmd.getID(), ap_cmd);
		return CorbaClientEMAS.OE_Remote_Control(ap_cmd.getID(), cmd.eqt_site_id, cmd.eqt_ctrl_type,
				cmd.cmd_parameter_list);
	}

	private static int sendRemoteControlST(String iw_id, int els_id, int ap_id, String exec_id, structAPCmd cmd) {
		// for checking time out and getting ack from ST, we keep ip info in
		// buffer
		AP_CMD_Info ap_cmd = new AP_CMD_Info(ap_id, els_id, exec_id, iw_id, cmd);

		// put the cmd in buffer with key of cmd_id
		APHandling.putIntoAPCMDBuffer(ap_cmd.getID(), ap_cmd);

		String[] equipIDList = new String[1];
		String[] cmdCodeList = new String[1];
		String[] ctrlValueList = new String[1];
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();

		equipIDList[0] = cmd.eqt_site_id;
		cmdCodeList[0] = cmd.eqt_ctrl_type;
		ctrlValueList[0] = cmd.cmd_parameter_list;

		int ret = CorbaClientST.OS_Remote_Control(ap_cmd.getID(), equipIDList, cmdCodeList, ctrlValueList, retList);

		return ret;
	}

	public static int sendAPAck(String ack, int els_id, int ap_id, String request_id) {
		log.info("AP_Item.sendAPAck(), ack=" + ack + ", ELS ID=" + els_id + ", AP ID=" + ap_id + ", Req ID="
				+ request_id);
		return CorbaClientEMAS.OE_APAck(ap_id, els_id, request_id, ack);
	}

	private static boolean isRejected_Original(structAPCmd cmd) {
		// cmd status indicates a cmd is accepted or rejected by IW user.
		// it can be one of: OA;OR;MA;MR;NA;NR (O-original M-modified, N-New,
		// R-Rejected, A-Accept)
		return cmd.cmd_status.equals("OR");
	}

	private static boolean isAccepted_Original(structAPCmd cmd) {
		// cmd status indicates a cmd is accepted or rejected by IW user.
		// it can be one of: OA;OR;MA;MR;NA;NR (O-original M-modified, N-New,
		// R-Rejected, A-Accept)
		return cmd.cmd_status.equals("OA");
	}

	private static boolean isAccepted_New(structAPCmd cmd) {
		// cmd status indicates a cmd is accepted or rejected by IW user.
		// it can be one of: OA;OR;MA;MR;NA;NR (O-original M-modified, N-New,
		// R-Rejected, A-Accept)
		return cmd.cmd_status.equals("NA");
	}

	private static boolean isRejected_New(structAPCmd cmd) {
		return cmd.cmd_status.equals("NR");
	}

	private static boolean isLinkDown(structAPCmd cmd) {
		return cmd.cmd_status.endsWith("L");
	}

	private static boolean isAccepted_Modified(structAPCmd cmd) {
		// cmd status indicates a cmd is accepted or rejected by IW user.
		// it can be one of: OA;OR;MA;MR;NA;NR (O-original M-modified, N-New,
		// R-Rejected, A-Accept)
		return cmd.cmd_status.equals("MA");
	}

	private static boolean isTagged(structAPCmd cmd) {
		// see if the equipment in this cmd is tagged
		return TaggingHandling.isTagged(cmd.eqt_site_id);
	}

	private static boolean isOperational(structAPCmd cmd) {
		// see if the equipment id in this cmd is tagged
		return RTAttribute_OPE_Buffer.isOperational(cmd.eqt_site_id);
	}

	public AP_Item(int ir_id, String iw_id, int els_id1, int ap_id1, structAPCmd[] cmd1, int els_id2, int ap_id2,
			structAPCmd[] cmd2) {
		_ir_id = ir_id;
		_ap_id1 = ap_id1;
		_els_id1 = els_id1;
		_cmd1 = cmd1;

		_ap_id2 = ap_id2;
		_els_id2 = els_id2;
		_cmd2 = cmd2;

		_iw_id = iw_id;
		_exec_id = "";
	}
}
