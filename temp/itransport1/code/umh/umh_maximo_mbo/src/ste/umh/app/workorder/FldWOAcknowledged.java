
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




public class FldWOAcknowledged  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/11/29 07:04:38 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: FldWOAcknowledged.java,v $
 	 *	@Revision History Revision 1.1  2005/11/29 07:04:38  henry
 	 *	@Revision History adji20051129: added date validation messages
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/11/28 11:20:47  henry
 	 *	@Revision History adji20051128: added
 	 *	@Revision History Actual Response Time = Arrived on Site - Notify Date/ Time
 	 *	@Revision History Actual Down Time = Job Completed - Notify Date/ Time
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	

    public FldWOAcknowledged(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    
    public void validate()
        throws MXException, RemoteException
    {	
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
    	
    	
    	 
				
	
		

		
        
    }

}