package itransport.tem.utils;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;

public class TEMPptyTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TEMPptyTest.class);

	public void testGetIntPpty() {
		final TEMPpty temPpty = new TEMPpty();
		final Properties prop = new Properties();
		prop.setProperty("TEST_INT1", "10");
		prop.setProperty("TEST_INT2", "-0");
		prop.setProperty("TEST_INT3", "-10");
		prop.setProperty("TEST_INT4", "10.5");
		prop.setProperty("TEST_INT5", "    -10.5  ");
		prop.setProperty("TEST_INT6", "\t-10");
		prop.setProperty("TEST_INT7", "");

		setPrivateField(temPpty, "prop", prop);
		final int DEFAULT_INTEGER = -1;
		int expected = 0, actual = 0;

		expected = DEFAULT_INTEGER; // default value for invalid name
		actual = TEMPpty.getIntPpty("TEST_INT0");
		assertEquals(expected, actual);

		expected = 10;
		actual = TEMPpty.getIntPpty("TEST_INT1");
		assertEquals(expected, actual);

		expected = 0;
		actual = TEMPpty.getIntPpty("TEST_INT2");
		assertEquals(expected, actual);

		expected = -10;
		actual = TEMPpty.getIntPpty("TEST_INT3");
		assertEquals(expected, actual);

		expected = DEFAULT_INTEGER; // default value for invalid value
		actual = TEMPpty.getIntPpty("TEST_INT4");
		assertEquals(expected, actual);

		expected = DEFAULT_INTEGER; // default value for invalid value
		actual = TEMPpty.getIntPpty("TEST_INT5");
		assertEquals(expected, actual);

		expected = -10;
		actual = TEMPpty.getIntPpty("TEST_INT6");
		assertEquals(expected, actual);

		expected = DEFAULT_INTEGER; // default value for invalid value
		actual = TEMPpty.getIntPpty("TEST_INT7");
		assertEquals(expected, actual);
	}

	public void testGetFloatPpty() {
		final TEMPpty temPpty = new TEMPpty();
		final Properties prop = new Properties();
		prop.setProperty("TEST_FLOAT1", "10.2F");
		prop.setProperty("TEST_FLOAT2", "-0.0F");
		prop.setProperty("TEST_FLOAT3", "-10F");
		prop.setProperty("TEST_FLOAT4", "10.5");
		prop.setProperty("TEST_FLOAT5", "    -10.5  ");
		prop.setProperty("TEST_FLOAT6", "\t-10f");
		prop.setProperty("TEST_FLOAT7", "");

		setPrivateField(temPpty, "prop", prop);
		final float DEFAULT_FLOAT = -1.0f;
		final float DELTA = 0.01f;
		float expected = 0, actual = 0;

		expected = DEFAULT_FLOAT; // default value for invalid name
		actual = TEMPpty.getFloatPpty("TEST_FLOAT0");
		assertEquals(expected, actual, DELTA);

		expected = 10.2f;
		actual = TEMPpty.getFloatPpty("TEST_FLOAT1");
		assertEquals(expected, actual, DELTA);

		expected = 0;
		actual = TEMPpty.getFloatPpty("TEST_FLOAT2");
		assertEquals(expected, actual, DELTA);

		expected = -10;
		actual = TEMPpty.getFloatPpty("TEST_FLOAT3");
		assertEquals(expected, actual, DELTA);

		expected = 10.5f; // the 'f' suffix is optional
		actual = TEMPpty.getFloatPpty("TEST_FLOAT4");
		assertEquals(expected, actual, DELTA);

		expected = -10.5f; // blank space are trimmed
		actual = TEMPpty.getFloatPpty("TEST_FLOAT5");
		assertEquals(expected, actual, DELTA);

		expected = -10;
		actual = TEMPpty.getFloatPpty("TEST_FLOAT6");
		assertEquals(expected, actual, DELTA);

		expected = DEFAULT_FLOAT; // default value for invalid value
		actual = TEMPpty.getFloatPpty("TEST_FLOAT7");
		assertEquals(expected, actual, DELTA);
	}

	public void testGetDoublePpty() {
		final TEMPpty temPpty = new TEMPpty();
		final Properties prop = new Properties();
		prop.setProperty("TEST_DOUBLE1", "10.2F");
		prop.setProperty("TEST_DOUBLE2", "-0.0F");
		prop.setProperty("TEST_DOUBLE3", "-10F");
		prop.setProperty("TEST_DOUBLE4", "10.5");
		prop.setProperty("TEST_DOUBLE5", "    -10.5  ");
		prop.setProperty("TEST_DOUBLE6", "\t-10f");
		prop.setProperty("TEST_DOUBLE7", "");

		setPrivateField(temPpty, "prop", prop);
		final double DEFAULT_DOUBLE = -1.0;
		final double DELTA = 0.01;
		double expected = 0, actual = 0;

		expected = DEFAULT_DOUBLE; // default value for invalid name
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE0");
		assertEquals(expected, actual, DELTA);

		expected = 10.2f;
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE1");
		assertEquals(expected, actual, DELTA);

		expected = 0;
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE2");
		assertEquals(expected, actual, DELTA);

		expected = -10;
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE3");
		assertEquals(expected, actual, DELTA);

		expected = 10.5f; // the 'f' suffix is optional
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE4");
		assertEquals(expected, actual, DELTA);

		expected = -10.5f; // blank space are trimmed
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE5");
		assertEquals(expected, actual, DELTA);

		expected = -10;
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE6");
		assertEquals(expected, actual, DELTA);

		expected = DEFAULT_DOUBLE; // default value for invalid value
		actual = TEMPpty.getDoublePpty("TEST_DOUBLE7");
		assertEquals(expected, actual, DELTA);
	}

	public void testGetBooleanPpty() {
		final TEMPpty temPpty = new TEMPpty();
		final Properties prop = new Properties();
		prop.setProperty("TEST_BOOLEAN1", "true");
		prop.setProperty("TEST_BOOLEAN2", "false");
		prop.setProperty("TEST_BOOLEAN3", "yes");
		prop.setProperty("TEST_BOOLEAN4", "");

		setPrivateField(temPpty, "prop", prop);
		final boolean DEFAULT_BOOLEAN = false;
		boolean expected = false, actual = false;

		expected = DEFAULT_BOOLEAN; // default value for invalid name
		actual = TEMPpty.getBooleanPpty("TEST_BOOLEAN0");
		assertEquals(expected, actual);

		expected = true;
		actual = TEMPpty.getBooleanPpty("TEST_BOOLEAN1");
		assertEquals(expected, actual);

		expected = false;
		actual = TEMPpty.getBooleanPpty("TEST_BOOLEAN2");
		assertEquals(expected, actual);

		expected = DEFAULT_BOOLEAN; // default value for invalid value
		actual = TEMPpty.getBooleanPpty("TEST_BOOLEAN3");
		assertEquals(expected, actual);

		expected = DEFAULT_BOOLEAN; // default value for invalid value
		actual = TEMPpty.getBooleanPpty("TEST_BOOLEAN4");
		assertEquals(expected, actual);
	}

	public void testGetStringPpty() {
		final TEMPpty temPpty = new TEMPpty();
		final Properties prop = new Properties();
		prop.setProperty("TEST_STRING1", "true");
		prop.setProperty("TEST_STRING2", "null");
		prop.setProperty("TEST_STRING3", "10");
		prop.setProperty("TEST_STRING4", "");

		setPrivateField(temPpty, "prop", prop);
		final String DEFAULT_STRING = null;
		String expected = null, actual = null;

		expected = DEFAULT_STRING; // default value for invalid name
		actual = TEMPpty.getStringPpty("TEST_STRING0");
		assertEquals(expected, actual);

		expected = "true";
		actual = TEMPpty.getStringPpty("TEST_STRING1");
		assertEquals(expected, actual);

		expected = DEFAULT_STRING; // default value for invalid value
		actual = TEMPpty.getStringPpty("TEST_STRING2");

		expected = "10";
		actual = TEMPpty.getStringPpty("TEST_STRING3");
		assertEquals(expected, actual);

		expected = DEFAULT_STRING; // default value for invalid value
		actual = TEMPpty.getStringPpty("TEST_STRING4");

	}

}
