package ste.umh.app.cronjob;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXSession;

public class PMWOAutoGenerationTCS {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.3 $
	 * @Date Modified $Date: 2009/03/19 08:58:22 $
	 * @Modify By $Author: thauhuang $
	 * @Revision History $Log: PMWOAutoGenerationTCS.java,v $
	 * @Revision History Revision 1.3 2009/03/19 08:58:22 thauhuang
	 * @Revision History athau20090319 : VO 014_11_2009 : modified the wo status to INPRG as initial status instead of
	 * WAPPR
	 * @Revision History
	 * @Revision History Revision 1.2 2006/04/27 09:08:06 adji
	 * @Revision History adji20060428: added additional case when location is null and/or equipment number is null
	 * @Revision History
	 * @Revision History Revision 1.1 2006/03/27 02:44:16 adji
	 * @Revision History adji20060327: PM WO Auto Generation for phase 2
	 * @Revision History
	 * @Revision History Revision 1.17 2005/11/24 09:59:06 adji
	 * @Revision History adji20051124: modify ACT_PM_DT to ACT_COMP_PM_DT
	 * @Revision History
	 * @Revision History Revision 1.16 2005/11/10 07:05:03 adji
	 * @Revision History adji20051110: modify max(lst_pm_dt) to max(act_pm_dt)
	 * @Revision History
	 * @Revision History Revision 1.15 2005/10/19 02:37:37 adji
	 * @Revision History adji20051019:added (status = 'CLOSE' or status = 'COMP') to TCS and GLIDE case
	 * @Revision History
	 * @Revision History Revision 1.14 2005/10/11 06:00:26 adji
	 * @Revision History adji20051011: remove siteid = 'TLS'
	 * @Revision History
	 * @Revision History Revision 1.13 2005/09/30 03:14:31 adji
	 * @Revision History adji20050930:added istask filter and status complete to get latest service date for PM WO
	 * @Revision History
	 * @Revision History Revision 1.12 2005/09/21 05:59:06 adji
	 * @Revision History adji20050921: ECR_TL_002
	 * @Revision History exclude PM_TYP POLE-PAINT for TLS site
	 * @Revision History added siteid and orgid filter
	 * @Revision History
	 * @Revision History Revision 1.11 2005/08/31 03:25:26 adji
	 * @Revision History adji20050831: RDT_TL_007
	 * @Revision History modify the last service date generation date to previous actual service date
	 * @Revision History
	 * @Revision History Revision 1.10 2005/06/22 12:47:47 adji
	 * @Revision History adji20050622: added new condition for generating PM WO as follows
	 * @Revision History contract in (select distinct contract from servicecontract where end_dt >= to_date('" +
	 * formatter.format(now) + "', 'yyyy/mm/dd') )
	 * @Revision History
	 * @Revision History Revision 1.9 2005/06/22 10:40:20 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public void PMWOAutoGenerationTCS() {

	}

	public static void main(String[] args) {
		String dbServerName, dbPortNumber, dbDatabaseName, dbUserName, dbPassword, sSiteID, sOrgID;
		String updatestmt = "", sContractor = "", sContract = "", sUsrID = "", SQLstatement = "";
		String sLocation = "", sJunc_typ = "", sLoc_typ = "", sPMnum = "", sEqnum = "", sPriority = "", sPm_typ = "", sPMDesc = "", webServerHost = "";
		String sLocationDesc, sRegion, sIntersecNum, sFeederCable, sDivision, taskWONum, sParent, sEqpt_typ;
		String sAdjnext_due, sLeadtimeactive, sFreqUnit;
		java.util.Date nextDate, lastCompDate, lastStartDate, firstdate, ext_date, actnextdue_dt;
		int pmcounter = 0, tempInt = 0, leadtimeInt = 0, frequency = 0;
		String parentWONum = "";
		java.sql.Connection con = null;
		String usrlogname = "", usrlogpassword = "";
		ResultSet rs, rs1, rs2;
		Statement stmt, stmt1, stmt2;
		java.util.Date now = new java.util.Date();
		java.util.Date tempDate = new java.util.Date();
		Format formatter;
		String exclusionDate = " ", tempString = "";
		Calendar thecalendar = Calendar.getInstance();
		String is_loc = "", is_dlp = "";

		System.out.println("PM WO Auto Generation start");

		try {

			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);

			dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
			dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
			dbDatabaseName = pt.getProperty("MAX_SID").trim();
			dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
			dbPassword = pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
			usrlogname = pt.getProperty("MAX_USERNAME").trim();
			usrlogpassword = pt.getProperty("MAX_PASSWORD").trim();
			webServerHost = pt.getProperty("MAX_WEBSERVERNAME").trim();

			// login to MAXIMO server
			MXSession mxsession = MXSession.getSession();
			mxsession.setUserName(usrlogname);
			mxsession.setPassword(usrlogpassword);
			mxsession.setHost(webServerHost);

			// JDBC driver loading

			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

			con = DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"
					+ dbDatabaseName, dbUserName, dbPassword);

			stmt = con.createStatement();
			stmt1 = con.createStatement();
			stmt2 = con.createStatement();

			formatter = new SimpleDateFormat("yyyy/MM/dd");
			//
			// check today date if holiday , saturday, or sunday
			//

			rs1 = stmt1.executeQuery("select count(*) as holidayNum from holiday where holidaydate = to_date('"
					+ formatter.format(now) + "', 'yyyy/mm/dd')  and ORGID = 'LTA'");

			tempInt = 0;
			if (rs1.next()) {
				tempInt = rs1.getInt("holidayNum");
			}
			rs1.close();
			rs1 = null;

			if (tempInt > 0) {
				exclusionDate = exclusionDate + "  AND IS_HLDY = 'N'  ";
			}

			formatter = new SimpleDateFormat("EEE");
			if (formatter.format(now).toString().equalsIgnoreCase("sat")
					|| formatter.format(now).toString().equalsIgnoreCase("sun")) {
				exclusionDate = exclusionDate + "  AND IS_SSDY = 'N'  ";
			}

			//
			// end of check if holiday, saturday or sunday
			//

			formatter = new SimpleDateFormat("yyyy/MM/dd");

			rs = stmt.executeQuery("SELECT * FROM PM "
					+ " WHERE siteid = 'TCS' and PM_TYP is not null and actnextdue_dt is not null "
					+ " and lastcompdate is not null and nextdate is not null " + " and firstdate <= to_date('"
					+ formatter.format(now) + "', 'yyyy/mm/dd')  " + " and actnextdue_dt <= to_date('"
					+ formatter.format(now) + "', 'yyyy/mm/dd') " + " and contract in ( "
					+ " select distinct contract from servicecontract where " + " end_dt >= to_date('"
					+ formatter.format(now) + "', 'yyyy/mm/dd') " + " or EXP_DT >= to_date('" + formatter.format(now)
					+ "', 'yyyy/mm/dd') " + " or EXT_DT >= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd') "
					+ " )   " + exclusionDate + " and disabled = 'N'  ORDER BY PMNUM,SITEID");

			// rs = stmt.executeQuery("SELECT * FROM PM " +
			// "WHERE siteid = 'TCS' ORDER BY PMNUM");

			// and exp_dt >= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd')

			System.out.println("PM WO Auto Generation Running at '" + formatter.format(now) + "' ");
			String sRoute_to_mteam = "";
			sSiteID = "";
			sOrgID = "";

			while (rs.next()) {

				System.gc();

				sPMnum = rs.getString("PMNUM");
				sPm_typ = rs.getString("PM_TYP");
				sSiteID = rs.getString("SITEID");
				sOrgID = rs.getString("ORGID");
				is_loc = rs.getString("is_loc");
				nextDate = rs.getDate("nextdate");
				lastStartDate = rs.getDate("laststartdate");
				pmcounter = rs.getInt("pmcounter");
				sContract = rs.getString("contract");
				sRoute_to_mteam = rs.getString("Route_to_mteam");
				sPriority = rs.getString("Priority");
				sPMDesc = rs.getString("description");
				frequency = rs.getInt("frequency");
				sFreqUnit = rs.getString("frequnit");
				sAdjnext_due = rs.getString("adjnext_due");
				ext_date = rs.getDate("ext_date");
				lastCompDate = null;

				tempDate = rs.getDate("nextDate");

				// get contractor ID and login ID
				sContractor = "";
				sUsrID = "";
				rs1 = stmt1.executeQuery("select vendor from servicecontract where contract = '" + sContract
						+ "'  and siteid  = '" + sSiteID + "' and orgid = '" + sOrgID + "' ");

				if (rs1.next()) {
					sContractor = rs1.getString("vendor");
				}
				rs1.close();
				rs1 = null;

				// ///
				// /// Start of Break down by Cases
				// ///
				// ///

				// break down cases based on Site ID
				if (sSiteID.equalsIgnoreCase("TCS")) {

					// start of TCS Case
					// getting equipment related Data as TCS PM WO is used per equipment ID

					final String contractWhereSQL = " and (maint_ctrt = '" + sContract + "' or instl_ctrt = '"
							+ sContract + "') ";

					rs1 = stmt1.executeQuery("select * from pm_routes where eqnum is null and pmnum = '" + sPMnum
							+ "' and siteid  = '" + sSiteID + "'  ");

					SQLstatement = " select eqnum from equipment where disabled = 'N' and siteid  = '" + sSiteID
							+ "' and orgid = '" + sOrgID + "' " + contractWhereSQL + " and eqnum in "
							+ " ( select distinct eqnum from pm_routes where eqnum is not null and pmnum = '" + sPMnum
							+ "' and siteid = '" + sSiteID + "'  )";

					while (rs1.next()) {

						// breakdown the cases based on PM Coverage
						sEqpt_typ = rs1.getString("eqpt_typ");
						sLoc_typ = rs1.getString("loc_typ");
						sLocation = rs1.getString("location");

						if (sLocation != null) {

							sParent = "";

							if (sEqpt_typ != null) {

								SQLstatement = SQLstatement
										+ " UNION "
										+ " select distinct eqnum from equipment where disabled = 'N' "
										+ contractWhereSQL
										+ " and eqpt_typ = '"
										+ sEqpt_typ
										+ "' and ( location in("
										+ " select distinct location from locations where parent = '"
										+ sLocation
										+ "'   and ORGID = '"
										+ sOrgID
										+ "' and SITEID = '"
										+ sSiteID
										+ "' "
										+ " UNION select distinct location from locations where parent in (select distinct location from locations where parent = '"
										+ sLocation + "'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID
										+ "' ) ) " + " or location = '" + sLocation + "') and ORGID = '" + sOrgID
										+ "' and SITEID = '" + sSiteID + "' ";

							} else {

								SQLstatement = SQLstatement
										+ " UNION "
										+ " select distinct eqnum from equipment where disabled = 'N' "
										+ contractWhereSQL
										+ " and ( location in("
										+ " select distinct location from locations where parent = '"
										+ sLocation
										+ "'   and ORGID = '"
										+ sOrgID
										+ "' and SITEID = '"
										+ sSiteID
										+ "'  "
										+ " UNION select distinct location from locations where parent in (select distinct location from locations where parent = '"
										+ sLocation + "'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID
										+ "' ) ) " + " or location = '" + sLocation + "') and ORGID = '" + sOrgID
										+ "' and SITEID = '" + sSiteID + "' ";

							}

						} else if (sLoc_typ != null) {
							// Global location type Case
							if (sEqpt_typ != null) {

								SQLstatement = SQLstatement + " UNION "
										+ " select distinct eqnum from equipment where disabled = 'N' and eqpt_typ = '"
										+ sEqpt_typ + "' and location in("
										+ " select distinct location from locations where loc_typ = '" + sLoc_typ
										+ "'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) "
										+ "  and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ";
							} else {

								SQLstatement = SQLstatement
										+ " UNION "
										+ " select distinct eqnum from equipment where disabled = 'N' and location in ("
										+ " select distinct location from locations where loc_typ = '" + sLoc_typ
										+ "'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) "
										+ "  and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ";
							}

						} else {

							if (sEqpt_typ != null) {
								SQLstatement = SQLstatement + " UNION "
										+ " select distinct eqnum from equipment where disabled = 'N' and eqpt_typ = '"
										+ sEqpt_typ + "' and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' "
										+ contractWhereSQL + " ";
							} else {

								SQLstatement = SQLstatement + " UNION "
										+ " select distinct eqnum from equipment where disabled = 'N' and ORGID = '"
										+ sOrgID + "' and SITEID = '" + sSiteID + "' " + contractWhereSQL + " ";
							}
						}
					}

					rs1.close();
					rs1 = null;

					// System.out.println(SQLstatement);

					// create parent PM WO

					mxsession.setSite(sSiteID);

					mxsession.connect();

					WOSetRemote wosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");

					WORemote woremote = (WORemote) wosetremote.add();

					parentWONum = woremote.getString("WONUM");
					woremote.setValue("Route_to_mteam", sRoute_to_mteam, 11L);
					woremote.setValue("description", sPMDesc, 11L);
					woremote.setValue("targstartdate", tempDate, 11L);
					woremote.setValue("Loops_faulty", "N", 11L);
					woremote.setValue("WORKTYPE", "PM", 11L);
					woremote.setValue("PMNUM", sPMnum, 11L);
					woremote.setValue("RECTIFY_STATUS", "N", 11L);
					woremote.setValue("NOTIFY_DT", mxsession.getDate(), 11L);
					woremote.setValue("STATUS", "WAPPR", 11L);
					woremote.setValue("STATUSDATE", mxsession.getDate(), 11L);
					woremote.setValue("WOPRIORITY", sPriority, 11L);
					woremote.setValue("ASS_CNTRTLOGIN", sUsrID, 11L);
					woremote.setValue("ASS_CONTRACTOR", sContractor, 11L);
					woremote.setValue("CONTRACT", sContract, 11L);
					woremote.setValue("lst_svc_dt", lastCompDate, 11L);
					woremote.setValue("wo2", "TCSWOPM", 11L);
					wosetremote.save();
					System.out.println("Parent PM WO No generated = " + parentWONum);

					// generating task WO for current PM for equipment records
					rs1 = stmt1.executeQuery("select location,eqnum,eqpt_typ from equipment where disabled = 'N' "
							+ "  and siteid = '" + sSiteID + "' and ORGID = '" + sOrgID + "' and eqnum in ("
							+ SQLstatement + ") " + contractWhereSQL + " order by eqnum");

					System.out.println("select location,eqnum,eqpt_typ from equipment where disabled = 'N' "
							+ "  and siteid = '" + sSiteID + "' and ORGID = '" + sOrgID + "' and eqnum in ("
							+ SQLstatement + ") " + contractWhereSQL + " order by eqnum");
					while (rs1.next()) {

						//
						// Task WO creation start
						//

						sEqnum = rs1.getString("eqnum");
						sEqpt_typ = rs1.getString("eqpt_typ");
						sLocation = rs1.getString("location");

						if (sEqnum != null) {

							// check for location type
							rs2 = stmt2.executeQuery("select loc_typ from locations where location = '" + sLocation
									+ "' " + " and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ");

							if (rs2.next()) {
								sLoc_typ = rs2.getString("loc_typ");
							}
							rs2.close();
							rs2 = null;

							//
							// getting last completion Date based on PM
							//
							lastCompDate = null;

							rs2 = stmt2
									.executeQuery("select max(ACT_COMP_PM_DT) as lst_svc_dt_max from workorder where (status = 'CLOSE' or status = 'COMP') and PMnum in ( "
											+ " select distinct PMnum from PM where PM_TYP = '"
											+ sPm_typ
											+ "'  and siteid  = '"
											+ sSiteID
											+ "' and orgid = '"
											+ sOrgID
											+ "'	) "
											+ " and eqnum = '"
											+ sEqnum
											+ "'  and siteid  = '"
											+ sSiteID
											+ "' and orgid = '" + sOrgID + "' ");

							if (rs2.next()) {
								lastCompDate = rs2.getDate("lst_svc_dt_max");
							}
							rs2.close();
							rs2 = null;

							if (lastCompDate == null) {
								lastCompDate = rs.getDate("lastcompdate");
							}

							Calendar schedulePmDate = Calendar.getInstance();
							schedulePmDate.setTime(lastCompDate);

							tempInt = 0;
							if (sAdjnext_due.equalsIgnoreCase("Y")) {
								//
								// Override Case
								//
								if (ext_date != null) {
									if (sFreqUnit.equalsIgnoreCase("DAYS")) {
										// Days Case
										tempInt = -1 * frequency;
										schedulePmDate.add(Calendar.DATE, tempInt);
									} else if (sFreqUnit.equalsIgnoreCase("WEEKS")) {
										// Week Case
										tempInt = -1 * frequency * 7;
										schedulePmDate.add(Calendar.DATE, tempInt);
									} else if (sFreqUnit.equalsIgnoreCase("MONTHS")) {
										// Months Case
										tempInt = -1 * frequency;
										schedulePmDate.add(Calendar.MONTH, tempInt);
									} else {
										// Year Case
										tempInt = -1 * frequency;
										schedulePmDate.add(Calendar.YEAR, tempInt);
									}
								} else {
									sAdjnext_due = "N";
								}

								//
								// End of Override Case
								//
							}

							if (sAdjnext_due.equalsIgnoreCase("N")) {
								if (sFreqUnit.equalsIgnoreCase("DAYS")) {
									// Days Case
									tempInt = frequency;
									schedulePmDate.add(Calendar.DATE, tempInt);
								} else if (sFreqUnit.equalsIgnoreCase("WEEKS")) {
									// Week Case
									tempInt = frequency * 7;
									schedulePmDate.add(Calendar.DATE, tempInt);
								} else if (sFreqUnit.equalsIgnoreCase("MONTHS")) {
									// Months Case
									tempInt = frequency;
									schedulePmDate.add(Calendar.MONTH, tempInt);
								} else {
									// Year Case
									tempInt = frequency;
									schedulePmDate.add(Calendar.YEAR, tempInt);
								}
							}

							woremote = (WORemote) wosetremote.add();

							taskWONum = woremote.getString("WONUM");
							woremote.setValue("Route_to_mteam", sRoute_to_mteam, 11L);
							woremote.setValue("Loops_faulty", "N", 11L);
							woremote.setValue("WORKTYPE", "PM", 11L);
							woremote.setValue("ISTASK", "Y", 11L);
							woremote.setValue("PMNUM", sPMnum, 11L);
							woremote.setValue("RECTIFY_STATUS", "N", 11L);
							woremote.setValue("NOTIFY_DT", mxsession.getDate(), 11L);
							woremote.setValue("STATUS", "WAPPR", 11L);
							woremote.setValue("STATUSDATE", mxsession.getDate(), 11L);
							woremote.setValue("WOPRIORITY", sPriority, 11L);
							woremote.setValue("ASS_CNTRTLOGIN", sUsrID, 11L);
							woremote.setValue("ASS_CONTRACTOR", sContractor, 11L);
							woremote.setValue("CONTRACT", sContract, 11L);
							woremote.setValue("PARENT", parentWONum, 11L);
							woremote.setValue("LOC_TYP", sLoc_typ, 11L);
							woremote.setValue("LOCATION", sLocation, 11L);
							woremote.setValue("EQPT_TYP", sEqpt_typ, 11L);
							woremote.setValue("EQNUM", sEqnum, 11L);
							woremote.setValue("lst_svc_dt", lastCompDate, 11L);
							woremote.setValue("sch_pm_dt", schedulePmDate.getTime(), 11L);
							woremote.setValue("wo2", "TCSWOPM", 11L);
							wosetremote.save();
							System.out.println("Task PM WO No generated = " + taskWONum);
						}

						//
						// Task WO creation end
						//

					}

					rs1.close();
					rs1 = null;

					wosetremote.setWhere("wonum='" + parentWONum + "'");
					woremote = (WORemote) wosetremote.getMbo(0);
					woremote.changeStatus("INPRG", new java.util.Date(), "IN PROGRESS");
					wosetremote.save();
					//
					// Initiate Workflow for the parent WO
					//

					System.out.println("Initiating workflow for WO No = " + parentWONum);
					wosetremote.setWhere("wonum='" + parentWONum + "'");
					woremote = (WORemote) wosetremote.getMbo(0);

					woremote.initiateWorkflow("PM AUTO ROUTE");
					wosetremote.save();

					mxsession.disconnect();

					// end of TCS Case
				}

				// ///
				// /// End of Break down by Cases
				// ///
				// ///

				sAdjnext_due = rs.getString("adjnext_due");
				sLeadtimeactive = rs.getString("is_leadtime");
				// ext_date = rs.getDate("ext_date");
				firstdate = rs.getDate("firstdate");
				leadtimeInt = rs.getInt("leadtime");
				// frequency = rs.getInt("frequency");
				pmcounter = rs.getInt("pmcounter");
				// sFreqUnit = rs.getString("frequnit");
				actnextdue_dt = null;
				nextDate = rs.getDate("nextDate");
				lastCompDate = null;

				if (leadtimeInt < 0) {
					leadtimeInt = 0;
				}
				leadtimeInt = -1 * leadtimeInt;

				if (sAdjnext_due.equalsIgnoreCase("Y")) {
					//
					// Override Case
					//
					if (ext_date != null) {
						nextDate = ext_date;
						thecalendar.setTime(nextDate);
						if (sFreqUnit.equalsIgnoreCase("DAYS")) {
							// Days Case
							tempInt = -1 * frequency;
							thecalendar.add(Calendar.DATE, tempInt);
						} else if (sFreqUnit.equalsIgnoreCase("WEEKS")) {
							// Week Case
							tempInt = -1 * frequency * 7;
							thecalendar.add(Calendar.DATE, tempInt);
						} else if (sFreqUnit.equalsIgnoreCase("MONTHS")) {
							// Months Case
							tempInt = -1 * frequency;
							thecalendar.add(Calendar.MONTH, tempInt);
						} else {
							// Year Case
							tempInt = -1 * frequency;
							thecalendar.add(Calendar.YEAR, tempInt);
						}
						lastCompDate = thecalendar.getTime();
					} else {
						sAdjnext_due = "N";
					}

					//
					// End of Override Case
					//
				}

				// update the nextdate,lastcompdate,actnextdue_dt
				//

				if (sAdjnext_due.equalsIgnoreCase("N")) {
					lastCompDate = nextDate;
					thecalendar.setTime(lastCompDate);
					if (sFreqUnit.equalsIgnoreCase("DAYS")) {
						// Days Case
						tempInt = frequency;
						thecalendar.add(Calendar.DATE, tempInt);
					} else if (sFreqUnit.equalsIgnoreCase("WEEKS")) {
						// Week Case
						tempInt = frequency * 7;
						thecalendar.add(Calendar.DATE, tempInt);
					} else if (sFreqUnit.equalsIgnoreCase("MONTHS")) {
						// Months Case
						tempInt = frequency;
						thecalendar.add(Calendar.MONTH, tempInt);
					} else {
						// Year Case
						tempInt = frequency;
						thecalendar.add(Calendar.YEAR, tempInt);
					}

					if (sSiteID.equalsIgnoreCase("TLS")) {
						//
						// set the date to be the 1st date of the month
						//
						thecalendar.set(Calendar.DAY_OF_MONTH, 1);
					}
					nextDate = thecalendar.getTime();
				}

				//
				// end of if sAdjnext_due
				//

				//
				// Lead Time Case
				//

				if (nextDate != null && sLeadtimeactive.equalsIgnoreCase("Y")) {
					thecalendar.setTime(nextDate);
					thecalendar.add(thecalendar.DATE, leadtimeInt);
					actnextdue_dt = thecalendar.getTime();
				} else if (nextDate != null && sLeadtimeactive.equalsIgnoreCase("N")) {
					actnextdue_dt = nextDate;
				}

				//
				// End of Lead Time Case
				//

				// update PM Counter
				pmcounter++;

				// update PM table with latest Data

				if (actnextdue_dt != null && nextDate != null && lastCompDate != null) {

					updatestmt = "  UPDATE PM SET" + " pmcounter = " + pmcounter
							+ ",adjnext_due = 'N',ext_date = null, " + " actnextdue_dt = to_date('"
							+ formatter.format(actnextdue_dt) + "', 'yyyy/mm/dd') " + " ,nextDate = to_date('"
							+ formatter.format(nextDate) + "', 'yyyy/mm/dd') " + " ,lastCompDate = to_date('"
							+ formatter.format(lastCompDate) + "', 'yyyy/mm/dd') " + " WHERE PMNUM = '" + sPMnum
							+ "' AND SITEID = '" + sSiteID + "'  AND ORGID = '" + sOrgID + "'";

					stmt1.executeUpdate(updatestmt);

				}

				// }

				String sDoctype = "";
				// copy link attachment to workorder

				if (sSiteID.equalsIgnoreCase("TCS")) {

					rs1 = stmt1.executeQuery("select * from doctypes where doctype in "
							+ " (select distinct doctype from appdoctype where app = 'TCSPM' and doctype not in "
							+ " (select distinct doctype from appdoctype where app = 'TCSWOPM')  AND SiteID = '"
							+ sSiteID + "' AND ORGID = '" + sOrgID + "' ) ");

					while (rs1.next()) {

						sDoctype = rs1.getString("DOCTYPE");

						updatestmt = " INSERT INTO appdoctype (APP,DOCTYPE,SITEID,ORGID)  " + " VALUES ('TCSWOPM','"
								+ sDoctype + "','" + sSiteID + "','" + sOrgID + "')  ";

						stmt2.executeUpdate(updatestmt);

					}

					updatestmt = " DELETE FROM DOCLINKS WHERE KEYTABLE = 'WORKORDER' AND KEYCOLUMN = 'WONUM' AND KEYVALUE = '"
							+ parentWONum + "' " + " AND SITEID = '" + sSiteID + "' AND ORGID = '" + sOrgID + "'  ";

					stmt2.executeUpdate(updatestmt);

					rs1 = stmt1
							.executeQuery("select * from doclinks where document not in (select distinct document from doclinks where KEYTABLE = 'WORKORDER' and KEYCOLUMN = 'WONUM' and KEYVALUE = '"
									+ parentWONum
									+ "') "
									+ "and doctype in (select distinct doctype from appdoctype where app = 'TCSWOPM') AND SiteID = '"
									+ sSiteID + "' AND ORGID = '" + sOrgID + "'");

					while (rs1.next()) {

						sDoctype = rs1.getString("DOCTYPE");

						updatestmt = " INSERT INTO DOCLINKS  (DOCUMENT,KEYTABLE,KEYCOLUMN,KEYVALUE,DOCTYPE,SITEID,ORGID,GETLATESTVERSION,PRINTTHRULINK,COPYLINKTOWO,CREATEBY,CHANGEBY,CREATEDATE,CHANGEDATE)  "
								+ " VALUES ('"
								+ rs1.getString("DOCUMENT")
								+ "','WORKORDER','WONUM','"
								+ parentWONum
								+ "','"
								+ sDoctype
								+ "','"
								+ sSiteID
								+ "','"
								+ sOrgID
								+ "','Y','Y','N','"
								+ usrlogname.toUpperCase()
								+ "','"
								+ usrlogname.toUpperCase()
								+ "'"
								+ " , to_date('"
								+ formatter.format(now)
								+ "', 'yyyy/mm/dd'), to_date('"
								+ formatter.format(now)
								+ "', 'yyyy/mm/dd') )  ";

						stmt2.executeUpdate(updatestmt);
					}
				}

			} // end of rs.next()

			if (con != null)
				con.close();
			con = null;

		} catch (Exception e) {
			System.out.println(e.toString());
		}

		System.out.println("PM WO Auto Generation end");

	}

}
