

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


public class FldEQCode extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2005/10/20 02:25:17 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: FldEQCode.java,v $
 	 *	@Revision History Revision 1.5  2005/10/20 02:25:17  florence
 	 *	@Revision History Florence 20102005 : Amended during database testing.
 	 *	@Revision History FCT users requested to remove the felcode for FCT Equipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/10/08 10:12:37  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/09/26 06:33:38  florence
 	 *	@Revision History Florence : 26092005 : ste.umh.app.equipment classes committed for interface program
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:41:31  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldEQCode(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    protected String getContactName(String company,String contactID)
    throws MXException, RemoteException
    {
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("serv_comp2");
        mbosetremote.setWhere("CONTACT_ID = '" + contactID + "'");
	    mbosetremote.reset();
	
        MboRemote mboremote1 = mbosetremote.getMbo(0);
        
    	return mboremote1.getString("CONTACT");
    	
    }
    
    
    
    
    public void validate()
        throws MXException, RemoteException
    {
    	
    	
    	String siteID = getMboValue("SITEID").getString();
    	String sEqnum =  getMboValue("FELCODE").getString()+getMboValue("EQPT_TYP").getString()+ "_" + getMboValue("eqcode").getString();
    
    	
    	if(siteID.trim().equals("EMAS")){    		
    		
    		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    	}
		
         else if(siteID.trim().equals("CTE")){    		
    		
    		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    	}
    	
    //	 else if(siteID.trim().equals("FCT")){    		
    		
    //		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    //	}
    
      	else if(siteID.trim().equals("TSCAN")){    		
    	
    		sEqnum =  getMboValue("EQPT_TYP").getString()+ "_" + getMboValue("eqcode").getString();
     		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    	}
		else if(siteID.trim().equals("UMH")){    		
    	
    		sEqnum =  getMboValue("EQPT_TYP").getString()+ "_" + getMboValue("eqcode").getString();
     		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    	}
		else if(siteID.trim().equals("ITPT")){    		
    	
    		sEqnum =  getMboValue("EQPT_TYP").getString()+ "_" + getMboValue("eqcode").getString();
     		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    	}	

			else if(siteID.trim().equals("DAS")){    		
    	
    		sEqnum =  getMboValue("EQPT_TYP").getString()+ "_" + getMboValue("eqcode").getString();
     		getMboValue("eqnum").setValue(sEqnum.toUpperCase());
    	}
        	
        else{
        		
        }
    	
		getMboValue("eqcode").setValue(getMboValue("eqcode").getString().toUpperCase());
    
    }//validate


}//class








