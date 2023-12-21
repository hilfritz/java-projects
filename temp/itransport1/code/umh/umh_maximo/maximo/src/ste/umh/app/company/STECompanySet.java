package ste.umh.app.company;


import psdi.app.company.*;
import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXApplicationException;
import psdi.util.MXException;
import ste.emas.app.company.*;
import ste.emasart.app.company.*;


public class STECompanySet extends CompanySet implements CompanySetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/13 04:30:20 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STECompanySet.java,v $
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


    public STECompanySet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
       	System.out.println("ste.umh.app.company.STECompanySet");
       
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	//String siteID = getUserInfo().getSite();
    	
//    	if(siteID.trim().equals("EMAS")){    		
//    		return new ste.emas.app.company.STECompany(ms);
//			System.out.println("ste.umh.app.company.STECompanySet:getMboInstance");
//    	}
//
//		if(siteID.trim().equals("EA")){    		
//    		return new ste.emasart.app.company.STECompany(ms);
//			System.out.println("ste.umh.app.company.STECompanySet:getMboInstance");
//    	}
//    	
    	
    	System.out.println("ste.umh.app.company.STECompanySet:getMboInstance");
		return new ste.emas.app.company.STECompany(ms);
		
    	
    }

    

}