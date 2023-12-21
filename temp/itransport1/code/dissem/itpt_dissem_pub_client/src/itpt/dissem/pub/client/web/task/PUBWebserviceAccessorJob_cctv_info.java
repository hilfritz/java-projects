package itpt.dissem.pub.client.web.task;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import itpt.dissem.pub.client.data.CCTVData;
import itpt.dissem.pub.client.util.Configs;
import itpt.dissem.pub.client.util.PUBIntfConstant;
import itpt.dissem.pub.client.xmlEntity.cctv_info.CCTVS;
import itpt.dissem.pub.client.xmlEntity.convertor.XMLConverter;

import org.apache.log4j.Logger;

public class PUBWebserviceAccessorJob_cctv_info extends
		PUBWebserviceAccessorJob {
	protected static Logger log = Logger
			.getLogger(PUBWebserviceAccessorJob_cctv_info.class);
	private static ExecutorService executor = null;

	static {
		int poolSize = Configs.getProcessTreadPoolSize();
		log.info("poolSize: " + poolSize);

		executor = Executors.newFixedThreadPool(poolSize);
	}

	@Override
	protected String getAccessorName() {
		return "CCTV Info";
	}

	@Override
	protected void processRespond(String respond) throws Exception {
		String proStr = processPUBXML(respond);

		XMLConverter<CCTVS> converter = new XMLConverter<CCTVS>(CCTVS.class,
				getXMLSchemaFile());
		CCTVS object = converter.convertObjectFromXML(proStr);
		
		// Read properties for dynamic changes
		PUBCCTVDataProcessor.readPropertiesConfigs();

		for (CCTVS.CCTV element : object.getCCTV()) {
			CCTVData tmp = new CCTVData();

			tmp.setCctvID(element.getID());
			tmp.setCctvName(element.getName());
			tmp.setCctvX(element.getX());
			tmp.setCctvY(element.getY());
			tmp.setCctvLat(element.getLat());
			tmp.setCctvLon(element.getLon());
			tmp.setCctvURL(element.getCCTVImageURL());
			tmp.setCctvDate(element.getActivatedDate());

			executor.submit(new PUBCCTVDataProcessor(tmp));
		}
	}

	private String processPUBXML(String str) {
		String result = null;
		String shortStr = null;
		String replaceLT = null;

		if (str != null) {
			shortStr = str.substring(0, str.length() - 9).substring(74);
			replaceLT = shortStr.replace("&lt;", "<");
			result = replaceLT.replace("&gt;", ">");

			return result;
		}

		return result;
	}

	private String getXMLSchemaFile() {
		return Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_XML_SCHEMA_CCTV);
	}
	
	public static void terminate() {
		try {
			if (executor != null) {
				executor.shutdown();
				executor = null;
			}
		} catch(Exception e) {
			log.error("Error while closing executor:", e);
		}
	}

}
