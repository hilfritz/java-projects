package ste.umh.app.cronjob;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Properties;

public class AutoWONumReset {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.5 $
	 * @Date Modified $Date: 2006/01/04 09:32:02 $
	 * @Modify By $Author: adji $
	 * @Revision History $Log: AutoWONumReset.java,v $
	 * @Revision History Revision 1.5 2006/01/04 09:32:02 adji
	 * @Revision History adji20060104:updating changes
	 * @Revision History
	 * @Revision History Revision 1.4 2005/12/08 09:58:15 adji
	 * @Revision History adji20051208: added new method for FCT,CTE,TSCAN,RCS,JEYES,DAS,ITPT,PGS, UMH,WVI,WVT
	 * @Revision History
	 * @Revision History Revision 1.3 2005/06/22 09:33:35 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public void AutoWONumReset() {

	}

	public static void main(String[] args) {
		String dbServerName, dbPortNumber, dbDatabaseName, dbUserName, dbPassword, sPrefix;
		java.sql.Connection con = null;
		int autoKeyNum, seedInt;
		ResultSet rs;
		Statement stmt;
		java.util.Date now = new java.util.Date();
		Format formatter;
		formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

		System.out.println("Auto Key Number Reset for WONUM start");

		try {

			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);

			dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
			dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
			dbDatabaseName = pt.getProperty("MAX_SID").trim();
			dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
			dbPassword = pt.getProperty("MAX_PASSWORD_SCHEMA").trim();

			simpledateformat = new SimpleDateFormat("yy");

			// JDBC driver loading

			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

			con = DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"
					+ dbDatabaseName, dbUserName, dbPassword);

			stmt = con.createStatement();

			System.gc();

			// EMAS Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'EMAS' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "EM/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of EMAS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','EMAS')  ");

				System.out
						.println("Auto Key Generation for EMAS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with EMAS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'EMAS' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for EMAS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// TCS Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'TCS' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "TCS/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of TCS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','TCS')  ");

				System.out.println("Auto Key Generation for TCS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);
			} else {

				// update autokey records with TCS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'TCS' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for TCS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// GLIDE Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'GLIDE' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "GL/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of GLIDE autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','GLIDE')  ");

				System.out.println("Auto Key Generation for GLIDE WORKORDER, Seed = " + seedInt + ",Prefix = "
						+ sPrefix);

			} else {

				// update autokey records with GLIDE autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'GLIDE' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for GLIDE WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// TLS Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'TLS' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "TL/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of TLS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','TLS')  ");

				System.out.println("Auto Key Generation for TLS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with TLS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'TLS' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for TLS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// CTE Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'CTE' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "CT/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of CTE autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','CTE')  ");

				System.out.println("Auto Key Generation for CTE WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with CTE autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'CTE' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for CTE WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// FCT Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'FCT' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "FT/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of FCT autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','FCT')  ");

				System.out.println("Auto Key Generation for FCT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with FCT autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'FCT' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for FCT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// WVT Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'WVT' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "WVT/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of WVT autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','WVT')  ");

				System.out.println("Auto Key Generation for WVT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with WVT autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'WVT' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for WVT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// JEYES Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid in ('JEYES') ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "JE/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of JEYES autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','JEYES')  ");

				System.out.println("Auto Key Generation for JEYES WORKORDER, Seed = " + seedInt + ",Prefix = "
						+ sPrefix);

			} else {

				// update autokey records with JEYES autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'JEYES' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for JEYES WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// PGS Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid in ('PGS') ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "PGS/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of PGS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','PGS')  ");

				System.out.println("Auto Key Generation for PGS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with PGS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'PGS' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for PGS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// RCS Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'RCS' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "RC/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of RCS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','RCS')  ");

				System.out.println("Auto Key Generation for RCS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with RCS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'RCS' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for RCS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// DAS Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'DAS' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "DAS/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of DAS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','DAS')  ");

				System.out.println("Auto Key Generation for RCS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with RCS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'DAS' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for DAS WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// EMAS ART Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'EA' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "EA/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of DAS autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','EA')  ");

				System.out.println("Auto Key Generation for EMAS ART WORKORDER, Seed = " + seedInt + ",Prefix = "
						+ sPrefix);

			} else {

				// update autokey records with RCS autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'EA' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out
						.println("Auto Key Update for EMAS ART WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// TSCAN Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'TSCAN' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "TS/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of TSCAN autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','TSCAN')  ");

				System.out.println("Auto Key Generation for TSCAN WORKORDER, Seed = " + seedInt + ",Prefix = "
						+ sPrefix);

			} else {

				// update autokey records with TSCAN autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'TSCAN' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for TSCAN WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// UMH Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'UMH' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "UMH/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of UMH autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','UMH')  ");

				System.out.println("Auto Key Generation for UMH WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);
			} else {

				// update autokey records with UMH autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'UMH' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for UMH WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);
			}

			// ITPT Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'ITPT' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "IT/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of ITPT autoKeyNum

				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','ITPT')  ");

				System.out
						.println("Auto Key Generation for ITPT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			} else {

				// update autokey records with ITPT autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'ITPT' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for ITPT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);

			}

			// SGT Check of current AUTOKEY Records
			rs = stmt
					.executeQuery("select count(*) as autoKeyNum from maximo.autokey where tbname = 'WORKORDER' and NAME = 'WONUM' and ORGID = 'LTA' and siteid = 'SGT' ");

			autoKeyNum = 0;
			if (rs.next()) {
				autoKeyNum = rs.getInt("autoKeyNum");
			}
			rs.close();
			rs = null;

			sPrefix = "SGT/" + simpledateformat.format(now) + "/";
			seedInt = 10000000;
			if (autoKeyNum < 1) {
				// first instance of TCS autoKeyNum
				stmt.executeUpdate("INSERT INTO AUTOKEY (TBNAME,PREFIX,SEED,NAME,ORGID,SITEID)  VALUES "
						+ " ('WORKORDER','" + sPrefix + "'," + Integer.toString(seedInt) + ",'WONUM','LTA','SGT')  ");

				System.out.println("Auto Key Generation for SGT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);
			} else {
				// update autokey records with SGT autoKeyNum
				stmt.executeUpdate("update maximo.AUTOKEY set SEED = " + Integer.toString(seedInt) + ",PREFIX = '"
						+ sPrefix + "'  " + " where TBNAME = 'WORKORDER'  and siteid = 'SGT' "
						+ " and NAME = 'WONUM'  and ORGID = 'LTA' ");
				System.out.println("Auto Key Update for SGT WORKORDER, Seed = " + seedInt + ",Prefix = " + sPrefix);
			}

			if (con != null)
				con.close();
			con = null;

		} catch (Exception e) {
			System.out.println(e.toString());
		}

		System.out.println("Auto Key Number Reset for WONUM end");

	}

}