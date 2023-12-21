package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegTravelTimeDO;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logic.tags.LocationContainerTag;
import itransport.tpeg.logic.tags.NetworkPerformanceTag;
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
 * This class will handle the generation of TPEG Travel Time XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegTravelTimeXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TpegTravelTimeXmlGenerator.class);

	/**
	 * This method will generate the TPEG Travel Time XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTpegTravelTimeXml() throws Exception {
		try {
			log.info("Generating TPEG Travel Time XML Start");
			List<TpegTravelTimeDO> travelTimes = TpegDAO.retrieveTravelTime();
			log.info("Size of travel times from database: " + travelTimes.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();

			// Write header
			TpegXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tpeg messages
			generateTpegMessages(byteArrayOutputStream, travelTimes, currentDate);

			// Write footer
			TpegXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TpegXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TpegPushConfigs.getXmlTravelTimeFolder(),
					TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX);

		} catch (Exception ex) {
			log.error("Error in generateTpegTravelTimeXml", ex);
			throw ex;
		}

		log.info("Generating TPEG Travel Time XML End");
	}
	
	/**
	 * This method will generate the TPEG EA Travel Time XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTpegEATravelTimeXml() throws Exception {
		try {
			log.info("Generating TPEG EA Travel Time XML Start");
			List<TpegTravelTimeDO> travelTimes = TpegDAO.retrieveEATravelTime();
			log.info("Size of travel times from database: " + travelTimes.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();

			// Write header
			TpegXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tpeg messages
			generateTpegMessages(byteArrayOutputStream, travelTimes, currentDate);

			// Write footer
			TpegXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TpegXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TpegPushConfigs.getXmlEATravelTimeFolder(),
					TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX);

		} catch (Exception ex) {
			log.error("Error in generateTpegTravelTimeXml", ex);
			throw ex;
		}

		log.info("Generating TPEG Travel Time XML End");
	}

	/**
	 * Write the TPEG messages
	 * 
	 * @param byteArrayOutputStream
	 * @param travelTimes
	 * @param currentDate
	 * @return
	 * @throws Exception
	 */
	private static void generateTpegMessages(ByteArrayOutputStream byteArrayOutputStream,
												List<TpegTravelTimeDO> travelTimes, Date currentDate) throws Exception {
		Iterator<TpegTravelTimeDO> it = travelTimes.iterator();
		while (it.hasNext()) {
			TpegTravelTimeDO travelTime = (TpegTravelTimeDO) it.next();
			if (travelTime.getType() == TpegConstants.TRAVEL_TIME_TYPE) {
				log.debug("Processing Travel Time: " + travelTime.getStartName() + " to " + travelTime.getEndName());
			} else {
				log.debug("Processing EA Travel Time: " + travelTime.getStartName() + " to " + travelTime.getEndName());
			}

			generateTpegMessage(byteArrayOutputStream, travelTime, currentDate);
		}
	}

	/**
	 * This method will generate the TPEG message
	 * 
	 * @param byteArrayOutputStream
	 * @param travelTime
	 * @param currentDate
	 * @throws Exception
	 */
	private static void generateTpegMessage(ByteArrayOutputStream byteArrayOutputStream, TpegTravelTimeDO travelTime,
											Date currentDate) throws Exception {
		try {
			List<TpegCoordinates> coordinates = TpegCoordinatesGenerator.generateTravelTimeCoordinates(travelTime);

			// If no coordinates, ignore the travel time
			if (coordinates.size() != 2) {
				if (travelTime.getType() == TpegConstants.TRAVEL_TIME_TYPE) {
					log.info("No TPEG coordinates for Travel Time: " + travelTime.getStartName() + " to "
								+ travelTime.getEndName() + ", skip generating this TPEG Message");
				} else {
					log.info("No TPEG coordinates for EA Travel Time: " + travelTime.getStartName() + " to "
								+ travelTime.getEndName() + ", skip generating this TPEG Message");
				}
				return;
			} else {
				String messageId = TpegMessageIdGenerator.generateNonIncidentMessageId();
				if (travelTime.getType() == TpegConstants.TRAVEL_TIME_TYPE) {
					log.debug("Start to generate TPEG Message for Travel Time: startLinkId="
								+ travelTime.getStartLinkId() + ", endLinkId=" + travelTime.getEndLinkId()
								+ ", messageId=" + messageId + ", coordinates.size=" + coordinates.size());
				} else {
					log.debug("Start to generate TPEG Message for EA Travel Time: startLinkId="
								+ travelTime.getStartLinkId() + ", endLinkId=" + travelTime.getEndLinkId()
								+ ", messageId=" + messageId + ", coordinates.size=" + coordinates.size());
				}

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_TPEG_MESSAGE,
						null)
																.getBytes());

				OriginatorTag.generateOriginatorTag(byteArrayOutputStream);

				String message = travelTime.getTravelTime() + " min to travel from " + travelTime.getStartName()
									+ " to " + travelTime.getEndName();
				SummaryTag.generateSummaryTag(byteArrayOutputStream, message);

				RoadTrafficMessageTag.generateStartRoadTrafficMessageTag(byteArrayOutputStream,
						travelTime,
						messageId,
						currentDate);

				NetworkPerformanceTag.generateNetworkPerformanceTag(byteArrayOutputStream, travelTime);

				LocationContainerTag.generateLocationContainerTag(byteArrayOutputStream, coordinates, travelTime);

				RoadTrafficMessageTag.generateEndRoadTrafficMessageTag(byteArrayOutputStream);

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_TPEG_MESSAGE)
																.getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateTpegMessage!", ex);
			throw ex;
		}
	}
}
