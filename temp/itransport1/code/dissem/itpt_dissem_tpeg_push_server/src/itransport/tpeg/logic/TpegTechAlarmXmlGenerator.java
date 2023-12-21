package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegTechAlarmDO;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logic.tags.FacilitiesPerformanceTag;
import itransport.tpeg.logic.tags.LocationContainerTag;
import itransport.tpeg.logic.tags.OriginatorTag;
import itransport.tpeg.logic.tags.RoadTrafficMessageTag;
import itransport.tpeg.logic.tags.SummaryTag;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TPEG Technical Alarm XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegTechAlarmXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TpegTechAlarmXmlGenerator.class);

	/**
	 * This method will generate the TPEG Tech Alarm XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTpegTechAlarmXml() throws Exception {
		try {
			log.info("Generating TPEG Technical Alarm XML Start");
			List<TpegTechAlarmDO> techAlarms = TpegDAO.retrieveTechnicalAlarms();
			log.info("Size of technical alarms from database: " + techAlarms.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();

			// Write header
			TpegXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tpeg messages
			generateTpegMessages(byteArrayOutputStream, techAlarms, currentDate);

			// Write footer
			TpegXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TpegXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TpegPushConfigs.getXmlTechnicalAlarmFolder(),
					TpegConstants.TPEG_TECHNICAL_ALARM_XML_FILENAME_PREFIX);

		} catch (Exception ex) {
			log.error("Error in generateTpegTechAlarmXml", ex);
			throw ex;
		}

		log.info("Generating TPEG Technical Alarm XML End");
	}

	/**
	 * Write the TPEG messages
	 * 
	 * @param byteArrayOutputStream
	 * @param techAlarms
	 * @param currentDate
	 * @return
	 * @throws Exception
	 */
	private static void generateTpegMessages(ByteArrayOutputStream byteArrayOutputStream,
												List<TpegTechAlarmDO> techAlarms, Date currentDate) throws Exception {
		Iterator<TpegTechAlarmDO> it = techAlarms.iterator();
		while (it.hasNext()) {
			TpegTechAlarmDO alarm = (TpegTechAlarmDO) it.next();
			log.info("Processing Technical Alarm: " + alarm.getAlarmId());

			if (alarm.getNodeId() == -1) {
				// Skip technical alarm that are having node id of -1
				log.info("Node ID = -1, skipping technical alarm");
				continue;
			} else if (alarm.getType() != TpegConstants.TECHNICAL_ALARM_TYPE_BLACKOUT
						&& alarm.getType() != TpegConstants.TECHNICAL_ALARM_TYPE_FLASHING_YELLOW) {
				// Skip technical alarm type that are not supported
				log.info("Technical Alarm Type not handled: " + alarm.getType() + ", skipping technical alarm");
				continue;
			} else if (isTechnicalAlarmOver(alarm)) {
				// Skip technical alarm that are over
				log.info("Technical Alarm is over: " + alarm.getStartTime() + " to " + alarm.getEndTime()
							+ ", skipping technical alarm");
				continue;
			} else {
				generateTpegMessage(byteArrayOutputStream, alarm, currentDate);
			}
		}
	}

	/**
	 * This method will generate the TPEG message
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @param currentDate
	 * @throws Exception
	 */
	private static void generateTpegMessage(ByteArrayOutputStream byteArrayOutputStream, TpegTechAlarmDO alarm,
											Date currentDate) throws Exception {
		try {
			List<TpegCoordinates> coordinates = TpegCoordinatesGenerator.generateTechAlarmCoordinates(alarm);

			// If no coordinates, ignore the technical alarm
			if (coordinates.size() == 0) {
				log.info("No TPEG coordinates for Technical Alarm: " + alarm.getNodeId()
							+ ", skip generating this TPEG Message");
				return;
			} else {
				String messageId = TpegMessageIdGenerator.generateNonIncidentMessageId();
				log.info("Start to generate TPEG Message for Technical Alarm: nodeId=" + alarm.getNodeId()
							+ ", messageId=" + messageId + ", coordinates.size=" + coordinates.size());

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_TPEG_MESSAGE,
						null)
																.getBytes());

				OriginatorTag.generateOriginatorTag(byteArrayOutputStream);

				SummaryTag.generateSummaryTag(byteArrayOutputStream, alarm.getMessage());

				RoadTrafficMessageTag.generateStartRoadTrafficMessageTag(byteArrayOutputStream,
						alarm,
						messageId,
						currentDate);

				FacilitiesPerformanceTag.generateFacilitiesPerformanceTag(byteArrayOutputStream, alarm);

				LocationContainerTag.generateLocationContainerTag(byteArrayOutputStream, coordinates, alarm);

				RoadTrafficMessageTag.generateEndRoadTrafficMessageTag(byteArrayOutputStream);

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_TPEG_MESSAGE)
																.getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateTpegMessage!", ex);
			throw ex;
		}
	}

	private static boolean isTechnicalAlarmOver(TpegTechAlarmDO alarm) {
		// Start Date more than 1 hour ago, End Date not specified
		if (alarm.getStartTime().before(TpegUtil.generateDateByHourDifference(-1)) && alarm.getEndTime() == null) {
			return true;
		} else if (alarm.getEndTime() != null && alarm.getEndTime().before(new Date())) {
			// End Date is over
			return true;
		} else {
			return false;
		}
	}
}
