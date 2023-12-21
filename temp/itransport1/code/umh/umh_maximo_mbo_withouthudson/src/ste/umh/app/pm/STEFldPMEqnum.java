package ste.umh.app.pm;




import java.rmi.RemoteException;
import psdi.app.equipment.FldEqnum;
import psdi.mbo.*;
import psdi.app.pm.FldPMEqnum;
import psdi.util.MXApplicationException;
import psdi.util.MXException;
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


public class STEFldPMEqnum extends FldPMEqnum
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:33 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEFldPMEqnum.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:33  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEFldPMEqnum(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    

    public void validate()
        throws MXException, RemoteException
    {
		String siteID = getMboValue("siteID").getString();
    	
    	if(siteID.trim().equals("EMAS")){    		
    		getMboValue("EQPT_TYP").setValue(getEquipmentType(getMboValue("eqnum").getString()));
    	}
    	else if(siteID.trim().equals("TLS")){    		
    		
    	}
    	
    	
    	
        super.validate();
    }



    protected String getEquipmentType(String eqnum)
    throws MXException, RemoteException
    {
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("EQUIPMENT");
        mbosetremote.setWhere("EQNUM = '" + eqnum + "'");
	    mbosetremote.reset();

        MboRemote mboremote1 = mbosetremote.getMbo(0);
        
    	return mboremote1.getString("EQPT_TYP");
    	
    }
    
    
    


}