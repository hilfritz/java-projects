package ste.umh.app.pm;

import java.rmi.*;
import psdi.util.*;
import psdi.mbo.*;
import psdi.server.*;
import java.util.*;
import psdi.app.pm.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.umh.app.pm.*;



public class Pmschd_lstattr extends Mbo implements Pmschd_lstattrRemote
{
 
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:33 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: Pmschd_lstattr.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:33  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


 
  protected static String sKeyValue = "";
  
  
  
  public void add() throws MXException, RemoteException
    {
    		setValue("lst_uid", sKeyValue);
            super.add();
     }

  
  public static void setKeyValue(String s)
  {
        sKeyValue = s;
  }
    
    
  public Pmschd_lstattr(MboSet ms) throws MXException, RemoteException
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


