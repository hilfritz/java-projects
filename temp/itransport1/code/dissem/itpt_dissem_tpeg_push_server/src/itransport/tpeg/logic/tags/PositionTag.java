package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PositionTag {
	private static final String	LANE_1			= "&rtm10_1;";
	private static final String	LANE_2			= "&rtm10_2;";
	private static final String	LANE_3			= "&rtm10_3;";
	private static final String	LANE_4			= "&rtm10_4;";
	private static final String	LANE_5			= "&rtm10_5;";
	private static final String	LANE_6			= "&rtm10_6;";
	private static final String	LANE_7			= "&rtm10_7;";
	private static final String	LANE_8			= "&rtm10_8;";
	private static final String	ROAD_SHOULDER	= "&rtm10_39;";
	private static final String	TURNING_LANE	= "&rtm10_48;";

	/**
	 * Generate the tag for TPEG position
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @throws Exception
	 */
	public static void
			generatePositionTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident) throws Exception {

		List<String> lanesAffected = generateAffectedLanes(incident);

		// If there are lanes affected by this incident
		if (lanesAffected.size() > 0) {
			HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();

			// Insert each affected lane position
			for (String laneAffected : lanesAffected) {
				attributes.clear();
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_POSITION, laneAffected);
				byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_POSITION,
						attributes).getBytes());
			}
		}
	}

	/**
	 * Generate a list of affect lane position for tpeg for incident, if
	 * available.<br>
	 * List&lt;position value&gt;<br>
	 * Only for Expressway and EA
	 * 
	 * @param incident
	 * @return
	 */
	private static List<String> generateAffectedLanes(TpegIncidentDO incident) {
		List<String> results = new ArrayList<String>();

		// Lane info must be length of 11 characters
		if (incident.getLaneBlockage() != null && incident.getLaneBlockage().length() == 11) {

			// Only generate lane blockage for Expressway, Arterial and EA
			if (incident.getLocType() == TpegConstants.IR_LOC_TYPE_EWAY
				|| incident.getLocType() == TpegConstants.IR_LOC_TYPE_ARTERIAL
				|| incident.getLocType() == TpegConstants.IR_LOC_TYPE_EA) {

				int numberOfLanesToStrip = 0;
				int numberOfNormalRoadLanes = 0;

				// Arterial lane blockage needs special handling
				if (incident.getLocType() == TpegConstants.IR_LOC_TYPE_ARTERIAL) {

					// Loop index 1,2,3,4 for turning lane, index 0 is not used
					for (int i = 1; i < 5; i++) {

						// If either 2 left or 2 right lane is not normal or not
						// in use
						if (incident.getLaneBlockage().charAt(i) != TpegConstants.IR_LANE_NORMAL
							&& incident.getLaneBlockage().charAt(i) != TpegConstants.IR_LANE_NOT_IN_USE) {
							// Turning lane is closed
							results.add(TURNING_LANE);
							break;
						}
					}
					numberOfLanesToStrip = 5;
					numberOfNormalRoadLanes = 6;

				} else {
					// If road shoulder is not normal or not in use
					if (incident.getLaneBlockage().charAt(0) != TpegConstants.IR_LANE_NORMAL
						&& incident.getLaneBlockage().charAt(0) != TpegConstants.IR_LANE_NOT_IN_USE) {
						// Road shoulder is closed
						results.add(ROAD_SHOULDER);
					}
					numberOfLanesToStrip = 3;
					numberOfNormalRoadLanes = 8;
				}

				// Strip away the road shoulder and the left most lanes
				String lanes = incident.getLaneBlockage();
				lanes = lanes.substring(numberOfLanesToStrip, lanes.length());

				// Process from right to left
				for (int i = numberOfNormalRoadLanes - 1; i >= 0; i--) {
					if (lanes.charAt(i) != TpegConstants.IR_LANE_NORMAL
						&& lanes.charAt(i) != TpegConstants.IR_LANE_NOT_IN_USE) {

						if (incident.getLocType() == TpegConstants.IR_LOC_TYPE_ARTERIAL) {
							// Lane is affected
							// 012345 <- i
							// 654321 <- lane number
							switch (i) {
								case 5:
									results.add(LANE_1);
									break;
								case 4:
									results.add(LANE_2);
									break;
								case 3:
									results.add(LANE_3);
									break;
								case 2:
									results.add(LANE_4);
									break;
								case 1:
									results.add(LANE_5);
									break;
								case 0:
									results.add(LANE_6);
									break;
							}
						} else {
							// Lane is affected
							// 01234567 <- i
							// 87654321 <- lane number
							switch (i) {
								case 7:
									results.add(LANE_1);
									break;
								case 6:
									results.add(LANE_2);
									break;
								case 5:
									results.add(LANE_3);
									break;
								case 4:
									results.add(LANE_4);
									break;
								case 3:
									results.add(LANE_5);
									break;
								case 2:
									results.add(LANE_6);
									break;
								case 1:
									results.add(LANE_7);
									break;
								case 0:
									results.add(LANE_8);
									break;
							}
						}
					}
				}
			}
		}

		return results;
	}
}
