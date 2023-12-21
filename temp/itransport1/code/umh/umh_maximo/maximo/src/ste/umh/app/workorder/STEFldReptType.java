/*
 * FldReptType.java
 *
 * Created on May 9, 2005, 9:55 AM
 */

package ste.umh.app.workorder;

import psdi.mbo.*;
import psdi.util.MXException;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldReptType extends MAXTableDomain
{
    
     	/*
 	 *	This class is called when the reporting party on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:11:59 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldReptType.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of FldReptType */
    public STEFldReptType(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
        String s = getMboValue().getAttributeName();
        setRelationship("DYNA_LIST", "list_name like 'ReportingParty' and disabled like 'N' and name =:" + s);
        setErrorMessage("steworkorder", "STE_ReptTypeInvalid");
    }
    
}
