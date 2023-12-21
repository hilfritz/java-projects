package itransport.tem.common.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.ime.TEMException;

public class KPESignTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(KPESignTest.class);

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testGetCommandList() {
		String cmdListText = "some text";
		KPESign kpeSign = null;
		try {
			kpeSign = new KPESign(cmdListText);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		assertEquals(cmdListText, kpeSign.getCommandList());
		assertEquals(cmdListText, kpeSign.getCommandListNoDelay());

	}

	public void testSetCommandList() {
		String cmdListText = "some text";
		KPESign kpeSign = new KPESign();

		try {
			kpeSign.setCommandList(cmdListText);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(cmdListText, kpeSign.getCommandList());
		assertEquals(cmdListText, kpeSign.getCommandListNoDelay());
	}

	public void testSetCommandListNoDelay() {
		String cmdListText = "some text";
		KPESign kpeSign = new KPESign();

		try {
			kpeSign.setCommandListNoDelay(cmdListText);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(cmdListText, kpeSign.getCommandListNoDelay());
	}

	public void testKPESign() {
		// basic constructor
		KPESign kpeSign = new KPESign();
		assertEquals(String.valueOf(-1), String.valueOf(kpeSign.getMsgPriority()));
		assertEquals("KP", kpeSign.getSysID());
		assertEquals("KPE", kpeSign.getEqtCtrlType());
		assertEquals("KPE", kpeSign.getEqtSiteID());

		// constructor with String parameter
		String cmdListText = "cmd list text";
		KPESign kpeSign2 = null;
		try {
			kpeSign2 = new KPESign(cmdListText);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(String.valueOf(-1), String.valueOf(kpeSign2.getMsgPriority()));
		assertEquals("KP", kpeSign2.getSysID());
		assertEquals("KPE", kpeSign2.getEqtCtrlType());
		assertEquals("KPE", kpeSign2.getEqtSiteID());
		assertEquals(cmdListText, kpeSign2.getAPText());
		assertEquals(cmdListText, kpeSign2.getCommandList());
		assertEquals(cmdListText, kpeSign2.getCommandListNoDelay());
	}

	public void testAddAPText() {
		String cmdListText = "cmd list text";
		String cmdListText2 = " another cmd list";
		KPESign kpeSign2 = new KPESign();
		try {
			kpeSign2.setAPText(cmdListText);
			kpeSign2.addAPText(cmdListText2);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		assertEquals(cmdListText + "  [add]" + cmdListText2, kpeSign2.getAPText());

	}

	public void testSetMsgPriority() {
		KPESign kpeSign = new KPESign();
		int priority = 5;
		kpeSign.setMsgPriority(priority);

		assertEquals(priority, kpeSign.getMsgPriority());
	}

}
