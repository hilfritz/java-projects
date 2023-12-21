package itransport.oim.oie.corba.client;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.oim.emasintf2.corba.OI_EMAS_Interface2;
import itransport.oim.emasintf2.corba.OI_EMAS_Interface2Helper;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of oie_emas2 interface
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

public class CorbaClientEMAS2 {
	private static OI_EMAS_Interface2 _intf = null;
	private static boolean _ready = false;

	public static final int RETURN_SUCCESS_EMAS2 = 1;

	private static Logger log = Logger.getLogger(CorbaClientEMAS2.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			fullname = Configs.getProjectContextName() + "/" + Configs.getEMASContextName() + "/"
					+ Configs.getOI_EMASInterface2Name();
			log.info("Init CorbaClientEMAS2, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_EMAS_Interface2Helper.narrow(obj);
			_intf.OE_Ping();
			_ready = true;
			log.info("Init CorbaClientEMAS2 success:" + fullname);
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(System_ID.EMAS_INTERFACE2, "Init CorbaClientEMAS2 Failed, Try Again");
		}
		return _ready;
	}

	public static int logError(String name, int ret) {
		if (ret <= 0) {
			String msg = name + "() Failed, ret=" + ret;
			log.warn(msg);
			return GlobalVars.RETURN_FAILED;
		} else {
			String msg = name + "() Success, ret=" + ret;
			log.info(msg);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	public static int OE_ELS_Creation(itransport.T_ELS ELS) {
		log.info("OE_ELS_Creation(), ELS_ID=" + ELS.ELSID);
		if (!_ready) {
			log.warn("OE_ELS_Creation(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			// return value of OE_ELS_Creation is the els id (if >0) or oracle
			// code (if <0)
			int ret = _intf.OE_ELS_Creation(ELS);
			logError("OE_ELS_Creation", ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_ELS_Deletion(long ELS_Number) {
		log.info("OE_ELS_Deletion(), ELS_Number=" + ELS_Number);

		if (!_ready) {
			log.warn("OE_ELS_Deletion(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_ELS_Deletion(ELS_Number);
			return logError("OE_ELS_Deletion", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetPastAndCurrentELS(long StartDate, long EndDate, itransport.T_ELS_SeqHolder T_ELS_Sequence) {
		log.info("OE_GetPastAndCurrentELS(), StartDate=" + new Date(StartDate) + ", EndDate=" + new Date(EndDate));
		if (!_ready) {
			log.warn("OE_GetPastAndCurrentELS(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetPastAndCurrentELS(StartDate, EndDate, T_ELS_Sequence);
			log.info("OE_GetPastAndCurrentELS(), T_ELS_Sequence.length=" + T_ELS_Sequence.value.length);
			return logError("OE_GetPastAndCurrentELS", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_UpdateELS(itransport.T_ELS ELS) {
		log.info("OE_UpdateELS(), ELS_ID=" + ELS.ELSID);
		if (!_ready) {
			log.warn("OE_UpdateELS(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_UpdateELS(ELS);
			return logError("OE_UpdateELS", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS(java.lang.String VMSType, int ExpresswayCode, int CategoryLabel, int OperationMode,
			org.omg.CORBA.Any[] vmsSeq) {
		log.info("OE_SetVMS(), VMSType=" + VMSType + ", ExpresswayCode=" + ExpresswayCode + ", CategoryLabel="
				+ CategoryLabel + ", OperationMode=" + OperationMode);

		if (!_ready) {
			log.warn("OE_SetVMS(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS(VMSType, ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TID(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TID[] vmsSeq) {
		log.info("OE_SetVMS_TID(), ExpresswayCode=" + ExpresswayCode + ", CategoryLabel=" + CategoryLabel
				+ ", OperationMode=" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TID(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TID(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TID", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TMD(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TMD[] vmsSeq) {
		log.info("OE_SetVMS_TMD(), ExpresswayCode=" + ExpresswayCode + ", CategoryLabel=" + CategoryLabel
				+ ", OperationMode=" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TMD(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TMD(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TMD", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TED(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TED[] vmsSeq) {
		log.info("OE_SetVMS_TED(), ExpresswayCode=" + ExpresswayCode + ", CategoryLabel=" + CategoryLabel
				+ ", OperationMode=" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TED(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TED(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TED", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TTD(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TTD[] vmsSeq) {
		log.info("OE_SetVMS_TTD(), ExpresswayCode=" + ExpresswayCode + ", CategoryLabel=" + CategoryLabel
				+ ", OperationMode=" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		if (!_ready) {
			log.warn("OE_SetVMS_TTD(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TTD(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TTD", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_InsertVMSCategory(int CategoryLabel, java.lang.String CategoryName) {
		log.info("OE_InsertVMSCategory(), CategoryLabel=" + CategoryLabel + ", CategoryName=" + CategoryName);
		if (!_ready) {
			log.warn("OE_InsertVMSCategory(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_InsertVMSCategory(CategoryLabel, CategoryName);
			return logError("OE_InsertVMSCategory", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_UpdateVMSCategory(int CategoryLabel, java.lang.String CategoryName) {
		log.info("OE_UpdateVMSCategory(), CategoryLabel=" + CategoryLabel + ", CategoryName=" + CategoryName);
		if (!_ready) {
			log.warn("OE_UpdateVMSCategory(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_UpdateVMSCategory(CategoryLabel, CategoryName);
			return logError("OE_UpdateVMSCategory", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_DeleteVMSCategory(int CategoryLabel) {
		log.info("OE_DeleteVMSCategory(), CategoryLabel=" + CategoryLabel);

		if (!_ready) {
			log.warn("OE_DeleteVMSCategory(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_DeleteVMSCategory(CategoryLabel);
			return logError("OE_DeleteVMSCategory", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_InsertScenario(int FireMode, int DeactivationFlag, int InhibitionState,
			java.lang.String ScenarioName, itransport.T_CMD[] cmdseq) {
		log.info("OE_InsertScenario(), FireMode=" + FireMode + ", Deactive=" + DeactivationFlag + ", Inhibit="
				+ InhibitionState + ", ScenarioName=" + ScenarioName + ", cmdseq.length=" + cmdseq.length);
		if (!_ready) {
			log.warn("OE_InsertScenario(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_InsertScenario(FireMode, DeactivationFlag, InhibitionState, ScenarioName, cmdseq);
			// return value is scnario id (>0) or oracle error code (<=0)
			logError("OE_InsertScenario", ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_UpdateScenario(int scn_id, int FireMode, int DeactivationFlag, int InhibitionState,
			java.lang.String ScenarioName, itransport.T_CMD[] cmdseq) {
		log.info("OE_UpdateScenario(), scn_id=" + scn_id + ", FireMode=" + FireMode + ", Deactive=" + DeactivationFlag
				+ ", Inhibit=" + InhibitionState + ", ScenarioName=" + ScenarioName + ", cmdseq.length="
				+ cmdseq.length);
		if (!_ready) {
			log.warn("OE_UpdateScenario(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_UpdateScenario(scn_id, FireMode, DeactivationFlag, InhibitionState, ScenarioName,
					cmdseq);
			return logError("OE_UpdateScenario", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_DeleteScenario(int SCNID) {
		log.info("OE_DeleteScenario(), SCNID=" + SCNID);
		if (!_ready) {
			log.warn("OE_DeleteScenario(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_DeleteScenario(SCNID);
			return logError("OE_DeleteScenario", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetScheduleScn(int ScheduleID, int ScenarioID, long ScheduleDate, int FrequencyType,
			int Frequency) {
		log.info("OE_SetScheduleScn(), ScheduleID=" + ScheduleID + ", ScenarioID=" + ScenarioID + ", ScheduleDate"
				+ new Date(ScheduleDate) + ", FrequencyType=" + FrequencyType + ", Frequency=" + Frequency);
		if (!_ready) {
			log.warn("OE_SetScheduleScn(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetScheduleScn(ScheduleID, ScenarioID, ScheduleDate, FrequencyType, Frequency);
			return logError("OE_SetScheduleScn", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_DeleteScheduledScn(int ScheduleID) {
		log.info("OE_DeleteScheduledScn() Start, ScheduleID=" + ScheduleID);
		if (!_ready) {
			log.warn("OE_DeleteScheduledScn(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_DeleteScheduledScn(ScheduleID);
			return logError("OE_DeleteScheduledScn", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetScheduledScenario(itransport.T_SCN_PROG_SeqHolder scn_prog) {
		log.info("OE_GetScheduledScenario() Start");
		if (!_ready) {
			log.warn("OE_GetScheduledScenario(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetScheduledScenario(scn_prog);
			log.info("OE_GetScheduledScenario(), scn_prog.length=" + scn_prog.value.length);
			return logError("OE_GetScheduledScenario", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetSenario(int scntype, int scndeactivation, itransport.T_SCN_SeqHolder scn_result) {
		log.info("OE_GetSenario(), ScnType=" + scntype + ", Activation=" + scndeactivation);
		if (!_ready) {
			log.warn("OE_GetSenario(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			if (scndeactivation == 0)
				scndeactivation = 1;
			else
				scndeactivation = 0;
			int ret = _intf.OE_GetSenario(scntype, scndeactivation, scn_result);
			log.info("OE_GetSenario(), scn_result.length=" + scn_result.value.length);
			return logError("OE_GetSenario", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS(java.lang.String vmstype, int ExCode, int LabelNo, itransport.ANYSeqHolder vms_result) {
		log.info("OE_GetVMS(), vmsType=" + vmstype + ", Eway Code=" + ExCode + ", Lable No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS(vmstype, ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TID(int ExCode, int LabelNo, itransport.T_TID_SeqHolder vms_result) {
		log.info("OE_GetVMS_TID(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TID(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TID(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TID(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TID", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TED(int ExCode, int LabelNo, itransport.T_TED_SeqHolder vms_result) {
		log.info("OE_GetVMS_TED(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TED(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TED(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TED(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TED", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TMD(int ExCode, int LabelNo, itransport.T_TMD_SeqHolder vms_result) {
		log.info("OE_GetVMS_TMD(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TMD(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TMD(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TMD(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TMD", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TTD(int ExCode, int LabelNo, itransport.T_TTD_SeqHolder vms_result) {
		log.info("OE_GetVMS_TTD(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TTD(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TTD(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TTD(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TTD", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetELS(int ELSID, itransport.T_ELSHolder ELS_result) {
		log.info("OE_GetELS(), ELS ID=" + ELSID);
		if (!_ready) {
			log.warn("OE_GetELS(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetELS(ELSID, ELS_result);
			log.info("OE_GetELS(), ELS IR_ID=" + ELS_result.value.IR_ID);
			return logError("OE_GetELS", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetCurrentAlarms(itransport.Tech_Alarm_EMAS_SeqHolder alarms) {
		log.info("OE_GetCurrentAlarms()");
		if (!_ready) {
			log.warn("OE_GetCurrentAlarms(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetCurrentAlarms(alarms);
			log.info("OE_GetCurrentAlarms(), alarms.length=" + alarms.value.length);
			return logError("OE_GetCurrentAlarms", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetPastStatusChanges(long beginning_date, long ending_date,
			itransport.SatusChangeSeqHolder status_result) {
		log.info("OE_GetPastStatusChanges(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(ending_date));
		if (!_ready) {
			log.warn("OE_GetPastStatusChanges(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetPastStatusChanges(beginning_date, ending_date, status_result);
			log.info("OE_GetPastStatusChanges(), status_result.length=" + status_result.value.length);
			return logError("OE_GetPastStatusChanges", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetPastTechnicalAlarms(long beginning_date, long ending_date,
			itransport.Tech_Alarm_EMAS_SeqHolder alarms) {
		log.info("OE_GetPastTechnicalAlarms(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(ending_date));
		if (!_ready) {
			log.warn("OE_GetPastTechnicalAlarms(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetPastTechnicalAlarms(beginning_date, ending_date, alarms);
			log.info("OE_GetPastTechnicalAlarms(), alarms.length=" + alarms.value.length);
			return logError("OE_GetPastTechnicalAlarms", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_CurrentAlerts(itransport.Traffic_Alert_EMAS_SeqHolder alerts) {
		log.info("OE_CurrentAlerts()");
		if (!_ready) {
			log.warn("OE_CurrentAlerts(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetCurrentAlerts(alerts);
			log.info("OE_CurrentAlerts(), alerts.length=" + alerts.value.length);
			return logError("OE_CurrentAlerts", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetPastPMCSMeasures(long beginning_date, long Ending_date,
			itransport.PMCSSeqHolder PMCS_result) {
		log.info("OE_GetPastPMCSMeasures(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(Ending_date));
		if (!_ready) {
			log.warn("OE_GetPastPMCSMeasures(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetPastPMCSMeasures(beginning_date, Ending_date, PMCS_result);
			log.info("OE_GetPastPMCSMeasures(), PMCS_result.length=" + PMCS_result.value.length);
			return logError("OE_GetPastPMCSMeasures", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetPastTrafficAlerts(long beginning_date, long Ending_date,
			itransport.Traffic_Alert_EMAS_SeqHolder alerts) {
		log.info("OE_GetPastTrafficAlerts(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(Ending_date));
		if (!_ready) {
			log.warn("OE_GetPastTrafficAlerts(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetPastTrafficAlerts(beginning_date, Ending_date, alerts);
			log.info("OE_GetPastTrafficAlerts(), alerts.length=" + alerts.value.length);
			return logError("OE_GetPastTrafficAlerts", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	// for EMAS, there will be 1.6 million records for traffic measure in 7
	// days. so if we need
	// the data for more than days, it should be call separately by several
	// times.
	public static int OE_GetPastTrafficMeasures(long beginning_date, long Ending_date,
			itransport.EMASTrafficMeasureSeqHolder traffic_measure_result) {
		log.info("OE_GetPastTrafficMeasures(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(Ending_date));
		if (!_ready) {
			log.warn("OE_GetPastTrafficMeasures(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetPastTrfficMeasures(beginning_date, Ending_date, traffic_measure_result);
			log.info("OE_GetPastTrafficMeasures(), traffic_measure_result.length="
					+ traffic_measure_result.value.length);
			return logError("OE_GetPastTrafficMeasures", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_Get1MinPastLaneTrafficMeasures(long beginning_date, long Ending_date,
			itransport.EMASLaneTrafficMeasureSeqHolder traffic_measure_result) {
		log.info("OE_Get1MinPastLaneTrafficMeasures(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(Ending_date));
		if (!_ready) {
			log.warn("OE_Get1MinPastLaneTrafficMeasures(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Get1MinPastLaneTrafficMeasures(beginning_date, Ending_date, traffic_measure_result);
			log.info("OE_Get1MinPastLaneTrafficMeasures(), traffic_measure_result.length="
					+ traffic_measure_result.value.length);
			return logError("OE_Get1MinPastLaneTrafficMeasures", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_Get5MinPastLaneTrafficMeasures(long beginning_date, long Ending_date,
			itransport.EMASLaneTrafficMeasureSeqHolder traffic_measure_result) {
		log.info("OE_Get5MinPastLaneTrafficMeasures(), beginning_date=" + new Date(beginning_date) + ", ending_date="
				+ new Date(Ending_date));
		if (!_ready) {
			log.warn("OE_Get5MinPastLaneTrafficMeasures(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Get5MinPastLaneTrafficMeasures(beginning_date, Ending_date, traffic_measure_result);
			log.info("OE_Get5MinPastLaneTrafficMeasures(), traffic_measure_result.length="
					+ traffic_measure_result.value.length);
			return logError("OE_Get5MinPastLaneTrafficMeasures", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetConfig_IR_Label(int label_type, itransport.IR_Label_Struct_SeqHolder seq) {
		log.info("OE_GetConfig_IR_Label(), label_type=" + label_type);
		if (!_ready) {
			log.warn("OE_GetConfig_IR_Label(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetConfig_IR_Label(label_type, seq);
			log.info("OE_GetConfig_IR_Label(), seq.length=" + seq.value.length);
			return logError("OE_GetConfig_IR_Label", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_UpdateList_IR_Label(int label_type, itransport.IR_Label_Struct[] seq) {
		log.info("OE_UpdateList_IR_Label(), label_type=" + label_type + ", seq.length=" + seq.length);
		if (!_ready) {
			log.warn("OE_UpdateList_IR_Label(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_UpdateList_IR_Label(label_type, seq);
			return logError("OE_UpdateList_IR_Label", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_Ping() {
		if (!_ready) {
			log.warn("OE_Ping(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			_intf.OE_Ping();
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Shutdown() {
		log.info("OE_Shutdown()");
		try {
			_intf.OE_Shutdown();
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * Checks for Corba Connection between OI and EMAS. Makes use of EMAS corba call
	 * to obtain IR type 0 (accident). Assumes type 0 exists. EMAS database.
	 * 
	 * @return true if connection is ok. Else false.
	 */
	public static boolean isConnectionOK() {
		itransport.IR_Label_Struct_SeqHolder holder = new itransport.IR_Label_Struct_SeqHolder();
		try {
			int ret = _intf.OE_GetConfig_IR_Label(1, holder);
			logError("isConnectionOK", ret);
			if (ret == RETURN_SUCCESS_EMAS2) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			return false;
		}
	} // end isConnectionOK()

	public static int OE_SetVMS_TSP(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TSP[] vmsSeq) {
		log.info("OE_SetVMS_TID(), Eway Code=" + ExpresswayCode + ", Cate Label=" + CategoryLabel + ", Opt Mode="
				+ OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TSP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TSP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TSP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TEP(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TEP[] vmsSeq) {
		log.info("OE_SetVMS_TEP(), Eway Code=" + ExpresswayCode + ", Cate Label=" + CategoryLabel + ", Opt Mode="
				+ OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TEP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TEP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TEP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TIP(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TIP[] vmsSeq) {
		log.info("OE_SetVMS_TIP(), Eway Code=" + ExpresswayCode + ", Cate Label=" + CategoryLabel + ", Opt Mode="
				+ OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TIP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TIP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TIP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TTP(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TTP[] vmsSeq) {
		log.info("OE_SetVMS_TTP(), Eway Code=" + ExpresswayCode + ", Cate Label=" + CategoryLabel + ", Opt Mode="
				+ OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TTP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TTP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TTP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_SetVMS_TIC(int ExpresswayCode, int CategoryLabel, int OperationMode,
			itransport.T_TIC[] vmsSeq) {
		log.info("OE_SetVMS_TIC(), Eway Code=" + ExpresswayCode + ", Cate Label=" + CategoryLabel + ", Opt Mode="
				+ OperationMode + ", vmsSeq.length=" + vmsSeq.length);

		if (!_ready) {
			log.warn("OE_SetVMS_TIC(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_SetVMS_TIC(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
			return logError("OE_SetVMS_TIC", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TIP(int ExCode, int LabelNo, itransport.T_TIP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TIP(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TIP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TIP(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TIP(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TIP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TEP(int ExCode, int LabelNo, itransport.T_TEP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TEP(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TEP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TEP(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TEP(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TEP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TSP(int ExCode, int LabelNo, itransport.T_TSP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TSP(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TSP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TSP(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TSP(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TSP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TTP(int ExCode, int LabelNo, itransport.T_TTP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TTP(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TTP(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TTP(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TTP(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TTP", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OE_GetVMS_TIC(int ExCode, int LabelNo, itransport.T_TIC_SeqHolder vms_result) {
		log.info("OE_GetVMS_TIC(), Eway Code=" + ExCode + ", Label No=" + LabelNo);
		if (!_ready) {
			log.warn("OE_GetVMS_TIC(), CorbaClientEMAS2 not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_GetVMS_TIC(ExCode, LabelNo, vms_result);
			log.info("OE_GetVMS_TIC(), vms_result.length=" + vms_result.value.length);
			return logError("OE_GetVMS_TIC", ret);
		} catch (Exception e) {
			ErrorHandling.EMAS2CorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;
	}

}
