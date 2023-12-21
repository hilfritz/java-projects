package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.dataobject.TmcTravelTimeDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TMC Travel Time XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcTravelTimeXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TmcTravelTimeXmlGenerator.class);

	/**
	 * This method will generate the TMC Travel Time XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTmcTravelTimeXml() throws Exception {
		try {
			log.info("Generating TMC Travel Time XML Start");
			List<TmcTravelTimeDO> travelTimes = TmcDAO.retrieveTravelTime();
			log.info("Size of travel time from database: " + travelTimes.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();

			// Write header
			TmcXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tmc messages
			generateTmcMessages(byteArrayOutputStream, travelTimes, currentDate);

			// Write footer
			TmcXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TmcXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TmcPushConfigs.getXmlTravelTimeFolder(),
					TmcConstants.TMC_TRAVEL_TIME_XML_FILENAME_PREFIX);
		} catch (Exception ex) {
			log.error("Error in generateTmcTravelTimeXml", ex);
			throw ex;
		}

		log.info("Generating TMC Travel Time XML End");
	}
	
	/**
	 * This method will generate the TMC Travel Time XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTmcEATravelTimeXml() throws Exception {
		try {
			log.info("Generating TMC EA Travel Time XML Start");
			List<TmcTravelTimeDO> travelTimes = TmcDAO.retrieveEATravelTime();
			log.info("Size of travel time from database: " + travelTimes.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();

			// Write header
			TmcXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tmc messages
			generateTmcMessages(byteArrayOutputStream, travelTimes, currentDate);

			// Write footer
			TmcXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TmcXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TmcPushConfigs.getXmlEATravelTimeFolder(),
					TmcConstants.TMC_TRAVEL_TIME_XML_FILENAME_PREFIX);
		} catch (Exception ex) {
			log.error("Error in generateTmcEATravelTimeXml", ex);
			throw ex;
		}

		log.info("Generating TMC Travel Time XML End");
	}

	/**
	 * Write the TMC messages
	 * 
	 * @param byteArrayOutputStream
	 * @param travelTimes
	 * @param currentDate
	 * @throws Exception
	 */
	private static void generateTmcMessages(ByteArrayOutputStream byteArrayOutputStream,
											List<TmcTravelTimeDO> travelTimes, Date currentDate) throws Exception {
		Iterator<TmcTravelTimeDO> it = travelTimes.iterator();
		while (it.hasNext()) {
			TmcTravelTimeDO travelTime = (TmcTravelTimeDO) it.next();
			if (travelTime.getType() == TmcConstants.TRAVEL_TIME_TYPE) {
				log.info("Processing Travel Time: " + travelTime.getStartLinkId() + " to " + travelTime.getEndLinkId());
			} else {
				log.info("Processing EA Travel Time: " + travelTime.getStartLinkId() + " to "
							+ travelTime.getEndLinkId());
			}

			// Start to generate the tmc messages
			generateTmcMessage(byteArrayOutputStream, travelTime, currentDate);
		}
	}

	/**
	 * This method will generate the TMC message
	 * 
	 * @param byteArrayOutputStream
	 * @param travelTime
	 * @param currentDate
	 * @throws Exception
	 */
	private static void generateTmcMessage(ByteArrayOutputStream byteArrayOutputStream, TmcTravelTimeDO travelTime,
											Date currentDate) throws Exception {
		try {
			TmcLocationCode locationCode = TmcLocationCodeGenerator.generateTravelTimeLocationCode(travelTime);

			// If no location code, ignore the travel time
			if (locationCode == null) {
				if (travelTime.getType() == TmcConstants.TRAVEL_TIME_TYPE) {
					log.info("No TMC Location Code for Travel Time: " + travelTime.getStartLinkId() + " to "
								+ travelTime.getEndLinkId() + ", skip generating this TMC Message");
				} else {
					log.info("No TMC Location Code for EA Travel Time: " + travelTime.getStartLinkId() + " to "
								+ travelTime.getEndLinkId() + ", skip generating this TMC Message");
				}
				return;
			} else {
				String messageId = null;
				if (travelTime.getType() == TmcConstants.TRAVEL_TIME_TYPE) {
					messageId = TmcMessageIdGenerator.generateTravelTimeMessageId(travelTime.getStartLinkId());
					log.info("Start to generate TMC Message for Travel Time: startLinkId="
								+ travelTime.getStartLinkId() + ", endLinkId=" + travelTime.getEndLinkId()
								+ ", messageId=" + messageId + ",locationCode=" + locationCode.getLocationCode());
				} else {
					messageId = TmcMessageIdGenerator.generateTravelTimeMessageId(travelTime.getStartLinkId());
					log.info("Start to generate TMC Message for EA Travel Time: startLinkId="
								+ travelTime.getStartLinkId() + ", endLinkId=" + travelTime.getEndLinkId()
								+ ", messageId=" + messageId + ",locationCode=" + locationCode.getLocationCode());
				}

				String timestamp = TmcUtil.getTimeStamp(currentDate);
				String duration = "0";
				int seqId = 0;
				String updateClassId = TmcConstants.TMC_UPDATE_CLASS_ID_TRAVEL_TIME;
				String eventCode = TmcConstants.TMC_EVENT_CODE_TRAVEL_TIME;
				String quantifier = "" + travelTime.getTravelTime();

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				TmcXmlTagGenerator.generateAlertC(byteArrayOutputStream,
						seqId,
						updateClassId,
						locationCode,
						eventCode,
						quantifier);
				seqId++;

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("EventMessage").getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateTmcMessage!", ex);
			throw ex;
		}
	}

}
