package itransport.oim.oie.rtattr;

import java.sql.Connection;
import java.util.HashMap;

import org.apache.log4j.Logger;

/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Function process_RT_Attribute is the entry point when RT Attribute comes
 * from EMAS. </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Chen Gang
 * @version 1.0, 10 Jun 2003
 */
import itransport.ResponsePrdPlanStruct;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.intf.emas.EMAS_ITM;
import itransport.oim.oie.intf.emas.EMAS_WCA_OPE;
import itransport.oim.oie.intf.emas.EMAS_WEC_OPE;
import itransport.oim.oie.intf.umh.UMHAutomicAlarmHandling;
import itransport.oim.oie.pp.PP_Response_Buffer;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;

public class RTAttributeHandling {
	private static Logger log = Logger.getLogger(RTAttributeHandling.class);

	/**
	 * Apr. 22, 2005. Some rt attributes are not need so here we added a filter to
	 * discard them
	 * 
	 * @param class_id String
	 * @param attrType String
	 * @return boolean true: to process as usual, flase: OIE to discard this rt
	 *         attribute
	 */
	public static boolean passFilter(String class_id, String attrType) {
		return !Configs.getRTAttributeFilter().contains(class_id + "_" + attrType);
	}

	/**
	 * Some rt attributes are not need broadcast event, so here we added a filter to
	 * discard them
	 * 
	 * @param class_id String
	 * @param attrType String
	 * @return boolean true: to process as usual, flase: OIE to discard event of
	 *         this rt attribute version 6.12
	 */
	public static boolean passFilterEvent(String class_id, String attrType) {
		return !Configs.getRTAttributeFilterEvent().contains(class_id + "_" + attrType);
	}

	public static int process_RTAttibute_Batch(String class_id, String equipId, String attrType, String attrValue,
			long detDate, Connection OPECon, Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) {

		// added April 02, 2004, to hold the ope status of all equipment, so we
		// do not need
		// to read from database when we want to know the current status of an
		// equipment--Chen Gang
		if (attrType.equals("ope")) {

			if (EMAS_WCA_OPE.isEmasWCA(class_id)) {
				EMAS_WCA_OPE.handleWcaOpe(equipId, attrType, attrValue, detDate);
				return GlobalVars.RETURN_SUCCESS;
			}

			if (EMAS_ITM.isEmasItm(class_id)) {
				EMAS_ITM.handleItmOpe(equipId, attrType, attrValue, detDate);
				return GlobalVars.RETURN_SUCCESS;
			}

			if (EMAS_WEC_OPE.isEmasWEC(class_id)) {
				EMAS_WEC_OPE.handleWecOpe(equipId, attrType, attrValue, detDate);
			}

			RTAttribute_OPE_Buffer.addOpeStatus(equipId, attrValue);
			UMHAutomicAlarmHandling.statusChanged_Ope(equipId, attrValue, detDate);// add for UMH, Chen Gang, Nov. 29,
																					// 2004
		}
		// end of added April 02, 2004,

		// in platform, check if there is a response plan defined for this event
		if (GlobalVars.isPlatformMode()) {
			String key = PP_Response_Buffer.makeKey(equipId, attrType, attrValue);

			if (PP_Response_Buffer.exist(key)) { // nor for fallback
				// ok, we have a plan for this event
				ResponsePrdPlanStruct data = PP_Response_Buffer.get(key);
				CorbaEventChannel.response_Plan_Trigger(data);
			}
		}

		Integer match_no = RTAttribute_ClassID_Mapping.getClassNumber(class_id);

		// see if this is a clearance of defect
		if (match_no == null) { // we can do nothing if we get a Unknown class
								// id
			log.error("RTAttributeHandling.process_RTAttibute_Batch(), Wrong Class ID, Equip ID=" + equipId
					+ ", Attr Type=" + attrType);
			return GlobalVars.RETURN_FAILED;
		}

		/* ver 6.27 - New FELS attribute,"dsm", fels node, and dsc is fels link */
		if (attrType.equalsIgnoreCase("dsm") && !class_id.equalsIgnoreCase("map")
				&& !class_id.equalsIgnoreCase("nio")) {
			match_no = new Integer(2);
		}
		// ///////////////////////////////////////////////////////////////////////

		// see if a clearance of Alarm from EMAS ,Yang xiaobo add new requipment
		// for Firm Alarm "stf"
		if ((attrType.startsWith("ds") && attrValue.equals("0"))
				|| (Reading_Alarm_Base.isFireReadingAlarm(class_id, attrType) && attrType.equals("stf")
						&& attrValue.equals("0"))) {
			if (Reading_Alarm_Base.isPMCSReadingAlarm(class_id, attrType)
					|| Reading_Alarm_Base.isFireReadingAlarm(class_id, attrType)) {
				ReadingAlarmHandling.handleClearanceFromEMAS(equipId, attrType, attrValue, detDate);

				return RTAttribute_UpdateDB.processBatch(equipId, attrType, attrValue, detDate, match_no.intValue(),
						OPECon, HISCon, init, vmsMessageChangedEqtId);
			} else {
				String alarm_id = Tech_Alarm_Base.ORIGIN_EMAS + "_" + equipId + "_" + attrType;
				TechAlarmHandling.handleClearanceFromEMAS(alarm_id);

				return RTAttribute_UpdateDB.processBatch(equipId, attrType, attrValue, detDate, match_no.intValue(),
						OPECon, HISCon, init, vmsMessageChangedEqtId);
			}
		}

		// see if this is a tagging event, in which case we shoud update tagging
		// buffer
		if (attrType.equals("sty")) { // tag")) {
			TaggingHandling.updateTagging(equipId, attrValue, "", "");
			return GlobalVars.RETURN_SUCCESS;
		}

		// if dem begins compression, we should save
		// equipid,attrtype,attrvalue,and detdate
		// into hashtable (new ones overwrite old one), then after compression
		// we first use
		// all data in the hashtable to call RTAttibuteHandling again (to update
		// corresponding
		// table), then return to mormal status.
		if (GlobalVars.isPlatformMode() && RTAttribute_Buffer_For_Compress.isCompressBegin()
				&& RTAttribute_Buffer_For_Compress.isAffected(class_id)) {
			RTAttribute_Buffer_For_Compress.saveStatus(equipId, attrType, attrValue, detDate);
		}

		// normal RT Attribute handling, update status into database
		try {
			log.debug("RTAttributeHandling.process_RTAttibute_Batch(), Call processBatch(), equipID=" + equipId
					+ "attrType=" + attrType + ", attrValue=" + attrValue + ", detDate=" + detDate + ",match_no="
					+ match_no.intValue());
			int ret = RTAttribute_UpdateDB.processBatch(equipId, attrType, attrValue, detDate, match_no.intValue(),
					OPECon, HISCon, init, vmsMessageChangedEqtId);
			log.debug("RTAttributeHandling.process_RTAttibute_Batch(), Call processBatch() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static boolean compressBegin(String[] table_names) {
		log.debug("RTAttributeHandling.compressBegin");
		return RTAttribute_Buffer_For_Compress.compressBegin(table_names);
	}

	public static boolean compressEnd(boolean success) {
		log.debug("RTAttributeHandling.compressEnd");
		return RTAttribute_Buffer_For_Compress.compressEnd(success);
	}

}
