/*
 * STEWORemote.java
 *
 * Created on September 7, 2005, 3:55 AM
 */

package ste.umhsite.app.workorder;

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
 	 *	umhsite Work Order Interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_05 $
 	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/09 07:12:38 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWORemote.java,v $
 	 *	@Revision History Revision 1.1  2005/09/09 07:12:38  henry
 	 *	@Revision History henry20050909:
 	 *	@Revision History STEWORemote.java for umhsite. Base development.
 	 *	@Revision History
 	 */    
    public abstract WOSetRemote getSimilarWorkOrders2()
        throws MXException, RemoteException;
    
}
