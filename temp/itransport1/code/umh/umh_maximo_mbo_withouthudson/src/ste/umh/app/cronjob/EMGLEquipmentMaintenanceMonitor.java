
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
import ste.emas.app.equipment.*;
import ste.glide.app.equipment.*;
import ste.tls.app.equipment.*;
import psdi.server.*;
import java.io.FileWriter;



public class EMGLEquipmentMaintenanceMonitor {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/06/22 10:38:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: EMGLEquipmentMaintenanceMonitor.java,v $
 	 *	@Revision History Revision 1.4  2005/06/22 10:38:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void EMGLEquipmentMaintenanceMonitor(){
	 	
	 	
	}
	
    public static void main(String[] args)   
    {
    	String SID,dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sEqnum,sSiteID,sOrgID,sContractID;
    	String sEqType,sLocation;
    	java.sql.Connection  con = null;
    	int serviceContractNum,monitorVariable;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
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
        	FileWriter fw= new FileWriter(args[0] + "EMGLEquipmentMaintenanceMonitor.txt",true);
        	
        
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);
			
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	 		dbPassword=pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
	 		SID = "jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName;
	 		monitorVariable=Integer.parseInt(pt.getProperty("MAX_MAINTENANCE_MONITOR").trim());
	 		monitorVariable++;
	 		
	      	theCalendar.add(Calendar.DATE, monitorVariable);
	      	java.util.Date xPiryDate = theCalendar.getTime();
	      	
	        // JDBC driver loading
	       
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	        
			
			con=DriverManager.getConnection(SID, dbUserName, dbPassword);
			
			stmt = con.createStatement();
			stmt1 = con.createStatement();
			
			rs = stmt.executeQuery("select maximo.equipment.EQPT_TYP,maximo.equipment.LOCATION,maint_ctrt,maximo.equipment.eqnum,maximo.equipment.orgid, "+
			"maximo.equipment.siteid,EXT_EXP_DT,EXT_DT,EXP_DT,END_DT from maximo.equipment " +
			"LEFT JOIN maximo.servicecontract  " +
			"ON maximo.equipment.maint_ctrt = maximo.servicecontract.contract  " +
			"where maint_ctrt is not null and CNTRT_ROUTE_FLG = 'M' and maximo.equipment.siteid <> 'TLS'  " );
			
			
			
			
			while (rs.next()){
				
				
				System.gc();
			    sEqnum = rs.getString("EQNUM");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    sEqType = rs.getString("EQPT_TYP");
			    sLocation = rs.getString("LOCATION");
			    sDLPEndDate = null;
			    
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
				
				
				if(sDLPEndDate != null ){
					
					System.out.println("Maintenance Expiry Check for Equipment = " + sEqnum + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID );
					
					
					//check if the maintenance period expired within the monitoring period
					
					if(sDLPEndDate.after(now) && sDLPEndDate.before(xPiryDate) ){
						
						
						sContractID = null;						
												
						theCalendar.setTime(sDLPEndDate);
						theCalendar.add(Calendar.DATE, 1);
						sDLPEndDate = theCalendar.getTime();
						
						//search for valid maintenance contract
						//eqnum only based search service contract
					    sContractID = getEQContract(sDLPEndDate,stmt1,SID,dbUserName,dbPassword,sEqnum,formatter,now,sSiteID,sOrgID);
					    
					    if(sContractID.indexOf("records") > 0 ){
						    fw.write("Eqnum Based Search Result," + sContractID);
						    fw.write("\n");
						    
						    sContractID = null;
					    	
						    //continue to search based on eqtype and location
						    sContractID = getEQTypeLocContract(sDLPEndDate,stmt1,SID,dbUserName,dbPassword,sEqType,sLocation,formatter,now,sSiteID,sOrgID);
					    	
					    	
						    if(sContractID.indexOf("records") > 0 ){
							    fw.write("EqType and Location Based Search Result," + sContractID);
							    fw.write("\n");
							    
							    sContractID = null;
							    						    
							    //continue to search based on eqtype only
							    sContractID = getEQTypeContract(sDLPEndDate,stmt1,SID,dbUserName,dbPassword,sEqType,formatter,now,sSiteID,sOrgID);
							    
							    if(sContractID.indexOf("records") > 0 ){
								    fw.write("EqType Based Search Result," + sContractID);
								    fw.write("\n");
								    
								    sContractID = null;
								    						    
								    //continue to search based on Location only
								    sContractID = getLocContract(sDLPEndDate,stmt1,SID,dbUserName,dbPassword,sLocation,formatter,now,sSiteID,sOrgID);
								    
								    
								    if(sContractID.indexOf("records") > 0 ){
									    fw.write("Location Based Search Result," + sContractID);
									    fw.write("\n");
									    
									    sContractID = null;		
									    
									    				    						    
								    	fw.write("Maintenance Expiry Monitor,Missing Maintenance Contract for Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
										fw.write("\n");
									    //end of search based on Location only
								    }
								    else{
									    //service contract found based on Location only search
										fw.write("Maintenance Expiry Monitor,Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
										fw.write("\n");
								    }
							    
								    
							    }
							    else{
								    //service contract found based on eqtype search
									fw.write("Maintenance Expiry Monitor,Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
									fw.write("\n");
							    }
						    
							    
							    
						    }
						    else{
							    //service contract found based on eqtype and location search
							    
							
								fw.write("Maintenance Expiry Monitor,Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
								fw.write("\n");
							
						    }
						    
					    }
					    else{
						    //service contract found using eqnum only based search
							
							fw.write("Maintenance Expiry Monitor,Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
							
										
					    }
						
						
			
					}

				}//end of if sDLPEndDate != null && sContractID != null
				
				
				
			}// end of while loop
				
					
				
				if(con!=null)con.close();
				con=null;
				
        		fw.close();
        	
        	
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	
    }
    
    
	protected static String getLocContract(java.util.Date sDLPEndDate,Statement stmt,String SID,String dbUserName,String dbPassword,String sLocation,Format formatter,java.util.Date now,String sSiteID,String sOrgID){
    
    	String sParent,sContractID;
    	int serviceContractNum;       	
		ResultSet rs;
		
		serviceContractNum = 0;
		sParent = null;
		sContractID = "No records found,Location = " + sLocation + ",Site ID = " + sSiteID;
		
					
		try{
    		
			
			
    		//search for the parent of current location
    		rs = stmt.executeQuery("select parent,siteid,orgid from maximo.locations where siteid = '" + sSiteID + "' " +
				 " and location = '" + sLocation  +  "' and ORGID = '" + sOrgID + "'");
			
				 
	    	if(rs.next()){					    	
    		sParent = rs.getString("PARENT");
    		}	
			rs.close();
			rs = null;
			
			
			
			if(sParent == null){
				
				rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from  serv_coverage where Location = '" + sLocation  +  "'  and EQPT_TYP is null )  " +
					" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    	if(rs.next()){			
				serviceContractNum = rs.getInt("serviceContractNum");
				}
				rs.close();
				rs = null;	
		
						
				if(serviceContractNum > 1){
					//update error log if more than 1 record found
					return "More than 1 records found,Location = " + sLocation + ",Site ID = " + sSiteID;
					
				}
				else if(serviceContractNum < 1){
					//update error log if less than 1 record found
					return "No records found,Location = " + sLocation + ",Site ID = " + sSiteID;
			
				}
				else if(serviceContractNum == 1){
					//update Equipment records with new installation contract ID
					
					rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
		    		" and contract in (select distinct contract from  serv_coverage where Location = '" + sLocation  +  "'  and EQPT_TYP is null )  " +
					" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    		if(rs.next()){
					sContractID = rs.getString("contract");
					
					rs.close();
					rs = null;
									
					return sContractID;
					}
						 
				}  	
			}
			else{
				
				
				rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from  serv_coverage where Location = '" + sLocation  +  "'  and EQPT_TYP is null )  " +
					" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    	if(rs.next()){			
				serviceContractNum = rs.getInt("serviceContractNum");
				}
				rs.close();
				rs = null;	
		
						
				if(serviceContractNum > 1){
					//update error log if more than 1 record found
					return "More than 1 records found,Location = " + sLocation + ",Site ID = " + sSiteID;
					
				}
				else if(serviceContractNum < 1){
					// recursive case
					sContractID = getLocContract(sDLPEndDate,stmt,SID,dbUserName,dbPassword,sParent,formatter,now,sSiteID,sOrgID);
    
			
				}
				else if(serviceContractNum == 1){
					//update Equipment records with new installation contract ID
					
					rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
		    		" and contract in (select distinct contract from  serv_coverage where Location = '" + sLocation  +  "'  and EQPT_TYP is null )  " +
					" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    		if(rs.next()){
					sContractID = rs.getString("contract");
					
					rs.close();
					rs = null;
									
					return sContractID;
					}
						 
				}  	
				
				
			}
			
			
			    
			
		}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
		return sContractID;	 
    	
    
    
    }						    
    
    protected static String getEQTypeContract(java.util.Date sDLPEndDate,Statement stmt,String SID,String dbUserName,String dbPassword,String sEqType,Format formatter,java.util.Date now,String sSiteID,String sOrgID){
    
    	String sParent,sContractID;
    	int serviceContractNum;       	
		ResultSet rs;
		
		serviceContractNum = 0;
		sParent = null;
		sContractID = "No records found,Equipment Type = " + sEqType + ",Site ID = " + sSiteID;
			 
    	try{
    		
			
			rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
			    " and contract in (select distinct contract from  serv_coverage where EQPT_TYP = '" + sEqType  +  "'  and LOCATION is null )  " +
				" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
	    	if(rs.next()){			
			serviceContractNum = rs.getInt("serviceContractNum");
			}
			rs.close();
			rs = null;	
	
					
			if(serviceContractNum > 1){
				//update error log if more than 1 record found
				return "More than 1 records found,Equipment Type = " + sEqType + ",Site ID = " + sSiteID;
				
			}
			else if(serviceContractNum < 1){
				//update error log if less than 1 record found
				return "No records found,Equipment Type = " + sEqType + ",Site ID = " + sSiteID;
		
			}
			else if(serviceContractNum == 1){
				//update Equipment records with new installation contract ID
				
				rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
	    		" and contract in (select distinct contract from  serv_coverage where EQPT_TYP = '" + sEqType  +  "'  and LOCATION is null )  " +
				" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
	    		if(rs.next()){
				sContractID = rs.getString("contract");
				
				rs.close();
				rs = null;
								
				return sContractID;
				}
					 
			}  	
			
			
		}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
		return sContractID;
    
    
    }
    
    
    protected static String getEQTypeLocContract(java.util.Date sDLPEndDate,Statement stmt,String SID,String dbUserName,String dbPassword,String sEqType,String sLocation,Format formatter,java.util.Date now,String sSiteID,String sOrgID){
    
    	String sParent,sContractID;
    	int serviceContractNum;       	
		ResultSet rs;
		
		serviceContractNum = 0;
		sParent = null;
		sContractID = "No records found,Equipment Type = " + sEqType + ",Location = " + sLocation  + ",Site ID = " + sSiteID;
			 
    	try{
			
			
			
    		//search for the parent of current location
    		rs = stmt.executeQuery("select parent,siteid,orgid from maximo.locations where siteid = '" + sSiteID + "' " +
				 " and location = '" + sLocation  +  "' and ORGID = '" + sOrgID + "'");
			
				 
	    	if(rs.next()){					    	
    		sParent = rs.getString("PARENT");
    		}	
			rs.close();
			rs = null;
			
			
			
			if(sParent == null){
    			//no parent case	
				rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from  serv_coverage where EQPT_TYP = '" + sEqType  +  "'  and LOCATION = '" + sLocation  +  "')  " +
				    " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    	if(rs.next()){			
				serviceContractNum = rs.getInt("serviceContractNum");
				}
				rs.close();
				rs = null;	
		
						
				if(serviceContractNum > 1){
					//update error log if more than 1 record found
					return "More than 1 records found,Equipment Type = " + sEqType + ",Location = " + sLocation  + ",Site ID = " + sSiteID;
					
				}
				else if(serviceContractNum < 1){
					//update error log if less than 1 record found
					return "No records found,Equipment Type = " + sEqType + ",Location = " + sLocation  + ",Site ID = " + sSiteID;
			
				}
				else if(serviceContractNum == 1){
					//update Equipment records with new installation contract ID
					
					rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from  serv_coverage where EQPT_TYP = '" + sEqType  +  "'  and LOCATION = '" + sLocation  +  "')  " +
				    " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
					
		    		if(rs.next()){
					sContractID = rs.getString("contract");
					
					rs.close();
					rs = null;
									
					return sContractID;
					}
						 
				}  	
			    
			}
			else{
				
					
				rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from  serv_coverage where EQPT_TYP = '" + sEqType  +  "'  and LOCATION = '" + sLocation  +  "')  " +
				    " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    	if(rs.next()){			
				serviceContractNum = rs.getInt("serviceContractNum");
				}
				rs.close();
				rs = null;	
		
						
				if(serviceContractNum > 1){
					//update error log if more than 1 record found
					return "More than 1 records found,Equipment Type = " + sEqType + ",Location = " + sLocation  + ",Site ID = " + sSiteID;
					
				}
				else if(serviceContractNum < 1){
					//recursive case
					
					sContractID = getEQTypeLocContract(sDLPEndDate,stmt,SID,dbUserName,dbPassword,sEqType,sParent,formatter,now,sSiteID,sOrgID);
    
			
				}
				else if(serviceContractNum == 1){
					//update Equipment records with new installation contract ID
					
					rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from  serv_coverage where EQPT_TYP = '" + sEqType  +  "'  and LOCATION = '" + sLocation  +  "')  " +
				    " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
					" and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
					
		    		if(rs.next()){
					sContractID = rs.getString("contract");
					
					rs.close();
					rs = null;
									
					return sContractID;
					}
						 
				}  	
				
				
			}
			
			
		}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
		return sContractID;
    
    
    }
    
    
    
    
    protected static String getEQContract(java.util.Date sDLPEndDate,Statement stmt,String SID,String dbUserName,String dbPassword,String sEqnum,Format formatter,java.util.Date now,String sSiteID,String sOrgID){
    	String sParent,sContractID;
    	int serviceContractNum;       	
		ResultSet rs;
		
		serviceContractNum = 0;
		sParent = null;
		sContractID = "No records found,Equipment = " + sEqnum + ",Parent = " + sParent  + ",Site ID = " + sSiteID;
			 
    	try{
    		
    				    
    		//search for the parent of current equipment
    		rs = stmt.executeQuery("select parent,siteid,orgid from maximo.equipment where siteid = '" + sSiteID + "' " +
				 " and eqnum = '" + sEqnum  +  "' and ORGID = '" + sOrgID + "'");
			
				 
	    	if(rs.next()){					    	
    		sParent = rs.getString("PARENT");
    		}	
			rs.close();
			rs = null;
			
			
			
			if(sParent == null){
    			//no parent case	
		    
				rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from serv_coverage where eqnum = '" + sEqnum  +  "' )" +
				    " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				    " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    	if(rs.next()){			
				serviceContractNum = rs.getInt("serviceContractNum");
				}
				rs.close();
				rs = null;	
		
    					
				if(serviceContractNum > 1){
					//update error log if more than 1 record found
					return "More than 1 records found,Equipment = " + sEqnum + ",Parent = " + sParent  + ",Site ID = " + sSiteID;
					
				}
				else if(serviceContractNum < 1){
					//update error log if less than 1 record found
					return "No records found,Equipment = " + sEqnum + ",Parent = " + sParent  + ",Site ID = " + sSiteID;
			
				}
				else if(serviceContractNum == 1){
					//update Equipment records with new installation contract ID
					
					rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
		    		" and contract in (select distinct contract from serv_coverage where eqnum = '" + sEqnum  +  "' )" +
		    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				    " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
		    		
		    		if(rs.next()){
					sContractID = rs.getString("contract");
					
					rs.close();
					rs = null;
									
					return sContractID;
					}
						 
				}  	
						    	
			
			}
			else{
				//recursive case
				
				rs = stmt.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
				    " and contract in (select distinct contract from serv_coverage where eqnum = '" + sEqnum  +  "' )" +
				    " and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				    " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
				
		    	if(rs.next()){			
				serviceContractNum = rs.getInt("serviceContractNum");
				}
				rs.close();
				rs = null;	
		
    					
				if(serviceContractNum > 1){
					//update error log if more than 1 record found
					return "More than 1 records found,Equipment = " + sEqnum + ",Parent = " + sParent  + ",Site ID = " + sSiteID;
					
				}
				else if(serviceContractNum < 1){
					//recursive search
					sContractID = getEQContract(sDLPEndDate,stmt,SID,dbUserName,dbPassword,sParent,formatter,now,sSiteID,sOrgID);
			
				}
				else if(serviceContractNum == 1){
					//update Equipment records with new installation contract ID
					
					rs = stmt.executeQuery("select contract from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
		    		" and contract in (select distinct contract from serv_coverage where eqnum = '" + sEqnum  +  "' )" +
		    		" and str_dt <= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') " +
				    " and end_dt >= to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss') and ORGID = '" + sOrgID + "' ");
		    		
		    		if(rs.next()){
					sContractID = rs.getString("contract");
					
					rs.close();
					rs = null;
									
					return sContractID;
					}
						 
				}  	
				 
				
			}
			
		
			
		}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    	
    	
    	
		return sContractID;
        
    }

	
}