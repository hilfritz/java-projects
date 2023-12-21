package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcTechAlarmDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TMC Technical Alarm XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcTechAlarmXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TmcTechAlarmXmlGenerator.class);

	/**
	 * This method will generate the TMC Tech Alarm XML file
	 * 
	 * @throws Exception
	 */
	public static boolean generateTmcTechAlarmXml() throws Exception {
		boolean isEmptyTechAlarm =  true;
		try {
			log.info("Generating TMC Technical Alarm XML Start");
			List<TmcTechAlarmDO> techAlarms = TmcDAO.retrieveTechnicalAlarms();
			if (techAlarms.size()>0){
				isEmptyTechAlarm = false;
			}
			log.info("Size of technical alarms from database: " + techAlarms.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();

			// Write header
			TmcXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tmc messages
			HashMap<String, List<Integer>> results = generateTmcMessages(byteArrayOutputStream, techAlarms);
			// Write footer
			TmcXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TmcXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TmcPushConfigs.getXmlTechnicalAlarmFolder(),
					TmcConstants.TMC_TECHNICAL_ALARM_XML_FILENAME_PREFIX);

			// Update DB for canceled TMC Technical Alarms
			updateForCanceledTechAlarms(results.get(TmcConstants.CANCELED_NODE_IDS));
			updateForSentTechAlarms(results.get(TmcConstants.SENT_NODE_IDS));
		} catch (Exception ex) {
			log.error("Error in generateTmcTechAlarmXml", ex);
			throw ex;
		}

		log.info("Generating TMC Technical Alarm XML End");
		return isEmptyTechAlarm;
	}

	/**
	 * Write the TMC messages, return a list of Technical Alarm's Node IDs that
	 * are going to be cancelled and a list of Technical Alarms's Node IDs that
	 * are sent
	 * 
	 * @param byteArrayOutputStream
	 * @param techAlarms
	 * @return
	 * @throws Exception
	 */
	private static
			HashMap<String, List<Integer>>
			generateTmcMessages(ByteArrayOutputStream byteArrayOutputStream, List<TmcTechAlarmDO> techAlarms)
																												throws Exception {
		List<Integer> canceledNodeIds = new ArrayList<Integer>();
		List<Integer> sentNodeIds = new ArrayList<Integer>();
		HashMap<String, List<Integer>> results = new HashMap<String, List<Integer>>();

		Iterator<TmcTechAlarmDO> it = techAlarms.iterator();
		while (it.hasNext()) {
			TmcTechAlarmDO alarm = (TmcTechAlarmDO) it.next();
			log.info("Processing Technical Alarm: " + alarm.getAlarmId());

			// If cancellation message is already sent for TMC, skip
			// processing this technical alarm
			if (alarm.isTmcEnded()) {
				log.info("Cancellation message have already been sent, skipping technical alarm");
				continue;
			} else if (alarm.getNodeId() == -1) {
				// Skip technical alarm that are having node id of -1
				log.info("Node ID = -1, skipping technical alarm");
				continue;
			}

			// Start to generate the tmc messages
			if (requiredToGenerateCancellationMessage(alarm)) {

				// Generate TMC cancel message when it have been sent before.
				if (alarm.isTmcSent()) {
					// Generate TMC cancel message and save node id into the
					// arraylist
					generateCancellationMessage(byteArrayOutputStream, alarm);
					canceledNodeIds.add(alarm.getNodeId());
				} else {
					log.info("Technical alarm not sent as TMC before, skipping Cancellation message");
				}
			} else {
				generateTmcMessage(byteArrayOutputStream, alarm);
				sentNodeIds.add(alarm.getNodeId());
			}
		}

		results.put(TmcConstants.CANCELED_NODE_IDS, canceledNodeIds);
		results.put(TmcConstants.SENT_NODE_IDS, sentNodeIds);

		return results;
	}

	/**
	 * Update the database for the canceled technical alarms
	 * 
	 * @param canceledNodeIds
	 */
	private static void updateForCanceledTechAlarms(List<Integer> canceledNodeIds) {

		// If there are Technical Alarms to be canceled
		if (canceledNodeIds.size() > 0) {

			Iterator<Integer> it = canceledNodeIds.iterator();
			while (it.hasNext()) {
				Integer nodeId = (Integer) it.next();
				TmcDAO.setTmcTechnicalAlarmEnd(nodeId, true);
			}
		}
	}

	/**
	 * Update the database for the sent technical alarms
	 * 
	 * @param sentNodeIds
	 */
	private static void updateForSentTechAlarms(List<Integer> sentNodeIds) {
		// If there are Technical Alarms sent
		if (sentNodeIds.size() > 0) {

			Iterator<Integer> it = sentNodeIds.iterator();
			while (it.hasNext()) {
				Integer nodeId = (Integer) it.next();
				TmcDAO.setTmcTechnicalAlarmSent(nodeId, true);
			}
		}
	}

	/**
	 * This method is to detemine whether to generate the cancellation message
	 * for technical alarm
	 * 
	 * @param alarm
	 * @return
	 */
	private static boolean requiredToGenerateCancellationMessage(TmcTechAlarmDO alarm) {
		// Start Date more than 1 hour ago, End Date not specified
		if (alarm.getStartTime().before(TmcUtil.generateDateByHourDifference(-1)) && alarm.getEndTime() == null) {
			return true;
		} else if (alarm.getEndTime() != null && alarm.getEndTime().before(new Date())) {
			// End Date is over
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method will generate the cancellation message
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @throws Exception
	 */
	private static
			void
			generateCancellationMessage(ByteArrayOutputStream byteArrayOutputStream, TmcTechAlarmDO alarm)
																											throws Exception {
		try {
			String locationCode = TmcLocationCodeGenerator.generateTechAlarmLocationCode(alarm);

			// If no location code, ignore the technical alarm
			if (locationCode == null) {
				log.info("No TMC Location Code for Technical Alarm: " + alarm.getNodeId()
							+ ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generateTechAlarmMessageId(alarm.getNodeId());
				log.info("Start to generate TMC Cancellation Message for Technical Alarm: nodeId=" + alarm.getNodeId()
							+ ", messageId=" + messageId + ",locationCode=" + locationCode);

				String timestamp = TmcUtil.getTimeStamp(alarm.getStartTime());
				String duration = "0";
				String seqId = "0";
				String updateClassId = TmcConstants.TMC_UPDATE_CLASS_ID_TECH_ALARM;
				String eventCode = TmcConstants.TMC_CANCEL_EVENT_CODE_TECH_ALARM;
				String direction = "";
				String extend = "";
				String quantifier = "";

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("SeqID", seqId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("UpdateClassID", updateClassId)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("LocationCode", locationCode)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("EventCode", eventCode).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Direction", direction).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Extent", extend).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Quantifier", quantifier).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("EventMessage").getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateCancellationMessage!", ex);
			throw ex;
		}
	}

	/**
	 * This method will generate the TMC message
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @throws Exception
	 */
	private static void
			generateTmcMessage(ByteArrayOutputStream byteArrayOutputStream, TmcTechAlarmDO alarm) throws Exception {
		try {
			String locationCode = TmcLocationCodeGenerator.generateTechAlarmLocationCode(alarm);

			// If no location code, ignore the technical alarm
			if (locationCode == null) {
				log.info("No TMC Location Code for Technical Alarm: " + alarm.getNodeId()
							+ ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generateTechAlarmMessageId(alarm.getNodeId());
				log.info("Start to generate TMC Message for Technical Alarm: nodeId=" + alarm.getNodeId()
							+ ", messageId=" + messageId + ",locationCode=" + locationCode);

				String timestamp = TmcUtil.getTimeStamp(alarm.getStartTime());
				String duration = "0";
				String seqId = "0";
				String updateClassId = TmcConstants.TMC_UPDATE_CLASS_ID_TECH_ALARM;
				String eventCode = TmcConstants.TMC_EVENT_CODE_TECH_ALARM;
				String direction = "";
				String extend = "";
				String quantifier = "1";

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("SeqID", seqId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("UpdateClassID", updateClassId)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("LocationCode", locationCode)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("EventCode", eventCode).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Direction", direction).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Extent", extend).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Quantifier", quantifier).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("EventMessage").getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateTmcMessage!", ex);
			throw ex;
		}
	}
}
