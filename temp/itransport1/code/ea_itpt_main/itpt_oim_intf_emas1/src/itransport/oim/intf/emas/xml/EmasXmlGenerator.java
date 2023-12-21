package itransport.oim.intf.emas.xml;

import java.io.StringWriter;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import itransport.EMAS_VMS_Msg;
import itransport.EMAS_VMS_Page;

public class EmasXmlGenerator {
	private static Logger log = Logger.getLogger(EmasXmlGenerator.class);
	private static final int CAPACITY = 5000;

	private static final TransformerFactory FACTORY = TransformerFactory.newInstance();

	public static String generateXml(EMAS_VMS_Msg vmsMessage) {
		try {
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder;
			docBuilder = docFactory.newDocumentBuilder();
			Document doc = docBuilder.newDocument();
			doc.setXmlStandalone(true);

			Element rootElement = doc.createElement("MsgPageData");
			doc.appendChild(rootElement);

			Element displayMode = doc.createElement("displayMode");
			rootElement.appendChild(displayMode);
			displayMode.setTextContent(String.valueOf(vmsMessage.displayMode));

			Element toggleMode = doc.createElement("toggleMode");
			rootElement.appendChild(toggleMode);
			toggleMode.setTextContent(String.valueOf(vmsMessage.toggleMode));

			Element msgPriority = doc.createElement("msgPriority");
			rootElement.appendChild(msgPriority);
			msgPriority.setTextContent(String.valueOf(vmsMessage.msgPriority));

			Element pages = doc.createElement("PageDataSeq");
			rootElement.appendChild(pages);
			for (int i = 0; i < vmsMessage.pages.length; i++) {
				createPageDataElement(vmsMessage.pages[i], i + 1, doc, pages);
			}

			return convertToXmlString(doc);
		} catch (ParserConfigurationException e) {
			log.error("Error in generating XML", e);
			return "";
		}
	}

	private static void createPageDataElement(EMAS_VMS_Page page, int seqNo, Document doc, Element parentElement) {
		Element rootElement = doc.createElement("PageData");
		rootElement.setAttribute("seq", String.valueOf(seqNo));
		parentElement.appendChild(rootElement);

		Element pageMode = doc.createElement("pageMode");
		rootElement.appendChild(pageMode);
		pageMode.setTextContent(String.valueOf(page.pageMode));

		Element templateID = doc.createElement("templateID");
		rootElement.appendChild(templateID);
		templateID.setTextContent(String.valueOf(page.templateId));

		int numberOfPicto = detectNumberOfPicto(page.PicCode1, page.PicCode2, page.PicCode3, page.PicCode4,
				page.PicCode5);

		for (int i = 1; i <= numberOfPicto; i++) {
			switch (i) {
			case 1:
				createPictoElement(page.PicCode1, 1, doc, rootElement);
				break;
			case 2:
				createPictoElement(page.PicCode2, 2, doc, rootElement);
				break;
			case 3:
				createPictoElement(page.PicCode3, 3, doc, rootElement);
				break;
			case 4:
				createPictoElement(page.PicCode4, 4, doc, rootElement);
				break;
			case 5:
				createPictoElement(page.PicCode5, 5, doc, rootElement);
				break;
			}
		}

		Element toggleTime = doc.createElement("toggleTime");
		rootElement.appendChild(toggleTime);
		toggleTime.setTextContent(String.valueOf(page.toggleTime));

		Element lines = doc.createElement("LineTextDataSeq");
		rootElement.appendChild(lines);

		int numberOfLines = detectNumberOfLines(page.Line1, page.Line2, page.Line3, page.Line4, page.Line5, page.Line6);

		for (int i = 1; i <= numberOfLines; i++) {
			switch (i) {
			case 1:
				createLineTextElement(page.Line1, 1, page.LineColor1, doc, lines);
				break;
			case 2:
				createLineTextElement(page.Line2, 2, page.LineColor2, doc, lines);
				break;
			case 3:
				createLineTextElement(page.Line3, 3, page.LineColor3, doc, lines);
				break;
			case 4:
				createLineTextElement(page.Line4, 4, page.LineColor4, doc, lines);
				break;
			case 5:
				createLineTextElement(page.Line5, 5, page.LineColor5, doc, lines);
				break;
			case 6:
				createLineTextElement(page.Line6, 6, page.LineColor6, doc, lines);
				break;
			}
		}
	}

	private static void createPictoElement(short picto, int seqNo, Document doc, Element rootElement) {
		Element pictoID = doc.createElement("pictoID");
		pictoID.setAttribute("seq", String.valueOf(seqNo));
		pictoID.setTextContent(String.valueOf(picto));
		rootElement.appendChild(pictoID);
	}

	private static void createLineTextElement(String text, int seqNo, String color, Document doc,
			Element parentElement) {
		Element rootElement = doc.createElement("LineTextData");
		rootElement.setAttribute("seq", String.valueOf(seqNo));
		parentElement.appendChild(rootElement);

		Element colorMsg = doc.createElement("colorMsg");
		rootElement.appendChild(colorMsg);
		colorMsg.setTextContent(color);

		Element textMsg = doc.createElement("textMsg");
		rootElement.appendChild(textMsg);
		textMsg.setTextContent(text);
	}

	private static String convertToXmlString(Document doc) {
		String msg = "";
		try {
			Transformer transformer = FACTORY.newTransformer();

			DOMSource source = new DOMSource(doc);
			StreamResult result = new StreamResult(new StringWriter(CAPACITY));
			transformer.transform(source, result);

			msg = result.getWriter().toString();
		} catch (TransformerException tfe) {
			log.error("Error in convertToXmlString", tfe);
		}

		return msg;
	}

	private static int detectNumberOfLines(String line1, String line2, String line3, String line4, String line5,
			String line6) {
		int result = 0;

		if (line6.length() > 0) {
			result = 6;
		} else if (line5.length() > 0) {
			result = 5;
		} else if (line4.length() > 0) {
			result = 4;
		} else if (line3.length() > 0) {
			result = 3;
		} else if (line2.length() > 0) {
			result = 2;
		} else if (line1.length() > 0) {
			result = 1;
		}

		return result;
	}

	private static int detectNumberOfPicto(short picCode1, short picCode2, short picCode3, short picCode4,
			short picCode5) {
		int result = 0;

		if (picCode5 > 0) {
			result = 5;
		} else if (picCode4 > 0) {
			result = 4;
		} else if (picCode3 > 0) {
			result = 3;
		} else if (picCode2 > 0) {
			result = 2;
		} else if (picCode1 > 0) {
			result = 1;
		}

		return result;
	}
}
