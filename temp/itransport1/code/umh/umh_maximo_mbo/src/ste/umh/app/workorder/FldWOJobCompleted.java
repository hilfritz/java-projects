
package ste.umh.app.workorder;


import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.AppServiceRemote;
import psdi.server.MXServer;
import psdi.util.MXException;
import psdi.util.MXSystemException;
import psdi.util.*;
import psdi.mbo.MboValue;
import java.rmi.RemoteException;
import psdi.server.*;
import psdi.security.UserInfo;
import psdi.mbo.MboSet ;




public class FldWOJobCompleted  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2006/01/20 10:33:21 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: FldWOJobCompleted.java,v $
 	 *	@Revision History Revision 1.5  2006/01/20 10:33:21  henry
 	 *	@Revision History adji20060120: phase 2 loops requirement for loops reinstatement date to job completed date
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/09 08:23:37  henry
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/12/02 10:30:43  henry
 	 *	@Revision History adji20051202: updating changes on connection properties
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/11/29 07:04:19  henry
 	 *	@Revision History adji20051129: added date validation messages
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/11/28 11:20:46  henry
 	 *	@Revision History adji20051128: added
 	 *	@Revision History Actual Response Time = Arrived on Site - Notify Date/ Time
 	 *	@Revision History Actual Down Time = Job Completed - Notify Date/ Time
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	

    public FldWOJobCompleted(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    
    public void validate()
        throws MXException, RemoteException
    {	
    	String origin_wo = getMboValue("ORIGIN_WO").getString();
    	
    	
    	
    	if(getMboValue("SITEID").getString().equalsIgnoreCase("TLS") && origin_wo!="" && origin_wo.length()>1){
    	
    		
    	}    	
    	else {
	    	/*
	    	 *	Date Validation
	    	 */
	    	String sNotifyDate="",sAckDate="",sArrivedOnSiteDate="",sJobCompletedDate="";
	    	sNotifyDate = getMboValue("notify_dt").getString();
	    	sAckDate = getMboValue("man_ack_tm").getString();
	    	sArrivedOnSiteDate = getMboValue("man_inprg_tm").getString();
	    	sJobCompletedDate = getMboValue("man_jobdone_tm").getString();
	    	
	    	if(sNotifyDate!="" && sNotifyDate.length()>1){
	    		if(sAckDate!="" && sAckDate.length()>1){
	    			if(getMboValue("notify_dt").getDate().after(getMboValue("man_ack_tm").getDate())){
						throw new MXApplicationException("ste_custom", "NotifyDateAfterAcknowledged");
	    			}
	    		} 
	    		if(sArrivedOnSiteDate!="" && sArrivedOnSiteDate.length()>1){
	    			if(getMboValue("notify_dt").getDate().after(getMboValue("man_inprg_tm").getDate())){
						throw new MXApplicationException("ste_custom", "NotifyDateAfterArrivedOnSite");
	    			}
	    		
	    		}
	    		if(sJobCompletedDate!="" && sJobCompletedDate.length()>1){
	    			if(getMboValue("notify_dt").getDate().after(getMboValue("man_jobdone_tm").getDate())){
						throw new MXApplicationException("ste_custom", "NotifyDateAfterJobCompleted");
	    			}
	    		
	    		}
	    	}
	    	
	    	if(sAckDate!="" && sAckDate.length()>1){    	
	    		if(sArrivedOnSiteDate!="" && sArrivedOnSiteDate.length()>1){
	    			if(getMboValue("man_ack_tm").getDate().after(getMboValue("man_inprg_tm").getDate())){
						throw new MXApplicationException("ste_custom", "AcknowledgedDateAfterArrivedOnSite");
	    			}
	    		
	    		}
	    		if(sJobCompletedDate!="" && sJobCompletedDate.length()>1){
	    			if(getMboValue("man_ack_tm").getDate().after(getMboValue("man_jobdone_tm").getDate())){
						throw new MXApplicationException("ste_custom", "AcknowledgedDateAfterJobCompleted");
	    			}
	    		
	    		}
	    		if(sNotifyDate!="" && sNotifyDate.length()>1){
	    			if(getMboValue("man_ack_tm").getDate().before(getMboValue("notify_dt").getDate())){
						throw new MXApplicationException("ste_custom", "AcknowledgedDateBeforeNotifyDate");
	    			}
	    		
	    		}
	    	}
	    	
	    	
	    	if(sArrivedOnSiteDate!="" && sArrivedOnSiteDate.length()>1){ 
	    		if(sJobCompletedDate!="" && sJobCompletedDate.length()>1){
	    			if(getMboValue("man_inprg_tm").getDate().after(getMboValue("man_jobdone_tm").getDate())){
						throw new MXApplicationException("ste_custom", "ArrivedOnSiteDateAfterJobCompleted");
	    			}
	    		}
	    		 		
	    		if(sNotifyDate!="" && sNotifyDate.length()>1){
	    			if(getMboValue("man_inprg_tm").getDate().before(getMboValue("notify_dt").getDate())){
						throw new MXApplicationException("ste_custom", "ArrivedOnSiteDateBeforeNotifyDate");
	    			}
	    		
	    		}
	    		if(sAckDate!="" && sAckDate.length()>1){
	    			if(getMboValue("man_inprg_tm").getDate().before(getMboValue("man_ack_tm").getDate())){
						throw new MXApplicationException("ste_custom", "ArrivedOnSiteDateBeforeAcknowledged");
	    			}
	    		} 
	    	}
	    	
	    	
	    	if(sJobCompletedDate!="" && sJobCompletedDate.length()>1){     		
	    		if(sNotifyDate!="" && sNotifyDate.length()>1){
	    			if(getMboValue("man_jobdone_tm").getDate().before(getMboValue("notify_dt").getDate())){
						throw new MXApplicationException("ste_custom", "JobCompletedDateBeforeNotifyDate");
	    			}
	    		
	    		}
	    		if(sAckDate!="" && sAckDate.length()>1){
	    			if(getMboValue("man_jobdone_tm").getDate().before(getMboValue("man_ack_tm").getDate())){
						throw new MXApplicationException("ste_custom", "JobCompletedDateBeforeAcknowledged");
	    			}
	    		} 
	    		if(sArrivedOnSiteDate!="" && sArrivedOnSiteDate.length()>1){
	    			if(getMboValue("man_jobdone_tm").getDate().before(getMboValue("man_inprg_tm").getDate())){
						throw new MXApplicationException("ste_custom", "JobCompletedDateBeforeArrivedOnSite");
	    			}
	    		
	    		}
	    	}
				
//		String sSiteID = getMboValue("SITEID").getString();
//		
//		if(sSiteID.equalsIgnoreCase("TLS")){
//			
////			System.out.println("TLS Site");
//			
//			if(getMboValue("wojp1").getString().equalsIgnoreCase("TSTWO") || getMboValue("wojp1").getString().equalsIgnoreCase("TSTWOCON"))
//			{
				/*
				 *	perform calculation for 
				 *	Actual Down Time = Job Completed - Notify Date/ Time  
				 */
				 
//				java.util.Date man_jobdone_tm = getMboValue("man_jobdone_tm").getDate();
//				java.util.Date notify_dt = getMboValue("notify_dt").getDate();
//                long totalhours = man_jobdone_tm.getTime() - notify_dt.getTime();
//                double down_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
//				 
//				getMboValue("down_dur").setValue(down_dur);
//				
				
				      
//			}
////			System.out.println("wojp1 = " + getMboValue("wojp1").getString());
//		}
//		
//		

    	}
		
        
    }

}