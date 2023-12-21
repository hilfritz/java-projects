

package ste.tls.app.failure;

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
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.8 $
 	 *	@Date Modified $Date: 2005/07/18 07:11:44 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEFailureList.java,v $
 	 *	@Revision History Revision 1.8  2005/07/18 07:11:44  adji
 	 *	@Revision History adji20050718: additional requirement to copy the failurecode value to FC_TO_ITPT fields when user saves failure class,problem code,cause code or remedy code
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/06/22 10:08:14  adji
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