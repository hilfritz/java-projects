/*
 * STEFldReptWOProblemCode.java
 *
 * Created on May 9, 2005, 10:48 AM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.app.failure.*;
import psdi.app.workorder.*;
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
import java.sql.*;
import psdi.mbo.*;
import psdi.mbo.custapp.*;
import psdi.util.MXException;
import psdi.server.*;
/**
 *
 * @author  Henry Ongkojoyo
 */
public class FldWOCOP extends MboValueAdapter
{

     	/*
 	 *	This class is called when the reported problem code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_19 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2006/07/03 01:32:55 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: FldWOCOP.java,v $
 	 *	@Revision History Revision 1.2  2006/07/03 01:32:55  thauhuang
 	 *	@Revision History athau20060703 : remove not relevant comments.
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2006/07/03 01:30:16  thauhuang
 	 *	@Revision History athau20060703 : added COP wonum field validation. to check if there is any duplicated cop.
 	 *	@Revision History
 	 */        
    
    /** Creates a new instance of STEFldWOProblemCode */
    public FldWOCOP(MboValue mbovalue)
    {
        super(mbovalue);
    }
    

    
    public void validate()
        throws MXException, RemoteException
    {
    	String wonum=getMboValue("wonum").getString();
    	
    	if(wonum!="" && wonum.length()>1 ){
	       try{
		    	MXServer mxServer =  MXServer.getMXServer();
		    	String SID = mxServer.getConfig().getProperty("mxe.db.url");
		    	String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
		    	String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");

	        	Connection con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
				
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery("select count(*) as copcnt from cop where wonum = '"+wonum+"'");
	            
	            if(rs.next()){
	            	
	            	if(rs.getInt("copcnt")>0){
	            		Object aobj[] = {wonum };
	            		throw new MXApplicationException("ste_custom","copexist",aobj );
	            	}
	            		
	            }
	    		
	    	}catch(SQLException sqle){
	    		System.out.println("COP SQLException Modify() "+sqle);
	    	}    		
    		
    	}

    }
    
    
    public void action()
        throws MXException, RemoteException
    {
    }

}
