

package ste.tuncte.app.servicecontract;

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
 	 *	@Date Modified $Date: 2005/12/09 13:26:39 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEServiceContract.java,v $
 	 *	@Revision History Revision 1.3  2005/12/09 13:26:39  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/10/13 06:02:11  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/10/08 10:24:18  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add for tuncte servicecontract class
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