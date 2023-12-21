package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.logic.ir.IrAccidentHandler;
import itransport.tmc.logic.ir.IrFireHandler;
import itransport.tmc.logic.ir.IrHeavyTrafficHandler;
import itransport.tmc.logic.ir.IrObstacleHandler;
import itransport.tmc.logic.ir.IrReverseFlowHandler;
import itransport.tmc.logic.ir.IrRoadblockHandler;
import itransport.tmc.logic.ir.IrRoadworkHandler;
import itransport.tmc.logic.ir.IrUnattendedVehicleHandler;
import itransport.tmc.logic.ir.IrVehicleBreakdownHandler;
import itransport.tmc.logic.ir.IrWeatherHandler;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TMC Incident XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcIncidentXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TmcIncidentXmlGenerator.class);

	/**
	 * This method will generate the TMC Incident XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTmcIncidentXml() throws Exception {
		try {
			log.info("Generating TMC Incident XML Start");
			List<TmcIncidentDO> incidents = TmcDAO.retrieveIncidents();
			log.info("Size of incidents from database: " + incidents.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();

			// Write header
			TmcXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tmc messages
			List<Integer> canceledIrIds = generateTmcMessages(byteArrayOutputStream, incidents);

			// Write footer
			TmcXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TmcXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TmcPushConfigs.getXmlIncidentFolder(),
					TmcConstants.TMC_INCIDENT_XML_FILENAME_PREFIX);

			// Update DB for canceled TMC Incident
			updateForCanceledIncidents(canceledIrIds);
		} catch (Exception ex) {
			log.error("Error in generateTmcIncidentXml", ex);
			throw ex;
		}

		log.info("Generating TMC Incident XML End");
	}

	/**
	 * Write the TMC messages, return a list of Incident's IR IDs that are going
	 * to be cancelled
	 * 
	 * @param byteArrayOutputStream
	 * @param incidents
	 * @return
	 * @throws Exception
	 */
	private static List<Integer> generateTmcMessages(ByteArrayOutputStream byteArrayOutputStream,
														List<TmcIncidentDO> incidents) throws Exception {
		List<Integer> canceledIrIds = new ArrayList<Integer>();
		Iterator<TmcIncidentDO> it = incidents.iterator();
		while (it.hasNext()) {
			TmcIncidentDO incident = (TmcIncidentDO) it.next();
			log.info("Processing Incident: " + incident.getIrId());

			// If cancellation message is already sent for TMC, skip
			// processing this incident
			if (incident.isTmcEnded()) {
				log.info("Cancellation message have already been sent, skipping incident");
				continue;
			} else if (notRequiredToHandleIrTypeSubtype(incident.getType(), incident.getSubType())) {
				// Skip incident whose IR Type and IR Sub Type are not required
				// to be handled
				log.info("IR type=" + incident.getType() + ", subType=" + incident.getSubType()
							+ " not supported, skipping incident");
				continue;
			}

			// Start to generate the tmc messages
			TmcIrTypeMapping irTypeMapping = TmcDAO.retrieveIrTypeMapping(incident.getType(), incident.getSubType());
			if (requiredToGenerateCancellationMessage(incident)) {
				// Generate TMC cancel message and save IR ID into the
				// arraylist
				generateCancellationMessage(byteArrayOutputStream, incident, irTypeMapping);
				canceledIrIds.add(incident.getIrId());
			} else {
				generateTmcMessage(byteArrayOutputStream, incident, irTypeMapping);
			}
		}

		return canceledIrIds;
	}

	/**
	 * Check if the IR Type and Sub Type does not required to be generated as
	 * TMC Message
	 * 
	 * @param type
	 * @param subType
	 * @return
	 */
	private static boolean notRequiredToHandleIrTypeSubtype(int type, int subType) {

		// If cannot get mapping, IR not supported
		if (TmcDAO.retrieveIrTypeMapping(type, subType) == null) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * This method is to detemine whether to generate the cancellation message
	 * for incident
	 * 
	 * @param incident
	 * @return
	 */
	private static boolean requiredToGenerateCancellationMessage(TmcIncidentDO incident) {

		if (incident.getType() == TmcConstants.IR_TYPE_ROADWORK) {
			if (incident.getStartDate().before(TmcUtil.generateDateByHourDifference(-8))) {
				return true;
			} else if (incident.getEndDate() != null && incident.getEndDate().before(new Date())) {
				return true;
			} else {
				return false;
			}
		} else {
			if (incident.getStartDate().before(TmcUtil.generateDateByHourDifference(-2))) {
				return true;
			} else if (incident.getEndDate() != null && incident.getEndDate().before(new Date())) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * Update the database for the canceled incidents
	 * 
	 * @param canceledIrIds
	 */
	private static void updateForCanceledIncidents(List<Integer> canceledIrIds) {

		// If there are Incidents to be canceled
		if (canceledIrIds.size() > 0) {

			Iterator<Integer> it = canceledIrIds.iterator();
			while (it.hasNext()) {
				Integer irId = (Integer) it.next();
				TmcDAO.setTmcIncidentEnd(irId, true);
			}
		}
	}

	/**
	 * This method will generate the cancellation message
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	private static void
			generateCancellationMessage(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
										TmcIrTypeMapping irTypeMapping) throws Exception {
		try {
			TmcLocationCode locationCode = TmcLocationCodeGenerator.generateIncidentLocationCodes(incident);

			// If no location code, ignore the incident
			if (locationCode == null) {
				log.info("No TMC Location Code for Incident: " + incident.getIrId()
							+ ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generateIncidentMessageId(incident.getIrId());
				log.info("Start to generate TMC Cancellation Message for Incident: irId=" + incident.getIrId()
							+ ", messageId=" + messageId + ",locationCode=" + locationCode.getLocationCode());

				String timestamp = TmcUtil.getTimeStamp(incident.getStartDate());
				String duration = "0";
				int seqId = 0;
				String quantifier = "";

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				// Generate main AlertC
				TmcXmlTagGenerator.generateCancellationAlertC(byteArrayOutputStream,
						seqId,
						"" + irTypeMapping.getTmcUpdateClassCancel(),
						locationCode,
						"" + irTypeMapping.getTmcEventCodeCancel(),
						quantifier);
				seqId++;

				// Generate the AlertC for Lane Blockage
				HashMap<String, String> lanesEvents = TmcUtil.generateLaneBlockageTmcEvents(incident);
				if (lanesEvents.size() > 0) {
					TmcXmlTagGenerator.generateCancellationAlertC(byteArrayOutputStream,
							seqId,
							TmcConstants.TMC_UPDATE_CLASS_ID_IR_LANE_BLOCKAGE,
							locationCode,
							TmcConstants.TMC_CANCEL_EVENT_CODE_LANE_BLOCKAGE,
							quantifier);
					seqId++;
				}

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
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	private static void generateTmcMessage(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
											TmcIrTypeMapping irTypeMapping) throws Exception {
		try {
			TmcLocationCode locationCode = TmcLocationCodeGenerator.generateIncidentLocationCodes(incident);

			// If no location code, ignore the incident
			if (locationCode == null) {
				log.info("No TMC Location Code for Incident: " + incident.getIrId()
							+ ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generateIncidentMessageId(incident.getIrId());
				log.info("Start to generate TMC Message for Incident: irId=" + incident.getIrId() + ", messageId="
							+ messageId + ",locationCode=" + locationCode.getLocationCode());

				String timestamp = TmcUtil.getTimeStamp(incident.getStartDate());
				String duration = "0";
				int seqId = 0;

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				// Type Accident
				switch (irTypeMapping.getIrType()) {
					case TmcConstants.IR_TYPE_ACCIDENT:
						seqId = IrAccidentHandler.handleAccidentAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_ROADWORK:
						seqId = IrRoadworkHandler.handleRoadworkAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_VEHICLE_BREAKDOWN:
						seqId = IrVehicleBreakdownHandler.handleVehicleBreakdownAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_WEATHER:
						seqId = IrWeatherHandler.handleWeatherAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_OBSTACLE:
						seqId = IrObstacleHandler.handleObstacleAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_ROADBLOCK:
						seqId = IrRoadblockHandler.handleRoadblockAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_HEAVY_TRAFFIC:
						seqId = IrHeavyTrafficHandler.handleHeavyTrafficAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_UNATTENDED_VEHICLE:
						seqId = IrUnattendedVehicleHandler.handleUnattendedVehicleAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_FIRE:
						seqId = IrFireHandler.handleFireAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
					case TmcConstants.IR_TYPE_REVERSE_FLOW:
						seqId = IrReverseFlowHandler.handleFireAlertC(byteArrayOutputStream,
								incident,
								irTypeMapping,
								locationCode,
								seqId);
						break;
				}

				// Generate the AlertC for Lane Blockage
				HashMap<String, String> lanesEvents = TmcUtil.generateLaneBlockageTmcEvents(incident);
				if (lanesEvents.size() > 0) {
					for (Map.Entry<String, String> laneEvent : lanesEvents.entrySet()) {
						TmcXmlTagGenerator.generateAlertC(byteArrayOutputStream,
								seqId,
								TmcConstants.TMC_UPDATE_CLASS_ID_IR_LANE_BLOCKAGE,
								locationCode,
								laneEvent.getKey(),
								laneEvent.getValue());
						seqId++;
					}
				}

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("EventMessage").getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateCancellationMessage!", ex);
			throw ex;
		}
	}
}


