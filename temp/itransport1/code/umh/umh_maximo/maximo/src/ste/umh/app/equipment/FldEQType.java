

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


public class FldEQType extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2005/10/20 02:25:17 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: FldEQType.java,v $
 	 *	@Revision History Revision 1.5  2005/10/20 02:25:17  florence
 	 *	@Revision History Florence 20102005 : Amended during database testing.
 	 *	@Revision History FCT users requested to remove the felcode for FCT Equipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/10/08 10:13:20  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History Include processing to check if the Type of equipment appears in dyna list
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/09/26 06:33:38  florence
 	 *	@Revision History Florence : 26092005 : ste.umh.app.equipment classes committed for interface program
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:41:31  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldEQType(MboValue mbovalue)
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


		//===============================================================================================
    	//Below is to check if the Equipment Type is valid, that is it can be found in the Dyna_list
    	//It apples to certain sites : CTE, DAS, TSCAN, JEYES, RCS, FCT,ITPT,PGS,UMH
    	//================================================================================================
    	
		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN")) || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS"))  || (siteID.trim().equals("FCT"))){
		
    		System.out.println("ste.umh.app.equipment.FldEQType:validate");

    		String s=getMboValue("EQPT_TYP").getString();
    	
    		String whereclause="EQtype";
    		
    		if (s!=null || s!=""){
    		
    			String s_trim = s.trim();
    			System.out.println("EQPT_TYPE AFTER TRIM" + s_trim);
    		
    			if(s_trim.length()>0){
    	
   					Mbo mbo = getMboValue().getMbo() ;  	
        			MboSetRemote mbosetremote = mbo.getMboSet("EQ_DYNA_LIST");
        			mbosetremote.setWhere("UPPER(NAME) = '" + s_trim.toUpperCase() + "' AND LIST_NAME='" + whereclause + "'");
	    			mbosetremote.reset();
    	
    		
    				int count_eqpttype =mbosetremote.count();
					if (count_eqpttype>0){
					
						MboRemote mboremote1 = mbosetremote.getMbo(0);
        				getMboValue("EQPT_TYP").setValue(mboremote1.getString("NAME"));			
				
					}
		   	 	else{
		    			throw new MXApplicationException("ste_custom", "InvalidEquipmentType");
		    		
		  	 		}
		    	}	
		    	
    		}
    
   		}//field validation check
    	

    	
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
    
        	
		if ((siteID.trim().equals("CTE")) || (siteID.trim().equals("TSCAN"))  || (siteID.trim().equals("UMH")) || (siteID.trim().equals("ITPT")) || (siteID.trim().equals("EA")) || (siteID.trim().equals("DAS")) || (siteID.trim().equals("JEYES")) || (siteID.trim().equals("PGS")) || (siteID.trim().equals("RCS")) || (siteID.trim().equals("FCT"))){
		}
	
		else{
		
  		//==================================================================================================
		//Changing into Uppercase of this Equipment Type was implemented previously in Phase 1. 
		//This below statement will not be implemented in Phase 2. 
		//Equipment Type in Phase 2 will follow DYNA_LIST
		//==================================================================================================
    	
			getMboValue("EQPT_TYP").setValue(getMboValue("EQPT_TYP").getString().toUpperCase());
    	}
    
    
    }//validate

}//class








