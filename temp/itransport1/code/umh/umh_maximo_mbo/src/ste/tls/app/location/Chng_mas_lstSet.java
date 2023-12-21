package ste.tls.app.location;

import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.app.location.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.tls.app.location.*;


public class Chng_mas_lstSet extends MboSet implements Chng_mas_lstSetRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:23:18 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: Chng_mas_lstSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:23:18  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  public Chng_mas_lstSet(MboServerInterface ms) throws MXException, RemoteException
  {
    super(ms);
  }

  protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
  {
    return new Chng_mas_lst(ms);
  }


	public void initDataDictionary()
	{
		
		super.initDataDictionary();
		
	}


}


