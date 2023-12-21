/*
 * STEFldReptTaskWORemedyCode.java
 *
 * Created on June 9, 2005, 4:27 AM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.app.failure.*;
import psdi.app.workorder.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldReptTaskWORemedyCode extends MboValueAdapter
{
    
     	/*
 	 *	This class is called when the remedy code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:11:59 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldReptTaskWORemedyCode.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    //ste.umh.app.workorder.STEFldReptTaskWORemedyCode
    /** Creates a new instance of STEFldReptTaskWORemedyCode */
    public STEFldReptTaskWORemedyCode(MboValue mbovalue) 
    {
        super(mbovalue);
    }
    
    public void init()
        throws MXException, RemoteException
    {
        if(getMboValue("tsk_causecode").isNull())
            getMboValue().setFlag(7L, true);
    }
    
    public void validate()
        throws MXException, RemoteException
    {
        if(getMboValue().isNull())
            return;
        WO wo = (WO)getMboValue().getMbo();
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboValue().getMbo().getMboSet("WO_FailureList");
        failurelistsetremote.setWhere("failurecode='" + wo.getString("tsk_remedycode") + "' and parent = '" + getMboValue("woeq3").getString() + "'");
        failurelistsetremote.reset();
        if (failurelistsetremote.count() == 1)
            return;
        else
        {
            MboValue mbovalue = getMboValue();
            Object aobj[] = { mbovalue.getColumnTitle(), mbovalue.getCurrentValue().toString() };
            throw new MXApplicationException("steworkorder", "STE_novalidremedy", aobj);
        }
    }
    
    protected String getCodefromFailureClass(String failurecode, String theparent) throws MXException, RemoteException
    {
        WO wo = (WO)getMboValue().getMbo();
        String thecode = "";
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) wo.getMboSet("WO_FailureList");
        if (theparent != "")
            failurelistsetremote.setWhere("failurecode='" + failurecode + "' and parent = '" + theparent + "'");
        else
            failurelistsetremote.setWhere("failurecode='" + failurecode + "'");
        failurelistsetremote.reset();
        FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
        thecode = String.valueOf(failurelistremote.getInt("failurelist"));
        return thecode;
    }
    
}
