package ste.tls.app.location;

import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.app.location.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.tls.app.location.*;


public class LocfeatureattrSet extends MboSet implements LocfeatureattrSetRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:23:19 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: LocfeatureattrSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:23:19  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  public LocfeatureattrSet(MboServerInterface ms) throws MXException, RemoteException
  {
    super(ms);
  }

  protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
  {
    return new Locfeatureattr(ms);
  }


	public void initDataDictionary()
	{
		
		super.initDataDictionary();
//		MboSetInfo mbosetinfo = getMboSetInfo();
//		
//		MboValueInfo mbovalueinfo1 = mbosetinfo.getMboValueInfo("feat1");
//		mbovalueinfo1.setPersistent(false);
		
	}


}


