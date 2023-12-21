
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



public class EMGLLocationMaintenanceSwitch {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2006/03/27 02:41:27 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: EMGLLocationMaintenanceSwitch.java,v $
 	 *	@Revision History Revision 1.5  2006/03/27 02:41:27  adji
 	 *	@Revision History adji20060327: remove CNTRT_ROUTE_FLG = 'M'  for maintenance contract
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:38:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void EMGLLocationMaintenanceSwitch(){
	 	
	 	
	}
	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sLocation,sSiteID,sOrgID,sContractID,sLoc_typ;
    	java.sql.Connection  con = null;
    	int serviceContractNum,exitFlag;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		GregorianCalendar currentCalendar = new GregorianCalendar();
      	currentCalendar.add(GregorianCalendar.DATE, 2);
      	java.util.Date xPiryDate = currentCalendar.getTime();
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");       	
       	java.util.Date sDLPEndDate ;
       	Calendar theCalendar = Calendar.getInstance();

       		
    	
    	try{
    		
	        java.util.Date date = new java.util.Date();
	        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	        System.out.println(simpledateformat.format(date));
	        simpledateformat = new SimpleDateFormat("yyyyMMdd");
        	FileWriter fw= new FileWriter(args[0] + "EMGLLocationMaintenanceSwitchLog.txt",true);
        	


        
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
			
			
			rs = stmt.executeQuery("select maximo.locations.maint_ctrt,maximo.locations.location,maximo.locations.siteid, " +
			"EXT_EXP_DT,EXT_DT,EXP_DT,END_DT,maximo.locations.ORGID from maximo.locations  " +
			"LEFT JOIN maximo.servicecontract  " +
			"ON maximo.locations.maint_ctrt = maximo.servicecontract.contract  " +
			"where maint_ctrt is not null   and maximo.locations.siteid <> 'TLS'" );
			
						
//			rs = stmt.executeQuery("select maximo.locations.loc_typ,maximo.locations.maint_ctrt,maximo.locations.location,maximo.locations.siteid, " +
//			"EXT_EXP_DT,EXT_DT,EXP_DT,END_DT,maximo.locations.ORGID from maximo.locations  " +
//			"LEFT JOIN maximo.servicecontract  " +
//			"ON maximo.locations.maint_ctrt = maximo.servicecontract.contract  " +
//			"where maint_ctrt is not null   and maximo.locations.siteid <> 'TLS'" );
			
			
			
			while (rs.next()){
				
				
				System.gc();
			    sLocation = rs.getString("LOCATION");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    sDLPEndDate = null;
			    sContractID = null;
			    sContractID = rs.getString("maint_ctrt");
			    sLoc_typ = rs.getString("Loc_typ");
			    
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
				
				if(sDLPEndDate != null){
					theCalendar.setTime(sDLPEndDate);
					theCalendar.add(Calendar.DATE, 2);
					sDLPEndDate = theCalendar.getTime();
				}
				
				
				if(sDLPEndDate != null && sContractID != null){
					
					
					System.out.println("Maintenance Expiry Check for Location = " + sLocation + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID );
					
					//check if the maintenance period expired today + 1
					
					if(sDLPEndDate.after(now)  && sDLPEndDate.before(xPiryDate)){
						//update location records whose Maintenance expired today
						
//						
//						rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//				    		  " and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "')  " + 
//				    		  " and str_dt > to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//		    	
						
						theCalendar.setTime(sDLPEndDate);
						theCalendar.add(Calendar.DATE, -1);
						sDLPEndDate = theCalendar.getTime();
						rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    		  " and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "' and failurecode is null)  " + 
				    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				    		  " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
				    		  
		    	
			    		serviceContractNum = 0;
				    	if(rs1.next()){			
						serviceContractNum = rs1.getInt("serviceContractNum");
						}
						rs1.close();
						rs1 = null;	
					
					
			
						if(serviceContractNum > 1){
							//update error log if more than 1 record found
							fw.write("More than 1 record found,Location = " + sLocation +  ",Site ID = " + sSiteID  );
							fw.write("\n");
						}
						else if(serviceContractNum < 1){
							
							//search based on Location Type							
							rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
					    		  " and contract in (select distinct contract from serv_coverage where Location is null and loc_typ = '"+sLoc_typ+"' and siteid = '" + sSiteID + "' and failurecode is null)  " + 
					    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					    		  " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
					    		  
			    	
				    		serviceContractNum = 0;
					    	if(rs1.next()){			
							serviceContractNum = rs1.getInt("serviceContractNum");
							}
							rs1.close();
							rs1 = null;	
							
							if(serviceContractNum > 1){
								//update error log if more than 1 record found
								fw.write("More than 1 record found,Location = " + sLocation +  ",Site ID = " + sSiteID  );
								fw.write("\n");
							}
							else if(serviceContractNum < 1){
							
								//update error log if more than 1 record found
								fw.write("No records found,Location = " + sLocation +  ",Site ID = " + sSiteID  );
								fw.write("\n");
							}
							else if(serviceContractNum == 1){
								
								sContractID = null;
							
								rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
					    		  " and contract in (select distinct contract from serv_coverage where Location is null and loc_typ = '"+sLoc_typ+"' and siteid = '" + sSiteID + "'  and failurecode is null)  " + 
					    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					    		  " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
					    		  
	//							rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
	//				    		  " and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "')  and str_dt > to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
	//		    	
	
					    		
					    		if(rs1.next()){
								sContractID = rs1.getString("contract");							
								rs1.close();
								rs1 = null;
								
								//update location records with maintenance contract ID
								stmt1.executeUpdate("update maximo.locations set cntrt_route_flg = 'M',maint_ctrt = '"+ sContractID +"'  " +
									 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
									 " and Location = '" + sLocation  +  "'  and ORGID = '" + sOrgID + "' ");
								
								fw.write("Records found,Location = " + sLocation + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
								fw.write("\n");
								
								}
							
								
							}
					
						}
						else if(serviceContractNum == 1){
							//update Location records with new maintenance contract ID as current maintenance contract has expired
							sContractID = null;
							
							rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    		  " and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "'  and failurecode is null)  " + 
				    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				    		  " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
				    		  
//							rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//				    		  " and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "')  and str_dt > to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//		    	

				    		
				    		if(rs1.next()){
							sContractID = rs1.getString("contract");							
							rs1.close();
							rs1 = null;
							
							//update location records with maintenance contract ID
							stmt1.executeUpdate("update maximo.locations set cntrt_route_flg = 'M',maint_ctrt = '"+ sContractID +"'  " +
								 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
								 " and Location = '" + sLocation  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Location = " + sLocation + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
							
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