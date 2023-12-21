package itransport.oim.oie.vms;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;

import itransport.utils.DB_Connection;

public class StVmsHandling {
	private static final String SQL_QUERY = "select page_flag, page_msg from GISDBO.GIS_ST_VMS where eqt_id = ?";

	private static final String MODE_FULL_GRAPHIC = "G";
	private static final String MODE_TEXT = "T";
	private static final String MODE_COMBINATION = "C";

	private static final int AVMS_MAX_CHAR = 10;
	private static final int AVMS_G_WIDTH = 72;
	private static final int AVMS_G_HEIGHT = 32;
	private static final int AVMS_T_WIDTH = 72;
	private static final int AVMS_T_HEIGHT = 35;

	private static final int EVMS_MAX_CHAR = 11;
	private static final int EVMS_PIC_CODE_WIDTH = 40;
	private static final int EVMS_PIC_CODE_HEIGHT = 40;
	private static final int EVMS_G_WIDTH = 144;
	private static final int EVMS_G_HEIGHT = 64;
	private static final int EVMS_T_WIDTH = 79;
	private static final int EVMS_T_HEIGHT = 35;
	private static final int EVMS_C_WIDTH = 119;
	private static final int EVMS_C_HEIGHT = 40;

	private static final int TMD_MAX_CHAR = 11;
	private static final int TMD_PIC_CODE_WIDTH = 32;
	private static final int TMD_PIC_CODE_HEIGHT = 32;
	private static final int TMD_G_WIDTH = 144;
	private static final int TMD_G_HEIGHT = 64;
	private static final int TMD_T_WIDTH = 79;
	private static final int TMD_T_HEIGHT = 35;
	private static final int TMD_C_WIDTH = 111;
	private static final int TMD_C_HEIGHT = 35;

	public static String getVmsRoadName(String equipId) {
		if (equipId.contains("_00_")) {
			return "FCT";
		} else if (equipId.contains("_01_")) {
			return "WVT";
		} else if (equipId.contains("_02_")) {
			return "SGT";
		} else {
			return "Undefined";
		}
	}

	private static void retrieveVmsMessageFromDB(String eqtId, ArrayList<String> pageFlags, ArrayList<String> pageMsgs)
			throws Exception {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement(SQL_QUERY);
			psmt.setString(1, eqtId);

			rs = psmt.executeQuery();
			if (rs.next()) {
				String[] pageFlagsFromDB = rs.getString("page_flag").split("/");
				String[] pageMsgsFromDB = rs.getString("page_msg").split("/");

				if (pageFlagsFromDB.length == pageMsgsFromDB.length) {
					pageFlags.addAll(Arrays.asList(pageFlagsFromDB));
					pageMsgs.addAll(Arrays.asList(pageMsgsFromDB));
				} else {
					throw new Exception("Mismatch between page_flag and page_msg: eqtId=" + eqtId + ", page_flag="
							+ rs.getString("page_flag") + ", page_msg=" + rs.getString("page_msg"));
				}

			} else {
				throw new Exception("Cannot find VMS Message for: " + eqtId);
			}
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(psmt);
			DB_Connection.close(conn);
		}
	}

	private static ArrayList<String> extractVmsMessages(String textList) {
		ArrayList<String> result = new ArrayList<String>();

		String[] temp = textList.split(Pattern.quote("|"), -1);
		for (int i = 0; i < temp.length; i++) {
			result.add(temp[i]);
		}

		return result;

	}

	private static ArrayList<Color> populateColors(Color color, int finalSize) {
		ArrayList<Color> result = new ArrayList<Color>();
		for (int i = 0; i < finalSize; i++) {
			result.add(color);
		}
		return result;
	}

	private static BufferedImage renderCombination(String type, String textList, int maxChar, int picHeight,
			int picWidth, int height, int width) {
		ArrayList<String> vmsMessages = extractVmsMessages(textList);
		int picCode = Integer.parseInt(vmsMessages.remove(0));

		BufferedImage image = ImageRenderer.createImage(height, width);
		Graphics2D g = image.createGraphics();

		try {
			ImageRenderer.renderStPicCode(g, type, picCode, picWidth, picHeight, width - picWidth, 0);

			int y = 3;
			for (int i = 0; i < vmsMessages.size(); i++) {
				String text = vmsMessages.get(i);

				ArrayList<Color> colors = populateColors(Color.yellow, text.length());

				ImageRenderer.renderText(g, text, colors, 5, 7, 2, 1, y, maxChar);
				y += 7 + 4;
			}
		} finally {
			g.dispose();
		}

		return image;
	}

	private static BufferedImage renderText(String textList, int maxChar, int height, int width) {
		ArrayList<String> vmsMessages = extractVmsMessages(textList);
		BufferedImage image = ImageRenderer.createImage(height, width);
		Graphics2D g = image.createGraphics();

		try {
			int y = 4;
			for (int i = 0; i < vmsMessages.size(); i++) {
				String text = vmsMessages.get(i);
				ArrayList<Color> colors = populateColors(Color.yellow, text.length());

				ImageRenderer.renderText(g, text, colors, 5, 7, 2, 1, y, maxChar);
				y += 7 + 4;
			}
		} finally {
			g.dispose();
		}

		return image;
	}

	private static BufferedImage renderFullGraphic(String type, int picCode, int height, int width) {
		BufferedImage image = ImageRenderer.createImage(height, width);
		Graphics2D g = image.createGraphics();

		try {
			ImageRenderer.renderStPicCode(g, type, picCode, width, height, 0, 0);
		} finally {
			g.dispose();
		}

		return image;
	}

	public static byte[] generateAvmsBitmap(String eqtId) throws Exception {
		ArrayList<String> pageFlags = new ArrayList<String>();
		ArrayList<String> pageMsgs = new ArrayList<String>();
		retrieveVmsMessageFromDB(eqtId, pageFlags, pageMsgs);

		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();
		for (int i = 0; i < pageFlags.size(); i++) {
			if (MODE_FULL_GRAPHIC.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderFullGraphic("AVMS", Integer.parseInt(pageMsgs.get(i)), AVMS_G_HEIGHT, AVMS_G_WIDTH));
			} else if (MODE_TEXT.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderText(pageMsgs.get(i), AVMS_MAX_CHAR, AVMS_T_HEIGHT, AVMS_T_WIDTH));
			} else {
				throw new Exception("Unknown pageFlags=" + pageFlags.get(i));
			}
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

	public static byte[] generateEvmsBitmap(String eqtId) throws Exception {
		ArrayList<String> pageFlags = new ArrayList<String>();
		ArrayList<String> pageMsgs = new ArrayList<String>();
		retrieveVmsMessageFromDB(eqtId, pageFlags, pageMsgs);

		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();
		for (int i = 0; i < pageFlags.size(); i++) {
			if (MODE_FULL_GRAPHIC.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderFullGraphic("EVMS", Integer.parseInt(pageMsgs.get(i)), EVMS_G_HEIGHT, EVMS_G_WIDTH));
			} else if (MODE_TEXT.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderText(pageMsgs.get(i), EVMS_MAX_CHAR, EVMS_T_HEIGHT, EVMS_T_WIDTH));
			} else if (MODE_COMBINATION.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderCombination("EVMS", pageMsgs.get(i), EVMS_MAX_CHAR, EVMS_PIC_CODE_HEIGHT,
						EVMS_PIC_CODE_WIDTH, EVMS_C_HEIGHT, EVMS_C_WIDTH));
			} else {
				throw new Exception("Unknown pageFlags=" + pageFlags.get(i));
			}
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

	public static byte[] generateTmdBitmap(String eqtId) throws Exception {
		ArrayList<String> pageFlags = new ArrayList<String>();
		ArrayList<String> pageMsgs = new ArrayList<String>();
		retrieveVmsMessageFromDB(eqtId, pageFlags, pageMsgs);

		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();
		for (int i = 0; i < pageFlags.size(); i++) {
			if (MODE_FULL_GRAPHIC.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderFullGraphic("TMD", Integer.parseInt(pageMsgs.get(i)), TMD_G_HEIGHT, TMD_G_WIDTH));
			} else if (MODE_TEXT.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderText(pageMsgs.get(i), TMD_MAX_CHAR, TMD_T_HEIGHT, TMD_T_WIDTH));
			} else if (MODE_COMBINATION.equalsIgnoreCase(pageFlags.get(i))) {
				images.add(renderCombination("TMD", pageMsgs.get(i), TMD_MAX_CHAR, TMD_PIC_CODE_HEIGHT,
						TMD_PIC_CODE_WIDTH, TMD_C_HEIGHT, TMD_C_WIDTH));
			} else {
				throw new Exception("Unknown pageFlags=" + pageFlags.get(i));
			}
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

//	public static void main(String args[]) throws Exception {
//
//		// ImageRenderer.stTmdPicCodeGraphics.put(3,ImageRenderer.convertToBitmapBytes(ImageIO.read(new
//		// File("C:/Documents and Settings/kokkuan.ang/Desktop/03.bmp"))));
//		// ImageRenderer.stTmdPicCodeGraphics.put(7,ImageRenderer.convertToBitmapBytes(ImageIO.read(new
//		// File("C:/Documents and Settings/kokkuan.ang/Desktop/07.bmp"))));
//
//		ArrayList<String> pageFlags = new ArrayList<String>();
//		ArrayList<String> pageMsgs = new ArrayList<String>();
//
//		// retrieveVmsMessageFromDB(eqtId, pageFlags, pageMsgs);
//		// pageFlags.add("C");
//		// pageFlags.add("G");
//		pageFlags.add("T");
//		pageFlags.add("T");
//		// pageMsgs.add("07|asd|asd|1234567890A");
//		// pageMsgs.add("03");
//		pageMsgs.add("asd|asd|123456");
//		pageMsgs.add("asd|asd|123456");
//
//		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();
//		for (int i = 0; i < pageFlags.size(); i++) {
//			if (MODE_FULL_GRAPHIC.equalsIgnoreCase(pageFlags.get(i))) {
//				images.add(renderFullGraphic("EVMS", Integer.parseInt(pageMsgs.get(i)), EVMS_G_HEIGHT, EVMS_G_WIDTH));
//			} else if (MODE_TEXT.equalsIgnoreCase(pageFlags.get(i))) {
//				images.add(renderText(pageMsgs.get(i), EVMS_MAX_CHAR, EVMS_T_HEIGHT, EVMS_T_WIDTH));
//			} else if (MODE_COMBINATION.equalsIgnoreCase(pageFlags.get(i))) {
//				images.add(renderCombination("EVMS",
//						pageMsgs.get(i),
//						EVMS_MAX_CHAR,
//						EVMS_PIC_CODE_HEIGHT,
//						EVMS_PIC_CODE_WIDTH,
//						EVMS_C_HEIGHT,
//						EVMS_C_WIDTH));
//			} else {
//				throw new Exception("Unknown pageFlags=" + pageFlags.get(i));
//			}
//		}
//
//		ImageIO.write(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1),
//				"bmp",
//				new File("C:/Documents and Settings/kokkuan.ang/Desktop/akk.bmp"));
//	}
}
