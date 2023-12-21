package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_Holiday {
	private static Logger log = Logger.getLogger(DB_Holiday.class);
	public static Vector<Calendar> v_holiday = new Vector<Calendar>();

	public static void init() {
		// read all desc of ea alarm
		final String sql = "SELECT * FROM dbo.HOLIDAY";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		Vector<String> str_vtr = new Vector<String>();
		try {
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String date = GlobalVars.ChangeNull(rs.getString("STR_DATE"));

				str_vtr.add(date);
			} // while(rs.next())

			try {
				for (int i = 0; i < str_vtr.size(); i++) {
					String _date = str_vtr.get(i);
					StringTokenizer st = new StringTokenizer(_date, ".");
					int year = Integer.parseInt(st.hasMoreTokens() ? st.nextToken() : "1900");
					int month = Integer.parseInt(st.hasMoreTokens() ? st.nextToken() : "1");
					int day = Integer.parseInt(st.hasMoreTokens() ? st.nextToken() : "1");

					Calendar cal = new GregorianCalendar(year, month, day);
					log.debug("holiday added = " + cal.toString());
					v_holiday.add(cal);
				}

			} catch (Exception e) {
				log.warn("DB_Holiday.init", e);
			}

		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	public static boolean isPublicHoliday(Calendar cal) {
		return v_holiday.contains(cal);
	}

}
