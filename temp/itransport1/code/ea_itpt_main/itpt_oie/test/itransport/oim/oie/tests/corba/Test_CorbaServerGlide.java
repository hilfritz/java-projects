package itransport.oim.oie.tests.corba;

import itransport.DetectorCountStruct;
import itransport.SiteDetectorCountStruct;
import itransport.oim.oie.Configs;
import itransport.oim.oie.GlobalVars;
import itransport.oim.oie.corba.GLIDE_OIE;
import itransport.oim.oie.corba.GLIDE_OIEHelper;
import itransport.utils.tests.AbstractCorbaTest;

import org.omg.CosNaming.NameComponent;

public class Test_CorbaServerGlide extends AbstractCorbaTest {

	private GLIDE_OIE intf = null;

	@Override
	public void setUp() throws Exception {
		super.setUp();

		// Get IW client
		String fullname = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getGLIDE_OIInterfaceName();
		NameComponent[] ns_fullname = context.to_name(fullname);

		org.omg.CORBA.Object obj = context.resolve(ns_fullname);

		intf = GLIDE_OIEHelper.narrow(obj);
	}

	@Override
	public void tearDown() throws Exception {
	}

	public void test_CO_Get_VMSLibrary_AVMS() {
		SiteDetectorCountStruct s1 = new SiteDetectorCountStruct();
		s1.siteId = 3132;
		s1.detCounts = new DetectorCountStruct[9];

		s1.detCounts[0] = new DetectorCountStruct((byte) 1, (short) 8);
		s1.detCounts[1] = new DetectorCountStruct((byte) 2, (short) 16);
		s1.detCounts[2] = new DetectorCountStruct((byte) 3, (short) 2046);

		s1.detCounts[3] = new DetectorCountStruct((byte) 4, (short) 2047);
		s1.detCounts[4] = new DetectorCountStruct((byte) 5, (short) 64);
		s1.detCounts[5] = new DetectorCountStruct((byte) 6, (short) -1);

		s1.detCounts[6] = new DetectorCountStruct((byte) 7, (short) 32);
		s1.detCounts[7] = new DetectorCountStruct((byte) 8, (short) 48);
		s1.detCounts[8] = new DetectorCountStruct((byte) 9, (short) -74646);

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.GO_DetectorCountEvent(s1));
	}
}
