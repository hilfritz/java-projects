package itransport.tpeg.logic.tags;

import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class OriginatorTag {
	/**
	 * Generate the tag for TPEG originator tag
	 * 
	 * @param byteArrayOutputStream
	 * @throws Exception
	 */
	public static void generateOriginatorTag(ByteArrayOutputStream byteArrayOutputStream) throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_COUNTRY, "SG");
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_ORIGINATOR_NAME, "LTA");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_ORIGINATOR,
				attributes).getBytes());
	}
}
