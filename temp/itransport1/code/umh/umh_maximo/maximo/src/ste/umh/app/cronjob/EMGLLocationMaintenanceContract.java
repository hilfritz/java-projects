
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
import ste.emas.app.servicecontract.*;
import ste.glide.app.location.*;
import ste.glide.app.servicecontract.*;
import ste.tls.app.location.*;
import ste.tls.app.servicecontract.*;
import psdi.server.*;
import java.io.FileWriter;



public class EMGLLocationMaintenanceContract {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/06/22 10:38:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: EMGLLocationMaintenanceContract.java,v $
 	 *	@Revision History Revision 1.4  2005/06/22 10:38:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void EMGLLocationMaintenanceContract(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sLocation,sParent,sSiteID,sOrgID,sContractID,sLocationOriginal,sInstallationContractID,sLoc_typ;
    	java.sql.Connection  con = null;
    	int serviceContractNum,exitFlag;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	java.util.Date sDLPEndDate ;
       	Format formatter;
       	Calendar theCalendar = Calendar.getInstance();
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
       	
    	try{
    		
	        java.util.Date date = new java.util.Date();
	        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	        System.out.println(simpledateformat.format(date));
	        simpledateformat = new SimpleDateFormat("yyyyMMdd");
        	FileWriter fw= new FileWriter(args[0] + "EMGLLocationMaintenanceContractLog.txt",true);
        	


        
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
			
           	//select location whose maintenance Contract is blank

           	
//			rs = stmt.executeQuery("select * from maximo.locations where maint_ctrt is null and instl_ctrt is not null and type = 'OPERATING' and siteid <> 'TLS' order by SITEID,LOCATION");
			
			rs = stmt.executeQuery("select * from maximo.locations where maint_ctrt is null and type = 'OPERATING' and siteid <> 'TLS' order by SITEID,LOCATION");
		

			while (rs.next()) {
				
				System.gc();
			    sLocation = rs.getString("LOCATION");
			    sParent = rs.getString("PARENT");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    sContractID = "";
			    serviceContractNum = 0;
			    sLocationOriginal = rs.getString("LOCATION");
			    
			    sLoc_typ = rs.getString("loc_typ"); 
			    
			    sDLPEndDate = new java.util.Date(); 
			   
		
//				//retrieve DLP Expiry Date
//				sDLPEndDate = null;
//			    sInstallationContractID = rs.getString("instl_ctrt");
//		    	rs1 = stmt1.executeQuery("select * from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'D' " +
//		    		" and contract = '" + sInstallationContractID  +  "'   and ORGID = '" + sOrgID + "' ");
//		    	
//		    	
//		    	if(rs1.next()){			
//				
//					sDLPEndDate = rs1.getDate("EXT_EXP_DT");
//					if(sDLPEndDate == null){
//						sDLPEndDate = rs1.getDate("EXT_DT");
//						if(sDLPEndDate == null){
//							sDLPEndDate = rs1.getDate("EXP_DT");
//							if(sDLPEndDate == null){
//								sDLPEndDate = rs1.getDate("END_DT");
//							}
//						}							
//					}
//				
//				}
//				rs1.close();
//				rs1 = null;	
				
				if(sDLPEndDate != null){
					theCalendar.setTime(sDLPEndDate);
					theCalendar.add(Calendar.DATE, 1);
					sDLPEndDate = theCalendar.getTime();
				}
				
			    System.out.println("Maintenance Contract Search for Location = " + sLocation + ",Parent = " + sParent + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID  );
			
			    
			    
			    	
		    	//initialize the flag
		    	exitFlag = 0;		
		    	while (exitFlag == 0 && sDLPEndDate != null) {
		    		
		    		//service contract search for the current location in the recursive search
//				    	rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where eqpt_typ is null and eqnum is null and  siteid = '" + sSiteID + "' and contracttype = 'M' " +
//				    		" and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "') and end_dt > to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//				    	

			    	rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
			    		" and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "'  and failurecode is null) " +
			    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')    and ORGID = '" + sOrgID + "' ");
			    	
			    	if(rs1.next()){			
					serviceContractNum = rs1.getInt("serviceContractNum");
					}
					rs1.close();
					rs1 = null;							
												
					if(serviceContractNum > 1){
						//update error log if more than 1 record found
						fw.write("More than 1 record found,Location = " + sLocationOriginal + ",Parent = " + sParent  + ",Site ID = " + sSiteID  );
						fw.write("\n");
						
						//exit from the loop as we have found more than 1 service contract ID
						exitFlag = 1;
					}
					else if(serviceContractNum < 1){
						//set the recursive search for the parent location
						
						if(sParent != null){							
						sLocation = sParent;
						
			    		//recursive search through the hierarchy to search for the parent contract ID
			    		rs1 = stmt1.executeQuery("select parent from maximo.locations where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
							 " and Location = '" + sLocation  +  "' and ORGID = '" + sOrgID + "'");
						
						sParent = null;	 
				    	if(rs1.next()){					    	
			    		sParent = rs1.getString("PARENT");
			    		}	
						rs1.close();
						rs1 = null;
						}
			    		
						
						
			    		if(sParent == null){
			    			
			    			//no parent exist					    			
			    			exitFlag = 1;
			    			rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
					    		  " and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "'  and failurecode is null) " +
					    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')    and ORGID = '" + sOrgID + "' ");
			    	
					    	
					    	if(rs1.next()){			
							serviceContractNum = rs1.getInt("serviceContractNum");
							}
							rs1.close();
							rs1 = null;	
					
			    					
							if(serviceContractNum > 1){
								//update error log if more than 1 record found
								fw.write("More than 1 record found,Location = " + sLocationOriginal + ",Parent = " + sParent  + ",Site ID = " + sSiteID  );
								fw.write("\n");
							}
							else if(serviceContractNum < 1){
								
								
								//search based on Location Type	
								rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
					    		  " and contract in (select distinct contract from serv_coverage where Location is null and loc_typ = '"+sLoc_typ+"' and siteid = '" + sSiteID + "'  and failurecode is null) " +
					    		  " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')    and ORGID = '" + sOrgID + "' ");
			    	
					    	
						    	if(rs1.next()){			
								serviceContractNum = rs1.getInt("serviceContractNum");
								}
								rs1.close();
								rs1 = null;	
								
								
								if(serviceContractNum > 1){
									//update error log if more than 1 record found
									fw.write("More than 1 record found,Location = " + sLocationOriginal + ",Parent = " + sParent  + ",Site ID = " + sSiteID  );
									fw.write("\n");
								}
								else if(serviceContractNum < 1){
									//update error log if more than 1 record found
									fw.write("No records found,Location = " + sLocationOriginal + ",Parent = " + sParent  + ",Site ID = " + sSiteID );
									fw.write("\n");
								}
								else if(serviceContractNum == 1){
									//update Location records with new maintenance contract ID
									
									rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
						    		" and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "'  and failurecode is null) " +
						    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')    and ORGID = '" + sOrgID + "' ");
						    		
						    		if(rs1.next()){
									sContractID = rs1.getString("contract");
									
									rs1.close();
									rs1 = null;
									
									//update location records with maintenance contract ID
									stmt1.executeUpdate("update maximo.locations set maint_ctrt = '"+ sContractID +"'  " +
										 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
										 " and Location = '" + sLocationOriginal  +  "'  and ORGID = '" + sOrgID + "' ");
									
									fw.write("Records found,Location = " + sLocationOriginal + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
									fw.write("\n");	
								
									}
								}
						
							}
							else if(serviceContractNum == 1){
								//update Location records with new maintenance contract ID
								
								rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
					    		" and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "'  and failurecode is null) " +
					    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')    and ORGID = '" + sOrgID + "' ");
					    		
					    		if(rs1.next()){
								sContractID = rs1.getString("contract");
								
								rs1.close();
								rs1 = null;
								
								//update location records with maintenance contract ID
								stmt1.executeUpdate("update maximo.locations set maint_ctrt = '"+ sContractID +"'  " +
									 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
									 " and Location = '" + sLocationOriginal  +  "'  and ORGID = '" + sOrgID + "' ");
								
								fw.write("Records found,Location = " + sLocationOriginal + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
								fw.write("\n");
								
								
//									//check for maintenance contract start date
//									//if the date is less than the DLP Expiry update the route flag to null
//									rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//							    		  " and contract = '" + sContractID  +  "' and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//							    	
//							    	
//							    	if(rs1.next()){			
//										serviceContractNum = rs1.getInt("serviceContractNum");
//										if(serviceContractNum > 0){
//											
//											
//											stmt1.executeUpdate("update maximo.locations set cntrt_route_flg = null  " +
//												 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
//												 " and Location = '" + sLocationOriginal  +  "'   and ORGID = '" + sOrgID + "'");
//										 
//										 	fw.write("Contract Route Flag is set to null due to Maintenance Contract Start Date < DLP Expiry Date");
//										}
//									
//									}
//									rs1.close();
//									rs1 = null;	
//									fw.write("\n");


									 
								}
									 
							}
			    						
							//end of no parent exist
							
						}
						else{
							
							
						}
			    			    		
						//end of recursive search
					}
					else if(serviceContractNum == 1){
						//update Location records with new maintenance contract ID		
								
						rs1 = stmt1.executeQuery("select contract from maximo.servicecontract where eqpt_typ is null and eqnum is null and siteid = '" + sSiteID + "' and contracttype = 'M' " +
			    		" and contract in (select distinct contract from serv_coverage where Location = '" + sLocation  +  "' and siteid = '" + sSiteID + "')  " +
			    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
			    		
			    		if(rs1.next()){
			    			
							sContractID = rs1.getString("contract");
							
							rs1.close();
							rs1 = null;
							
							//update location records with maintenance contract ID
							stmt1.executeUpdate("update maximo.locations set maint_ctrt = '"+ sContractID +"'  " +
								 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
								 " and Location = '" + sLocationOriginal  +  "'   and ORGID = '" + sOrgID + "'");
								 
							fw.write("Records found,Location = " + sLocationOriginal + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
							
//								
//								//check for maintenance contract start date
//								//if the date is less than the DLP Expiry update the route flag to null
//								rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//						    		  " and contract = '" + sContractID  +  "' and str_dt < to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//						    	
//						    	
//						    	if(rs1.next()){			
//									serviceContractNum = rs1.getInt("serviceContractNum");
//									if(serviceContractNum > 0){
//										
//										
//										stmt1.executeUpdate("update maximo.locations set cntrt_route_flg = null  " +
//											 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
//											 " and Location = '" + sLocationOriginal  +  "'   and ORGID = '" + sOrgID + "'");
//									 
//									 	fw.write("Contract Route Flag is set to null due to Maintenance Contract Start Date < DLP Expiry Date");
//									}
//								
//								}
//								rs1.close();
//								rs1 = null;	
//								fw.write("\n");
							
						}
						
						
						//exit from the loop as we have found the service contract ID									
						exitFlag = 1;
							 
					}
	    						
		    		
					
					
		    	}
		    	//end of while loop
			    	
			    
			    	
			    
			}
			    
			rs.close();
            rs = null;
          
			if(con!=null)con.close();
			con=null;
			
    		fw.close();
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	
    }
    
    
	
}