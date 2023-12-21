package itransport.oim.oie.pp;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class keep key info of a predefined plan item which will be
 * executed. By putting it in buffer we can check time-out and ack from EMAS. It
 * is used in the same as EMAS_RC_Buffer and Inference_Plan_Buffer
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

public class PP_CMD_Info {
	private static Logger log = Logger.getLogger(PP_CMD_Info.class);
	public int _pp_id;
	public String _exec_id;
	public int _cmd_id;
	public int _reply_code;

	public String sys_id; /* ver 6.30 - RT monitoring */

	private String _iw_id;
	private long _issued_time;

	private boolean _ccs_acked;
	private boolean _fels_acked;

	private int _ccs_ack_code;
	private int _fels_ack_code;

	// / short tunnel
	private boolean _st_acked;
	private int _st_ack_code;

	// added by yaoli on 30/12/2010 for the PP Handling of EA
	private boolean _ea_acked;
	private int _ea_ack_code;
	// end of adding

	private String _eqt_id;
	private String _ctrl_type;
	private String _ctrl_value;

	private boolean _timeout;

	public void setCCSAck(int ack_code) {
		_ccs_acked = true;
		_st_acked = true;
		_ea_acked = true;
		_ccs_ack_code = ack_code;
	}

	public void setFELSAck(int ack_code) {
		_fels_acked = true;
		_st_acked = true;
		_ea_acked = true;
		_fels_ack_code = ack_code;
	}

	public void setSTAck(int ack_code) {
		_ccs_acked = true;
		_fels_acked = true;
		_st_acked = true;
		_ea_acked = true;
		_st_ack_code = ack_code;
	}

	// added by yaoli on 30/12/2010 for PP handling of EA
	public void setEAAck(int ack_code) {
		_ccs_acked = true;
		_fels_acked = true;
		_ea_acked = true;
		_st_acked = true;
		_ea_ack_code = ack_code;
	}

	// end of adding

	public String getID() {
		return _exec_id + '_' + _cmd_id;
	}

	private int getAckCode() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ccs_ack_code * 10 + _fels_ack_code;
		}
	}

	private int getAckCodeST() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _st_ack_code;
		}
	}

	// added by yaoli on 30/12/2010 for PP handling of EA
	private int getAckCodeEA() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ea_ack_code;
		}
	}

	// end of adding

	public boolean isAcknowleged() {
		return _ccs_acked && _fels_acked && _st_acked && _ea_acked;
	}

	public long getIssuedTime() {
		return _issued_time;
	}

	public void setIssuedTime(long now) {
		_issued_time = now;
	}

	public void setTimeOut() {
		_timeout = true;
	}

	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut, int eaTimeOut) {
		// these parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if ((!_ccs_acked) && (term > ccsTimeOut)) {
			return true;
		}
		if ((!_fels_acked) && (term > felsTimeOut)) {
			return true;
		}
		if ((!_ea_acked) && (term > felsTimeOut)) {
			return true;
		} else {
			return false;
		}
	}

	private PP_Item getParentPP() {
		return PP_Executing_Buffer.get(_iw_id, _exec_id);
	}

	private static PP_Item getParentPP(String iw_id, String exec_id) {
		return PP_Executing_Buffer.get(iw_id, exec_id);
	}

	public void replyAckToIW() {
		int ackValue = getAckCode();

		PP_Item pp_item = getParentPP();
		if (pp_item != null) {
			pp_item.saveAckValue(_cmd_id, ackValue);
		} else {
			log.error("PP_CMD_Info.replyToIW(), PP_Item Not Found In Executing Buffer For IW ID=" + _iw_id
					+ ", Exec ID=" + _exec_id);
		}
		CorbaClientIWs.OC_Reply_PP_Command(_iw_id, _pp_id, _exec_id, _cmd_id, ackValue);
	}

	public void replyAckToIW_ST() {
		int ackValue = getAckCodeST();

		PP_Item pp_item = getParentPP();
		if (pp_item != null) {
			pp_item.saveAckValue(_cmd_id, ackValue);
		} else {
			log.error("PP_CMD_Info.replyToIW(), PP_Item Not Found In Executing Buffer For IW ID=" + _iw_id
					+ ", Exec ID=" + _exec_id);
		}
		CorbaClientIWs.OC_Reply_PP_Command(_iw_id, _pp_id, _exec_id, _cmd_id, ackValue);
	}

	// added by yaoli on 30/12/2010 for PP handling for EA
	public void replyAckToIW_EA() {
		int ackValue = getAckCodeEA();

		PP_Item pp_item = getParentPP();
		if (pp_item != null) {
			pp_item.saveAckValue(_cmd_id, ackValue);
		} else {
			log.error("PP_CMD_Info.replyToIW(), PP_Item Not Found In Executing Buffer For IW ID=" + _iw_id
					+ ", Exec ID=" + _exec_id);
		}
		CorbaClientIWs.OC_Reply_PP_Command(_iw_id, _pp_id, _exec_id, _cmd_id, ackValue);
	}

	// end of adding

	public static void replyAckToIW(String iw_id, int pp_id, String exec_id, int cmd_id, int retCode) {
		PP_Item pp_item = getParentPP(iw_id, exec_id);
		if (pp_item != null) {
			pp_item.saveAckValue(cmd_id, retCode);
		} else {
			log.error("PP_CMD_Info.replyToIW(), PP_Item Not Found In Executing Buffer For IW ID=" + iw_id + ", Exec ID="
					+ exec_id);
		}
		CorbaClientIWs.OC_Reply_PP_Command(iw_id, pp_id, exec_id, cmd_id, retCode);
	}

	public PP_CMD_Info(int pp_id, String exec_id, String iw_id, itransport.PPCmdStruct cmd) {
		_pp_id = pp_id;
		_exec_id = exec_id;
		_reply_code = 0;
		_iw_id = iw_id;

		_cmd_id = cmd.CMD_ID;
		_eqt_id = cmd.EQT_SITE_ID;
		_ctrl_type = cmd.CTRL_TYPE;
		_ctrl_value = cmd.CMD_PARA;

		sys_id = cmd.SYS_ID; /* ver 6.30 - RT monitoring */

		_issued_time = System.currentTimeMillis();
	}

	/* ver 6.30 - RT monitoring */
	public String getEquipID() {
		return _eqt_id;
	}

	public String getCtrlType() {
		return _ctrl_type;
	}

	public String getCtrlValue() {
		return _ctrl_value;
	}

	public String getIWID() {
		return _iw_id;
	}

	public String getSysID() {
		return sys_id;
	}

	public void saveAckMonitor() {
		try {
			if (sys_id.equalsIgnoreCase("EMAS")) {

				String _class_id = GlobalVars.getClassID(_eqt_id);
				if (!GlobalVars.isVMS(_class_id))
					return;

				// version 6.32
				// if (DB_Ctrl_RT_Mapping.isValid(_class_id, _ctrl_type))
				// GlobalVars.rt_mon.add(_eqt_id, _iw_id, _ctrl_type,
				// _ctrl_value, zone_id, _ack_time);

				/*
				 * String _attr_code[] = DB_Ctrl_RT_Mapping.getAttr_Code(_class_id, _ctrl_type);
				 * if (_attr_code == null) { return; }
				 * 
				 * if(_attr_code.length == 0){ return; }
				 * 
				 * byte zone_id = DB_ZoneEquip.getZoneID(_eqt_id); long _ack_time =
				 * System.currentTimeMillis(); //RTAttributeMonitoring.add(_eqt_id, _attr_code,
				 * _iw_id, _ctrl_code, _ack_time); for (int i = 0; i < _attr_code.length; i++) {
				 * GlobalVars.rt_mon.add(_eqt_id, _attr_code[i], _iw_id, _ctrl_type,
				 * _ctrl_value, zone_id, _ack_time); }
				 */
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("Exception at saveAckMonitor:" + e.toString());
			return;
		}

	}
	// ///////////////////////////////////////////
}
