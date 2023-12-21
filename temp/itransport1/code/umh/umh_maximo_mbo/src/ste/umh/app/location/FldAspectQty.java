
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
import psdi.mbo.MboSet ;




public class FldAspectQty  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:46:17 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldAspectQty.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public FldAspectQty(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    
    
    
    public void validate()
        throws MXException, RemoteException
    {	
    	int tempInt = 0;
    	String checkString = "";
    	
    	checkString = getMboValue("COMPNT_QTY").getString();
    	
    	 if(checkString != null ){
    	 	checkString = getMboValue("unit").getString();
    	 	if(checkString != null){
    	 	tempInt = getMboValue("COMPNT_QTY").getInt();
    	 	tempInt = tempInt * getMboValue("unit").getInt();
    	 	}
    	 }
    	 
    	 getMboValue("total").setValue(tempInt);
		
        
    }

}