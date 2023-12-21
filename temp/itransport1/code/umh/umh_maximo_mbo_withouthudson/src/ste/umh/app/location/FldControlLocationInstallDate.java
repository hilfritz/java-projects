
package ste.umh.app.location;



import ste.umh.app.location.*;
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



public class FldControlLocationInstallDate  extends MboValueAdapter
{


	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:46:17 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldControlLocationInstallDate.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public FldControlLocationInstallDate(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    public void validate()
        throws MXException, RemoteException
    {	
    	int tempInt = 0;
    	String checkString = "";
    	
    	checkString = getMboValue("CTLR_COMM_DT").getString();
    	
    	 if(checkString != null ){
    	 	Calendar thecalendar = Calendar.getInstance();
    	 	thecalendar.setTime(getMboValue("CTLR_COMM_DT").getDate());
    	 	thecalendar.add(thecalendar.YEAR, 1);
    	 	thecalendar.add(thecalendar.DATE, -1);
    	 	java.util.Date DLPDate = thecalendar.getTime();
    	 	getMboValue("CTLR_DLP_END_DT").setValue(DLPDate);
    	 	
    	 	
    	 }
    	 
		
        
    }


}