package itransport.oim.oie.rtattr;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author H.B.
 * @version 6.30 - RT monitoring
 */

public class RTAttributeMonitoringData {
	public String eqt_id;
	public String attr_code;
	public String iw_id;
	public String ctrl_code;
	public String ctrl_value;
	public byte zone_id;
	public long acktime;

	public RTAttributeMonitoringData(String eqt_id, String attr_code, String iw_id, String ctrl_code, long acktime,
			String ctrl_value, byte zone_id) {
		this.eqt_id = eqt_id;
		this.attr_code = attr_code;
		this.iw_id = iw_id;
		this.ctrl_code = ctrl_code;
		this.ctrl_value = ctrl_value;
		this.zone_id = zone_id;
		this.acktime = acktime;
	}

	public RTAttributeMonitoringData() {
	}

	@Override
	public String toString() {
		java.util.Date _date = new java.util.Date(acktime);
		final java.lang.StringBuffer _ret = new java.lang.StringBuffer("RTAttributeMonitoringData {");
		_ret.append("\n");
		_ret.append("eqt_id=");
		_ret.append(eqt_id);
		_ret.append(",\n");
		_ret.append("attr_code=");
		_ret.append(attr_code);
		_ret.append(",\n");
		_ret.append("iw_id=");
		_ret.append(iw_id);
		_ret.append(",\n");
		_ret.append("ctrl_code=");
		_ret.append(ctrl_code);
		_ret.append("ctrl_value=");
		_ret.append(ctrl_value);
		_ret.append(",\n");
		_ret.append(zone_id);
		_ret.append(",\n");
		_ret.append("acktime=");
		_ret.append(_date.toString());
		_ret.append("\n");
		_ret.append("}");
		return _ret.toString();
	}

}
