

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


public class STEFldEQPriority extends MboValueAdapter
{
   
	/*
	 *	Author : Florence	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/10/08 10:14:09 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STEFldEQPriority.java,v $
 	 *	@Revision History Revision 1.2  2005/10/08 10:14:09  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History Include processing to check if the Priority appears in dyna list
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/26 06:37:22  florence
 	 *	@Revision History Florence : 26092005 : ste.umh.app.equipment classes committed for interface program
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:41:31  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEFldEQPriority(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
		System.out.println("STEFldEQPriority");
    }
    
   
    
    
    public void validate()
        throws MXException, RemoteException
    {
    	
    	String siteID=getMboValue("SITEID").getString();
	
   	//===============================================================================================
    //Below to check if the Priority is valid, that is it can be found in the Dyna_list
    //This applies to certain sites : CTE, DAS, TSCAN, JEYES, RCS, FCT, ITPT,PGS,UMH
    //================================================================================================
  
  		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN"))  || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS")) || (siteID.trim().equals("FCT"))){

    		String s=getMboValue("PRIORITY").getString();
    	
    		String whereclause="woPriority";
    
    		if (s!=null || s!=""){
 		
    			String s_trim = s.trim();
   
    			if(s_trim.length()>0){
    	
   		
   					Mbo mbo = getMboValue().getMbo() ;  	
        			MboSetRemote mbosetremote = mbo.getMboSet("EQ_DYNA_LIST");
        			mbosetremote.setWhere("UPPER(NAME) = '" + s_trim.toUpperCase() + "' AND LIST_NAME='" + whereclause + "'");
	    			mbosetremote.reset();
    	
    		
    				int count_eqpttype =mbosetremote.count();
					if (count_eqpttype>0){
				
						MboRemote mboremote1 = mbosetremote.getMbo(0);
        				getMboValue("PRIORITY").setValue(mboremote1.getString("NAME"));			
				
					}
		   		 else{
		    			throw new MXApplicationException("ste_custom", "InvalidPriority");
		    		
		  	 		}
		    	}	
		    	
    		}
    
		}//validation check
    
    
    }//validate

}//class








