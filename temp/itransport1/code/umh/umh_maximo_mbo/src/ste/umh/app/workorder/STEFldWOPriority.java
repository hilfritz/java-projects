/*
 * STEFldWOPriority.java
 *
 * Created on January 19, 2005, 12:20 PM
 */

package ste.umh.app.workorder;

import psdi.mbo.*;
import psdi.util.*;
import psdi.server.*;
import java.rmi.RemoteException;
import psdi.app.common.FldPriority;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldWOPriority extends psdi.app.workorder.FldWOPriority 
{

     	/*
 	 *	This class is called when the work priority on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:12:00 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOPriority.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:12:00  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEFldWOPriority */
    public STEFldWOPriority(MboValue mbovalue)
    {
        super(mbovalue);
//        try{
//            String SITEID = getMboValue("siteID").getString();
//            if (SITEID.equals("EMAS")){
//                //ste.emas.app.workorder.STEFldWOPriority(mbovalue);
//            }
//        }
//        catch (MXException e){
//            System.out.println("An MXException occured. What the hell happened? " + e);
//        }
//        catch (RemoteException e){
//            
//        }
        
    }
    
}
