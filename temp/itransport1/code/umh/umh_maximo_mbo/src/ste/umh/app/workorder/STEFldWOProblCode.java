/*
 * STEFldWOProblCode.java
 *
 * Created on January 25, 2005, 8:41 AM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.app.workorder.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldWOProblCode extends MboValueAdapter 
{

    public STEFldWOProblCode(MboValue mbovalue)
    {
        super(mbovalue);
    }

    public void init() throws MXException, RemoteException
    {
        if(getMboValue("rept_failurecode").isNull())
            getMboValue().setFlag(7L, true);
    }

    public boolean hasList()
    {
        if(getMboValue().getMbo().isZombie())
            return true;
        try
        {
            if(getMboValue("rept_failurecode").isNull())
                return false;
        }
        catch(Exception exception)
        {
            return false;
        }
        return true;
    }
    
}