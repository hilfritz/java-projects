package itransport.oim.intf.tcs.xml;

import java.io.ByteArrayInputStream;
import java.text.SimpleDateFormat;

import javax.xml.parsers.DocumentBuilder;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XmlHelper {
	private static final SimpleDateFormat sdf = new SimpleDateFormat(
			"yyyy-MM-dd HH:mm:ss");

	public static long getDateInMilliseconds(String value) throws Exception {
		synchronized (sdf) {
			if (value != null) {
				return sdf.parse(value).getTime();
			} else {
				return 0;
			}
		}
	}

	public static Document extractXmlDocument(DocumentBuilder db,
			String xmlContents) throws Exception {
		db.reset();
		return db.parse(new ByteArrayInputStream(xmlContents.getBytes()));
	}

	public static String getTextValue(DocumentBuilder db, Element ele,
			String tagName) {
		String textVal = null;
		NodeList nl = ele.getElementsByTagName(tagName);
		if (nl != null && nl.getLength() > 0) {
			Element el = (Element) nl.item(0);

			Node node = el.getFirstChild();
			if (node != null) {
				textVal = node.getNodeValue();
			}
		}

		return textVal;
	}

	public static Element getElement(Element ele, String eleName) {
		Element el = null;
		NodeList nl = ele.getElementsByTagName(eleName);
		if (nl != null && nl.getLength() > 0) {
			el = (Element) nl.item(0);
		}

		return el;
	}

	public static Element getElement(NodeList nodeList, int index) {
		Element el = (Element) nodeList.item(index);
		return el;
	}

}
