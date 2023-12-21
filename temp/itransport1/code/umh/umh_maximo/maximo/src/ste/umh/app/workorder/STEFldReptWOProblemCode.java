/*
 * STEFldReptWOProblemCode.java
 *
 * Created on May 9, 2005, 10:48 AM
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
public class STEFldReptWOProblemCode extends psdi.app.workorder.FldWOProblemCode 
{

     	/*
 	 *	This class is called when the reported problem code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_32 $
 	 *	@CVS $Revision: 1.7 $
 	 *	@Date Modified $Date: 2009/03/23 00:24:33 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEFldReptWOProblemCode.java,v $
 	 *	@Revision History Revision 1.7  2009/03/23 00:24:33  thauhuang
 	 *	@Revision History athau20090323 : modified check if the rept_problemcode is not null then set the cause code not read only
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2009/02/09 02:57:28  thauhuang
 	 *	@Revision History athau20090209 : added more filter on problem code where parent is null
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */        
    
    /** Creates a new instance of STEFldWOProblemCode */
    public STEFldReptWOProblemCode(MboValue mbovalue)
    {
        super(mbovalue);
    }
    
    public void init()
        throws MXException, RemoteException
    {
        if(getMboValue("rept_failurecode").isNull())
            getMboValue().setFlag(7L, true);
    }
    
    public void validate()
        throws MXException, RemoteException
    {
        if(getMboValue().isNull())
            return;
        WO wo = (WO)getMboValue().getMbo();
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboValue().getMbo().getMboSet("WO_FailureList");
        failurelistsetremote.setWhere("failurecode='" + wo.getString("rept_problemcode") + "' and parent = '" + getCodefromFailureClass(wo.getString("rept_failurecode")) + "'");
        failurelistsetremote.reset();
        if (failurelistsetremote.count() == 1)
            return;
        else
        {
            MboValue mbovalue = getMboValue();
            Object aobj[] = { mbovalue.getColumnTitle(), mbovalue.getCurrentValue().toString() };
            throw new MXApplicationException("workorder", "problemcode", aobj);
        }
    }
    
    protected String getCodefromFailureClass(String failurecode) throws MXException, RemoteException
    {
        String thecode = "";
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboValue().getMbo().getMboSet("WO_FailureList");
        failurelistsetremote.setWhere("failurecode='" + failurecode + "' and parent is null");
        failurelistsetremote.reset();
        FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
        thecode = String.valueOf(failurelistremote.getInt("failurelist"));
        return thecode;
    }
    
    public void action()
        throws MXException, RemoteException
    {
    	if (getMboValue("worktype").getCurrentValue().toString().equalsIgnoreCase("PM")){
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

}
