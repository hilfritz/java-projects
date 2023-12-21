package ste.umh.app.cronjob;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import org.apache.log4j.Logger;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXSession;

/**
 * Class containing the logic for all new PM WO Auto generation cron jobs.
 * This class is used by the other PM WO AutoGeneration classes. 
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationCommon {
	// Log4J Logger
	private static final Logger defaultLogger = Logger.getLogger(PMWOAutoGenerationCommon.class);

    /**
     * Main PM WO generation method
     * 
     * @param configDirectory The directory containing the masterCron.properties file
     * @param siteId The Site ID for which PM WOs have to be generated
     * @param hasMTCode Is a MT Code field applicable for this site?
     */
	public static void generatePM(String configDirectory, String siteId, boolean hasMTCode) {
		generatePM(configDirectory, siteId, hasMTCode, true, null);
	}

    /**
     * Main PM WO generation method
     * 
     * @param configDirectory The directory containing the masterCron.properties file
     * @param siteId The Site ID for which PM WOs have to be generated
     * @param hasMTCode Is a MT Code field applicable for this site?
     * @param logger Specific logger or null if none
     */
	public static void generatePM(String configDirectory, String siteId, boolean hasMTCode, Logger logger) {
		generatePM(configDirectory, siteId, hasMTCode, true, logger);
	}
	
    /**
     * Main PM WO generation method
     * 
     * @param configDirectory The directory containing the masterCron.properties file
     * @param siteId The Site ID for which PM WOs have to be generated
     * @param hasMTCode Is a MT Code field applicable for this site?
     * @param statusToInProgress Do we update the initial status to INPRG?
     * @param logger Specific logger or null if none
     */
	public static void generatePM(String configDirectory, String siteId, boolean hasMTCode, boolean statusToInProgress, Logger logger) {
		if (logger == null) {
			logger = defaultLogger;
		}		
		
		String dbServerName = null;
		String dbPortNumber = null;
		String dbDatabaseName = null;
		String dbUserName = null;
		String dbPassword = null; 
		String sSiteID = null; 
		String sOrgID = null;
		String updatestmt = "";
		String sContractor = "";
		String sContract = "";
		String sUsrID = "";
		String SQLstatement = "";
		String sLocation = "";
		String sLoc_typ = "";
		String sPMnum = "";
		String sEqnum = "";
		String sPriority = "";
		String sPm_typ = "";
		String sPMDesc = "";
		String webServerHost = "";
		String taskWONum = null;
		String sEqpt_typ = null;
		String sAdjnext_due = null;
		String sLeadtimeactive = null;
		String sFreqUnit = null;
		Date nextDate = null;
		Date lastCompDate = null;
		Date ext_date = null;
		Date actnextdue_dt = null;
		int pmcounter = 0;
		int tempInt=0;
		int leadtimeInt = 0;
		int frequency = 0;
		String parentWONum = "";
    	Connection con = null;
    	String usrlogname = "";
    	String usrlogpassword = "";       	
		ResultSet rs = null;
		ResultSet rs1 = null;
		ResultSet rs2 = null;
		Statement stmt = null;
		Statement stmt1 = null;
		Statement stmt2 = null;
		Date now = new java.util.Date();
		Date tempDate = new java.util.Date();
       	Format formatter;
       	String exclusionDate = " ";
	 	Calendar thecalendar = Calendar.getInstance();
	 	String mtCode = ""; // MT Code if applicable
 	 	String mtCodeSubQuery = ""; // SQL subquery, will only be populated for sites with MT CODE, remains empty for other sites
       		
	 	logger.debug("PM WO Auto Generation start");
				
    	try{
    		    
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(configDirectory + "masterCron.properties");
			pt.load(configStream);
			
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	 		dbPassword= pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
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
			con=DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword);
			stmt = con.createStatement();
			stmt1 = con.createStatement();
			stmt2 = con.createStatement();
			
	 		//
	 		//check today date if holiday , saturday, or sunday
	 		//	 		
       		formatter = new SimpleDateFormat("yyyy/MM/dd");
	 		rs1 = stmt1.executeQuery("select count(*) as holidayNum from holiday where holidaydate = to_date('"+formatter.format(now)+"', 'yyyy/mm/dd')  and ORGID = 'LTA'");
	
	 		tempInt=0;
	    	if(rs1.next()) {
	    	tempInt = rs1.getInt("holidayNum");	
			}
			rs1.close();
			rs1 = null;	
			
			if(tempInt > 0) {
				exclusionDate = exclusionDate + "  AND IS_HLDY = 'N'  " ;
			}
 			
       		formatter = new SimpleDateFormat("EEE");
 			if(formatter.format(now).toString().equalsIgnoreCase("sat") || formatter.format(now).toString().equalsIgnoreCase("sun")){
				exclusionDate = exclusionDate + "  AND IS_SSDY = 'N'  " ;
 			}
 		
	 		//
	 		//	end of check if holiday, saturday or sunday
	 		//
       		formatter = new SimpleDateFormat("yyyy/MM/dd");			

			rs = stmt.executeQuery("SELECT * FROM PM " + 
			" WHERE siteid = '" + siteId + "' and PM_TYP is not null and actnextdue_dt is not null " +
			" and lastcompdate is not null and nextdate is not null " +
			" and firstdate <= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd')  " +
			" and actnextdue_dt <= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd') " +
			" and contract in ( " +
			" select distinct contract from servicecontract where " +
			" end_dt >= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd') " +
			" or EXP_DT >= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd') " +	
			" or EXT_DT >= to_date('" + formatter.format(now) + "', 'yyyy/mm/dd') " +			
			" )   "+exclusionDate+" and disabled = 'N'  ORDER BY PMNUM,SITEID");

			logger.debug("PM WO Auto Generation Running at '" + formatter.format(now) + "' " );			
			String sRoute_to_mteam = "";	
			sSiteID = "";
			sOrgID = "";
			
			while (rs.next()) {				
				System.gc();
				
		 		sPMnum = rs.getString("PMNUM");
		 		sPm_typ = rs.getString("PM_TYP");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
//			    is_loc = rs.getString("is_loc");
			    nextDate = rs.getDate("nextdate");
//			    lastStartDate = rs.getDate("laststartdate");
		 		pmcounter = rs.getInt("pmcounter");
		 		sContract = rs.getString("contract");
		 		sRoute_to_mteam = rs.getString("Route_to_mteam");
		 		sPriority = rs.getString("Priority");
		 		sPMDesc = rs.getString("description");
		 		lastCompDate = null;
		 		
		 		if (hasMTCode) {
		 			mtCode = rs.getString("MT_CODE");
					mtCodeSubQuery = " MT_CODE = '" + mtCode + "' and ";
		 		}
		 				    
	 			tempDate = 	rs.getDate("nextDate");
			    
		 		// get contractor ID and login ID
		 		sContractor = "";
		 		sUsrID = "";
				rs1 = stmt1.executeQuery("select vendor from servicecontract where contract = '"+sContract+"'  and siteid  = '"+sSiteID+"' and orgid = '"+sOrgID+"' ");
		 		
		    	if(rs1.next()) {			
		    		sContractor = rs1.getString("vendor");
				}
				rs1.close();
				rs1 = null;	
				
				if(sSiteID.equalsIgnoreCase(siteId)) {
					//getting equipment related Data as siteId PM WO is used per equipment ID			 		
					rs1 = stmt1.executeQuery("select * from pm_routes where eqnum is null and pmnum = '"+sPMnum+"' and siteid  = '"+sSiteID+"'  ");
			
					SQLstatement = " select eqnum from equipment where disabled = 'N' and siteid  = '"+sSiteID+"' and orgid = '"+sOrgID+"' and eqnum in " +
					" ( select distinct eqnum from pm_routes where eqnum is not null and pmnum = '"+sPMnum+"' and siteid = '"+sSiteID+"'  )" ;
			 			
			 		while (rs1.next()) {
			 			
			 			// breakdown the cases based on PM Coverage
						sEqpt_typ = rs1.getString("eqpt_typ");
						sLoc_typ = rs1.getString("loc_typ");
						sLocation = rs1.getString("location");
						
						if(sLocation != null ) {
							
							if(sEqpt_typ != null) {
									
								SQLstatement = SQLstatement + " UNION " +
								" select distinct eqnum from equipment where " + mtCodeSubQuery + " disabled = 'N' and eqpt_typ = '"+sEqpt_typ+"' and ( location in(" +
								" select distinct location from locations where parent = '"+sLocation+"'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " +
								" UNION select distinct location from locations where parent in (select distinct location from locations where parent = '"+sLocation+"'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) ) " +
								" or location = '"+sLocation+"') and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " ;
								
							} else {
								
								SQLstatement = SQLstatement + " UNION " +
								" select distinct eqnum from equipment where " + mtCodeSubQuery + " disabled = 'N' and ( location in(" +
								" select distinct location from locations where parent = '"+sLocation+"'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " +
								" UNION select distinct location from locations where parent in (select distinct location from locations where parent = '"+sLocation+"'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) ) " +
								" or location = '"+sLocation+"') and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " ;
															
							}
							
						} else if(sLoc_typ != null ) {
							
							// Global location type Case	
							if(sEqpt_typ != null) {								
							
									SQLstatement = SQLstatement + " UNION " +
									" select distinct eqnum from equipment where " + mtCodeSubQuery + " disabled = 'N' and eqpt_typ = '"+sEqpt_typ+"' and location in(" +
									" select distinct location from locations where loc_typ = '"+sLoc_typ+"'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) " +
									"  and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " ;
							
							} else {
							
									SQLstatement = SQLstatement + " UNION " +
									" select distinct eqnum from equipment where " + mtCodeSubQuery + " disabled = 'N' and location in(" +
									" select distinct location from locations where loc_typ = '"+sLoc_typ+"'   and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) " +
									"  and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " ;		
							}
						
						} else {
								
								if(sEqpt_typ != null) {								
										SQLstatement = SQLstatement + " UNION " +
										" select distinct eqnum from equipment where " + mtCodeSubQuery + " disabled = 'N' and eqpt_typ = '"+sEqpt_typ+"' and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " ;

								} else {
								
										SQLstatement = SQLstatement + " UNION " +
										" select distinct eqnum from equipment where " + mtCodeSubQuery + " disabled = 'N' and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  " ;		
								}
							}
			 		}
			 		
					rs1.close();
					rs1 = null;	
					
	            	// create parent PM WO
					mxsession.setSite(sSiteID);
			    	mxsession.connect();
					WOSetRemote wosetremote = (WOSetRemote)mxsession.getMboSet("WORKORDER");
					WORemote woremote = (WORemote) wosetremote.add();
					parentWONum = woremote.getString("WONUM");
					woremote.setValue("Route_to_mteam",sRoute_to_mteam,11L);
					woremote.setValue("description",sPMDesc,11L);	
					woremote.setValue("targstartdate",tempDate,11L);
					woremote.setValue("Loops_faulty","N",11L);
					woremote.setValue("WORKTYPE","PM",11L);
					woremote.setValue("PMNUM",sPMnum,11L);
					woremote.setValue("RECTIFY_STATUS","N",11L);
					woremote.setValue("NOTIFY_DT",mxsession.getDate(),11L);
					woremote.setValue("STATUS","WAPPR",11L);
					woremote.setValue("STATUSDATE",mxsession.getDate(),11L);
					woremote.setValue("WOPRIORITY",sPriority,11L);
					woremote.setValue("ASS_CNTRTLOGIN",sUsrID,11L);
					woremote.setValue("ASS_CONTRACTOR",sContractor,11L);
					woremote.setValue("CONTRACT",sContract,11L);
					woremote.setValue("lst_svc_dt",lastCompDate,11L);
					woremote.setValue("wo2", siteId + "WOPM",11L);
					
					if (hasMTCode) {
						woremote.setValue("MT_CODE", mtCode, 11L);
					}
					
					wosetremote.save();
					logger.debug("Parent PM WO No generated = " + parentWONum);

			 		// generating task WO for current PM for equipment records
			 		rs1 = stmt1.executeQuery("select location,eqnum,eqpt_typ from equipment where disabled = 'N' " +
			 		"  and siteid = '"+sSiteID+"' and ORGID = '" + sOrgID + "' and eqnum in (" + SQLstatement + ") order by eqnum");
			
			 		while (rs1.next()) {

			 			//
						//Task WO creation start
						//
						sEqnum = rs1.getString("eqnum");
						sEqpt_typ = rs1.getString("eqpt_typ");
						sLocation = rs1.getString("location");
						
						if(sEqnum!= null) {
							//check for location type
							rs2 = stmt2.executeQuery("select loc_typ from locations where location = '"+sLocation+"' " +
									" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  ");
					 		
					    	if(rs2.next()) {			
					    		sLoc_typ = rs2.getString("loc_typ");
					    	}
							rs2.close();
							rs2 = null;	
							
							//
				    		//  getting last completion Date based on PM
				    		//
				    		lastCompDate = null;
			    
							rs2 = stmt2.executeQuery("select max(ACT_COMP_PM_DT) as lst_svc_dt_max from workorder where (status = 'CLOSE' or status = 'COMP') and PMnum in ( " +
							" select distinct PMnum from PM where PM_TYP = '"+sPm_typ+"'  and siteid  = '"+sSiteID+"' and orgid = '"+sOrgID+"'	) " +
							" and eqnum = '"+sEqnum+"'  and siteid  = '"+sSiteID+"' and orgid = '"+sOrgID+"' ");
							 		
					    	if(rs2.next()) {			
					    		lastCompDate = rs2.getDate("lst_svc_dt_max");
							}
							rs2.close();
							rs2 = null;	
				    
						    if(lastCompDate == null) {
						    	lastCompDate = rs.getDate("lastcompdate");
						    }
				    
							woremote = (WORemote) wosetremote.add();
							
							taskWONum = woremote.getString("WONUM");
							woremote.setValue("Route_to_mteam",sRoute_to_mteam,11L);
							woremote.setValue("Loops_faulty","N",11L);
							woremote.setValue("WORKTYPE","PM",11L);
							woremote.setValue("ISTASK","Y",11L);
							woremote.setValue("PMNUM",sPMnum,11L);
							woremote.setValue("RECTIFY_STATUS","N",11L);
							woremote.setValue("NOTIFY_DT",mxsession.getDate(),11L);
							woremote.setValue("STATUS","WAPPR",11L);
							woremote.setValue("STATUSDATE",mxsession.getDate(),11L);
							woremote.setValue("WOPRIORITY",sPriority,11L);
							woremote.setValue("ASS_CNTRTLOGIN",sUsrID,11L);
							woremote.setValue("ASS_CONTRACTOR",sContractor,11L);
							woremote.setValue("CONTRACT",sContract,11L);					
							woremote.setValue("PARENT",parentWONum,11L);
							woremote.setValue("LOC_TYP",sLoc_typ,11L);
							woremote.setValue("LOCATION",sLocation,11L);
							woremote.setValue("EQPT_TYP",sEqpt_typ,11L);
							woremote.setValue("EQNUM",sEqnum,11L);
							woremote.setValue("lst_svc_dt",lastCompDate,11L);
							woremote.setValue("wo2", siteId + "WOPM",11L);
							
							if (hasMTCode) {
								woremote.setValue("MT_CODE", mtCode, 11L);
							}
							
							wosetremote.save();
							logger.debug("Task PM WO No generated = " + taskWONum);
							
						}
				 		
						//
						//Task WO creation end
						//
			 		}
			 		
					rs1.close();
					rs1 = null;	

					if (statusToInProgress) {
						wosetremote.setWhere("wonum='" + parentWONum + "'");
						woremote = (WORemote)wosetremote.getMbo(0);
						woremote.changeStatus("INPRG", new java.util.Date(), "IN PROGRESS");
						wosetremote.save();
					}
					
					//
					//	Initiate Workflow for the parent WO
					//
					logger.debug("Initiating workflow for WO No = " + parentWONum);
					wosetremote.setWhere("wonum='"+parentWONum+"'");
					woremote = (WORemote) wosetremote.getMbo(0);
					
					woremote.initiateWorkflow("PM AUTO ROUTE");
					wosetremote.save();
					
			    	mxsession.disconnect();

			    	//end of siteId Case	
				}
		 			
					sAdjnext_due = rs.getString("adjnext_due");
					sLeadtimeactive = rs.getString("is_leadtime");
			 		ext_date = rs.getDate("ext_date");
//			 		firstdate = rs.getDate("firstdate");
				    leadtimeInt = rs.getInt("leadtime");
				    frequency = rs.getInt("frequency");
				    pmcounter = rs.getInt("pmcounter");
				    sFreqUnit = rs.getString("frequnit");
				    actnextdue_dt = null;
				    nextDate = rs.getDate("nextDate");
				    lastCompDate = null;
				    
				    if(leadtimeInt < 0){
				    	leadtimeInt = 0;
				    }
				    leadtimeInt = -1 * leadtimeInt;	
					
					if(sAdjnext_due.equalsIgnoreCase("Y")) {
						//
						//	Override Case
						//
						if(ext_date != null){
							nextDate = ext_date;
					    	thecalendar.setTime(nextDate);
							if(sFreqUnit.equalsIgnoreCase("DAYS")) {
								//Days Case					
					    	 	tempInt = -1 * frequency;
					    	 	thecalendar.add(Calendar.DATE, tempInt);
							} else if(sFreqUnit.equalsIgnoreCase("WEEKS")) {
								//Week Case
					    	 	tempInt = -1 * frequency * 7;
					    	 	thecalendar.add(Calendar.DATE, tempInt);
							} else if(sFreqUnit.equalsIgnoreCase("MONTHS")) {
								//Months Case
					    	 	tempInt = -1 * frequency;
					    	 	thecalendar.add(Calendar.MONTH, tempInt);
							} else {
								//Year Case
					    	 	tempInt = -1 * frequency;
					    	 	thecalendar.add(Calendar.YEAR, tempInt);
							}
							lastCompDate = thecalendar.getTime();
						} else {						
							sAdjnext_due = "N";
						}
						
						//
						//	End of Override Case
						//
					}
					
		 			//  update the nextdate,lastcompdate,actnextdue_dt
		 			//
		 			if(sAdjnext_due.equalsIgnoreCase("N")) {
	 					
	 					lastCompDate = nextDate;
				    	thecalendar.setTime(lastCompDate);
						if(sFreqUnit.equalsIgnoreCase("DAYS")) {
							//Days Case					
				    	 	tempInt = frequency;
				    	 	thecalendar.add(Calendar.DATE, tempInt);
						} else if(sFreqUnit.equalsIgnoreCase("WEEKS")) {
							//Week Case
				    	 	tempInt = frequency * 7;
				    	 	thecalendar.add(Calendar.DATE, tempInt);
						} else if(sFreqUnit.equalsIgnoreCase("MONTHS")) {
							//Months Case
				    	 	tempInt = frequency;
				    	 	thecalendar.add(Calendar.MONTH, tempInt);
						} else {
							//Year Case
				    	 	tempInt = frequency;
				    	 	thecalendar.add(Calendar.YEAR, tempInt);
						}
						
						if(sSiteID.equalsIgnoreCase("TLS")){
						//
						//  set the date to be the 1st date of the month
						//
							thecalendar.set(Calendar.DAY_OF_MONTH, 1);
						}
						nextDate = thecalendar.getTime();
	 					
	 				}
	 				
	 				//
	 				//end of if sAdjnext_due
		 			//
		 			
					//
					//	Lead Time Case
					//
								
					if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("Y")) {							
			    	 	thecalendar.setTime(nextDate);
			    	 	thecalendar.add(Calendar.DATE, leadtimeInt);
			    	 	actnextdue_dt = thecalendar.getTime();
					} else if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("N")) {
						actnextdue_dt = nextDate;
					}
					
					
					//
					//	End of Lead Time Case
					//
				
		 			//  update PM Counter
		 			pmcounter++;
		 			
		 			//  update PM table with latest Data 		 			
					if(actnextdue_dt != null && nextDate != null && lastCompDate != null) {
						
						updatestmt = "  UPDATE PM SET" +
			                		" pmcounter = "+pmcounter+",adjnext_due = 'N',ext_date = null, " +
			                		" actnextdue_dt = to_date('"+formatter.format(actnextdue_dt)+"', 'yyyy/mm/dd') " +
			                		" ,nextDate = to_date('"+formatter.format(nextDate)+"', 'yyyy/mm/dd') " +
			                		" ,lastCompDate = to_date('"+formatter.format(lastCompDate)+"', 'yyyy/mm/dd') " +
			                		" WHERE PMNUM = '" + sPMnum +"' AND SITEID = '"+sSiteID+"'  AND ORGID = '"+sOrgID+"'" ;        		
				
						
						stmt1.executeUpdate(updatestmt);
						
					}	
		 		
			} // end of rs.next()
					
			if(con!=null) {
				con.close();
			}
			con = null;
        	
    	} catch(Exception e) {
    		logger.error(e.toString(), e);
    	}
    	
    	logger.debug("PM WO Auto Generation end");

    }
}



