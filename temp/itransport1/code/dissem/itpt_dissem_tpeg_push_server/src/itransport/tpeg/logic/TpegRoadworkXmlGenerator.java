package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegRoadworkDO;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logic.tags.LocationContainerTag;
import itransport.tpeg.logic.tags.NetworkConditionsTag;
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
 * This class will handle the generation of TPEG Roadwork XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegRoadworkXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TpegRoadworkXmlGenerator.class);

	/**
	 * This method will generate the TPEG Roadwork XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTpegRoadworkXml() throws Exception {
		try {
			log.info("Generating TPEG Roadwork XML Start");
			List<TpegRoadworkDO> roadworks = TpegDAO.retrieveRoadworks();
			log.info("Size of roadworks from database: " + roadworks.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();

			// Write header
			TpegXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tpeg messages
			generateTpegMessages(byteArrayOutputStream, roadworks, currentDate);

			// Write footer
			TpegXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TpegXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TpegPushConfigs.getXmlRoadworkFolder(),
					TpegConstants.TPEG_ROADWORK_XML_FILENAME_PREFIX);

		} catch (Exception ex) {
			log.error("Error in generateTpegRoadworkXml", ex);
			throw ex;
		}

		log.info("Generating TPEG Roadwork XML End");
	}

	/**
	 * Write the TPEG messages
	 * 
	 * @param byteArrayOutputStream
	 * @param roadworks
	 * @param currentDate
	 * @return
	 * @throws Exception
	 */
	private static void generateTpegMessages(ByteArrayOutputStream byteArrayOutputStream,
												List<TpegRoadworkDO> roadworks, Date currentDate) throws Exception {
		Iterator<TpegRoadworkDO> it = roadworks.iterator();
		while (it.hasNext()) {
			TpegRoadworkDO roadwork = (TpegRoadworkDO) it.next();
			log.debug("Processing Roadwork: " + roadwork.getId());

			if (isRoadworkOver(roadwork)) {
				// Skip roadwork that are over
				log.info("Roadwork is over: " + roadwork.getStartDate() + " to " + roadwork.getEndDate()
							+ ", skipping roadwork");
				continue;
			} else {
				generateTpegMessage(byteArrayOutputStream, roadwork, currentDate);
			}
		}
	}

	/**
	 * This method will generate the TPEG message
	 * 
	 * @param byteArrayOutputStream
	 * @param roadwork
	 * @param currentDate
	 * @throws Exception
	 */
	private static void generateTpegMessage(ByteArrayOutputStream byteArrayOutputStream, TpegRoadworkDO roadwork,
											Date currentDate) throws Exception {
		try {
			// No coordinates will be generated for Roadwork

			String messageId = TpegMessageIdGenerator.generateNonIncidentMessageId();
			log.debug("Start to generate TPEG Message for Roadwork: id=" + roadwork.getId() + ", messageId=" + messageId);

			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_TPEG_MESSAGE,
					null)
															.getBytes());

			OriginatorTag.generateOriginatorTag(byteArrayOutputStream);

			SummaryTag.generateSummaryTag(byteArrayOutputStream, "Roadworks at " + roadwork.getRoadName());

			RoadTrafficMessageTag.generateStartRoadTrafficMessageTag(byteArrayOutputStream,
					roadwork,
					messageId,
					currentDate);
			
			NetworkConditionsTag.generateNetworkConditionsTag(byteArrayOutputStream, false);

			LocationContainerTag.generateLocationContainerTag(byteArrayOutputStream, roadwork);

			RoadTrafficMessageTag.generateEndRoadTrafficMessageTag(byteArrayOutputStream);

			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_TPEG_MESSAGE)
															.getBytes());

		} catch (Exception ex) {
			log.error("Error in generateTpegMessage!", ex);
			throw ex;
		}
	}

	private static boolean isRoadworkOver(TpegRoadworkDO roadwork) {
		if (roadwork.getEndDate() != null && roadwork.getEndDate().before(new Date())) {
			// End Date is over
			return true;
		} else {
			return false;
		}
	}
}
