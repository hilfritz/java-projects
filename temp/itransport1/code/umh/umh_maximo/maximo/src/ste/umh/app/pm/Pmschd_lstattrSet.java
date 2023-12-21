
package ste.umh.app.pm;

import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.app.pm.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import ste.umh.app.pm.*;



public class Pmschd_lstattrSet extends MboSet
    implements Pmschd_lstattrSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:33 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: Pmschd_lstattrSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:33  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public Pmschd_lstattrSet(MboServerInterface mboserverinterface)
        throws MXException, RemoteException
    {
        super(mboserverinterface);
    }

    protected Mbo getMboInstance(MboSet mboset)
        throws MXException, RemoteException
    {
        return new Pmschd_lstattr(mboset);
    }

    public void initDataDictionary()
    {
        super.initDataDictionary();
    }
}