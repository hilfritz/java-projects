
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
import ste.emas.app.servicecontract.*;
import ste.glide.app.equipment.*;
import ste.glide.app.servicecontract.*;
import ste.tls.app.equipment.*;
import ste.tls.app.servicecontract.*;
import psdi.server.*;
import java.io.FileWriter;



public class EMGLEquipmentMaintenanceContract {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2005/06/22 10:38:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: EMGLEquipmentMaintenanceContract.java,v $
 	 *	@Revision History Revision 1.5  2005/06/22 10:38:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void EMGLEquipmentMaintenanceContract(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	String SID,dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sEqnum,sParent,sSiteID,sOrgID,sContractID,sEqnumOriginal,sInstallationContractID;
    	String sEqType,sLocation;
    	java.sql.Connection  con = null;
    	int serviceContractNum,exitFlag;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
       	java.util.Date sDLPEndDate ;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
       	Calendar theCalendar = Calendar.getInstance();
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
    	
    	System.out.println("EMGLEquipmentMaintenanceContract start");
    	try{
    		
	        java.util.Date date = new java.util.Date();
	        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	        System.out.println(simpledateformat.format(date));
	        simpledateformat = new SimpleDateFormat("yyyyMMdd");
        	FileWriter fw= new FileWriter(args[0] + "EMGLEquipmentMaintenanceContract.txt",true);
        	
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(args[0] + "masterCron.properties");
			pt.load(configStream);
			
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	 		dbPassword=pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
	 		SID = "jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName;
	    	
	        // JDBC driver loading
	       
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	        
			
			con=DriverManager.getConnection(SID, dbUserName, dbPassword);
			
			stmt = con.createStatement();
			stmt1 = con.createStatement();
			
	       	//select equipment whose maintenance Contract is blank
	
	       	
//			rs = stmt.executeQuery("select * from maximo.equipment where maint_ctrt is null and instl_ctrt is not null  and siteid <> 'TLS'   order by SITEID,EQNUM");
			
			rs = stmt.executeQuery("select * from maximo.equipment where maint_ctrt is null  and siteid <> 'TLS'   order by SITEID,EQNUM");
			
	
			while (rs.next()) {
				
				System.gc();
			    sEqnum = rs.getString("EQNUM");
			    sParent = rs.getString("PARENT");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    sEqType = rs.getString("EQPT_TYP");
			    sLocation = rs.getString("LOCATION");
			    sContractID = "";
			    serviceContractNum = 0;
			    sEqnumOriginal = rs.getString("EQNUM");

			    
				sDLPEndDate = new java.util.Date(); 
//			   
//				//retrieve DLP Expiry Date
//				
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
					
						
				if(sDLPEndDate != null){
					
					System.out.println("Maintenance Contract Search for Equipment = " + sEqnum + ",Parent = " + sParent + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID  + ",DLP End Date = " + sDLPEndDate);
					sContractID = null;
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
							    
								    //end of search based on Location only
							    }
							    else{
								    //service contract found based on Location only search
								    //update equipment records with maintenance contract ID
									stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
										 " where  siteid = '" + sSiteID + "' " +
										 " and eqnum = '" + sEqnum  +  "'  and ORGID = '" + sOrgID + "' ");
									
									fw.write("Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
									fw.write("\n");
									
//									//check for maintenance contract start date
//									//if the date is less than the DLP Expiry update the route flag to null
//									rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//							    		  " and contract = '" + sContractID  +  "' and str_dt < to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//							    	
//							    	
//							    	if(rs1.next()){			
//										serviceContractNum = rs1.getInt("serviceContractNum");
//										if(serviceContractNum > 0){							
//											stmt1.executeUpdate("update maximo.equipment set cntrt_route_flg = null " +
//											 " where siteid = '" + sSiteID + "' " +
//											 " and eqnum = '" + sEqnum  +  "'   and ORGID = '" + sOrgID + "'");
//										 	fw.write("Contract Route Flag is set to null due to Maintenance Contract Start Date < DLP Expiry Date");
//											fw.write("\n");
//										}
//									
//									}
//									rs1.close();
//									rs1 = null;	
							    }
						    
							    
						    }
						    else{
							    //service contract found based on eqtype search
								//update equipment records with maintenance contract ID
								stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
									 " where  siteid = '" + sSiteID + "' " +
									 " and eqnum = '" + sEqnum  +  "'  and ORGID = '" + sOrgID + "' ");
								
								fw.write("Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
								fw.write("\n");
								
//								//check for maintenance contract start date
//								//if the date is less than the DLP Expiry update the route flag to null
//								rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//						    		  " and contract = '" + sContractID  +  "' and str_dt < to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//						    	
//						    	
//						    	if(rs1.next()){			
//									serviceContractNum = rs1.getInt("serviceContractNum");
//									if(serviceContractNum > 0){							
//										stmt1.executeUpdate("update maximo.equipment set cntrt_route_flg = null " +
//										 " where siteid = '" + sSiteID + "' " +
//										 " and eqnum = '" + sEqnum  +  "'   and ORGID = '" + sOrgID + "'");
//									 	fw.write("Contract Route Flag is set to null due to Maintenance Contract Start Date < DLP Expiry Date");
//										fw.write("\n");
//									}
//								
//								}
//								rs1.close();
//								rs1 = null;	
						    }
					    
						    
						    
					    }
					    else{
						    //service contract found based on eqtype and location search
							//update equipment records with maintenance contract ID
							stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
								 " where  siteid = '" + sSiteID + "' " +
								 " and eqnum = '" + sEqnum  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
							
//							//check for maintenance contract start date
//							//if the date is less than the DLP Expiry update the route flag to null
//							rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//					    		  " and contract = '" + sContractID  +  "' and str_dt < to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//					    	
//					    	
//					    	if(rs1.next()){			
//								serviceContractNum = rs1.getInt("serviceContractNum");
//								if(serviceContractNum > 0){							
//									stmt1.executeUpdate("update maximo.equipment set cntrt_route_flg = null " +
//									 " where siteid = '" + sSiteID + "' " +
//									 " and eqnum = '" + sEqnum  +  "'   and ORGID = '" + sOrgID + "'");
//								 	fw.write("Contract Route Flag is set to null due to Maintenance Contract Start Date < DLP Expiry Date");
//									fw.write("\n");
//								}
//							
//							}
//							rs1.close();
//							rs1 = null;	
					    }
					    
				    }
				    else{
					    //service contract found using eqnum only based search
						//update equipment records with maintenance contract ID
						stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
							 " where  siteid = '" + sSiteID + "' " +
							 " and eqnum = '" + sEqnum  +  "'  and ORGID = '" + sOrgID + "' ");
						
						fw.write("Records found,Equipment = " + sEqnum + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
						fw.write("\n");
						
						
						
										
//						//check for maintenance contract start date
//						//if the date is less than the DLP Expiry update the route flag to null
//						rs1 = stmt1.executeQuery("select count(*) as serviceContractNum from maximo.servicecontract where siteid = '" + sSiteID + "' and contracttype = 'M' " +
//				    		  " and contract = '" + sContractID  +  "' and str_dt < to_date('" + formatter.format(sDLPEndDate) + ":00', 'yyyy/mm/dd hh24:mi:ss')  and ORGID = '" + sOrgID + "' ");
//				    	
//				    	
//				    	if(rs1.next()){			
//							serviceContractNum = rs1.getInt("serviceContractNum");
//							if(serviceContractNum > 0){							
//								stmt1.executeUpdate("update maximo.equipment set cntrt_route_flg = null " +
//								 " where siteid = '" + sSiteID + "' " +
//								 " and eqnum = '" + sEqnum  +  "'   and ORGID = '" + sOrgID + "'");
//							 	fw.write("Contract Route Flag is set to null due to Maintenance Contract Start Date < DLP Expiry Date");
//								fw.write("\n");
//							}
//						
//						}
//						rs1.close();
//						rs1 = null;	
									
									
				    }
				   	
				    
				    
				    
				}//end of if sDLPEndDate is not null
				           	
					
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
    	
    	System.out.println("EMGLEquipmentMaintenanceContract end");
    	
    	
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