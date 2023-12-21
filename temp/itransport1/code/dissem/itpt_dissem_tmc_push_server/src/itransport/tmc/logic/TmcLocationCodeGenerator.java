package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.dataobject.TmcPgsDO;
import itransport.tmc.dataobject.TmcTechAlarmDO;
import itransport.tmc.dataobject.TmcTrafficSpeedStartEndPointDO;
import itransport.tmc.dataobject.TmcTravelTimeDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.utils.TmcUtil;

import java.util.ArrayList;

/**
 * This class will handle the generation of TMC Location Code
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcLocationCodeGenerator {

	/**
	 * Generate the TMC Location Code for Incident.<br>
	 * If not able to generate TMC Location Code, return null.<br>
	 * 
	 * @param incident
	 * @return
	 */
	public static TmcLocationCode generateIncidentLocationCodes(TmcIncidentDO incident) {
		Integer[] startLocationCodesArray = TmcDAO.getLinkIdLocationCodes(incident.getStartLinkId());
		Integer[] endLocationCodesArray = TmcDAO.getLinkIdLocationCodes(incident.getEndLinkId());
		ArrayList<Integer> startTilEndLocationCodes = TmcDAO.getStartTilEndLocationCodes(startLocationCodesArray[1],
				endLocationCodesArray[0]);

		return generateLocationCodeExtendDirection(startTilEndLocationCodes);
	}

	/**
	 * Generate the TMC Location Code for Technical Alarm.<br>
	 * If not able to generate TMC Location Code, return null.
	 * 
	 * @param alarm
	 * @return
	 */
	public static String generateTechAlarmLocationCode(TmcTechAlarmDO alarm) {
		return TmcDAO.getTechnicalAlarmLocationCode(alarm.getNodeId());
	}

	/**
	 * Generate the TMC Location Code for Traffic Speed.<br>
	 * If not able to generate TMC Location Code or extend is 0, return null.<br>
	 * 
	 * @param startEndPoint
	 * @return
	 */
	public static TmcLocationCode
			generateTrafficSpeedStartEndLocationCode(TmcTrafficSpeedStartEndPointDO startEndPoint) {
		ArrayList<Integer> startTilEndLocationCodes = TmcDAO.getStartTilEndLocationCodes(startEndPoint.getStartPoint(),
				startEndPoint.getEndPoint());

		TmcLocationCode locationCode = generateLocationCodeExtendDirection(startTilEndLocationCodes);
		if (locationCode != null && locationCode.getExtend() == 0) {
			locationCode = null;
		}
		return locationCode;
	}

	/**
	 * Generate the TMC Location Code for Travel Time.<br>
	 * If not able to generate TMC Location Code or extend is 0, return null.<br>
	 * 
	 * @param travelTime
	 * @return
	 */
	public static TmcLocationCode generateTravelTimeLocationCode(TmcTravelTimeDO travelTime) {
		Integer[] startLocationCodesArray = TmcDAO.getLinkIdLocationCodes(travelTime.getStartLinkId());
		Integer[] endLocationCodesArray = TmcDAO.getLinkIdLocationCodes(travelTime.getEndLinkId());
		ArrayList<Integer> startTilEndLocationCodes = TmcDAO.getStartTilEndLocationCodes(startLocationCodesArray[0],
				endLocationCodesArray[1]);

		TmcLocationCode locationCode = generateLocationCodeExtendDirection(startTilEndLocationCodes);
		if (locationCode != null && locationCode.getExtend() == 0) {
			locationCode = null;
		}
		return locationCode;
	}

	/**
	 * Generate the TMC Location Code for PGS.<br>
	 * If not able to generate TMC Location Code, return null.
	 * 
	 * @param alarm
	 * @return
	 */
	public static String generatePgsLocationCode(TmcPgsDO pg) {
		return TmcDAO.getPgsLocationCode(pg.getCmsId());
	}

	/**
	 * This method will return a location code with extend.<br>
	 * Return null if no location code to process
	 * 
	 * @param locationCodes
	 * @return
	 */
	private static TmcLocationCode generateLocationCodeExtendDirection(ArrayList<Integer> locationCodes) {
		TmcLocationCode locationCodeExtend = null;

		// If there are location codes to process
		if (locationCodes.size() > 0) {
			locationCodeExtend = new TmcLocationCode();
			locationCodeExtend.setLocationCode(locationCodes.get(0));
			locationCodeExtend.setExtend(locationCodes.size() - 1);
			locationCodeExtend.setDirection(TmcUtil.determineTmcDirection(locationCodes));
		}

		return locationCodeExtend;
	}
}
