package itransport.oim.oie.corba.client;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.structAPCmd;
import itransport.structIPCmd;
import itransport.oim.iw.corba.OIE_IW_Interface;
import itransport.oim.iw.corba.OIE_IW_InterfaceHelper;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of oie_iw interface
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

class CorbaClientIW {
	private OIE_IW_Interface _intf = null;
	private boolean _ready = false; // if it ready to be used
	private final String _iw_id; // corresponding iw id

	private static Logger log = Logger.getLogger(CorbaClientIW.class);

	public boolean init() {
		_ready = false;
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			fullname = Configs.getProjectContextName() + "/" + Configs.getIWContextName() + "/"
					+ Configs.getOI_IWInterfaceName(_iw_id);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);
			_intf = OIE_IW_InterfaceHelper.narrow(obj);
			log.info("CorbaClient of IW init success:" + fullname);
			_ready = true;
			return true; // if init success
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(_iw_id, "CorbaClient of IW Init Failed, Try Again. IW ID=" + _iw_id);
			return false;
		}
	}

	public boolean isReady() {
		return _ready;
	}

	public void setReady(boolean ready) {
		_ready = ready;
	}

	public int OC_EMAS_Reply_Command(java.lang.String Command_Id, int ReplyCode, String iw_id) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_EMAS_Reply_Command(Command_Id, ReplyCode);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	// public int OC_TSM_Fault_Duplicate(java.lang.String SerialId, String[]
	// FaultReferenceNumber, String iw_id) {
	// if (!_ready) {
	// log.warn("CorbaClientIW not Ready, IW ID="+_iw_id);
	// return GlobalVars.RETURN_FAILED;
	// }
	// try {
	// return _intf.OC_TSM_Fault_Duplicate(SerialId, FaultReferenceNumber);
	// }
	// catch (Exception e) {
	// log.error(e);
	// ErrorHandling.IWCorbaError(e, iw_id);
	// _ready = false;
	// return GlobalVars.RETURN_FAILED;
	// }
	// }

	public int OC_IP(int ir_id, int ip_id, structIPCmd[] cmd, String iw_id, int glideRelatedIPFlag) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_IP(ir_id, ip_id, cmd, glideRelatedIPFlag);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public int OC_AP(long ir_id, int els_id1, int ap_id1, structAPCmd[] cmd_list1, int els_id2, int ap_id2,
			structAPCmd[] cmd_list2, String iw_id) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_AP(ir_id, els_id1, ap_id1, cmd_list1, els_id2, ap_id2, cmd_list2);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public int OC_Reply_IP_Command(int ir_id, int ip_id, java.lang.String exec_id, int cmd_id, int reply_code,
			String iw_id) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_Reply_IP_Command(ir_id, ip_id, exec_id, cmd_id, reply_code);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public int OC_Reply_PP_Command(int ppID, java.lang.String execID, int cmdID, int ReplyCode, String iw_id) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_Reply_PP_Command(ppID, execID, cmdID, ReplyCode);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public int OC_Reply_AP_Command(int els_id, int ap_id, java.lang.String exec_id, String cmd_id, int reply_code,
			String iw_id) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_Reply_AP_Command(els_id, ap_id, exec_id, cmd_id, reply_code);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public int OC_Duplicate_Alarm(itransport.UMH_Dup_Alarm dup_alarm, String iw_id) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_Duplicate_Alarm(dup_alarm);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public long OC_ReturnImageSnapshot(String alertId, byte[] snapshotFile) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_ReturnImageSnapshot(alertId, snapshotFile);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, alertId);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public long OC_Messenger_SendMessage(String fromUser, String message) {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_Messenger_SendMessage(fromUser, message);
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, fromUser);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public long OC_Reinit_Event_Channel() {
		if (!_ready) {
			log.warn("CorbaClientIW not Ready, IW ID=" + _iw_id);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			return _intf.OC_Reinit_Event_Channel() ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.IWCorbaError(e, _iw_id);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}

	}

	CorbaClientIW(String iw_id) {
		_iw_id = iw_id;
		_ready = false;
	}

}
