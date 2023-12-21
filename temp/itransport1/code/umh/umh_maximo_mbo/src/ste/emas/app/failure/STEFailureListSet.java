/**
 *
 * @author  adji
 */


package ste.emas.app.failure;

import java.rmi.RemoteException;
import psdi.app.failure.FailureListSet;
import psdi.app.failure.FailureListSetRemote;
import psdi.mbo.*;
import psdi.util.MXException;

// Referenced classes of package ste.emas.app.failure:
//            STEFailureList

public class STEFailureListSet extends FailureListSet
    implements FailureListSetRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 09:44:37 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEFailureListSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 09:44:37  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public STEFailureListSet(MboServerInterface mboserverinterface)
        throws MXException, RemoteException
    {
		
        super(mboserverinterface);
		System.out.println("Inside Emas site checking for Failureclass 5:");
    }

    protected Mbo getMboInstance(MboSet mboset)
        throws MXException, RemoteException
    {
		
        return new STEFailureList(mboset);
		
    }

    boolean isModified;
}