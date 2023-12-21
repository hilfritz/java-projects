// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 4/15/2005 3:36:49 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   STEJobPlan.java

package ste.emas.app.jobplan;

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
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 09:55:42 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEJobPlan.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 09:55:42  adji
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