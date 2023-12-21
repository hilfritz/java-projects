
package ste.umh.app.pm;



import ste.umh.app.pm.*;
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
import psdi.mbo.MboSet;
import java.util.Calendar;



public class FldPMContract  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:32 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldPMContract.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:32  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public FldPMContract(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    protected java.util.Date getContactExpiry(String sSiteID,String contractID)
    throws MXException, RemoteException
    {
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("PM_SERV");
        mbosetremote.setWhere("CONTRACT = '" + contractID + "' AND SITEID = '"+sSiteID+"' ");
	    mbosetremote.reset();
		
		if(mbosetremote==null){
		
		throw new MXApplicationException("ste_custom", "missingservicecontract");
		}
		else{
		
        MboRemote mboremote1 = mbosetremote.getMbo(0);
        java.util.Date sDLPEndDate = null;
        
        sDLPEndDate = mboremote1.getDate("EXT_EXP_DT");
		if(sDLPEndDate == null){
			sDLPEndDate = mboremote1.getDate("EXT_DT");
			if(sDLPEndDate == null){
				sDLPEndDate = mboremote1.getDate("EXP_DT");
				if(sDLPEndDate == null){
					sDLPEndDate = mboremote1.getDate("END_DT");
				}
			}							
		}
        
    	return sDLPEndDate;
    	}
    	
    }
    
    
    public void validate()
        throws MXException, RemoteException
    {	
    	
    	getMboValue("exp_dt").setValue(getContactExpiry(getMboValue("siteid").getString(),getMboValue("contract").getString()));
        
    }


}