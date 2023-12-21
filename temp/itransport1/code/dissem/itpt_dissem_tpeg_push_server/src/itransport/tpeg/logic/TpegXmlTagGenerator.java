package itransport.tpeg.logic;

import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map.Entry;

/**
 * This class handle the generation of TPEG XML Tags
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegXmlTagGenerator {

	/**
	 * This method will return the attributes to be inserted into the tag.<br>
	 * If there is attribute, the output will consist of a starting space.<br>
	 * Example: attr1="val1" attr2="val2"
	 * 
	 * @param attributes
	 * @return
	 */
	private static String generateAttributes(HashMap<String, String> attributes) {
		if (attributes == null || attributes.size() == 0) {
			return "";
		} else {
			String output = "";

			for (Entry<String, String> attribute : attributes.entrySet()) {
				output += " " + attribute.getKey() + "=";
				output += "\"" + attribute.getValue() + "\"";
			}

			return output;
		}
	}

	/**
	 * Return Xml Start Tag.<br>
	 * isEndSingleLine will detemine whether to end the tag with /.<br>
	 * attributes will contains mapping of attributes to insert into XML tag.<br>
	 * Example: &lt;elementName attr1="val1" attr2="val2"&gt;
	 * 
	 * @param elementName
	 * @param attributes
	 * @param isEndSingleLine
	 * @return
	 */
	private static String
			getXmlStartTag(String elementName, HashMap<String, String> attributes, boolean isEndSingleLine) {
		if (isEndSingleLine) {
			return "<" + elementName + generateAttributes(attributes) + "/>\n";
		} else {
			return "<" + elementName + generateAttributes(attributes) + ">";
		}

	}

	/**
	 * Return Xml Start Tag with ending new line character.<br>
	 * Example: &lt;elementName attr1="val1" attr2="val2"&gt;
	 * 
	 * @param elementName
	 * @return
	 */
	public static String getXmlStartTagWithNewLine(String elementName, HashMap<String, String> attributes) {
		return getXmlStartTag(elementName, attributes, false) + "\n";
	}

	/**
	 * Return Xml Start Tag with ending new line character.<br>
	 * Example: &lt;/elementName&gt;
	 * 
	 * @param elementName
	 * @return
	 */
	public static String getXmlEndTag(String elementName) {
		return "</" + elementName + ">\n";
	}

	/**
	 * Return Xml tag with value.<br>
	 * Exmaple: &lt;elementName attr1="val1"
	 * attr2="val2"&gt;value&lt;/elementName&gt;
	 * 
	 * @param elementName
	 * @param elementValue
	 * @return
	 */
	public static String
			getXmlTagWithValue(String elementName, String elementValue, HashMap<String, String> attributes) {
		return getXmlStartTag(elementName, attributes, false) + elementValue + getXmlEndTag(elementName);
	}

	/**
	 * Return Xml tag with value.<br>
	 * Exmaple: &lt;elementName attr1="val1" attr2="val2"/&gt;
	 * 
	 * @param elementName
	 * @param elementValue
	 * @return
	 */
	public static String getXmlTagWithoutValue(String elementName, HashMap<String, String> attributes) {
		return getXmlStartTag(elementName, attributes, true);
	}

	/**
	 * Return the xml header tag
	 * 
	 * @return
	 */
	public static String getXmlHeader() {
		return TpegConstants.TPEG_TAG_HEADER;
	}

	/**
	 * Return a set of common tags for TPEG
	 * 
	 * @param currentDate
	 * @return
	 */
	public static String getXmlCommonTags(Date currentDate) {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_GENERATION_TIME, TpegUtil.getTpegTimeStamp(currentDate));

		return TpegConstants.TPEG_TAG_DOCTYPE
				+ getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_TPEG_DOCUMENT, attributes);
	}

	/**
	 * Return the xml footer tag
	 * 
	 * @return
	 */
	public static String getXmlFooter() {
		return getXmlEndTag(TpegConstants.TPEG_TAG_TPEG_DOCUMENT);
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
}
