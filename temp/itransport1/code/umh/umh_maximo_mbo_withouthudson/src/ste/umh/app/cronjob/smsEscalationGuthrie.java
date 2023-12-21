
package ste.umh.app.cronjob;


import java.io.*;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import psdi.server.SimpleCronTask;
import psdi.server.*;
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



public class smsEscalationGuthrie extends SimpleCronTask
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2005/07/18 07:22:56 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: smsEscalationGuthrie.java,v $
 	 *	@Revision History Revision 1.5  2005/07/18 07:22:56  adji
 	 *	@Revision History adji20050718: additional requirement to exclude escalation on equipment SMSSERVICE,STAGING,GLIDELINK,EMASLINK
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	private String maximoDirectory = "";
	private String maximoPassword = "";
	private String maximoUserName = "";
	private java.sql.Connection  con = null;
    private String serverName,dbServerName,dbSite;
    private String portNumber,dbPortNumber;
    private String databaseName,dbDatabaseName;
    private String userName,dbUserName ;
    private String password,dbPassword ;
    private String downloadpath ;
    private String temp_path = "";
    
    public smsEscalationGuthrie()
    {
    	
    }

    public void init()
    {
        try
        {
        	MXServer mxServer =  MXServer.getMXServer();
        	maximoDirectory = mxServer.getConfig().getProperty("mxe.home") + "/";
        	maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
        	maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
        	
    		Properties pt = new Properties();
					
					
			InputStream configStream = new FileInputStream(maximoDirectory + "masterCron.properties");

			pt.load(configStream);
	 		
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = maximoUserName;
	 		dbPassword= maximoPassword;
        	
        	
        }
        catch(Exception exception)
        {
            System.out.println("smsEscalationGuthrie - Exception.");
            exception.printStackTrace();
            return;
        }
    }

    public String getName()
    {
        return "smsEscalationGuthrie";
    }

    public void cronAction()
    {
    	
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sWONum,SQLstatement,sMessage,sMobilePhone;
    	java.sql.Connection  con = null;
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
		formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
       		
    	System.out.println("SMS Escalation for EMAS start");
				
    	try{
    		    
			Properties pt = new Properties();					
			InputStream configStream = new FileInputStream(maximoDirectory + "masterCron.properties");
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
			
			
			System.gc();
			
			//	EMAS WO Check
	    	rs = stmt.executeQuery("select * from maximo.workorder where " +
	    	" STATUS = 'APPR' and TARG_RESP_DT <= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
	    	" and rmk_escalation is null and ASS_CONTRACTOR = 'GUTHRIE' and ORGID = 'LTA' and siteid = 'EMAS' " +
	    	" and eqnum NOT in ('SMSSERVICE','STAGING','GLIDELINK','EMASLINK') ");
	    	
	    	
	    	
			while (rs.next()) {
				
			    sWONum = rs.getString("wonum");
			    
			    sMessage = "wo: "+sWONum+" has not received response from contractor.";
			    
					
		    	rs1 = stmt1.executeQuery("select distinct mobilephone from labor where laborcode in (" +
				"	select respparty from woassignmntparty where woassignmntqueueid  in " +
				"	(select sup_grp from companies where company = 'GUTHRIE') ) ");
				
				sMobilePhone = "";
				while (rs1.next()) {

			    // insert into sms table

				sMobilePhone = rs1.getString("mobilephone");
				
                SQLstatement = "INSERT INTO UMHINTERFACE.UMH_SMS_TEMP_T(LOGDATETIME,MESSAGE,PHONE_NO,SENTOK) " +
                " VALUES(to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss') , '" + sMessage + "','" + sMobilePhone + "', 'false')";
                    
                    
				stmt1.executeUpdate(SQLstatement);
							
				}
			
	    		rs1.close();
	            rs1 = null;
	            
				// update the current WO
				
			    sMessage = "sms escalation sent to supervisor at: {"+ formatter.format(now) + ":00}";
			    System.out.println(sMessage);
								
				SQLstatement = "  UPDATE maximo.workorder SET " +
	                		" rmk_escalation = '"+sMessage+"'  " +
	                		" WHERE wonum = '"+sWONum+"' and ASS_CONTRACTOR = 'GUTHRIE' and ORGID = 'LTA' and siteid = 'EMAS' ";        		
		                
				stmt1.executeUpdate(SQLstatement);
				
				
                    
                    
						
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