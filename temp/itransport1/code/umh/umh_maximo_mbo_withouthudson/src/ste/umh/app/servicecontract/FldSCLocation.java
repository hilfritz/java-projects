

package ste.umh.app.servicecontract;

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
import ste.umh.app.servicecontract.*;


public class FldSCLocation extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/10/13 04:36:13 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: FldSCLocation.java,v $
 	 *	@Revision History Revision 1.3  2005/10/13 04:36:13  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:54:47  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldSCLocation(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    	System.out.println("ste.umh.app.servicecontract");
    }
    
    
    protected String getLocationType(String sLocation,String sSiteID)
    throws MXException, RemoteException
    {
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("SERV_SVCOVER_LOC");
        mbosetremote.setWhere("LOCATION = '" + sLocation + "'   and SITEID = '"+sSiteID+"' ");
	    mbosetremote.reset();

        MboRemote mboremote1 = mbosetremote.getMbo(0);
        
    	return mboremote1.getString("LOC_TYP");
    	
    }
    
    
    
    public void validate()
        throws MXException, RemoteException
    {
    	
    	String sSiteID = getMboValue("SITEID").getString();
    	
		getMboValue("loc_typ").setValue(getLocationType(getMboValue("location").getString(),sSiteID).toUpperCase());
    }


}








