package itransport.oim.oie.tests.corba;

import itransport.ActionPlan_STHolder;
import itransport.RemoteCtrlData_ST;
import itransport.ST_VMS_Type;
import itransport.T_CMD;
import itransport.T_ELS;
import itransport.T_ELS_SeqHolder;
import itransport.T_SCN;
import itransport.T_SCN_SeqHolder;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.stintf.corba.OI_ST_Interface;
import itransport.oim.stintf.corba.OI_ST_InterfaceHelper;
import itransport.utils.PropertiesUtil;
import itransportITPMS.LabelData;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Random;

import junit.framework.TestCase;

import org.omg.CORBA.IntHolder;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;

public class Test_CorbaClientOIE extends TestCase {

	private OI_ST_Interface intf = null;
	private final Random random = new Random();

	@Override
	public void setUp() throws Exception {
		super.setUp();
		STProperties
				.loadSTProperties("C:/Projects/itransport/dev/itpt_main/itpt_oim_intf_st/target/generated-package/data-dev-itsc/stintf.properties");

		// Init ORB
		final Properties props = System.getProperties();
		props.put(Constant.ORB_INIT_REF, STProperties.getITORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());

		System.setProperties(props);
		String[] args = new String[0]; // to make ORB.init() happy
		ORB orb = ORB.init(args, null);

		// NAming Context
		org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
		org.omg.CosNaming.NamingContextExt context = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

		// Get ST interface OIE server
		String fullname = STProperties.getFullITContextName();
		NameComponent[] ns_fullname = context.to_name(fullname);

		obj = context.resolve(ns_fullname);

		intf = OI_ST_InterfaceHelper.narrow(obj);
	}

	@Override
	public void tearDown() throws Exception {
	}

	public void test_OS_LoadBitMap_AVMS() throws IOException {

		assertEquals(Constant.SUCCESS, intf.OS_LoadBitMap(ST_VMS_Type.ST_AVMS, (short) 1, readBitmap("avms.bmp")));
	}

	public void test_OS_LoadBitMap_EVMS() throws IOException {

		assertEquals(Constant.SUCCESS, intf.OS_LoadBitMap(ST_VMS_Type.ST_EVMS, (short) 1, readBitmap("evms.bmp")));
	}

	public void test_OS_LoadBitMap_TMD() throws IOException {

		assertEquals(Constant.SUCCESS, intf.OS_LoadBitMap(ST_VMS_Type.ST_TMD, (short) 1, readBitmap("tmd.bmp")));
	}

	private byte[] readBitmap(String fileName) throws IOException {

		InputStream is = this.getClass().getResourceAsStream("/" + fileName);
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();

		int nRead;
		byte[] data = new byte[16384];

		while ((nRead = is.read(data, 0, data.length)) != -1) {
			buffer.write(data, 0, nRead);
		}
		buffer.flush();

		return buffer.toByteArray();
	}

	public void test_OS_Remote_Control_DISP_TXT_MSG() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "AVMS_00_00001" },
				new String[] { "DISP_TXT_MSG" }, new String[] { "C,line1,line2,line3" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "EVMS_01_00001" },
				new String[] { "DISP_TXT_MSG" }, new String[] { "C,line1,line2,line3" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "TMD_01_00001" },
				new String[] { "DISP_TXT_MSG" }, new String[] { "C,line1,line2,line3" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "AVMS_00_00001", "EVMS_01_00001",
				"TMD_01_00001" }, new String[] { "DISP_TXT_MSG", "DISP_TXT_MSG", "DISP_TXT_MSG" }, new String[] {
				"C,avmsline1,avmsline2,avmsline3", "C,evmsline1,evmsline2,evmsline3", "C,tmdline1,tmdline2,tmdline3" },
				retList));
	}

	public void test_OS_Remote_Control_DISP_AH_MSG() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "AVMS_00_00001" },
				new String[] { "DISP_AH_MSG" }, new String[] { "T/T/T,line1/line2/line3,0/0/1" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "EVMS_00_00001" },
				new String[] { "DISP_AH_MSG" }, new String[] { "C/T/G,line1/line2/line3,1/0/1" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "TMD_00_00001" },
				new String[] { "DISP_AH_MSG" }, new String[] { "T/C/T,line1/line2/line3,0/1/1" }, retList));
	}

	public void test_OS_Remote_Control_SET_DIM_LVL() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "AVMS_00_00001", "EVMS_00_00001",
				"TMD_00_00001", "LUS_00_00001" }, new String[] { "SET_DIM_LVL", "SET_DIM_LVL", "SET_DIM_LVL",
				"SET_DIM_LVL" }, new String[] { "0", "1", "0", "1" }, retList));
	}

	public void test_OS_Remote_Control_DISP_ASP() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "LUS_00_00001" },
				new String[] { "DISP_ASP" }, new String[] { "3141" }, retList));
	}

	public void test_OS_Remote_Control_PLY_MSG() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "RBBI_00_00001" },
				new String[] { "PLY_MSG" }, new String[] { "6,10" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "RBIW_01_00001" },
				new String[] { "PLY_MSG" }, new String[] { "4,0" }, retList));
	}

	public void test_OS_Remote_Control_STOP_PLAY() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "RBBI_00_00001" },
				new String[] { "STOP_PLAY" }, new String[] { "6" }, retList));

		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "RBIW_01_00001" },
				new String[] { "STOP_PLAY" }, new String[] { "4" }, retList));
	}

	public void test_OS_Remote_Control_SET_DLY() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "DLY" },
				new String[] { "SET_DLY " }, new String[] { "6" }, retList));

	}

	public void test_OS_Remote_Control_PLC() throws IOException {
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_Remote_Control("exec1", new String[] { "JFNG_00_00001" },
				new String[] { "VENTILATION-MODE" }, new String[] { "101" }, retList));

	}

	public void test_OS_AP_Request() throws IOException {
		ActionPlan_STHolder ap = new ActionPlan_STHolder();
		assertEquals(Constant.SUCCESS, intf.OS_AP_Request(12, ap));

		assertNotNull(ap.value);
		assertNotNull(ap.value.stIncidentID);
		assertNotSame(0, ap.value.PlanID);
		assertNotNull(ap.value.cmdlist);
		assertNotSame(0, ap.value.cmdlist.length);
		for (RemoteCtrlData_ST rc : ap.value.cmdlist) {
			assertNotNull(rc.cmdCode);
			assertNotNull(rc.cmdValue);
			assertNotNull(rc.equipID);
			assertNotNull(rc.equipType);
		}
	}

	public void test_OS_IR() throws IOException {
		T_ELS_SeqHolder seq = new T_ELS_SeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_IR_GetList(seq));
		assertNotNull(seq.value);
		assertNotSame(0, seq.value.length);

		for (T_ELS e : seq.value) {
			assertNotNull(e.els_type);

			e.ELSID = Math.abs(random.nextInt());
			assertEquals(Constant.SUCCESS, intf.OS_IR(e));
			assertEquals(Constant.SUCCESS, intf.OS_IR_Finished(e.ELSID));
		}
	}

	public void test_OS_IR_Label() throws IOException {
		LabelData[] labelData = new LabelData[3];
		labelData[0] = new LabelData((short) 12, "Desc 12-1", (short) 1);
		labelData[1] = new LabelData((short) 12, "Desc 12-2", (short) 2);
		labelData[2] = new LabelData((short) 12, "Desc 12-3", (short) 3);
		assertEquals(Constant.SUCCESS, intf.OS_IR_Label_Update((short) 12, labelData));
	}

	public void test_OS_PP() throws IOException {

		// CREATE A PP
		T_CMD[] cmdseq = new T_CMD[3];
		cmdseq[0] = new T_CMD(Math.abs(random.nextInt()), "AVMS_00_00001", "DISP_TXT_MSG", "C,line1,line2,line3",
				(short) 1, (short) 1);
		cmdseq[1] = new T_CMD(Math.abs(random.nextInt()), "TMD_00_00003", "DISP_AH_MSG",
				"T/T/T,line1/line2/line3,0/0/1", (short) 0, (short) 1);
		cmdseq[2] = new T_CMD(Math.abs(random.nextInt()), "EVMS_01_00001", "SET_DIM_LVL", "0", (short) 1, (short) 0);

		IntHolder scnid = new IntHolder();
		assertEquals(Constant.SUCCESS, intf.OS_PP_Insert(1, 1, 1, "PP" + random.nextLong(), cmdseq, scnid));
		assertTrue(scnid.value > 0);

		// PP UPDATE
		assertEquals(Constant.SUCCESS, intf.OS_PP_Update(scnid.value, 0, 0, 0, "PP" + random.nextLong(), cmdseq));

		// PP DELETE
		assertEquals(Constant.SUCCESS, intf.OS_PP_Delete(scnid.value));

		// PP GET LIST
		T_SCN_SeqHolder seq = new T_SCN_SeqHolder();
		assertEquals(Constant.SUCCESS, intf.OS_PP_GetList(seq));

		assertNotNull(seq.value);
		assertNotSame(0, seq.value.length);

		for (T_SCN s : seq.value) {
			assertTrue(s.SCNID > 0);
			assertNotNull(s.CmdList);
			assertNotSame(0, s.CmdList.length);
			for (T_CMD cmd : s.CmdList) {
				assertNotNull(cmd.AttrCode);
				assertNotNull(cmd.AttrValue);
				assertNotNull(cmd.equipmentid);
			}
		}
	}
}
