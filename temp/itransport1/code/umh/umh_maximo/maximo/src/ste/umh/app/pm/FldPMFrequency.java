
package ste.umh.app.pm;



import ste.umh.app.pm.*;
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
import psdi.mbo.MboSet;
import java.util.Calendar;



public class FldPMFrequency  extends MboValueAdapter
{


	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:32 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldPMFrequency.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:52:32  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldPMFrequency(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    public void validate()
        throws MXException, RemoteException
    {	
//    	int tempInt = 0;
//    	String checkString = "";
//    	String sSiteID = getMboValue("siteid").getString();
//    	
//    	if(sSiteID.equalsIgnoreCase("TLS")){
//    		    		
//	    	 	getMboValue("nextDate").setValue("",11L);
//	    	 	getMboValue("lastCompDate").setValue("",11L);
//	    	 	getMboValue("actnextdue_dt").setValue("",11L);
//	    	 	
//    	}
//    	else{
//    		
//	    	checkString = getMboValue("frequency").getString();
//	    	if(checkString == null)
//	  	  	throw new MXApplicationException("ste_custom", "missingFrequency");
//	    	
//	    	checkString = getMboValue("frequnit").getString();
//	    	if(checkString == null)
//	  	  	throw new MXApplicationException("ste_custom", "missingFrequencyUnit");
//	    	
//	    	
//	    	checkString = getMboValue("firstdate").getString();
//	    	
//	    	 if(checkString != null ){
//	    	 	
//	    	 	Calendar thecalendar = Calendar.getInstance();
//	    	 	
//	    		checkString = getMboValue("frequnit").getString();
//	    		
//	    	 	java.util.Date lastCompDate = getMboValue("firstdate").getDate();
//		    	thecalendar.setTime(lastCompDate);
//				if(checkString.equalsIgnoreCase("DAYS")){
//					//Days Case					
//		    	 	tempInt = getMboValue("frequency").getInt();
//		    	 	thecalendar.add(thecalendar.DATE, tempInt);
//				}else if(checkString.equalsIgnoreCase("WEEKS")){
//					//Week Case
//		    	 	tempInt = getMboValue("frequency").getInt() * 7;
//		    	 	thecalendar.add(thecalendar.DATE, tempInt);
//				}
//				else if(checkString.equalsIgnoreCase("MONTHS")){
//					//Months Case
//		    	 	tempInt = getMboValue("frequency").getInt();
//		    	 	thecalendar.add(thecalendar.MONTH, tempInt);
//				}
//				else{
//					//Year Case
//		    	 	tempInt = getMboValue("frequency").getInt();
//		    	 	thecalendar.add(thecalendar.YEAR, tempInt);
//				}
//				
//				
//				java.util.Date nextDate = thecalendar.getTime();
//				java.util.Date actnextdue_dt = null;
//	    	 	
//	    	 	String sLeadtimeactive = getMboValue("is_leadtime").getString();
//		 		int leadtimeInt = getMboValue("leadtime").getInt();
//				//
//				//	Lead Time Case
//				//
//				
//			    if(leadtimeInt < 0){
//			    	leadtimeInt = 0;
//			    }
//			    leadtimeInt = -1 * leadtimeInt;	
//			    			
//				if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("Y")){							
//		    	 	thecalendar.setTime(nextDate);
//		    	 	thecalendar.add(thecalendar.DATE, leadtimeInt);
//		    	 	actnextdue_dt = thecalendar.getTime();
//				}else if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("N")){
//					actnextdue_dt = nextDate;
//				}
//				
//				
//				//
//				//	End of Lead Time Case
//				//
//				
//				
//				// set the computed value to the field
//				
//				
//	    	 	getMboValue("nextDate").setValue(nextDate,11L);
//	    	 	getMboValue("lastCompDate").setValue(lastCompDate,11L);
//	    	 	getMboValue("actnextdue_dt").setValue(actnextdue_dt,11L);
//	    	 	
//	    	 	
//	    	 	
//	    	 	
//	    	 }
//	    	 else{
//	    	 	
//	    	 	getMboValue("nextDate").setValue("",11L);
//	    	 	getMboValue("lastCompDate").setValue("",11L);
//	    	 	getMboValue("actnextdue_dt").setValue("",11L);
//	    	 }
//    	 
//    	}
//		
        
    }


}