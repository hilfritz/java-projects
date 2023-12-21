package ste.umh.app.servicecontract;

import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.app.servicecontract.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.umh.app.servicecontract.*;



public class ServcoverageattrSet extends MboSet implements ServcoverageattrSetRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/10/13 04:36:13 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: ServcoverageattrSet.java,v $
 	 *	@Revision History Revision 1.3  2005/10/13 04:36:13  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:54:47  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


  public ServcoverageattrSet(MboServerInterface ms) throws MXException, RemoteException
  {
    super(ms);
    System.out.println("ste.umh.app.servicecontract");
  }

  protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
  {
    return new Servcoverageattr(ms);
  }


	public void initDataDictionary()
	{
		
		super.initDataDictionary();
		
	}


}


