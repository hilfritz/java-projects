package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.dataobject.TpegRoadworkDO;
import itransport.tpeg.dataobject.TpegTechAlarmDO;
import itransport.tpeg.dataobject.TpegTrafficSpeedDO;
import itransport.tpeg.dataobject.TpegTravelTimeDO;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.HashMap;

public class RoadTrafficMessageTag {

	/**
	 * Generate the Starting tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @param messageId
	 * @param messageGenerationTime
	 * @throws Exception
	 */
	public static void
			generateStartRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
												TpegIrTypeMapping irTypeMapping, String messageId,
												Date messageGenerationTime) throws Exception {
		String severity = null;
		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_ACCIDENT:
				severity = "&rtm31_4;";
				break;
			case TpegConstants.IR_TYPE_FIRE:
				severity = "&rtm31_4;";
				break;
			case TpegConstants.IR_TYPE_HEAVY_TRAFFIC:
				severity = "&rtm31_3;";
				break;
			case TpegConstants.IR_TYPE_OBSTACLE:
				severity = "&rtm31_2;";
				break;
			case TpegConstants.IR_TYPE_REVERSE_FLOW:
				severity = "&rtm31_4;";
				break;
			case TpegConstants.IR_TYPE_ROADBLOCK:
				severity = "&rtm31_3;";
				break;
			case TpegConstants.IR_TYPE_ROADWORK:
				severity = "&rtm31_255;";
				break;
			case TpegConstants.IR_TYPE_UNATTENDED_VEHICLE:
				severity = "&rtm31_255;";
				break;
			case TpegConstants.IR_TYPE_VEHICLE_BREAKDOWN:
				severity = "&rtm31_2;";
				break;
			case TpegConstants.IR_TYPE_WEATHER:
				severity = "&rtm31_4;";
				break;
		}

		handleRoadTrafficMessageTag(byteArrayOutputStream,
				messageId,
				messageGenerationTime,
				incident.getTpegVersion(),
				incident.getStartDate(),
				incident.getEndDate(),
				severity);
	}

	/**
	 * Generate the Starting tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @param messageId
	 * @param messageGenerationTime
	 * @throws Exception
	 */
	public static void generateStartRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream,
															TpegTechAlarmDO alarm, String messageId,
															Date messageGenerationTime) throws Exception {
		handleRoadTrafficMessageTag(byteArrayOutputStream,
				messageId,
				messageGenerationTime,
				alarm.getTpegVersion(),
				alarm.getStartTime(),
				alarm.getEndTime(),
				"&rtm31_3;");
	}

	/**
	 * Generate the Starting tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param roadwork
	 * @param messageId
	 * @param messageGenerationTime
	 * @throws Exception
	 */
	public static void generateStartRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream,
															TpegRoadworkDO roadwork, String messageId,
															Date messageGenerationTime) throws Exception {
		handleRoadTrafficMessageTag(byteArrayOutputStream,
				messageId,
				messageGenerationTime,
				1,
				roadwork.getStartDate(),
				roadwork.getEndDate(),
				"&rtm31_255;");
	}

	/**
	 * Generate the Starting tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param trafficSpeed
	 * @param messageId
	 * @param messageGenerationTime
	 * @throws Exception
	 */
	public static void generateStartRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream,
															TpegTrafficSpeedDO trafficSpeed, String messageId,
															Date messageGenerationTime) throws Exception {
		handleRoadTrafficMessageTag(byteArrayOutputStream,
				messageId,
				messageGenerationTime,
				1,
				trafficSpeed.getLastUpdate(),
				null,
				"&rtm31_255;");
	}

	/**
	 * Generate the Starting tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @param travelTime
	 * @param messageId
	 * @param messageGenerationTime
	 * @throws Exception
	 */
	public static void generateStartRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream,
															TpegTravelTimeDO travelTime, String messageId,
															Date messageGenerationTime) throws Exception {
		handleRoadTrafficMessageTag(byteArrayOutputStream,
				messageId,
				messageGenerationTime,
				1,
				messageGenerationTime,
				null,
				"&rtm31_255;");
	}

	private static void handleRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream, String messageId,
													Date messageGenerationTime, int versionNumber, Date startTime,
													Date stopTime, String severityFactor) throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MESSAGE_ID, messageId);
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MESSAGE_GENERATION_TIME,
				TpegUtil.getTpegTimeStamp(messageGenerationTime));
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_VERSION_NUMBER, "" + versionNumber);
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_START_TIME, TpegUtil.getTpegTimeStamp(startTime));
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_STOP_TIME, TpegUtil.getTpegTimeStamp(stopTime));
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_SEVERITY_FACTOR, severityFactor);

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_ROAD_TRAFFIC_MESSAGE,
				attributes)
														.getBytes());
	}

	/**
	 * Generate the Ending tag for TPEG facilities_performance tag
	 * 
	 * @param byteArrayOutputStream
	 * @throws Exception
	 */
	public static void generateEndRoadTrafficMessageTag(ByteArrayOutputStream byteArrayOutputStream) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_ROAD_TRAFFIC_MESSAGE)
														.getBytes());
	}
}
