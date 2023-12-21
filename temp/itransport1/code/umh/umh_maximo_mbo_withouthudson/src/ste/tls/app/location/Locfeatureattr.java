package ste.tls.app.location;

import java.rmi.*;
import psdi.util.*;
import psdi.mbo.*;
import psdi.server.*;
import java.util.*;
import psdi.app.location.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.tls.app.location.*;



public class Locfeatureattr extends Mbo implements LocfeatureattrRemote
{
 
 
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 13:11:43 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: Locfeatureattr.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 13:11:43  adji
 	 *	@Revision History adji20050622: modify add method using getOwner method and take current data using mboremote
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:23:19  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  protected static String sKeyValue = "";
  
  
  
//  public void add() throws MXException, RemoteException
//    {
//    		setValue("location", sKeyValue);
//            super.add();
//     }


	public void add()
	    throws MXException, RemoteException
	{
	    MboRemote mboremote = getOwner();
	    if(mboremote != null )
	        setValue("location", mboremote.getString("location"));
	}



  
  public static void setKeyValue(String s)
  {
        sKeyValue = s;
  }
    
    
  public Locfeatureattr(MboSet ms) throws MXException, RemoteException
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



   	boolean isModified ;

}


