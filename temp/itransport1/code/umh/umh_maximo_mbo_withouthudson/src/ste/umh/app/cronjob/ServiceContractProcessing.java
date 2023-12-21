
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
import ste.emas.app.servicecontract.*;
import ste.glide.app.servicecontract.*;
import ste.tls.app.servicecontract.*;
import psdi.server.*;
import java.io.FileWriter;



public class ServiceContractProcessing {
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:40:20 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: ServiceContractProcessing.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public void ServiceContractProcessing(){
	 	
	 	
	}
		
	    	
    public static void main(String[] args)   
    {
    	String sType,dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,sSiteID,sOrgID,sContractID,sEquipment,sEqType,sContractType,sLocation,sUpdateChild;
    	java.sql.Connection  con = null;
    	int serviceContractNum,exitFlag;       	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		java.util.Date now = new java.util.Date(); 
       	Format formatter;
       	formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
    	
    	try{
    		
	        java.util.Date date = new java.util.Date();
	        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	        System.out.println(simpledateformat.format(date));
	        simpledateformat = new SimpleDateFormat("yyyyMMdd");
        	FileWriter fw= new FileWriter(args[0] + "ServiceContractProcessingLog"+simpledateformat.format(date)+".txt",true);
        	


        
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
			
           	//select servicecontract whose processing flag is checked

           	
			rs = stmt.executeQuery("select * from maximo.servicecontract where processed = 'Y' order by SITEID,CONTRACT");
			
			 

			while (rs.next()) {
				
				System.gc();
			    sContractID = rs.getString("CONTRACT");
			    sEquipment = rs.getString("EQNUM");
			    sSiteID = rs.getString("SITEID");
			    sOrgID = rs.getString("ORGID");
			    sEqType = rs.getString("EQPT_TYP");
			    sContractType = rs.getString("CONTRACTTYPE");
			    sLocation = rs.getString("LOCATION");
			    
			    
				
			    System.out.println("Service Contract Search for Contract = " + sContractID  + ",Site ID = " + sSiteID + ",Org ID = " + sOrgID  );
			
			    
			    
			    if(sEquipment != null){
			    	//processing current service contract based on equipment number
			    	
			    	if(sContractType.equalsIgnoreCase("M")){
			    		
						//update equipment records with maintenance contract ID
						stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
							 " where  siteid = '" + sSiteID + "' " +
							 " and eqnum = '" + sEquipment  +  "'  and ORGID = '" + sOrgID + "' ");
						
						fw.write("Records found,Equipment = " + sEquipment + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
						fw.write("\n");
					
			    	}
			    	else if(sContractType.equalsIgnoreCase("D")){
			    		
						//update equipment records with installation contract ID
						stmt1.executeUpdate("update maximo.equipment set instl_ctrt = '"+ sContractID +"'  " +
							 " where  siteid = '" + sSiteID + "' " +
							 " and eqnum = '" + sEquipment  +  "'  and ORGID = '" + sOrgID + "' ");
						
						fw.write("Records found,Equipment = " + sEquipment + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
						fw.write("\n");
	    		
			    		
			    	}
			    	
			    	
			    	
			    }
			    else if(sEqType != null){
			    	
			    	if(sLocation == null){
			    		
				    
				    	if(sContractType.equalsIgnoreCase("M")){
				    		
							//update equipment records with maintenance contract ID
							stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
								 " where  siteid = '" + sSiteID + "' " +
								 " and eqpt_typ = '" + sEqType  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Equipment Type = " +sEqType  +  " Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
						
				    	}
				    	else if(sContractType.equalsIgnoreCase("D")){
				    		
							//update equipment records with installation contract ID
							stmt1.executeUpdate("update maximo.equipment set instl_ctrt = '"+ sContractID +"'  " +
								 " where  siteid = '" + sSiteID + "' " +
								 " and eqpt_typ = '" + sEqType  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Equipment Type = " +sEqType  +  " Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
		    		
				    		
				    	}
			    		
			    	}
			    	else{
			    		
			    		//equipment type and location
			    		
			    		//update equipment
				    	if(sContractType.equalsIgnoreCase("M")){
				    		
							//update equipment records with maintenance contract ID
							stmt1.executeUpdate("update maximo.equipment set maint_ctrt = '"+ sContractID +"'  " +
								 " where  siteid = '" + sSiteID + "' " + " and Location = '" + sLocation   + 
								 "   and eqpt_typ = '" + sEqType  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Location = " + sLocation + ",Equipment Type = " +sEqType  +  " Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
						
				    	}
				    	else if(sContractType.equalsIgnoreCase("D")){
				    		
							//update equipment records with installation contract ID
							stmt1.executeUpdate("update maximo.equipment set instl_ctrt = '"+ sContractID +"'  " +
								 " where  siteid = '" + sSiteID + "' " + " and Location = '" + sLocation   + 
								 "   and eqpt_typ = '" + sEqType  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Location = " + sLocation + ",Equipment Type = " +sEqType  +  " Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
		    		
				    		
				    	}
				    	
				    	
				    	
				    	//update location
				    	if(sContractType.equalsIgnoreCase("M")){
				    		
							//update location records with maintenance contract ID
							stmt1.executeUpdate("update maximo.locations set maint_ctrt = '"+ sContractID +"'  " +
								 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
								 " and Location = '" + sLocation  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Location = " + sLocation + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
						
				    	}
				    	else if(sContractType.equalsIgnoreCase("D")){
				    		
							
							//update location records with installation contract ID
							stmt1.executeUpdate("update maximo.locations set instl_ctrt = '"+ sContractID +"'  " +
								 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
								 " and Location = '" + sLocation  +  "'  and ORGID = '" + sOrgID + "' ");
							
							fw.write("Records found,Location = " + sLocation + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
							fw.write("\n");
		    		
				    		
				    	}
			    		
			    		
			    	}
			    	
			    	
			    }
			    else if(sLocation != null){
			    	
			    	
			    	
			    	if(sContractType.equalsIgnoreCase("M")){
			    		
						//update location records with maintenance contract ID
						stmt1.executeUpdate("update maximo.locations set maint_ctrt = '"+ sContractID +"'  " +
							 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
							 " and Location = '" + sLocation  +  "'  and ORGID = '" + sOrgID + "' ");
						
						fw.write("Records found,Location = " + sLocation + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
						fw.write("\n");
					
			    	}
			    	else if(sContractType.equalsIgnoreCase("D")){
			    		
						
						//update location records with installation contract ID
						stmt1.executeUpdate("update maximo.locations set instl_ctrt = '"+ sContractID +"'  " +
							 " where type = 'OPERATING'  and siteid = '" + sSiteID + "' " +
							 " and Location = '" + sLocation  +  "'  and ORGID = '" + sOrgID + "' ");
						
						fw.write("Records found,Location = " + sLocation + ",Contract ID = " + sContractID  + ",Site ID = " + sSiteID );
						fw.write("\n");
	    		
			    		
			    	}
			    	
			    	
			    }
			    
			    
			    //recursive update for all of its children	
			    //updateChildren("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword,sEquipment,sLocation,sEqType,updateID)
				
				
				
				
			    
			    
			    //clear processing flag
		    		
				stmt1.executeUpdate("update maximo.servicecontract set processed = 'N'  " +
					 " where siteid = '" + sSiteID + "' " +
					 " and contract = '" + sContractID  +  "'  and ORGID = '" + sOrgID + "' ");
			    
			    	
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
    
    protected static void updateChildren(String SID,String dbUserName, String dbPassword,String sEquipment,String sLocation,String sEqType,String updateID){
    	
    	
    }
	
}