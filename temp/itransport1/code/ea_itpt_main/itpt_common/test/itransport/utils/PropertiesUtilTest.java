package itransport.utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import junit.framework.Assert;

import org.junit.Test;

public class PropertiesUtilTest {

	@Test
	public void initApplicationPropertiesTest() throws IOException, InterruptedException {

		Properties sample = new Properties();
		sample.put("key1", "valueA");
		sample.put("key2", "valueB");
		savePropertiesFile(sample);

		Properties application = new Properties();
		PropertiesUtil.initApplicationProperties("target/test.properties", application);

		Assert.assertEquals(application.get("key1"), "valueA");
		Assert.assertEquals(application.get("key2"), "valueB");

		Assert.assertFalse(PropertiesUtil.refreshApplicationProperties());

		sample = new Properties();
		sample.put("key1", "value1");
		sample.put("key3", "valueC");
		savePropertiesFile(sample);

		Assert.assertTrue(PropertiesUtil.refreshApplicationProperties());

		Assert.assertEquals(application.get("key1"), "value1");
		Assert.assertNull(application.get("key2"));
		Assert.assertEquals(application.get("key3"), "valueC");

	}

	private void savePropertiesFile(Properties p) throws IOException {

		FileOutputStream fos = new FileOutputStream("target/test.properties");
		p.store(fos, "SampleProperties");
		fos.flush();
		fos.close();

	}
}
