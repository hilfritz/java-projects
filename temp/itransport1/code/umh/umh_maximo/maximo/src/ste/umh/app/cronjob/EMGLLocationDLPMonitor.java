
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
import ste.emas.app.location.*;
import ste.glide.app.location.*;
import ste.tls.app.location.*;
import psdi.server.*;
import java.io.FileWriter;



public class EMGLLocationDLPMonitor {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:38:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: EMGLLocationDLPMonitor.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:38:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void EMGLLocationDLPMonitor(){
	 	
	 	
	}
	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sLocation,sSiteID,sOrgID,sContractID,sLoc_typ;
    	java.sql.Connection  con = null;
    	int serviceContractNum,exitFlag,monitorVariable;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");       	
       	java.util.Date sDLPEndDate ;
       	Calendar theCalendar = Calendar.getInstance();
      	theCalendar.add(Calendar.DATE, 1);
      	java.util.Date xPiryDate1 = theCalendar.getTime();
       	
       		
    	
    	try{
    		
	        java.util.Date date = new java.util.Date();
	        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	        System.out.println(simpledateformat.format(date));
	        simpledateformat = new SimpleDateFormat("yyyyMMdd");
        	FileWriter fw= new FileWriter(args[0] + "EMGLLocationDLPMonitorLog.txt",true);
        	


        	monitorVariable = 0;
	      	
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);
			
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	 		dbPassword=pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
	 		monitorVariable=Integer.parseInt(pt.getProperty("MAX_DLP_MONITOR").trim());
	 		monitorVariable++;
	 		
			GregorianCalendar currentCalendar = new GregorianCalendar();
	      	currentCalendar.add(GregorianCalendar.DATE, monitorVariable);
	      	java.util.Date xPiryDate = currentCalendar.getTime();
      	
	    	
	        // JDBC driver loading
	       
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	        
			
			con=DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword);
			
			stmt = con.createStatement();
			stmt1 = con.createStatement();
			
			//update contract route flag if the flag is blank and End Date is greater than today
			stmt.executeUpdate("update maximo.locations set CNTRT_ROUTE_FLG = 'D' where location in " +
			"( " +
			"select maximo.locations.location from maximo.locations  " +
			"LEFT JOIN maximo.servicecontract " +
			"ON maximo.locations.instl_ctrt = maximo.servicecontract.contract " +
			"where instl_ctrt is not null and end_dt >= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss') and CNTRT_ROUTE_FLG is null " +
			")" );
							
			System.out.println("Contract Route Flag for Locations has been updated.\nContinue with the next processing.");
			
			
			rs = stmt.executeQuery("select maximo.locations.loc_typ,maximo.locations.maint_ctrt,maximo.locations.location,maximo.locations.siteid, " +
			"EXT_EXP_DT,EXT_DT,EXP_DT,END_DT,maximo.locations.ORGID from maximo.locations  " +
			"LEFT JOIN maximo.servicecontract  " +
			"ON maximo.locations.instl_ctrt = maximo.servicecontract.contract  " +
			"where instl_ctrt is not null and CNTRT_ROUTE_FLG = 'D'  and maximo.locations.siteid <> 'TLS'" );
			
			
			
			
			while (rs.next()){
				
				System.gc();
				
			    sLocation = rs.getString("LOCATION");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    sDLPEndDate = null;
			    sContractID = null;
			    sContractID = rs.getString("maint_ctrt");
			    sLoc_typ = rs.getString("loc_typ");
			    
				sDLPEndDate = rs.getDate("EXT_EXP_DT");
				if(sDLPEndDate == null){
					sDLPEndDate = rs.getDate("EXT_DT");
					if(sDLPEndDate == null){
						sDLPEndDate = rs.getDate("EXP_DT");
						if(sDLPEndDate == null){
							sDLPEndDate = rs.getDate("END_DT");
						}
					}							
				}
				
				if(sDLPEndDate != null && sContractID == null){
					
					System.out.println("DLP Expiry Monitor for Location = " + sLocation + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID );
					
					//check if the DLP period expired within the monitoring period
					
					if(sDLPEndDate.after(now) && sDLPEndDate.before(xPiryDate)){
						
						//look for a valid maintenance contract whose location matches and contract start date later than
						//current maintenance expiry date 
						
						rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    		" and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "') " +
				    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
			    			" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')     and ORGID = '" + sOrgID + "' ");
		    	
			    		serviceContractNum = 0;
				    	if(rs1.next()){			
						serviceContractNum = rs1.getInt("serviceContractNum");
						}
						rs1.close();
						rs1 = null;	
					
						if(serviceContractNum > 0){
							//Maintenance contract exist
						 
						 	fw.write("DLP Expiry Monitor,Maintenance Contract Found for Location = " + sLocation + ",Contract ID = " + sContractID + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID + ",Contract Route = M " );
							
						}
						else{
							
							rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    		  " and contract in (select distinct contract from serv_coverage where Location is null and loc_typ = '"+sLoc_typ+"' and siteid = '" + sSiteID + "') " +
				    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
			    			  " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')     and ORGID = '" + sOrgID + "' ");
		    	
				    		serviceContractNum = 0;
					    	if(rs1.next()){			
							serviceContractNum = rs1.getInt("serviceContractNum");
							}
							rs1.close();
							rs1 = null;	
							
							if(serviceContractNum > 0){
								//Maintenance contract exist
							 
							 	fw.write("DLP Expiry Monitor,Maintenance Contract Found for Location = " + sLocation + ",Contract ID = " + sContractID + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID + ",Contract Route = M " );
								
							}
							else{
								// Maintenance contract does not exist
								
								fw.write("DLP Expiry Monitor,Missing Maintenance Contract for Location = " + sLocation + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID + ",Contract Route = M " );
							}
							
						}
						
			
			
					}

				}
				
				
				
				
				
				
			}
				
				
				
				
				if(con!=null)con.close();
				con=null;
				
        		fw.close();
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	
    }
    
    
	
}