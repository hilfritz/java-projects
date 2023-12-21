package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegTrafficSpeedDO;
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
 * This class will handle the generation of TPEG Traffic Speed XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegTrafficSpeedXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TpegTrafficSpeedXmlGenerator.class);

	/**
	 * This method will generate the TPEG Traffic Speed XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTpegTrafficSpeedXml() throws Exception {
		try {
			log.info("Generating TPEG Traffic Speed XML Start");
			List<TpegTrafficSpeedDO> trafficSpeeds = TpegDAO.retrieveTrafficSpeed();
			log.info("Size of traffic speed from database: " + trafficSpeeds.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();

			// Write header
			TpegXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tpeg messages
			generateTpegMessages(byteArrayOutputStream, trafficSpeeds, currentDate);

			// Write footer
			TpegXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TpegXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TpegPushConfigs.getXmlTrafficSpeedFolder(),
					TpegConstants.TPEG_TRAFFIC_SPEED_XML_FILENAME_PREFIX);

		} catch (Exception ex) {
			log.error("Error in generateTpegTrafficSpeedXml", ex);
			throw ex;
		}

		log.info("Generating TPEG Traffic Speed XML End");
	}

	/**
	 * Write the TPEG messages
	 * 
	 * @param byteArrayOutputStream
	 * @param trafficSpeeds
	 * @param currentDate
	 * @return
	 * @throws Exception
	 */
	private static void
			generateTpegMessages(ByteArrayOutputStream byteArrayOutputStream, List<TpegTrafficSpeedDO> trafficSpeeds,
									Date currentDate) throws Exception {
		Iterator<TpegTrafficSpeedDO> it = trafficSpeeds.iterator();
		while (it.hasNext()) {
			TpegTrafficSpeedDO trafficSpeed = (TpegTrafficSpeedDO) it.next();
			log.debug("Processing Traffic Speed: " + trafficSpeed.getLinkId());

			generateTpegMessage(byteArrayOutputStream, trafficSpeed, currentDate);

		}
	}

	/**
	 * This method will generate the TPEG message
	 * 
	 * @param byteArrayOutputStream
	 * @param trafficSpeed
	 * @param currentDate
	 * @throws Exception
	 */
	private static void
			generateTpegMessage(ByteArrayOutputStream byteArrayOutputStream, TpegTrafficSpeedDO trafficSpeed,
								Date messageGenerationTime) throws Exception {
		try {
			List<TpegCoordinates> coordinates = TpegCoordinatesGenerator.generateTrafficSpeedCoordinates(trafficSpeed);

			// If no coordinates, ignore the traffic speed
			if (coordinates.size() == 0) {
				log.info("No TPEG coordinates for traffic speed: " + trafficSpeed.getLinkId()
							+ ", skip generating this TPEG Message");
				return;
			} else {
				String messageId = TpegMessageIdGenerator.generateNonIncidentMessageId();
				log.debug("Start to generate TPEG Message for Traffic Speed: id=" + trafficSpeed.getLinkId()
							+ ", messageId=" + messageId);

				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_TPEG_MESSAGE,
						null)
																.getBytes());

				OriginatorTag.generateOriginatorTag(byteArrayOutputStream);

				SummaryTag.generateSummaryTag(byteArrayOutputStream, "Current estimated speed at "
																		+ coordinates.get(0).getName());

				RoadTrafficMessageTag.generateStartRoadTrafficMessageTag(byteArrayOutputStream,
						trafficSpeed,
						messageId,
						messageGenerationTime);

				NetworkPerformanceTag.generateNetworkPerformanceTag(byteArrayOutputStream, trafficSpeed);

				LocationContainerTag.generateLocationContainerTag(byteArrayOutputStream, coordinates, trafficSpeed);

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
