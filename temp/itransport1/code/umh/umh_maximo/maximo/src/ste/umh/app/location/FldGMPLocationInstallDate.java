package ste.umh.app.location;

import java.rmi.RemoteException;
import java.util.Calendar;
import psdi.mbo.MboValueAdapter;
import psdi.mbo.MboValue;
import psdi.util.MXException;
import psdi.util.MXSystemException;

public class FldGMPLocationInstallDate extends MboValueAdapter 
{
	public FldGMPLocationInstallDate(MboValue mbovalue)
    	throws MXException
	{
	    super(mbovalue);
	}
	
	public void validate()
	    throws MXException, RemoteException
	{
	    boolean flag = false;
	    String s = "";
	    s = getMboValue("GMP_INSTL_DT").getString();
	    if(s != null)
	    {
	        Calendar calendar = Calendar.getInstance();
	        calendar.setTime(getMboValue("GMP_INSTL_DT").getDate());
	        calendar.add(Calendar.YEAR, 1);
	        calendar.add(Calendar.DAY_OF_MONTH, -1);
	        java.util.Date date = calendar.getTime();
	        getMboValue("GMP_DLP_END_DT").setValue(date);
	    }
	}
}
