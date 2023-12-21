package ste.umh.app.cronjob;

import java.io.FileInputStream;
import java.io.InputStream;
import java.rmi.RemoteException;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

import psdi.util.MXException;

public class detectorLoopLocationMonitor {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.3 $
	 * @Date Modified $Date: 2005/06/22 10:38:17 $
	 * @Modify By $Author: adji $
	 * @Revision History $Log: detectorLoopLocationMonitor.java,v $
	 * @Revision History Revision 1.3 2005/06/22 10:38:17 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public detectorLoopLocationMonitor() {

	}

	public static void main(String[] args) throws MXException, RemoteException {

		try {
			// Sleep for a while

			Thread.sleep((int) (1000));

			String dbServerName, dbPortNumber, dbDatabaseName;
			String SID = "", maximoPassword = "", maximoUserName = "";
			String checkingString = "", sSiteID = "", sOrgID = "";
			String sLocationID = "";
			String equipmentType = "";
			int tacticalLoop = 0, strategicLoop = 0, countingLoop = 0, bsl2Loop = 0, bsl1Loop = 0, totalLoop = 0;
			int BsLoop = 0, FaLoop = 0, MiLoop = 0, RaLoop = 0;
			String S_LOOP_NO, T_LOOP_NO, C_LOOP_NO, B1_LOOP_NO, B2_LOOP_NO, RA_LOOP_NO, MI_LOOP_NO, FA_LOOP_NO, BS_LOOP_NO;

			System.out.println("Started");

			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "/masterCron.properties");
			pt.load(configStream);

			dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
			dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
			dbDatabaseName = pt.getProperty("MAX_SID").trim();
			maximoUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
			maximoPassword = pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
			SID = "jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":" + dbDatabaseName;

			System.out.println("Started 1");

			sLocationID = args[1];
			sSiteID = args[2];
			sOrgID = args[3];

			System.out.println("Started 2");

			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

			java.sql.Connection con = null;
			ResultSet rs = null;
			Statement stmt = null;

			System.out.println(SID);
			con = DriverManager.getConnection(SID, maximoUserName, maximoPassword);

			stmt = con.createStatement();

			final String sqlQuery = "select count(*) as noOfEqnum,loop_typ from equipment where location = '"
					+ sLocationID
					+ "' "
					+
					// " and orgid = '"+sOrgID+"' and siteid = '"+sSiteID+"' and disabled = 'N' and loop_typ is not null  group by loop_typ");
					// FIX UMH-IR-2010-031: to add EQPT_TYP = PUSHBUTTON
					// FIX UMH-2013-02-15 Changed to 'DETECTOR LOOP'
					" and orgid = '" + sOrgID + "' and siteid = '" + sSiteID
					+ "' and disabled = 'N' and loop_typ is not null and EQPT_TYP = 'DETECTOR LOOP' group by loop_typ";

			System.out.println(sqlQuery);

			// Loop Counting
			rs = stmt.executeQuery(sqlQuery);

			strategicLoop = 0;
			tacticalLoop = 0;
			countingLoop = 0;
			bsl1Loop = 0;
			bsl2Loop = 0;

			while (rs.next()) {
				checkingString = rs.getString("loop_typ");
				if (checkingString.equalsIgnoreCase("S")) {
					strategicLoop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("T")) {
					tacticalLoop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("C")) {
					countingLoop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("B1")) {
					bsl1Loop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("B2")) {
					bsl2Loop = rs.getInt("noOfEqnum");
				}
			}

			rs.close();
			rs = null;

			totalLoop = tacticalLoop + strategicLoop + countingLoop + bsl2Loop + bsl1Loop;

			// Functionality Counting
			rs = stmt.executeQuery("select count(*) as noOfEqnum,func from equipment  " + " where location = '"
					+ sLocationID + "' and orgid = '" + sOrgID + "' and siteid = '" + sSiteID
					+ "' and disabled = 'N' and func is not null group by func");

			BsLoop = 0;
			FaLoop = 0;
			MiLoop = 0;
			RaLoop = 0;

			while (rs.next()) {
				checkingString = rs.getString("func");
				if (checkingString.equalsIgnoreCase("BS")) {
					BsLoop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("FA")) {
					FaLoop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("MI")) {
					MiLoop = rs.getInt("noOfEqnum");
				} else if (checkingString.equalsIgnoreCase("RA")) {
					RaLoop = rs.getInt("noOfEqnum");
				}
			}

			rs.close();
			rs = null;

			S_LOOP_NO = "";
			T_LOOP_NO = "";
			C_LOOP_NO = "";
			B1_LOOP_NO = "";
			B2_LOOP_NO = "";
			RA_LOOP_NO = "";
			MI_LOOP_NO = "";
			FA_LOOP_NO = "";
			BS_LOOP_NO = "";

			rs = stmt.executeQuery("select eq21,func,loop_typ,eqpt_typ from equipment " + " where location = '"
					+ sLocationID + "' and orgid = '" + sOrgID + "' and siteid = '" + sSiteID
					+ "' and disabled = 'N' order by eq21");

			while (rs.next()) {
				checkingString = rs.getString("func");
				if (checkingString != null) {
					if (checkingString.equalsIgnoreCase("BS")) {
						if (BS_LOOP_NO.length() > 1) {
							BS_LOOP_NO = BS_LOOP_NO + "," + rs.getString("eq21");
						} else {
							BS_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("FA")) {
						if (FA_LOOP_NO.length() > 1) {
							FA_LOOP_NO = FA_LOOP_NO + "," + rs.getString("eq21");
						} else {
							FA_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("MI")) {
						if (MI_LOOP_NO.length() > 1) {
							MI_LOOP_NO = MI_LOOP_NO + "," + rs.getString("eq21");
						} else {
							MI_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("RA")) {
						if (RA_LOOP_NO.length() > 1) {
							RA_LOOP_NO = RA_LOOP_NO + "," + rs.getString("eq21");
						} else {
							RA_LOOP_NO = rs.getString("eq21");
						}
					}
				}

				checkingString = rs.getString("loop_typ");
				// SHN 04 JAN 2013: Modify to filter EQPT_TYP='DETECTOR LOOP'
				equipmentType = rs.getString("eqpt_typ");

				if (checkingString != null && "DETECTOR LOOP".equalsIgnoreCase(equipmentType)) {
					if (checkingString.equalsIgnoreCase("S")) {
						if (S_LOOP_NO.length() > 1) {
							S_LOOP_NO = S_LOOP_NO + "," + rs.getString("eq21");
						} else {
							S_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("T")) {
						if (T_LOOP_NO.length() > 1) {
							T_LOOP_NO = T_LOOP_NO + "," + rs.getString("eq21");
						} else {
							T_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("C")) {
						if (C_LOOP_NO.length() > 1) {
							C_LOOP_NO = C_LOOP_NO + "," + rs.getString("eq21");
						} else {
							C_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("B1")) {
						if (B1_LOOP_NO.length() > 1) {
							B1_LOOP_NO = B1_LOOP_NO + "," + rs.getString("eq21");
						} else {
							B1_LOOP_NO = rs.getString("eq21");
						}
					} else if (checkingString.equalsIgnoreCase("B2")) {
						if (B2_LOOP_NO.length() > 1) {
							B2_LOOP_NO = B2_LOOP_NO + "," + rs.getString("eq21");
						} else {
							B2_LOOP_NO = rs.getString("eq21");
						}
					}
				}
			}

			rs.close();
			rs = null;

			// update location related data

			stmt.executeUpdate("DELETE FROM LOOPINVENTORY WHERE location = '" + sLocationID + "' AND SITEID = '"
					+ sSiteID + "'  ");

			//			
			// System.out.println("INSERT INTO LOOPINVENTORY (LOCATION,SITEID,NUM_S_LOOP,NUM_T_LOOP,NUM_C_LOOP,NUM_B1_LOOP,NUM_B2_LOOP"
			// +
			// ",TOTAL_NUM_LOOP,NUM_BS_LOOP,NUM_FA_LOOP,NUM_MI_LOOP,NUM_RA_LOOP,S_LOOP_NO,T_LOOP_NO,C_LOOP_NO,B1_LOOP_NO,B2_LOOP_NO"
			// +
			// ",RA_LOOP_NO,MI_LOOP_NO,FA_LOOP_NO,BS_LOOP_NO) " +
			// " VALUES ('"+sLocationID+"','"+sSiteID+"',"+strategicLoop+","+tacticalLoop+","+countingLoop+","+bsl1Loop
			// +
			// " ,"+bsl2Loop+","+totalLoop+","+BsLoop+","+FaLoop+","+MiLoop+","+RaLoop+",'" + S_LOOP_NO +
			// "','"+T_LOOP_NO+"','"+C_LOOP_NO+"','"+B1_LOOP_NO+"','"+B2_LOOP_NO+"','"+RA_LOOP_NO+"','"+MI_LOOP_NO+"','"+FA_LOOP_NO+"','"+BS_LOOP_NO+"') ");
			//	
			stmt
					.executeUpdate("INSERT INTO LOOPINVENTORY (LOCATION,SITEID,NUM_S_LOOP,NUM_T_LOOP,NUM_C_LOOP,NUM_B1_LOOP,NUM_B2_LOOP"
							+ ",TOTAL_NUM_LOOP,NUM_BS_LOOP,NUM_FA_LOOP,NUM_MI_LOOP,NUM_RA_LOOP,S_LOOP_NO,T_LOOP_NO,C_LOOP_NO,B1_LOOP_NO,B2_LOOP_NO"
							+ ",RA_LOOP_NO,MI_LOOP_NO,FA_LOOP_NO,BS_LOOP_NO) " + " VALUES ('"
							+ sLocationID
							+ "','"
							+ sSiteID
							+ "',"
							+ strategicLoop
							+ ","
							+ tacticalLoop
							+ ","
							+ countingLoop
							+ ","
							+ bsl1Loop
							+ " ,"
							+ bsl2Loop
							+ ","
							+ totalLoop
							+ ","
							+ BsLoop
							+ ","
							+ FaLoop
							+ ","
							+ MiLoop
							+ ","
							+ RaLoop
							+ ",'"
							+ S_LOOP_NO
							+ "','"
							+ T_LOOP_NO
							+ "','"
							+ C_LOOP_NO
							+ "','"
							+ B1_LOOP_NO
							+ "','"
							+ B2_LOOP_NO
							+ "','"
							+ RA_LOOP_NO
							+ "','"
							+ MI_LOOP_NO + "','" + FA_LOOP_NO + "','" + BS_LOOP_NO + "') ");

			if (con != null)
				con.close();
			con = null;

		} catch (Exception e) {
			System.out.println(e.toString());
		}

	}

}