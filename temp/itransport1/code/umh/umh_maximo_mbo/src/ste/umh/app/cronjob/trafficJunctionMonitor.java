package ste.umh.app.cronjob;

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

public class trafficJunctionMonitor {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.10 $
	 * @Date Modified $Date: 2006/02/24 08:01:07 $
	 * @Modify By $Author: adji $
	 * @Revision History $Log: trafficJunctionMonitor.java,v $
	 * @Revision History Revision 1.10 2006/02/24 08:01:07 adji
	 * @Revision History adji20060224: detector loop region update
	 * @Revision History
	 * @Revision History Revision 1.9 2006/01/04 09:32:02 adji
	 * @Revision History adji20060104:updating changes
	 * @Revision History
	 * @Revision History Revision 1.8 2005/09/23 10:00:36 adji
	 * @Revision History adji20050923:
	 * @Revision History modify
	 * @Revision History junc_typ <> 'JAL' or junc_typ <> 'FS'
	 * @Revision History to
	 * @Revision History junc_typ <> 'JAL' and junc_typ <> 'FS'
	 * @Revision History
	 * @Revision History Revision 1.7 2005/07/27 06:27:07 adji
	 * @Revision History adji20050727: added new calculation for active junctions excluding JAL and FS without
	 * controller for junction maintenance contractor ATSC,ATSE,GESN,LCCW
	 * @Revision History
	 * @Revision History Revision 1.6 2005/07/18 04:32:00 adji
	 * @Revision History adji20050718: modified requirement based on Mary Request as follows
	 * @Revision History the number of junctions are counted based on the commissioning date of the junction
	 * @Revision History cron job will check for all the junctions with commissioning month.
	 * @Revision History junction with junction type FSC is counted as Fire Station with Controller
	 * @Revision History junction with junction type FS is counted as Fire Station without Controller
	 * @Revision History The cut off date is 7th of each month
	 * @Revision History
	 * @Revision History Revision 1.5 2005/06/22 12:51:41 adji
	 * @Revision History adji20050622: set the inventory date to 1 day before execution query for TLS Report
	 * @Revision History
	 * @Revision History Revision 1.4 2005/06/22 10:40:20 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public void trafficJunctionMonitor() {

	}

	public static void main(String[] args) {
		String dbServerName, dbPortNumber, dbDatabaseName, dbUserName, dbPassword, sLocation, sSiteID, sOrgID, sContractID;
		java.sql.Connection con = null;
		int tempQty;
		ResultSet rs, rs1;
		Statement stmt, stmt1;
		java.util.Date now = new java.util.Date();
		java.util.Date firstDateMonth = new java.util.Date();
		java.util.Date inv_date;
		Format formatter;
		formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
		Calendar theCalendar = Calendar.getInstance();

		try {

			FileWriter fw = new FileWriter(args[0] + "trafficJunctionMonitorLog.txt", true);

			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);

			dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
			dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
			dbDatabaseName = pt.getProperty("MAX_SID").trim();
			dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
			dbPassword = pt.getProperty("MAX_PASSWORD_SCHEMA").trim();

			// JDBC driver loading

			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

			System.gc();

			con = DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"
					+ dbDatabaseName, dbUserName, dbPassword);

			stmt = con.createStatement();
			stmt1 = con.createStatement();

			// set the time to the last date of previous month based on the 7th of every month execution date
			theCalendar.setTime(now);
			theCalendar.set(Calendar.DAY_OF_MONTH, 1);
			firstDateMonth = theCalendar.getTime();
			theCalendar.add(theCalendar.DATE, -1);
			inv_date = theCalendar.getTime();

			formatter = new SimpleDateFormat("yyyy/MM/dd");

			// XJN Counter
			rs = stmt.executeQuery("select count(*) as qty from locations where junc_typ = 'XJN' and disabled = 'N' "
					+ " and siteid = 'TLS' and loc_typ = 'JUNCTION'  and COMM_DT < to_date('"
					+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_XJN' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_XJN','TLS','Number of X-Junction',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of XJN as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of XJN as per " + formatter.format(inv_date) + " is " + tempQty);
			}
			rs.close();
			rs = null;

			// TJN Counter
			rs = stmt.executeQuery("select count(*) as qty from locations where junc_typ = 'TJN' and disabled = 'N' "
					+ " and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
					+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_TJN' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_TJN','TLS','Number of T-Junction',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of TJN as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of TJN as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// PC Counter
			rs = stmt.executeQuery("select count(*) as qty from locations where junc_typ = 'PC' and disabled = 'N' "
					+ " and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
					+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_PC' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_PC','TLS','Number of Pedestrian Crossing',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of PC as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// FSC Counter is_ctlr = 'Y' and
			rs = stmt.executeQuery("select count(*) as qty from locations where junc_typ = 'FSC' and disabled = 'N' "
					+ " and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
					+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_FSC' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_FSC','TLS','Number of Fire Station with Controller',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of FSC as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of FSC as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// FS Counter is_ctlr = 'N' and
			rs = stmt.executeQuery("select count(*) as qty from locations where junc_typ = 'FS' and disabled = 'N' "
					+ " and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
					+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_FS' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_FS','TLS','Number of Fire Station without Controller',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of FS as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of FS as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// JAL Counter
			rs = stmt.executeQuery("select count(*) as qty from locations where junc_typ = 'JAL' and disabled = 'N' "
					+ " and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
					+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_JAL' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_JAL','TLS','Number of Jumping Amber Light',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of JAL as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of JAL as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// GPMS Counter
			rs = stmt
					.executeQuery("select sum(compnt_qty) as qty from locpolecompnt where pole_compnt_typ = 'POLES' "
							+ " and compnt_code = 'GPMS' and location in(	select distinct location from locations where disabled = 'N' and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
							+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ) ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_GPMS' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_GPMS','TLS','Number of Mild Steel Ground Pole',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of GPMS as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of GPMS as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// GPGI Counter
			rs = stmt
					.executeQuery("select sum(compnt_qty) as qty from locpolecompnt where pole_compnt_typ = 'POLES' "
							+ " and compnt_code = 'GPGI' and location in(	select distinct location from locations where disabled = 'N' and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
							+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ) ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_GPGI' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_GPGI','TLS','Number of Galvanised Iron Ground Pole',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of GPGI as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of GPGI as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// HPMS Counter
			rs = stmt
					.executeQuery("select sum(compnt_qty) as qty from locpolecompnt where pole_compnt_typ = 'POLES' "
							+ " and compnt_code = 'HPMS' and location in(	select distinct location from locations where disabled = 'N' and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
							+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ) ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_HPMS' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_HPMS','TLS','Number of Mild Steel High Pole',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of HPMS as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of HPMS as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// HPGI Counter
			rs = stmt
					.executeQuery("select sum(compnt_qty) as qty from locpolecompnt where pole_compnt_typ = 'POLES' "
							+ " and compnt_code = 'HPGI' and location in(	select distinct location from locations where disabled = 'N' and siteid = 'TLS' and loc_typ = 'JUNCTION'   and COMM_DT < to_date('"
							+ formatter.format(firstDateMonth) + "', 'yyyy/mm/dd') ) ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_HPGI' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_HPGI','TLS','Number of Galvanised Iron High Pole',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of HPGI as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of HPGI as per " + formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// LED Counter
			rs = stmt
					.executeQuery("select sum(compnt_qty) as qty from locpolecompnt where pole_compnt_typ = 'LED' and location in( "
							+ " select distinct location from locations where disabled = 'N'   and COMM_DT < to_date('"
							+ formatter.format(firstDateMonth)
							+ "', 'yyyy/mm/dd')  and siteid = 'TLS' and ( "
							+ " junc_typ <> 'JAL'  and junc_typ <> 'FS'  " + " )) ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LED' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LED','TLS','Number of Led at junction (excluding JAL and Fire Station without Controller)',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of LED (excluding JAL and Fire Station without Controller) as per "
						+ formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of LED (excluding JAL and Fire Station without Controller) as per "
						+ formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// TL GLIDE Counter
			// rs =
			// stmt.executeQuery("select count(*) as qty from locations where glide_ind = 'Y' and disabled = 'N' and siteid = 'TLS' "
			// +
			// " and loc_typ = 'JUNCTION' and ( " +
			// " junc_typ <> 'JAL'  or (junc_typ <> 'FS' and is_ctlr = 'N' ))");

			rs = stmt
					.executeQuery("select count(*) as qty from locations where glide_ind = 'Y' and disabled = 'N' and siteid = 'TLS' "
							+ "  and COMM_DT < to_date('"
							+ formatter.format(firstDateMonth)
							+ "', 'yyyy/mm/dd')  and loc_typ = 'JUNCTION' and LEASE_LINE_NUM is not null and ( "
							+ " junc_typ <> 'JAL'  and junc_typ <> 'FS' )");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_TL_GLIDE' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_TL_GLIDE','TLS','Number of Traffic light under GLIDE (excluding JAL and Fire Station without Controller)',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw
						.write("Number of Traffic light under GLIDE (excluding JAL and Fire Station without Controller) as per "
								+ formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out
						.println("Number of Traffic light under GLIDE (excluding JAL and Fire Station without Controller) as per "
								+ formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// NUM_TL Counter

			rs = stmt.executeQuery("select count(*) as qty from locations where disabled = 'N' and siteid = 'TLS' "
					+ "  and COMM_DT < to_date('" + formatter.format(firstDateMonth)
					+ "', 'yyyy/mm/dd')  and loc_typ = 'JUNCTION'  and ( "
					+ " junc_typ <> 'JAL'  and junc_typ <> 'FS' )");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_TL' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_TL','TLS','Number of Traffic light (excluding JAL and Fire Station without Controller)',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of Traffic light (excluding JAL and Fire Station without Controller) as per "
						+ formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out
						.println("Number of Traffic light under GLIDE (excluding JAL and Fire Station without Controller) as per "
								+ formatter.format(inv_date) + " is " + tempQty);

			}
			rs.close();
			rs = null;

			// RC GLIDE Counter
			rs = stmt
					.executeQuery("select count(*) as qty from equipment where eqpt_typ like  'RC%' and disabled = 'N' and siteid = 'GLIDE' ");

			tempQty = 0;
			if (rs.next()) {
				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_GLIDE_RC' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_GLIDE_RC','GLIDE','Number of GLIDE Regional Computers',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of GLIDE Regional Computers as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of GLIDE Regional Computers as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}
			rs.close();
			rs = null;

			// Active junctions per Contractor

			rs = stmt
					.executeQuery(" select distinct company from companies where company in ('ATSC','ATSE','GESN','LCCW') ");
			String sCompany = "", sCode = "";

			while (rs.next()) {

				sCompany = rs.getString("company").trim();
				sCode = "NUM_JUNC_" + sCompany;

				rs1 = stmt1
						.executeQuery("select count(*) as qty from locations where disabled = 'N' and siteid = 'TLS' "
								+ "  and MAINT_CTRT in (select distinct contract from servicecontract where vendor = '"
								+ sCompany + "') and loc_typ = 'JUNCTION'  and ( "
								+ " junc_typ <> 'JAL'  and junc_typ <> 'FS' ) ");

				tempQty = 0;
				if (rs1.next()) {
					tempQty = rs1.getInt("qty");

					// deleting old records if exist
					stmt1.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = '" + sCode
							+ "' AND INV_DATE = to_date('" + formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

					// inserting new records into StockInventory
					stmt1
							.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
									+ " VALUES ('"
									+ sCode
									+ "','TLS','Number of Active Junctions(excluding JAL and Fire Station without Controller) for :"
									+ sCompany
									+ "',to_date('"
									+ formatter.format(inv_date)
									+ "', 'yyyy/mm/dd'),"
									+ tempQty + "  )");

					fw.write("Number of Active Junctions(excluding JAL and Fire Station without Controller) for :"
							+ sCompany + " as per " + formatter.format(inv_date) + " is " + tempQty);
					fw.write("\n");
					System.out
							.println("Number of Active Junctions(excluding JAL and Fire Station without Controller) for :"
									+ sCompany + " as per " + formatter.format(inv_date) + " is " + tempQty);

				}
				rs1.close();
				rs1 = null;

			}

			rs.close();
			rs = null;

			/*
			 * EQUIPMENT HISTORICAL DATA FOR LOOP GLOBAL AND PER DIVISION
			 */

			// Counting the Number of active Region
			rs = stmt
					.executeQuery(" SELECT count(*) as qty FROM MAXIMO.LOCATIONS WHERE SITEID='TLS' AND LOC_TYP='REGION' AND DISABLED='N' ");

			tempQty = 0;
			if (rs.next()) {

				tempQty = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LOOP_R' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LOOP_R','TLS','Number of TLS Active Region',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of TLS Active Region as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of TLS Active Region as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}
			rs.close();
			rs = null;

			int centralLoop = 0, eastLoop = 0, westLoop = 0, northLoop = 0, totalLoop = 0;

			// CENTRAL LOOP Counter
			rs = stmt
					.executeQuery("select count(*) as qty from maximo.equipment where siteid = 'TLS' and disabled = 'N' "
							+ " and location in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' "
							+ " and loc_typ = 'JUNCTION' and disabled = 'N' and parent in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' and disabled = 'N' "
							+ " and parent = 'CENTRAL' and loc_typ = 'REGION' ) " + " ) ");

			tempQty = 0;
			if (rs.next()) {

				tempQty = rs.getInt("qty");
				centralLoop = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LOOP_C' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LOOP_C','TLS','Number of Central Detector Loop',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of Central Detector Loop as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of Central Detector Loop as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}
			rs.close();
			rs = null;

			// EAST LOOP Counter
			rs = stmt
					.executeQuery("select count(*) as qty from maximo.equipment where siteid = 'TLS' and disabled = 'N' "
							+ " and location in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' "
							+ " and loc_typ = 'JUNCTION' and disabled = 'N' and parent in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' and disabled = 'N' "
							+ " and parent = 'EAST' and loc_typ = 'REGION' ) " + " ) ");

			tempQty = 0;
			if (rs.next()) {

				tempQty = rs.getInt("qty");
				eastLoop = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LOOP_E' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LOOP_E','TLS','Number of East Detector Loop',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of East Detector Loop as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of East Detector Loop as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}
			rs.close();
			rs = null;

			// NORTH LOOP Counter
			rs = stmt
					.executeQuery("select count(*) as qty from maximo.equipment where siteid = 'TLS' and disabled = 'N' "
							+ " and location in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' "
							+ " and loc_typ = 'JUNCTION' and disabled = 'N' and parent in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' and disabled = 'N' "
							+ " and parent = 'NORTH' and loc_typ = 'REGION' ) " + " ) ");

			tempQty = 0;
			if (rs.next()) {

				tempQty = rs.getInt("qty");
				northLoop = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LOOP_N' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LOOP_N','TLS','Number of North Detector Loop',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of North Detector Loop as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of North Detector Loop as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}
			rs.close();
			rs = null;

			// WEST LOOP Counter
			rs = stmt
					.executeQuery("select count(*) as qty from maximo.equipment where siteid = 'TLS' and disabled = 'N' "
							+ " and location in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' "
							+ " and loc_typ = 'JUNCTION' and disabled = 'N' and parent in ( "
							+ " select distinct location from maximo.locations where siteid = 'TLS' and disabled = 'N' "
							+ " and parent = 'WEST' and loc_typ = 'REGION' ) " + " ) ");

			tempQty = 0;
			if (rs.next()) {

				tempQty = rs.getInt("qty");
				westLoop = rs.getInt("qty");

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LOOP_W' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LOOP_W','TLS','Number of West Detector Loop',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of West Detector Loop as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of West Detector Loop as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}
			rs.close();
			rs = null;

			/*
			 * Adding the total for all division
			 */
			totalLoop = centralLoop + eastLoop + westLoop + northLoop;

			if (totalLoop > 0) {

				tempQty = totalLoop;

				// deleting old records if exist
				stmt1
						.executeUpdate(" DELETE FROM maximo.StockInventory WHERE INV_CODE = 'NUM_LOOP_T' AND INV_DATE = to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd') ");

				// inserting new records into StockInventory
				stmt1
						.executeUpdate("INSERT INTO maximo.StockInventory (INV_CODE,SITEID,DESCRIPTION,INV_DATE,QUANTITY) "
								+ " VALUES ('NUM_LOOP_T','TLS','Number of Total Detector Loop',to_date('"
								+ formatter.format(inv_date) + "', 'yyyy/mm/dd')," + tempQty + "  )");

				fw.write("Number of Total Detector Loop as per " + formatter.format(inv_date) + " is " + tempQty);
				fw.write("\n");
				System.out.println("Number of Total Detector Loop as per " + formatter.format(inv_date) + " is "
						+ tempQty);

			}

			if (con != null)
				con.close();
			con = null;

			fw.close();

		} catch (Exception e) {
			System.out.println(e.toString());
		}

	}

}
