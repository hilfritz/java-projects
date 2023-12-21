

package ste.umh.app.location;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.*;
import psdi.app.location.*;

public class STEFldLocType extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/08 10:17:12 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STEFldLocType.java,v $
 	 *	@Revision History Revision 1.4  2005/10/08 10:17:12  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add processing for Phase 2 to check if Location type is valid in dyna list
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/09/26 06:34:30  florence
 	 *	@Revision History Florence : 26092005 : ste.umh.app.location classes committed for interface program
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEFldLocType(MboValue mbovalue)
    {
        super(mbovalue);
    }

    public void validate()
        throws MXException, RemoteException
    {
    	
    	String siteID = getMboValue("siteID").getString();
    	

   		String whereclause="";
    	
    //================================================================================================
    //Below to check if the Location Type is valid, that is to be found in the Dyna_list
    //This check applies to sites : CTE, DAS, TSCAN, JEYES, RCS, FCT, ITPT, PGS, UMH
    //================================================================================================
  	
  		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN"))  || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS")) || (siteID.trim().equals("FCT"))){    	
    	
	    	String s=getMboValue("LOC_TYP").getString();
    	
    		whereclause="Loctype";
    
    		if (s!=null || s!=""){
    		
    			String s_trim = s.trim();
    		
    			if(s_trim.length()>0){
    		
   					Mbo mbo = getMboValue().getMbo() ;  	
        			MboSetRemote mbosetremote = mbo.getMboSet("LOC_DYNA_LIST");
        			mbosetremote.setWhere("UPPER(NAME) = '" + s_trim.toUpperCase() + "' AND LIST_NAME='" + whereclause + "'");
	    			mbosetremote.reset();
    	
    				int count_loctype =mbosetremote.count();
					
					if (count_loctype>0){
		
						MboRemote mboremote1 = mbosetremote.getMbo(0);
        				getMboValue("LOC_TYP").setValue(mboremote1.getString("NAME"));
					
					}
		   	 		else{

		    				throw new MXApplicationException("ste_custom", "InvalidLocationType");
		    		
		  	 		}
		    	}	
		    	
    		}
    	}//applies to certain sites
    	
    
    //===============================================================================================
   //To check if Required for Phase 1
    //===============================================================================================	
    //	if(siteID.trim().equals("EMAS")){    		
    //		getMboValue("LOC_TYP").setValue(getMboValue("type").getString());
    //	}
    //	else if(siteID.trim().equals("TLS")){    		
    //		getMboValue("type").setValue("TLS");
    //	}
    	
        
        super.validate();
        
    }
    
}