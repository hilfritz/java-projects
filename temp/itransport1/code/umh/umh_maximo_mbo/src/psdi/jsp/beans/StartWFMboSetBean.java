// Decompiled by DJ v3.0.0.63 Copyright 2002 Atanas Neshkov  Date: 2/18/2011 3:23:38 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   StartWFMboSetBean.java

package psdi.jsp.beans;

import java.rmi.RemoteException;
import psdi.util.MXException;
import psdi.workflow.WFActionSetRemote;
import psdi.workflow.virtual.StartWFSetRemote;

// Referenced classes of package psdi.jsp.beans:
//            MboSetBean, WFMboSetBean

public class StartWFMboSetBean extends MboSetBean
{

    public StartWFMboSetBean()
    {
    }

    public synchronized boolean executeWorkflow()
        throws MXException, RemoteException
    {
        if(super.mboSetRemote == null)
        {
            return false;
        } else
        {
            psdi.mbo.MboSetRemote mbosetremote = ((StartWFSetRemote)super.mboSetRemote).executeWorkflow();
            ((WFMboSetBean)super.parent).setActionSet((WFActionSetRemote)mbosetremote);
            return mbosetremote != null;
        }
    }
}