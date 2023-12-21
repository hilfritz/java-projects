

package ste.emas.app.servicecontract;

import java.rmi.RemoteException;
import psdi.app.servicecontract.*;
import psdi.mbo.MboSet;
import psdi.security.UserInfo;
import psdi.server.MXServer;
import psdi.util.MXAccessException;
import psdi.util.MXException;



/**
 *
 * @author  adji
 */
 
 
public class STEServiceContract extends ServiceContract
	implements ServiceContractRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/12/14 06:21:19 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEServiceContract.java,v $
 	 *	@Revision History Revision 1.4  2005/12/14 06:21:19  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:59:24  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */



    public STEServiceContract(MboSet mboset)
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
        }
    }

    protected void save()
        throws MXException, RemoteException
    {
        super.save();
    }

    boolean isModified;
}