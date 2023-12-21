package ste.tls.app.location;

import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.app.location.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.tls.app.location.*;



public class LocpoleattrSet extends MboSet implements LocpoleattrSetRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 11:47:37 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: LocpoleattrSet.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 11:47:37  thauhuang
 	 *	@Revision History athau20050622 : change ackage to package (spelling error)
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:23:19  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  public LocpoleattrSet(MboServerInterface ms) throws MXException, RemoteException
  {
    super(ms);
  }

  protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
  {
    return new Locpoleattr(ms);
  }


}



