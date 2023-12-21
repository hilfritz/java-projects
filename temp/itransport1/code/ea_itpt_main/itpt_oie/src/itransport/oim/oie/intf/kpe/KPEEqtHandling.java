package itransport.oim.oie.intf.kpe;

import java.sql.SQLException;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.KPECamInfoStruct;
import itransport.KPEEqtStatus;
import itransport.KPEEqtStatusSeqHolder;
import itransport.Tech_Alarm_JEYE;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.db.gis.DB_GIS_KPE_CCTC;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.oie.vms.VmsHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: 1) When equipment status in KPE changes, KPE interface pass it
 * to OIE, then OIE shall notify all IWs to refresh GIS to show the new status
 * </p>
 * <p>
 * 2) When EMAS VMS&camera status changed (OPE, Graphics and Text), OIE got
 * notified by RT Attribute and then OIE call KPE interface.
 * </p>
 * 
 * Note: RT attribute is very frequent, so OIE cannot affort to call KPE
 * interface and wait for the return, so OIE just put the values into buffer and
 * there is a seperate thread to call KPE interface
 * 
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

public class KPEEqtHandling {
	private static Logger log = Logger.getLogger(KPEEqtHandling.class);
	static KPE_EMASEqtStatus_Buffer _buffer = KPE_EMASEqtStatus_Buffer.getInstance();
	static KPE_MCE_DataBoundary _kpe_boundary = new KPE_MCE_DataBoundary();

	/**
	 * to reload KPE boundary, which may change very day at midnight
	 */
	public static void reloadKPEBoundary() {
		_kpe_boundary.reload();
	}

	/**
	 * When KPE interface got all data (and saved to DB), GIS should refresh to see
	 * all new status
	 * 
	 * @return int
	 */
	public static int KPE_Data_Ready() {
		// inform all IWs
		CorbaEventChannel.sendRefreshGIS();
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * Equipment status sent from KPE interface when it changed. OI notify GIS ti
	 * refresh
	 * 
	 * @param eqt_id String
	 * @param status boolean
	 * @return int
	 */
	public static int KPE_Eqt_Status(String eqt_id, boolean status) {
		// inform all IWs
		CorbaEventChannel.notifyKPEEquip_Refresh(eqt_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * Signboard display sent from KPE interface
	 * 
	 * @param eqt_id        String
	 * @param bitmapDisplay String
	 * @param textDisplay   String
	 * @return int
	 */
	public static int KPE_Signboard_Display(String eqt_id, String bitmapDisplay, String textDisplay) {
		// send to DEM
		CorbaClientDEM.OD_KPE_MCE_VMS_Message(eqt_id, System_ID.KPE_MCE, textDisplay);

		VmsHandling.handleKpeSignboardDisplay(eqt_id, new Date().getTime(), bitmapDisplay, textDisplay);

		// inform all IWs
		CorbaEventChannel.notifyKPEEquip_Refresh(eqt_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * RT attribute tells OIE the eqt OPE status changed
	 * 
	 * @param eqt_id String
	 * @param status int
	 */
	public static void EMAS_VMS_OPE_Status(String eqt_id, String status) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_VMS_OPE_Status(), In Boundary, VMS OPE, Eqt ID=" + eqt_id + ", Status="
					+ status);
			boolean status_good = ("2".equals(status) ? true : false);
			_buffer.add_VMS_OPE_Status(eqt_id, status_good);
		}
	}

	/**
	 * RT attribute tells OIE the camera OPE status changed
	 * 
	 * @param eqt_id String
	 * @param status String
	 */
	public static void EMAS_Camera_OPE_Status(String eqt_id, String status) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_Camera_OPE_Status(), In Boundary, Camera OPE, Eqt ID=" + eqt_id + ", Status="
					+ status);
			boolean status_good = ("2".equals(status) ? true : false);
			_buffer.add_Camera_OPE_Status(eqt_id, status_good);

		}
	}

	/**
	 * VMS msg and graphics code are sent from EMAS RT attribute, but they are sent
	 * seperately, i.e, the msg may comes first then a few milliseconds later, after
	 * some RT attribute of other equipment, the graphics code comes. we have to
	 * merge these 2 RT attribute event into 1 function call. TTD has no grahics
	 * code, TTD text comes as RT attribute type ssl)
	 */
	public static void EMAS_TTD_Text(String eqt_id, String text_msg) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_TTD_Text(), In Boundary, TTD Text, Eqt ID=" + eqt_id + ", Text=" + text_msg);
			_buffer.add_TTD_Text(eqt_id, text_msg);
		}
	}

	/**
	 * TTD travel time (RT attribute type sst)
	 * 
	 * @param eqt_id   String
	 * @param text_msg String
	 */
	public static void EMAS_TTD_TravelTime(String eqt_id, String text_msg) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_TTD_TravelTime(), In Boundary, TTD Travel Time, Eqt ID=" + eqt_id + ", Text="
					+ text_msg);
			_buffer.add_TTD_TravelTime(eqt_id, text_msg);
		}
	}

	/**
	 * TID has both graphics code and text msg
	 * 
	 * @param eqt_id   String
	 * @param text_msg String
	 */
	public static void EMAS_TID_Text(String eqt_id, String text_msg) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_TID_Text(), In Boundary, TID Text, Eqt ID=" + eqt_id + ", Text=" + text_msg);
			_buffer.add_TID_Text(eqt_id, text_msg);
		}
	}

	public static void EMAS_TID_Graphics(String eqt_id, String graphics_code) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_TID_Graphics(), In Boundary, TID Graphics, Eqt ID=" + eqt_id + ", Graphics="
					+ graphics_code);
			_buffer.add_TID_Graphics(eqt_id, graphics_code);
		}
	}

	/**
	 * ASI equipments only have graphics code, no text msg
	 * 
	 * @param eqt_id        String
	 * @param graphics_code String
	 */

	public static void EMAS_ASI_Graphics(String eqt_id, String graphics_code) {
		if (_kpe_boundary.isInBoundary(eqt_id)) {
			log.debug("KPEEqtHandling.EMAS_ASI_Graphics(), In Boundary, ASI Graphics, Eqt ID=" + eqt_id + ", Graphics="
					+ graphics_code);
			_buffer.add_ASI_Graphics(eqt_id, graphics_code);
		}
	}

	/**
	 * when KPE linkup (value==true), KPE interface notify OIE, OIE set all eqt in
	 * buffer as new so the sending thread will send all eqt to KPE interface
	 * 
	 * @param value boolean
	 */
	public static void KPE_Linkup() {
		log.debug("KPEEqtHandling.KPE_Linkup() Start");
		// if KPE up, set all eqt as new so all eqt status will be sent to KPE
		_buffer.setAllAsNew();
		log.debug("KPEEqtHandling.KPE_Linkup() End");
	}

	/**
	 * when EMAS link down, set all OPE status to false and as new, so the sending
	 * thread will send all OPE status to KPE interface. EMAS linkup do not need
	 * here because when EMAS linkup, EMAS will send all eqt OPE status by RT
	 * attribute as part of initialization, so EMAS_VMS_OPE_Status and
	 * EMAS_Camera_OPE_Status will be automatically called.
	 */
	public static void EMASLinkdown() {
		log.debug("KPEEqtHandling.EMASLinkdown() Start");
		_buffer.setAllOPEDown();
		log.debug("KPEEqtHandling.EMASLinkdown() End");
	}

	/**
	 * IW want to view all KPE eqt status, OIE inturn to call KPE interface to get
	 * an eqt status list
	 * 
	 * @param statusList KPEEqtStatusSeqHolder
	 * @return int
	 */
	public static int GetEqtStatus(KPEEqtStatusSeqHolder statusList) {
		log.debug("KPEEqtHandling.GetEqtStatus() Start");
		CorbaClientKPE.OK_GetEqtStatus(statusList);
		if (statusList.value != null)
			log.debug("KPEEqtHandling.GetEqtStatus() End, Data Len=" + statusList.value.length);
		else {
			log.debug("KPEEqtHandling.GetEqtStatus() End, Data = null");
			statusList.value = new KPEEqtStatus[0];
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * getKPEEqtList
	 * 
	 * @return KPECamInfoStruct[]
	 */
	public static KPECamInfoStruct[] getKPEEqtList() {
		try {
			return DB_GIS_KPE_CCTC.readAll();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new KPECamInfoStruct[0];
		}
	}

	/**
	 * JEye_AlarmClose
	 * 
	 * @param fault Tech_Alarm_JEYE
	 */
	public static void JEye_AlarmClose(Tech_Alarm_JEYE fault) {
		if (_kpe_boundary.isInBoundary(fault.equipment_code))
			_buffer.add_Camera_JEye_Status(fault.equipment_code, true);
	}

	/**
	 * JEye_AlarmOpen
	 * 
	 * @param fault Tech_Alarm_JEYE
	 */
	public static void JEye_AlarmOpen(Tech_Alarm_JEYE fault) {
		if (_kpe_boundary.isInBoundary(fault.equipment_code))
			_buffer.add_Camera_JEye_Status(fault.equipment_code, false);
	}

	public static int MCE_Signboard_Image(String equipmentID, byte[] image) {
		VmsHandling.handleMceSignboardImage(equipmentID, image);
		CorbaEventChannel.notifyMCESignboardImage(equipmentID, image);
		return GlobalVars.RETURN_SUCCESS;
	}

}
