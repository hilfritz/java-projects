package itransport.oim.oie.vms;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.log4j.Logger;

import itransport.EAVMS_Page;
import itransport.PGSVMS_Page;
import itransport.VmsTemplate;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.vms.template.EaVmsTemplate;
import itransport.oim.oie.vms.template.EaXmlHandling;
import itransport.oim.oie.vms.template.PictureTemplate;
import itransport.oim.oie.vms.template.TextLineTemplate;
import itransport.utils.DB_Connection;
import itransportEA.LineTextData;

public class EaVmsHandling {
	private static Logger log = Logger.getLogger(EaVmsHandling.class);
	private static HashMap<Integer, EaVmsTemplate> eaVmsTemplates = new HashMap<Integer, EaVmsTemplate>();

	private static final Color AMBER = new Color(255, 126, 0);
	private static final Color PURPLE = new Color(128, 0, 128);
	private static final int DIVIDER_SIZE = 1;

	public static void init() {
		try {
			VmsTemplate[] vmsTemplates = DB_VMS_Lib.retrieveEaVmsTemplateConfig();

			for (VmsTemplate vmsTemplate : vmsTemplates) {
				EaVmsTemplate eaVmsTemplate = new EaVmsTemplate();
				EaXmlHandling.populateFromXmlDocument(eaVmsTemplate, vmsTemplate);
				log.info("Added templateId=" + eaVmsTemplate.getId() + " to eaVmsTemplates");
				eaVmsTemplates.put(eaVmsTemplate.getId(), eaVmsTemplate);
			}
		} catch (Exception ex) {
			log.error("Error in fullgraphicvms.EaVmsHandling.init", ex);
		}
	}

	public static String getVmsRoadName(String equipId) {
		String roadName = "";

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement("select EAC_CODE from GISDBO.GIS_EA_VMS where EQT_ID = ? and EAC_CODE > 0");

			psmt.setString(1, equipId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				roadName = "Corridor " + rs.getString(1);
			} else {
				roadName = "Undefined";
			}

		} catch (Exception ex) {
			log.error("Error in getting Road Name equipId=" + equipId, ex);
			roadName = "Undefined";
		} finally {
			DB_Connection.close(conn, psmt, rs);
		}

		return roadName;
	}

	private static boolean isEmptyString(String text) {
		return text == null || text.length() == 0;
	}

	private static ArrayList<Color> populateColors(ArrayList<Color> colors, int finalSize) {
		Color color = colors.get(0);
		int requiredNumberOfColors = finalSize - colors.size();
		for (int i = 0; i < requiredNumberOfColors; i++) {
			colors.add(color);
		}

		return colors;
	}

	private static ArrayList<Color> extractEaVmsColors(String colorText) throws Exception {
		ArrayList<Color> result = new ArrayList<Color>();

		for (int i = 0; i < colorText.length(); i++) {
			char c = colorText.charAt(i);
			Color color = null;
			switch (c) {
			case '0':
				color = Color.black;
				break;
			case '1':
				color = Color.blue;
				break;
			case '2':
				color = Color.green;
				break;
			case '3':
				color = Color.cyan;
				break;
			case '4':
				color = Color.red;
				break;
			case '5':
				color = PURPLE;
				break;
			case '6':
				color = Color.yellow;
				break;
			case '7':
				color = Color.white;
				break;
			default:
				throw new Exception("Unknown EA VMS Color Code=" + c);
			}
			result.add(color);
		}

		return result;
	}

	private static ArrayList<Color> extractPgsVmsColors(String colorText) throws Exception {
		ArrayList<Color> result = new ArrayList<Color>();

		for (int i = 0; i < colorText.length(); i++) {
			char c = colorText.charAt(i);
			Color color = null;
			switch (c) {
			case '0':
				color = Color.black;
				break;
			case '1':
				color = Color.red;
				break;
			case '2':
				color = Color.green;
				break;
			case '3':
				color = AMBER;
				break;
			default:
				throw new Exception("Unknown PGS VMS Color Code=" + c);
			}
			result.add(color);
		}

		return result;
	}

	private static void renderText(Graphics2D g, PGSVMS_Page page, EaVmsTemplate pageTemplate, int lineNumber,
			LineTextData lineData) throws Exception {
		if (!isEmptyString(lineData.textMsg)) {
			TextLineTemplate textTemplate = pageTemplate.getTextLines().get(lineNumber);
			if (textTemplate != null) {
				ImageRenderer.renderText(g, lineData.textMsg,
						populateColors(extractPgsVmsColors(lineData.colorMsg), lineData.textMsg.length()),
						textTemplate.getWidth(), textTemplate.getHeight(), textTemplate.getCharSpacing(),
						textTemplate.getX(), textTemplate.getY(), textTemplate.getMaxChar());
			}
		}
	}

	private static void renderText(Graphics2D g, EAVMS_Page page, EaVmsTemplate pageTemplate, int lineNumber,
			String lineText, String lineColor) throws Exception {
		if (!isEmptyString(lineText)) {
			TextLineTemplate textTemplate = pageTemplate.getTextLines().get(lineNumber);
			if (textTemplate != null) {
				ImageRenderer.renderText(g, lineText, extractEaVmsColors(lineColor), textTemplate.getWidth(),
						textTemplate.getHeight(), textTemplate.getCharSpacing(), textTemplate.getX(),
						textTemplate.getY(), textTemplate.getMaxChar());
			}
		}
	}

	private static void renderPicCode(Graphics2D g, EAVMS_Page page, EaVmsTemplate pageTemplate, int picCodeNumber,
			int picCode) {
		PictureTemplate pictureTemplate = pageTemplate.getPictures().get(picCodeNumber);
		if (pictureTemplate != null) {
			int finalPicCode;
			if (pictureTemplate.getCode() != null) {
				finalPicCode = pictureTemplate.getCode();
			} else {
				finalPicCode = picCode;
			}
			ImageRenderer.renderPicCode(g, "EA", finalPicCode, pictureTemplate.getWidth(), pictureTemplate.getHeight(),
					pictureTemplate.getX(), pictureTemplate.getY());
		}
	}

	public static byte[] generateCvmsBitmap(String eqt_id, EAVMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EAVMS_Page page : pages) {
			EaVmsTemplate pageTemplate = eaVmsTemplates.get((int) page.templateId);
			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());

			Graphics2D g = pageImage.createGraphics();
			try {
				renderText(g, page, pageTemplate, 1, page.Line1, page.LineColor1);
				renderText(g, page, pageTemplate, 2, page.Line2, page.LineColor2);
				renderText(g, page, pageTemplate, 3, page.Line3, page.LineColor3);
				renderText(g, page, pageTemplate, 4, page.Line4, page.LineColor4);
				renderText(g, page, pageTemplate, 5, page.Line5, page.LineColor5);
				renderText(g, page, pageTemplate, 6, page.Line6, page.LineColor6);

				renderPicCode(g, page, pageTemplate, 1, page.PicCode1);
				renderPicCode(g, page, pageTemplate, 2, page.PicCode2);
				renderPicCode(g, page, pageTemplate, 3, page.PicCode3);
				renderPicCode(g, page, pageTemplate, 4, page.PicCode4);
				renderPicCode(g, page, pageTemplate, 5, page.PicCode5);
			} finally {
				g.dispose();
			}
			pageImages.add(pageImage);
		}

		return ImageRenderer.convertToBitmapBytes(
				ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(pageImages, DIVIDER_SIZE));
	}

	public static byte[] generateRvmsBitmap(String eqt_id, EAVMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EAVMS_Page page : pages) {
			EaVmsTemplate pageTemplate = eaVmsTemplates.get((int) page.templateId);
			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());

			Graphics2D g = pageImage.createGraphics();
			try {
				renderText(g, page, pageTemplate, 1, page.Line1, page.LineColor1);
				renderText(g, page, pageTemplate, 2, page.Line2, page.LineColor2);
				renderText(g, page, pageTemplate, 3, page.Line3, page.LineColor3);
				renderText(g, page, pageTemplate, 4, page.Line4, page.LineColor4);
				renderText(g, page, pageTemplate, 5, page.Line5, page.LineColor5);
				renderText(g, page, pageTemplate, 6, page.Line6, page.LineColor6);

				renderPicCode(g, page, pageTemplate, 1, page.PicCode1);
				renderPicCode(g, page, pageTemplate, 2, page.PicCode2);
				renderPicCode(g, page, pageTemplate, 3, page.PicCode3);
				renderPicCode(g, page, pageTemplate, 4, page.PicCode4);
				renderPicCode(g, page, pageTemplate, 5, page.PicCode5);
			} finally {
				g.dispose();
			}
			pageImages.add(pageImage);
		}

		return ImageRenderer.convertToBitmapBytes(
				ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(pageImages, DIVIDER_SIZE));
	}

	public static byte[] generateVms1Bitmap(String eqt_id, PGSVMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (PGSVMS_Page page : pages) {
			EaVmsTemplate pageTemplate = eaVmsTemplates.get(10001);
			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());

			Graphics2D g = pageImage.createGraphics();
			try {
				renderText(g, page, pageTemplate, 1, EAVMSMsgHandling.convertPgsLineTextData(page.Line1));
				renderText(g, page, pageTemplate, 2, EAVMSMsgHandling.convertPgsLineTextData(page.Line2));
				renderText(g, page, pageTemplate, 3, EAVMSMsgHandling.convertPgsLineTextData(page.Line3));
				renderText(g, page, pageTemplate, 4, EAVMSMsgHandling.convertPgsLineTextData(page.Line4));
				renderText(g, page, pageTemplate, 5, EAVMSMsgHandling.convertPgsLineTextData(page.Line5));
				renderText(g, page, pageTemplate, 6, EAVMSMsgHandling.convertPgsLineTextData(page.Line6));
			} finally {
				g.dispose();
			}
			pageImages.add(pageImage);
		}

		return ImageRenderer.convertToBitmapBytes(
				ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(pageImages, DIVIDER_SIZE));
	}

	public static byte[] generateVms2Bitmap(String eqt_id, PGSVMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (PGSVMS_Page page : pages) {
			EaVmsTemplate pageTemplate = eaVmsTemplates.get(10002);
			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());

			Graphics2D g = pageImage.createGraphics();
			try {
				renderText(g, page, pageTemplate, 1, EAVMSMsgHandling.convertPgsLineTextData(page.Line1));
				renderText(g, page, pageTemplate, 2, EAVMSMsgHandling.convertPgsLineTextData(page.Line2));
				renderText(g, page, pageTemplate, 3, EAVMSMsgHandling.convertPgsLineTextData(page.Line3));
				renderText(g, page, pageTemplate, 4, EAVMSMsgHandling.convertPgsLineTextData(page.Line4));
				renderText(g, page, pageTemplate, 5, EAVMSMsgHandling.convertPgsLineTextData(page.Line5));
				renderText(g, page, pageTemplate, 6, EAVMSMsgHandling.convertPgsLineTextData(page.Line6));
			} finally {
				g.dispose();
			}
			pageImages.add(pageImage);
		}

		return ImageRenderer.convertToBitmapBytes(
				ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(pageImages, DIVIDER_SIZE));
	}

//	public static void main(String[] args) throws Exception {
//
//		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
//
//		VmsTemplate temp = new VmsTemplate();
//		temp.templateId = 511;
//		temp.noOfTextLines = 3;
//		temp.noOfPics = 5;
//		temp.mainPictoWidth = 20;
//		temp.mainPictoHeight = 40;
//		temp.vmsType = "CVMS";
//		temp.display = true;
//		temp.templateDesc = "asdjkaskjd";
//		temp.content = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>"
//						+ "<template type=\"CVMS\" id=\"511\" name=\"2 Incidents (BTW JUNCS)\">"
//						+ "<size height=\"40\" width=\"192\" />" + "<background id=\"0\" />" + "<textlines>"
//						+ "<textline id=\"1\">" + "<fontsize height=\"7\" width=\"5\" />" + "<linespace>23</linespace>"
//						+ "<characterspace>2</characterspace>" + "<position x=\"86\" y=\"2\" />"
//						+ "<characters>15</characters>" + "</textline>" + "<textline id=\"2\">"
//						+ "<fontsize height=\"7\" width=\"5\" />" + "<linespace>23</linespace>"
//						+ "<characterspace>2</characterspace>" + "<position x=\"86\" y=\"32\" />"
//						+ "<characters>15</characters>" + "</textline>" + "</textlines>" + "<pictures>"
//						+ "<picture id=\"1\">" + "<size height=\"20\" width=\"30\" />" + "<position x=\"3\" y=\"0\" />"
//						+ "</picture>" + "<picture id=\"2\">" + "<size height=\"20\" width=\"30\" />"
//						+ "<position x=\"33\" y=\"0\" />" + "</picture>" + "<picture id=\"3\">"
//						+ "<size height=\"20\" width=\"30\" />" + "<position x=\"3\" y=\"20\" />" + "</picture>"
//						+ "<picture id=\"4\">" + "<size height=\"20\" width=\"30\" />"
//						+ "<position x=\"33\" y=\"20\" />" + "</picture>" + "<picture id=\"5\">"
//						+ "<size height=\"40\" width=\"20\" />" + "<position x=\"63\" y=\"0\" />" + "</picture>"
//						+ "</pictures>" + "</template>";
//
//		EaVmsTemplate eaVmsTemplate = new EaVmsTemplate();
//		EaXmlHandling.populateFromXmlDocument(eaVmsTemplate, temp);
//		eaVmsTemplates.put(eaVmsTemplate.getId(), eaVmsTemplate);
//
//		EAVMS_Page[] pages = new EAVMS_Page[2];
//		pages[0] = new EAVMS_Page();
//		pages[0].templateId = 511;
//		pages[0].Line1 = "Accident at";
//		pages[0].Line2 = "Bt Panjang Rd";
//		// pages[0].Line3 = "Bt Panjang Rd";
//		pages[0].LineColor1 = "77777777077";
//		pages[0].LineColor2 = "7707777777077";
//		// pages[0].LineColor3 = "7707777777077";
//
//		pages[1] = new EAVMS_Page();
//		pages[1].templateId = 511;
//		pages[1].Line1 = "Accident at";
//		pages[1].Line2 = "Bt Panjang Rd";
//		pages[1].LineColor1 = "77777777077";
//		pages[1].LineColor2 = "7707777777077";
//
//		for (EAVMS_Page page : pages) {
//			EaVmsTemplate pageTemplate = eaVmsTemplates.get((int) page.templateId);
//			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());
//
//			Graphics2D g = pageImage.createGraphics();
//			try {
//				renderText(g, page, pageTemplate, 1, page.Line1, page.LineColor1);
//				renderText(g, page, pageTemplate, 2, page.Line2, page.LineColor2);
//				renderText(g, page, pageTemplate, 3, page.Line3, page.LineColor3);
//				renderText(g, page, pageTemplate, 4, page.Line4, page.LineColor4);
//				renderText(g, page, pageTemplate, 5, page.Line5, page.LineColor5);
//				renderText(g, page, pageTemplate, 6, page.Line6, page.LineColor6);
//
//				renderPicCode(g, page, pageTemplate, 1, page.PicCode1);
//				renderPicCode(g, page, pageTemplate, 2, page.PicCode2);
//				renderPicCode(g, page, pageTemplate, 3, page.PicCode3);
//				renderPicCode(g, page, pageTemplate, 4, page.PicCode4);
//				renderPicCode(g, page, pageTemplate, 5, page.PicCode5);
//			} finally {
//				g.dispose();
//			}
//			pageImages.add(pageImage);
//		}
//
//		ImageIO.write(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(pageImages, DIVIDER_SIZE),
//				"bmp",
//				new File("C:/Documents and Settings/kokkuan.ang/Desktop/akk.bmp"));
//	}
}
