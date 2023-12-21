

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import java.util.Date;
import psdi.app.equipment.EquipmentServiceRemote;
import psdi.app.location.FldLocation;
import psdi.mbo.*;
import psdi.server.*;
import psdi.util.MXApplicationException;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.app.location.*;
import java.sql.*;


import java.rmi.RemoteException;
import java.util.Date;
import java.util.Calendar;
import psdi.mbo.MboValue;
import psdi.mbo.MboValueAdapter;
import psdi.util.MXException;
import psdi.util.MXSession;
import psdi.mbo.*;

import java.io.PrintStream;
import java.sql.*;
import java.util.Vector;
import psdi.security.UserInfo;
import psdi.util.MXApplicationException;
import java.rmi.*;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.server.MXServer;
import psdi.security.*;
import java.sql.*;
import java.text.*;
import  psdi.app.workorder.WOSetRemote;
import psdi.app.workorder.virtual.ShowTasksSet;
import psdi.mbo.DBShortcut;
import psdi.mbo.FauxMboSet;
import psdi.mbo.HierarchicalMboRemote;
import psdi.mbo.Mbo;
import psdi.mbo.MboAccessInterface;
import psdi.mbo.MboRemote;
import psdi.mbo.MboServerInterface;
import psdi.mbo.MboSet;
//import psdi.mbo.MboSetRemote;

import psdi.mbo.*;
import java.util.*;
import psdi.app.workorder.*;
import psdi.app.po.*;
import psdi.app.labor.*;
import psdi.app.failure.*;
import psdi.app.location.*;
import psdi.app.equipment.*;
import psdi.app.system.*;
import oracle.jdbc.driver.*;
import psdi.workflow.*;
import psdi.app.servicecontract.*;
import ste.umh.app.cop.*;
import psdi.mbo.MboRemote;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.app.failure.*;
import psdi.app.workorder.*;


import psdi.util.MXException;
import psdi.util.MXSession;


public class STEFldWOLoc extends FldWOLoc
{
    /*
 	 *	This class is called when the location code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_10 $
 	 *	@CVS $Revision: 1.10 $
 	 *	@Date Modified $Date: 2005/12/14 03:51:25 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOLoc.java,v $
 	 *	@Revision History Revision 1.10  2005/12/14 03:51:25  henry
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2005/12/09 03:36:43  henry
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2005/12/08 03:33:35  henry
 	 *	@Revision History adji20051208: remove failurecode auto populate from locations table
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/12/02 10:30:43  henry
 	 *	@Revision History adji20051202: updating changes on connection properties
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/11/29 09:22:29  henry
 	 *	@Revision History adji20051129: update related data based on location and equipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public STEFldWOLoc(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    public void validate()
        throws MXException, RemoteException
    {
    	super.validate();
	
		String sOrgID = getMboValue("orgid").getString();
		String sSiteid = getMboValue("siteid").getString();
		
		 if(!sSiteid.equalsIgnoreCase("TLS")){
			getMboValue("eqnum").setValue("",11L);
//			getMboValue("eqpt_typ").setValue("");
			getMboValue("rept_failurecode").setValue("",11L);
        }
        
        
        
        /*
         *	Auto Populate the location based on the equipment id
         */
         
        
		try{
			
			Connection connection = null;
			ResultSet rs;   
			String sLocation = getMboValue("location").getString();
			
			connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
            
			Statement stmt = connection.createStatement();
			
			
			
//			rs = stmt.executeQuery("select loc_typ,FAILURECODE from maximo.locations where location='"+sLocation+"' and siteid='"+sSiteid+"' and orgid='"+sOrgID+"'"); 
			rs = stmt.executeQuery("select loc_typ,description from maximo.locations where location='"+sLocation+"' and siteid='"+sSiteid+"' and orgid='"+sOrgID+"'"); 
			
	    	if(rs.next()){	
	    			
				getMboValue("loc_typ").setValue(rs.getString("loc_typ"));
				getMboValue("loc_desc").setValue(rs.getString("description"));
//				getMboValue("rept_failurecode").setValue(rs.getString("FAILURECODE"));
				
				
			}
			rs.close();
			rs = null;
			
			if(connection!=null){
				connection.close();
				connection=null;
			}
			
		
		}				
		catch(SQLException e){
			System.out.println(e.toString());
		}




    }
    
    public void init()
        throws MXException, RemoteException
    {
        super.init();
    }
    
    public void action()
        throws MXException, RemoteException
    {
    	
		String sSiteid = getMboValue("siteid").getString();
		
		if(sSiteid.equalsIgnoreCase("TLS") || sSiteid.equalsIgnoreCase("EMAS") || sSiteid.equalsIgnoreCase("GLIDE")){
	        if(!MXServer.getBulletinBoard().isPosted("WO.ApplyingEqLoc"))
	        {
	            MXServer.getBulletinBoard().post("WO.ApplyingEqLoc");
	            try
	            {
	                WO wo = (WO)getMboValue().getMbo();
	                WOSet woset = (WOSet)wo.getThisMboSet();
	                if(!getMboValue().isNull())
	                {
	                    MboValue mbovalue = getMboValue("Eqnum");
	                    EquipmentServiceRemote equipmentserviceremote = (EquipmentServiceRemote)MXServer.getMXServer().lookup("EQUIPMENT");
	                    psdi.security.UserInfo userinfo = getMboValue().getMbo().getUserInfo();
	                    String s = equipmentserviceremote.getEqForLocation(userinfo, getMboValue().getString());
	                    if(s != null && mbovalue.isNull())
	                        mbovalue.setValue(s, 2L);
	                    else
	                    if(!mbovalue.isNull())
	                    {
	                        String s1 = wo.getString("EQUIPMENT.LOCATION");
	                        if(!wo.getString("LOCATION").equals(s1))
	                        {
	                            Object aobj1[] = {
	                                s1
	                            };
	                            woset.addWarning(new MXApplicationException("workorder", "LocChangeEq", aobj1));
	                        }
	                    }
	                    wo.applyEqLoc();
	                }
	            }
	            finally
	            {
	                MXServer.getBulletinBoard().remove("WO.ApplyingEqLoc");
	            }
	        }
        
        }
    
	/////////////////checking duplicate workorder for TLS Site

	String result = "";
        int i=1;	
		
		String siteID = getMboValue("siteid").getString();
		String wotype = getMboValue("worktype").getString();
		String s5 = getMboValue("location").getString();
		System.out.println(" LOC Parent Location : "+s5);
		String s6 = getMboValue("intersec_num").getString();
		System.out.println(" LOC Parent Insert Num : "+s6);
		String s7 = getMboValue("rept_failurecode").getString();
		System.out.println(" LOC Parent Fail : "+s7);
		String s9 = getMboValue("chkduplicate").getString();
		System.out.println(" Check Duplicate : "+s9);
		
		String woNum = getMboValue("wonum").getString();
		System.out.println("LOC Wonum : "+woNum);		
			
				
		String sa5="";		
				
				
		 try
		{
		if(siteID.equals("TLS") && wotype.equals("CM") && s7 != null)
        {      					 
				
				 
		   		 WO wo = (WO)getMboValue().getMbo();				 
				 String thecode = "";
				 String woonum="";
				 String pare="";
				 WOSetRemote wosetremote = (WOSetRemote) wo.getMboSet("WO_PARENT");
				 				
				MXServer mxserver = MXServer.getMXServer();
				UserInfo ui = mxserver.getSystemUserInfo();
				Connection conn = mxserver.getDBManager().getConnection(ui.getConnectionKey());
				ResultSet rset = null;       
			   
				String thequery = "select count(a.location) as cnt "+
										"from workorder a where a.siteid='TLS' and a.location='"+s5+"' and a.intersec_num='"+s6+"'  and a.status not in ('CLOSE', 'CAN', 'COMP') "+
										" and a.rept_failurecode='"+s7+"' and a.worktype='CM'  "; 

				PreparedStatement sqlQuery = conn.prepareStatement(thequery);
				rset = sqlQuery.executeQuery();

				if (rset.next())			
					i = rset.getInt("cnt");
						if(i > 0)							
						{
							getMboValue("duplicatemsg").setValue("Duplicate Wo(S) Already Exist");
							String s8 = getMboValue("duplicatemsg").getString();
						   System.out.println(" OUTPUT  :" + s8);	
						   
						}
					else
						{
							getMboValue("duplicatemsg").setValue("");
							
						}
				
				rset.close();
				rset = null;
				conn.close();
		}
		else {
					getMboValue("duplicatemsg").setValue("");					
				}
		
		}	

	catch (SQLException exception)
		{
		}
	///////////////End OF TLS Workorder 
	}
}
