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

import itransport.EMAS_VMS_Page;
import itransport.VmsTemplate;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.vms.template.EmasFgVmsTemplate;
import itransport.oim.oie.vms.template.EmasFgXmlHandling;
import itransport.oim.oie.vms.template.PictureTemplate;
import itransport.oim.oie.vms.template.TextLineTemplate;
import itransport.utils.DB_Connection;

public class EmasFgVmsHandling {
	private static Logger log = Logger.getLogger(EmasFgVmsHandling.class);
	private static HashMap<Integer, EmasFgVmsTemplate> emasVmsTemplates = new HashMap<Integer, EmasFgVmsTemplate>();

	private static final Color PURPLE = new Color(128, 0, 128);
	private static final int DIVIDER_SIZE = 1;

	public static void init() {
		try {
			VmsTemplate[] vmsTemplates = DB_VMS_Lib.retrieveEmasFgVmsTemplateConfig();

			for (VmsTemplate vmsTemplate : vmsTemplates) {
				EmasFgVmsTemplate emasVmsTemplate = new EmasFgVmsTemplate();
				EmasFgXmlHandling.populateFromXmlDocument(emasVmsTemplate, vmsTemplate);
				log.info("Added templateId=" + emasVmsTemplate.getId() + " to emasVmsTemplates");
				emasVmsTemplates.put(emasVmsTemplate.getId(), emasVmsTemplate);
			}
		} catch (Exception ex) {
			log.error("Error in fullgraphicvms.EmasFgVmsHandling.init", ex);
		}
	}

	public static String getVmsRoadName(String equipId) {
		String roadName = "";

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement(
					"select b.EWAY_NAME from GISDBO.GIS_VMS_ATTR a, EWAY_CONFIG b where a.EQT_ID = ? and a.EWAY_CODE = b.EWAY_CODE");

			psmt.setString(1, equipId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				roadName = rs.getString(1);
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

	private static ArrayList<Color> extractEmasFgVmsColors(String colorText) throws Exception {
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
				throw new Exception("Unknown EMAS FG VMS Color Code=" + c);
			}
			result.add(color);
		}

		return result;
	}

	private static void renderText(Graphics2D g, EMAS_VMS_Page page, EmasFgVmsTemplate pageTemplate, int lineNumber,
			String lineText, String lineColor) throws Exception {
		if (!isEmptyString(lineText)) {
			TextLineTemplate textTemplate = pageTemplate.getTextLines().get(lineNumber);
			if (textTemplate != null) {
				ImageRenderer.renderText(g, lineText, extractEmasFgVmsColors(lineColor), textTemplate.getWidth(),
						textTemplate.getHeight(), textTemplate.getCharSpacing(), textTemplate.getX(),
						textTemplate.getY(), textTemplate.getMaxChar());
			}
		}
	}

	private static void renderPicCode(Graphics2D g, EMAS_VMS_Page page, EmasFgVmsTemplate pageTemplate,
			int picCodeNumber, int picCode) {
		PictureTemplate pictureTemplate = pageTemplate.getPictures().get(picCodeNumber);
		if (pictureTemplate != null) {
			int finalPicCode;
			if (pictureTemplate.getCode() != null) {
				finalPicCode = pictureTemplate.getCode();
			} else {
				finalPicCode = picCode;
			}
			ImageRenderer.renderEmasFgPicCode(g, finalPicCode, pictureTemplate.getWidth(), pictureTemplate.getHeight(),
					pictureTemplate.getX(), pictureTemplate.getY());
		}
	}

	public static byte[] generateTtpBitmap(String eqt_id, EMAS_VMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EMAS_VMS_Page page : pages) {
			EmasFgVmsTemplate pageTemplate = emasVmsTemplates.get((int) page.templateId);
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

	public static byte[] generateTipBitmap(String eqt_id, EMAS_VMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EMAS_VMS_Page page : pages) {
			EmasFgVmsTemplate pageTemplate = emasVmsTemplates.get((int) page.templateId);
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

	public static byte[] generateTepBitmap(String eqt_id, EMAS_VMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EMAS_VMS_Page page : pages) {
			EmasFgVmsTemplate pageTemplate = emasVmsTemplates.get((int) page.templateId);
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

	public static byte[] generateTspBitmap(String eqt_id, EMAS_VMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EMAS_VMS_Page page : pages) {
			EmasFgVmsTemplate pageTemplate = emasVmsTemplates.get((int) page.templateId);
			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());

			Graphics2D g = pageImage.createGraphics();
			try {
				renderPicCode(g, page, pageTemplate, 1, page.PicCode1);
			} finally {
				g.dispose();
			}
			pageImages.add(pageImage);
		}

		return ImageRenderer.convertToBitmapBytes(
				ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(pageImages, DIVIDER_SIZE));
	}

	public static byte[] generateTicBitmap(String eqt_id, EMAS_VMS_Page[] pages) throws Exception {
		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
		for (EMAS_VMS_Page page : pages) {
			EmasFgVmsTemplate pageTemplate = emasVmsTemplates.get((int) page.templateId);
			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());

			Graphics2D g = pageImage.createGraphics();
			try {
				renderPicCode(g, page, pageTemplate, 1, page.PicCode1);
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
////		ImageRenderer.emasPicCodeGraphics.put(01,
////		ImageRenderer.convertToBitmapBytes(ImageIO.read(new
////		File("C:/Documents and Settings/kokkuan.ang/Desktop/1707.bmp"))));
////
////		Font loadedFont = Font.createFont(Font.TRUETYPE_FONT, new
////		File("C:/Documents and Settings/kokkuan.ang/Desktop/5x7_pixel_monospace.ttf"));
////		ImageRenderer.fiveBy7Font = loadedFont.deriveFont(16f);
////		ImageRenderer.tenBy14Font = loadedFont.deriveFont(32f);
//
//		ArrayList<BufferedImage> pageImages = new ArrayList<BufferedImage>();
//
//		VmsTemplate temp = new VmsTemplate();
//		temp.templateId = 901;
//		temp.noOfTextLines = 0;
//		temp.noOfPics = 1;
//		temp.mainPictoWidth = 48;
//		temp.mainPictoHeight = 48;
//		temp.vmsType = "TSP";
//		temp.display = true;
//		temp.templateDesc = "asdjkaskjd";
//		temp.content = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>"
//					 + "<template type=\"tsp\" id=\"901\" name=\"TSP (1 picto)\">"
//					 + "<size height=\"48\" width=\"48\" />"
//					 + "<background id=\"0\" />" + "<textlines>" + "</textlines>"
//					 + "<pictures>" + "<picture id=\"1\">"
//					 + "<size height=\"48\" width=\"48\" />"
//					 + "<position x=\"0\" y=\"0\" />" + "</picture>" + "</pictures>"
//					 + "</template>";
//
//		EmasFgVmsTemplate emasVmsTemplate = new EmasFgVmsTemplate();
//		EmasFgXmlHandling.populateFromXmlDocument(emasVmsTemplate, temp);
//		emasVmsTemplates.put(emasVmsTemplate.getId(), emasVmsTemplate);
//
//		EMAS_VMS_Page[] pages = new EMAS_VMS_Page[2];
//		pages[0] = new EMAS_VMS_Page();
//		pages[0].templateId = 901;
//		pages[0].PicCode1 = 1;
//		//pages[0].Line1 = "Accident at";
//		//pages[0].Line2 = "Bt Panjang Rd";
//		// pages[0].Line3 = "Bt Panjang Rd";
//		//pages[0].LineColor1 = "77777777077";
//		//pages[0].LineColor2 = "7707777777077";
//		// pages[0].LineColor3 = "7707777777077";
//
//		pages[1] = new EMAS_VMS_Page();
//		pages[1].templateId = 901;
//		pages[1].PicCode1 = 1;
//		//pages[1].Line1 = "Accident at";
//		//pages[1].Line2 = "Bt Panjang Rd";
//		//pages[1].LineColor1 = "77777777077";
//		//pages[1].LineColor2 = "7707777777077";
//
//		for (EMAS_VMS_Page page : pages) {
//			EmasFgVmsTemplate pageTemplate = emasVmsTemplates.get((int) page.templateId);
//			BufferedImage pageImage = ImageRenderer.createImage(pageTemplate.getHeight(), pageTemplate.getWidth());
//
//			Graphics2D g = pageImage.createGraphics();
//			try {
//				renderPicCode(g, page, pageTemplate, 1, page.PicCode1);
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
