

package ste.umh.app.location;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.*;
import psdi.app.location.*;

public class STEFldInstallContract extends MboValueAdapter
{ 

	/*
	 *	Author : Florence
	 *
	 */


    public STEFldInstallContract(MboValue mbovalue)
    {
        super(mbovalue);
        
    }

	public void validate()
        throws MXException, RemoteException
    {
    	super.validate();	
    	
    //================================================================================================
    //To check if the Installation Contract is valid, that is to be found in the Servicecontract.
    //This check applies to Site : CTE, DAS, TSCAN, JEYES, RCS, FCT, ITPT,PGS,UMH
    //================================================================================================
    	
    	String siteID=getMboValue("SITEID").getString();

  		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN"))  || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS")) || (siteID.trim().equals("FCT"))){

    		String s=getMboValue("INSTL_CTRT").getString();
    	
    		if (s!=null || s!=""){
    		
    			String s_trim = s.trim();
    		
    			if(s_trim.length()>0){
    		   				
   					Mbo mbo = getMboValue().getMbo() ;  	
        			MboSetRemote mbosetremote = mbo.getMboSet("LOC_SERV_INSTL");
        			mbosetremote.reset();
    	
    				int count_installcontract =mbosetremote.count();
			
					if (count_installcontract>0){
					
						MboRemote mboremote1 = mbosetremote.getMbo(0);
        				getMboValue("INSTL_CTRT").setValue(mboremote1.getString("CONTRACT"));
					
					}
		   	 		else{
		    				throw new MXApplicationException("ste_custom", "InvalidInstallationContract");
		    		
		  	 		}
		    	}	
		    	
    		}
    	}//applies to certain sites
   
   }//validate
 
}//class

