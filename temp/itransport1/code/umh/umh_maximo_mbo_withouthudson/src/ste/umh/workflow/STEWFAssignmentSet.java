/*
 * STEWFAssignmentSet.java
 *
 * Created on January 5, 2005, 1:55 PM
 */

package ste.umh.workflow;

import psdi.mbo.*;
import psdi.app.workorder.*;
import psdi.util.*;
import java.rmi.*;
import psdi.server.*;

/**
 *
 * @author  henry
 */
public class STEWFAssignmentSet extends psdi.workflow.WFAssignmentSet implements psdi.workflow.WFAssignmentSetRemote 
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
 	 *	@Revision History $Log: STEWFAssignmentSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 11:13:39  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEWFAssignmentSet */
    public STEWFAssignmentSet(MboServerInterface mboserverinterface) throws MXException, RemoteException
    {
            super(mboserverinterface);
    }
    
    protected Mbo getMboInstance(MboSet mboset) throws MXException, RemoteException
    {
        return new STEWFAssignment(mboset);
    }

    
}
