// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 4/15/2005 3:37:14 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   STELabor.java

package ste.umh.app.labor;

import java.rmi.RemoteException;
import psdi.app.labor.Labor;
import psdi.app.labor.LaborRemote;
import psdi.mbo.LinkedMboRemote;
import psdi.mbo.MboSet;
import psdi.util.MXException;
import psdi.server.MXServer;

public class STELabor extends Labor
    implements LaborRemote, LinkedMboRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/10/13 04:32:05 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STELabor.java,v $
 	 *	@Revision History Revision 1.1  2005/10/13 04:32:05  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:57:03  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STELabor(MboSet mboset)
        throws MXException, RemoteException
    {
		
        super(mboset);
		isModified=false;
    }
    
    public void modify() throws MXException, RemoteException
    {
    	
		//System.out.println("ste.umh.app.labor.STELabor:modify");
    	
        if(!isModified)		
        {
            isModified = true;
            setValue("MODIFIED_DT", MXServer.getMXServer().getDate(), 2L);
            setValue("MODIFIED_BY", getUserInfo().getUserName(), 2L);
            setValue("SITEID", getUserInfo().getSite(), 2L);
        }
    }
    
    boolean isModified;
    
}