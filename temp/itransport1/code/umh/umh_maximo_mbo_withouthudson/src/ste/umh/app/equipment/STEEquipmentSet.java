package ste.umh.app.equipment;


import psdi.app.equipment.*;
import java.rmi.RemoteException;
import java.util.Enumeration;
import java.util.Vector;
import psdi.app.inventory.*;
import psdi.app.location.LocationRemote;
import psdi.app.location.LocationSetRemote;
import psdi.mbo.*;
import psdi.security.UserInfo;
import psdi.util.*;
import ste.emas.app.equipment.*;
import ste.tls.app.equipment.*;
import ste.glide.app.equipment.*;
import ste.tuncte.app.equipment.*;
import ste.tscan.app.equipment.*;
import ste.jeyes.app.equipment.*;
import ste.rcs.app.equipment.*;
import ste.tunfort.app.equipment.*;


 
public class STEEquipmentSet extends EquipmentSet implements EquipmentSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/10/08 10:13:47 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STEEquipmentSet.java,v $
 	 *	@Revision History Revision 1.4  2005/10/08 10:13:47  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/09/26 06:33:38  florence
 	 *	@Revision History Florence : 26092005 : ste.umh.app.equipment classes committed for interface program
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:41:31  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEEquipmentSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	String siteID = getUserInfo().getSite();
    	
    	if(siteID.trim().equals("EMAS")){    		
    		return new ste.emas.app.equipment.STEEquipment(ms);
    	}
    	else if(siteID.trim().equals("TLS")){    		
    		return new ste.tls.app.equipment.STEEquipment(ms);
    	}
    	else if(siteID.trim().equals("GLIDE")){    		
    		return new ste.glide.app.equipment.STEEquipment(ms);
    	}
 		else if(siteID.trim().equals("CTE")){    		
    		return new ste.tuncte.app.equipment.STEEquipment(ms);
    	} 
    	
    	else if(siteID.trim().equals("TSCAN")){    		
    		return new ste.tscan.app.equipment.STEEquipment(ms);
    	} 
    	
    	else if(siteID.trim().equals("JEYES")){    		
    		return new ste.jeyes.app.equipment.STEEquipment(ms);
    	}     	
    	
    	else if(siteID.trim().equals("RCS")){    		
    		return new ste.rcs.app.equipment.STEEquipment(ms);
    	}
    	
    	else if(siteID.trim().equals("FCT")){    		
    		return new ste.tunfort.app.equipment.STEEquipment(ms);
    	}   	
    	return new Equipment(ms);
    	
    }
    
    	public void initDataDictionary()
	{
		
		super.initDataDictionary();
		MboSetInfo mbosetinfo = getMboSetInfo();
		
		MboValueInfo mbovalueinfo1 = mbosetinfo.getMboValueInfo("eq1");
		mbovalueinfo1.setPersistent(false);
		
		
		mbovalueinfo1 = mbosetinfo.getMboValueInfo("eq2");
		mbovalueinfo1.setPersistent(false);
				
		
		mbovalueinfo1 = mbosetinfo.getMboValueInfo("eq3");
		mbovalueinfo1.setPersistent(false);
		
		
		mbovalueinfo1 = mbosetinfo.getMboValueInfo("eq4");
		mbovalueinfo1.setPersistent(false);
		
		
		mbovalueinfo1 = mbosetinfo.getMboValueInfo("eq8");
		mbovalueinfo1.setPersistent(false);
		
		
	}


    

}