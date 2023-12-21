
package ste.umh.app.pm;

import psdi.mbo.*;
import psdi.util.*;
import java.rmi.*;
import psdi.app.pm.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;



public class PmcoverageattrSet extends MboSet
    implements PmcoverageattrSetRemote
{



    public PmcoverageattrSet(MboServerInterface mboserverinterface)
        throws MXException, RemoteException
    {
        super(mboserverinterface);
    }

    protected Mbo getMboInstance(MboSet mboset)
        throws MXException, RemoteException
    {
        return new Pmcoverageattr(mboset);
    }

    public void initDataDictionary()
    {
        super.initDataDictionary();
    }
}