package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.dataobject.TpegTrafficSpeedDO;
import itransport.tpeg.dataobject.TpegTravelTimeDO;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class NetworkPerformanceTag {
	/**
	 * Generate the tag for TPEG network_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param trafficSpeed
	 * @throws Exception
	 */
	public static void generateNetworkPerformanceTag(ByteArrayOutputStream byteArrayOutputStream,
														TpegTrafficSpeedDO trafficSpeed) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_NETWORK_PERFORMANCE,
				null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_NETWORK_PERFORMANCE, "&rtm34_0;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_PERFORMANCE,
				attributes).getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_METRES_PER_SECOND,
				"" + TpegUtil.stripDecimalPlaces(trafficSpeed.getSpeed() / 3.6d, 1));
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_SPEED, attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_NETWORK_PERFORMANCE)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG network_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param travelTime
	 * @throws Exception
	 */
	public static void generateNetworkPerformanceTag(ByteArrayOutputStream byteArrayOutputStream,
														TpegTravelTimeDO travelTime) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_NETWORK_PERFORMANCE,
				null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MINUTES, "" + travelTime.getTravelTime());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_TRAVEL_TIME,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_NETWORK_PERFORMANCE)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG network_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @throws Exception
	 */
	public static void
			generateNetworkPerformanceTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
											TpegIrTypeMapping irTypeMapping) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_NETWORK_PERFORMANCE,
				null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();

		switch (irTypeMapping.getIrSubType()) {
			case 0:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_NETWORK_PERFORMANCE, "&rtm34_5;");
				break;
			case 1:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_NETWORK_PERFORMANCE, "&rtm34_2;");
				break;
			case 2:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_NETWORK_PERFORMANCE, "&rtm34_1;");
				break;
			case 3:
			case 4:
			case 5:
			case 6:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_NETWORK_PERFORMANCE, "&rtm34_4;");
				break;
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_PERFORMANCE,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_NETWORK_PERFORMANCE)
														.getBytes());
	}
}
