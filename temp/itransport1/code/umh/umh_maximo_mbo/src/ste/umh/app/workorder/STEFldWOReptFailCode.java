/*
 * STEFldWOReptFailCode.java
 *
 * Created on January 25, 2005, 8:37 AM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.app.failure.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldWOReptFailCode extends MAXTableDomain 
{

     	/*
 	 *	This class is called when the reported failure class on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/06/22 10:11:59 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOReptFailCode.java,v $
 	 *	@Revision History Revision 1.4  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEFldWOReptFailCode */
    public STEFldWOReptFailCode(MboValue mbovalue)
    {
        super(mbovalue);
        setRelationship("FAILURELIST", "failurecode=:rept_failurecode");
        setListCriteria("parent is null");
        setErrorMessage("steworkorder", "STE_novalidreptfailurecode");
    }

    public void action()
        throws MXException, RemoteException
    {
        //FailureReportSet failurereportset = (FailureReportSet)getMboValue().getMbo().getMboSet("FAILUREREPORT");
        //failurereportset.reflectFailureClass();
        MboValue mbovalue = getMboValue("rept_problemcode");
        mbovalue.setValueNull(11L);
        mbovalue.setFlag(7L, getMboValue().isNull());
        
        MboValue wo5value = getMboValue("wo5");
        wo5value.setValue(getCodefromFailureClass( getMboValue().getString().trim(), getMboValue("woeq2").getString() ));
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