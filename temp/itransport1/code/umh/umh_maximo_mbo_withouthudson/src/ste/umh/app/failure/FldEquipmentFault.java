
package ste.umh.app.failure;




import ste.umh.app.failure.*;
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
import psdi.mbo.MboSet;
import java.util.Calendar;
import java.sql.*;



public class FldEquipmentFault  extends MboValueAdapter
{


	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:42:10 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldEquipmentFault.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:42:10  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldEquipmentFault(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    public void validate()
        throws MXException, RemoteException
    {	
    	
    	String checkString = getMboValue("EQPT_FAULT").getString();
    	String failureCode = getMboValue("failurecode").getString();
    	String siteID = getMboValue("siteid").getString();
    	String orgID = getMboValue("orgid").getString();
    	
    	
    	
        MXServer mxServer =  MXServer.getMXServer();
    	String maximoDirectory = mxServer.getConfig().getProperty("mxe.home");
    	String SID = mxServer.getConfig().getProperty("mxe.db.url");
    	String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
    	String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
    		
			try{
				
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			
			java.sql.Connection  con = null;
			Statement stmt;	
			
			con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
			
			stmt = con.createStatement();
			
			//update database records						
			stmt.executeUpdate("UPDATE FAILURECODE SET EQPT_FAULT = '"+checkString+"' WHERE failureCode = '"+failureCode+"' AND siteID = '"+siteID+"' AND ORGID = '"+orgID+"'");
			
			
			if(con!=null)con.close();
			con=null;
		    	
				
			}				
			catch(Exception e){
				System.out.println(e.toString());
			}
			    	
		
        
    }


}