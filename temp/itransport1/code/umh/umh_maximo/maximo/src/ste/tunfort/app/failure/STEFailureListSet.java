/**
 *
 * @author  Florence
 */


package ste.tunfort.app.failure;

import java.rmi.RemoteException;
import psdi.app.failure.FailureListSet;
import psdi.app.failure.FailureListSetRemote;
import psdi.mbo.*;
import psdi.util.MXException;

// Referenced classes of package ste.tunfort.app.failure:
//            STEFailureList

public class STEFailureListSet extends FailureListSet
    implements FailureListSetRemote
{
	
	/*
	 *	Author : Florence	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/10/08 10:25:07 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STEFailureListSet.java,v $
 	 *	@Revision History Revision 1.1  2005/10/08 10:25:07  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Added for tunfort failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 09:44:37  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public STEFailureListSet(MboServerInterface mboserverinterface)
        throws MXException, RemoteException
    {
        super(mboserverinterface);
    }

    protected Mbo getMboInstance(MboSet mboset)
        throws MXException, RemoteException
    {
        return new STEFailureList(mboset);
    }

    boolean isModified;
}