

package ste.umh.app.equipment;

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
import ste.umh.app.equipment.*;


public class STEFldMaintContract extends MboValueAdapter
{
   
	/*
	 *	Author : Florence	
	 *
	 */


    public STEFldMaintContract(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
      	System.out.println("STEFldMaintContract"); 
    }
    

    public void validate()
        throws MXException, RemoteException
    {
    	
    	String siteID=getMboValue("SITEID").getString();


		//===============================================================================================
    	//Below is to check if the Maintenance Contract is valid, that is it can be found in the ServiceContract
    	//This applies to certain sites, CTE, DAS, TSCAN, JEYES, RCS, FCT, ITPT,PGS,UMH
    	//================================================================================================

  		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN"))  || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS")) || (siteID.trim().equals("FCT"))){

	    	
	    	System.out.println("STEFldMaintContract:validate");

	
    		String s=getMboValue("MAINT_CTRT").getString();
    	
    		if (s!=null || s!=""){
    	
    			String s_trim = s.trim();
    		
    			if(s_trim.length()>0){
    			
   					Mbo mbo = getMboValue().getMbo() ;  	
        			MboSetRemote mbosetremote = mbo.getMboSet("EQ_SERV_MAINT");
        			mbosetremote.reset();
    	
    		
    				int count_installctrt =mbosetremote.count();
					if (count_installctrt>0){
					
						MboRemote mboremote1 = mbosetremote.getMbo(0);
        				getMboValue("MAINT_CTRT").setValue(mboremote1.getString("CONTRACT"));			
				
					}
		   	 	else{
		    			throw new MXApplicationException("ste_custom", "InvalidMaintenanceContract");
		    			
		  	 		}
		    	}	
		    	
    		}
    
   		}	
    }//validate
   
   }//class









