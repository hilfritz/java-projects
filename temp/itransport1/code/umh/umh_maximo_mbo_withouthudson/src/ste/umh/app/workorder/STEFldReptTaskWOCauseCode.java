/*
 * STEFldReptTaskWOCauseCode.java
 *
 * Created on June 8, 2005, 9:07 AM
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
public class STEFldReptTaskWOCauseCode extends MboValueAdapter
{
     	/*
 	 *	This class is called when the cause code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_32 $
 	 *	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2009/03/20 09:25:04 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEFldReptTaskWOCauseCode.java,v $
 	 *	@Revision History Revision 1.6  2009/03/20 09:25:04  thauhuang
 	 *	@Revision History athau20090320 : modified check if the rept_problemcode is not null then set the cause code not read only
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEFldReptTaskWOCauseCode */
    public STEFldReptTaskWOCauseCode(MboValue mbovalue) 
    {
        super(mbovalue);
    }
    
    public void init()
        throws MXException, RemoteException
    {
//        System.out.println("task cause init 1");
        if(getMboValue("problemcode").isNull())
            getMboValue().setFlag(7L, true);
        if(getMboValue("rept_problemcode").isNull())
            getMboValue().setFlag(7L, true);
            
//        System.out.println("task cause init 2");
    }
    
    public void validate()
        throws MXException, RemoteException
    {
//        System.out.println("task cause validate 1");
        if(!getMboValue().isNull())
        {    
//            System.out.println("task cause validate 2");
            WO wo = (WO)getMboValue().getMbo();
//            System.out.println("task cause validate 3");
            FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboValue().getMbo().getMboSet("WO_FailureList");
//            System.out.println("task cause validate 4");
            failurelistsetremote.setWhere("failurecode='" + wo.getString("tsk_causecode") + "' and parent = '" + getMboValue("woeq2").getString() + "'");
//            System.out.println("task cause validate 5");
            failurelistsetremote.reset();
//            System.out.println("task cause validate 6");
            if (failurelistsetremote.count() == 1)
                return;
            else
            {
                MboValue mbovalue = getMboValue();
                Object aobj[] = { mbovalue.getColumnTitle(), mbovalue.getCurrentValue().toString() };
                throw new MXApplicationException("steworkorder", "STE_novalidcause", aobj);
            }
        }
    }
    
    public void action()
        throws MXException, RemoteException
    {
        if (!getMboValue().isNull())
        {
            MboValue woeq3value = getMboValue("woeq3");
            woeq3value.setValue(getCodefromFailureClass( getMboValue().getString().trim(), getMboValue("woeq2").getString() ));
        }
        
        WO test = (WO) getMboValue().getMbo();
//        System.out.println("task cause action 1");
        if (!test.getDuplicated())
        {
            MboValue mbovalue = getMboValue("tsk_remedycode");
            mbovalue.setValueNull(11L);
            mbovalue.setFlag(7L, getMboValue().isNull());
        }
    }
    
    protected String getCodefromFailureClass(String failurecode, String theparent) throws MXException, RemoteException
    {
//        System.out.println("task cause getCodefromFailureClass 1");
        WO wo = (WO)getMboValue().getMbo();
//        System.out.println("task cause getCodefromFailureClass 2");
        String thecode = "";
//        System.out.println("task cause getCodefromFailureClass 3");
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) wo.getMboSet("WO_FailureList");
//        System.out.println("task cause getCodefromFailureClass 4");
        if (theparent != "")
            failurelistsetremote.setWhere("failurecode='" + failurecode + "' and parent = '" + theparent + "'");
        else
            failurelistsetremote.setWhere("failurecode='" + failurecode + "'");
//        System.out.println("task cause getCodefromFailureClass 5");
        failurelistsetremote.reset();
//        System.out.println("task cause getCodefromFailureClass 6");
        FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
//        System.out.println("task cause getCodefromFailureClass 7");
        thecode = String.valueOf(failurelistremote.getInt("failurelist"));
//        System.out.println("task cause getCodefromFailureClass 8");
        return thecode;
    }
    
}
