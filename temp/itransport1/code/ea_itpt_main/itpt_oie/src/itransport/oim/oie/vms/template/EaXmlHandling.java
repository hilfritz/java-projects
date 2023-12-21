package itransport.oim.oie.vms.template;

import java.io.ByteArrayInputStream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import itransport.VmsTemplate;

public class EaXmlHandling {
	private static Logger log = Logger.getLogger(EaXmlHandling.class);
	private static int HEIGHT_INCREASE = 5;
	private static DocumentBuilder db;

	static {
		try {
			db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		} catch (Exception ex) {
			log.error("Error in EaXmlHandling init", ex);
		}
	}

	private static Document extractXmlDocument(String xmlContents) throws Exception {
		db.reset();
		return db.parse(new ByteArrayInputStream(xmlContents.getBytes()));
	}

	private static String getTextValue(Element ele, String tagName) {
		String textVal = null;
		NodeList nl = ele.getElementsByTagName(tagName);
		if (nl != null && nl.getLength() > 0) {
			Element el = (Element) nl.item(0);
			textVal = el.getFirstChild().getNodeValue();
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

	private static TextLineTemplate getTextLineTemplate(Element rootElement) {
		TextLineTemplate eaTextLineTemplate = new TextLineTemplate();
		eaTextLineTemplate.setId(Integer.parseInt(rootElement.getAttribute("id")));
		eaTextLineTemplate.setHeight(Integer.parseInt(getElement(rootElement, "fontsize").getAttribute("height")));
		eaTextLineTemplate.setWidth(Integer.parseInt(getElement(rootElement, "fontsize").getAttribute("width")));
		eaTextLineTemplate.setCharSpacing(Integer.parseInt(getTextValue(rootElement, "characterspace")));
		eaTextLineTemplate.setX(Integer.parseInt(getElement(rootElement, "position").getAttribute("x")));
		eaTextLineTemplate.setY(Integer.parseInt(getElement(rootElement, "position").getAttribute("y")));
		eaTextLineTemplate.setMaxChar(Integer.parseInt(getTextValue(rootElement, "characters")));

		return eaTextLineTemplate;
	}

	private static PictureTemplate getPictureTemplate(Element rootElement) {
		PictureTemplate eaPictureTemplate = new PictureTemplate();
		eaPictureTemplate.setId(Integer.parseInt(rootElement.getAttribute("id")));
		eaPictureTemplate.setHeight(Integer.parseInt(getElement(rootElement, "size").getAttribute("height")));
		eaPictureTemplate.setWidth(Integer.parseInt(getElement(rootElement, "size").getAttribute("width")));
		eaPictureTemplate.setX(Integer.parseInt(getElement(rootElement, "position").getAttribute("x")));
		eaPictureTemplate.setY(Integer.parseInt(getElement(rootElement, "position").getAttribute("y")));

		String code = getTextValue(rootElement, "code");
		if (code != null) {
			eaPictureTemplate.setCode(Integer.valueOf(code));
		}

		return eaPictureTemplate;
	}

	public static void populateFromXmlDocument(EaVmsTemplate eaVmsTemplate, VmsTemplate vmsTemplate) throws Exception {
		eaVmsTemplate.setId((int) vmsTemplate.templateId);
		eaVmsTemplate.setName(vmsTemplate.templateDesc);

		Element rootElement = extractXmlDocument(vmsTemplate.content).getDocumentElement();

		eaVmsTemplate.setHeight(Integer.parseInt(getElement(rootElement, "size").getAttribute("height")));
		eaVmsTemplate.setHeight(HEIGHT_INCREASE + eaVmsTemplate.getHeight());

		eaVmsTemplate.setWidth(Integer.parseInt(getElement(rootElement, "size").getAttribute("width")));
		eaVmsTemplate.setBackground(Integer.parseInt(getElement(rootElement, "background").getAttribute("id")));

		Element textLinesElement = getElement(rootElement, "textlines");
		NodeList textLines = textLinesElement.getElementsByTagName("textline");
		if (textLines.getLength() > 0) {
			for (int i = 0; i < textLines.getLength(); i++) {
				TextLineTemplate eaTextLineTemplate = getTextLineTemplate(getElement(textLines, i));
				eaVmsTemplate.getTextLines().put(eaTextLineTemplate.getId(), eaTextLineTemplate);
			}
		}

		Element picturesElement = getElement(rootElement, "pictures");
		NodeList pictures = picturesElement.getElementsByTagName("picture");
		if (pictures.getLength() > 0) {
			for (int i = 0; i < pictures.getLength(); i++) {
				PictureTemplate eaPictureTemplate = getPictureTemplate(getElement(pictures, i));
				eaVmsTemplate.getPictures().put(eaPictureTemplate.getId(), eaPictureTemplate);
			}
		}
	}

//	public static void main(String args[]) throws Exception {
//		// local testing of this class
//		VmsTemplate vmsTemplate = new VmsTemplate();
//		vmsTemplate.templateId = 4;
//		vmsTemplate.templateDesc = "RVMS-Incident Msg with Warning Lights";
//		vmsTemplate.content = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?> "
//								+ "<template type=\"RVMS\" id=\"4\" name=\"Incident Msg with Warning Lights\"> "
//								+ "<size height=\"64\" width=\"128\" /> "
//								+ "<background id=\"0\" /> "
//								+ "<textlines> "
//								+ "<textline id=\"1\" editable=\"false\"><fontsize height=\"7\" width=\"5\" /><linespace>23</linespace><characterspace>2</characterspace><position x=\"1\" y=\"2\" /><characters>15</characters></textline>"
//								+ "</textlines> " + "<pictures> " + "</pictures> " + "</template>";
//
//		EaVmsTemplate eaVmsTemplate = new EaVmsTemplate();
//		populateFromXmlDocument(eaVmsTemplate, vmsTemplate);
//
//		System.out.println("eaVmsTemplate.getId()" + eaVmsTemplate.getId());
//		System.out.println("eaVmsTemplate.getBackground()" + eaVmsTemplate.getBackground());
//		System.out.println("eaVmsTemplate.getName()" + eaVmsTemplate.getName());
//		System.out.println("eaVmsTemplate.getWidth()" + eaVmsTemplate.getWidth());
//		System.out.println("eaVmsTemplate.getHeight()" + eaVmsTemplate.getHeight());
//
//		HashMap<Integer, TextLineTemplate> texts = eaVmsTemplate.getTextLines();
//		Iterator<TextLineTemplate> it = texts.values().iterator();
//		while (it.hasNext()) {
//			TextLineTemplate eaTextLineTemplate = it.next();
//			System.out.println("eaTextLineTemplate().getId()" + eaTextLineTemplate.getId());
//			System.out.println("eaTextLineTemplate.getCharSpacing()" + eaTextLineTemplate.getCharSpacing());
//			System.out.println("eaTextLineTemplate.getHeight()" + eaTextLineTemplate.getHeight());
//			System.out.println("eaTextLineTemplate.getWidth()" + eaTextLineTemplate.getWidth());
//			System.out.println("eaTextLineTemplate.getX()" + eaTextLineTemplate.getX());
//			System.out.println("eaTextLineTemplate.getY()" + eaTextLineTemplate.getY());
//			System.out.println("eaTextLineTemplate.getMaxChar()" + eaTextLineTemplate.getMaxChar());
//		}
//
//		HashMap<Integer, PictureTemplate> pictures = eaVmsTemplate.getPictures();
//		Iterator<PictureTemplate> it2 = pictures.values().iterator();
//		while (it2.hasNext()) {
//			PictureTemplate eaPictureTemplate = it2.next();
//			System.out.println("eaPictureTemplate().getId()" + eaPictureTemplate.getId());
//			System.out.println("eaPictureTemplate().getHeight()" + eaPictureTemplate.getHeight());
//			System.out.println("eaPictureTemplate().getWidth()" + eaPictureTemplate.getWidth());
//			System.out.println("eaPictureTemplate().getX()" + eaPictureTemplate.getX());
//			System.out.println("eaPictureTemplate().getY()" + eaPictureTemplate.getY());
//			System.out.println("eaPictureTemplate().getCode()" + eaPictureTemplate.getCode());
//		}
//
//	}
}
