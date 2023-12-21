package itransport.oim.oie.intf.emas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.log4j.Logger;

import itransport.EMAS_VMS_Detail;
import itransport.EMAS_VMS_Msg;
import itransport.EMAS_VMS_Page;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.utils.DB_Connection;

public class EMAS_VMS_Handling {
	private static Logger log = Logger.getLogger(EMAS_VMS_Handling.class);
	private static String DELETE_VMS_SQL = "DELETE dbo.EMAS_VMS_MESSAGE WHERE EQT_ID = ?";
	private static String INSERT_VMS_SQL = "INSERT INTO dbo.EMAS_VMS_MESSAGE "
			+ "(EQT_ID,DISPLAYMODE,TOGGLEMODE,MSGPRIORITY,PAGEMODE,TEMPLATE,TOGGLETIME,LINE1,LINE2,LINE3,LINE4,LINE5,LINE6,COLOR1,COLOR2,COLOR3,COLOR4,COLOR5,COLOR6,PICCODE1,PICCODE2,PICCODE3,PICCODE4,PICCODE5) "
			+ "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	// private static String PAGE_DELIMITER = "/";
	private static String PAGE_DELIMITER = "~";

	public static int updateVms(String equipmentId, EMAS_VMS_Msg vmsMsg) {
		int ret;
		Connection conn = null;
		PreparedStatement psmt = null;
		try {
			conn = DB_Connection.getOperationConnection(false);

			psmt = conn.prepareStatement(DELETE_VMS_SQL);
			psmt.setString(1, equipmentId);
			psmt.executeUpdate();
			DB_Connection.close(psmt);

			psmt = conn.prepareStatement(INSERT_VMS_SQL);

			int i = 1;
			psmt.setString(i++, equipmentId);

			psmt.setShort(i++, vmsMsg.displayMode);
			psmt.setShort(i++, vmsMsg.toggleMode);
			psmt.setShort(i++, vmsMsg.msgPriority);

			psmt.setString(i++, pageModeWithDelimiter(vmsMsg.pages));
			psmt.setString(i++, templateWithDelimiter(vmsMsg.pages));
			psmt.setString(i++, toggleTimeWithDelimiter(vmsMsg.pages));

			psmt.setString(i++, line1WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, line2WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, line3WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, line4WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, line5WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, line6WithDelimiter(vmsMsg.pages));

			psmt.setString(i++, color1WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, color2WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, color3WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, color4WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, color5WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, color6WithDelimiter(vmsMsg.pages));

			psmt.setString(i++, picCode1WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, picCode2WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, picCode3WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, picCode4WithDelimiter(vmsMsg.pages));
			psmt.setString(i++, picCode5WithDelimiter(vmsMsg.pages));

			int count = psmt.executeUpdate();
			DB_Connection.commit(conn);

			if (count > 0) {
				ret = GlobalVars.RETURN_SUCCESS;
			} else {
				ret = GlobalVars.RETURN_FAILED;
			}
		} catch (Exception ex) {
			log.error("Error in updateVms, equipmentId=" + equipmentId, ex);
			DB_Connection.rollback(conn);
			ret = GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(psmt);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}

		return ret;
	}

	public static EMAS_VMS_Detail getVmsDetail(String equipId) {
		EMAS_VMS_Detail output = new EMAS_VMS_Detail();
		output.equipId = equipId;
		output.tagging = TaggingHandling.getTag(equipId).tagging;
		populateVmsStatus(output);
		populateVmsMessage(output);

		return output;
	}

	public static EMAS_VMS_Detail populateVmsDetail(String equipId, EMAS_VMS_Msg vmsMsg) {
		EMAS_VMS_Detail output = new EMAS_VMS_Detail();
		output.equipId = equipId;
		output.tagging = TaggingHandling.getTag(equipId).tagging;
		output.message = vmsMsg;
		populateVmsStatus(output);

		return output;
	}

	private static void populateVmsStatus(EMAS_VMS_Detail data) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement(
					"select status, DIMMING_LEVEL, DIMMING_MODE from gisdbo.GIS_VMS_ATTR where eqt_id = ?");
			psmt.setString(1, data.equipId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				data.status = rs.getShort("status");
				data.dimLvl = rs.getShort("DIMMING_LEVEL");
				data.dimMode = rs.getShort("DIMMING_MODE");
			} else {
				log.error("Unable to retrieve status for equipId=" + data.equipId);
			}
		} catch (Exception ex) {
			log.error("Error in populateVmsStatus", ex);
		} finally {
			DB_Connection.close(conn, psmt, rs);
		}
	}

	private static void populateVmsMessage(EMAS_VMS_Detail output) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement(
					"select DISPLAYMODE, TOGGLEMODE, MSGPRIORITY, PAGEMODE, TEMPLATE, TOGGLETIME, LINE1, LINE2, LINE3, LINE4, LINE5, LINE6,COLOR1, COLOR2, COLOR3, COLOR4, COLOR5, COLOR6, PICCODE1, PICCODE2, PICCODE3, PICCODE4, PICCODE5 from dbo.EMAS_VMS_MESSAGE where eqt_id = ?");
			psmt.setString(1, output.equipId);
			rs = psmt.executeQuery();

			output.message = new EMAS_VMS_Msg();
			if (rs.next()) {
				output.message.displayMode = rs.getShort("DISPLAYMODE");
				output.message.toggleMode = rs.getShort("TOGGLEMODE");
				output.message.msgPriority = rs.getShort("MSGPRIORITY");

				String pageMode = rs.getString("PAGEMODE");
				String template = rs.getString("TEMPLATE");
				String toogleTime = rs.getString("TOGGLETIME");
				String line1 = rs.getString("LINE1");
				String line2 = rs.getString("LINE2");
				String line3 = rs.getString("LINE3");
				String line4 = rs.getString("LINE4");
				String line5 = rs.getString("LINE5");
				String line6 = rs.getString("LINE6");
				String color1 = rs.getString("COLOR1");
				String color2 = rs.getString("COLOR2");
				String color3 = rs.getString("COLOR3");
				String color4 = rs.getString("COLOR4");
				String color5 = rs.getString("COLOR5");
				String color6 = rs.getString("COLOR6");
				String piccode1 = rs.getString("PICCODE1");
				String piccode2 = rs.getString("PICCODE2");
				String piccode3 = rs.getString("PICCODE3");
				String piccode4 = rs.getString("PICCODE4");
				String piccode5 = rs.getString("PICCODE5");

				pageMode = pageMode == null ? "" : pageMode;
				template = template == null ? "" : template;
				toogleTime = toogleTime == null ? "" : toogleTime;
				line1 = line1 == null ? "" : line1;
				line2 = line2 == null ? "" : line2;
				line3 = line3 == null ? "" : line3;
				line4 = line4 == null ? "" : line4;
				line5 = line5 == null ? "" : line5;
				line6 = line6 == null ? "" : line6;
				color1 = color1 == null ? "" : color1;
				color2 = color2 == null ? "" : color2;
				color3 = color3 == null ? "" : color3;
				color4 = color4 == null ? "" : color4;
				color5 = color5 == null ? "" : color5;
				color6 = color6 == null ? "" : color6;
				piccode1 = piccode1 == null ? "" : piccode1;
				piccode2 = piccode2 == null ? "" : piccode2;
				piccode3 = piccode3 == null ? "" : piccode3;
				piccode4 = piccode4 == null ? "" : piccode4;
				piccode5 = piccode5 == null ? "" : piccode5;

				int numOfPage = pageMode.split(PAGE_DELIMITER, -1).length;
				output.message.pages = new EMAS_VMS_Page[numOfPage];

				for (int i = 0; i < numOfPage; i++) {
					output.message.pages[i] = new EMAS_VMS_Page();
					output.message.pages[i].pageMode = Short.parseShort(pageMode.split(PAGE_DELIMITER, -1)[i]);
					output.message.pages[i].templateId = Short.parseShort(template.split(PAGE_DELIMITER, -1)[i]);
					output.message.pages[i].toggleTime = Short.parseShort(toogleTime.split(PAGE_DELIMITER, -1)[i]);

					output.message.pages[i].PicCode1 = Short.parseShort(piccode1.split(PAGE_DELIMITER, -1)[i]);
					output.message.pages[i].PicCode2 = Short.parseShort(piccode2.split(PAGE_DELIMITER, -1)[i]);
					output.message.pages[i].PicCode3 = Short.parseShort(piccode3.split(PAGE_DELIMITER, -1)[i]);
					output.message.pages[i].PicCode4 = Short.parseShort(piccode4.split(PAGE_DELIMITER, -1)[i]);
					output.message.pages[i].PicCode5 = Short.parseShort(piccode5.split(PAGE_DELIMITER, -1)[i]);

					output.message.pages[i].Line1 = line1.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].Line2 = line2.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].Line3 = line3.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].Line4 = line4.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].Line5 = line5.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].Line6 = line6.split(PAGE_DELIMITER, -1)[i];

					output.message.pages[i].LineColor1 = color1.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].LineColor2 = color2.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].LineColor3 = color3.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].LineColor4 = color4.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].LineColor5 = color5.split(PAGE_DELIMITER, -1)[i];
					output.message.pages[i].LineColor6 = color6.split(PAGE_DELIMITER, -1)[i];
				}

			} else {
				log.error("Unable to retrieve status for equipId=" + output.equipId);
			}
		} catch (Exception ex) {
			log.error("Error in populateVmsMessage", ex);
		} finally {
			DB_Connection.close(conn, psmt, rs);
		}
	}

	private static String constructWithDelimiter(ArrayList<String> values) {
		StringBuilder buffer = new StringBuilder();

		Iterator<String> it = values.iterator();
		while (it.hasNext()) {
			buffer.append(it.next());
			if (it.hasNext()) {
				buffer.append(PAGE_DELIMITER);
			}
		}

		return buffer.toString();
	}

	private static String pageModeWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.pageMode));
		}
		return constructWithDelimiter(buffer);
	}

	private static String templateWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.templateId));
		}
		return constructWithDelimiter(buffer);
	}

	private static String toggleTimeWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.toggleTime));
		}
		return constructWithDelimiter(buffer);
	}

	private static String line1WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.Line1));
		}
		return constructWithDelimiter(buffer);
	}

	private static String line2WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.Line2));
		}
		return constructWithDelimiter(buffer);
	}

	private static String line3WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.Line3));
		}
		return constructWithDelimiter(buffer);
	}

	private static String line4WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.Line4));
		}
		return constructWithDelimiter(buffer);
	}

	private static String line5WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.Line5));
		}
		return constructWithDelimiter(buffer);
	}

	private static String line6WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.Line6));
		}
		return constructWithDelimiter(buffer);
	}

	private static String color1WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.LineColor1));
		}
		return constructWithDelimiter(buffer);
	}

	private static String color2WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.LineColor2));
		}
		return constructWithDelimiter(buffer);
	}

	private static String color3WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.LineColor3));
		}
		return constructWithDelimiter(buffer);
	}

	private static String color4WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.LineColor4));
		}
		return constructWithDelimiter(buffer);
	}

	private static String color5WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.LineColor5));
		}
		return constructWithDelimiter(buffer);
	}

	private static String color6WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.LineColor6));
		}
		return constructWithDelimiter(buffer);
	}

	private static String picCode1WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.PicCode1));
		}
		return constructWithDelimiter(buffer);
	}

	private static String picCode2WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.PicCode2));
		}
		return constructWithDelimiter(buffer);
	}

	private static String picCode3WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.PicCode3));
		}
		return constructWithDelimiter(buffer);
	}

	private static String picCode4WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.PicCode4));
		}
		return constructWithDelimiter(buffer);
	}

	private static String picCode5WithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.PicCode5));
		}
		return constructWithDelimiter(buffer);
	}
}
