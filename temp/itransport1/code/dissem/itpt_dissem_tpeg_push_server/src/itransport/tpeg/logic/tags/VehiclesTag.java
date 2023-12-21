package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class VehiclesTag {

	/**
	 * Generate the tag for TPEG vehicles
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @throws Exception
	 */
	public static
			void
			generateAccidentsVehiclesTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident)
																												throws Exception {

		int numberOfVehicles = incident.getNumOfVeh() == 0 ? 1 : incident.getNumOfVeh();

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_NUMBER_OF, "" + numberOfVehicles);
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_VEHICLES,
				attributes).getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_22;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_VEHICLE_PROBLEM,
				attributes).getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_TYPE, "&rtm1_255;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_VEHICLE_INFO,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_VEHICLES).getBytes());
	}

	/**
	 * Generate the tag for TPEG vehicles
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @throws Exception
	 */
	public static void generateVehiclesTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
											TpegIrTypeMapping irTypeMapping) throws Exception {

		int numberOfVehicles = incident.getNumOfVeh() == 0 ? 1 : incident.getNumOfVeh();

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_NUMBER_OF, "" + numberOfVehicles);
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_VEHICLES,
				attributes).getBytes());

		attributes.clear();

		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_VEHICLE_BREAKDOWN:
				switch (irTypeMapping.getIrSubType()) {
					case 0:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_12;");
						break;
					case 1:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_8;");
						break;
					case 2:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_255;");
						break;
					case 3:
					case 4:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_8;");
						break;
				}
				break;
			case TpegConstants.IR_TYPE_OBSTACLE:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_15;");
				break;
			case TpegConstants.IR_TYPE_UNATTENDED_VEHICLE:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_13;");
				break;
			case TpegConstants.IR_TYPE_FIRE:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_4;");
				break;
			case TpegConstants.IR_TYPE_REVERSE_FLOW:
				attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_PROBLEM, "&rtm3_7;");
				break;
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_VEHICLE_PROBLEM,
				attributes).getBytes());

		attributes.clear();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_VEHICLE_TYPE, "&rtm1_255;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_VEHICLE_INFO,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_VEHICLES).getBytes());
	}
}
