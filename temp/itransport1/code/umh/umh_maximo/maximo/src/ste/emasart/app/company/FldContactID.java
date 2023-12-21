// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 1/7/2005 9:51:56 AM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   FldContactID.java

package ste.emasart.app.company;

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



public class FldContactID extends MboValueAdapter
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 09:39:09 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldContactID.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 09:39:09  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


   
    public FldContactID(MboValue mbovalue)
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
    	
    	String contactName = getContactName(getMboValue("vendor").getString(),getMboValue("CON_CONTACT_ID").getString()); 
	
    	getMboValue("CON_CONTACT_NAME").setValue(contactName);
		
        
    }


}








