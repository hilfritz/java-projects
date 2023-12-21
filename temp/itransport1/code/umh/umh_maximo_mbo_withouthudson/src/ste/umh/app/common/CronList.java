package ste.umh.app.common;

import java.rmi.*;
import psdi.util.*;
import psdi.mbo.*;
import psdi.server.*;
import java.util.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.umh.app.common.*;


public class CronList extends Mbo implements CronListRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:27:54 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: CronList.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:27:54  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  protected static String sList_name = "";
 
  public CronList(MboSet ms) throws MXException, RemoteException
	{
		super(ms);
	    isModified = false;	    
	}


    public static void setListName(String listName){
    	
    	sList_name = listName;
    	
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

  public void add() throws MXException, RemoteException
    {
    	
		setValue("list_name",sList_name);
        super.add();
            
     }



   	boolean isModified ;

}


