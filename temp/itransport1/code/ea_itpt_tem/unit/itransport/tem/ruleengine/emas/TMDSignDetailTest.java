package itransport.tem.ruleengine.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TMDSignDetailTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TMDSignDetailTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.DB_ACTIVATED = false;
		final Hashtable vmsPicCodeTable = new Hashtable();
		vmsPicCodeTable.put("1", "Recommended Speed 50km/h");
		vmsPicCodeTable.put("63", "Yellow Blank");
		final DataConfig dataConfig = DataConfig.getDataConfig();
		setPrivateField(dataConfig, "vmsPicCodeTable", vmsPicCodeTable);

		TEMPpty.flashMin = 0;
		TEMPpty.flashMax = 1;

		TEMPpty.tmdCharMax = 18;
		TEMPpty.tmdLineMax = 2;
		TEMPpty.tmdPageMax = 2;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testTMDSignDetail() {
		TMDSignDetail sign = null;

		sign = new TMDSignDetail("aa01");
		assertEquals(",", sign.getMsg()); // default message is 1 line, 2 empty
		// pages
		assertEquals("TMD", sign.getEqtCtrlType());
		assertEquals(0, sign.getFlashCode()); // default flash mode is 0 (no
		// flashing)
		assertEquals(0, sign.getDelay()); // default delay is 0

		sign.setKmMark((float) 12.5);
		assertEquals((float) 12.5, sign.getKmMark(), 0.01);
		sign.setZoneType("");
		assertEquals("", sign.getZoneType());
		sign.setZoneTypeCode(3);
		assertEquals(3, sign.getZoneTypeCode());
		sign.setIndex(12);
		assertEquals(12, sign.getIndex());
		sign.setEventNo(5);
		assertEquals(5, sign.getEventNo());

	}
}
