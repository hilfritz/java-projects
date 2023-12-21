package itransport.oim.intf.tcs.xml;

import itransport.Tech_Alarm_TCS;

import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.log4j.Logger;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class TechAlarmXmlExtractor {
	private static Logger log = Logger.getLogger(TechAlarmXmlExtractor.class);
	private static DocumentBuilder db;

	private static final String IDENTIFIER = "AlarmData";
	private static final String TECH_ALARM = "AlarmData";

	private static final String DATA_TYPE = "DataType";
	private static final String RECORD = "Record";
	private static final String RECORDS = "Records";
	private static final String ALARM_ID = "AlarmId";
	private static final String EQUIP_ID = "EquipId";
	private static final String ALARM_CODE = "AlarmCode";
	private static final String ALARM_TIME = "AlarmTime";
	private static final String CLEAR_TIME = "ClearTime";

	static {
		try {
			db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		} catch (Exception ex) {
			log.error("Error in TechAlarmXmlExtractor init", ex);
		}
	}

	public static boolean isTechAlarmXml(String message) {
		return message.contains(IDENTIFIER);
	}

	public static Tech_Alarm_TCS[] extract(String message) throws Exception {
		try {
			ArrayList<Tech_Alarm_TCS> buffer = new ArrayList<Tech_Alarm_TCS>();
			Element rootElement = XmlHelper.extractXmlDocument(db, message)
					.getDocumentElement();

			checkTechAlarmType(rootElement.getAttribute(DATA_TYPE));

			Element recordsElement = XmlHelper.getElement(rootElement, RECORDS);
			NodeList records = recordsElement.getElementsByTagName(RECORD);
			if (records.getLength() > 0) {
				for (int i = 0; i < records.getLength(); i++) {
					Tech_Alarm_TCS data = extractObjectFromXml(XmlHelper
							.getElement(records, i));
					buffer.add(data);
				}
			}

			return buffer.toArray(new Tech_Alarm_TCS[0]);
		} catch (Exception ex) {
			throw new Exception("Error in extracting Tech Alarm XML", ex);
		}
	}

	private static void checkTechAlarmType(String type) throws Exception {
		if (!type.equals(TECH_ALARM)) {
			throw new Exception("Unknown DataType=" + type);
		}
	}

	private static Tech_Alarm_TCS extractObjectFromXml(Element element)
			throws Exception {
		Tech_Alarm_TCS data = new Tech_Alarm_TCS();

		data.equipId = XmlHelper.getTextValue(db, element, EQUIP_ID);
		data.alarmId = XmlHelper.getTextValue(db, element, ALARM_ID);
		data.alarmCode = XmlHelper.getTextValue(db, element, ALARM_CODE);
		data.detectDate = XmlHelper.getDateInMilliseconds(XmlHelper
				.getTextValue(db, element, ALARM_TIME));
		data.clearDate = XmlHelper.getDateInMilliseconds(XmlHelper
				.getTextValue(db, element, CLEAR_TIME));

		return data;
	}

}
