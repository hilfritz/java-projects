/*
 * STEFldWOFailureCode.java
 *
 * Created on June 9, 2005, 5:50 AM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.app.failure.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldWOFailureCode extends psdi.app.workorder.FldWOFailureCode
{
    
     	/*
 	 *	This class is called when the actual failure class on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:12:00 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOFailureCode.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:12:00  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEFldWOFailureCode */
    public STEFldWOFailureCode(MboValue mbovalue)
    {
        super(mbovalue);
        setRelationship("FAILURELIST", "failurecode=:failurecode");
        setListCriteria("parent is null");
        setErrorMessage("workorder", "failurecode");
    }
    
    public void action()
        throws MXException, RemoteException
    {
        super.action();
        
        MboValue mbovalue = getMboValue("tsk_causecode");
        mbovalue.setValueNull(11L);
        mbovalue.setFlag(7L, getMboValue("problemcode").isNull());
        
        mbovalue = getMboValue("tsk_remedycode");
        mbovalue.setValueNull(11L);
        mbovalue.setFlag(7L, getMboValue("tsk_causecode").isNull());
    }

    
    
}
