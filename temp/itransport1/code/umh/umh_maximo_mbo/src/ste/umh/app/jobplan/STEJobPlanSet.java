package ste.umh.app.jobplan;



import psdi.app.jobplan.*;
import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;
import ste.emas.app.jobplan.*;
import ste.tls.app.jobplan.*;
import ste.glide.app.jobplan.*;



public class STEJobPlanSet extends JobPlanSet implements JobPlanSetRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:42:53 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEJobPlanSet.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:42:53  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEJobPlanSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
    	
    	String siteID = getUserInfo().getSite();
    	
    	if(siteID.trim().equals("EMAS")){
    		return new ste.emas.app.jobplan.STEJobPlan(ms);
    	}
    	else if(siteID.trim().equals("TCS")){
    		return new ste.tcs.app.jobplan.STEJobPlan(ms);
    	}
    	else if(siteID.trim().equals("TLS")){
    		return new ste.tls.app.jobplan.STEJobPlan(ms);
    	}
    	else if(siteID.trim().equals("GLIDE")){
    		return new ste.glide.app.jobplan.STEJobPlan(ms);
    	}
    	
    	return new JobPlan(ms);
    	
    }

    

}