
package ste.umh.app.location;



import ste.umh.app.location.*;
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




public class FldLocationSwitch  extends MboValueAdapter
{


	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:46:17 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldLocationSwitch.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldLocationSwitch(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    
    protected String getParentLocation(String sLocationID,String sSiteID)
    throws MXException, RemoteException
    {
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("CHNG_LOC1");
        mbosetremote.setWhere("LOCATION = '" + sLocationID + "' and siteID = '"+sSiteID+"'");
	    mbosetremote.reset();

        MboRemote mboremote1 = mbosetremote.getMbo(0);
    	return mboremote1.getString("PARENT");
    	
    }
    
    
    
    public void validate()
        throws MXException, RemoteException
    {
    	
    	
    	
    	getMboValue("location").setValue(getMboValue("location").getString().toUpperCase());
		
		getMboValue("old_parent").setValue(getParentLocation(getMboValue("location").getString(),getMboValue("SITEID").getString()));
		
        
    }


}