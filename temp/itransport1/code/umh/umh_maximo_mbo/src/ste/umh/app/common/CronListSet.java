package ste.umh.app.common;


import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.umh.app.common.*;


public class CronListSet extends MboSet implements CronListSetRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:27:54 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: CronListSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:27:54  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  public CronListSet(MboServerInterface ms) throws MXException, RemoteException
  {
    super(ms);
  }

  protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
  {
  	
    return new CronList(ms);
  }


	public void initDataDictionary()
	{
		
		super.initDataDictionary();
	
	}



}


