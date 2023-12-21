
package ste.umh.app.servicecontract;


import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;
import psdi.app.servicecontract.*;
import ste.emas.app.servicecontract.*;
import ste.tls.app.servicecontract.*;
import ste.glide.app.servicecontract.*;
import ste.tuncte.app.servicecontract.*;
import ste.tscan.app.servicecontract.*;
import ste.jeyes.app.servicecontract.*;
import ste.rcs.app.servicecontract.*;
import ste.tunfort.app.servicecontract.*;
import ste.das.app.servicecontract.*;
import ste.emasart.app.servicecontract.*;
import ste.itpt.app.servicecontract.*;
import ste.pgs.app.servicecontract.*;
import ste.umhsite.app.servicecontract.*;




public class STEServiceContractSet extends ServiceContractSet 
    implements ServiceContractSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2006/05/04 08:06:43 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEServiceContractSet.java,v $
 	 *	@Revision History Revision 1.4  2006/05/04 08:06:43  adji
 	 *	@Revision History adji20060504: modify TUNCTE to CTE Site
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/08 10:18:50  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Added codes to include Phase 2
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:54:47  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public STEServiceContractSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	String siteID = getUserInfo().getSite();
    	
    	if(siteID.trim().equals("EMAS")){    
    		return new ste.emas.app.servicecontract.STEServiceContract(ms);
    	}
    	else if(siteID.trim().equals("TLS")){    		
    		return new ste.tls.app.servicecontract.STEServiceContract(ms);
    	}
    	else if(siteID.trim().equals("GLIDE")){    	
    		return new ste.glide.app.servicecontract.STEServiceContract(ms);
    	}
    	else if(siteID.trim().equals("CTE")){    	
    		return new ste.tuncte.app.servicecontract.STEServiceContract(ms);
    	}
    	else if(siteID.trim().equals("TSCAN")){    		
    		return new ste.tscan.app.servicecontract.STEServiceContract(ms);
    	}
		else if(siteID.trim().equals("UMH")){    		
    		return new ste.umhsite.app.servicecontract.STEServiceContract(ms);
    	}
		else if(siteID.trim().equals("ITPT")){    		
    		return new ste.itpt.app.servicecontract.STEServiceContract(ms);
    	}
		else if(siteID.trim().equals("ITPT")){    		
    		return new ste.itpt.app.servicecontract.STEServiceContract(ms);
    	}
		else if(siteID.trim().equals("DAS")){    		
    		return new ste.das.app.servicecontract.STEServiceContract(ms);
    	}
    	else if(siteID.trim().equals("JEYES")){    		
    		return new ste.jeyes.app.servicecontract.STEServiceContract(ms);
    	}  
		else if(siteID.trim().equals("PGS")){    		
    		return new ste.pgs.app.servicecontract.STEServiceContract(ms);
    	}
		else if(siteID.trim().equals("EA")){    		
    		return new ste.emasart.app.servicecontract.STEServiceContract(ms);
    	} 
    	else if(siteID.trim().equals("RCS")){    		
    		return new ste.rcs.app.servicecontract.STEServiceContract(ms);
    	}    	
    	
    	else if(siteID.trim().equals("FCT")){    		
    		return new ste.tunfort.app.servicecontract.STEServiceContract(ms);
    	}  
    	
    	return new ste.emas.app.servicecontract.STEServiceContract(ms);
    	
    }
    
	public void initDataDictionary()
	{
		
		super.initDataDictionary();
//		MboSetInfo mbosetinfo = getMboSetInfo();
//		
//		MboValueInfo mbovalueinfo1 = mbosetinfo.getMboValueInfo("sc1");
//		mbovalueinfo1.setPersistent(false);
//		
//		mbovalueinfo1 = mbosetinfo.getMboValueInfo("sc2");
//		mbovalueinfo1.setPersistent(false);
//	
	}

    
    
    
}