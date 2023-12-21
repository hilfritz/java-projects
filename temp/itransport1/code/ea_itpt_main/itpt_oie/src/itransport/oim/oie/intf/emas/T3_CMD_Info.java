package itransport.oim.oie.intf.emas;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The wrap class to hold a T3 command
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

public class T3_CMD_Info {
	public int _reply_code;

	private String _eqt_id;
	private String _ctrl_type;
	private String _ctrl_value;
	private int _cnt;

	public String sys_id = "EM"; /* ver 6.30 - RT monitoring */

	private long _issued_time;

	private boolean _ccs_acked;
	private boolean _fels_acked;

	public void saveAckStatus() {
		// EMAS_AckStatus_Buffer.add(_eqt_id,_ctrl_type,_ctrl_value,"OIE",getAckCode());
	}

	public String getID() {
		// create a unique ID for this cmd
		StringBuffer sb = new StringBuffer();
		sb.append("T3_");
		sb.append(_eqt_id);
		sb.append("_");

		sb.append(_ctrl_type);
		sb.append("_");
		sb.append(_cnt);
		return sb.toString();
	}

	public void setCCSAck(int ack_code) {
		_ccs_acked = true;
	}

	public void setFELSAck(int ack_code) {
		_fels_acked = true;
	}

	public boolean isAcknowleged() {
		return _ccs_acked && _fels_acked;
	}

	public long getIssuedTime() {
		return _issued_time;
	}

	public void setIssuedTime(long now) {
		_issued_time = now;
	}

	public void setTimeOut() {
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

	public T3_CMD_Info(String eqt_id, String ctrl_type, String ctrl_value, int cnt) {
		_reply_code = 0;
		_issued_time = System.currentTimeMillis();

		_eqt_id = eqt_id;
		_ctrl_type = ctrl_type;
		_ctrl_value = ctrl_value;
		_cnt = cnt;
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
		return "T3";
	}

	public String getSysID() {
		return sys_id;
	}

	public void saveAckMonitor() {

	}

	// ///////////////////////////////////////////

}
