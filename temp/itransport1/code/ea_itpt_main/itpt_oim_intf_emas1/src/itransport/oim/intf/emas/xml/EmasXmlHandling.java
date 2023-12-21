package itransport.oim.intf.emas.xml;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import itransport.EMAS_VMS_Msg;
import itransport.EMAS_VMS_Page;

public class EmasXmlHandling {
	private static Logger log = Logger.getLogger(EmasXmlHandling.class);
	private static DocumentBuilder db;

	static {
		try {
			db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private static Document extractXmlDocument(String xmlContents) throws Exception {
		db.reset();
		return db.parse(new ByteArrayInputStream(xmlContents.getBytes()));
	}

	private static String getTextValue(Element ele, String tagName) {
		String textVal = "";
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

	private static Element getElement(Element ele, String eleName) {
		Element el = null;
		NodeList nl = ele.getElementsByTagName(eleName);
		if (nl != null && nl.getLength() > 0) {
			el = (Element) nl.item(0);
		}

		return el;
	}

	private static Element getElement(NodeList nodeList, int index) {
		Element el = (Element) nodeList.item(index);
		return el;
	}

	private static String getText(Element rootElement) {
		return getTextValue(rootElement, "textMsg");
	}

	private static String getTextColor(Element rootElement) {
		return getTextValue(rootElement, "colorMsg");
	}

	private static EMAS_VMS_Page getPageData(Element rootElement) {
		EMAS_VMS_Page page = new EMAS_VMS_Page();

		page.pageMode = Short.parseShort(getTextValue(rootElement, "pageMode"));
		page.templateId = Short.parseShort(getTextValue(rootElement, "templateID"));
		page.toggleTime = Short.parseShort(getTextValue(rootElement, "toggleTime"));

		NodeList picCodes = rootElement.getElementsByTagName("pictoID");
		if (picCodes.getLength() > 0) {
			for (int i = 0; i < picCodes.getLength(); i++) {
				short picCode = -1;
				Node node = getElement(picCodes, i).getFirstChild();
				if (node != null) {
					picCode = Short.parseShort(node.getNodeValue());
				}
				int picCodeSeq = Integer.parseInt(getElement(picCodes, i).getAttribute("seq"));

				switch (picCodeSeq) {
				case 1:
					page.PicCode1 = picCode;
					break;
				case 2:
					page.PicCode2 = picCode;
					break;
				case 3:
					page.PicCode3 = picCode;
					break;
				case 4:
					page.PicCode4 = picCode;
					break;
				case 5:
					page.PicCode5 = picCode;
					break;
				default:
					log.warn("Should not have picCode " + picCodeSeq);
				}
			}
		} else {
			page.PicCode1 = -1;
			page.PicCode2 = -1;
			page.PicCode3 = -1;
			page.PicCode4 = -1;
			page.PicCode5 = -1;
		}

		Element textLinesElement = getElement(rootElement, "LineTextDataSeq");
		NodeList textLines = textLinesElement.getElementsByTagName("LineTextData");
		if (textLines.getLength() > 0) {
			for (int i = 0; i < textLines.getLength(); i++) {
				int textSeq = Integer.parseInt(getElement(textLines, i).getAttribute("seq"));
				String text = getText(getElement(textLines, i));
				String color = getTextColor(getElement(textLines, i));

				switch (textSeq) {
				case 1:
					page.Line1 = text;
					page.LineColor1 = color;
					break;
				case 2:
					page.Line2 = text;
					page.LineColor2 = color;
					break;
				case 3:
					page.Line3 = text;
					page.LineColor3 = color;
					break;
				case 4:
					page.Line4 = text;
					page.LineColor4 = color;
					break;
				case 5:
					page.Line5 = text;
					page.LineColor5 = color;
					break;
				case 6:
					page.Line6 = text;
					page.LineColor6 = color;
					break;
				default:
					log.warn("Should not have Line " + textSeq);
				}
			}
		}

		return page;
	}

	public static EMAS_VMS_Msg extractFromXmlDocument(String content) throws Exception {
		try {
			EMAS_VMS_Msg output = new EMAS_VMS_Msg();
			Element rootElement = extractXmlDocument(content).getDocumentElement();

			output.displayMode = Short.parseShort(getTextValue(rootElement, "displayMode"));
			output.toggleMode = Short.parseShort(getTextValue(rootElement, "toggleMode"));
			output.msgPriority = Short.parseShort(getTextValue(rootElement, "msgPriority"));

			Element textLinesElement = getElement(rootElement, "PageDataSeq");
			NodeList textLines = textLinesElement.getElementsByTagName("PageData");
			if (textLines.getLength() > 0) {
				ArrayList<EMAS_VMS_Page> buffer = new ArrayList<EMAS_VMS_Page>();
				for (int i = 0; i < textLines.getLength(); i++) {
					EMAS_VMS_Page page = getPageData(getElement(textLines, i));
					buffer.add(page);
				}
				output.pages = buffer.toArray(new EMAS_VMS_Page[0]);
			}

			return output;
		} catch (Exception ex) {
			log.error("Error in extractFromXmlDocument content=" + content);
			throw ex;
		}
	}

}
