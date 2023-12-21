package ste.umh.app.labor;


import psdi.app.labor.*;
import java.rmi.RemoteException;
import java.util.Date;
import java.util.Vector;
import psdi.mbo.*;
import psdi.server.AppService;
import psdi.util.MXException;
import psdi.server.MXServer;
import psdi.mbo.Mbo;

import psdi.app.labor.Labor;
import psdi.app.labor.LaborRemote;
import psdi.mbo.LinkedMboRemote;
import psdi.mbo.MboSet;
import psdi.util.MXException;
import psdi.server.MXServer;

public class STELaborSet extends LaborSet implements LaborSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/10/13 04:32:05 $
 	 *	@Modify By $Author: florence $ 
 	 *	@Revision History $Log: STELaborSet.java,v $
 	 *	@Revision History Revision 1.3  2005/10/13 04:32:05  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:43:32  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STELaborSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);       
		//System.out.println("ste.umh.app.labor.STELaborSet");
    }
    
	protected Mbo getMboInstance(MboSet mboset)
        throws MXException, RemoteException
    {  		
    	return new STELabor(mboset);
 		
    }
    
 	public void save()
        throws MXException, RemoteException
    {
		//System.out.println("ste.umh.app.labor.STELabor:modify");                
        super.save();
    }


	
    	public void initDataDictionary()
	{
		
		super.initDataDictionary();
//		MboSetInfo mbosetinfo = getMboSetInfo();
//		
//		MboValueInfo mbovalueinfo1 = mbosetinfo.getMboValueInfo("la18");
//		mbovalueinfo1.setPersistent(false);
		
		
	}
   

}