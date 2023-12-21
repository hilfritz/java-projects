
package ste.umh.app.cronjob;


import java.*;
import java.lang.*;
import java.util.Properties;
import java.lang.reflect.*;
import java.io.InputStream;
import java.io.*;
import java.text.DateFormat;
import java.sql.*;
import java.text.*;
import java.util.*;
import java.text.DateFormat;
import java.io.Serializable;
import psdi.server.*;
import java.io.FileWriter;



public class PMWOLastCompletionDateMonitor {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/06/22 10:40:20 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: PMWOLastCompletionDateMonitor.java,v $
 	 *	@Revision History Revision 1.4  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void PMWOLastCompletionDateMonitor(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sSiteID,sOrgID;
		String sPMnum,sPm_typ,sAdjnext_due,sLeadtimeactive,sFreqUnit,updatestmt;
		java.util.Date nextDate,lastCompDate,ext_date,firstdate,actnextdue_dt,act_comp_pm_dt;
    	java.sql.Connection  con = null;     	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
	 	Calendar thecalendar = Calendar.getInstance();
	 	int leadtimeInt,frequency,tempInt,pmcounter;
       		
    	System.out.println("PM Last Completion Date Monitor start");
				
    	try{
    		    
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);
			
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	 		dbPassword=pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
	 		
	    	
	        // JDBC driver loading
	       
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	        
			
			con=DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword);
			
			stmt = con.createStatement();
			stmt1 = con.createStatement();
			
			
			
			rs = stmt.executeQuery("SELECT * FROM PM " + 
			"WHERE firstdate <= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
			" or ( actnextdue_dt is null and lastcompdate is null and nextdate is null ) " +
			" and exp_dt >= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and disabled = 'N'  and siteid = 'TLS' ORDER BY PMNUM");
			
			
			System.out.println("PM WO Auto Generation Running at '" + formatter.format(now) + ":00' " );			
			String sRoute_to_mteam = "";	
			sSiteID = "";
			sOrgID = "";
			
			while (rs.next()) {
				updatestmt = "";
				leadtimeInt = 0;
				frequency = 0;
				System.gc();
				
				
				sPMnum = rs.getString("PMNUM");
				sAdjnext_due = rs.getString("adjnext_due");
				sLeadtimeactive = rs.getString("is_leadtime");
		 		ext_date = rs.getDate("ext_date");
		 		firstdate = rs.getDate("firstdate");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    leadtimeInt = rs.getInt("leadtime");
			    frequency = rs.getInt("frequency");
			    pmcounter = rs.getInt("pmcounter");
			    sFreqUnit = rs.getString("frequnit");
			    sPm_typ = rs.getString("PM_TYP");
			    actnextdue_dt = null;
			    nextDate = null;
			    lastCompDate = null;
			    
			    
			    
			    
			    if(leadtimeInt < 0){
			    	leadtimeInt = 0;
			    }
			    leadtimeInt = -1 * leadtimeInt;	
				
				if(sAdjnext_due.equalsIgnoreCase("Y")){
					//
					//	Override Case
					//
					if(ext_date != null){
						nextDate = ext_date;
				    	thecalendar.setTime(nextDate);
						if(sFreqUnit.equalsIgnoreCase("DAYS")){
							//Days Case					
				    	 	tempInt = -1 * frequency;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}else if(sFreqUnit.equalsIgnoreCase("WEEKS")){
							//Week Case
				    	 	tempInt = -1 * frequency * 7;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}
						else if(sFreqUnit.equalsIgnoreCase("MONTHS")){
							//Months Case
				    	 	tempInt = -1 * frequency;
				    	 	thecalendar.add(thecalendar.MONTH, tempInt);
						}
						else{
							//Year Case
				    	 	tempInt = -1 * frequency;
				    	 	thecalendar.add(thecalendar.YEAR, tempInt);
						}
						lastCompDate = thecalendar.getTime();
					}else{						
						sAdjnext_due = "N";
					}
					
					//
					//	End of Override Case
					//
				}
				
				
				
				if(sAdjnext_due.equalsIgnoreCase("N") && pmcounter > 0){
					//
					//	Normal Case
					//
					// 					
					//  check for ACT_COMP_PM_DT from workorder if exist based on PM_TYP
					//
					
//					rs1 = stmt1.executeQuery("select max(act_comp_pm_dt) as max_act_comp_pm_dt from workorder where pmnum in " +
//					" (select distinct PMNUM from PM where pm_typ = '"+sPm_typ+"' and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' )" +
//					" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  ");
			 		
			 		
			 		rs1 = stmt1.executeQuery("select max(act_comp_pm_dt) as max_act_comp_pm_dt from workorder where parent in ( " +
			 		" select distinct wonum from workorder where NOTIFY_DT = ( " +
			 		" select max(NOTIFY_DT) from workorder where status = 'CLOSE' and pmnum in " +
					" ( select distinct PMNUM from PM where pm_typ = '"+sPm_typ+"' and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' )" +
			 		" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' )   " +
			 		" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' ) " +	
			 		" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  ");
			 		
			 		
			 		
			 		
			 		act_comp_pm_dt = null;
			    	if(rs1.next()){			
					act_comp_pm_dt = rs1.getDate("max_act_comp_pm_dt");
					}
					rs1.close();
					rs1 = null;	
					
					if(act_comp_pm_dt!=null){
						lastCompDate = act_comp_pm_dt;
				    	thecalendar.setTime(lastCompDate);
						if(sFreqUnit.equalsIgnoreCase("DAYS")){
							//Days Case					
				    	 	tempInt = frequency;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}else if(sFreqUnit.equalsIgnoreCase("WEEKS")){
							//Week Case
				    	 	tempInt = frequency * 7;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}
						else if(sFreqUnit.equalsIgnoreCase("MONTHS")){
							//Months Case
				    	 	tempInt = frequency;
				    	 	thecalendar.add(thecalendar.MONTH, tempInt);
						}
						else{
							//Year Case
				    	 	tempInt = frequency;
				    	 	thecalendar.add(thecalendar.YEAR, tempInt);
						}
						
						
						//
						//  set the date to be the 1st date of the month
						//
						thecalendar.set(Calendar.DAY_OF_MONTH, 1);
						
						nextDate = thecalendar.getTime();
						
						
					}
					
					
				}
				
				//
				//	First Time Generation of PM Workorder
				//
				if(sAdjnext_due.equalsIgnoreCase("N") && pmcounter==0){
					
					
		    	 	lastCompDate = firstdate;
			    	thecalendar.setTime(lastCompDate);
					if(sFreqUnit.equalsIgnoreCase("DAYS")){
						//Days Case					
			    	 	tempInt = frequency;
			    	 	thecalendar.add(thecalendar.DATE, tempInt);
					}else if(sFreqUnit.equalsIgnoreCase("WEEKS")){
						//Week Case
			    	 	tempInt = frequency * 7;
			    	 	thecalendar.add(thecalendar.DATE, tempInt);
					}
					else if(sFreqUnit.equalsIgnoreCase("MONTHS")){
						//Months Case
			    	 	tempInt = frequency;
			    	 	thecalendar.add(thecalendar.MONTH, tempInt);
					}
					else{
						//Year Case
			    	 	tempInt = frequency;
			    	 	thecalendar.add(thecalendar.YEAR, tempInt);
					}
					
					
					nextDate = thecalendar.getTime();
					actnextdue_dt = null;
					
					while(nextDate.before(now)){
						lastCompDate = nextDate;
				    	thecalendar.setTime(lastCompDate);
						if(sFreqUnit.equalsIgnoreCase("DAYS")){
							//Days Case					
				    	 	tempInt = frequency;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}else if(sFreqUnit.equalsIgnoreCase("WEEKS")){
							//Week Case
				    	 	tempInt = frequency * 7;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}
						else if(sFreqUnit.equalsIgnoreCase("MONTHS")){
							//Months Case
				    	 	tempInt = frequency;
				    	 	thecalendar.add(thecalendar.MONTH, tempInt);
						}
						else{
							//Year Case
				    	 	tempInt = frequency;
				    	 	thecalendar.add(thecalendar.YEAR, tempInt);
						}
						
						nextDate = thecalendar.getTime();
						
					}
					
						//
						//  set the date to be the 1st date of the month
						//
						thecalendar.set(Calendar.DAY_OF_MONTH, 1);
						nextDate = thecalendar.getTime();
					
					
					
				}
				
				//
				//	Lead Time Case
				//
								
				if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("Y")){							
		    	 	thecalendar.setTime(nextDate);
		    	 	thecalendar.add(thecalendar.DATE, leadtimeInt);
		    	 	actnextdue_dt = thecalendar.getTime();
				}else if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("N")){
					actnextdue_dt = nextDate;
				}
				
				
				//
				//	End of Lead Time Case
				//
				
				
       			formatter = new SimpleDateFormat("yyyy/MM/dd");
       		
				if(actnextdue_dt != null && nextDate != null && lastCompDate != null){
					//  update PM table with latest Data from WO
					updatestmt = "  UPDATE PM SET" +
		                		" adjnext_due = 'N',ext_date = null, " +
		                		" actnextdue_dt = to_date('"+formatter.format(actnextdue_dt)+"', 'yyyy/mm/dd') " +
		                		" ,nextDate = to_date('"+formatter.format(nextDate)+"', 'yyyy/mm/dd') " +
		                		" ,lastCompDate = to_date('"+formatter.format(lastCompDate)+"', 'yyyy/mm/dd') " +
		                		" WHERE PMNUM = '" + sPMnum +"' AND SITEID = '"+sSiteID+"'  AND ORGID = '"+sOrgID+"'" ;        		
			
					
					stmt1.executeUpdate(updatestmt); 
					
				}		
				
				
						
						
			} // end of while rs.next()
			
			
			
			if(con!=null)con.close();
			con=null;
			
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	System.out.println("PM Last Completion Date Monitor end");
    	
    	
    }
    
}