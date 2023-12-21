package itransport.utils;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

public class ItptEncoderTest extends TestCase {

	private static final Log LOG = LogFactory.getLog(ItptEncoderTest.class);

	protected final void setUp() throws Exception {
		super.setUp();
	}

	public final void testEncrypt() {
		String expected = null, actual = null;
		final ItptEncoder encoder = new ItptEncoder();

		expected = "CG3Y34HGStg=";
		try {
			actual = encoder.encode("");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(expected, actual);

		expected = "pu5I8fUSrXPJmYUafCiU0A==";
		try {
			actual = encoder.encode("iTransport");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(expected, actual);
	}

	public final void testDecrypt() {
		String expected = null, actual = null;
		final ItptEncoder decoder = new ItptEncoder();

		expected = "";
		try {
			actual = decoder.decode("CG3Y34HGStg=");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(expected, actual);

		expected = "iTransport";
		try {
			actual = decoder.decode("pu5I8fUSrXPJmYUafCiU0A==");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(expected, actual);

	}
}
