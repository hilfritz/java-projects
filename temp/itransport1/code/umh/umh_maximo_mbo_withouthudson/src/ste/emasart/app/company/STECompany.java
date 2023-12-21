package ste.emasart.app.company;


import psdi.app.company.*;
import java.rmi.RemoteException;
import java.util.HashSet;
import psdi.app.currency.CurrencyServiceRemote;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import java.sql.*;


/**
 *
 * @author  adji
 */

public class STECompany extends Company 
     implements CompanyRemote, LinkedMboRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/12/14 06:04:30 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STECompany.java,v $
 	 *	@Revision History Revision 1.3  2005/12/14 06:04:30  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 09:41:02  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	
    public STECompany(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
    }
        
    
    public void save()
        throws MXException, RemoteException
    {
    	
        String laborGroup ;
    	String companyID = getString("COMPANY");
    	
    	
    	laborGroup =  getString("SUP_GRP");
    	
    	if(laborGroup == ""){
    		// clear labor table
    		clearSupLaborGroup(companyID);
    	}
    	else{
    		setSupLaborGroup(companyID,laborGroup);
    	}
    	 
    	 
    	laborGroup =  getString("WRK_STAFF_GRP");
    	
    	if(laborGroup == ""){
    		// clear labor table
    		clearWrkLaborGroup(companyID);
    	}
    	else{
    		setWrkLaborGroup(companyID,laborGroup);
    	}
    	
        super.save();
        
    	
    }


    public void add()
        throws MXException, RemoteException
    {
        super.add();
    }


    protected void clearSupLaborGroup(String companyID)
    throws MXException, RemoteException
    {
    	
      
      	try{
			
			Connection  connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
           
			Statement stmt;	
		
		
			stmt = connection.createStatement();
		
			//updating records into database						
			stmt.executeUpdate("update LABOR set LA25 = null where LA25 = '"+companyID+"' ");
			
			if(connection!=null){
				connection.close();
				connection=null;
			}
		
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
      
    }
    
    protected void setSupLaborGroup(String companyID,String laborGroup)
    throws MXException, RemoteException
    {
    	
		try{
			
			Connection  connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
           
			Statement stmt;	
		
		
			stmt = connection.createStatement();
			
			//updating records into database						
			stmt.executeUpdate("update LABOR set LA25 = '"+companyID+"' where LABORCODE IN " +
			" (select distinct respparty from woassignmntparty where woassignmntqueueid = '" + laborGroup + "') " );
				
			if(connection!=null){
				connection.close();
				connection=null;
			}
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
		    	
		
    }
    
    
    protected void clearWrkLaborGroup(String companyID)
    throws MXException, RemoteException
    {
    	
      
      	try{
				
			Connection  connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
           
			Statement stmt;	
			
			
			stmt = connection.createStatement();
			
			//updating records into database						
			stmt.executeUpdate("update LABOR set LA24 = null where LA24 = '"+companyID+"' ");
				
			if(connection!=null){
				connection.close();
				connection=null;
			}
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
      
    }
    
    protected void setWrkLaborGroup(String companyID,String laborGroup)
    throws MXException, RemoteException
    {
    	
		try{
			
		
			Connection  connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
            
			Statement stmt;	
		
			stmt = connection.createStatement();
		
			//updating records into database						
			stmt.executeUpdate("update LABOR set LA24 = '"+companyID+"' where LABORCODE IN " +
			" (select distinct respparty from woassignmntparty where woassignmntqueueid = '" + laborGroup + "') " );
				
		
			if(connection!=null){
				connection.close();
				connection=null;
			}
			
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
		    	
		
      
      
    }




}