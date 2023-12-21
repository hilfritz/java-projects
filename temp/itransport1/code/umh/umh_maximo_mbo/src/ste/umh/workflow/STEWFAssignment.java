/*
 * STEWFAssignment.java
 *
 * Created on January 5, 2005, 2:00 PM
 */

package ste.umh.workflow;
import java.rmi.RemoteException;
import java.util.*;
import psdi.app.labor.LaborRemote;
import psdi.app.laborgroup.AssignmntPartySetRemote;
import psdi.app.signature.SiteUserSetRemote;
import psdi.mbo.*;
import psdi.security.UserInfo;
import psdi.server.MXServer;
import psdi.util.*;
import java.text.*;
import psdi.workflow.*;
import java.sql.*;

/**
 *
 * @author  henry
 */
public class STEWFAssignment extends psdi.workflow.WFAssignment implements STEWFAssignmentRemote 
{
    
     	/*
 	 *	
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 11:13:39 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWFAssignment.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 11:13:39  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEWFAssignment */

    public STEWFAssignment(MboSet mboset) 
        throws MXException, RemoteException
    {
        super(mboset);
    }
    
    public void activate() 
        throws RemoteException, MXException
    {
        super.activate();
    }
    
    public void escalate()
        throws MXException, RemoteException
    {
        super.escalate();
    }


}