import itransport.T_RVMS;
import itransport.oim.oie.VMSLibHandling;
import junit.framework.TestCase;


public class TestExportString extends TestCase {
	public void testExportRVMS() {
		T_RVMS vms = new T_RVMS();
		vms.eac_code = 50;
		vms.category_label = 6;
		vms.seq_No = 500;
		vms.Flashing = 0;
		vms.Line1 = "HELLO";
		vms.Line2 = "World";
		vms.LineColor1 = "77777";
		vms.LineColor2 = "77777";
		System.out.print(VMSLibHandling.getExportString(vms));
		
	}

}
