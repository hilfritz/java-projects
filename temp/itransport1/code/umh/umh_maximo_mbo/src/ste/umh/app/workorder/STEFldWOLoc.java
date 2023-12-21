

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
		
		if(sSiteid.equalsIgnoreCase("TLS") || sSiteid.equalsIgnoreCase("EMAS") || sSiteid.equalsIgnoreCase("TCS") || sSiteid.equalsIgnoreCase("GLIDE")){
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
    }

}
