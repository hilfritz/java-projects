package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logic.tags.AccidentTag;
import itransport.tpeg.logic.tags.LocationContainerTag;
import itransport.tpeg.logic.tags.NetworkConditionsTag;
import itransport.tpeg.logic.tags.NetworkPerformanceTag;
import itransport.tpeg.logic.tags.ObstructionsTag;
import itransport.tpeg.logic.tags.OriginatorTag;
import itransport.tpeg.logic.tags.RoadConditionsTag;
import itransport.tpeg.logic.tags.RoadTrafficMessageTag;
import itransport.tpeg.logic.tags.SummaryTag;
import itransport.tpeg.logic.tags.VisibilityTag;
import itransport.tpeg.logic.tags.WeatherTag;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TPEG Incident XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegIncidentXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TpegIncidentXmlGenerator.class);

	/**
	 * This method will generate the TPEG Incident XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTpegIncidentXml() throws Exception {
		try {
			log.info("Generating TPEG Incident XML Start");
			List<TpegIncidentDO> incidents = TpegDAO.retrieveIncidents();
			log.info("Size of incidents from database: " + incidents.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();

			// Write header
			TpegXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tpeg messages
			generateTpegMessages(byteArrayOutputStream, incidents, currentDate);

			// Write footer
			TpegXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TpegXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TpegPushConfigs.getXmlIncidentFolder(),
					TpegConstants.TPEG_INCIDENT_XML_FILENAME_PREFIX);

		} catch (Exception ex) {
			log.error("Error in generateTpegIncidentXml", ex);
			throw ex;
		}

		log.info("Generating TPEG Incident XML End");
	}

	/**
	 * Write the TPEG messages
	 * 
	 * @param byteArrayOutputStream
	 * @param incidents
	 * @param currentDate
	 * @return
	 * @throws Exception
	 */
	private static void generateTpegMessages(ByteArrayOutputStream byteArrayOutputStream,
												List<TpegIncidentDO> incidents, Date currentDate) throws Exception {
		Iterator<TpegIncidentDO> it = incidents.iterator();
		while (it.hasNext()) {
			TpegIncidentDO incident = (TpegIncidentDO) it.next();

			if (notRequiredToHandleIrTypeSubtype(incident.getType(), incident.getSubType())) {
				// Skip incident whose IR Type and IR Sub Type are not required
				// to be handled
				log.info("IR type=" + incident.getType() + ", subType=" + incident.getSubType()
							+ " not supported, skipping incident");
				continue;
			} else if (!requiredToGenerateTpegMessage(incident)) {
				log.info("IR startDate=" + incident.getStartDate() + ", endDate=" + incident.getEndDate()
							+ " not required to be generated, skipping incident");
				continue;
			} else {
				// Start to generate the tpeg messages
				TpegIrTypeMapping irTypeMapping = TpegDAO.retrieveIrTypeMapping(incident.getType(),
						incident.getSubType());
				generateTpegMessage(byteArrayOutputStream, incident, irTypeMapping, currentDate);
			}
		}
	}

	/**
	 * Check whether require to generate TPEG message based on start time and
	 * end time
	 * 
	 * @param incident
	 * @return
	 */
	private static boolean requiredToGenerateTpegMessage(TpegIncidentDO incident) {
		if (incident.getType() == TpegConstants.IR_TYPE_ROADWORK) {
			if (incident.getStartDate().before(TpegUtil.generateDateByHourDifference(-8))) {
				return false;
			} else if (incident.getEndDate() != null && incident.getEndDate().before(new Date())) {
				return false;
			} else {
				return true;
			}
		} else {
			if (incident.getStartDate().before(TpegUtil.generateDateByHourDifference(-2))) {
				return false;
			} else if (incident.getEndDate() != null && incident.getEndDate().before(new Date())) {
				return false;
			} else {
				return true;
			}
		}
	}

	/**
	 * Check if the IR Type and Sub Type does not required to be generated as
	 * TPEG Message
	 * 
	 * @param type
	 * @param subType
	 * @return
	 */
	private static boolean notRequiredToHandleIrTypeSubtype(int type, int subType) {

		// If cannot get mapping, IR not supported
		if (TpegDAO.retrieveIrTypeMapping(type, subType) == null) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * This method will generate the TPEG message
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @param currentDate
	 * @throws Exception
	 */
	private static void generateTpegMessage(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
											TpegIrTypeMapping irTypeMapping, Date currentDate) throws Exception {
		try {
			List<TpegCoordinates> coordinates = TpegCoordinatesGenerator.generateIncidentCoordinates(incident);

			// If no coordinates, ignore the incident
			if (coordinates.size() != 2) {

				log.info("No TPEG coordinates for Incident: " + incident.getIrId()
							+ ", skip generating this TPEG Message");

				return;
			} else {
				String messageId = TpegMessageIdGenerator.generateIncidentMessageId(incident.getIrId());

				log.info("Start to generate TPEG Message for Incident: irId=" + incident.getIrId() + ", messageId="
							+ messageId + ", coordinates.size=" + coordinates.size());

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_TPEG_MESSAGE,
						null)
																.getBytes());

				OriginatorTag.generateOriginatorTag(byteArrayOutputStream);

				SummaryTag.generateSummaryTag(byteArrayOutputStream, incident.getMessage());

				RoadTrafficMessageTag.generateStartRoadTrafficMessageTag(byteArrayOutputStream,
						incident,
						irTypeMapping,
						messageId,
						currentDate);

				generateTagBasedOnIrMapping(byteArrayOutputStream, incident, irTypeMapping);

				LocationContainerTag.generateLocationContainerTag(byteArrayOutputStream, coordinates, incident);

				RoadTrafficMessageTag.generateEndRoadTrafficMessageTag(byteArrayOutputStream);

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_TPEG_MESSAGE)
																.getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateTpegMessage!", ex);
			throw ex;
		}
	}

	/**
	 * Generate the tpeg tags based on the IR Type and IR Subtype
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	private static void
			generateTagBasedOnIrMapping(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
										TpegIrTypeMapping irTypeMapping) throws Exception {
		if (irTypeMapping.isAccidentTag()) {
			AccidentTag.generateAccidentsTag(byteArrayOutputStream, incident);
		}

		if (irTypeMapping.isNetworkConditionTag()) {
			NetworkConditionsTag.generateNetworkConditionsTag(byteArrayOutputStream, incident, irTypeMapping);
		}

		if (irTypeMapping.isNetworkPerformanceTag()) {
			NetworkPerformanceTag.generateNetworkPerformanceTag(byteArrayOutputStream, incident, irTypeMapping);
		}

		if (irTypeMapping.isObstructionTag()) {
			ObstructionsTag.generateObstructionsTag(byteArrayOutputStream, incident, irTypeMapping);
		}

		if (irTypeMapping.isRoadConditionTag()) {
			RoadConditionsTag.generateRoadConditionsTag(byteArrayOutputStream, incident, irTypeMapping);
		}

		if (irTypeMapping.isVisibilityTag()) {
			VisibilityTag.generateVisibilityTag(byteArrayOutputStream, incident, irTypeMapping);
		}

		if (irTypeMapping.isWeatherTag()) {
			WeatherTag.generateWeatherTag(byteArrayOutputStream, incident, irTypeMapping);
		}
	}
}
