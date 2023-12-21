/*
 * STEFldWOProblemCode.java
 *
 * Created on April 26, 2005, 3:22 PM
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
public class STEFldWOProblemCode extends psdi.app.workorder.FldWOProblemCode 
{

     	/*
 	 *	This class is called when the actual problem code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2005/06/22 10:11:59 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOProblemCode.java,v $
 	 *	@Revision History Revision 1.6  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEFldWOProblemCode */
    public STEFldWOProblemCode(MboValue mbovalue)
    {
        super(mbovalue);
    }
    
    public void validate()
        throws MXException, RemoteException
    {
        super.validate();
        if (!getMboValue().isNull())
        {
            String failurecode = getMboValue().getMbo().getString("failurecode");
            String theparent = getCodefromFailureClass( failurecode, "" );
            String problemcode = getMboValue().getMbo().getString("problemcode");
            String theparent2 = getCodefromFailureClass(problemcode, theparent);
            getMboValue().getMbo().setValue("woeq2", theparent2, 11L);
        }
    }
    
    protected String getCodefromFailureClass(String failurecode, String theparent) throws MXException, RemoteException
    {
        String thecode = "";
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboValue().getMbo().getMboSet("WO_FailureList");
        if (theparent != "")
            failurelistsetremote.setWhere("failurecode='" + failurecode + "' and parent = '" + theparent + "'");
        else
            failurelistsetremote.setWhere("failurecode='" + failurecode + "'");
        failurelistsetremote.reset();
        FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
        thecode = String.valueOf(failurelistremote.getInt("failurelist"));
        return thecode;
    }
    
    public void action()
        throws MXException, RemoteException
    {
        WO test = (WO) getMboValue().getMbo();
        System.out.println("problem code action 1");
        if (!test.getDuplicated())
        {
            System.out.println("problem code action 2");
            MboValue mbovalue = getMboValue("tsk_causecode");
            mbovalue.setValueNull(11L);
            mbovalue.setFlag(7L, getMboValue().isNull());

            mbovalue = getMboValue("tsk_remedycode");
            mbovalue.setValueNull(11L);
            mbovalue.setFlag(7L, getMboValue().isNull());
            System.out.println("problem code action 3");
        }
        System.out.println("problem code action 4");
    }


}
