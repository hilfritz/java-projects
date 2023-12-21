package itransport.oim.intf.tcs.xml;

import itransport.TCSTrafficMeasure;

import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.log4j.Logger;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class TrafficDataXmlExtractor {
	private static Logger log = Logger.getLogger(TrafficDataXmlExtractor.class);
	private static DocumentBuilder db;

	private static final String REAL_TIME_TRAFFIC_DATA_1 = "1min RealtimeTrafficData";
	private static final String REAL_TIME_TRAFFIC_DATA_5 = "5min RealtimeTrafficData";
	private static final String HISTORICAL_TRAFFIC_DATA_1 = "1min HistoricalTrafficData";
	private static final String HISTORICAL_TRAFFIC_DATA_5 = "5min HistoricalTrafficData";

	private static final String DATA_TYPE = "DataType";
	private static final String RECORD = "Record";
	private static final String RECORDS = "Records";
	private static final String EQUIP_ID = "EquipId";
	private static final String DATE_TIME = "DateTime";
	private static final String DIR = "Dir";
	private static final String LANE_ID = "LaneId";
	private static final String SPEED = "Speed";
	private static final String VOLUME = "Volume";
	private static final String OCCUPANCY = "Occupancy";
	private static final String HEADWAY = "Headway";
	private static final String CB1 = "Cb1";
	private static final String CB2 = "Cb2";
	private static final String CB3 = "Cb3";
	private static final String CB4 = "Cb4";
	private static final String CB5 = "Cb5";

	private static final String MINUTES_1 = "1min";
	private static final String MINUTES_5 = "5min";

	private static final short MEASURE_TYPE_1 = 1;
	private static final short MEASURE_TYPE_5 = 2;

	static {
		try {
			db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		} catch (Exception ex) {
			log.error("Error in TrafficDataXmlExtractor init", ex);
		}
	}

	public static boolean isRealtimeTrafficDataXml(String message) {
		return message.contains(REAL_TIME_TRAFFIC_DATA_1)
				|| message.contains(REAL_TIME_TRAFFIC_DATA_5);
	}

	public static boolean isHistoricalTrafficDataXml(String message) {
		return message.contains(HISTORICAL_TRAFFIC_DATA_1)
				|| message.contains(HISTORICAL_TRAFFIC_DATA_5);
	}

	public static TCSTrafficMeasure[] extract(String message) throws Exception {
		try {
			ArrayList<TCSTrafficMeasure> buffer = new ArrayList<TCSTrafficMeasure>();
			Element rootElement = XmlHelper.extractXmlDocument(db, message)
					.getDocumentElement();

			checkTrafficMeasureType(rootElement.getAttribute(DATA_TYPE));

			short measureType = getMeasureType(rootElement
					.getAttribute(DATA_TYPE));

			Element recordsElement = XmlHelper.getElement(rootElement, RECORDS);
			NodeList records = recordsElement.getElementsByTagName(RECORD);
			if (records.getLength() > 0) {
				for (int i = 0; i < records.getLength(); i++) {
					TCSTrafficMeasure data = extractObjectFromXml(
							XmlHelper.getElement(records, i), measureType);
					buffer.add(data);
				}
			}

			return buffer.toArray(new TCSTrafficMeasure[0]);
		} catch (Exception ex) {
			throw new Exception("Error in extracting Traffic Data XML", ex);
		}
	}

	private static void checkTrafficMeasureType(String type) throws Exception {
		if (!type.equals(REAL_TIME_TRAFFIC_DATA_1)
				&& !type.equals(REAL_TIME_TRAFFIC_DATA_5)
				&& !type.equals(HISTORICAL_TRAFFIC_DATA_1)
				&& !type.equals(HISTORICAL_TRAFFIC_DATA_5)) {
			throw new Exception("Unknown DataType=" + type);
		}
	}

	private static short getMeasureType(String measureType) throws Exception {
		if (measureType.startsWith(MINUTES_1)) {
			return MEASURE_TYPE_1;
		} else if (measureType.startsWith(MINUTES_5)) {
			return MEASURE_TYPE_5;
		} else {
			throw new Exception("Unknown Measure Type=" + measureType);
		}
	}

	private static TCSTrafficMeasure extractObjectFromXml(Element element,
			short measureType) throws Exception {
		TCSTrafficMeasure data = new TCSTrafficMeasure();

		data.measureType = measureType;
		data.equipID = XmlHelper.getTextValue(db, element, EQUIP_ID);
		data.dateTime = XmlHelper.getDateInMilliseconds(XmlHelper.getTextValue(
				db, element, DATE_TIME));
		data.dir = Short.parseShort(XmlHelper.getTextValue(db, element, DIR));
		data.laneID = Short.parseShort(XmlHelper.getTextValue(db, element,
				LANE_ID));
		data.averageSpeed = Float.parseFloat(XmlHelper.getTextValue(db,
				element, SPEED));
		data.volume = Integer.parseInt(XmlHelper.getTextValue(db, element,
				VOLUME));
		data.averageOccupancy = Short.parseShort(XmlHelper.getTextValue(db,
				element, OCCUPANCY));
		data.averageHeadway = Float.parseFloat(XmlHelper.getTextValue(db,
				element, HEADWAY));
		data.classCount1 = Short.parseShort(XmlHelper.getTextValue(db, element,
				CB1));
		data.classCount2 = Short.parseShort(XmlHelper.getTextValue(db, element,
				CB2));
		data.classCount3 = Short.parseShort(XmlHelper.getTextValue(db, element,
				CB3));
		data.classCount4 = Short.parseShort(XmlHelper.getTextValue(db, element,
				CB4));
		data.classCount5 = Short.parseShort(XmlHelper.getTextValue(db, element,
				CB5));

		return data;
	}

}
