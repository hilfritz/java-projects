package ste.umh.app.location;

import ste.umh.app.location.*;
import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.AppServiceRemote;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.mbo.MboValue;
import java.rmi.RemoteException;
import psdi.server.*;
import psdi.security.UserInfo;
import psdi.mbo.MboSet;
import java.util.Calendar;

public class FldIRSControlLocationInstallDate extends MboValueAdapter
{
	public FldIRSControlLocationInstallDate(MboValue mbovalue)
    	throws MXException
	{
	    super(mbovalue);
	}
	
	
	public void validate()
	    throws MXException, RemoteException
	{	
		int tempInt = 0;
		String checkString = "";
		
		checkString = getMboValue("IRS_COMM_DT").getString();
		
		 if(checkString != null ){
		 	Calendar thecalendar = Calendar.getInstance();
		 	thecalendar.setTime(getMboValue("IRS_COMM_DT").getDate());
		 	thecalendar.add(thecalendar.YEAR, 1);
		 	thecalendar.add(thecalendar.DATE, -1);
		 	java.util.Date DLPDate = thecalendar.getTime();
		 	getMboValue("IRS_DLP_END_DT").setValue(DLPDate);
		 }
	}
}
