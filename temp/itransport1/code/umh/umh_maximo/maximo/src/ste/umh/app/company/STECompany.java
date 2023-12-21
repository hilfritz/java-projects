package ste.emas.app.company;


import psdi.app.company.*;
import java.rmi.RemoteException;
import java.util.HashSet;
import psdi.app.currency.CurrencyServiceRemote;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import java.sql.*;


public class STECompany extends Company 
     implements CompanyRemote, LinkedMboRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/13 04:30:20 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STECompany.java,v $
 	 *	@Revision History Revision 1.4  2005/10/13 04:30:20  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/08 10:10:52  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:31:22  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	
    public STECompany(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
       	System.out.println("Required? : ste.umh.app.company.STECompany");
        
    }
        
    
    public void save()
        throws MXException, RemoteException
    {
    	
        String laborGroup ;
    	String sSiteID  =  getString("SITEID");
    	String companyID = getString("COMPANY");
    	
        MXServer mxServer =  MXServer.getMXServer();
    	String SID = mxServer.getConfig().getProperty("mxe.db.url");
    	String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
    	String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
    	
    	
    	laborGroup =  getString("SUP_GRP");
    	
    	if(laborGroup == ""){
    		// clear labor table
    		clearSupLaborGroup(companyID,SID,maximoUserName,maximoPassword);
    	}
    	else{
    		setSupLaborGroup(companyID,laborGroup,SID,maximoUserName,maximoPassword);
    	}
    	 
    	 
    	laborGroup =  getString("WRK_STAFF_GRP");
    	
    	if(laborGroup == ""){
    		// clear labor table
    		clearWrkLaborGroup(companyID,SID,maximoUserName,maximoPassword);
    	}
    	else{
    		setWrkLaborGroup(companyID,laborGroup,SID,maximoUserName,maximoPassword);
    	}
    	
        super.save();
        
    	
    }


    public void add()
        throws MXException, RemoteException
    {
        super.add();
    }


    protected void clearSupLaborGroup(String companyID,String SID,String maximoUserName,String maximoPassword)
    throws MXException, RemoteException
    {
    	
      
      	try{
			
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		
		java.sql.Connection  con = null;
		Statement stmt;	
		
		con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
		
		stmt = con.createStatement();
		
		//updating records into database						
		stmt.executeUpdate("update LABOR set LA25 = null where LA25 = '"+companyID+"' ");
			
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
      
    }
    
    protected void setSupLaborGroup(String companyID,String laborGroup,String SID,String maximoUserName,String maximoPassword)
    throws MXException, RemoteException
    {
    	
		try{
			
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		
		java.sql.Connection  con = null;
		Statement stmt;	
		
		con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
		
		stmt = con.createStatement();
		
		//updating records into database						
		stmt.executeUpdate("update LABOR set LA25 = '"+companyID+"' where LABORCODE IN " +
		" (select distinct respparty from woassignmntparty where woassignmntqueueid = '" + laborGroup + "') " );
			
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
		    	
		
    }
    
    
    protected void clearWrkLaborGroup(String companyID,String SID,String maximoUserName,String maximoPassword)
    throws MXException, RemoteException
    {
    	
      
      	try{
			
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		
		java.sql.Connection  con = null;
		Statement stmt;	
		
		con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
		
		stmt = con.createStatement();
		
		//updating records into database						
		stmt.executeUpdate("update LABOR set LA24 = null where LA24 = '"+companyID+"' ");
			
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
      
    }
    
    protected void setWrkLaborGroup(String companyID,String laborGroup,String SID,String maximoUserName,String maximoPassword)
    throws MXException, RemoteException
    {
    	
		try{
			
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		
		java.sql.Connection  con = null;
		Statement stmt;	
		
		con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
		
		stmt = con.createStatement();
		
		//updating records into database						
		stmt.executeUpdate("update LABOR set LA24 = '"+companyID+"' where LABORCODE IN " +
		" (select distinct respparty from woassignmntparty where woassignmntqueueid = '" + laborGroup + "') " );
			
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
		    	
		
      
      
    }




}