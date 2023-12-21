package itransport.oim.oie.ip;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.IPCmdListHolder;
import itransport.IP_Struct;
import itransport.structIPCmd;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.his.DB_His_IP;
import itransport.oim.oie.db.ope.DB_IP;
import itransport.oim.oie.db.ope.DB_TEM_Status;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.ir.IR_Item;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Implementation of IP handling logic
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

public class IPHandling {
	private static Logger log = Logger.getLogger(IPHandling.class);
	// all possible status of inference generated action plan.
	public static final byte IP_NO_REQUEST = 0;
	public static final byte IP_REQUEST_IN_PROGRESS = 1;
	public static final byte IP_READY = 2;
	public static final byte IP_EXECUTED = 3;

	public static final byte IP_NO_UPDATE = -4;
	public static final byte IP_TIME_OUT = -5;

	public static final byte IP_NO_PLAN = -6;
	public static final byte IP_NOT_AVAILABLE = -9;
	public static final byte IP_MANUAL_MODE = -10;

	// this buffer to hold all IP come from DEM. When a IR finished, remove all
	// IP of this IR
	private static IP_Buffer _ip_buffer = IP_Buffer.getInstance();

	// IP buffer to hold cmd infomation for all cmds of activated IPs, so when
	// an ACK
	// msg back from EMAS, we know which IP it belongs to and if there is a
	// time-out
	private static IP_CMD_Buffer _ip_cmd_buffer = IP_CMD_Buffer.getInstance();

	/**
	 * An IP is generated and passed back to OIE by Inference via DEM
	 * 
	 * @param ir_id              int
	 * @param ip_id              int
	 * @param cmd                structIPCmd[]
	 * @param glideRelatedIPFlag int
	 * @return boolean
	 */
	public static boolean handleIPFromDEM(int ir_id, int ip_id, itransport.structIPCmd[] cmd, int glideRelatedIPFlag) {
		// 8.5.2.10 OI engine receives a new inference plan from DEM
		log.debug("IPHandling.handleIPFromDEM(), IR ID=" + ir_id + ", IP ID=" + ip_id + ", GlideRelatedIPFlag="
				+ glideRelatedIPFlag);
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);

		if (ir_item == null) {
			log.debug("IPHandling.handleIPFromDEM(), IR Not Found In IR Buffer For IR ID=" + ir_id);
			return false;
		}

		// to find which IW created the IR
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(ir_item.getUserID());
		if (user_profile == null) {
			log.debug("IPHandling.handleIPFromDEM(), No User Profile Found for IR ID=" + ir_id + ",IP ID=" + ip_id);
			return false;
		}

		for (int i = 0; i < cmd.length; i++) {
			cmd[i].ack = EMAS_RC_Base.ACK_NOVALUE; // Nov. 26, 2004, Chen Gang,
													// set default value
		}

		IP_Item ip_item = new IP_Item(ir_id, ip_id, user_profile.getIwID(), glideRelatedIPFlag, cmd);
		// then broadcast to all IW that the IR status is changed (IP ready)
		if (ip_id > 0) { // the IP is valide, broadcast to all IWs

			// if there is no plan in buffer for this ir id (this aybe the first
			// valide IP)
			if (!_ip_buffer.hasPlan(ir_id)) {
				ip_item.setDefaultAction();

				// set status of each cmd
			}
			ip_item.setStatus();

			// sends the plan to the IW (who owns the IR)
			ip_item.informIW();

			// save the IP to buffer and database
			_ip_buffer.add(ip_item);
			if (!ir_item.isSimulated()) {
				ip_item.saveToDB();

			}
			ir_item.setIFM_Status(IPHandling.IP_READY);
			ir_item.sendIPReadyMsgToAllCCMs();
		} else { // else ip is an error code, broadcaset to all IWs
			// sends the plan to the IW (who owns the IR)
			ip_item.informIW();

			// dy
			// remove IR from waiting buffer
			_ip_buffer.remove(ip_item);
			// dy

			ir_item.setIFM_Status((byte) ip_id);
			ir_item.sendIPExceptionMsgToAllCCMs((short) ip_id);
		}
		return true;
	}

	/**
	 * An IW operator choose to implement an IP
	 * 
	 * @param user_profile UserProfile
	 * @param irID         int
	 * @param ipID         int
	 * @param execID       String
	 * @param cmd_list     structIPCmd[]
	 * @return int
	 */
	public static int handleIPActivate(UserProfile user_profile, int irID, int ipID, java.lang.String execID,
			itransport.structIPCmd[] cmd_list) {
		// 8.5.2.11 OI engine receives an activated inference plan from CCM
		log.info("handleIPActivate() Start, IR ID=" + irID + ", IP ID=" + ipID + ", exec ID=" + execID
				+ ", cmd_list.length=" + cmd_list.length);
		IR_Item ir_item = IRHandling.getIR_Item(irID);
		if (ir_item == null) {
			log.warn("IPHandling.handleIPActivate(), IR Not Found In IR Buffer For IR ID=" + irID);
			return GlobalVars.RETURN_FAILED;
		}

		for (int i = 0; i < cmd_list.length; i++) {
			cmd_list[i].ack = EMAS_RC_Base.ACK_NOVALUE; // Nov. 26, 2004, Chen
														// Gang, set default
														// value
		}

		IP_Item ip_item = new IP_Item(irID, ipID, user_profile.getIwID(), -1, cmd_list);
		IP_Item old_ip_item = _ip_buffer.get(ip_item.getID());

		if (old_ip_item == null) {
			log.warn("IPHandling.handleIPActivate(), IP Not Found In IP Buffer For IP ID=" + ipID
					+ ", create and save old IP Plan");
			old_ip_item = createOldIpForActivateWithoutExistingIp(user_profile, ir_item, irID, ipID, cmd_list);
		}

		ip_item.setGlideRelatedIPFlag(old_ip_item.getGlideRelatedIPFlag());
		ir_item.setUserProfile(user_profile);

		// replace old IP by the updated IP (the cmd list maybe updated by IW
		// user) in buffer and database
		_ip_buffer.add(ip_item);
		if (!ir_item.isSimulated()) {
			ip_item.updateDB();
		}

		// added for KPE, Sep. 09, 2005, Chen Gang
		/*
		 * ver 6.25 -> i-transport IR which impact KPE will send to KPE before send
		 * recommendation action sent to KPE
		 */

		if (ip_item.containsKPECmd()) {
			if (!IRHandling.hasSentToKPE(ir_item)) {
				IRHandling.sendToKPE(ir_item);
			}
		}
		// added for KPE, Sep. 09, 2005, End

		// put into executing buffer for ack persistance--Chen Gang, Nov. 24,
		// 2004
		IP_Executing_Buffer.add(user_profile.getIwID(), execID, ip_item);

		// begin to execute the IP in background
		boolean changeRejectedTAStatus = false;
		ip_item.setStatus(changeRejectedTAStatus);
		ip_item.exec(execID);

		// log IP Cmd
		ip_item.logIPCmd(user_profile, ir_item.getIR());
		// tell DEM
		ip_item.sendToDEM();

		// inform CCM
		ir_item.setIFM_Status(IPHandling.IP_EXECUTED);
		ir_item.sendIPExecuteMsgToAllCCMs();

		log.info("handleIPActivate() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * Create old IP when user is activating brand new custom IP plan
	 * 
	 * @param user_profile
	 * @param irID
	 * @param ipID
	 * @param cmd_list
	 * @return
	 */
	private static IP_Item createOldIpForActivateWithoutExistingIp(UserProfile user_profile, IR_Item ir_item, int irID,
			int ipID, itransport.structIPCmd[] cmd_list) {
		IP_Item oldIpItem = null;

		oldIpItem = new IP_Item(irID, ipID, user_profile.getIwID(), 0, cmd_list);

		oldIpItem.setDefaultAction();
		oldIpItem.setStatus();

		_ip_buffer.add(oldIpItem);
		if (!ir_item.isSimulated()) {
			oldIpItem.saveToDB();
		}

		return oldIpItem;
	}

	/**
	 * every command executed of every IP is put into IP_CMD_Buffer, so we can kown
	 * if it is timeout, if an ACK from EMAS is for which IP cmd, and so we know
	 * which IW we should reply to.
	 * 
	 * @param cmd_id String
	 * @param ip_cmd IP_CMD_Info
	 */
	public static void putIntoIPCMDBuffer(String cmd_id, IP_CMD_Info ip_cmd) {
		_ip_cmd_buffer.add(cmd_id, ip_cmd);
	}

	// if a cmd_id is part of an IP, this fucntion return true
	public static boolean isIPCommand(String cmd_id) {
		return _ip_cmd_buffer.exists(cmd_id);
	}

	// when get an ack from CCS for a cmd (this cmd must be part of an IP)
	public static int handleCCSAck(String cmd_id, int ack_code) {
		log.debug("IPHandling.handleCCSAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		IP_CMD_Info ip_cmd = _ip_cmd_buffer.get(cmd_id);
		if (ip_cmd != null) {
			ip_cmd.setCCSAck(ack_code);
			if (ip_cmd.isAcknowleged()) {
				log.debug("IPHandling.handleCCSAck(), To Call replyToIW() With Ack Code=" + ack_code);
				_ip_cmd_buffer.delete(cmd_id);
				ip_cmd.replyAckToIW();

				ip_cmd.saveAckMonitor();

			}
			return GlobalVars.RETURN_FAILED;
		} else { // this shouldn't happen
			log.error("IPHandling.handleCCSAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// when get an ack from FELS for a cmd (this cmd must be part of an IP)
	public static int handleFELSAck(String cmd_id, int ack_code) {
		log.debug("IPHandling.handleFELSAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		IP_CMD_Info ip_cmd = _ip_cmd_buffer.get(cmd_id);
		if (ip_cmd != null) {
			ip_cmd.setFELSAck(ack_code);
			if (ip_cmd.isAcknowleged()) {
				log.debug("IPHandling.handleFELSAck(), To Call replyToIW() With Ack Code=" + ack_code);
				_ip_cmd_buffer.delete(cmd_id);
				ip_cmd.replyAckToIW();

				ip_cmd.saveAckMonitor();

			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.error("IPHandling.handleFELSAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// when get an ack from ST for a cmd (this cmd must be part of an IP)
	public static int handleSTAck(String cmd_id, int ack_code) {
		log.debug("IPHandling.handleSTAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		IP_CMD_Info ip_cmd = _ip_cmd_buffer.get(cmd_id);
		if (ip_cmd != null) {
			ip_cmd.setSTAck(ack_code);
			if (ip_cmd.isAcknowleged()) {
				log.debug("IPHandling.handleSTAck(), To Call replyToIW() With Ack Code=" + ack_code);
				_ip_cmd_buffer.delete(cmd_id);
				ip_cmd.replyAckToIW_ST();
			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.error("IPHandling.handleSTAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// added by yaoli for handling IP for EA
	public static int handleEAAck(String cmd_id, int ack_code) {
		log.debug("IPHandling.handleEAAck(), CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		IP_CMD_Info ip_cmd = _ip_cmd_buffer.get(cmd_id);
		if (ip_cmd != null) {
			ip_cmd.setEAAck(ack_code);
			if (ip_cmd.isAcknowleged()) {
				log.debug("IPHandling.handleEAAck()1, To Call replyToIW() With Ack Code=" + ack_code);
				_ip_cmd_buffer.delete(cmd_id);
				ip_cmd.replyAckToIW_EA();
			} else {
				log.debug("IPHandling.handleEAAck()2");
			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.error("IPHandling.handleEAAck(), CMD ID Not Found For CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// end of adding

	/**
	 * return an IP array to a given IR ID for IW to show IP list in IR detail
	 * window.
	 * 
	 * @param ir_id int
	 * @return IP_Struct[]
	 */
	public static IP_Struct[] getIPList(int ir_id) {
		IP_Item[] ip_item = _ip_buffer.getAll(ir_id);
		IP_Struct[] ret = new IP_Struct[ip_item.length];
		for (int i = 0; i < ip_item.length; i++) {
			ret[i] = new IP_Struct(ir_id, ip_item[i].getIP_ID(), ip_item[i].getGlideRelatedIPFlag(),
					ip_item[i].getIssue_Date(), ip_item[i].getCMDList());
		}
		return ret;
	}

	/**
	 * return an IP array to a given historical IR ID for IW to show IP list in
	 * historical IR detail window.
	 * 
	 * @param ir_id int
	 * @return IP_Struct[]
	 */
	public static IP_Struct[] getHistIPList(int ir_id) {
		try {
			return DB_His_IP.retrieve(ir_id);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new IP_Struct[0];
		}
	}

	// when an IP request for an IR timeout, inform IW
	public static void informIWIPTimeout(Integer[] ir_id) {
		for (int i = 0; i < ir_id.length; i++) {
			IR_Item ir_item = IRHandling.getIR_Item(ir_id[i].intValue());
			if (ir_item != null) {
				UserProfile user_profile = ir_item.getUserProfile();
				log.debug("IPHandling.informIWIPTimeout(), IP Request Time Out Found For IR ID=" + ir_id[i]);
				CorbaClientIWs.OC_IP(user_profile.getIwID(), ir_id[i].intValue(), IP_TIME_OUT, new structIPCmd[0], -1);
				ir_item.setIFM_Status(IP_TIME_OUT);
				ir_item.sendIPExceptionMsgToAllCCMs(IP_TIME_OUT);
			} else {

				String str = new String();
				for (int j = 0; j < ir_id.length; j++) {
					str.concat(ir_id[j] + ", ");
				}

				Exception e = new Exception("IR Not Found For IR ID=" + ir_id);
				ErrorHandling.MiscError(e);
			} // if
		} // for
	}

	public static void initBufferFromDB() {
		log.info("IPHandling.initBufferFromDB() start");
		// init buffer from database
		try {
			IP_Struct[] ip = DB_IP.retrieveAll();
			for (int i = 0; i < ip.length; i++) {
				IP_Item ip_item = new IP_Item(ip[i].ir_id, ip[i].ip_id, "Unknown", ip[i].glideRelatedIPFlag,
						ip[i].cmd_list);
				// log.debug(ip_item.toString());
				_ip_buffer.add(ip_item);
			}
			log.info("IPHandling.initBufferFromDB() end");
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
	}

	/**
	 * when an IR finished, all IP for this IR is no longer need, so to delete it
	 * from buffer and database
	 * 
	 * @param ir_id int
	 */
	public static void finishIR(int ir_id) {
		_ip_buffer.finishIR(ir_id);
		try {
			DB_IP.delete(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static int getIPList(int ir_id, int ip_id, IPCmdListHolder cmd_list) {
		IR_Item ir_item = IRHandling.getIR_Item(ir_id);
		if (ir_item != null) {
			String id = IP_Item.getID(ir_id, ip_id);
			IP_Item ip_item = _ip_buffer.get(id);
			if (ip_item != null) {
				cmd_list.value = ip_item.getCMDList();
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.debug("No IP Found In Buffer For IR ID=" + ir_id + ", IP ID=" + ip_id);
			}
		} else {
			log.debug("No IR Found In Buffer For IR ID=" + ir_id);

		}
		cmd_list.value = new structIPCmd[0];
		return GlobalVars.RETURN_FAILED;
	}

	public static int IPCmdStatusRefresh(int ir_id, int ip_id, IPCmdListHolder cmd_list) {
		log.debug("IPHandling.IPCmdStatusRefresh(), IR ID=" + ir_id + ", IP ID=" + ip_id);
		String id = IP_Item.getID(ir_id, ip_id);
		IP_Item ip_item = _ip_buffer.get(id);
		if (ip_item == null) {
			log.debug("No IP Found In Buffer For IR ID=" + ir_id + ", IP ID=" + ip_id);
			return GlobalVars.RETURN_FAILED;
		}

		String defaultAction = ip_item.getDefaultAction();

		boolean changeRejectedTAStatus = true;
		IP_Item.setStatus(cmd_list.value, defaultAction, ir_id, ip_id, changeRejectedTAStatus);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * add one IR ID as waiting IR ID into IP buffer
	 * 
	 * @param ir_id int
	 */
	public static void addWaitingIRID(int ir_id) {
		_ip_buffer.addWaitingIR_ID(ir_id);
	}

	// IFM available when IFM status is auto
	public static boolean isIPAvailable() {
		DB_TEM_Status.refresh();
		return DB_TEM_Status.getIPMODE() == 0; // 0--auto, 1--manual
	}

	// Sep. 05, 2005, added for KPE
	public static int handleKPEAck(int ir_id, int ip_id, short value) {
		log.debug("IPHandling.handleKPEAck() Start, IR ID=" + ir_id + ", IP ID=" + ip_id + ", Ack Value=" + value);

		int ret;
		// special for KPE, translate the Success into Accepted, Failed into
		// Rejected
		int actionTaken = (value == GlobalVars.RETURN_SUCCESS ? EMAS_RC_Base.ACK_ACCEPTED : EMAS_RC_Base.ACK_REJECTED);

		// first we have to find out the cmd id of this
		String temp_id = ir_id + "_" + ip_id;
		IP_Item ip_item = _ip_buffer.get(temp_id);

		if (ip_item != null) {// Lucky, the IP still in IP buffer
			structIPCmd kpe_cmd = ip_item.getKPECmd();
			if (kpe_cmd != null) {// there is one (only one) KPE cmd in this IP
				ip_item.saveAckValue(kpe_cmd.cmd_id, actionTaken);
				CorbaClientIWs.OC_Reply_IP_Command(ip_item.getIWID(), ir_id, ip_id, ip_item.getExecID(), kpe_cmd.cmd_id,
						actionTaken);
				ret = GlobalVars.RETURN_SUCCESS;
			} else {// no KPE cmd
				log.error("No KPE CMD Found For IR ID=" + ir_id + ", IP ID=" + ip_id);
				ret = GlobalVars.RETURN_FAILED;
			}
		} else {
			// no IP found, the IR may have finished, we have no way to notify
			// IW (anyway, IW operator
			// now cannot see the IR so the IP. only update db to save the ack
			// value
			log.debug("No IP Found in Buffer, To Update Ack Value in Hist DB For IR ID=" + ir_id + ", IP ID=" + ip_id);
			ret = updateHisIPAck_KPE(ir_id, ip_id, actionTaken);
		}
		log.debug("IPHandling.handleKPEAck() End, IR ID=" + ir_id + ", IP ID=" + ip_id);
		return ret;
	}

	/**
	 * update the ack value directly into hist db
	 * 
	 * @param ir_id int
	 * @param ip_id int
	 * @param value short
	 * @return int
	 */
	private static int updateHisIPAck_KPE(int ir_id, int ip_id, int value) {
		try {
			IP_Struct ip = DB_His_IP.retrieveOneIP(ir_id, ip_id);
			for (int i = 0; i < ip.cmd_list.length; i++) {
				if (IP_Item.isKPECMD(ip.cmd_list[i])) {
					ip.cmd_list[i].ack = value;
					DB_His_IP.updateDetails(ir_id, ip_id, ip.cmd_list);
					return GlobalVars.RETURN_SUCCESS;
				}
			}
			log.error("No KPE CMD Found For IR ID=" + ir_id + ", IP ID=" + ip_id);
			return GlobalVars.RETURN_FAILED;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

}
