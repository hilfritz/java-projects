package itransport.oim.oie.intf.kpe;

import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: KPECallers to wrapper data of EMAS eqt status, and the
 * corresponding function calls to KPE interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */
abstract class KPECaller {
	private boolean _new = true; // true: just set by RT attribute, false: have
									// been retrieved and sent to KPE interface
	private long _serial_no;

	private static Object _serial_lock = new Object();
	private static long _serial_seed = 0L;

	private void setSerialNo() {
		synchronized (_serial_lock) {
			_serial_no = _serial_seed++;
		}
	}

	public Long getSerialNo() {
		synchronized (_serial_lock) {
			return new Long(_serial_no);
		}
	}

	public void setAsNew() {
		_new = true;
		setSerialNo();
	}

	boolean isNew() {
		return _new;
	}

	public void setAsOld() {
		_new = false;
	}

	public abstract void callKPEInterface();
}

class KPECaller_VMSOPEStatus extends KPECaller {
	private String _eqt_id;
	boolean _ope_status;

	public KPECaller_VMSOPEStatus(String eqt_id, boolean ope_status) {
		_eqt_id = eqt_id;
		_ope_status = ope_status;

		setAsNew();
	}

	@Override
	public void callKPEInterface() {
		if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_VMS_Status(_eqt_id, _ope_status))
			setAsOld();
	}
}

class KPECaller_TTD_Text extends KPECaller {
	private String _eqt_id;
	String _graphics_code;
	String _text_msg;

	KPECaller_TTD_Text(String eqt_id) {
		_eqt_id = eqt_id;

		_text_msg = "";
		_graphics_code = "text"; // for free text, always send "text" to KPE
									// (TTD has no graphics code, )

		setAsNew();
	}

	@Override
	public void callKPEInterface() {
		if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_VMS_Display(_eqt_id, _graphics_code, _text_msg))
			setAsOld();
	}
}

class KPECaller_TTD_TravelTime extends KPECaller {
	private String _eqt_id;
	String _graphics_code;
	String _travel_time_msg;

	KPECaller_TTD_TravelTime(String eqt_id) {
		_eqt_id = eqt_id;

		_travel_time_msg = "";
		_graphics_code = "time"; // for travel time, always send "time" to KPE
									// (TTD has no graphics code)

		setAsNew();
	}

	@Override
	public void callKPEInterface() {
		if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_VMS_Display(_eqt_id, _graphics_code, _travel_time_msg))
			setAsOld();
	}

}

class KPECaller_TID_Text extends KPECaller {
	private String _eqt_id;
	String _graphics_code;
	String _text_msg;

	KPECaller_TID_Text(String eqt_id) {
		_eqt_id = eqt_id;

		_text_msg = ",";
		_graphics_code = "0";

		setAsNew();
	}

	@Override
	public void callKPEInterface() {
		if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_VMS_Display(_eqt_id, _graphics_code, _text_msg))
			setAsOld();
	}
}

class KPECaller_ASI_Graphic extends KPECaller {
	private String _eqt_id;
	String _graphics_code;
	String _text_msg;

	KPECaller_ASI_Graphic(String eqt_id) {
		_eqt_id = eqt_id;

		_text_msg = ""; // ASI has no text msg, always send "" to KPE
		_graphics_code = "0";

		setAsNew();
	}

	@Override
	public void callKPEInterface() {
		if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_VMS_Display(_eqt_id, _graphics_code, _text_msg))
			setAsOld();
	}
}

class KPECaller_CameraOPEStatus extends KPECaller {
	private String _eqt_id;
	boolean _ope_status;

	KPECaller_CameraOPEStatus(String eqt_id, boolean ope_status) {
		_eqt_id = eqt_id;
		_ope_status = ope_status;

		setAsNew();
	}

	@Override
	public void callKPEInterface() {
		if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_PTZ_Status(_eqt_id, _ope_status))
			setAsOld();
	}
}
