// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 1/7/2005 9:51:56 AM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   FldContactID.java

package ste.tls.app.location;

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
import ste.tls.app.location.*;




public class FldIntersecNum extends MboValueAdapter
{
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:23:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldIntersecNum.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:23:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldIntersecNum(MboValue mbovalue)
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
    
    protected boolean checkIntersectionNo(String sIntersectionNo,String sLocation)
    throws MXException, RemoteException
    {
    	
    	int num_of_intersection = 0;
    	
    	Mbo mbo = getMboValue().getMbo() ;  	
        MboSetRemote mbosetremote = mbo.getMboSet("LOC_INT_NUM");
        mbosetremote.setWhere("INTERSEC_NUM = '" + sIntersectionNo + "' and DISABLED = 'N' and LOCATION <> '"+ sLocation +"'");
	    mbosetremote.reset();    	
        num_of_intersection = mbosetremote.count();
    	
    	if(num_of_intersection > 0)    	
    		return true;
    	else
    		return false;
    		
    		
    }
    
    
    
    public void validate()
        throws MXException, RemoteException
    {
    	String sIntersectionNo = "";
    	sIntersectionNo = getMboValue("INTERSEC_NUM").getString();
    	
    	System.out.println("Intersection No = " + sIntersectionNo);
    	
    	if(checkIntersectionNo(getMboValue("INTERSEC_NUM").getString(),getMboValue("LOCATION").getString())){
    		 throw new MXApplicationException("ste_custom", "duplicateIntersectionNo");
    	}
        
    }


}








