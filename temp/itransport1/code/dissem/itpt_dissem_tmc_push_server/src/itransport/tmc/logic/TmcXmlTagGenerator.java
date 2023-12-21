package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;

/**
 * This class handle the generation of TMC XML Tags
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcXmlTagGenerator {
	/**
	 * Return Xml Start Tag.<br>
	 * Example: &lt;attributeName&gt;
	 * 
	 * @param attributeName
	 * @return
	 */
	private static String getXmlStartTag(String attributeName) {
		return "<" + attributeName + ">";
	}

	/**
	 * Return Xml Start Tag with ending new line character.<br>
	 * Example: &lt;attributeName&gt;
	 * 
	 * @param attributeName
	 * @return
	 */
	public static String getXmlStartTagWithNewLine(String attributeName) {
		return getXmlStartTag(attributeName) + "\n";
	}

	/**
	 * Return Xml Start Tag with ending new line character.<br>
	 * Example: &lt;/attributeName&gt;
	 * 
	 * @param attributeName
	 * @return
	 */
	public static String getXmlEndTag(String attributeName) {
		return "</" + attributeName + ">\n";
	}

	/**
	 * Return Xml tag with value.<br>
	 * Exmaple: &lt;attributeName&gt;value&lt;/attributeName&gt;
	 * 
	 * @param attributeName
	 * @param value
	 * @return
	 */
	public static String getXmlTagWithValue(String attributeName, String value) {
		return getXmlStartTag(attributeName) + value + getXmlEndTag(attributeName);
	}

	/**
	 * Return the xml header tag
	 * 
	 * @return
	 */
	public static String getXmlHeader() {
		return TmcConstants.TMC_TAG_HEADER;
	}

	/**
	 * Return a set of common tags for TMC
	 * 
	 * @param currentDate
	 * @return
	 */
	public static String getXmlCommonTags(Date currentDate) {
		return getXmlStartTagWithNewLine(TmcConstants.TMC_TAG_TMC_MESSAGE)
				+ getXmlTagWithValue(TmcConstants.TMC_TAG_PROVIDER, "LTA")
				+ getXmlTagWithValue(TmcConstants.TMC_TAG_TIMESTAMP, TmcUtil.getTimeStamp(currentDate))
				+ getXmlTagWithValue(TmcConstants.TMC_TAG_VERSION, "Version=1.0");
	}

	/**
	 * Return the xml footer tag
	 * 
	 * @return
	 */
	public static String getXmlFooter() {
		return getXmlEndTag(TmcConstants.TMC_TAG_TMC_MESSAGE);
	}

	/**
	 * Write the starting header
	 * 
	 * @param byteArrayOutputStream
	 * @param date
	 * @throws Exception
	 */
	public static void generateHeader(ByteArrayOutputStream byteArrayOutputStream, Date date) throws Exception {
		byteArrayOutputStream.write(getXmlHeader().getBytes());
		byteArrayOutputStream.write(getXmlCommonTags(date).getBytes());
	}

	/**
	 * Write the ending footer
	 * 
	 * @param byteArrayOutputStream
	 * @throws Exception
	 */
	public static void generateFooter(ByteArrayOutputStream byteArrayOutputStream) throws Exception {
		byteArrayOutputStream.write(getXmlFooter().getBytes());
	}

	/**
	 * Write Alert C tag
	 * 
	 * @param byteArrayOutputStream
	 * @param seqId
	 * @param updateClassId
	 * @param locationCode
	 * @param eventCode
	 * @param direction
	 * @param quantifier
	 * @throws Exception
	 */
	public static void
			generateAlertC(ByteArrayOutputStream byteArrayOutputStream, int seqId, String updateClassId,
							TmcLocationCode locationCode, String eventCode, String quantifier) throws Exception {
		byteArrayOutputStream.write(getXmlStartTagWithNewLine("AlertC").getBytes());

		byteArrayOutputStream.write(getXmlTagWithValue("SeqID", "" + seqId).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("UpdateClassID", updateClassId).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("LocationCode", "" + locationCode.getLocationCode()).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("EventCode", eventCode).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("Direction", "" + locationCode.getDirection()).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("Extent", "" + locationCode.getExtend()).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("Quantifier", quantifier).getBytes());

		byteArrayOutputStream.write(getXmlEndTag("AlertC").getBytes());
	}

	/**
	 * Write Cancellation Alert C tag
	 * 
	 * @param byteArrayOutputStream
	 * @param seqId
	 * @param updateClassId
	 * @param locationCode
	 * @param eventCode
	 * @param direction
	 * @param quantifier
	 * @throws Exception
	 */
	public static void generateCancellationAlertC(ByteArrayOutputStream byteArrayOutputStream, int seqId,
													String updateClassId, TmcLocationCode locationCode,
													String eventCode, String quantifier) throws Exception {
		byteArrayOutputStream.write(getXmlStartTagWithNewLine("AlertC").getBytes());

		byteArrayOutputStream.write(getXmlTagWithValue("SeqID", "" + seqId).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("UpdateClassID", updateClassId).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("LocationCode", "" + locationCode.getLocationCode()).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("EventCode", eventCode).getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("Direction", "").getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("Extent", "").getBytes());
		byteArrayOutputStream.write(getXmlTagWithValue("Quantifier", quantifier).getBytes());

		byteArrayOutputStream.write(getXmlEndTag("AlertC").getBytes());
	}
}
