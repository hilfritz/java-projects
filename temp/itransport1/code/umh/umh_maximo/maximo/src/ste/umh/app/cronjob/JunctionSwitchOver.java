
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



public class JunctionSwitchOver {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:38:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: JunctionSwitchOver.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:38:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void JunctionSwitchOver(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sLocation,sSiteID,sParent,sOrgID;
    	java.sql.Connection  con = null;
    	int autoKeyNum,seedInt,sJobUID;       	
		ResultSet rs;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
       		
    	System.out.println("Junction Switch Over start");
				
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
			
		
			rs = stmt.executeQuery("SELECT * FROM LOC_CHNG_LST " + 
			"WHERE PROC_DT is null AND TRGT_DT <= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')    ORDER BY job_no");
			
			System.out.println("Junction Switch Over Cron Jobs Running at '" + formatter.format(now) + ":00' " );			
				
			sLocation = "";
			sSiteID = "";
			sParent = "";
			sOrgID = "";
			sJobUID = 0;
			String updatestmt = "";
			
			
			while (rs.next()) {
		
				
				System.gc();
			    sLocation = rs.getString("LOCATION");
			    sParent = rs.getString("PARENT");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");			
				now = new java.util.Date(); 
				updatestmt = "";
				sJobUID = rs.getInt("JOB_UID");
				
				//update locations table
				updatestmt = "  UPDATE LOCATIONS SET" +
	                		" PARENT = '" + sParent + "'" +
	                		" WHERE LOCATION = '" + sLocation +"' AND SITEID = '"+sSiteID+"'  AND ORGID = '"+sOrgID+"'" ;        		
		
				
				stmt1.executeUpdate(updatestmt); 
				
				//update maintenance contract to blank to initialize the contract ID
				
				// LED,POLE,CNTLR,JUNCTION Maintenance Contract
				
				updatestmt = "  UPDATE LOCATIONS SET" +
	                		" LED_MAINT_CTRT = null,POLE_MAINT_CTRT = null,CTLR_MAINT_CTRT = null ,MAINT_CTRT = null " +
	                		" WHERE LOCATION = '" + sLocation +"' AND SITEID = '"+sSiteID+"'  AND ORGID = '"+sOrgID+"'" ;        		
		
				
				stmt1.executeUpdate(updatestmt); 
				
				
				
				//update junction switch over table table
				updatestmt = "  UPDATE LOC_CHNG_LST SET" +
	                		" PROC_DT = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
	                		" WHERE JOB_UID = " + sJobUID  + " AND SITEID = '"+sSiteID+"'  AND ORGID = '"+sOrgID+"'" ; 
	                		
	            //System.out.println(updatestmt);
				stmt1.executeUpdate(updatestmt);     		
	                		
				System.out.println("Junction Switch Over is successfully completed for Location = " + sLocation +",new Parent = " + sParent + ",SiteID = " + sSiteID + ",OrgID = " + sOrgID );			
				
			}
			
			
			
			
			
			if(con!=null)con.close();
			con=null;
			
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	System.out.println("Junction Switch Over end");
    	
    	
    }
    
}