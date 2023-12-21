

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


public class FldPMLocType extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/21 08:18:59 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldPMLocType.java,v $
 	 *	@Revision History Revision 1.1  2005/09/21 08:18:59  adji
 	 *	@Revision History adji20050921: ECR_TL_002
 	 *	@Revision History validation check to ensure no division location type is allowed for TLS site
 	 *	@Revision History and PM Type POLE-PAINT
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:32  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldPMLocType(MboValue mbovalue)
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
    	String sPm_typ = "";
    	String sLoc_typ = getMboValue("loc_typ").getString();
    	
    	if(sSiteID.trim().equals("TLS")){    		
    		
	    	Mbo mbo = getMboValue().getMbo() ;  	
	        MboSetRemote mbosetremote = mbo.getMboSet("PM_ROUTE_PM");
	        mbosetremote.setWhere(" pmnum = '" + getMboValue("pmnum").getString() + "'   and SITEID = '"+sSiteID+"' ");
		    mbosetremote.reset();
	
	        MboRemote mboremote = mbosetremote.getMbo(0);
    	
	        if(mboremote != null ){
	        	sPm_typ = mboremote.getString("pm_typ");
	        	if(sPm_typ!=null && sPm_typ.equalsIgnoreCase("POLE-PAINT")){
	        		if(sLoc_typ.equalsIgnoreCase("DIVISION")){
						throw new MXApplicationException("ste_custom", "noDivisionCodeAllowed");
	        		}
	        	}
	        }
    		
    		
    	}
		
        
    }


}








