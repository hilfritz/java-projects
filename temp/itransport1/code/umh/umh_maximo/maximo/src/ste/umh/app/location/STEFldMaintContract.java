

package ste.umh.app.location;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.*;
import psdi.app.location.*;

public class STEFldMaintContract extends MboValueAdapter
{

	/*
	 *	Author : Florence	
	 *
	 */


    public STEFldMaintContract(MboValue mbovalue)
    {
        super(mbovalue);
        
    }

	public void validate()
        throws MXException, RemoteException
    {
    	super.validate();

    //================================================================================================
    //Below to check if the Maintenance Contract is valid, that is to be found in the Servicecontract
    //This applies to certain sites : CTE, DAS, TSCAN, JEYES, RCS, FCT, ITPT, PGS, UMH
    //================================================================================================
        
        String siteID=getMboValue("SITEID").getString();

  		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN"))  || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS")) || (siteID.trim().equals("FCT"))){  	
    
    		String s=getMboValue("MAINT_CTRT").getString();
    	
    		if (s!=null || s!=""){
    			
    		String s_trim = s.trim();
    		
    			if(s_trim.length()>0){
    		
   					Mbo mbo = getMboValue().getMbo() ;  	
        			MboSetRemote mbosetremote = mbo.getMboSet("LOC_SERV_MAINT");
	    			mbosetremote.reset();
    	
    				int count_installcontract =mbosetremote.count();
				
					if (count_installcontract>0){
						MboRemote mboremote1 = mbosetremote.getMbo(0);
        				getMboValue("MAINT_CTRT").setValue(mboremote1.getString("CONTRACT"));
					
					}
		   	 		else{
		    				throw new MXApplicationException("ste_custom", "InvalidMaintenanceContract");
		    		
		  	 		}
		   		 }	
		    	
    		}
    	}//applies to certain sites
  
   }//validate
 
}//class


