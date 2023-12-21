package itransport.oim.oie.corba.client;

import java.util.TreeMap;

import org.apache.log4j.Logger;

import itransport.structAPCmd;
import itransport.structIPCmd;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Runn;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Because each IW can login/logout at any specific time, OIE need
 * to know which ones are currently logged in. This buffer holds client of every
 * logged-in IW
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
public class CorbaClientIWs {
	private static CorbaClientIWsBuffer _buffer = new CorbaClientIWsBuffer();

	private static Logger log = Logger.getLogger(CorbaClientIWs.class);

	public static CorbaClientIW initClient(String iw_id) {
		log.info("initClient(), IW ID=" + iw_id);
		CorbaClientIW client = new CorbaClientIW(iw_id);
		if (client.init()) {
			_buffer.add(iw_id, client);
			return client;
		} else {
			_buffer.delete(iw_id);
			return null;
		}
	}

	public static CorbaClientIW getClient(String iw_id) {
		// if the client of this IW is ready, return it, otherwise call init
		CorbaClientIW client = _buffer.getCorbaClient(iw_id);

		/* ver 6.25 */
		return client;
		/*
		 * if (client != null && client.isReady()) { return client; } else { return
		 * initClient(iw_id); }
		 */
	}

	public static int OC_EMAS_Reply_Command(String iw_id, java.lang.String Command_Id, int ReplyCode) {
		log.info("OC_EMAS_Reply_Command() Start, IW ID=" + iw_id + ", CMD ID=" + Command_Id + ", Reply Code="
				+ ReplyCode);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_EMAS_Reply_Command(Command_Id, ReplyCode, iw_id);
			log.info("OC_EMAS_Reply_Command() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// public static int OC_TSM_Fault_Duplicate(String iw_id, java.lang.String
	// SerialId, String[] FaultReferenceNumber) {
	// log.info("OC_TSM_Fault_Duplicate() Start, IW ID=" + iw_id +
	// ", Serial ID=" + SerialId);
	//
	// CorbaClientIW client = getClient(iw_id);
	// if (client != null) {
	// int ret = client.OC_TSM_Fault_Duplicate(SerialId, FaultReferenceNumber,
	// iw_id);
	// log.info("OC_TSM_Fault_Duplicate() End, IW ID=" + iw_id + ", Serial ID="
	// + SerialId);
	// return ret;
	// }
	// else {
	// Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id
	// + ", Serial ID=" + SerialId);
	// ErrorHandling.MiscError(e);
	// return GlobalVars.RETURN_FAILED;
	// }
	// }

	public static int OC_IP(String iw_id, int ir_id, int ip_id, structIPCmd[] cmd, int glideRelatedIPFlag) {
		log.info("OC_IP() Start, IW ID=" + iw_id + ", IR ID=" + ir_id + ", IP ID=" + ip_id + ", cmd.length="
				+ cmd.length + ", glideRelatedIPFlag=" + glideRelatedIPFlag);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_IP(ir_id, ip_id, cmd, iw_id, glideRelatedIPFlag);
			log.info("OC_IP() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception(
					"Get Corba Client Failed for IW ID=" + iw_id + ", IR ID=" + ir_id + ", IP ID=" + ip_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_AP(String iw_id, int ir_id, int els_id1, int ap_id1, structAPCmd[] cmd_list1, int els_id2,
			int ap_id2, structAPCmd[] cmd_list2) {
		log.info("OC_AP() Start, IW ID=" + iw_id + ", IR ID=" + ir_id + ", AP ID1=" + ap_id1 + ", AP ID2=" + ap_id2
				+ ", ELS ID1=" + els_id1 + ", ELS ID2=" + els_id2 + ", cmd_list1.length=" + cmd_list1.length
				+ ", cmd_list2.length=" + cmd_list2.length);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_AP(ir_id, els_id1, ap_id1, cmd_list1, els_id2, ap_id2, cmd_list2, iw_id);
			log.info("OC_AP() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id + ", IR ID=" + ir_id + ", AP ID1="
					+ ap_id1 + ", AP ID2=" + ap_id2);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_Reply_IP_Command(String iw_id, int ir_id, int ip_id, java.lang.String exec_id, int cmd_id,
			int reply_code) {
		log.info("OC_Reply_IP_Command() Start, IW ID=" + iw_id + ", IR ID=" + ir_id + ", IP ID" + ip_id + ", CMD ID="
				+ cmd_id + ", Reply=" + reply_code + ", exec_id=" + exec_id);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_Reply_IP_Command(ir_id, ip_id, exec_id, cmd_id, reply_code, iw_id);
			log.info("OC_Reply_IP_Command() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id + ", IR ID=" + ir_id + ", IP ID"
					+ ip_id + ", CMD ID=" + cmd_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_Reply_PP_Command(String iw_id, int ppID, java.lang.String execID, int cmdID, int ReplyCode) {
		log.info("OC_Reply_PP_Command() Start, IW ID=" + iw_id + ", PP ID=" + ppID + ", CMD ID=" + cmdID + ", execID="
				+ execID + ", ReplyCode=" + ReplyCode);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_Reply_PP_Command(ppID, execID, cmdID, ReplyCode, iw_id);
			log.info("OC_Reply_PP_Command() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception(
					"Get Corba Client Failed for IW ID=" + iw_id + ", PP ID=" + ppID + ", CMD ID=" + cmdID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_Reply_AP_Command(String iw_id, int els_id, int ap_id, java.lang.String exec_id, String cmd_id,
			int reply_code) {
		log.info("OC_Reply_AP_Command() Start, IW ID=" + iw_id + ", ELS ID=" + els_id + ", AP ID=" + ap_id + ", CMD ID="
				+ cmd_id + ", exec_id=" + exec_id + ", reply_code=" + reply_code);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_Reply_AP_Command(els_id, ap_id, exec_id, cmd_id, reply_code, iw_id);
			log.info("OC_Reply_AP_Command() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id + ", ELS ID=" + els_id + ", AP ID="
					+ ap_id + ", CMD ID=" + cmd_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_Duplicate_Alarm(String iw_id, itransport.UMH_Dup_Alarm dup_alarm) {
		log.info("OC_Duplicate_Alarm() Start, IW ID=" + iw_id + ", Alarm=" + dup_alarm.toString());
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = client.OC_Duplicate_Alarm(dup_alarm, iw_id);
			log.info("OC_Duplicate_Alarm() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_ReturnImageSnapshot(String iw_id, String alertId, byte[] snapshotFile) {
		log.info("OC_ReturnImageSnapshot() Start, IW ID=" + iw_id + ", alertId=" + alertId + ", snapshotFile.length="
				+ snapshotFile.length);
		CorbaClientIW client = getClient(iw_id);
		if (client != null) {
			int ret = (int) client.OC_ReturnImageSnapshot(alertId, snapshotFile);
			log.info("OC_ReturnImageSnapshot() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OC_Messenger_SendMessage(String iw_id, String fromUser, String message) {
		log.info(
				"OC_Messenger_SendMessage() Start, iw_id=" + iw_id + ", fromUser=" + fromUser + ", message=" + message);
		CorbaClientIW client = getClient(iw_id);

		if (client != null) {
			int ret = (int) client.OC_Messenger_SendMessage(fromUser, message);
			log.info("OC_Messenger_SendMessage() End, ret=" + ret);
			return ret;
		} else {
			Exception e = new Exception("Get Corba Client Failed for IW ID=" + iw_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// for all logged in user, see if the corba client is ready, otherwise
	// re-init it
	public static void checkIWCorbaReady() {
		log.debug("CorbaClientIWs.checkIWCorbaReady(), Start");
		String[] iw_id = UserLogHandling.getAllIWs();
		for (int i = 0; i < iw_id.length; i++) {
			log.debug("CorbaClientIWs.checkIWCorbaReady(), check for " + iw_id[i]);
			CorbaClientIW client = getClient(iw_id[i]);
			if (client == null) {
				log.warn("CorbaClient " + iw_id[i] + " is null");
			} else if (!client.isReady()) {
				log.warn("CorbaClient " + iw_id[i] + " is not ready, re-init");
				client.init();
			} else {
				log.info("CorbaClient " + iw_id[i] + " OK");
			}
		}
		log.debug("CorbaClientIWs.checkIWCorbaReady(), End");
	}

	// Informing IWs to reset VisiNotify
	private static TreeMap<String, Boolean> iwInformingStatusList = new TreeMap<String, Boolean>();

	public static void informVisiNofifyRestarted() {
		try {
			synchronized (iwInformingStatusList) {
				for (String iw_id : UserLogHandling.getAllIWs()) {
					// Check informing Status List
					Boolean status = iwInformingStatusList.get(iw_id);
					if (status == null || status == false) {
						iwInformingStatusList.put(iw_id, true);
						Runn.run(new InformingIWTask(iw_id));
					} else {
						log.info("Is informing IW[" + iw_id + "], skip for it.");
					}
				}
			}
		} catch (Exception e) {
			log.error("Error when trying to schedule IW Refresh CORBA call...", e);
		}
	}

	private static class InformingIWTask implements Runnable {
		private String iw_id;

		public InformingIWTask(String iw) {
			this.iw_id = iw;
		}

		@Override
		public void run() {
			log.info("InformingIWTask.run() started for " + iw_id);
			try {
				CorbaClientIW client = getClient(iw_id);
				if (client == null) {
					log.warn("CorbaClient " + iw_id + " is null");
				} else if (!client.isReady()) {
					log.warn("CorbaClient " + iw_id + " is not ready, Re-Init");
				} else {
					client.OC_Reinit_Event_Channel();
				}
				log.info("InformingIWTask.run() ended for " + iw_id);
			} catch (Exception e) {
				log.error("Error when trying to inform iw", e);
			} finally {
				synchronized (iwInformingStatusList) {
					iwInformingStatusList.put(iw_id, false);
				}
			}
		}
	}
}
