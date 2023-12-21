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
import ste.das.app.equipment.*;
import ste.emasart.app.equipment.*;
import ste.itpt.app.equipment.*;
import ste.pgs.app.equipment.*;
import ste.umhsite.app.equipment.*;


 
public class EquipmentSet extends psdi.app.equipment.EquipmentSet implements EquipmentSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/10/08 10:15:28 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: EquipmentSet.java,v $
 	 *	@Revision History Revision 1.1  2005/10/08 10:15:28  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:41:31  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public EquipmentSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	String siteID = getUserInfo().getSite();
    	
    	System.out.println("siteID (Equipment Set) = " + siteID);
    	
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
		else if(siteID.trim().equals("UMH")){    		
    		return new ste.umhsite.app.equipment.STEEquipment(ms);
    	}  
		else if(siteID.trim().equals("ITPT")){    		
    		return new ste.itpt.app.equipment.STEEquipment(ms);
    	} 
		else if(siteID.trim().equals("DAS")){    		
    		return new ste.das.app.equipment.STEEquipment(ms);
    	}
     	else if(siteID.trim().equals("JEYES")){    		
    		return new ste.jeyes.app.equipment.STEEquipment(ms);
    	}   
		else if(siteID.trim().equals("PGS")){    		
    		return new ste.pgs.app.equipment.STEEquipment(ms);
    	}
		else if(siteID.trim().equals("EA")){    		
    		return new ste.emasart.app.equipment.STEEquipment(ms);
    	}
    	else if(siteID.trim().equals("RCS")){    		
    		return new ste.rcs.app.equipment.STEEquipment(ms);
    	} 
    	else if(siteID.trim().equals("FCT")){    		
    		return new ste.tunfort.app.equipment.STEEquipment(ms);
    	}     	
    	  	
    	return new psdi.app.equipment.Equipment(ms);
    	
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