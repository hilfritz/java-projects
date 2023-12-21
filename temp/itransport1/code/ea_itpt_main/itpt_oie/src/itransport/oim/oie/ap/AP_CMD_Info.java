package itransport.oim.oie.ap;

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
 * Description: this is a helper class to wrap command in an executed AP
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
 * @see APHandling, AP_CMD_Buffer
 */

public class AP_CMD_Info {

	private Logger log = Logger.getLogger(this.getClass());

	public int _ap_id;
	public int _els_id;
	public String _exec_id;
	public String _cmd_id;
	public int _reply_code;

	private String _iw_id;
	private long _issued_time;
	private String _eqt_id;
	private String _ctrl_type;
	private String _ctrl_value;

	public String sys_id; /* ver 6.30 - RT monitoring */

	private boolean _ccs_acked;
	private boolean _fels_acked;

	private int _ccs_ack_code;
	private int _fels_ack_code;

	private int _st_ack_code;

	private boolean _timeout;

	public void saveAckStatus() {
		// EMAS_AckStatus_Buffer.add(_eqt_id, _ctrl_type,
		// _ctrl_value,_iw_id,getAckCode());
	}

	public String getID() {
		// create a unique ID for this cmd
		StringBuffer sb = new StringBuffer();

		sb.append(_els_id);
		sb.append('_');

		sb.append(_ap_id);
		sb.append('_');

		sb.append(_exec_id);
		sb.append('_');

		sb.append(_cmd_id);
		return sb.toString();
	}

	@Override
	public String toString() {
		// create a unique ID for this cmd
		StringBuffer sb = new StringBuffer();
		sb.append("AP_CMD_Info=");
		sb.append("\n");

		sb.append("ELS ID=");
		sb.append(_els_id);
		sb.append("\n");

		sb.append("AP ID=");
		sb.append(_ap_id);
		sb.append("\n");

		sb.append("Exec ID=");
		sb.append(_exec_id);
		sb.append("\n");

		sb.append("CMD ID=");
		sb.append(_cmd_id);
		sb.append("\n");

		sb.append("Reply Code=");
		sb.append(_reply_code);
		return sb.toString();
	}

	public void setCCSAck(int ack_code) {
		_ccs_acked = true;
		_ccs_ack_code = ack_code;
	}

	public void setFELSAck(int ack_code) {
		_fels_acked = true;
		_fels_ack_code = ack_code;
	}

	public void setSTAck(int ack_code) {
		_ccs_acked = true;
		_fels_acked = true;
		_st_ack_code = ack_code;

	}

	// added by yaoli on 30/12/2010 for AP handling of EA
	public void setEAAck(int ack_code) {
		_ccs_acked = true;
		_fels_acked = true;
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

	public boolean isAcknowleged() {
		return _ccs_acked && _fels_acked && _fels_acked;
	}

	public long getIssuedTime() {
		return _issued_time;
	}

	public void setTimeOut() {
		_timeout = true;
	}

	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut) {
		// time out parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if ((!_ccs_acked) && (term > ccsTimeOut)) {
			return true;
		}
		if ((!_fels_acked) && (term > felsTimeOut)) {
			return true;
		} else {
			return false;
		}
	}

	public void replyToIW() {
		CorbaClientIWs.OC_Reply_AP_Command(_iw_id, _els_id, _ap_id, _exec_id, _cmd_id, getAckCode());
	}

	public void replyToIW_ST() {
		CorbaClientIWs.OC_Reply_AP_Command(_iw_id, _els_id, _ap_id, _exec_id, _cmd_id, getAckCodeST());
	}

	public AP_CMD_Info(int ap_id, int els_id, String exec_id, String iw_id, itransport.structAPCmd cmd) {
		_ap_id = ap_id;
		_els_id = els_id;
		_exec_id = exec_id;
		_reply_code = 0;
		_iw_id = iw_id;

		_cmd_id = cmd.cmd_id;

		_eqt_id = cmd.eqt_site_id;
		_ctrl_type = cmd.eqt_ctrl_type;
		_ctrl_value = cmd.cmd_parameter_list;

		sys_id = cmd.sys_id; /* ver 6.30 - RT monitoring */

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

				byte zone_id = DB_ZoneEquip.getZoneID(_eqt_id);
				long _ack_time = System.currentTimeMillis();

				// version 6.32
				if (DB_Ctrl_RT_Mapping.isValid(_class_id, _ctrl_type))
					GlobalVars.rt_mon.add(_eqt_id, _iw_id, _ctrl_type, _ctrl_value, zone_id, _ack_time);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Exception at saveAckMonitor:", e);
			return;
		}

	}
	// ///////////////////////////////////////////

	// ///////////////////////////////////////////

}