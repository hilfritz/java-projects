package itransport.oim.oie.intf.kpe;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This is sending thread of EMAS equipments. All EMAS informatino
 * need send to KPE will be put into this buffer and sent by it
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

public class KPE_EMASEqtStatus_Buffer {
	private final Map<String, KPECaller> _map = new HashMap<String, KPECaller>();

	public synchronized void add_VMS_OPE_Status(String eqt_id, boolean status) {
		// we should use a different key for OPE status from eqt_id, for
		// avoiding overwriting
		// VMS display msg, which use eqt_id as key
		String temp_id = eqt_id + "_OPE";

		KPECaller_VMSOPEStatus opeStatus = (KPECaller_VMSOPEStatus) _map.get(temp_id);
		if (opeStatus == null) {
			opeStatus = new KPECaller_VMSOPEStatus(eqt_id, status);
			_map.put(temp_id, opeStatus);
		}

		opeStatus._ope_status = status;
		opeStatus.setAsNew();
	}

	/**
	 * tell KPE EMAS equipment status
	 * 
	 * @param eqt_id String
	 * @param status boolean, true==status good, false==status bad
	 */
	public synchronized void add_Camera_OPE_Status(String eqt_id, boolean status) {
		// we should use a different key for OPE status from eqt_id, for
		// avoiding overwriting
		// VMS display msg, which use eqt_id as key
		String temp_id = eqt_id + "_OPE";

		KPECaller_CameraOPEStatus opeStatus = (KPECaller_CameraOPEStatus) _map.get(temp_id);
		if (opeStatus == null) {
			opeStatus = new KPECaller_CameraOPEStatus(eqt_id, status);
			_map.put(temp_id, opeStatus);
		}

		opeStatus._ope_status = status;
		opeStatus.setAsNew();
	}

	/**
	 * tell KPE JEye equipment status
	 * 
	 * @param eqt_id String
	 * @param status boolean, true==status good, false==status bad
	 */
	public synchronized void add_Camera_JEye_Status(String eqt_id, boolean status) {
		// we should use a different key for OPE status from eqt_id, for
		// avoiding overwriting
		// VMS display msg, which use eqt_id as key
		String temp_id = eqt_id + "_JEye";

		KPECaller_CameraOPEStatus opeStatus = (KPECaller_CameraOPEStatus) _map.get(temp_id);
		if (opeStatus == null) {
			opeStatus = new KPECaller_CameraOPEStatus(eqt_id, status);
			_map.put(temp_id, opeStatus);
		}

		opeStatus._ope_status = status;
		opeStatus.setAsNew();
	}

	public synchronized void add_TTD_Text(String eqt_id, String text_msg) {
		KPECaller_TTD_Text ttdText = (KPECaller_TTD_Text) _map.get(eqt_id);
		if (ttdText == null) {
			ttdText = new KPECaller_TTD_Text(eqt_id);
			_map.put(eqt_id, ttdText);
		}

		ttdText._text_msg = text_msg;
		ttdText.setAsNew();
	}

	public synchronized void add_TTD_TravelTime(String eqt_id, String travel_time_msg) {
		String temp_id = eqt_id + "_SST";// to differentiate from free text

		KPECaller_TTD_TravelTime travelTime = (KPECaller_TTD_TravelTime) _map.get(temp_id);
		if (travelTime == null) {
			travelTime = new KPECaller_TTD_TravelTime(eqt_id);
			_map.put(temp_id, travelTime);
		}

		travelTime._travel_time_msg = travel_time_msg;
		travelTime.setAsNew();
	}

	public synchronized void add_TID_Text(String eqt_id, String text_msg) {
		KPECaller_TID_Text tidText = (KPECaller_TID_Text) _map.get(eqt_id);
		if (tidText == null) {
			tidText = new KPECaller_TID_Text(eqt_id);
			_map.put(eqt_id, tidText);
		}

		tidText._text_msg = text_msg;
		tidText.setAsNew();
	}

	public synchronized void add_TID_Graphics(String eqt_id, String graphics_code) {
		KPECaller_TID_Text tidGraphics = (KPECaller_TID_Text) _map.get(eqt_id);
		if (tidGraphics == null) {
			tidGraphics = new KPECaller_TID_Text(eqt_id);
			_map.put(eqt_id, tidGraphics);
		}

		tidGraphics._graphics_code = graphics_code;
		tidGraphics.setAsNew();
	}

	public synchronized void add_ASI_Graphics(String eqt_id, String graphics_code) {
		KPECaller_ASI_Graphic asiGraphics = (KPECaller_ASI_Graphic) _map.get(eqt_id);
		if (asiGraphics == null) {
			asiGraphics = new KPECaller_ASI_Graphic(eqt_id);
			_map.put(eqt_id, asiGraphics);
		}

		asiGraphics._graphics_code = graphics_code;
		asiGraphics.setAsNew();
	}

	/**
	 * set all OPE status as Non-operational (false), be called when EMAS link down.
	 * This function also set all other callers (corresponding to VMS msg) as old,
	 * so during EMAS link down, VMS msg will not send to KPE
	 */
	public synchronized void setAllOPEDown() {
		Iterator<KPECaller> it = _map.values().iterator();

		while (it.hasNext()) {
			KPECaller caller = it.next();
			if (caller instanceof KPECaller_VMSOPEStatus) {
				KPECaller_VMSOPEStatus vmsopecaller = (KPECaller_VMSOPEStatus) caller;
				vmsopecaller._ope_status = false;
				vmsopecaller.setAsNew();
			} else if (caller instanceof KPECaller_CameraOPEStatus) {
				KPECaller_CameraOPEStatus cameraopecaller = (KPECaller_CameraOPEStatus) caller;
				cameraopecaller._ope_status = false;
				cameraopecaller.setAsNew();
			} else {// for other callers, no need to send, so set as old
				caller.setAsOld();
			}
		}
	}

	/**
	 * set all status as new, so the sending thread will send all of them, it can be
	 * used when all eqt status are need (e.g. when KPE up)
	 */
	public synchronized void setAllAsNew() {
		Iterator<KPECaller> it = _map.values().iterator();

		while (it.hasNext()) {
			KPECaller caller = it.next();
			caller.setAsNew();
		}
	}

	/**
	 * get all new callers, set them as old and return them on the order of
	 * timestamp
	 * 
	 * @return KPECaller[]
	 */
	private synchronized KPECaller[] getNewCallers() {
		Iterator<KPECaller> it = _map.values().iterator();
		Map<Long, KPECaller> ret = new TreeMap<Long, KPECaller>();

		while (it.hasNext()) {
			KPECaller caller = it.next();
			if (caller.isNew()) {
				ret.put(caller.getSerialNo(), caller);
			}
		}
		return ret.values().toArray(new KPECaller[0]);
	}

	private static KPE_EMASEqtStatus_Buffer instance = null;

	private KPE_EMASEqtStatus_Buffer() {
	}

	public synchronized static KPE_EMASEqtStatus_Buffer getInstance() {
		if (instance == null) {
			instance = new KPE_EMASEqtStatus_Buffer();
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			try {
				// only send to KPE interace when both KPE&KPE interface are up
				if (SystemStatusHandling.isKPEStatusGood()) {
					KPECaller[] callers = getInstance().getNewCallers();
					for (int i = 0; i < callers.length; i++) {
						callers[i].callKPEInterface();
					}
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		}
	}

}
