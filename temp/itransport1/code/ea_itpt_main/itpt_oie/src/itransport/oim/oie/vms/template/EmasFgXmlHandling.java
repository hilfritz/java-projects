package itransport.oim.oie.vms.template;

import java.io.ByteArrayInputStream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import itransport.VmsTemplate;

public class EmasFgXmlHandling {
	private static Logger log = Logger.getLogger(EmasFgXmlHandling.class);
	private static int HEIGHT_INCREASE = 5;
	private static DocumentBuilder db;

	static {
		try {
			db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		} catch (Exception ex) {
			log.error("Error in EmasFgXmlHandling init", ex);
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
		TextLineTemplate emasTextLineTemplate = new TextLineTemplate();
		emasTextLineTemplate.setId(Integer.parseInt(rootElement.getAttribute("id")));
		emasTextLineTemplate.setAlign(rootElement.getAttribute("align"));
		emasTextLineTemplate.setHeight(Integer.parseInt(getElement(rootElement, "fontsize").getAttribute("height")));
		emasTextLineTemplate.setWidth(Integer.parseInt(getElement(rootElement, "fontsize").getAttribute("width")));
		emasTextLineTemplate.setCharSpacing(Integer.parseInt(getTextValue(rootElement, "characterspace")));
		emasTextLineTemplate.setX(Integer.parseInt(getElement(rootElement, "position").getAttribute("x")));
		emasTextLineTemplate.setY(Integer.parseInt(getElement(rootElement, "position").getAttribute("y")));
		emasTextLineTemplate.setMaxChar(Integer.parseInt(getTextValue(rootElement, "characters")));

		return emasTextLineTemplate;
	}

	private static PictureTemplate getPictureTemplate(Element rootElement) {
		PictureTemplate emasPictureTemplate = new PictureTemplate();
		emasPictureTemplate.setId(Integer.parseInt(rootElement.getAttribute("id")));
		emasPictureTemplate.setHeight(Integer.parseInt(getElement(rootElement, "size").getAttribute("height")));
		emasPictureTemplate.setWidth(Integer.parseInt(getElement(rootElement, "size").getAttribute("width")));
		emasPictureTemplate.setX(Integer.parseInt(getElement(rootElement, "position").getAttribute("x")));
		emasPictureTemplate.setY(Integer.parseInt(getElement(rootElement, "position").getAttribute("y")));

		String code = getTextValue(rootElement, "code");
		if (code != null) {
			emasPictureTemplate.setCode(Integer.valueOf(code));
		}

		return emasPictureTemplate;
	}

	public static void populateFromXmlDocument(EmasFgVmsTemplate emasVmsTemplate, VmsTemplate vmsTemplate)
			throws Exception {
		emasVmsTemplate.setId((int) vmsTemplate.templateId);
		emasVmsTemplate.setName(vmsTemplate.templateDesc);

		Element rootElement = extractXmlDocument(vmsTemplate.content).getDocumentElement();

		emasVmsTemplate.setHeight(Integer.parseInt(getElement(rootElement, "size").getAttribute("height")));
		emasVmsTemplate.setHeight(HEIGHT_INCREASE + emasVmsTemplate.getHeight());

		emasVmsTemplate.setWidth(Integer.parseInt(getElement(rootElement, "size").getAttribute("width")));
		emasVmsTemplate.setBackground(Integer.parseInt(getElement(rootElement, "background").getAttribute("id")));

		Element textLinesElement = getElement(rootElement, "textlines");
		NodeList textLines = textLinesElement.getElementsByTagName("textline");
		if (textLines.getLength() > 0) {
			for (int i = 0; i < textLines.getLength(); i++) {
				TextLineTemplate emasTextLineTemplate = getTextLineTemplate(getElement(textLines, i));
				emasVmsTemplate.getTextLines().put(emasTextLineTemplate.getId(), emasTextLineTemplate);
			}
		}

		Element picturesElement = getElement(rootElement, "pictures");
		NodeList pictures = picturesElement.getElementsByTagName("picture");
		if (pictures.getLength() > 0) {
			for (int i = 0; i < pictures.getLength(); i++) {
				PictureTemplate emasPictureTemplate = getPictureTemplate(getElement(pictures, i));
				emasVmsTemplate.getPictures().put(emasPictureTemplate.getId(), emasPictureTemplate);
			}
		}
	}

//	public static void main(String args[]) throws Exception {
//		// local testing of this class
//		VmsTemplate vmsTemplate = new VmsTemplate();
//		vmsTemplate.templateId = 103;
//		vmsTemplate.templateDesc = "TTP (1 Picto 30x30)";
//		vmsTemplate.content = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?><template type=\"ttp\" id=\"103\" name=\"TTP (1 Picto 30x30)\"><size height=\"64\" width=\"128\" /><background id=\"0\" /><textlines><textline id=\"1\" align=\"left\"><fontsize height=\"7\" width=\"5\" /><linespace></linespace><characterspace>2</characterspace><position x=\"0\" y=\"1\" /><characters>14</characters></textline><textline id=\"2\" align=\"left\"><fontsize height=\"7\" width=\"5\" /><linespace></linespace><characterspace>2</characterspace><position x=\"0\" y=\"12\" /><characters>14</characters></textline><textline id=\"3\" align=\"left\"><fontsize height=\"7\" width=\"5\" /><linespace></linespace><characterspace>2</characterspace><position x=\"0\" y=\"23\" /><characters>14</characters></textline><textline id=\"4\" align=\"left\"><fontsize height=\"7\" width=\"5\" /><linespace></linespace><characterspace>2</characterspace><position x=\"0\" y=\"34\" /><characters>18</characters></textline><textline id=\"5\" align=\"left\"><fontsize height=\"7\" width=\"5\" /><linespace></linespace><characterspace>2</characterspace><position x=\"0\" y=\"45\" /><characters>18</characters></textline><textline id=\"6\" align=\"left\"><fontsize height=\"7\" width=\"5\" /><linespace></linespace><characterspace>2</characterspace><position x=\"0\" y=\"56\" /><characters>18</characters></textline></textlines><pictures><picture id=\"1\"><size height=\"30\" width=\"30\" /><position x=\"98\" y=\"0\" /></picture></pictures></template>";
//
//		EmasFgVmsTemplate emasVmsTemplate = new EmasFgVmsTemplate();
//		populateFromXmlDocument(emasVmsTemplate, vmsTemplate);
//
//		System.out.println("emasVmsTemplate.getId()" + emasVmsTemplate.getId());
//		System.out.println("emasVmsTemplate.getBackground()" + emasVmsTemplate.getBackground());
//		System.out.println("emasVmsTemplate.getName()" + emasVmsTemplate.getName());
//		System.out.println("emasVmsTemplate.getWidth()" + emasVmsTemplate.getWidth());
//		System.out.println("emasVmsTemplate.getHeight()" + emasVmsTemplate.getHeight());
//
//		HashMap<Integer, TextLineTemplate> texts = emasVmsTemplate.getTextLines();
//		Iterator<TextLineTemplate> it = texts.values().iterator();
//		while (it.hasNext()) {
//			TextLineTemplate emasTextLineTemplate = it.next();
//			System.out.println("emasTextLineTemplate().getId()" + emasTextLineTemplate.getId());
//			System.out.println("emasTextLineTemplate.getAlign()" + emasTextLineTemplate.getAlign());
//			System.out.println("emasTextLineTemplate.getCharSpacing()" + emasTextLineTemplate.getCharSpacing());
//			System.out.println("emasTextLineTemplate.getHeight()" + emasTextLineTemplate.getHeight());
//			System.out.println("emasTextLineTemplate.getWidth()" + emasTextLineTemplate.getWidth());
//			System.out.println("emasTextLineTemplate.getX()" + emasTextLineTemplate.getX());
//			System.out.println("emasTextLineTemplate.getY()" + emasTextLineTemplate.getY());
//			System.out.println("emasTextLineTemplate.getMaxChar()" + emasTextLineTemplate.getMaxChar());
//		}
//
//		HashMap<Integer, PictureTemplate> pictures = emasVmsTemplate.getPictures();
//		Iterator<PictureTemplate> it2 = pictures.values().iterator();
//		while (it2.hasNext()) {
//			PictureTemplate emasPictureTemplate = it2.next();
//			System.out.println("emasPictureTemplate().getId()" + emasPictureTemplate.getId());
//			System.out.println("emasPictureTemplate().getHeight()" + emasPictureTemplate.getHeight());
//			System.out.println("emasPictureTemplate().getWidth()" + emasPictureTemplate.getWidth());
//			System.out.println("emasPictureTemplate().getX()" + emasPictureTemplate.getX());
//			System.out.println("emasPictureTemplate().getY()" + emasPictureTemplate.getY());
//			System.out.println("emasPictureTemplate().getCode()" + emasPictureTemplate.getCode());
//		}
//
//	}
}
