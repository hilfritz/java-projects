

package ste.tls.app.equipment;

/**
 *
 * @author  adji
 */

import java.rmi.RemoteException;
import psdi.app.equipment.Equipment;
import psdi.app.equipment.EquipmentRemote;
import psdi.mbo.*;
import psdi.util.MXException;
import psdi.util.MXAccessException;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import java.text.*;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.*;
import psdi.app.location.Location;

public class STEEquipment extends Equipment
    implements EquipmentRemote, HierarchicalMboRemote, LinkedMboRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.9 $
 	 *	@Date Modified $Date: 2009/03/19 09:08:52 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEEquipment.java,v $
 	 *	@Revision History Revision 1.9  2009/03/19 09:08:52  thauhuang
 	 *	@Revision History athau20090319 : modified the save TLS PED equipment to correct location
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2009/02/25 05:28:10  thauhuang
 	 *	@Revision History athau20090225 : PRID 015/02/2009 : remove check app name TSTPB and get the app name to string
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2009/02/10 03:32:15  thauhuang
 	 *	@Revision History athau20090209 : change eqnum format to <location id>_PED_<PB No>
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2009/02/02 07:18:20  thauhuang
 	 *	@Revision History athau20090202 :  CRF No : 013/10/2008 : Add TLS Push Button equipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/22 10:06:12  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	private String app_indicator="";
//	private String loc_indicator="";

    public STEEquipment(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
        
        if (mboset.getApp() != null)
        {        	
            app_indicator = mboset.getApp();
           
        }
    }
    
    
    public void add()
        throws MXException, RemoteException
    {	
    	super.add();
        
        
        Location loc = (Location)getOwner();
        String location = loc.getString("LOCATION");
//        loc_indicator = loc.getString("LOCATION");
    	//MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
    	System.out.println("TLSPB : Location : " + location);
    	
    	if(app_indicator.equalsIgnoreCase("TSTPB")){
//    		System.out.println("TLSPB : App is : " + ms.getApp());
    		System.out.println("TLSPB : loc.getString : " + loc.getString("LOCATION"));
    		System.out.println("TLSPB : Location : " + location);
    		
    		setValue("location",location,11l);
    		setValue("eqpt_typ","PUSHBUTTON",11l);
			setValue("EML_NTFY_SYSADM","N",11l);
			setValue("EML_NTFY_USER","N",11l);
			setValue("DESCRIPTION","Push Button",11l);
			setValue("REPT_REQUIRED","N",11l);
			setValue("LOOP_TYP","S",11l);
			setValue("MON_LVL","N",11l);
			setValue("EQ17",location,11l);
    		//System.out.println("TLSPB : App is : " + ms.getApp() + " : Set value done.");
			
			
    	}
    	super.add();
    }


    
    public void save()
        throws MXException, RemoteException
    {
       	
        MXServer mxServer =  MXServer.getMXServer();
    	String maximoDirectory = mxServer.getConfig().getProperty("mxe.home");
       	
        
        super.save();
        //System.out.println("FAILURECODE : '" + getString("FAILURECODE")+"'");
        
        if(getString("FAILURECODE").equalsIgnoreCase("LOOP")){
        	try{

				Runtime ste_run = Runtime.getRuntime();
				Process ste_process;
		        
		        
				ste_process = ste_run.exec("java  ste.umh.app.cronjob.detectorLoopLocationMonitor    " + maximoDirectory + "  " + getString("location") + "  " + getString("siteid") + "  " + getString("orgid"));
	       		
	       		System.out.println("java  ste.umh.app.cronjob.detectorLoopLocationMonitor    " + maximoDirectory + "  " + getString("location") + "  " + getString("siteid") + "  " + getString("orgid"));
	       		
	    	}
			catch(Exception e){
				
				System.out.println(e.toString());
				
			}
        }
   		
   		
   		
			
		super.save();      			
        
    }
    
    public void modify()
        throws MXException, RemoteException
    {			
    	super.modify();
    	if( toBeAdded()){
    		if(app_indicator.equalsIgnoreCase("TSTPB")){   		
				java.text.NumberFormat nf = java.text.NumberFormat.getInstance();
				nf.setMinimumIntegerDigits(2);
				
				String eq21 = "";
				String eq17 = "";
				eq21 =  getString("EQ21");
				eq17 =  getString("EQ17");
				setValue("location",eq17,11l);
				
				if(eq21 !=null && !eq21.equalsIgnoreCase("")){
					System.out.println("Saving TST PB location (EQ17) : " + getString("EQ17"));
					
//    				Location loc = (Location)getOwner();
					setValue("EQNUM",getString("LOCATION")+"_PED_"+ nf.format( Integer.parseInt(eq21) ),11l);
					setValue("EQ21",nf.format( Integer.parseInt(eq21) ));
				}				
				
				//System.out.println("Saved TST PB : " + getString("EQ21"));
    		}
    	}
    	
    	super.modify();
    }

}