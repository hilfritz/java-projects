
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



public class smsEscalation {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:40:20 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: smsEscalation.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void smsEscalation(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sWONum,SQLstatement,sMessage,sMobilePhone;
    	java.sql.Connection  con = null;
		ResultSet rs,rs1;
		Statement stmt;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
		formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
       		
    	System.out.println("SMS Escalation for EMAS start");
				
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
			
			
			System.gc();
			
			//EMAS WO Check
	    	rs = stmt.executeQuery("select * from maximo.workorder where " +
	    	" TARG_RESP_DT >= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
	    	" and rmk_escalation is null and ASS_CONTRACTOR = 'GUTHRIE' and ORGID = 'LTA' and siteid = 'EMAS' ");
	    	
	    	
	    	
			while (rs.next()) {
				
			    sWONum = rs.getString("wonum");
			    
			    sMessage = "wo: "+sWONum+" has not received response from contractor.";
			    
					
		    	rs1 = stmt.executeQuery("select distinct mobilephone from labor where laborcode in (" +
				"	select respparty from woassignmntparty where woassignmntqueueid  in " +
				"	(select sup_grp from companies where company = 'GUTHRIE') ) ");
				
				sMobilePhone = "";
				while (rs1.next()) {

			    // insert into sms table

				sMobilePhone = rs.getString("mobilephone");
				
                SQLstatement = "INSERT INTO UMHINTERFACE.UMH_SMS_TEMP_T(LOGDATETIME,MESSAGE,PHONE_NO,SENTOK) " +
                " VALUES(to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss') , '" + sMessage + "','" + sMobilePhone + "', 'false')";
                    
                    
				stmt.executeUpdate(SQLstatement);
							
				}
			
	    		rs1.close();
	            rs1 = null;
	            
				// update the current WO
				
			    sMessage = "sms escalation sent to supervisor at: {"+ formatter.format(now) + ":00}";
								
				SQLstatement = "  UPDATE maximo.workorder SET " +
	                		" rmk_escalation = '"+sMessage+"'  " +
	                		" WHERE wonum = '"+sWONum+"' and ASS_CONTRACTOR = 'GUTHRIE' and ORGID = 'LTA' and siteid = 'EMAS' ";        		
		                
				stmt.executeUpdate(SQLstatement);
				
				
                    
                    
						
			}
		
    		rs.close();
            rs = null;
                
			
			if(con!=null)con.close();
			con=null;
				
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	System.out.println("SMS Escalation for EMAS end");
    	
    	
    }
    
}