import junit.framework.TestCase;

public class TestVmsHandling extends TestCase {

	@Override
	protected void setUp() throws Exception {
		// super.setUp();
		//
		// Configs.loadProperties(System.getenv("ITPT_HOME")
		// + "/itpt_oie/target/generated-package/data/dev-steria/oiengine.properties");
		// GlobalVars.initDBPools();
		// DB_VMS_Lib.init();
	}

	public void testDummy() {

		String[] e = new String[1];
		e[0] = "TEST";

		Object[] o = e;

		String s = (String) o[0];
		System.out.println(s);

	}

	/*
	 * public void testConvertPgsMsg() { LineTextData data = EAVMSMsgHandling .convertPgsLineTextData("^C2Hello World");
	 * assertEquals(data.colorMsg, "2"); assertEquals(data.textMsg, "Hello World"); }
	 */

	// public void testGetCVMSLibraryFromEA() {
	// try {
	// T_CVMS[] cvmsList = DB_VMS_Lib.retrieveCVMS((short) 50, 108);
	//
	// int i = 0;
	// for (T_CVMS cvms : cvmsList) {
	// if (i < 1) {
	// System.out.println("&&&&&&&&&&&&&&& CVMS From DB - " + cvms.toString());
	// itransportEA.VMSMsgData vmsMsg = EAVMSMsgHandling
	// .convertToVMSMsgData(cvms);
	//
	// if (vmsMsg != null) {
	//
	// if(vmsMsg.page == null)
	// {
	// System.out.println("&&&&&&&&&&&&&&& VMSMsgData ERROR page is NULL");
	// }
	//
	// System.out.println("&&&&&&&&&&&&&&& TRY to CONVERT1 ");
	//
	// EAVMSMsgHandling.convertVMSMessage("CVMS", "CVMS_521001", vmsMsg);
	//
	// System.out.println("&&&&&&&&&&&&&&& VMSMsgData ="+vmsMsg.toString());
	//
	// T_CVMS convertedCVMS = EAVMSMsgHandling
	// .convertToCVMSLibrary(vmsMsg);
	//
	// System.out
	// .println("&&&&&&&&&&&&&&&&&& Converted CVMS - "
	// + convertedCVMS.toString());
	// } else {
	// System.out
	// .println("&&&&&&&&&&&&&&&&&& Converted CVMS is NULL ");
	// }
	// i++;
	// }
	//
	// }
	//
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// }

}
