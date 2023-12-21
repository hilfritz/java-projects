package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class VisibilityTag {

	/**
	 * Generate the tag for TPEG visibility
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	public static void generateVisibilityTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
												TpegIrTypeMapping irTypeMapping) throws Exception {

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_VISIBILITY,
				null).getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();

		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_WEATHER:
				switch (irTypeMapping.getIrSubType()) {
					case 0:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBSCURITY_PROBLEM, "&rtm17_1;");
						break;
					case 2:
					case 3:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBSCURITY_PROBLEM, "&rtm17_3;");
						break;
					case 4:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBSCURITY_PROBLEM, "&rtm17_255;");
						break;
					case 5:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBSCURITY_PROBLEM, "&rtm17_0;");
						break;
				}
				break;
		}
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_VISIBILITY_DISTANCE, "100");

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_OBSCURITY,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_VISIBILITY).getBytes());
	}
}
