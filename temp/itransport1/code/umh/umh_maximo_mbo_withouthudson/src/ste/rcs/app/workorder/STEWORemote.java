/*
 * STEWORemote.java
 *
 * Created on September 6, 2005, 9:18 AM
 */

package ste.rcs.app.workorder;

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
 	 *	RCS Work Order Interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_09 $
 	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/07 04:00:55 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWORemote.java,v $
 	 *	@Revision History Revision 1.1  2005/09/07 04:00:55  henry
 	 *	@Revision History henry20050907:
 	 *	@Revision History STEWORemote.java for RCS. Base development.
 	 *	@Revision History
 	 */    
    public abstract WOSetRemote getSimilarWorkOrders2()
        throws MXException, RemoteException;
    
}