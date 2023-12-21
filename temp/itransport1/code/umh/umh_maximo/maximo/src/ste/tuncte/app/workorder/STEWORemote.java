/*
 * STEWORemote.java
 *
 * Created on August 31, 2005, 1:59 AM
 */

package ste.tuncte.app.workorder;

import java.rmi.RemoteException;
import psdi.util.MXException;

/**
 *
 * @author  henry
 */

import psdi.mbo.*;
import psdi.app.workorder.*;
import java.rmi.*;

/**
* Remote Interface to the WORKORDER object.
*/

public interface STEWORemote extends WORemote
{
     	/*
 	 *	EMAS Work Order Interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_05 $
 	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/02 03:39:06 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWORemote.java,v $
 	 *	@Revision History Revision 1.1  2005/09/02 03:39:06  henry
 	 *	@Revision History henry20050902:
 	 *	@Revision History STEWORemote.java for CTE. Base development.
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 09:41:42  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    public abstract WOSetRemote getSimilarWorkOrders2()
        throws MXException, RemoteException;
    
}
