package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class ObstructionsTag {
	/**
	 * Generate the tag for TPEG obstructions tag
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	public static void generateObstructionsTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
												TpegIrTypeMapping irTypeMapping) throws Exception {

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_NUMBER_OF, "1");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_OBSTRUCTIONS,
				attributes).getBytes());

		PositionTag.generatePositionTag(byteArrayOutputStream, incident);

		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_VEHICLE_BREAKDOWN:
				VehiclesTag.generateVehiclesTag(byteArrayOutputStream, incident, irTypeMapping);
				break;
			case TpegConstants.IR_TYPE_OBSTACLE:
				switch (irTypeMapping.getIrSubType()) {
					case 0:
					case 1:
					case 2:
					case 3:
					case 4:
					case 7:
					case 8:
					case 9:
					case 10:
					case 11:
						ObjectTag.generateObjectTag(byteArrayOutputStream, incident, irTypeMapping);
						break;
					case 13:
						VehiclesTag.generateVehiclesTag(byteArrayOutputStream, incident, irTypeMapping);
						break;
				}
				break;
			case TpegConstants.IR_TYPE_UNATTENDED_VEHICLE:
			case TpegConstants.IR_TYPE_FIRE:
			case TpegConstants.IR_TYPE_REVERSE_FLOW:
				VehiclesTag.generateVehiclesTag(byteArrayOutputStream, incident, irTypeMapping);
				break;
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_OBSTRUCTIONS).getBytes());
	}
}
