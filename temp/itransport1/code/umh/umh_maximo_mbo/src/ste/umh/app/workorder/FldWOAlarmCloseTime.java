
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




public class FldWOAlarmCloseTime  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2006/01/20 10:33:49 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: FldWOAlarmCloseTime.java,v $
 	 *	@Revision History Revision 1.1  2006/01/20 10:33:49  henry
 	 *	@Revision History adji20060120: ECR_TL_009
 	 *	@Revision History
 	 *	@Revision History
	 *
	 */

	

    public FldWOAlarmCloseTime(MboValue mbovalue)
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
    	String sFaultDate="",sAlarmCloseDate="";
    	sFaultDate = getMboValue("fault_detect_dt").getString();
    	sAlarmCloseDate = getMboValue("alarm_close_time").getString();
    	
    	if(sFaultDate!="" && sFaultDate.length()>1){
    		
    		if(sAlarmCloseDate!="" && sAlarmCloseDate.length()>1){
    			if(getMboValue("fault_detect_dt").getDate().after(getMboValue("alarm_close_time").getDate())){
					throw new MXApplicationException("ste_custom", "AlarmCloseOnFaultDetectedOnEarly");
    			}
    		} 
    		
    	}
    	
    	 
				
	
		

		
        
    }

}