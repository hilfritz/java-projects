// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 4/15/2005 3:44:13 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   FldVendor.java

package ste.tunfort.app.servicecontract;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;

public class FldVendor extends CrossOverDomain
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/10/13 06:15:15 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: FldVendor.java,v $
 	 *	@Revision History Revision 1.2  2005/10/13 06:15:15  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/10/08 10:25:43  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Added for tunfort servicecontract class
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:59:24  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public FldVendor(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
      
      	System.out.println("Required? : ste.tunfort.app.servicecontract.FldVendor");
      
        String s = mbovalue.getName();
        String s1 = "company=:" + s;
        if(onlyEnabled())
            s1 = s1 + " and disabled = :no";
        setRelationship("companies", s1);
        if(onlyEnabled())
            setListCriteria("disabled = :no");
        setErrorMessage("company", "InvalidCompany");
    }

    public boolean onlyEnabled()
    {
        return true;
    }

    protected String getContactName(String s, String s1)
        throws MXException, RemoteException
    {
        Mbo mbo = getMboValue().getMbo();
        MboSetRemote mbosetremote = mbo.getMboSet("serv_comp2");
        mbosetremote.setWhere("CONTACT_ID = '" + s1 + "'");
        mbosetremote.reset();
        MboRemote mboremote = mbosetremote.getMbo(0);
        return mboremote.getString("CONTACT");
    }

    public void validate()
        throws MXException, RemoteException
    {
    }
}