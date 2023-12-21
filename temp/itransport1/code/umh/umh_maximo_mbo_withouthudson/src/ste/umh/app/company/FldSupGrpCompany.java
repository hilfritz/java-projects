

package ste.umh.app.company;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.AppServiceRemote;
import psdi.server.MXServer;
import psdi.util.MXException;
import psdi.util.MXSystemException;
import psdi.util.*;
import psdi.mbo.MboValue;
import java.rmi.RemoteException;
import psdi.server.*;
import psdi.security.UserInfo;
import psdi.mbo.MboSet ;
import ste.umh.app.company.*;
import java.sql.*;


public class FldSupGrpCompany extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/13 04:30:20 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: FldSupGrpCompany.java,v $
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


    public FldSupGrpCompany(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
        System.out.println("Required? : ste.umh.app.company.FldSupGrpCompany");
        	       
    }
    
    
    protected void clearLaborGroup(String companyID,String SID,String maximoUserName,String maximoPassword)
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
    
    protected void setLaborGroup(String companyID,String laborGroup,String SID,String maximoUserName,String maximoPassword)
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
    
    public void validate()
        throws MXException, RemoteException
    {
    	String laborGroup =  getMboValue("SUP_GRP").getString();
    	String sSiteID  =  getMboValue("SITEID").getString();
    	
        MXServer mxServer =  MXServer.getMXServer();
    	String SID = mxServer.getConfig().getProperty("mxe.db.url");
    	String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
    	String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
    	
    	if(laborGroup == ""){
    		// clear labor table
    		clearLaborGroup(getMboValue("COMPANY").getString(),SID,maximoUserName,maximoPassword);
    	}
    	else{
    		setLaborGroup(getMboValue("COMPANY").getString(),laborGroup,SID,maximoUserName,maximoPassword);
    	}
    }


}








