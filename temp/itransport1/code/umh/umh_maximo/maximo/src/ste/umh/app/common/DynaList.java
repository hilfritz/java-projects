package ste.umh.app.common;

import java.rmi.*;
import psdi.util.*;
import psdi.mbo.*;
import psdi.server.*;
import java.util.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;


public class DynaList extends Mbo implements DynaListRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/12/09 08:23:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: DynaList.java,v $
 	 *	@Revision History Revision 1.4  2005/12/09 08:23:18  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 12:57:04  adji
 	 *	@Revision History adji20050622: modify add method using getOwner method and take current data using mboremote
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:27:54  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	public DynaList(MboSet ms) throws MXException, RemoteException
	{
		super(ms);
	    isModified = false;	    
	}

    public void modify()
        throws MXException, RemoteException
    {
    	
    	
        if(!isModified)
        {
            isModified = true;    	   
            setValue("MODIFIED_DT", MXServer.getMXServer().getDate(), 2L);
            setValue("MODIFIED_BY", getUserInfo().getUserName(), 2L);
        }
        
        
    	
    	
    }

	public void add()
	    throws MXException, RemoteException
	{
	    MboRemote mboremote = getOwner();
	    if(mboremote != null ){
	        setValue("siteid", mboremote.getString("siteid"));
	        setValue("orgid", mboremote.getString("orgid"));
	        setValue("DISABLED", "N");
	        setValue("list_name", mboremote.getString("list_name"));
	    }
	}


   	boolean isModified ;

}


