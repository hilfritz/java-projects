package itransport.oim.intf.emas2;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.ANYSeqHolder;
import itransport.EMASLaneTrafficMeasureSeqHolder;
import itransport.EMASTrafficMeasureSeqHolder;
import itransport.IR_Label_Struct;
import itransport.IR_Label_Struct_SeqHolder;
import itransport.PMCSSeqHolder;
import itransport.Recipient_Struct_SeqHolder;
import itransport.SatusChangeSeqHolder;
import itransport.T_CMD;
import itransport.T_ELS;
import itransport.T_ELSHolder;
import itransport.T_ELS_SeqHolder;
import itransport.T_SCN_PROG_SeqHolder;
import itransport.T_SCN_SeqHolder;
import itransport.T_TED;
import itransport.T_TED_SeqHolder;
import itransport.T_TEP;
import itransport.T_TEP_SeqHolder;
import itransport.T_TIC;
import itransport.T_TIC_SeqHolder;
import itransport.T_TID;
import itransport.T_TID_SeqHolder;
import itransport.T_TIP;
import itransport.T_TIP_SeqHolder;
import itransport.T_TMD;
import itransport.T_TMD_SeqHolder;
import itransport.T_TSP;
import itransport.T_TSP_SeqHolder;
import itransport.T_TTD;
import itransport.T_TTD_SeqHolder;
import itransport.T_TTP;
import itransport.T_TTP_SeqHolder;
import itransport.Tech_Alarm_EMAS_SeqHolder;
import itransport.Traffic_Alert_EMAS_SeqHolder;
import itransport.oim.emasintf2.corba.OI_EMAS_Interface2;
import itransport.oim.emasintf2.corba.OI_EMAS_Interface2Helper;
import itransport.oim.emasintf2.corba.OI_EMAS_Interface2POA;

public class CorbaServerOI extends OI_EMAS_Interface2POA {
	private static Logger log = Logger.getLogger(CorbaServerOI.class);
	private static boolean _ready = false;

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		try {
			POA my_poa = GlobalVars.getPOA("OI_EMAS_Interface_poa");
			CorbaServerOI servant = new CorbaServerOI();

			// Decide on the ID for the servant
			byte[] ap_id = my_poa.activate_object(servant);
			OI_EMAS_Interface2 ap = OI_EMAS_Interface2Helper.narrow(my_poa.id_to_reference(ap_id));

			// get naming context
			NamingContextExt rootContext = GlobalVars.getNamingContext();

			// resolve project context
			String name1 = Configs.getProjectContextName();
			NamingContext context1 = GlobalVars.bindContext(rootContext, name1);

			// resolve intermediate context
			String name2 = Configs.getEMASContextName();
			NamingContext context2 = GlobalVars.bindContext(context1, name2);

			// then we bind our interface
			String interfaceName = Configs.getOIEMASInterfaceName();
			NameComponent[] ns_name = { new NameComponent(interfaceName, "") };
			context2.rebind(ns_name, ap);

			// activate servant
			my_poa.the_POAManager().activate();
			_ready = true;
			runOrb();
		} catch (Exception e) {
			_ready = false;
			log.error(e);
		}
	}

	private static void runOrb() {
		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				log.debug("Entering the ORB event loop...");
				GlobalVars.orb.run();
				log.debug("runOrb() exits");
			}
		}, "CorbaServerOI");
		d.start();
	}

	@Override
	public void OE_Shutdown() {
		log.info("OE_Shutdown()");
		GlobalVars.exit = true;
	}

	@Override
	public int OE_SelfPing() {
		log.info("OE_SelfPing()");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int OE_Ping() {
		log.info("OE_Ping()");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int OE_ReadRecipients(Recipient_Struct_SeqHolder seq) {
		log.info("OE_ReadRecipients Start");
		int ret = Misc.readRecipients(seq);
		log.info("OE_ReadRecipients End, ret=" + ret + ", seq.length=" + seq.value.length);
		return ret;
	}

	@Override
	public int OE_ModifyLabel(int label_type, int label_id, String label, int label_position) {
		log.info("OE_CreateNewLabel Start, label_type=" + label_type + ", label_id=" + label_id + ", label=" + label
				+ ", label_position=" + label_position);
		int ret = Labels.modifyLabel(label_type, label_id, label, label_position);
		log.info("OE_CreateNewLabel End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_DeleteLabel(int label_type, int label_id) {
		log.info("OE_DeleteLabel Start, label_type=" + label_type + ", label_id=" + label_id);
		int ret = Labels.deleteLabel(label_type, label_id);
		log.info("OE_DeleteLabel End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_CreateNewLabel(int label_type, int label_id, String label, int label_position) {
		log.info("OE_CreateNewLabel Start, label_type=" + label_type + ", label_id=" + label_id + ", label=" + label
				+ ", label_position=" + label_position);
		int ret = Labels.createNewLabel(label_type, label_id, label, label_position);
		log.info("OE_CreateNewLabel End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_UpdateList_IR_Label(int label_type, IR_Label_Struct[] seq) {
		log.info("OE_UpdateList_IR_Label Start, label_type=" + label_type + ", seq.length=" + seq.length);
		int ret = GlobalVars.RETURN_SUCCESS;

		// Get
		IR_Label_Struct_SeqHolder seqHolder = new IR_Label_Struct_SeqHolder();
		if (Labels.getLabels(label_type, seqHolder) != GlobalVars.RETURN_SUCCESS) {
			log.info("OE_UpdateList_IR_Label End, ret=" + GlobalVars.RETURN_FAILED);
			return GlobalVars.RETURN_FAILED;
		}

		// Delete
		IR_Label_Struct[] oldSeq = seqHolder.value;
		for (IR_Label_Struct l : oldSeq) {
			Labels.deleteLabel(label_type, l.label_id);
		}

		// Create
		for (IR_Label_Struct l : seq) {
			if (l.label_pos == -1)
				continue;
			ret = Labels.createNewLabel(label_type, l.label_id, l.label_desc, l.label_pos);
		}

		log.info("OE_UpdateList_IR_Label End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetConfig_IR_Label(int label_type, IR_Label_Struct_SeqHolder seq) {
		log.info("OE_GetConfig_IR_Label Start, label_type=" + label_type);
		int ret = Labels.getLabels(label_type, seq);
		log.info("OE_GetConfig_IR_Label End, ret=" + ret + ", seq.length=" + seq.value.length);
		return ret;
	}

	@Override
	public int OE_GetPastTrfficMeasures(long beginning_date, long Ending_date,
			EMASTrafficMeasureSeqHolder traffic_measure_result) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(Ending_date);
		log.info("OE_GetPastTrfficMeasures Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastTrafficMeasures(sDate, eDate, traffic_measure_result);
		log.info("OE_GetPastTrfficMeasures End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetPastTrafficAlerts(long beginning_date, long Ending_date, Traffic_Alert_EMAS_SeqHolder alerts) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(Ending_date);
		log.info("OE_GetPastTrafficAlerts Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastTrafficAlerts(sDate, eDate, alerts);
		log.info("OE_GetPastTrafficAlerts End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetPastPMCSMeasures(long beginning_date, long Ending_date, PMCSSeqHolder PMCS_result) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(Ending_date);
		log.info("OE_GetPastPMCSMeasures Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastPMCSMeasures(sDate, eDate, PMCS_result);
		log.info("OE_GetPastTrfficMeasures End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetCurrentAlerts(Traffic_Alert_EMAS_SeqHolder alerts) {
		log.info("OE_GetCurrentAlerts Start");
		int ret = TrafficMeasure.getCurrentAlerts(alerts);
		log.info("OE_GetCurrentAlerts End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetPastTechnicalAlarms(long beginning_date, long ending_date, Tech_Alarm_EMAS_SeqHolder alarms) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(ending_date);
		log.info("OE_GetPastTechnicalAlarms Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastTechnicalAlarms(sDate, eDate, alarms);
		log.info("OE_GetPastTechnicalAlarms End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetPastStatusChanges(long beginning_date, long ending_date, SatusChangeSeqHolder status_result) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(ending_date);
		log.info("OE_GetPastStatusChanges Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastStatusChanges(sDate, eDate, status_result);
		log.info("OE_GetPastStatusChanges End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetCurrentAlarms(Tech_Alarm_EMAS_SeqHolder alarms) {
		log.info("OE_GetCurrentAlarms Start");
		int ret = TrafficMeasure.getCurrentAlarms(alarms);
		log.info("OE_GetCurrentAlarms End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetELS(int ELSID, T_ELSHolder ELS_result) {
		log.info("OE_GetELS Start, ELSID=" + ELSID);
		int ret = ELSHandling.getELS(ELSID, ELS_result);
		log.info("OE_GetELS End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetVMS_TTD(int ExCode, int LabelNo, T_TTD_SeqHolder vms_result) {
		log.info("OE_GetVMS_TTD Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTTD(ExCode, LabelNo, vms_result);
		log.info("OE_SetVMS_TTD End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TMD(int ExCode, int LabelNo, T_TMD_SeqHolder vms_result) {
		log.info("OE_GetVMS_TMD Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTMD(ExCode, LabelNo, vms_result);
		log.info("OE_SetVMS_TMD End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TED(int ExCode, int LabelNo, T_TED_SeqHolder vms_result) {
		log.info("OE_GetVMS_TED Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTED(ExCode, LabelNo, vms_result);
		log.info("OE_SetVMS_TED End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TID(int ExCode, int LabelNo, T_TID_SeqHolder vms_result) {
		log.info("OE_GetVMS_TID Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTID(ExCode, LabelNo, vms_result);
		log.info("OE_SetVMS_TID End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	@Deprecated
	public int OE_GetVMS(String vmstype, int ExCode, int LabelNo, ANYSeqHolder vms_result) {
		return 0;
	}

	@Override
	public int OE_GetSenario(int scntype, int scndeactivation, T_SCN_SeqHolder scn_result) {
		log.info("OE_GetSenario Start, scntype=" + scntype + ", scndeactivation=" + scndeactivation);
		int ret = Scenario.getScenario(scntype, scndeactivation, scn_result);
		log.info("OE_GetSenario End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetScheduledScenario(T_SCN_PROG_SeqHolder scn_prog) {
		log.info("OE_GetScheduledScenario Start");
		int ret = Scenario.getScheduledScn(scn_prog);
		log.info("OE_GetScheduledScenario End, ret=" + ret + ", scn_prog.length=" + scn_prog.value.length);
		return ret;
	}

	@Override
	public int OE_GetPastAndCurrentELS(long StartDate, long EndDate, T_ELS_SeqHolder T_ELS_Sequence) {
		log.info("OE_DeleteScheduledScn Start, StartDate=" + new Date(StartDate) + ", EndDate=" + new Date(EndDate));
		int ret = ELSHandling.getPastAndCurrentELS(StartDate, EndDate, T_ELS_Sequence);
		log.info("OE_DeleteScheduledScn End, ret=" + ret + ", T_ELS_Sequence.length=" + T_ELS_Sequence.value.length);
		return ret;
	}

	@Override
	public int OE_DeleteScheduledScn(int ScheduleID) {
		log.info("OE_DeleteScheduledScn Start, ScheduleID=" + ScheduleID);
		int ret = Scenario.deleteScheduledScn(ScheduleID);
		log.info("OE_DeleteScheduledScn End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetScheduleScn(int ScheduleID, int ScenarioID, long ScheduleDate, int FrequencyType, int Frequency) {
		log.info("OE_SetScheduleScn Start, ScheduleID=" + ScheduleID + ", ScenarioID=" + ScenarioID + ", ScheduleDate"
				+ new Date(ScheduleDate) + ", FrequencyType=" + FrequencyType + ", Frequency" + Frequency);
		int ret = Scenario.setScheduledScn(ScheduleID, ScenarioID, ScheduleDate, FrequencyType, Frequency);
		log.info("OE_SetScheduleScn End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_DeleteScenario(int SCNID) {
		log.info("OE_DeleteScenario Start, SCNID=" + SCNID);
		int ret = Scenario.deleteScenario(SCNID);
		log.info("OE_DeleteScenario End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_UpdateScenario(int scn_id, int FireMode, int DeactivationFlag, int InhibitionState,
			String ScenarioName, T_CMD[] cmdseq) {
		log.info("OE_UpdateScenario Start, FireMode=" + FireMode + ", DeactivationFlag=" + DeactivationFlag
				+ ", InhibitionState=" + InhibitionState + ", ScenarioName=" + ScenarioName + ", cmdseq.length="
				+ cmdseq.length);
		int ret = Scenario.updateScenario(scn_id, FireMode, DeactivationFlag, InhibitionState, ScenarioName, cmdseq);
		log.info("OE_UpdateScenario End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_InsertScenario(int FireMode, int DeactivationFlag, int InhibitionState, String ScenarioName,
			T_CMD[] cmdseq) {
		log.info("OE_InsertScenario Start, FireMode=" + FireMode + ", DeactivationFlag=" + DeactivationFlag
				+ ", InhibitionState=" + InhibitionState + ", ScenarioName=" + ScenarioName + ", cmdseq.length="
				+ cmdseq.length);
		int ret = Scenario.insertScenario(FireMode, DeactivationFlag, InhibitionState, ScenarioName, cmdseq);
		log.info("OE_InsertScenario End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_DeleteVMSCategory(int CategoryLabel) {
		log.info("OE_UpdateVMSCategory Start, CategoryLabel=" + CategoryLabel);
		int ret = VMSHandling.deleteVMSCategory(CategoryLabel);
		log.info("OE_UpdateVMSCategory End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_UpdateVMSCategory(int CategoryLabel, String CategoryName) {
		log.info("OE_UpdateVMSCategory Start, CategoryLabel=" + CategoryLabel + ", CategoryName" + CategoryName);
		int ret = VMSHandling.updateVMSCategory(CategoryLabel, CategoryName);
		log.info("OE_UpdateVMSCategory End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_InsertVMSCategory(int CategoryLabel, String CategoryName) {
		log.info("OE_InsertVMSCategory Start, CategoryLabel=" + CategoryLabel + ", CategoryName" + CategoryName);
		int ret = VMSHandling.insertVMSCategory(CategoryLabel, CategoryName);
		log.info("OE_InsertVMSCategory End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TTD(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TTD[] vmsSeq) {
		log.info("OE_SetVMS_TTD Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTTD(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TTD End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TED(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TED[] vmsSeq) {
		log.info("OE_SetVMS_TED Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTED(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TED End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TMD(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TMD[] vmsSeq) {
		log.info("OE_SetVMS_TMD Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTMD(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TMD End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TID(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TID[] vmsSeq) {
		log.info("OE_SetVMS_TID Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTID(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TID End, ret=" + ret);
		return ret;
	}

	@Override
	@Deprecated
	public int OE_SetVMS(String VMSType, int ExpresswayCode, int CategoryLabel, int OperationMode, Any[] vmsSeq) {
		return 0;
	}

	@Override
	public int OE_UpdateELS(T_ELS ELS) {
		log.info("OE_UpdateELS Start, els=" + ELS.toString().replace("\n", ""));
		int ret = ELSHandling.updateELS(ELS);
		log.info("OE_UpdateELS End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_ELS_Deletion(long ELS_Number) {
		log.info("OE_ELS_Creation Start, ELS_Number=" + ELS_Number);
		int ret = ELSHandling.deleteELS(ELS_Number);
		log.info("OE_ELS_Creation End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_ELS_Creation(T_ELS ELS) {
		log.info("OE_ELS_Creation Start, els=" + ELS.toString().replace("\n", ""));
		int ret = ELSHandling.insertELS(ELS);
		log.info("OE_ELS_Creation End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_GetVMS_TIC(int ExCode, int LabelNo, T_TIC_SeqHolder vms_result) {
		log.info("OE_GetVMS_TIC Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTIC(ExCode, LabelNo, vms_result);
		log.info("OE_GetVMS_TIC End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TSP(int ExCode, int LabelNo, T_TSP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TSP Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTSP(ExCode, LabelNo, vms_result);
		log.info("OE_GetVMS_TSP End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TEP(int ExCode, int LabelNo, T_TEP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TEP Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTEP(ExCode, LabelNo, vms_result);
		log.info("OE_GetVMS_TEP End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TIP(int ExCode, int LabelNo, T_TIP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TIP Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTIP(ExCode, LabelNo, vms_result);
		log.info("OE_GetVMS_TIP End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_GetVMS_TTP(int ExCode, int LabelNo, T_TTP_SeqHolder vms_result) {
		log.info("OE_GetVMS_TTP Start, ExCode=" + ExCode + ", LabelNo" + LabelNo);
		int ret = VMSHandling.getTTP(ExCode, LabelNo, vms_result);
		log.info("OE_GetVMS_TTP End, ret=" + ret + ", vms_result.length=" + vms_result.value.length);
		return ret;
	}

	@Override
	public int OE_SetVMS_TIC(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TIC[] vmsSeq) {
		log.info("OE_SetVMS_TIC Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTIC(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TIC End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TIP(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TIP[] vmsSeq) {
		log.info("OE_SetVMS_TIP Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTIP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TIP End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TSP(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TSP[] vmsSeq) {
		log.info("OE_SetVMS_TSP Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTSP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TSP End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TEP(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TEP[] vmsSeq) {
		log.info("OE_SetVMS_TEP Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTEP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TEP End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_SetVMS_TTP(int ExpresswayCode, int CategoryLabel, int OperationMode, T_TTP[] vmsSeq) {
		log.info("OE_SetVMS_TTP Start, ExpresswayCode=" + ExpresswayCode + ", CategoryLabel" + CategoryLabel
				+ ", OperationMode" + OperationMode + ", vmsSeq.length=" + vmsSeq.length);
		VMSHandling.preprocessing(vmsSeq);
		int ret = VMSHandling.setTTP(ExpresswayCode, CategoryLabel, OperationMode, vmsSeq);
		log.info("OE_SetVMS_TTP End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_Get5MinPastLaneTrafficMeasures(long beginning_date, long Ending_date,
			EMASLaneTrafficMeasureSeqHolder traffic_measure_result) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(Ending_date);
		log.info("OE_Get1MinPastLaneTrafficMeasures Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastLaneTrafficMeasures(sDate, eDate, true, traffic_measure_result);
		log.info("OE_Get1MinPastLaneTrafficMeasures End, ret=" + ret);
		return ret;
	}

	@Override
	public int OE_Get1MinPastLaneTrafficMeasures(long beginning_date, long Ending_date,
			EMASLaneTrafficMeasureSeqHolder traffic_measure_result) {
		Date sDate = new Date(beginning_date);
		Date eDate = new Date(Ending_date);
		log.info("OE_Get1MinPastLaneTrafficMeasures Start, begin=" + sDate + ", end=" + eDate);
		int ret = TrafficMeasure.getPastLaneTrafficMeasures(sDate, eDate, false, traffic_measure_result);
		log.info("OE_Get1MinPastLaneTrafficMeasures End, ret=" + ret);
		return ret;
	}
}
