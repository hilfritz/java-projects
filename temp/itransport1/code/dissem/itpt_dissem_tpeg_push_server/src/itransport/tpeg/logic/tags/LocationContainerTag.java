package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegRoadworkDO;
import itransport.tpeg.dataobject.TpegTechAlarmDO;
import itransport.tpeg.dataobject.TpegTrafficSpeedDO;
import itransport.tpeg.dataobject.TpegTravelTimeDO;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;

public class LocationContainerTag {

	/**
	 * Generate the tag for TPEG location_container
	 * 
	 * @param byteArrayOutputStream
	 * @param coordinates
	 * @param incident
	 * @throws Exception
	 */
	public static
			void
			generateLocationContainerTag(ByteArrayOutputStream byteArrayOutputStream,
											List<TpegCoordinates> coordinates, TpegIncidentDO incident)
																										throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LANGUAGE, "&loc41_30;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_CONTAINER,
				attributes)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LOCATION_TYPE, "&loc1_8;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_COORDINATES,
				attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_MODE_TYPE_LIST,
				null)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MODE_OF_TRANSPORT, "&loc5_1;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_MODE_OF_TRANSPORT,
				attributes).getBytes());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_MODE_TYPE_LIST).getBytes());

		for (TpegCoordinates coordinate : coordinates) {
			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LATITUDE, coordinate.getLatitude());
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LONGITUDE, coordinate.getLongitude());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_WGS84,
					attributes).getBytes());

			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR_TYPE, "&loc3_5;");
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR, incident.getRoadName());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_LOCATION_DESCRIPTOR,
					attributes)
															.getBytes());

			// If expressway IR, try to get the direction
			if (incident.getLocType() == TpegConstants.IR_LOC_TYPE_EWAY) {
				String direction = TpegDAO.retrieveTpegDirectionValueByExpresswayDir(incident.getRoadName(),
						incident.getDirection());

				// If direction is located, generate direction tag
				if (direction != null) {
					attributes.clear();
					attributes.put(TpegConstants.TPEG_ATTRIBUTE_DIRECTION_TYPE, "&" + direction + ";");
					byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_DIRECTION,
							attributes)
																	.getBytes());
				}
			}
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_COORDINATES)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_CONTAINER)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG location_container
	 * 
	 * @param byteArrayOutputStream
	 * @param coordinates
	 * @param alarm
	 * @throws Exception
	 */
	public static void
			generateLocationContainerTag(ByteArrayOutputStream byteArrayOutputStream,
											List<TpegCoordinates> coordinates, TpegTechAlarmDO alarm) throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LANGUAGE, "&loc41_30;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_CONTAINER,
				attributes)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LOCATION_TYPE, "&loc1_8;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_COORDINATES,
				attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_MODE_TYPE_LIST,
				null)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MODE_OF_TRANSPORT, "&loc5_1;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_MODE_OF_TRANSPORT,
				attributes).getBytes());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_MODE_TYPE_LIST).getBytes());

		for (TpegCoordinates coordinate : coordinates) {
			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LATITUDE, coordinate.getLatitude());
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LONGITUDE, coordinate.getLongitude());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_WGS84,
					attributes).getBytes());

			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR_TYPE, "&loc3_5;");
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR, alarm.getJunctionName());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_LOCATION_DESCRIPTOR,
					attributes)
															.getBytes());
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_COORDINATES)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_CONTAINER)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG location_container
	 * 
	 * @param byteArrayOutputStream
	 * @param roadwork
	 * @throws Exception
	 */
	public static
			void
			generateLocationContainerTag(ByteArrayOutputStream byteArrayOutputStream, TpegRoadworkDO roadwork)
																												throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LANGUAGE, "&loc41_30;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_CONTAINER,
				attributes)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LOCATION_TYPE, "&loc1_8;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_COORDINATES,
				attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_MODE_TYPE_LIST,
				null)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MODE_OF_TRANSPORT, "&loc5_1;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_MODE_OF_TRANSPORT,
				attributes).getBytes());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_MODE_TYPE_LIST).getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR_TYPE, "&loc3_5;");
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR, roadwork.getRoadName());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_LOCATION_DESCRIPTOR,
				attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_COORDINATES)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_CONTAINER)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG location_container
	 * 
	 * @param byteArrayOutputStream
	 * @param coordinates
	 * @param trafficSpeed
	 * @throws Exception
	 */
	public static
			void
			generateLocationContainerTag(ByteArrayOutputStream byteArrayOutputStream,
											List<TpegCoordinates> coordinates, TpegTrafficSpeedDO trafficSpeed)
																												throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LANGUAGE, "&loc41_30;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_CONTAINER,
				attributes)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LOCATION_TYPE, "&loc1_8;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_COORDINATES,
				attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_MODE_TYPE_LIST,
				null)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MODE_OF_TRANSPORT, "&loc5_1;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_MODE_OF_TRANSPORT,
				attributes).getBytes());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_MODE_TYPE_LIST).getBytes());

		for (TpegCoordinates coordinate : coordinates) {
			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LATITUDE, coordinate.getLatitude());
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LONGITUDE, coordinate.getLongitude());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_WGS84,
					attributes).getBytes());

			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR_TYPE, "&loc3_5;");
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR, coordinate.getName());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_LOCATION_DESCRIPTOR,
					attributes)
															.getBytes());
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_COORDINATES)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_CONTAINER)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG location_container
	 * 
	 * @param byteArrayOutputStream
	 * @param coordinates
	 * @param travelTime
	 * @throws Exception
	 */
	public static
			void
			generateLocationContainerTag(ByteArrayOutputStream byteArrayOutputStream,
											List<TpegCoordinates> coordinates, TpegTravelTimeDO travelTime)
																											throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LANGUAGE, "&loc41_30;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_CONTAINER,
				attributes)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_LOCATION_TYPE, "&loc1_8;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_LOCATION_COORDINATES,
				attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_MODE_TYPE_LIST,
				null)
														.getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_MODE_OF_TRANSPORT, "&loc5_1;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_MODE_OF_TRANSPORT,
				attributes).getBytes());
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_MODE_TYPE_LIST).getBytes());

		for (int i = 0; i < coordinates.size(); i++) {
			TpegCoordinates coordinate = coordinates.get(i);

			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LATITUDE, coordinate.getLatitude());
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_LONGITUDE, coordinate.getLongitude());
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_WGS84,
					attributes).getBytes());

			attributes.clear();
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR_TYPE, "&loc3_5;");

			// First coordinate use start name, else use end name
			if (i == 0) {
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR, travelTime.getStartName());
			} else {
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_DESCRIPTOR, travelTime.getEndName());
			}
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_LOCATION_DESCRIPTOR,
					attributes)
															.getBytes());
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_COORDINATES)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_LOCATION_CONTAINER)
														.getBytes());
	}
}
