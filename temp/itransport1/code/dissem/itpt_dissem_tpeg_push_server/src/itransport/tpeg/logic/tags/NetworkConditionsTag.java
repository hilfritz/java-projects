package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class NetworkConditionsTag {
	/**
	 * Generate the tag for TPEG network_conditions tag
	 * 
	 * @param byteArrayOutputStream
	 * @throws Exception
	 */
	public static void generateNetworkConditionsTag(ByteArrayOutputStream byteArrayOutputStream,
													boolean isPlannedRoadwork) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_NETWORK_CONDITIONS,
				null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_ROADWORKS, "&rtm50_255;");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_ROADWORKS,
				attributes).getBytes());

		attributes.clear();
		if (isPlannedRoadwork) {
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_CONDITION_STATUS, "&rtm47_13;");
		} else {
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_CONDITION_STATUS, "&rtm47_12;");
		}
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_CONDITION_STATUS,
				attributes).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_ROADWORKS).getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_NETWORK_CONDITIONS)
														.getBytes());
	}

	/**
	 * Generate the tag for TPEG network_conditions tag
	 * 
	 * @param byteArrayOutputStream
	 * @throws Exception
	 */
	public static void
			generateNetworkConditionsTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
											TpegIrTypeMapping irTypeMapping) throws Exception {
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_NETWORK_CONDITIONS,
				null)
														.getBytes());

		PositionTag.generatePositionTag(byteArrayOutputStream, incident);

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();

		if (irTypeMapping.getIrType() == TpegConstants.IR_TYPE_ROADBLOCK) {
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_RESTRICTION, "&rtm49_2;");
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_RESTRICTION,
					attributes).getBytes());
		} else if (irTypeMapping.getIrType() == TpegConstants.IR_TYPE_ROADWORK) {
			attributes.put(TpegConstants.TPEG_ATTRIBUTE_ROADWORKS, "&rtm50_255;");
			byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_ROADWORKS,
					attributes).getBytes());
		}

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_NETWORK_CONDITIONS)
														.getBytes());
	}
}
