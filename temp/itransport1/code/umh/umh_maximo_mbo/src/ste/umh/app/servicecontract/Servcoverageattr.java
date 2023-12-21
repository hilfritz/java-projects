package ste.umh.app.servicecontract;

import java.rmi.*;
import psdi.util.*;
import psdi.mbo.*;
import psdi.server.*;
import java.util.*;
import psdi.app.servicecontract.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.umh.app.servicecontract.*;



public class Servcoverageattr extends Mbo implements ServcoverageattrRemote
{
 
 
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/12/08 10:06:43 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: Servcoverageattr.java,v $
 	 *	@Revision History Revision 1.4  2005/12/08 10:06:43  adji
 	 *	@Revision History adji20051208: added new method for creating new servicecontract coverage
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 12:29:34  adji
 	 *	@Revision History adji20050622: modify add method using getOwner method and take current data using mboremote
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:54:47  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

  


    public void add()
        throws MXException, RemoteException
    {
        MboRemote mboremote = getOwner();
		if(mboremote != null ){
		    setValue("siteid", mboremote.getString("siteid"));
            setValue("contract", mboremote.getString("contract"));
		}
    }

  
    
	public Servcoverageattr(MboSet ms) throws MXException, RemoteException
	{
		super(ms);
	    isModified = false;
	}


    
    public void modify()
        throws MXException, RemoteException
    {
    	
		super.modify();
    	
		MboSetRemote mbosetremote = null;
        MboRemote mboremote = null;
    	if(!isNull("EQNUM")){
    		mbosetremote=MXServer.getMXServer().getMboSet("EQUIPMENT",getUserInfo());
    		mbosetremote.setWhere("eqnum='"+getString("eqnum")+"' and siteid='"+getString("SITEID")+"'");
    		mbosetremote.reset();
    		mboremote = mbosetremote.getMbo(0);
    		setValue("EQPT_TYP", mboremote.getString("EQPT_TYP"), 11L);
    		setValue("location", mboremote.getString("location"), 11L);
    	}
    	
    	if(!isNull("LOCATION")){
    		mbosetremote=MXServer.getMXServer().getMboSet("LOCATIONS",getUserInfo());
    		mbosetremote.setWhere("location='"+getString("location")+"' and siteid='"+getString("SITEID")+"'");
    		mbosetremote.reset();
    		mboremote = mbosetremote.getMbo(0);
    		setValue("LOC_TYP", mboremote.getString("LOC_TYP"), 11L);
    	}
    	
        if(!isModified)
        {
            isModified = true;    	   
            setValue("MODIFIED_DT", MXServer.getMXServer().getDate(), 2L);
            setValue("MODIFIED_BY", getUserInfo().getUserName(), 2L);
        }
        
        
    	
    	
    }

    
    

    public void save()
        throws MXException, RemoteException
    {
    	super.save();
    	
   	}
   	boolean isModified ;

}


