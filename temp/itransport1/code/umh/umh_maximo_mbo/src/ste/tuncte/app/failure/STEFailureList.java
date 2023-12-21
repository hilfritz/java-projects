

package ste.tuncte.app.failure;

import java.rmi.RemoteException;
import psdi.app.failure.FailureList;
import psdi.app.failure.FailureListRemote;
import psdi.mbo.HierarchicalMboRemote;
import psdi.mbo.MboSet;
import psdi.security.UserInfo;
import psdi.server.MXServer;
import psdi.util.MXException;

public class STEFailureList extends FailureList
    implements FailureListRemote, HierarchicalMboRemote
{
	
	/*
	 *	Author : Florence	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/10/08 10:23:42 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STEFailureList.java,v $
 	 *	@Revision History Revision 1.1  2005/10/08 10:23:42  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add for tuncte failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/07/18 07:09:42  adji
 	 *	@Revision History adji20050718: additional requirement to copy the failurecode value to FC_TO_ITPT fields when user saves failure class,problem code,cause code or remedy code
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:43:53  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public STEFailureList(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
        isModified = false;
    }

    public void modify()
        throws MXException, RemoteException
    {
    	
        if(!isModified)
        {
            isModified = true;
             
            setValue("MODIFIED_DT", MXServer.getMXServer().getDate(), 2L);
           	setValue("MODIFIED_BY", getUserInfo().getUserName(), 2L);
            setValue("SITEID", getUserInfo().getSite(), 2L);
          	
        }
    	
    }
    
    
    public void save()
        throws MXException, RemoteException
    {
    	setValue("fc_to_itpt",getString("failurecode"));
        super.save();
    }

    boolean isModified;
   
}