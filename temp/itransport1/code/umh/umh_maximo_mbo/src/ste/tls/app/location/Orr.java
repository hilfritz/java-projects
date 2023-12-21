
package ste.tls.app.location;


import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.AppServiceRemote;
import psdi.server.MXServer;
import psdi.util.MXException;
import psdi.util.MXSystemException;
import psdi.util.*;
import psdi.mbo.MboValue;
import psdi.server.*;
import psdi.security.UserInfo;
import psdi.mbo.MboSet ;
import java.sql.*;
import java.util.Calendar;
import java.util.GregorianCalendar;




public class Orr  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2006/03/27 02:23:04 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldYStart.java,v $
 	 *	@Revision History Revision 1.1  2006/03/27 02:23:04  adji
 	 *	@Revision History adji20060327: update Y_Start field for Road Opening Restriction Application
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	

    public Orr(MboValue mbovalue)
        throws MXException,RemoteException
    {
        super(mbovalue);
    }
    
       
    public void action()
        throws MXException, RemoteException
    {	
		
        String orr = getMboValue("orr").getString();
		String irr = getMboValue("irr").getString();
		String orrirr = getMboValue("orrirr").getString();	
		
		getMboValue("irr").setValue("N");
		
		if(orr.equalsIgnoreCase("Y"))
			{
			    
				getMboValue("orr").setValue("Y");
				getMboValue("irr").setValue("N");
				getMboValue("orrirr").setValue("O");
				
			}
			if(irr.equalsIgnoreCase("N") && orr.equalsIgnoreCase("N"))
			getMboValue("orrirr").setValue("");
    }

}