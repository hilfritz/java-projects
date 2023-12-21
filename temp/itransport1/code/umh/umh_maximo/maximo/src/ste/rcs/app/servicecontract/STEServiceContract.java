

package ste.rcs.app.servicecontract;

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
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/12/09 13:28:11 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEServiceContract.java,v $
 	 *	@Revision History Revision 1.3  2005/12/09 13:28:11  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/10/13 06:13:10  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/10/08 10:21:56  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add for rcs servicecontract class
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
        System.out.println("ste.rcs.app.servicecontract.STEServiceContract");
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