package itransport.oim.oie.tests.corba;

import itransport.PrdPlanHeaderStruct;
import itransport.PrdPlanHeaderStructSeqHolder;
import itransport.PrdPlanStruct;
import itransport.PrdPlanStructSeqHolder;
import itransport.ST_VMS_Type;
import itransport.T_ST_VMS_SeqHolder;
import itransport.VMSLibGeneralStruct;
import itransport.VMSLibGeneralStructSeqHolder;
import itransport.oim.oie.Configs;
import itransport.oim.oie.GlobalVars;
import itransport.oim.oie.corba.IW_OIE_Interface;
import itransport.oim.oie.corba.IW_OIE_InterfaceHelper;
import itransport.utils.tests.AbstractCorbaTest;

import org.omg.CosNaming.NameComponent;

public class Test_CorbaServerIW extends AbstractCorbaTest {

	private IW_OIE_Interface intf = null;
	private final String userID = "MINDY";

	@Override
	public void setUp() throws Exception {
		super.setUp();

		// Get IW client
		String fullname = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getIW_OIInterfaceName();
		NameComponent[] ns_fullname = context.to_name(fullname);

		org.omg.CORBA.Object obj = context.resolve(ns_fullname);

		intf = IW_OIE_InterfaceHelper.narrow(obj);
		intf.CO_User_Login("IW1", userID, new byte[] { 81, 82 }, "DEV", "Developper", (short) 0);
	}

	@Override
	public void tearDown() throws Exception {
	}

	public void test_CO_Get_VMSLibrary_AVMS() {
		T_ST_VMS_SeqHolder vmsSeq = new T_ST_VMS_SeqHolder();

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.CO_Get_VMSLibrary_ST(ST_VMS_Type.ST_AVMS, (short) 11, 47, vmsSeq));
		System.out.println(vmsSeq.value.length);
		assertNotNull(vmsSeq.value);

		assertEquals(GlobalVars.RETURN_SUCCESS,
				intf.CO_UpdateList_VMSLibrary_ST(ST_VMS_Type.ST_AVMS, userID, (short) 11, 47, vmsSeq.value));
	}

	public void test_CO_Get_VMSLibrary_TMD() {
		T_ST_VMS_SeqHolder vmsSeq = new T_ST_VMS_SeqHolder();

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.CO_Get_VMSLibrary_ST(ST_VMS_Type.ST_TMD, (short) 11, 47, vmsSeq));
		System.out.println(vmsSeq.value.length);
		assertNotNull(vmsSeq.value);

		assertEquals(GlobalVars.RETURN_SUCCESS,
				intf.CO_UpdateList_VMSLibrary_ST(ST_VMS_Type.ST_TMD, userID, (short) 11, 47, vmsSeq.value));
	}

	public void test_CO_Get_VMSLibrary_EVMS() {
		T_ST_VMS_SeqHolder vmsSeq = new T_ST_VMS_SeqHolder();

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.CO_Get_VMSLibrary_ST(ST_VMS_Type.ST_EVMS, (short) 11, 47, vmsSeq));
		System.out.println(vmsSeq.value.length);
		assertNotNull(vmsSeq.value);

		assertEquals(GlobalVars.RETURN_SUCCESS,
				intf.CO_UpdateList_VMSLibrary_ST(ST_VMS_Type.ST_EVMS, userID, (short) 11, 47, vmsSeq.value));
	}

	public void test_CO_GetConfig_EwayVmsCate() {
		VMSLibGeneralStructSeqHolder seq = new VMSLibGeneralStructSeqHolder();
		assertEquals(GlobalVars.RETURN_SUCCESS, intf.CO_GetConfig_EwayVmsCate((short) 11, seq));
		System.out.println(seq.value.length);
		assertNotNull(seq.value);
		for (VMSLibGeneralStruct s : seq.value) {
			System.out.println(s.toString());
		}

		String a = "CLASSW";
		System.out.println(a.substring(0, a.length() - 1));
	}

	public void test_CO_RC_RBBI() {

		String Command_Id = "CMD_RBBI_00_001";
		String EquipmentId = "RBBI_00_001";
		String ControlTypeCode = "PLY_MSG";
		String NewValue = "1,3600";

		assertEquals(GlobalVars.RETURN_SUCCESS,
				intf.CO_ST_Remote_Ctrl(userID, Command_Id, EquipmentId, ControlTypeCode, NewValue));

	}

	public void test_CO_GetConfig_PrdPlanList() {
		PrdPlanHeaderStructSeqHolder pp_lst = new PrdPlanHeaderStructSeqHolder();
		assertEquals(GlobalVars.RETURN_SUCCESS,
				intf.CO_GetConfig_PrdPlanList((short) 2, (short) -1, (short) 0, (short) 0, pp_lst));
		assertNotNull(pp_lst.value);
		System.out.println(pp_lst.value.length);
		for (PrdPlanHeaderStruct pp : pp_lst.value) {
			System.out.println(pp);
		}
	}

	public void test_CO_Get_FirePlans_ST() {
		PrdPlanStructSeqHolder pp_lst = new itransport.PrdPlanStructSeqHolder();
		assertEquals(GlobalVars.RETURN_SUCCESS, intf.CO_Get_FirePlans_ST((short) 408, (short) 1, pp_lst));
		assertNotNull(pp_lst.value);
		System.out.println(pp_lst.value.length);
		for (PrdPlanStruct pp : pp_lst.value) {
			System.out.println(pp);
		}
	}

	public void test_CO_IR_Delete() {
		assertEquals(GlobalVars.RETURN_SUCCESS, intf.CO_IR_Delete(userID, 353071));
	}
}
