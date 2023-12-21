package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegTechAlarmDO;
import itransport.tpeg.dataobject.TpegTrafficSpeedDO;
import itransport.tpeg.dataobject.TpegTravelTimeDO;
import itransport.tpeg.db.TpegDAO;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TPEG Latitude/Longitude coordinates
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegCoordinatesGenerator {
	private static final Logger	log	= Logger.getLogger(TpegCoordinatesGenerator.class);

	/**
	 * Generate the TPEG coordinates for Incident.
	 * 
	 * @param incident
	 * @return
	 */
	public static List<TpegCoordinates> generateIncidentCoordinates(TpegIncidentDO incident) {
		List<TpegCoordinates> coordinates = new ArrayList<TpegCoordinates>();

		List<TpegCoordinates> startCoordinates = TpegDAO.retrieveCoordinatesByLinkId(incident.getStartLinkId());
		if (startCoordinates.size() == 2) {
			// Insert the start point from the Start Link ID
			coordinates.add(startCoordinates.get(0));
			log.info("Incident start point taken from Start Link ID");

			// If the start and end Link ID are not the same
			if (incident.getStartLinkId() != incident.getEndLinkId()) {
				List<TpegCoordinates> endCoordinates = TpegDAO.retrieveCoordinatesByLinkId(incident.getEndLinkId());

				if (endCoordinates.size() == 2) {
					// Insert the end point from the End Link ID
					coordinates.add(endCoordinates.get(1));
					log.info("Incident end point taken from End Link ID");
				} else {
					coordinates.add(startCoordinates.get(1));
					log.info("Incident end point taken from Start Link ID");
				}
			} else {
				coordinates.add(startCoordinates.get(1));
				log.info("Incident end point taken from Start Link ID");
			}
		}

		return coordinates;
	}

	/**
	 * Generate the TPEG coordinates for Technical Alarm.
	 * 
	 * @param alarm
	 * @return
	 */
	public static List<TpegCoordinates> generateTechAlarmCoordinates(TpegTechAlarmDO alarm) {
		List<TpegCoordinates> coordinates = new ArrayList<TpegCoordinates>();

		// Try to retrieve the TPEG coordinates for Technical Alarm
		TpegCoordinates coordinate = TpegDAO.retrieveCoordinatesByNodeId(alarm.getNodeId());
		if (coordinate != null) {
			coordinates.add(coordinate);
		}

		return coordinates;
	}

	/**
	 * Generate the TPEG coordinates for Traffic Speed.<br>
	 * 
	 * @param trafficSpeed
	 * @return
	 */
	public static List<TpegCoordinates> generateTrafficSpeedCoordinates(TpegTrafficSpeedDO trafficSpeed) {
		List<TpegCoordinates> coordinates = new ArrayList<TpegCoordinates>();

		// Try to retrieve the pair of TPEG coordinates for Traffic Speed
		coordinates.addAll(TpegDAO.retrieveCoordinatesByLinkId(trafficSpeed.getLinkId()));

		return coordinates;
	}

	/**
	 * Generate the TPEG coordinates for TravelTime.<br>
	 * 
	 * @param travelTime
	 * @return
	 */
	public static List<TpegCoordinates> generateTravelTimeCoordinates(TpegTravelTimeDO travelTime) {
		List<TpegCoordinates> coordinates = new ArrayList<TpegCoordinates>();

		List<TpegCoordinates> startCoordinates = TpegDAO.retrieveCoordinatesByLinkId(travelTime.getStartLinkId());
		List<TpegCoordinates> endCoordinates = TpegDAO.retrieveCoordinatesByLinkId(travelTime.getEndLinkId());

		// If able to get coordinates for both start and end Link ID
		if (startCoordinates.size() == 2 && endCoordinates.size() == 2) {
			coordinates.add(startCoordinates.get(0));
			log.debug("Travel Time start point taken from Start Link ID");

			coordinates.add(endCoordinates.get(1));
			log.debug("Travel Time end point taken from End Link ID");
		}

		return coordinates;
	}
}
