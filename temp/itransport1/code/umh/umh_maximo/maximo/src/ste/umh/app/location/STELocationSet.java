package ste.umh.app.location;


import psdi.app.location.*;
import java.rmi.RemoteException;
import java.util.Vector;
import psdi.app.equipment.EquipmentRemote;
import psdi.app.equipment.EquipmentSetRemote;
import psdi.app.inventory.InventoryRemote;
import psdi.mbo.*;
import psdi.security.UserInfo;
import psdi.server.AppService;
import psdi.server.MXServer;
import psdi.util.MXException;
import ste.emas.app.location.*;
import ste.tls.app.location.*;
import ste.glide.app.location.*;
import ste.tuncte.app.location.*;
import ste.tscan.app.location.*;
import ste.jeyes.app.location.*;
import ste.rcs.app.location.*;
import ste.tunfort.app.location.*;
import ste.das.app.location.*;
import ste.emasart.app.location.*;
import ste.itpt.app.location.*;
import ste.pgs.app.location.*;
import ste.umhsite.app.location.*;



public class STELocationSet extends LocationSet  implements LocationSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/08 10:16:39 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STELocationSet.java,v $
 	 *	@Revision History Revision 1.4  2005/10/08 10:16:39  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/09/26 06:34:30  florence
 	 *	@Revision History Florence : 26092005 : ste.umh.app.location classes committed for interface program
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STELocationSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	String siteID = getUserInfo().getSite();
    	
    	if(siteID.trim().equals("EMAS")){    		
    		return new ste.emas.app.location.STELocation(ms);
    	}
    	else if(siteID.trim().equals("TLS")){    		
    		return new ste.tls.app.location.STELocation(ms);
    	}
    	else if(siteID.trim().equals("GLIDE")){    		
    		return new ste.glide.app.location.STELocation(ms);
    	}
    	else if(siteID.trim().equals("CTE")){     		
    		return new ste.tuncte.app.location.STELocation(ms);
    	}   
    	
   		else if(siteID.trim().equals("TSCAN")){  		
    		return new ste.tscan.app.location.STELocation(ms);
    	} 
		else if(siteID.trim().equals("UMH")){  		
    		return new ste.umhsite.app.location.STELocation(ms);
    	}
		else if(siteID.trim().equals("ITPT")){  		
    		return new ste.itpt.app.location.STELocation(ms);
    	}  
		
		else if(siteID.trim().equals("DAS")){  		
    		return new ste.das.app.location.STELocation(ms);
    	}
    	
		else if(siteID.trim().equals("JEYES")){ 		
    		return new ste.jeyes.app.location.STELocation(ms);
    	}
		else if(siteID.trim().equals("PGS")){ 		
    		return new ste.pgs.app.location.STELocation(ms);
    	}

		else if(siteID.trim().equals("EA")){ 		
    		return new ste.emasart.app.location.STELocation(ms);
    	}
    	
    	else if(siteID.trim().equals("RCS")){ 		
    		return new ste.rcs.app.location.STELocation(ms);
    	}  
    	
		else if(siteID.trim().equals("FCT")){   		
    		return new ste.tunfort.app.location.STELocation(ms);
    	}  	
    	
    	return new Location(ms);
    	
    }
    
    	public void initDataDictionary()
	{
		
		super.initDataDictionary();
		MboSetInfo mbosetinfo = getMboSetInfo();
		
		MboValueInfo mbovalueinfo1 = mbosetinfo.getMboValueInfo("lo1");
		mbovalueinfo1.setPersistent(false);
		
		mbovalueinfo1 = mbosetinfo.getMboValueInfo("lo2");
		mbovalueinfo1.setPersistent(false);
//		
//		
//		mbovalueinfo1 = mbosetinfo.getMboValueInfo("lo3");
//		mbovalueinfo1.setPersistent(false);
//		
//		
//		mbovalueinfo1 = mbosetinfo.getMboValueInfo("lo4");
//		mbovalueinfo1.setPersistent(false);
//		
//		
//		mbovalueinfo1 = mbosetinfo.getMboValueInfo("lo5");
//		mbovalueinfo1.setPersistent(false);
	}


    

}