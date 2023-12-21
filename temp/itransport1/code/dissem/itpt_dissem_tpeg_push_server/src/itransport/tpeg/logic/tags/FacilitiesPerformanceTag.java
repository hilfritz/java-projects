package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegTechAlarmDO;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class FacilitiesPerformanceTag {
	/**
	 * Generate the tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @throws Exception
	 */
	public static void generateFacilitiesPerformanceTag(ByteArrayOutputStream byteArrayOutputStream,
														TpegTechAlarmDO alarm) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_FACILITIES_PERFORMANCE,
				null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_TRAFFIC_CONTROL_TYPE, "&rtm42_1;");

		if (alarm.getType() == TpegConstants.TECHNICAL_ALARM_TYPE_BLACKOUT) {
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_TRAFFIC_CONTROL_STATUS, "&rtm43_3;");
		} else if (alarm.getType() == TpegConstants.TECHNICAL_ALARM_TYPE_FLASHING_YELLOW) {
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_TRAFFIC_CONTROL_STATUS, "&rtm43_2;");
		} else {
			throw new Exception("Technical Alarm Type cannot be handled: " + alarm.getType());
		}
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_TRAFFIC_CONTROL,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_FACILITIES_PERFORMANCE)
														.getBytes());
	}
}
