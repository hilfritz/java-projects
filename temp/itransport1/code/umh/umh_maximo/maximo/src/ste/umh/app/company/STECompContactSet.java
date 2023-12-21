package ste.umh.app.company;


import psdi.app.company.*;
import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;
import ste.umh.app.company.*;


public class STECompContactSet extends CompContactSet implements CompContactSetRemote
{


	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/13 04:30:20 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STECompContactSet.java,v $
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


    public STECompContactSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
        System.out.println("ste.umh.app.company.STECompContactSet");
      
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	
    	return new STECompContact(ms);
    	
    }
    
    
    
    	public void initDataDictionary()
	{
		
		super.initDataDictionary();
//		MboSetInfo mbosetinfo = getMboSetInfo();
//		
//		MboValueInfo mbovalueinfo1 = mbosetinfo.getMboValueInfo("cnt1");
//		mbovalueinfo1.setPersistent(false);
		
	}

    

}