// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 4/14/2005 6:25:48 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   STEJobPlan.java

package ste.tls.app.jobplan;

import java.rmi.RemoteException;
import psdi.app.jobplan.JobPlan;
import psdi.app.jobplan.JobPlanRemote;
import psdi.mbo.MboSet;
import psdi.util.MXException;

public class STEJobPlan extends JobPlan
    implements JobPlanRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2005/06/22 10:08:43 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEJobPlan.java,v $
 	 *	@Revision History Revision 1.6  2005/06/22 10:08:43  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEJobPlan(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
    }
}