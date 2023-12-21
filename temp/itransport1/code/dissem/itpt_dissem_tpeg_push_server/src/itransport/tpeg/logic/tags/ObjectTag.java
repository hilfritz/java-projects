package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class ObjectTag {

	/**
	 * Generate the tag for TPEG object
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	public static void generateObjectTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
											TpegIrTypeMapping irTypeMapping) throws Exception {

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_NUMBER_OF, "1");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_OBJECT,
				attributes).getBytes());

		attributes.clear();

		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_OBSTACLE:
				switch (irTypeMapping.getIrSubType()) {
					case 0:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm12_2;");
						break;
					case 1:
					case 2:
					case 3:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm12_18;");
						break;
					case 4:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm12_14;");
						break;
					case 7:
					case 8:
					case 9:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm12_255;");
						break;
					case 10:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm12_16;");
						break;
					case 11:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_OBJECT_PROBLEM, "&rtm12_18;");
						break;
				}
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_OBJECT_PROBLEM,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_OBJECT).getBytes());
	}
}
