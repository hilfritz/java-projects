package itransport.tmc.logic;

import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcUtil;

import java.text.NumberFormat;

/**
 * This class will handle the logic for generation of TMC Message ID
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcMessageIdGenerator {

	/**
	 * Generate TMC Message ID for Incident
	 * 
	 * @param irId
	 * @return
	 */
	public static String generateIncidentMessageId(int irId) {
		NumberFormat nf = TmcUtil.getNumberFormatter(TmcConstants.TMC_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and IR ID
		return TmcConstants.TMC_MESSAGE_ID_INCIDENT_PREFIX + nf.format(irId);
	}

	/**
	 * Generate TMC Message ID for Technical Alarm
	 * 
	 * @param nodeId
	 * @return
	 */
	public static String generateTechAlarmMessageId(int nodeId) {
		NumberFormat nf = TmcUtil.getNumberFormatter(TmcConstants.TMC_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and node id
		return TmcConstants.TMC_MESSAGE_ID_TECH_ALARM_PREFIX + nf.format(nodeId);
	}

	/**
	 * Generate TMC Message ID for PGS
	 * 
	 * @param cmsId
	 * @return
	 */
	public static String generatePgsMessageId(int cmsId) {
		NumberFormat nf = TmcUtil.getNumberFormatter(TmcConstants.TMC_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and cms id
		return TmcConstants.TMC_MESSAGE_ID_PGS_PREFIX + nf.format(cmsId);
	}

	/**
	 * Generate TMC Message ID for Traffic Speed
	 * 
	 * @param startPoint
	 * @param endPoint
	 * @return
	 */
	public static String generateTrafficSpeedMessageId(int startPoint, int endPoint) {
		NumberFormat nf = TmcUtil.getNumberFormatter(TmcConstants.TMC_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and start/end point
		return TmcConstants.TMC_MESSAGE_ID_TRAFFIC_SPEED_PREFIX + nf.format(Long.parseLong("" + startPoint + endPoint));
	}

	/**
	 * Generate TMC Message ID for Travel Time
	 * 
	 * @param id
	 * @return
	 */
	public static String generateTravelTimeMessageId(int id) {
		NumberFormat nf = TmcUtil.getNumberFormatter(TmcConstants.TMC_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and ID
		return TmcConstants.TMC_MESSAGE_ID_TRAVEL_TIME_PREFIX + nf.format(id);
	}
}
