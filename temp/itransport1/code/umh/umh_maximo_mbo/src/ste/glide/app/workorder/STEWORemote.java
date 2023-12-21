/*
 * STEWORemote.java
 *
 * Created on January 31, 2005, 10:10 AM
 */

package ste.glide.app.workorder;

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
 	 *	GLIDE Work Order Interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 09:49:35 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWORemote.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 09:49:35  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */ 
    
    public abstract WOSetRemote getSimilarWorkOrders2()
        throws MXException, RemoteException;
}

