package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.dataobject.TmcTrafficSpeedStartEndPointDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TMC Traffic Speed XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcTrafficSpeedXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TmcTrafficSpeedXmlGenerator.class);

	/**
	 * This method will generate the TMC Traffic Speed XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTmcTrafficSpeedXml() throws Exception {
		try {
			log.info("Generating TMC Traffic Speed XML Start");
			HashMap<TmcTrafficSpeedStartEndPointDO, Integer> startEndPoints = TmcDAO.retrieveTrafficSpeed();
			log.info("Size of sets of start/end points from database: " + startEndPoints.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();

			// Write header
			TmcXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tmc messages
			generateTmcMessages(byteArrayOutputStream, startEndPoints);

			// Write footer
			TmcXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TmcXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TmcPushConfigs.getXmlTrafficSpeedFolder(),
					TmcConstants.TMC_TRAFFIC_SPEED_XML_FILENAME_PREFIX);
		} catch (Exception ex) {
			log.error("Error in generateTmcTrafficSpeedXml", ex);
			throw ex;
		}

		log.info("Generating TMC Traffic Speed XML End");
	}

	/**
	 * Write the TMC messages
	 * 
	 * @param byteArrayOutputStream
	 * @param techAlarms
	 * @throws Exception
	 */
	private static void
			generateTmcMessages(ByteArrayOutputStream byteArrayOutputStream,
								HashMap<TmcTrafficSpeedStartEndPointDO, Integer> startEndPoints) throws Exception {
		Iterator<Entry<TmcTrafficSpeedStartEndPointDO, Integer>> it = startEndPoints.entrySet().iterator();
		while (it.hasNext()) {
			Entry<TmcTrafficSpeedStartEndPointDO, Integer> startEndPoint = it.next();
			log.info("Processing Start/End Points: " + startEndPoint.getKey().toString());

			// Start to generate the tmc messages
			generateTmcMessage(byteArrayOutputStream, startEndPoint);
		}
	}

	/**
	 * This method will generate the TMC message
	 * 
	 * @param byteArrayOutputStream
	 * @param startEndPoint
	 * @throws Exception
	 */
	private static void
			generateTmcMessage(ByteArrayOutputStream byteArrayOutputStream,
								Entry<TmcTrafficSpeedStartEndPointDO, Integer> startEndPoint) throws Exception {
		try {
			TmcTrafficSpeedStartEndPointDO point = startEndPoint.getKey();

			TmcLocationCode locationCode = TmcLocationCodeGenerator.generateTrafficSpeedStartEndLocationCode(point);

			// If no location code, ignore the Traffic Speed Start/End Point
			if (locationCode == null) {
				log.info("No TMC Location Code for Traffic Speed Start/End point: " + point.toString()
							+ ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generateTrafficSpeedMessageId(point.getStartPoint(),
						point.getEndPoint());
				log.info("Start to generate TMC Message for Traffic Speed Start/End point: " + point.toString()
							+ ", messageId=" + messageId + ",locationCode=" + locationCode.getLocationCode());

				String timestamp = TmcUtil.getTimeStamp(point.getLastUpdate());
				String duration = "0";
				int seqId = 0;
				String updateClassId = TmcConstants.TMC_UPDATE_CLASS_ID_TRAFFIC_SPEED;
				String eventCode = TmcConstants.TMC_EVENT_CODE_TRAFFIC_SPEED;
				String quantifier = startEndPoint.getValue().toString();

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
