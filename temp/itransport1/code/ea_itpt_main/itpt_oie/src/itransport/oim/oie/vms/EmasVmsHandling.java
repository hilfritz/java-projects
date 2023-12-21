package itransport.oim.oie.vms;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

public class EmasVmsHandling {
	private static Logger log = Logger.getLogger(EmasVmsHandling.class);

	private static final int TTD_MAX_HEIGHT = 110;
	private static final int TTD_MAX_WIDTH = 107;
	private static final int TTD_MAX_CHAR = 15;
	private static final String TTD_SQL_QUERY = "select line1, line1a, line1b, dest1, time1, dest2, time2, dest3, time3, dest1a, time1a, dest2a, time2a, dest3a, time3a from gisdbo.GIS_VMS_ATTR where eqt_id = ? and TYPE = 'TTD'";
	private static final int TTD_SQL_NUM_COLS = 15;

	private static final int TED_MAX_HEIGHT = 71;
	private static final int TED_MAX_WIDTH = 44;
	private static final int TED_MAX_CHAR = 6;
	private static final String TED_SQL_QUERY = "select line1, line2, line3, line1a, line2a, line3a from gisdbo.GIS_VMS_ATTR where eqt_id = ? and TYPE = 'TED'";
	private static final int TED_SQL_NUM_COLS = 6;

	private static final int TID_MAX_HEIGHT = 49;
	private static final int TID_MAX_WIDTH = 158;
	private static final int TID_MAX_CHAR = 18;
	private static final String TID_SQL_QUERY = "select graphic_code, line1, line2, line1a, line2a from gisdbo.gis_vms_attr where eqt_id = ? and TYPE = 'TID'";
	private static final int TID_SQL_NUM_COLS = 5;
	private static final int TID_PIC_CODE_WIDTH = 30;
	private static final int TID_PIC_CODE_HEIGHT = 30;

	private static final int TMD_MAX_HEIGHT = 49;
	private static final int TMD_MAX_WIDTH = 158;
	private static final int TMD_MAX_CHAR = 18;
	private static final String TMD_SQL_QUERY = "select graphic_code, line1, line2, line1a, line2a from gisdbo.gis_vms_attr where eqt_id = ? and TYPE = 'TMD'";
	private static final int TMD_SQL_NUM_COLS = 5;
	private static final int TMD_PIC_CODE_WIDTH = 30;
	private static final int TMD_PIC_CODE_HEIGHT = 30;

	private static final Color LIGHT_GRAY = new Color(125, 125, 125);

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

	private static void setString(char[] textBuffer, String text, int index) {
		for (int i = 0; i < text.length(); i++, index++) {
			textBuffer[index] = text.charAt(i);
		}
	}

	private static String populateText(ArrayList<String> vmsMessages, char[] buffer, String prefix, String postfix) {
		Arrays.fill(buffer, ' ');
		setString(buffer, prefix, 0);
		setString(buffer, postfix, buffer.length - postfix.length());
		return String.valueOf(buffer);
	}

	private static ArrayList<String> generateTtdMessages(ArrayList<String> vmsMessages) {
		ArrayList<String> result = new ArrayList<String>();

		result.add(vmsMessages.get(0));
		result.add(vmsMessages.get(1));
		result.add(vmsMessages.get(2));

		char[] buffer = new char[TTD_MAX_CHAR];
		result.add(populateText(vmsMessages, buffer, vmsMessages.get(3), vmsMessages.get(4)));
		result.add(populateText(vmsMessages, buffer, vmsMessages.get(5), vmsMessages.get(6)));
		result.add(populateText(vmsMessages, buffer, vmsMessages.get(7), vmsMessages.get(8)));
		result.add(populateText(vmsMessages, buffer, vmsMessages.get(9), vmsMessages.get(10)));
		result.add(populateText(vmsMessages, buffer, vmsMessages.get(11), vmsMessages.get(12)));
		result.add(populateText(vmsMessages, buffer, vmsMessages.get(13), vmsMessages.get(14)));

		vmsMessages.clear();
		vmsMessages.addAll(result);
		return vmsMessages;
	}

	private static ArrayList<String> retrieveVmsMessageFromDB(String sqlQuery, String eqt_id, int numOfColumns)
			throws Exception {
		ArrayList<String> result = new ArrayList<String>();

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement(sqlQuery);
			psmt.setString(1, eqt_id);

			rs = psmt.executeQuery();
			if (rs.next()) {
				for (int i = 1; i <= numOfColumns; i++) {
					result.add(rs.getString(i));
				}
			} else {
				throw new Exception("Cannot find VMS Message for: " + eqt_id);
			}

			return result;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(psmt);
			DB_Connection.close(conn);
		}
	}

	private static ArrayList<Color> populateColors(Color color, int finalSize) {
		ArrayList<Color> result = new ArrayList<Color>();
		for (int i = 0; i < finalSize; i++) {
			result.add(color);
		}
		return result;
	}

	public static byte[] generateTtdBitmap(String eqt_id) throws Exception {
		ArrayList<String> vmsMessages = generateTtdMessages(
				retrieveVmsMessageFromDB(TTD_SQL_QUERY, eqt_id, TTD_SQL_NUM_COLS));
		BufferedImage image = ImageRenderer.createImage(TTD_MAX_HEIGHT, TTD_MAX_WIDTH);
		Graphics2D g = image.createGraphics();

		int y = 3;
		for (int i = 0; i < vmsMessages.size(); i++) {
			String text = vmsMessages.get(i);

			ArrayList<Color> colors = populateColors(Color.yellow, text.length());

			ImageRenderer.renderText(g, text, colors, 5, 7, 2, 1, y, TTD_MAX_CHAR);
			y += 7 + 4;

			if (i == 2 || i == 5) {
				y -= 1;
				ImageRenderer.renderHorizontalDivider(g, 1, LIGHT_GRAY, 0, y, TTD_MAX_WIDTH);
				y += 1 + 4;
			}
		}

		return ImageRenderer.convertToBitmapBytes(image);
	}

	public static byte[] generateTedBitmap(String eqt_id) throws Exception {
		ArrayList<String> vmsMessages = retrieveVmsMessageFromDB(TED_SQL_QUERY, eqt_id, TED_SQL_NUM_COLS);
		BufferedImage image = ImageRenderer.createImage(TED_MAX_HEIGHT, TED_MAX_WIDTH);
		Graphics2D g = image.createGraphics();

		int y = 3;
		for (int i = 0; i < vmsMessages.size(); i++) {
			String text = vmsMessages.get(i);

			ArrayList<Color> colors = populateColors(Color.yellow, text.length());

			ImageRenderer.renderText(g, text, colors, 5, 7, 2, 1, y, TED_MAX_CHAR);
			y += 7 + 4;

			if (i == 2) {
				y -= 1;
				ImageRenderer.renderHorizontalDivider(g, 1, LIGHT_GRAY, 0, y, TED_MAX_WIDTH);
				y += 1 + 4;
			}
		}

		return ImageRenderer.convertToBitmapBytes(image);
	}

	public static byte[] generateTidBitmap(String eqt_id) throws Exception {
		ArrayList<String> vmsMessages = retrieveVmsMessageFromDB(TID_SQL_QUERY, eqt_id, TID_SQL_NUM_COLS);
		BufferedImage image = ImageRenderer.createImage(TID_MAX_HEIGHT, TID_MAX_WIDTH);
		Graphics2D g = image.createGraphics();

		int picCode = Integer.parseInt(vmsMessages.remove(0));
		ImageRenderer.renderPicCode(g, "EMAS", picCode, TID_PIC_CODE_WIDTH, TID_PIC_CODE_HEIGHT, 0, 0);

		int y = 3;
		for (int i = 0; i < vmsMessages.size(); i++) {
			String text = vmsMessages.get(i);

			ArrayList<Color> colors = populateColors(Color.yellow, text.length());

			ImageRenderer.renderText(g, text, colors, 5, 7, 2, TID_PIC_CODE_WIDTH + 1, y, TID_MAX_CHAR);
			y += 7 + 4;

			if (i == 1) {
				y -= 1;
				ImageRenderer.renderHorizontalDivider(g, 1, LIGHT_GRAY, TID_PIC_CODE_WIDTH, y, TID_MAX_WIDTH);
				y += 1 + 4;
			}
		}

		return ImageRenderer.convertToBitmapBytes(image);
	}

	public static byte[] generateTmdBitmap(String eqt_id) throws Exception {
		ArrayList<String> vmsMessages = retrieveVmsMessageFromDB(TMD_SQL_QUERY, eqt_id, TMD_SQL_NUM_COLS);
		BufferedImage image = ImageRenderer.createImage(TMD_MAX_HEIGHT, TMD_MAX_WIDTH);
		Graphics2D g = image.createGraphics();

		int picCode = Integer.parseInt(vmsMessages.remove(0));
		ImageRenderer.renderPicCode(g, "EMAS", picCode, TMD_PIC_CODE_WIDTH, TMD_PIC_CODE_HEIGHT, 0, 0);

		int y = 3;
		for (int i = 0; i < vmsMessages.size(); i++) {
			String text = vmsMessages.get(i);

			ArrayList<Color> colors = populateColors(Color.yellow, text.length());

			ImageRenderer.renderText(g, text, colors, 5, 7, 2, TMD_PIC_CODE_WIDTH + 1, y, TMD_MAX_CHAR);
			y += 7 + 4;

			if (i == 1) {
				y -= 1;
				ImageRenderer.renderHorizontalDivider(g, 1, LIGHT_GRAY, TMD_PIC_CODE_WIDTH, y, TMD_MAX_WIDTH);
				y += 1 + 4;
			}
		}

		return ImageRenderer.convertToBitmapBytes(image);
	}

//	public static void main(String args[]) throws Exception {
//		ArrayList<String> vmsMessages = new ArrayList<String>();
//		vmsMessages.add("0");
//		vmsMessages.add("one1");
//		vmsMessages.add("two1");
//		vmsMessages.add("three1");
//		vmsMessages.add("four1");
//
//		BufferedImage image = ImageRenderer.createImage(TID_MAX_HEIGHT, TID_MAX_WIDTH);
//		Graphics2D g = image.createGraphics();
//
//		int picCode = Integer.parseInt(vmsMessages.remove(0));
//		ImageRenderer.renderPicCode(g, "EMAS", picCode, TID_PIC_CODE_WIDTH, TID_PIC_CODE_HEIGHT, 0, 0);
//
//		int y = 3;
//		for (int i = 0; i < vmsMessages.size(); i++) {
//			String text = vmsMessages.get(i);
//
//			ArrayList<Color> colors = populateColors(Color.yellow, text.length());
//
//			ImageRenderer.renderText(g, text, colors, 5, 7, 2, TID_PIC_CODE_WIDTH + 1, y, TID_MAX_CHAR);
//			y += 7 + 4;
//
//			if (i == 1) {
//				y -= 1;
//				ImageRenderer.renderHorizontalDivider(g, 1, LIGHT_GRAY, TID_PIC_CODE_WIDTH, y, TID_MAX_WIDTH);
//				y += 1 + 4;
//			}
//		}
//
//		ImageIO.write(image, "bmp", new File("C:/Documents and Settings/kokkuan.ang/Desktop/akk.bmp"));
//	}
}
