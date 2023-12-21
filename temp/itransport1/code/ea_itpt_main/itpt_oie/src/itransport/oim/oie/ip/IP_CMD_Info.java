package itransport.oim.oie.ip;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.ope.DB_Ctrl_RT_Mapping;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class is to wrapper a cmd with its IP id for saving to
 * buffer, in order that when an ack msg comes back from EMAS, OI has a way to
 * know if it this a part of an IP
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

public class IP_CMD_Info {
	private static Logger log = Logger.getLogger(IP_CMD_Info.class);
	public int _ip_id;
	public int _ir_id;
	public String _exec_id;
	public int _cmd_id;
	public int _reply_code;

	public String sys_id; /* ver 6.30 - RT monitoring */

	private String _iw_id;
	private String _eqt_id;
	private String _ctrl_type;
	private String _ctrl_value;

	private long _issued_time;

	private boolean _ccs_acked;
	private boolean _fels_acked;

	private int _ccs_ack_code;
	private int _fels_ack_code;

	private boolean _st_acked;
	private int _st_ack_code;

	// added by yaoli on 30/12/2010 for the IP Handling of EA
	private boolean _ea_acked;
	private int _ea_ack_code;
	// end of adding

	private boolean _timeout;

	public String getID() {
		// create a unique ID for this cmd
		StringBuffer sb = new StringBuffer();

		sb.append(_exec_id);
		sb.append('_');

		sb.append(_ir_id);
		sb.append('_');

		sb.append(_ip_id);
		sb.append('_');

		sb.append(_cmd_id);
		return sb.toString();
	}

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
		_fels_acked = true;
		_ccs_acked = true;
		_st_acked = true;
		_ea_acked = true;
		_st_ack_code = ack_code;
	}

	// added by yaoli on 30/12/2010 for IP handling of EA
	public void setEAAck(int ack_code) {
		_ccs_acked = true;
		_fels_acked = true;
		_ea_acked = true;
		_st_acked = true;
		_ea_ack_code = ack_code;
	}

	// end of adding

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

	// added by yaoli on 30/12/2010 for IP handling of EA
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
		// time out parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if ((!_ccs_acked) && (term > ccsTimeOut)) {
			return true;
		}
		if ((!_fels_acked) && (term > felsTimeOut)) {
			return true;
		}
		if ((!_ea_acked) && (term > eaTimeOut)) {
			return true;
		} else {
			return false;
		}
	}

	private IP_Item getParentIP() {
		return IP_Executing_Buffer.get(_iw_id, _exec_id);
	}

	private static IP_Item getParentIP(String iw_id, String exec_id) {
		return IP_Executing_Buffer.get(iw_id, exec_id);
	}

	public static void replyAckToIW(String iw_id, int ir_id, int ip_id, String exec_id, int cmd_id, int retCode) {
		IP_Item ip_item = getParentIP(iw_id, exec_id);
		if (ip_item != null) {
			ip_item.saveAckValue(cmd_id, retCode);
		} else {
			log.error("IP_CMD_Info.replyToIW(), IP_Item Not Found In Executing Buffer For IW ID=" + iw_id + ", Exec ID="
					+ exec_id);
		}
		CorbaClientIWs.OC_Reply_IP_Command(iw_id, ir_id, ip_id, exec_id, cmd_id, retCode);
	}

	public void replyAckToIW() {
		int ackValue = getAckCode();

		IP_Item ip_item = getParentIP();
		if (ip_item != null) {
			ip_item.saveAckValue(_cmd_id, ackValue);
		} else {
			log.error("IP_CMD_Info.replyToIW(), IP_Item Not Found In Executing Buffer For IW ID=" + _iw_id
					+ ", Exec ID=" + _exec_id);
		}
		CorbaClientIWs.OC_Reply_IP_Command(_iw_id, _ir_id, _ip_id, _exec_id, _cmd_id, ackValue);
	}

	public void replyAckToIW_ST() {
		int ackValue = getAckCodeST();

		IP_Item ip_item = getParentIP();
		if (ip_item != null) {
			ip_item.saveAckValue(_cmd_id, ackValue);
		} else {
			log.error("IP_CMD_Info.replyToIW(), IP_Item Not Found In Executing Buffer For IW ID=" + _iw_id
					+ ", Exec ID=" + _exec_id);
		}
		CorbaClientIWs.OC_Reply_IP_Command(_iw_id, _ir_id, _ip_id, _exec_id, _cmd_id, ackValue);
	}

	// added by yaoli on 30/12/2010 for IP handling for EA
	public void replyAckToIW_EA() {
		int ackValue = getAckCodeEA();

		IP_Item ip_item = getParentIP();
		if (ip_item != null) {
			ip_item.saveAckValue(_cmd_id, ackValue);
		} else {
			log.error("IP_CMD_Info.replyToIW(), IP_Item Not Found In Executing Buffer For IW ID=" + _iw_id
					+ ", Exec ID=" + _exec_id);
		}
		CorbaClientIWs.OC_Reply_IP_Command(_iw_id, _ir_id, _ip_id, _exec_id, _cmd_id, ackValue);
	}

	// end of adding

	public IP_CMD_Info(int ip_id, int ir_id, String exec_id, String iw_id, itransport.structIPCmd cmd) {
		_ip_id = ip_id;
		_ir_id = ir_id;
		_exec_id = exec_id;
		_reply_code = 0;
		_iw_id = iw_id;

		_cmd_id = cmd.cmd_id;
		_eqt_id = cmd.eqt_site_id;
		_ctrl_type = cmd.eqt_ctrl_type;
		_ctrl_value = cmd.cmd_parameter_list;

		_issued_time = System.currentTimeMillis();

		sys_id = cmd.sys_id; /* ver 6.30 - RT monitoring */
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

				String _ctrl_code = IP_Item.changeToEMASCMDType(_ctrl_type);
				String ctrl_value = IP_Item.changeToEMASFormat(_ctrl_value);
				byte zone_id = DB_ZoneEquip.getZoneID(_eqt_id);
				long _ack_time = System.currentTimeMillis();

				// version 6.32
				if (DB_Ctrl_RT_Mapping.isValid(_class_id, _ctrl_code))
					GlobalVars.rt_mon.add(_eqt_id, _iw_id, _ctrl_code, ctrl_value, zone_id, _ack_time);

				/*
				 * String _ctrl_code = IP_Item.changeToEMASCMDType(_ctrl_type); String
				 * ctrl_value = IP_Item.changeToEMASFormat(_ctrl_value); String _attr_code[] =
				 * DB_Ctrl_RT_Mapping.getAttr_Code(_class_id, _ctrl_code);
				 * 
				 * if (_attr_code == null) { return; } if(_attr_code.length == 0){ return; }
				 * 
				 * 
				 * byte zone_id = DB_ZoneEquip.getZoneID(_eqt_id); long _ack_time =
				 * System.currentTimeMillis(); //RTAttributeMonitoring.add(_eqt_id, _attr_code,
				 * _iw_id, _ctrl_code, _ack_time); for (int i = 0; i < _attr_code.length; i++) {
				 * GlobalVars.rt_mon.add(_eqt_id, _attr_code[i], _iw_id, _ctrl_code, ctrl_value,
				 * zone_id, _ack_time);
				 * 
				 * }
				 */
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("Exception at saveAckMonitor:" + e.toString());
			return;
		}

	}

	// ///////////////////////////////////////////

	// ///////////////////////////////////////////

}
