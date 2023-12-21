/*
 * STEWOSetRemote.java
 *
 * Created on February 1, 2005, 5:30 PM
 */

package ste.umh.app.workorder;
import psdi.mbo.*;
import psdi.app.workorder.*;
import java.rmi.*;
import psdi.util.MXException;
/**
 *
 * @author  Henry Ongkojoyo
 */
public interface STEWOSetRemote extends WOSetRemote 
{

     	/*
 	 *	UMH Work Order Set Interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:12:00 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWOSetRemote.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:12:00  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public abstract ste.tls.app.workorder.STEWORemote addfromInterface(long l, String wo9)
        throws MXException, RemoteException;

}
