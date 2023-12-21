package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class RoadConditionsTag {

	/**
	 * Generate the tag for TPEG road_conditions
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	public static void generateRoadConditionsTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
													TpegIrTypeMapping irTypeMapping) throws Exception {

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_ROAD_CONDITIONS,
				null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_GENERAL_MAGNITUDE, "&rtm31_255;");

		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_OBSTACLE:
				switch (irTypeMapping.getIrSubType()) {
					case 5:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm18_7;");
						break;
					case 6:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm18_3;");
						break;
				}
				break;
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_SURFACE,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_ROAD_CONDITIONS).getBytes());
	}
}
