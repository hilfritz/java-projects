
package ste.umh.app.company;



import psdi.mbo.*;
import psdi.util.MXException;




public class FldCompany extends CrossOverDomain
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/13 04:30:20 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: FldCompany.java,v $
 	 *	@Revision History Revision 1.4  2005/10/13 04:30:20  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/08 10:10:52  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:31:22  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldCompany(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
       
       	System.out.println("Required? : ste.umh.app.company.FldCompany");
       	
        String s = mbovalue.getName();
        String s1 = "company=:" + s;
        if(onlyEnabled())
            s1 = s1 + " and disabled = :no";
        setRelationship("companies", s1);
        if(onlyEnabled())
            setListCriteria("disabled = :no");
        setErrorMessage("ste_custom", "InvalidCompany");
    }

    public boolean onlyEnabled()
    {
        return true;
    }
}