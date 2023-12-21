/*
 * STEWORemote.java
 *
 * Created on September 2, 2005, 3:55 AM
 */

package ste.wvi.app.workorder;

import java.rmi.RemoteException;
import psdi.util.MXException;
import psdi.mbo.*;
import psdi.app.workorder.*;
import java.rmi.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public interface STEWORemote extends WORemote
{
     	/*
 	 *	wvi Work Order Interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_05 $
 	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/06 08:27:12 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWORemote.java,v $
 	 *	@Revision History Revision 1.1  2005/09/06 08:27:12  henry
 	 *	@Revision History henry20050906:
 	 *	@Revision History STEWORemote.java for WVI. Base development.
 	 *	@Revision History
 	 */    
    public abstract WOSetRemote getSimilarWorkOrders2()
        throws MXException, RemoteException;
    
}