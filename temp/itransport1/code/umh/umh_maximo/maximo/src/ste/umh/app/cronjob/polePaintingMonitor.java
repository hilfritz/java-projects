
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



public class polePaintingMonitor {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2006/10/03 01:39:41 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: polePaintingMonitor.java,v $
 	 *	@Revision History Revision 1.2  2006/10/03 01:39:41  thauhuang
 	 *	@Revision History athau20061002 : updating the sys_disabled flag for pole painting PM based on region selection
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/20 07:12:29  adji
 	 *	@Revision History adji20050920: ECR_TL_002
 	 *	@Revision History cron task to auto update filed painting disabled (system) only for TLS site
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void polePaintingMonitor(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword;
    	String sSQL,sOrgID ;
    	java.sql.Connection  con = null;
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
		java.util.Date lastRecablingDate = new java.util.Date();
		java.util.Date commisioningDate = new java.util.Date();
		java.util.Date installationDate = new java.util.Date();
		java.util.Date nextDate = new java.util.Date();
		int tempInt = 0;
		java.util.Calendar cal1 = java.util.Calendar.getInstance(); 
		java.util.Calendar cal2 = java.util.Calendar.getInstance();
		double monthDiff = 0;
		
		
       	Format formatter;
		formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
       		
    	System.out.println("Pole Painting Monitor for TLS Start at " + formatter.format(now));
				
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
			
			
			
			System.gc();
			
			/*
			 *	TLS Location Check
			 */
			 
			sSQL = " select * from maximo.locations where LOC_TYP = 'JUNCTION' and siteid = 'TLS' order by location ";
			
	    	rs = stmt.executeQuery(sSQL);
	    	
	    	
			while (rs.next()) {
				
				
//         		Thread.sleep((int)(800));
         		
				System.out.println("Processing for Location  = " + rs.getString("location"));
				lastRecablingDate = rs.getDate("RECABLING_DT");
				commisioningDate = rs.getDate("COMM_DT");
				installationDate = rs.getDate("INSTL_DT");
				sOrgID = rs.getString("ORGID");
				monthDiff = 0;
				/*
				 *	Search for PM based on tsid
				 */
				
	   
//				sSQL = " select count(*) as counterNum from maximo.pm_routes where location = '"+rs.getString("parent")+"'  and  siteid = 'TLS' ";
//
//				rs1 = stmt1.executeQuery(sSQL);
//				
//		 		tempInt=0;
//		    	if(rs1.next()){			
//					tempInt = rs1.getInt("counterNum");
//				}
//				rs1.close();
//				rs1 = null;	
//				
//				nextDate = null;
//				if(tempInt<1){
					/*
					 *	Search for Region definition of the location
					 */
					 
					sSQL = " select count(*) as counterNum from maximo.pm_routes where location = '"+rs.getString("parent")+"'  and siteid = 'TLS' ";
	
					rs1 = stmt1.executeQuery(sSQL);
					
			 		tempInt=0;
			    	if(rs1.next()){			
						tempInt = rs1.getInt("counterNum");
					}
					rs1.close();
					rs1 = null;	
					
					if(tempInt<1){
						nextDate = null;
					}else{
						
						sSQL = " select pmnum,nextDate from maximo.pm where siteid ='TLS' and pm_typ='POLE-PAINT' and pmnum in (select distinct pmnum from maximo.pm_routes where location = '"+rs.getString("parent")+"'  and siteid = 'TLS' ) " ;
						
						rs1 = stmt1.executeQuery(sSQL);
						if(rs1.next()){			
							nextDate = rs1.getDate("nextdate");
							
							System.out.println("Processing for PM  = " + rs1.getString("pmnum") +  "Parent "+ rs.getString("parent"));
						}
						rs1.close();
						rs1 = null;	
						
					}
					 
//				}else{
//					sSQL = " select pmnum,nextDate from maximo.pm where pmnum in (select distinct pmnum from maximo.pm_routes where location = '"+rs.getString("location")+"'  and siteid = 'TLS' ) " ;
//					
//					rs1 = stmt1.executeQuery(sSQL);
//					if(rs1.next()){			
//						nextDate = rs1.getDate("nextdate");
//						System.out.println("Processing for PM  = " + rs1.getString("pmnum") + "Location " + rs.getString("location"));
//					}
//					rs1.close();
//					rs1 = null;	
//					
//				}
				
				
				
				if(nextDate!=null){
					
					/*
					 *	Begin the processing for pole painting system disabled
					 */
				
					System.out.println("lastRecablingDate is " + lastRecablingDate);
					System.out.println("commisioningDate is " + commisioningDate);
					System.out.println("installationDate is " + installationDate);
					System.out.println("nextDate is " + nextDate);
					
					if(lastRecablingDate!=null){
						
			          	cal1.setTime(lastRecablingDate);          
			          	cal2.setTime(nextDate);
			          	monthDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
			          
//						System.out.println("Month different is " + monthDiff);
						
						if(monthDiff<=12){
							
							sSQL = "  UPDATE maximo.locations SET " +
							" SYS_DISABLED = 'Y' " +
							" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
							
						}else{
							
							sSQL = "  UPDATE maximo.locations SET " +
							" SYS_DISABLED = 'N' " +
							" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
							
						}
						
					}else if(commisioningDate!=null){
						
			          	cal1.setTime(commisioningDate);          
			          	cal2.setTime(nextDate);
			          	monthDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
			          
//						System.out.println("Month different is " + monthDiff);
						
						if(monthDiff<=12){
							
							sSQL = "  UPDATE maximo.locations SET " +
							" SYS_DISABLED = 'Y' " +
							" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
							
						}else{
							
							sSQL = "  UPDATE maximo.locations SET " +
							" SYS_DISABLED = 'N' " +
							" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
							
						}
						
						
						
					}else if(installationDate!=null){
						
			          	cal1.setTime(installationDate);          
			          	cal2.setTime(nextDate);
			          	monthDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
			          
//						System.out.println("Month different is " + monthDiff);
						
						if(monthDiff<=12){
							
							sSQL = "  UPDATE maximo.locations SET " +
							" SYS_DISABLED = 'Y' " +
							" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
							
						}else{
							
							sSQL = "  UPDATE maximo.locations SET " +
							" SYS_DISABLED = 'N' " +
							" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
							
						}
						
						
					}else{
						
						
//						System.out.println("Null lastRecablingDate,Null commisioningDate,Null installationDate Processing for Location  = " + rs.getString("location"));
					
						sSQL = "  UPDATE maximo.locations SET " +
						" SYS_DISABLED = 'N' " +
						" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
						
					
					}
					
					stmt1.executeUpdate(sSQL);
					
				}else{
					
					
					sSQL = "  UPDATE maximo.locations SET" +
					" SYS_DISABLED = 'N' " +
					" WHERE location = '"+rs.getString("location")+"'  and  LOC_TYP = 'JUNCTION' AND SITEID = 'TLS'  AND ORGID = '"+sOrgID+"' " ;        		
					
					
					
					stmt1.executeUpdate(sSQL);
					
//					System.out.println("Null Next Date Processing for Location  = " + rs.getString("location"));
					
				}
				
				
				
                
                    
                    
						
			}
		
    		rs.close();
            rs = null;
                
			
			if(con!=null)con.close();
			con=null;
				
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	now = new java.util.Date(); 
       		
    	System.out.println("Pole Painting Monitor for TLS End at " + formatter.format(now));
    	
    	
    }
    
}