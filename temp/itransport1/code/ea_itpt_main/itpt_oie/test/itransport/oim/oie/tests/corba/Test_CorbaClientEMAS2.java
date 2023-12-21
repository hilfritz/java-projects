package itransport.oim.oie.tests.corba;
import itransport.EMASTrafficMeasureSeqHolder;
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
import itransport.T_TED_SeqHolder;
import itransport.T_TID_SeqHolder;
import itransport.T_TMD_SeqHolder;
import itransport.T_TTD_SeqHolder;
import itransport.Tech_Alarm_EMAS_SeqHolder;
import itransport.Traffic_Alert_EMAS_SeqHolder;
import itransport.oim.emasintf2.corba.OI_EMAS_Interface2;
import itransport.oim.emasintf2.corba.OI_EMAS_Interface2Helper;
import itransport.oim.oie.Configs;

import java.util.Calendar;
import java.util.Properties;

import junit.framework.TestCase;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;

public class Test_CorbaClientEMAS2 extends TestCase {

	private OI_EMAS_Interface2 emas2 = null;

	@Override
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("C:/Projects/itransport/dev/itpt_main/itpt_oie/target/generated-package/data-dev-steria/oiengine.properties");

		// Init ORB
		Properties p = System.getProperties();

		p.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
		p.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");

		String temp = Configs.getORBInitRef();
		p.put("ORBInitRef", temp);

		System.setProperties(p);
		String[] args = new String[0]; // to make ORB.init() happy
		ORB orb = ORB.init(args, null);

		// NAming Context
		org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
		org.omg.CosNaming.NamingContextExt context = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

		// Get EMAS2 client
		String fullname = Configs.getProjectContextName() + "/" + Configs.getEMASContextName() + "/"
				+ Configs.getOI_EMASInterface2Name();
		NameComponent[] ns_fullname = context.to_name(fullname);
		obj = context.resolve(ns_fullname);

		emas2 = OI_EMAS_Interface2Helper.narrow(obj);
	}

	@Override
	public void tearDown() throws Exception {
	}

	public void test_GetCurrentAlarms() {
		Tech_Alarm_EMAS_SeqHolder seq = new Tech_Alarm_EMAS_SeqHolder();
		emas2.OE_GetCurrentAlarms(seq);
		assertTrue(seq.value.length > 0);
	}

	public void test_Label() {
		assertTrue(emas2.OE_CreateNewLabel(1, 1, "label1", 100) > 0);
		assertTrue(emas2.OE_DeleteLabel(1, 1) > 0);

		emas2.OE_ModifyLabel(1, 1, "label1a", 101);
	}

	public void test_IR_Label() {
		IR_Label_Struct_SeqHolder seq = new IR_Label_Struct_SeqHolder();
		assertTrue(emas2.OE_GetConfig_IR_Label(0, seq) > 0);
		assertTrue(emas2.OE_UpdateList_IR_Label(0, seq.value) > 0);
	}

	public void test_Scenario() {
		T_SCN_PROG_SeqHolder scn_prog = new T_SCN_PROG_SeqHolder();
		assertTrue(emas2.OE_GetScheduledScenario(scn_prog) > 0);
		assertTrue(emas2.OE_DeleteScheduledScn(0) > 0);
		assertTrue(emas2.OE_InsertScenario(50, 1, 1, "Scenar1", new T_CMD[0]) > 0);

		T_SCN_SeqHolder scn_result = new T_SCN_SeqHolder();
		assertTrue(emas2.OE_GetSenario(1, 1, scn_result) > 0);
		assertTrue(emas2.OE_DeleteScenario(0) > 0);
		assertTrue(emas2.OE_SetScheduleScn(154, 1, System.currentTimeMillis(), 1, 654) > 0);
		assertTrue(emas2.OE_UpdateScenario(50, 1, 1, 1, "Scenar1a", new T_CMD[0]) > 0);
	}

	public void test_VMSCategory() {

		assertTrue(emas2.OE_InsertVMSCategory(154, "cat") > 0);
		assertTrue(emas2.OE_UpdateVMSCategory(154, "cata") > 0);
		assertTrue(emas2.OE_DeleteVMSCategory(154) > 0);
	}

	public void test_ELS() {

		T_ELS_SeqHolder T_ELS_Sequence = new T_ELS_SeqHolder();
		Calendar deb = Calendar.getInstance();
		deb.set(Calendar.YEAR, 1900);
		assertTrue(emas2.OE_GetPastAndCurrentELS(deb.getTimeInMillis(), System.currentTimeMillis(), T_ELS_Sequence) > 0);

		T_ELS ELS = T_ELS_Sequence.value[0];
		ELS.ELSID = 49877;

		assertTrue(emas2.OE_ELS_Creation(ELS) > 0);

		T_ELSHolder ELS_result = new T_ELSHolder();
		assertTrue(emas2.OE_GetELS(T_ELS_Sequence.value[0].ELSID, ELS_result) > 0);

		assertTrue(emas2.OE_UpdateELS(ELS) > 0);
		assertTrue(emas2.OE_ELS_Deletion(ELS.ELSID) > 0);
	}

	public void test_Alerts() {
		Traffic_Alert_EMAS_SeqHolder alerts = new Traffic_Alert_EMAS_SeqHolder();
		assertTrue(emas2.OE_GetCurrentAlerts(alerts) > 0);

	}

	public void test_PastDatas() {
		PMCSSeqHolder PMCS_result = new PMCSSeqHolder();
		Calendar deb = Calendar.getInstance();
		deb.add(Calendar.DAY_OF_YEAR, -10);
		assertTrue(emas2.OE_GetPastPMCSMeasures(deb.getTimeInMillis(), System.currentTimeMillis(), PMCS_result) > 0);

		SatusChangeSeqHolder status_result = new SatusChangeSeqHolder();
		assertTrue(emas2.OE_GetPastStatusChanges(deb.getTimeInMillis(), System.currentTimeMillis(), status_result) > 0);

		Tech_Alarm_EMAS_SeqHolder alarms = new Tech_Alarm_EMAS_SeqHolder();
		assertTrue(emas2.OE_GetPastTechnicalAlarms(deb.getTimeInMillis(), System.currentTimeMillis(), alarms) > 0);

		Traffic_Alert_EMAS_SeqHolder alerts = new Traffic_Alert_EMAS_SeqHolder();
		assertTrue(emas2.OE_GetPastTrafficAlerts(deb.getTimeInMillis(), System.currentTimeMillis(), alerts) > 0);

		EMASTrafficMeasureSeqHolder traffic_measure_result = new EMASTrafficMeasureSeqHolder();
		assertTrue(emas2.OE_GetPastTrfficMeasures(deb.getTimeInMillis(), System.currentTimeMillis(),
				traffic_measure_result) > 0);

	}

	public void test_VMS_TED() {
		T_TED_SeqHolder vms_result = new T_TED_SeqHolder();
		assertTrue(emas2.OE_GetVMS_TED(1, 1, vms_result) > 0);
		assertTrue(emas2.OE_SetVMS_TED(1, 1, 1, vms_result.value) > 0);
	}

	public void test_VMS_TID() {
		T_TID_SeqHolder vms_result = new T_TID_SeqHolder();
		assertTrue(emas2.OE_GetVMS_TID(1, 1, vms_result) > 0);
		assertTrue(emas2.OE_SetVMS_TID(1, 1, 1, vms_result.value) > 0);
	}

	public void test_VMS_TMD() {
		T_TMD_SeqHolder vms_result = new T_TMD_SeqHolder();
		assertTrue(emas2.OE_GetVMS_TMD(1, 1, vms_result) > 0);
		assertTrue(emas2.OE_SetVMS_TMD(1, 1, 1, vms_result.value) > 0);
	}

	public void test_VMS_TTD() {
		T_TTD_SeqHolder vms_result = new T_TTD_SeqHolder();
		assertTrue(emas2.OE_GetVMS_TTD(1, 1, vms_result) > 0);
		assertTrue(emas2.OE_SetVMS_TTD(1, 1, 1, vms_result.value) > 0);
	}

	public void test_Ping() {
		emas2.OE_Ping();
	}

	public void test_Recipients() {
		Recipient_Struct_SeqHolder seq = new Recipient_Struct_SeqHolder();
		assertTrue(emas2.OE_ReadRecipients(seq) > 0);
	}

}
