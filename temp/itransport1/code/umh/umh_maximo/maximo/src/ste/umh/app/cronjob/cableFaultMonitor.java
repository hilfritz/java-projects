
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



public class cableFaultMonitor {
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2006/01/11 05:21:26 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: cableFaultMonitor.java,v $
 	 *	@Revision History Revision 1.6  2006/01/11 05:21:26  adji
 	 *	@Revision History adji20060111: added (tsk_causecode like 'UG/CABLEFAULTY') or (tsk_causecode like 'UG/CABLESHORTED')
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/09/23 10:02:31  adji
 	 *	@Revision History adji20050923:
 	 *	@Revision History modify sSQLStatement to
 	 *	@Revision History sSQLStatement = "select wonum,parent,location,tsk_causecode from workorder where " +
 	 *	@Revision History 		" location in (select distinct location from locations where junc_typ <> 'JAL' and junc_typ <> 'FS' and siteid = 'TLS') " +
 	 *	@Revision History 		" and siteid = 'TLS' and worktype = 'CM' " +
 	 *	@Revision History 		" and (status = 'CLOSE' or status = 'COMP') and (problemcode IN ('BO', 'FY') and (tsk_causecode like 'UG/CABLE%'))";
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 12:53:45  adji
 	 *	@Revision History adji20050622: set the inventory date to 1 day before execution query for TLS Report
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 10:32:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	
	
	public void cableFaultMonitor(){
	 	
	 	
	}
	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sSiteID,sOrgID,sContractID;
    	java.sql.Connection  con = null;
    	int tempQty;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date();
		java.util.Date inv_date ; 
       	Format formatter;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
       	Calendar theCalendar = Calendar.getInstance();
       		
    	try{
    		
        	FileWriter fw= new FileWriter(args[0] + "cableFaultMonitorLog.txt",true);
        	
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
	        
			System.gc();
			
			con=DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword);
			
			stmt = con.createStatement();
			stmt1 = con.createStatement();
			
			
       		formatter = new SimpleDateFormat("yyyy/MM/dd");
       		
			//
			//	getting related workorder based on problem code and cause code
			//
			
			String sLocation,sParent,sSQLStatement;
          	java.util.Calendar cal1 = java.util.Calendar.getInstance(); 
          	java.util.Calendar cal2 = java.util.Calendar.getInstance();
          	java.util.Date checkDate = new java.util.Date();  
        	double yearDiff,yearDiff1;
        	int below5=0,below10=0,below15=0,below20=0,above20=0;
          
			sSQLStatement = "select wonum,parent,location,tsk_causecode from workorder where " +
			" location in (select distinct location from locations where junc_typ <> 'JAL' and junc_typ <> 'FS' and siteid = 'TLS') " +
			" and siteid = 'TLS' and worktype = 'CM' " +
			" and (status = 'CLOSE' or status = 'COMP') and (problemcode IN ('BO', 'FY') and ((tsk_causecode like 'UG/CABLEFAULTY') or (tsk_causecode like 'UG/CABLESHORTED')) )";
			
			
			rs = stmt.executeQuery(sSQLStatement);
			
			while (rs.next()) {
		
				
				System.gc();
		        yearDiff = 0.00;
		        yearDiff1 = 0.00;
			    sLocation = rs.getString("LOCATION");
			    sParent = rs.getString("parent");
				System.out.println("Processing Equipment Age for Location = " + sLocation +", Parent = " + sParent  );	
				
				//
				//	Processing equipment for current location
				//
				
				sSQLStatement = "select location,RECABLING_DT,COMM_DT from locations where siteid = 'TLS' and location = '"+sLocation+"' ";
				
				rs1 = stmt1.executeQuery(sSQLStatement);
			
				if(rs1.next()){			
				
					
					 checkDate = rs1.getDate("RECABLING_DT");
			         if(checkDate == null){
			          checkDate = rs1.getDate("COMM_DT");
			          if(checkDate!=null){  
			          cal1.setTime(checkDate);          
			          cal2.setTime(new java.util.Date());
			          yearDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
			          yearDiff = yearDiff/12;
//			          yearDiff1 = yearDiff;
			
			          }
			         }else{  
			          cal1.setTime(checkDate);          
			          cal2.setTime(new java.util.Date());
			          yearDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
			          yearDiff = yearDiff/12;
			          
//			          checkDate = rs1.getDate("COMM_DT");
//			          if(checkDate!=null){
//			          cal1.setTime(checkDate);          
//			          cal2.setTime(new java.util.Date());
//			          yearDiff1  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
//			          yearDiff1 = yearDiff1/12;
//			          }
          
				
					
					  }
					  
					  System.out.println("Results Equipment Age for Location = " + sLocation +", Equipment Age = " + yearDiff  );	
				
					  
				}
				
				rs1.close();
				rs1 = null;
				
				
				if(yearDiff<5){
					below5++;
				}
				else if(yearDiff<10){
					below10++;
				}
				else if(yearDiff<15){
					below15++;
				}
				else if(yearDiff<20){
					below20++;
				}
				else{
					above20++;
				}
	
				
						
				
			}
			
			
			rs.close();
			rs = null;
			
			//
			// deleting old records if exist
			//
			
			theCalendar.setTime(now);
//			theCalendar.set(Calendar.DAY_OF_MONTH, 1);
			theCalendar.add(theCalendar.DATE, -1);
			inv_date = theCalendar.getTime();
			
			stmt1.executeUpdate(" DELETE FROM maximo.CABLEFAULT WHERE CABLE_YEAR = to_date('"+formatter.format(inv_date)+"', 'yyyy/mm/dd') ");
				
			
			sSQLStatement = "INSERT INTO maximo.CABLEFAULT (CABLE_YEAR,EQAGE5,EQAGE10,EQAGE15,EQAGE20,EQAGEABOVE) " +
			" VALUES (to_date('"+formatter.format(inv_date)+"', 'yyyy/mm/dd'),'"+below5+"','"+below10+"','"+below15+"','"+below20+"','"+above20+"'  )";
		
			stmt1.executeUpdate(sSQLStatement);
			
			
			if(con!=null)con.close();
			con=null;
			
    		fw.close();
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	
    }
    
    
	
}

