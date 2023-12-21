package itransport.oim.oie.ap;

import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.APCmdListHolder;
import itransport.AP_Struct;
import itransport.AP_Struct_ListHolder;
import itransport.structAPCmd;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.ir.IR_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.pp.PP_Item;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.utils.run.Sched;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The implementation of AP handling logic goes here
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class APHandling {
	public static final byte AP_RECEIVE_TIME_OUT = -5; // 6
	public static final byte AP_MERGE_TIME_OUT = -5; // 7;

	private static short _ap_manual1 = 0; // Status of EMAS KB server 1, default
	// 0 (not running)
	private static short _ap_manual2 = 0; // Status of EMAS KB server 2, default
	// 0 (not running)

	private static String _ap_server1 = "ccapp_sdscctkb"; // EMAS KB server 1
	private static String _ap_server2 = "ccapp_sdscetkb"; // EMAS KB server 2

	private static Logger log = Logger.getLogger(APHandling.class);

	// when there is no plan for an els, EMAS will send an ap with ID="",
	// EMAS Interface translate this "" as -1 to indicate this situation
	public static final int AP_INVALIDE_ID = -1;

	// all ap come for els1, but the ap for els2 not come yet
	private static AP_Merge_Buffer _merge_buffer1 = new AP_Merge_Buffer();

	// all ap come for els2, but the ap for els1 not come yet
	private static AP_Merge_Buffer _merge_buffer2 = new AP_Merge_Buffer();

	// all els id1 waiting for ap
	private static AP_Waiting_Buffer _waiting_buffer1 = new AP_Waiting_Buffer();

	// all els id2 waiting for ap
	private static AP_Waiting_Buffer _waiting_buffer2 = new AP_Waiting_Buffer();

	// hold msg come for els id1, untill an END msg got
	private static AP_Receiving_Buffer _receiving_buffer1 = new AP_Receiving_Buffer();

	// hold msg come for els id2, untill an END msg got
	private static AP_Receiving_Buffer _receiving_buffer2 = new AP_Receiving_Buffer();

	// this buffer to hold all AP successfully got from EMAS
	private static AP_Buffer _ap_buffer = new AP_Buffer();

	// this buffer to hold all ap cmd sent to emas when implementation, so we
	// can know if some cmd timeout
	private static AP_CMD_Buffer _ap_cmd_buffer = AP_CMD_Buffer.getInstance();

	/**
	 * an els1 need ap (when an ir created or updated), call this function
	 * 
	 * @param els_id1 int
	 * @param ir_id   int
	 * @return int
	 */
	public static int RequestAP_ELS1(int els_id1, int ir_id) {
		log.info("APHandling.RequestAP_ELS1() For ELS ID1=" + els_id1);
		int ret = CorbaClientEMAS.OE_APRequest(els_id1);
		if (ret == GlobalVars.RETURN_SUCCESS) {
			_waiting_buffer1.addWaitingELS_ID(els_id1, ir_id);
		} else {
			log.error("IR_Item.RequestAP_ELS1() Send To EMAS Failed For ELS ID1=" + els_id1 + ", IR ID=" + ir_id);
		}
		return ret;
	}

	/**
	 * an els2 need ap (when an ir created or updated), call this function
	 * 
	 * @param els_id2 int
	 * @param ir_id   int
	 * @return int
	 */
	public static int RequestAP_ELS2(int els_id2, int ir_id) {
		log.info("APHandling.RequestAP_ELS2() For ELS ID2=" + els_id2);
		int ret = CorbaClientEMAS.OE_APRequest(els_id2);
		if (ret == GlobalVars.RETURN_SUCCESS) {
			_waiting_buffer2.addWaitingELS_ID(els_id2, ir_id);
		} else {
			log.error("APHandling.RequestAP_ELS2() Send To EMAS Failed For ELS ID2=" + els_id2 + ", IR ID=" + ir_id);
		}
		return ret;
	}

	/**
	 * AP start msg got from EMAS, OIE ready to receive successive message of this
	 * AP
	 * 
	 * @param elsID      int
	 * @param apID       int
	 * @param numControl short
	 * @param numFax     short
	 * @param numPaging  short
	 * @param numPhone   short
	 */
	public static void AP_Start(int elsID, int apID, short numControl, short numFax, short numPaging, short numPhone) {
		log.info("APHandling.AP_Start() For ELS ID=" + elsID + ", AP ID=" + apID);
		// check if it is in els 1 buffer
		int ir_id = _waiting_buffer1.remove(elsID);
		if (ir_id != IR_Item.INVALIDE_IR_ID) {
			// the els id1 is in waiting list, now its ap started
			AP_Start1(elsID, apID, ir_id, numControl, numFax, numPaging, numPhone);
			return;
		}

		// see if it is in els 2 buffer
		ir_id = _waiting_buffer2.remove(elsID);
		if (ir_id != IR_Item.INVALIDE_IR_ID) {
			// the els id2 is in waiting list, now its ap started
			AP_Start2(elsID, apID, ir_id, numControl, numFax, numPaging, numPhone);
			return;
		} else {
			Exception e = new Exception("ELS ID Not Found In Waiting Buffer, ELS ID=" + elsID);
			ErrorHandling.MiscError(e);
		}
	}

	private static void AP_Start1(int elsID, int apID, int ir_id, short numControl, short numFax, short numPaging,
			short numPhone) {
		log.debug("APHandling.AP_Start1() For ELS ID=" + elsID + ", AP ID=" + apID);
		if (apID != AP_INVALIDE_ID) {
			try {
				_receiving_buffer1.start(elsID, apID, ir_id, numControl, numFax, numPaging, numPhone);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} else { // no plan for this els id1
			AP_Msg_Wrapper msg = new AP_Msg_Wrapper(elsID, apID, ir_id, (short) 0, (short) 0, (short) 0, (short) 0);
			handleAP_End1(msg);
		}
	}

	private static void AP_Start2(int elsID, int apID, int ir_id, short numControl, short numFax, short numPaging,
			short numPhone) {
		log.debug("APHandling.AP_Start2() For ELS ID=" + elsID + ", AP ID=" + apID);
		if (apID != AP_INVALIDE_ID) {
			try {
				_receiving_buffer2.start(elsID, apID, ir_id, numControl, numFax, numPaging, numPhone);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} else { // no plan for this els id2
			AP_Msg_Wrapper msg = new AP_Msg_Wrapper(elsID, apID, ir_id, (short) 0, (short) 0, (short) 0, (short) 0);
			handleAP_End2(msg);
		}
	}

	/**
	 * FAX msg got from EMAS
	 * 
	 * @param elsID int
	 * @param apID  int
	 * @param cmd   structAPCmd
	 */
	public static void AP_Msg_Fax(int elsID, int apID, structAPCmd cmd) {
		log.info("APHandling.AP_Msg_Fax For ELS ID=" + elsID + ", AP ID=" + apID);
		if (_receiving_buffer1.contains(elsID, apID)) {
			try {
				_receiving_buffer1.addFax(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id1 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else if (_receiving_buffer2.contains(elsID, apID)) {
			try {
				_receiving_buffer2.addFax(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id2 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else {
			log.warn("APHandling.AP_Msg(), No ELS ID And AP ID Found In Receiving Buffer, ELS ID=" + elsID + ", AP ID="
					+ apID);
		}
	}

	/**
	 * Page msg got from EMAS
	 * 
	 * @param elsID int
	 * @param apID  int
	 * @param cmd   structAPCmd
	 */
	public static void AP_Msg_Page(int elsID, int apID, structAPCmd cmd) {
		log.info("APHandling.AP_Msg_Page For ELS ID=" + elsID + ", AP ID=" + apID);
		if (_receiving_buffer1.contains(elsID, apID)) {
			try {
				_receiving_buffer1.addPage(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id1 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else if (_receiving_buffer2.contains(elsID, apID)) {
			try {
				_receiving_buffer2.addPage(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id2 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else {
			log.warn("APHandling.AP_Msg(), No ELS ID And AP ID Found In Receiving Buffer, ELS ID=" + elsID + ", AP ID="
					+ apID);
		}
	}

	/**
	 * Phone msg got from EMAS
	 * 
	 * @param elsID int
	 * @param apID  int
	 * @param cmd   structAPCmd
	 */
	public static void AP_Msg_Phone(int elsID, int apID, structAPCmd cmd) {
		log.info("APHandling.AP_Msg_Phone For ELS ID=" + elsID + ", AP ID=" + apID);
		if (_receiving_buffer1.contains(elsID, apID)) {
			try {
				_receiving_buffer1.addPhone(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id1 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else if (_receiving_buffer2.contains(elsID, apID)) {
			try {
				_receiving_buffer2.addPhone(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id2 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else {
			log.warn("APHandling.AP_Msg(), No ELS ID And AP ID Found In Receiving Buffer, ELS ID=" + elsID + ", AP ID="
					+ apID);
		}
	}

	/**
	 * Ctrl msg got from EMAS
	 * 
	 * @param elsID int
	 * @param apID  int
	 * @param cmd   structAPCmd
	 */
	public static void AP_Msg_Ctrl(int elsID, int apID, structAPCmd cmd) {
		log.info("APHandling.AP_Msg_Ctrl For ELS ID=" + elsID + ", AP ID=" + apID);
		if (_receiving_buffer1.contains(elsID, apID)) {
			try {
				_receiving_buffer1.addCtrl(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id1 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else if (_receiving_buffer2.contains(elsID, apID)) {
			try {
				_receiving_buffer2.addCtrl(elsID, apID, cmd);
			} catch (Exception e) {
				// error means there is not an els id2 in receiving buffer
				ErrorHandling.MiscError(e);
			}
		} else {
			log.warn("APHandling.AP_Msg(), No ELS ID And AP ID Found In Receiving Buffer, ELS ID=" + elsID + ", AP ID="
					+ apID);
		}
	}

	/**
	 * ap end msg got from EMAS
	 * 
	 * @param elsID int
	 * @param apID  int
	 */
	public static void AP_End(int elsID, int apID) {
		log.info("APHandling.AP_End For ELS ID=" + elsID + ", AP ID=" + apID);
		if (_receiving_buffer1.contains(elsID, apID)) {
			try {
				AP_Msg_Wrapper msg = _receiving_buffer1.end(elsID, apID);
				if (!msg.verify()) {
					log.debug("AP Rejected, Wrong Msg Number, " + msg.getNumInfo());
					msg.sendRejectAll();
					return;
				} else {
					handleAP_End1(msg);
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} else if (_receiving_buffer2.contains(elsID, apID)) {
			try {
				AP_Msg_Wrapper msg = _receiving_buffer2.end(elsID, apID);
				if (!msg.verify()) {
					log.error("AP Rejected, Wrong Msg Number, " + msg.getNumInfo());
					msg.sendRejectAll();
					return;
				} else {
					handleAP_End2(msg);
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} else {
			log.warn("APHandling.AP_End(), No ELS ID And AP ID Found For In Receiving Buffer, ELS ID=" + elsID
					+ ", AP ID=" + apID);
		}
	}

	// an ap got for els1, see if there is an ap exists in merge buffer for its
	// els2
	private static void handleAP_End1(AP_Msg_Wrapper msg1) {
		log.debug("APHandling.handleAP_End1()");
		int ir_id = msg1.getIRID();
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);

		if (ir_item == null) {
			Exception e = new Exception("No IR Found In IR Buffer For IR ID=" + ir_id);
			ErrorHandling.MiscError(e);
			return;
		}

		int els_id2 = ir_item.getELSID2();
		if (els_id2 != IR_Item.INVALID_ELS_ID) { // there is an els id2 for
			// this els id1
			log.debug("ELS ID1=" + ir_item.getELSID1() + ", ELS ID2=" + els_id2);
			AP_Msg_Wrapper msg2 = _merge_buffer2.remove(els_id2);
			if (msg2 != null) {
				AP_Item ap_item = new AP_Item(ir_id, ir_item.getIW_ID(), msg1.getELSID(), msg1.getAPID(),
						msg1.getCmdList(), msg2.getELSID(), msg2.getAPID(), msg2.getCmdList());
				gotAP(ap_item, ir_item);
			} else { // this ir has an els2 but not found in merge buffer, we
				// have to wait
				msg1.resetTime();
				_merge_buffer1.add(msg1);
			}
		} else { // no els id2 for this els id1, so we got it
			AP_Item ap_item = new AP_Item(ir_id, ir_item.getIW_ID(), msg1.getELSID(), msg1.getAPID(), msg1.getCmdList(),
					IR_Item.INVALID_ELS_ID, AP_INVALIDE_ID, new structAPCmd[0]);
			gotAP(ap_item, ir_item);
		}
	}

	// an ap got for els2, see if there is an ap exists in merge buffer for its
	// els1
	private static void handleAP_End2(AP_Msg_Wrapper msg2) {
		log.debug("APHandling.handleAP_End2()");
		int ir_id = msg2.getIRID();
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item == null) {
			Exception e = new Exception("No IR Found In IR Buffer For IR ID=" + ir_id);
			ErrorHandling.MiscError(e);
			return;
		}

		int els_id1 = ir_item.getELSID1();
		AP_Msg_Wrapper msg1 = _merge_buffer1.remove(els_id1);
		if (msg1 != null) {
			// ok, 2 ap got, we can notify IW now
			AP_Item ap_item = new AP_Item(ir_id, ir_item.getIW_ID(), msg1.getELSID(), msg1.getAPID(), msg1.getCmdList(),
					msg2.getELSID(), msg2.getAPID(), msg2.getCmdList());
			gotAP(ap_item, ir_item);
		} else {
			// we have to wait for ap2
			msg2.resetTime();
			_merge_buffer2.add(msg2);
		}
	}

	// ap got for both els1 and els2
	private static void gotAP(AP_Item ap_item, IR_Item ir_item) {
		log.debug("APHandling.gotAP(), AP Item=" + ap_item.toString());
		_ap_buffer.add(ap_item);

		// update ifm status
		if (ap_item.noPlan()) { // this time no plan
			if (hasPlan(ir_item.getIR_ID())) { // but for this IR, there is a
				// valid plan, so this is no
				// update
				ir_item.setIFM_Status(IPHandling.IP_NO_UPDATE);
				ap_item.informIW();
				ir_item.sendIPExceptionMsgToAllCCMs(IPHandling.IP_NO_UPDATE);
			} else { // for this IR, there is no plan, so this is real no plan
				ir_item.setIFM_Status(IPHandling.IP_NO_PLAN);
				ap_item.informIW();
				ir_item.sendIPExceptionMsgToAllCCMs(IPHandling.IP_NO_PLAN);
			}
		} else {
			ap_item.setStatus();
			ir_item.setIFM_Status(IPHandling.IP_READY);
			ap_item.informIW();
			// then broadcast to all IW that the IR status is changed (AP ready)
			ir_item.sendIPReadyMsgToAllCCMs();
		}
	}

	public static void putIntoAPCMDBuffer(String cmd_id, AP_CMD_Info ap_cmd) {
		_ap_cmd_buffer.add(cmd_id, ap_cmd);
	}

	// if a cmd_id is part of an AP, this fucntion return true
	public static boolean isAPCommand(String cmd_id) {
		return _ap_cmd_buffer.exists(cmd_id);
	}

	/**
	 * when get an ack from CCS for a cmd (this cmd must be part of an AP)
	 * 
	 * @param cmd_id   String
	 * @param ack_code int
	 * @return int
	 */
	public static int handleCCSAck(String cmd_id, int ack_code) {
		log.info("APHandling.handleCCSAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		AP_CMD_Info ap_cmd = _ap_cmd_buffer.get(cmd_id);
		if (ap_cmd != null) {
			ap_cmd.setCCSAck(ack_code);
			if (ap_cmd.isAcknowleged()) {
				log.debug("APHandling.handleCCSAck(), To Call replyToIW() With Ack Code=" + ack_code);
				ap_cmd.saveAckStatus();
				_ap_cmd_buffer.delete(cmd_id);
				ap_cmd.replyToIW();

				ap_cmd.saveAckMonitor();

			}
			return GlobalVars.RETURN_FAILED;
		} else { // this shouldn't happen
			log.error("APHandling.handleCCSAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * when get an ack from FELS for a cmd (this cmd must be part of an IP)
	 * 
	 * @param cmd_id   String
	 * @param ack_code int
	 * @return int
	 */
	public static int handleFELSAck(String cmd_id, int ack_code) {
		log.info("APHandling.handleFELSAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		AP_CMD_Info ap_cmd = _ap_cmd_buffer.get(cmd_id);
		if (ap_cmd != null) {
			ap_cmd.setFELSAck(ack_code);
			if (ap_cmd.isAcknowleged()) {
				log.info("APHandling.handleFELSAck(), To Call replyToIW() With Ack Code=" + ack_code);
				ap_cmd.saveAckStatus();
				_ap_cmd_buffer.delete(cmd_id);
				ap_cmd.replyToIW();

				ap_cmd.saveAckMonitor();

			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.error("APHandling.handleFELSAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * when get an ack from ST for a cmd (this cmd must be part of an IP)
	 * 
	 * @param cmd_id   String
	 * @param ack_code int
	 * @return int
	 */
	public static int handleSTAck(String cmd_id, int ack_code) {
		log.info("APHandling.handleSTAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		AP_CMD_Info ap_cmd = _ap_cmd_buffer.get(cmd_id);
		if (ap_cmd != null) {
			ap_cmd.setSTAck(ack_code);
			if (ap_cmd.isAcknowleged()) {
				log.info("APHandling.handleSTAck(), To Call replyToIW() With Ack Code=" + ack_code);
				ap_cmd.saveAckStatus();
				_ap_cmd_buffer.delete(cmd_id);
				ap_cmd.replyToIW_ST();
			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.error("APHandling.handleSTAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * IW operator choose to activate an AP
	 * 
	 * @param user_profile UserProfile
	 * @param ir_id        int
	 * @param exec_id      String
	 * @param ap_id1       int
	 * @param cmd_list1    structAPCmd[]
	 * @param ap_id2       int
	 * @param cmd_list2    structAPCmd[]
	 * @return int
	 */
	public static int handleAPActivate(UserProfile user_profile, int ir_id, String exec_id, int ap_id1,
			structAPCmd[] cmd_list1, int ap_id2, structAPCmd[] cmd_list2) {
		log.info("APHandling.handleAPActivate(), IR ID=" + ir_id + ", AP ID1=" + ap_id1 + ", AP ID2=" + ap_id2);
		log.debug("CMD List1=");
		for (int i = 0; i < cmd_list1.length; i++) {
			log.debug(cmd_list1[i].toString());

		}
		log.debug("CMD List2=");
		for (int i = 0; i < cmd_list2.length; i++) {
			log.debug(cmd_list2[i].toString());

		}
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item == null) {
			log.error("APHandling.handleAPActivate(), IR Not Found In IR Buffer For IR ID=" + ir_id);
			return GlobalVars.RETURN_FAILED;
		}

		AP_Item ap_item = new AP_Item(ir_id, ir_item.getIW_ID(), ir_item.getELSID1(), ap_id1, cmd_list1,
				ir_item.getELSID2(), ap_id2, cmd_list2);

		AP_Item old_ap_item = _ap_buffer.get(ap_item.getID());

		if (old_ap_item == null) {
			log.error("APHandling.handleAPActivate(), AP Not Found In AP Buffer For IR ID=" + ir_id + ", AP ID1="
					+ ap_id1 + ", AP ID2=" + ap_id2);
			return GlobalVars.RETURN_FAILED;
		}

		ir_item.setUserProfile(user_profile);

		// replace old AP by the updated AP (the cmd list maybe updated by IW
		// user)
		_ap_buffer.replace(ap_item);
		// get most updated status
		ap_item.setStatus();
		// begin to execute the AP in background
		ap_item.exec(user_profile.getIwID(), exec_id);

		// update ifm status
		ir_item.setIFM_Status(IPHandling.IP_EXECUTED);

		// inform CCM
		ir_item.sendIPExecuteMsgToAllCCMs();
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * when an AP request for an IR timeout, inform IW
	 * 
	 * @param ir_id int
	 */
	public static void informIWAPTimeout(int ir_id) {
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item != null) {
			UserProfile user_profile = ir_item.getUserProfile();
			CorbaClientIWs.OC_AP(user_profile.getIwID(), ir_id, ir_item.getELSID1(), IPHandling.IP_TIME_OUT,
					new structAPCmd[0], ir_item.getELSID2(), IPHandling.IP_TIME_OUT, new structAPCmd[0]);
			// update ifm status
			ir_item.setIFM_Status(IPHandling.IP_TIME_OUT);
			ir_item.sendIRKeyToAllCCMs();
		} else {
			Exception e = new Exception("IR Not Found For IR ID=" + ir_id);
			ErrorHandling.MiscError(e);
		}
	}

	/**
	 * Inform IW timeout when AP comes too slow
	 * 
	 * @param ir_id int
	 */
	public static void informIWAPReceiveTimeout(int ir_id) {
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item != null) {
			UserProfile user_profile = ir_item.getUserProfile();
			CorbaClientIWs.OC_AP(user_profile.getIwID(), ir_id, ir_item.getELSID1(), AP_RECEIVE_TIME_OUT,
					new structAPCmd[0], ir_item.getELSID2(), AP_RECEIVE_TIME_OUT, new structAPCmd[0]);

			ir_item.setIFM_Status(AP_RECEIVE_TIME_OUT);
			ir_item.sendIRKeyToAllCCMs();
		} else {
			Exception e = new Exception("IR Not Found For IR ID=" + ir_id);
			ErrorHandling.MiscError(e);
		}
	}

	/**
	 * inform IW timeout when AP started but the end message comes too slow
	 * 
	 * @param ir_id int
	 */
	public static void informIWAPMergeTimeout(int ir_id) {
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item != null) {
			UserProfile user_profile = ir_item.getUserProfile();
			CorbaClientIWs.OC_AP(user_profile.getIwID(), ir_id, ir_item.getELSID1(), AP_MERGE_TIME_OUT,
					new structAPCmd[0], ir_item.getELSID2(), AP_MERGE_TIME_OUT, new structAPCmd[0]);

			ir_item.setIFM_Status(AP_MERGE_TIME_OUT);
			ir_item.sendIRKeyToAllCCMs();
		} else {
			Exception e = new Exception("IR Not Found For IR ID=" + ir_id);
			ErrorHandling.MiscError(e);
		}
	}

	private static AP_Struct[] getAPList1(int ir_id) {
		AP_Item[] ap_item = _ap_buffer.getAll(ir_id);
		AP_Struct[] ret = new AP_Struct[ap_item.length];
		for (int i = 0; i < ap_item.length; i++) {
			ret[i] = new AP_Struct(ap_item[i].get_elsID1(), ap_item[i].get_apID1(), ap_item[i].getCMDList1());
		}
		return ret;
	}

	private static AP_Struct[] getAPList2(int ir_id) {
		AP_Item[] ap_item = _ap_buffer.getAll(ir_id);
		AP_Struct[] ret = new AP_Struct[ap_item.length];
		for (int i = 0; i < ap_item.length; i++) {
			ret[i] = new AP_Struct(ap_item[i].get_elsID2(), ap_item[i].get_apID2(), ap_item[i].getCMDList2());
		}
		return ret;
	}

	public static int getAPList(UserProfile user_profile, int ir_id, AP_Struct_ListHolder ap_list1,
			AP_Struct_ListHolder ap_list2) {
		ap_list1.value = getAPList1(ir_id);
		ap_list2.value = getAPList2(ir_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	public static void finishIR(int ir_id, int els_id1, int els_id2) {
		_ap_buffer.finishIR(ir_id);

		_merge_buffer1.remove(els_id1);
		_merge_buffer2.remove(els_id2);

		_waiting_buffer1.remove(els_id1);
		_waiting_buffer2.remove(els_id2);

		_receiving_buffer1.remove(els_id1);
		_receiving_buffer2.remove(els_id2);
	}

	public static void schedule() {
		int apSleepLen = Configs.getAPSleepLength();

		Sched.getInstance().scheduleAtFixedRate(new SchedJob() {

			@Override
			public void exec() {
				int apReqTimeout = Configs.getAPRequestTimeoutLength();
				int apRecvTimeout = Configs.getAPReceiveTimeoutLength();
				int apMergeTimeout = Configs.getAPMergeTimeoutLength();

				try {
					_waiting_buffer1.checkTimeout(apReqTimeout);
					_waiting_buffer2.checkTimeout(apReqTimeout);

					_receiving_buffer1.checkTimeout(apRecvTimeout);
					_receiving_buffer2.checkTimeout(apRecvTimeout);

					_merge_buffer1.checkTimeout(apMergeTimeout);
					_merge_buffer2.checkTimeout(apMergeTimeout);
				} catch (Exception e) {
					ErrorHandling.MiscError(e);
				}
			}
		}, apSleepLen * 1000, apSleepLen * 1000);
	}

	public static int getAPList(int ir_id, int ap_id1, APCmdListHolder cmd_list1, int ap_id2,
			APCmdListHolder cmd_list2) {
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item != null) {
			String id = AP_Item.getID(ir_id, ap_id1, ap_id2);
			AP_Item ap_item = _ap_buffer.get(id);
			if (ap_item != null) {
				cmd_list1.value = ap_item.getCMDList1();
				cmd_list2.value = ap_item.getCMDList2();
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error("No AP Found In Buffer For IR ID=" + ir_id + ", AP ID1=" + ap_id1 + ", AP ID2=" + ap_id2);
			}
		} else {
			log.error("No IR Found In Buffer For IR ID=" + ir_id);

		}
		cmd_list1.value = new structAPCmd[0];
		cmd_list2.value = new structAPCmd[0];
		return GlobalVars.RETURN_FAILED;
	}

	public static int APCmdStatusRefresh(int ir_id, APCmdListHolder cmd_list1, APCmdListHolder cmd_list2) {
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item != null) {
			AP_Item.setStatus(cmd_list1.value, cmd_list2.value);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error("No IR Found In Buffer For IR ID=" + ir_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * ap auto or manual comes from RT attribute
	 * 
	 * @param eqt_id String
	 * @param status short
	 */
	public static void APManual(String eqt_id, short status) {
		if (_ap_server1.equals(eqt_id)) {
			_ap_manual1 = status;
			if (isAPAvaiable()) {
				CorbaEventChannel.notifyAPManualSwitch((short) 1);
			} else {
				CorbaEventChannel.notifyAPManualSwitch((short) 0);
			}
		} else if (_ap_server2.equals(eqt_id)) {
			_ap_manual2 = status;
			if (isAPAvaiable()) {
				CorbaEventChannel.notifyAPManualSwitch((short) 1);
			} else {
				CorbaEventChannel.notifyAPManualSwitch((short) 0);
			}
		}
	}

	/**
	 * EMAS has 2 server running for AP, any server of these 2 is runing should AP
	 * considered available
	 * 
	 * @return boolean
	 */
	public static boolean isAPAvaiable() {
		return _ap_manual1 == 1 || _ap_manual2 == 1; // 1--running, 0--stop
	}

	/**
	 * ST Link up considered available
	 * 
	 * @return boolean
	 */
	public static boolean isAPAvaiable_ST() {
		return SystemStatusHandling.isSTStatusGood();
	}

	/**
	 * EA Link up considered available
	 * 
	 * @return boolean
	 */
	public static boolean isAPAvaiable_EA() {
		return SystemStatusHandling.isEAStatusGood();
	}

	private static boolean hasPlan(int ir_id) {
		return _ap_buffer.hasPlan(ir_id);
	}

	// an ap got for els1, see if there is an ap exists in merge buffer for its
	// els2
	public static int handleAP_ST(int ir_id) {
		log.info("APHandling.handleAP_ST(), ir_id=" + ir_id);

		int ret = GlobalVars.RETURN_FAILED;

		IR_Item ir_item = IRHandling.getIR_Item(ir_id);

		if (ir_item == null) {
			Exception e = new Exception("No IR Found In IR Buffer For IR ID=" + ir_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		itransport.ActionPlan_STHolder ap = new itransport.ActionPlan_STHolder();

		int els_id1 = ir_item.getELSID1();

		int els_id2 = ir_item.getELSID2();
		if (els_id2 != IR_Item.INVALID_ELS_ID) { // there is an els id2 for
			// this els id1
			log.debug("ELS ID1=" + ir_item.getELSID1() + ", ELS ID1=" + els_id1);

		} else { // no els id2 for this els id1, so we got it

			ir_item.updateELSIDsToDB();
			ir_item.informIWsELSIDs();

			ret = CorbaClientST.OS_AP_Request(els_id1, ap);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				return GlobalVars.RETURN_FAILED;
			}

			List<structAPCmd> list = new LinkedList<structAPCmd>();
			if (ap.value == null && ap.value.cmdlist == null) {
				log.warn("Empty cmd list returned !");
			} else {
				for (int i = 0; i < ap.value.cmdlist.length; i++) {
					structAPCmd cmd = new structAPCmd();
					cmd.eqt_ope_status = "";
					cmd.eqt_tagging_status = "";
					cmd.cmd_status = "";

					cmd.sys_id = PP_Item.CMD_TYPE_ST;
					// cmd.eqt_ctrl_type = ap.value.cmdlist[i].equipType ;
					cmd.eqt_ctrl_type = ap.value.cmdlist[i].cmdCode;
					cmd.eqt_site_id = ap.value.cmdlist[i].equipID;
					cmd.cmd_parameter_list = ap.value.cmdlist[i].cmdValue;
					cmd.req_id = "";
					list.add(cmd);

				}
			}
			structAPCmd[] cmdList = (list.toArray(new structAPCmd[0]));
			AP_Item ap_item = new AP_Item(ir_id, ir_item.getIW_ID(), Integer.parseInt(ap.value.stIncidentID),
					ap.value.PlanID, cmdList, IR_Item.INVALID_ELS_ID, AP_INVALIDE_ID, new structAPCmd[0]);
			gotAP(ap_item, ir_item);
		}

		return ret;

	}

}
