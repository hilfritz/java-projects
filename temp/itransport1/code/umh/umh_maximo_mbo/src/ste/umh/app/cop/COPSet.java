/*
 * COPSet.java
 *
 * Created on March 24, 2005, 5:15 PM
 */

package ste.umh.app.cop;

import psdi.mbo.*;
import psdi.mbo.custapp.*;
import java.rmi.RemoteException;
import psdi.util.MXException;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class COPSet extends CustomMboSet implements COPSetRemote {
    
    public COPSet(MboServerInterface mboserverinterface)
        throws MXException, RemoteException
    {
        super(mboserverinterface);
    }

    protected Mbo getMboInstance(MboSet mboset)
        throws MXException, RemoteException
    {
        return new COP(mboset);
    }
}
