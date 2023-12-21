

package ste.umh.app.pm;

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
import ste.umh.app.pm.*;


public class FldPMLocation extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:32 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldPMLocation.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:32  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldPMLocation(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    protected String getLocationType(String sLocation,String sSiteID)
    throws MXException, RemoteException
    {
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("PM_ROUTE_LOC");
        mbosetremote.setWhere("LOCATION = '" + sLocation + "'   and SITEID = '"+sSiteID+"' ");
	    mbosetremote.reset();

        MboRemote mboremote1 = mbosetremote.getMbo(0);
        
    	return mboremote1.getString("LOC_TYP");
    	
    }
    
    
    
    
    
    public void validate()
        throws MXException, RemoteException
    {
    	
    	
    	String sSiteID = getMboValue("SITEID").getString();
    	
//    	if(siteID.trim().equals("TLS")){    		
//    		
//    		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
//    	}
//		
        
		getMboValue("loc_typ").setValue(getLocationType(getMboValue("location").getString(),sSiteID).toUpperCase());
    }


}








