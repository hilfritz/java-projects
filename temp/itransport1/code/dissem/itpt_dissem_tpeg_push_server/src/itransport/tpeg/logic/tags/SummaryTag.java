package itransport.tpeg.logic.tags;

import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class SummaryTag {
	/**
	 * Generate the tag for TPEG summary tag
	 * 
	 * @param byteArrayOutputStream
	 * @param summary
	 * @throws Exception
	 */
	public static void generateSummaryTag(ByteArrayOutputStream byteArrayOutputStream, String summary) throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_XML_LANGUAGE, "en");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithValue(TpegConstants.TPEG_TAG_SUMMARY,
				summary,
				attributes).getBytes());
	}
}
