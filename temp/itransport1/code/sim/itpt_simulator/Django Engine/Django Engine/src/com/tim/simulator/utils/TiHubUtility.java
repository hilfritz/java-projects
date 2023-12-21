package com.tim.simulator.utils;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This is a TI-HUB application utility class.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import com.tim.simulator.db.TiHubDBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

import org.apache.log4j.Logger;

public class TiHubUtility {
	private static final Logger log = Logger.getLogger(TiHubUtility.class);
	
	// private static String m_txt = "SELECT * FROM dbo.HOLIDAY WHERE str_date=?";
	/** default constructor */
	public TiHubUtility() {
	}

	/** set Singapore time zone */
	public static void setTimeZone() {
		final SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
		TimeZone.setDefault(stz);
	}

	/** get day category */
	public static int getIndex(final Calendar cal) {
		final String m_txt = "SELECT * FROM dbo.HOLIDAY WHERE str_date=?";
		int ret = 1;
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet mrs = null;
		String str = null;
		try {
			str = new SimpleDateFormat("yyyy.MM.dd").format(new Date());
			// log.info(str);
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(m_txt);
			ps.setString(1, str);
			// set the query timeout to 5 minutes
			ps.setQueryTimeout(300000);
			mrs = ps.executeQuery();
			if (mrs.next()) {
				ret = 8;
			} else {
				ret = cal.get(Calendar.DAY_OF_WEEK);
			}
			// mrs.close();
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeOPE(conn);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubUtility.getIndex "+e.toString());
		} finally {
			TiHubDBAccess.close(mrs);
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeOPE(conn);
			str = null;
		}
		return ret;
	}
	
	public static String toUpperFirstLetter(final String str) {
		StringBuilder b = new StringBuilder(str.toLowerCase());
		int i=0;
		do {
			b.replace(i, i+1, b.substring(i, i+1).toUpperCase());
			i=b.indexOf(" ", i)+1;
		} while (i>0 && i<b.length());
		
		return b.toString();
		
	}
}