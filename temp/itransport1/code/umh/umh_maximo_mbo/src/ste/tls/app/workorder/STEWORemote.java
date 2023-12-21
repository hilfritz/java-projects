/*
 * STEWORemote.java
 *
 * Created on December 8, 2004, 5:36 PM
 */

package ste.tls.app.workorder;

/**
 *
 * @author  henry
 */

import psdi.mbo.*;
import psdi.app.workorder.*;
import java.rmi.*;
import java.rmi.RemoteException;
import psdi.util.MXException;
/**
* Remote Interface to the WORKORDER object.
*/

public interface STEWORemote extends WORemote
{
    
     	/*
 	 *	TLS Work Order Interface 
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2005/06/22 09:56:34 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWORemote.java,v $
 	 *	@Revision History Revision 1.5  2005/06/22 09:56:34  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    

   public abstract WOSetRemote getSimilarWorkOrders2()
        throws MXException, RemoteException;
   
   public abstract boolean autoCreateTaskWOLoops(WORemote theremote, MboSetRemote mbosetremote)
        throws MXException, RemoteException;
   
   public abstract void deleteTaskWOLoops(WORemote thewo)
        throws MXException, RemoteException;
   
   public abstract void createCOP() 
        throws MXException, RemoteException;
}

