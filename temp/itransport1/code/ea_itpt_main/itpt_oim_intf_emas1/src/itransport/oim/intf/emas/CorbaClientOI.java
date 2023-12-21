package itransport.oim.intf.emas;

import java.util.Date;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.oim.oie.corba.EMAS_OI_Interface;
import itransport.oim.oie.corba.EMAS_OI_InterfaceHelper;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Interface between EMAS and OI engine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.5
 */

public class CorbaClientOI {
	private static Logger log = Logger.getLogger(CorbaClientOI.class);

	private static boolean _ready;

	private static long linkDownTime = 0;

	static EMAS_OI_Interface _emas_oi_intf = null;

	public static void init() {
		Properties p = System.getProperties();
		p.put("ORBInitRef", Configs.getORBInitRef());
		p.put("vbroker.orb.enableBiDir", "both");// server|both|none
		System.setProperties(p);

		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			String fullname = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
					+ Configs.getEMASOIInterfaceName();
			log.info("init() Start, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);

			org.omg.CORBA.Object obj = context.resolve(ns_fullname);
			_emas_oi_intf = EMAS_OI_InterfaceHelper.narrow(obj);

			// actually call the server to see if it is really up
			_emas_oi_intf.EO_Ping();

			_ready = true;
		} catch (Exception e) {
			_ready = false;
			log.error(e);
		}
		log.info("init() End");
	}

	public static boolean isReady() {
		return _ready;
	}

	public static void linkUp() {
		if (!_ready) {
			log.warn("CorbaClientOI not ready");
			return;
		}

		try {
			if (linkDownTime == 0) { // this is first time our link up
				log.info("CorbaClientOI.linkUp, linkDownTime=" + 0);
				_emas_oi_intf.EO_EMASLinkUp(0);
			} else {
				int temp = (int) (System.currentTimeMillis() / 1000 - linkDownTime);
				log.info("CorbaClientOI.linkUp, linkDownTime=" + temp);
				_emas_oi_intf.EO_EMASLinkUp(temp);
			}
		} catch (Exception e) {
			log.error(e);
			_ready = false;
		}
	}

	public static void linkDown() {
		if (!_ready) {
			log.warn("CorbaClientOI not ready");
			return;
		}

		try {
			linkDownTime = System.currentTimeMillis() / 1000;
			_emas_oi_intf.EO_EMASLinkDown();
			log.warn("CorbaClientOI.linkDown, linkDownTime=" + 0);
		} catch (Exception e) {
			log.error(e);
			_ready = false;
		}
	}

	public static void EO_RT_Attribute(java.lang.String[] EquipmentId, java.lang.String[] AttributeType,
			java.lang.String[] AttributeValue, long[] DetectDate) throws org.omg.CORBA.DATA_CONVERSION, Exception {
		log.info("EO_RT_Attribute() Start, EquipmentId.length=" + EquipmentId.length + ", AttributeType.length="
				+ AttributeType.length + ", AttributeValue.length=" + AttributeValue.length + ", DetectDate.length="
				+ DetectDate.length);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_RT_Attribute(EquipmentId, AttributeType, AttributeValue, DetectDate);
			log.info("EO_RT_Attribute() End");
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			throw e;
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int EO_Ping() throws Exception {
		if (!_ready) {
			log.warn("EO_Ping(), CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			return _emas_oi_intf.EO_Ping();
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int EO_RT_Attribute_End() throws Exception {
		log.info("EO_RT_Attribute_End()");
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			return _emas_oi_intf.EO_RT_Attribute_End();
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_Traffic_Alert(long DetectDate, java.lang.String EquipmentId,
			java.lang.String TrafficAlertCode, java.lang.String Description) throws Exception {
		log.info("EO_Traffic_Alert() Start, DetectDate=" + new Date(DetectDate) + ", EquipmentId=" + EquipmentId
				+ ", TrafficAlertCode=" + TrafficAlertCode + ", Description=" + Description);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_Traffic_Alert(DetectDate, EquipmentId, TrafficAlertCode, Description);
			log.info("EO_Traffic_Alert() End");
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			eqtDataError(EquipmentId, "Traffic Alert, code=" + TrafficAlertCode + ", Desc=" + Description, e);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}

	}

	public static void EO_Technical_Alarm(long DetectDate, java.lang.String EquipmentId, java.lang.String AlarmCode,
			java.lang.String FreeText) throws Exception {
		log.info("EO_Technical_Alarm() Start, DetectDate=" + new Date(DetectDate) + ", EquipmentId=" + EquipmentId
				+ ", AlarmCode=" + AlarmCode + ", FreeText=" + FreeText);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_Technical_Alarm(DetectDate, EquipmentId, AlarmCode, FreeText);
			log.info("EO_Technical_Alarm() End");
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			eqtDataError(EquipmentId, "Tech Alarm, code=" + AlarmCode + ", Free Text=" + FreeText, e);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}

	}

	public static void EO_Remote_Control_FELS_ACK(java.lang.String CommandIdentifier, int AckCode) throws Exception {
		log.info("EO_Remote_Control_FELS_ACK() Start, CommandIdentifier=" + CommandIdentifier + ", AckCode=" + AckCode);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_Remote_Control_FELS_ACK(CommandIdentifier, AckCode);
			log.info("EO_Remote_Control_FELS_ACK() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_Remote_Control_CCS_ACK(java.lang.String CommandIdentifier, int AckCode) throws Exception {
		log.info("EO_Remote_Control_CCS_ACK() Start, CommandIdentifier=" + CommandIdentifier + ", AckCode=" + AckCode);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_Remote_Control_CCS_ACK(CommandIdentifier, AckCode);
			log.info("EO_Remote_Control_CCS_ACK() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_Traffic_Measure(java.lang.String FELSCode,
			itransport.EMASTrafficMeasure[] TrafficMeasureSequence) throws Exception {
		log.info("EO_Traffic_Measure() Start, FELSCode=" + FELSCode + ", TrafficMeasureSequence.length="
				+ TrafficMeasureSequence.length);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_Traffic_Measure(FELSCode, TrafficMeasureSequence);
			log.info("EO_Traffic_Measure() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_PMCS_Measure(long[] DetectDate, java.lang.String[] EquipmentId, long[] MeasureTypeCode,
			float[] Measure, boolean saveToHisDB) throws org.omg.CORBA.DATA_CONVERSION, Exception {
		log.info("EO_PMCS_Measure() Start, DetectDate.length=" + DetectDate.length + ", EquipmentId.length="
				+ EquipmentId.length + ", MeasureTypeCode.length=" + MeasureTypeCode.length + ", Measure.length="
				+ Measure.length + ", saveToHisDB=" + saveToHisDB);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_PMCS_Measure(DetectDate, EquipmentId, MeasureTypeCode, Measure, saveToHisDB);
			log.info("EO_PMCS_Measure() End");
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			throw e;
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_Avalanche_Filtering_ACK(java.lang.String CommandIdentifier, int AcknowledgementCode)
			throws Exception {
		log.info("EO_Avalanche_Filtering_ACK() Start, CommandIdentifier=" + CommandIdentifier + ", AcknowledgementCode="
				+ AcknowledgementCode);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_Avalanche_Filtering_ACK(CommandIdentifier, AcknowledgementCode);
			log.info("EO_Avalanche_Filtering_ACK() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_CLAID_Control_ACK(java.lang.String CommandIdentifier, int AcknowledgementCode)
			throws Exception {
		log.info("EO_CLAID_Control_ACK() Start, CommandIdentifier=" + CommandIdentifier + ", AcknowledgementCode="
				+ AcknowledgementCode);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_CLAID_Control_ACK(CommandIdentifier, AcknowledgementCode);
			log.info("EO_CLAID_Control_ACK() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_AP_Start(int els_id, int actionPlanID, short numControl, short numFax, short numPaging,
			short numPhone) throws Exception {
		log.info("EO_AP_Start() Start, els_id=" + els_id + ", actionPlanID=" + actionPlanID + ", numControl="
				+ numControl + ", numFax=" + numFax + ", numPaging=" + numPaging + ", numPhone=" + numPhone);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_AP_Start(els_id, actionPlanID, numControl, numFax, numPaging, numPhone);
			log.info("EO_AP_Start() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_AP_Ctrl_Msg(int els_id, int actionPlanID, String requestID, String equipInst, String attr,
			String value) throws Exception {
		log.info("EO_AP_Ctrl_Msg() Start, els_id=" + els_id + ", actionPlanID=" + actionPlanID + ", requestID="
				+ requestID + ", equipInst=" + equipInst + ", attr=" + attr + ", value=" + value);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_AP_Ctrl_Msg(els_id, actionPlanID, requestID, equipInst, attr, value);
			log.info("EO_AP_Ctrl_Msg() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_AP_Fax_Msg(int els_id, int actionPlanID, String requestID, String firstName, String lastName,
			String groupName, String faxNumber) throws Exception {
		log.info("EO_AP_Fax_Msg() Start, els_id=" + els_id + ", actionPlanID=" + actionPlanID + ", requestID="
				+ requestID + ", firstName=" + firstName + ", lastName=" + lastName + ", groupName=" + groupName
				+ ", faxNumber" + faxNumber);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_AP_Fax_Msg(els_id, actionPlanID, requestID, firstName, lastName, groupName, faxNumber);
			log.info("EO_AP_Fax_Msg() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_AP_Pager_Msg(int els_id, int actionPlanID, String requestID, String firstName,
			String lastName, String pagerNumber, String msg) throws Exception {
		log.info("EO_AP_Pager_Msg() Start, els_id=" + els_id + ", actionPlanID=" + actionPlanID + ", requestID="
				+ requestID + ", firstName=" + firstName + ", lastName=" + lastName + ", pagerNumber=" + pagerNumber
				+ ", msg" + msg);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_AP_Pager_Msg(els_id, actionPlanID, requestID, firstName, lastName, pagerNumber, msg);
			log.info("EO_AP_Pager_Msg() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_AP_Phone_Msg(int els_id, int actionPlanID, String requestID, String firstName,
			String lastName, String phoneNumber, String groupName) throws Exception {
		log.info("EO_AP_Phone_Msg() Start, els_id=" + els_id + ", actionPlanID=" + actionPlanID + ", requestID="
				+ requestID + ", firstName=" + firstName + ", lastName=" + lastName + ", phoneNumber=" + phoneNumber
				+ ", groupName" + groupName);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_AP_Phone_Msg(els_id, actionPlanID, requestID, firstName, lastName, phoneNumber, groupName);
			log.info("EO_AP_Phone_Msg() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_AP_End(int els_id, int actionPlanID) throws Exception {
		log.info("EO_AP_End() Start, els_id=" + els_id + ", actionPlanID=" + actionPlanID);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			_emas_oi_intf.EO_AP_End(els_id, actionPlanID);
			log.info("EO_AP_End() End");
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_TravelTime_Update(itransport.TravelTimeData[] ttList) throws Exception {
		log.info("EO_TravelTime_Update() Start, ttList.length=" + ttList.length);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			int ret = _emas_oi_intf.EO_TravelTime_Update(ttList);
			log.info("EO_TravelTime_Update() End, ret=" + ret);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static void EO_Vms_Update(long[] DetectDate, String[] EquipmentId, String[] AttributeType,
			itransport.EMAS_VMS_Msg[] vmsMsg) throws Exception {
		log.info("EO_Vms_Update() Start, DetectDate.length=" + DetectDate.length + ", EquipmentId.length="
				+ EquipmentId.length + ", AttributeType.length=" + AttributeType.length + ", vmsMsg.length="
				+ vmsMsg.length);
		if (!_ready) {
			log.warn("CorbaClientOI not Ready");
			return;
		}

		try {
			int ret = _emas_oi_intf.EO_Vms_Update(DetectDate, EquipmentId, AttributeType, vmsMsg);
			log.info("EO_Vms_Update() End, ret=" + ret);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	private static void eqtDataError(String eqtID, String msg, org.omg.CORBA.DATA_CONVERSION e) {
		log.error("Eqt Data Error, Eqt ID=" + eqtID + ", " + msg, e);
	}

}
