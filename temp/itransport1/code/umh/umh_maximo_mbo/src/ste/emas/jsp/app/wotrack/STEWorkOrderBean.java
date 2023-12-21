/*
 * STEWorkOrderBean.java
 *
 * Created on January 6, 2005, 10:01 AM
 */

package ste.emas.jsp.app.wotrack;

import java.rmi.RemoteException;
import psdi.app.workorder.*;
import psdi.jsp.beans.MboSetBean;
import psdi.jsp.beans.WFMboSetBean;
import psdi.mbo.MboSetRemote;
import psdi.util.MXException;
import javax.servlet.jsp.PageContext;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import psdi.util.MXApplicationException;
import psdi.jsp.common.ResultSetBean;
import psdi.jsp.util.*;
import psdi.mbo.*;
import java.text.*;

import psdi.server.MXServer;
import psdi.security.*;
import oracle.jdbc.driver.*;
import java.sql.*;
import psdi.app.location.*;
import psdi.app.labor.*;
import java.util.*;

/**
 *
 * @author  henry
 */
public class STEWorkOrderBean extends psdi.jsp.app.wotrack.WorkOrderBean
{
 	/*
 	 *	EMAS Work Order Bean - to manage request from JSP interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_32 $
 	 *	@CVS $Revision: 1.27 $
 	 *	@Date Modified $Date: 2009/03/26 07:30:14 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEWorkOrderBean.java,v $
 	 *	@Revision History Revision 1.27  2009/03/26 07:30:14  thauhuang
 	 *	@Revision History athau20090326 : modified generate pm followup
 	 *	@Revision History
 	 *	@Revision History Revision 1.26  2006/05/16 08:41:35  adji
 	 *	@Revision History adji200605016: remove autogeneration followup workorder for CM Workorder
 	 *	@Revision History
 	 *	@Revision History Revision 1.25  2005/12/15 05:07:49  adji
 	 *	@Revision History adji20051215: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.24  2005/12/14 10:39:03  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.23  2005/12/14 08:42:02  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.22  2005/06/22 09:46:47  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 *	@Revision History Revision 1.21  2005/06/22 09:22:39  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added the cvs revision history
 	 *	@Revision History
 	 */
    public void insert() throws MXException, java.rmi.RemoteException
    {
        if (getString("worktype").equalsIgnoreCase("PM"))
            throw new MXApplicationException("steworkorder", "STE_noPM");
        super.insert();
    }
    
    public synchronized void save()
        throws MXException, RemoteException
    {
        if (getMbo() != null)
        {
            if (getMbo().getString("worktype").equalsIgnoreCase("CM"))
            {
                MXException mxexception = null;
                
                mxexception = taskExistenceValidate();
                if (mxexception != null)
                    throw mxexception;
                
				 mxexception = eotDateValidate();
                if (mxexception != null)
                    throw mxexception;

                mxexception = mustLocValidate();
                if (mxexception != null)
                    throw mxexception;
                
                mxexception = actualProblemValidate();
                if (mxexception != null)
                    throw mxexception;
                
//                mxexception = envcondValidate();
//                if (mxexception != null)
//                    throw mxexception;
                
                mxexception = manDateValidate();
                if (mxexception != null)
                    throw mxexception;
                
                if (((WORemote)getMbo()).hasChildren())
                {
                    WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
                    if (childrenset.count() > 0)
                    {
                        WORemote child = (WORemote) childrenset.getMbo(0);
                        setValue("rept_failurecode", child.getString("rept_failurecode"), 11L);
                        setValue("failurecode", child.getString("failurecode"), 11L);
                        if (!child.isNull("rept_problemcode"))
                            setValue("rept_problemcode", child.getString("rept_problemcode"), 11L);
                        setValue("loc_typ", child.getString("loc_typ"), 11L);
                        setValue("location", child.getString("location"), 11L);
                        setValue("eqpt_typ", child.getString("eqpt_typ"), 11L);
                        setValue("eqnum", child.getString("eqnum"), 11L);
                        setValue("env_cond", child.getString("env_cond"), 11L);
                    }
                }
            }
            else
            {
                MXException mxexception = actCompPMDTValidate();
                if (mxexception != null)
                    throw mxexception;
            }
        }

        super.save();
        
        

        if (getString("WO10").trim().equalsIgnoreCase("Y"))
        {
            autoGenerateFollowup();
        }
        
        if (getString("wo17").trim().equalsIgnoreCase("ERRORWEOT"))
        {
            Util.showMessageDialog(getPageContext(), "Please enter values for Extension Period and Extension Reason");
            //Util.showNavBarMessage(getPageContext(), "Extension Period and Extension Reason are mandatory fields");
            setValue("wo17", "");
        } 
    }
    
    public MXException taskExistenceValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        if (!getUserName().equalsIgnoreCase("usr_int") && !((WORemote)getMbo()).hasChildren() && getMbo().getString("worktype").equalsIgnoreCase("CM"))
            return new MXApplicationException("steworkorder", "STE_MustTask");
        return null;
    }
    

	 public MXException eotDateValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM        
        System.out.println("EOT Validation ");        
        if (((WORemote)getMbo()).hasChildren())    
			{
        	
	        WORemote thewo = (WORemote) getMbo();	        
	        if(thewo.getString("worktype").equalsIgnoreCase("CM")){
				      	
		      
				 if(thewo.getString("STATUS").equalsIgnoreCase("WEOT") || thewo.getString("STATUS").equalsIgnoreCase("EOT") || thewo.getString("STATUS").equalsIgnoreCase("RJEOT") )
		        {
		        	if((!thewo.isNull("SECOND_EOT_DUR_DAY")  && thewo.isNull("SECOND_RMK_EXT_REA")) ||
						(!thewo.isNull("FINAL_EOT_DUR_DAY")  && thewo.isNull("FINAL_RMK_EXT_REAS")))
		        	return new MXApplicationException("steworkorder", "STE_EOTValues");
		        }
	        }        
        	
        }
        return null;
    }

    public MXException mustLocValidate() throws MXException, RemoteException
    {
        if (!isContractor(getMbo()))
        {
            WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();

            for (int i=0; i<childrenset.count(); i++)
            {
                WORemote thewo = (WORemote) childrenset.getMbo(i);
                Object aobj[] = { thewo.getString("wonum") };

                if (thewo.getString("worktype").equalsIgnoreCase("CM"))
                {
                    if (thewo.isNull("location"))
                        return new MXApplicationException("steworkorder", "STE_mustLoc", aobj);
                }
            }
        }
        return null;
    }
    
    public MXException apprValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        WORemote thewo = (WORemote) getMbo();
        if (thewo.getString("status").equalsIgnoreCase("WAPPR") && thewo.getString("worktype").equalsIgnoreCase("CM"))
            return new MXApplicationException("steworkorder", "STE_cmnoapprnoroute");
        return null;
    }
    
  /*  public MXException envcondValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        WORemote thewo = (WORemote) getMbo();
        if (thewo.getString("worktype").equalsIgnoreCase("CM") && thewo.isNull("env_cond"))
            return new MXApplicationException("steworkorder", "STE_MustEnvCond");
        return null;
    }  */
    
    public MXException manDateValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        WORemote thewo = (WORemote) getMbo();
        if (!thewo.isNull("MAN_ACK_TM") && !thewo.isNull("NOTIFY_DT") && thewo.getString("worktype").equalsIgnoreCase("CM"))
            if (thewo.getDate("MAN_ACK_TM").before(thewo.getDate("NOTIFY_DT")))
                return new MXApplicationException("steworkorder", "STE_manAckTMValidate");
        
        if (!thewo.isNull("man_inprg_tm") && !thewo.isNull("man_ack_tm"))
            if (getDate("man_inprg_tm").before(getDate("man_ack_tm")))
                return new MXApplicationException("steworkorder", "STE_ManInpro");
        
        if (!thewo.isNull("man_jobdone_tm") && !thewo.isNull("man_inprg_tm"))
            if (getDate("man_jobdone_tm").before(getDate("man_inprg_tm")))
                return new MXApplicationException("steworkorder", "STE_ManJobDone");
                
        return null;
    }
    
    public MXException actCompPMDTValidate() throws MXException, RemoteException
    {
        // this validation only applies for PM
        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
        for (int i=0; i<childrenset.count(); i++)
        {
            WORemote thewo = (WORemote) childrenset.getMbo(i);
            Object aobj[] = { thewo.getString("wonum") };
            
            if (thewo.getString("worktype").equalsIgnoreCase("PM"))
            {
                if (!thewo.isNull("act_comp_pm_dt") && !thewo.isNull("act_strt_pm_dt"))
                {
                    java.util.Date actcomppmdt = thewo.getDate("act_comp_pm_dt");
                    java.util.Date actstrtpmdt = thewo.getDate("act_strt_pm_dt");
                    if (actcomppmdt.before(actstrtpmdt))
                        return new MXApplicationException("steworkorder", "STE_actcomppmDate", aobj);
                }
            }
        }
        return null;
    }
    
    public MXException actualProblemValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        if (getMbo().getString("worktype").equalsIgnoreCase("CM"))
        {
            WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();

            for (int i=0; i<childrenset.count(); i++)
            {
                WORemote thewo = (WORemote) childrenset.getMbo(i);
                Object aobj[] = { thewo.getString("wonum") };

                if (thewo.getBoolean("RECTIFY_STATUS"))
                {
                    if (thewo.isNull("failurecode"))
                        return new MXApplicationException("steworkorder", "STE_mustfailureTaskWO", aobj);

                    if (thewo.isNull("problemcode"))
                        return new MXApplicationException("steworkorder", "STE_mustproblemTaskWO", aobj);

                    if (thewo.isNull("tsk_causecode"))
                        return new MXApplicationException("steworkorder", "STE_mustcauseTaskWO", aobj);

                    if (thewo.isNull("tsk_remedycode"))
                        return new MXApplicationException("steworkorder", "STE_mustremedyTaskWO", aobj);
                }
            }
        }
        return null;
    }
    
    protected void resetMboSetBean()
    {
        super.resetMboSetBean();
    }

    public synchronized void setValue(int i, String s, String s1)
        throws MXException, RemoteException
    {
        super.setValue(i, s, s1);
    }
    
    public synchronized boolean autoGenerateFollowup()
        throws MXException, RemoteException
    {
        if (getString("worktype").equalsIgnoreCase("CM"))
        {
//            psdi.mbo.MboSetRemote mbosetremote = getMboSet();
//            psdi.mbo.MboRemote mboremote = getMbo();
//            WORemote theparent = (WORemote) mboremote;
//            WORemote thefollowup = null;
//
//            boolean to_generate = false;
//            boolean rectify_status = true;
//            String navmsg = "The following follow up workorders have been created: ";
//
//            String super_origin = getSuperOrigin(theparent);
//
//            // delete all task workorder that is rectified, problem code not faulty, cause code null
//            if (theparent.hasChildren())
//            {
//                WOSetRemote thechildren = (WOSetRemote) theparent.getChildren();
//                for (int i=0; i<thechildren.count(); i++)
//                {
//                    WORemote thechild = (WORemote) thechildren.getMbo(i);
//                    rectify_status = thechild.getBoolean("rectify_status");
//                    if (!rectify_status)
//                    {
//                        to_generate = true;
//                        break;
//                    }
//                }
//                if (to_generate)
//                {
//                    thefollowup = (WORemote) theparent.duplicate();
//                    
//                    thefollowup.setValue("origin_wo", theparent.getString("wonum"), 2L);
//                    thefollowup.setValue("super_origin", super_origin, 11L);
//                    thefollowup.setValue("wo10", "N", 2L);
//                    
//                    cleanFollowupWO(thefollowup);
//                    
//                    navmsg = navmsg + " " + thefollowup.getString("wonum");
//                    thechildren = (WOSetRemote) thefollowup.getChildren();
//                    for (int i=0; i<thechildren.count(); i++){
//                        WORemote thechild = (WORemote) thechildren.getMbo(i);
//                        rectify_status = thechild.getBoolean("rectify_status");
//
//                        if (rectify_status){
//                            thechild.delete();
//                        }
//                    }
//                    theparent.setValue("has_fw_wo", true, 2L);
//                    theparent.setValue("wo10", "N", 2L);
//                    mbosetremote.save();
//                    
//                    Util.showNavBarMessage(getPageContext(), navmsg);
//                }
//            }
//
//            if(mboremote != null && thefollowup != null)
//            {
//                return true;
//            } 
//            else
//            {
//                return false;
//            }
        }
        else if (getString("worktype").equalsIgnoreCase("PM"))
        {
        	
            psdi.mbo.MboRemote mboremote = getMbo();
            WORemote theparent = (WORemote) mboremote;
            WORemote thefollowup = null;
            boolean followup_generated = false;
            String navmsg = "The following follow up workorders have been created: ";
            
            if (theparent.hasChildren())
            {
                WOSetRemote thechildren = (WOSetRemote) theparent.getChildren();
                String super_origin = getSuperOrigin(theparent);
                for (int i=0; i<thechildren.count(); i++)
                {
                    WORemote thechild = (WORemote) thechildren.getMbo(i);
                    if (thechild.getBoolean("to_gen_pm_followup") && thechild.getBoolean("defect_found"))
                    {
                    	
                        WORemote followupwo = duplicateChildtoFollowup(thechild, theparent.getString("wonum"));
                        
                        updateHasChildren(followupwo.getString("wonum"));
                        navmsg = navmsg + " " + followupwo.getString("wonum");
                        followup_generated = true;
                    }
                }
            }
            
            
            if (followup_generated)
            {
                setValue("wo10", "N", 2L);
                setValue("has_fw_wo", "Y", 2L);
                theparent.getOwnSet().save();
                Util.showNavBarMessage(getPageContext(), navmsg);
            }
            
            if(mboremote != null && thefollowup != null)
            {
                return true;
            } 
            else
            {
                return false;
            }
        }
        
        return false;
    }
    
    private String getSuperOrigin(WORemote thewo)
        throws MXException, RemoteException
    {
        String super_origin = "";
        if (!thewo.isNull("origin_wo"))
        {
            return thewo.getString("super_origin");
        }
        return thewo.getString("wonum");
    }
    
    private static void deleteTasksWO(WORemote theparent, int childindex)
        throws MXException, RemoteException
    {
        WOSetRemote thechildren = (WOSetRemote) theparent.getChildren();
        for (int i=0; i<thechildren.count(); i++)
        {
            WORemote woremote =(WORemote) thechildren.getMbo(i);
            if (i != childindex)
            {
                thechildren.deleteAndRemove(i);
            }
        }
    }
    
    private void cleanFollowupWO(WORemote thefollowup) throws MXException, RemoteException
    {
        thefollowup.setValue("notify_dt", "", 11L);
        thefollowup.setValue("TARGCOMPDATE", "", 11L);
        thefollowup.setValue("targ_resp_dt", "", 11L);
        thefollowup.setValue("sms_ack_tm", "", 11L);
        thefollowup.setValue("sms_inprg_tm", "", 11L);
        thefollowup.setValue("sms_jobdone_tm", "", 11L);
        thefollowup.setValue("man_ack_tm", "", 11L);
        thefollowup.setValue("man_inprg_tm", "", 11L);
        thefollowup.setValue("man_jobdone_tm", "", 11L);
        thefollowup.setValue("eot_req_dt", "", 11L);
        thefollowup.setValue("eot_prop_dt", "", 11L);
        thefollowup.setValue("EOT_DUR_DAY", "", 11L);
        thefollowup.setValue("rmk_ext_reason", "", 11L);
        thefollowup.setValue("response_dur", "", 11L);
        thefollowup.setValue("down_dur", "", 11L);
        
        WOSetRemote thechildren = (WOSetRemote) thefollowup.getChildren();
        for (int i=0; i<thechildren.count(); i++)
        {
            WORemote thechild = (WORemote) thechildren.getMbo(i);
            thechild.setValue("failurecode", "", 11L);
            thechild.setValue("problemcode", "", 11L);
            thechild.setValue("tsk_causecode", "", 11L);
            thechild.setValue("tsk_remedycode", "", 11L);
            thechild.setValue("rmk_ct", "", 11L);
            thechild.setValue("rmk_remedy", "", 11L);
            thechild.setValue("IS_CHARGEABLE", "N", 11L);
            thechild.setValue("cmp_pole_no", "", 11L);
            thechild.setValue("cmp_model", "", 11L);
            thechild.setValue("cmp_type", "", 11L);
            thechild.setValue("cmp_qty_repl", "", 11L);
            thechild.setValue("rmk_chargeable", "", 11L);
        }
    }
    

    private WORemote duplicateChildtoFollowup(WORemote theremote, String theorigin) throws MXException, RemoteException
    {      
        
    	System.out.println("starting the duplication of child to follow up ");
    	

		MboSetRemote thesetremote = MXServer.getMXServer().getMboSet("WORKORDER",getMbo().getUserInfo());
        
        WORemote theparent = (WORemote) thesetremote.add();
        
        theparent.setValue("LOCATION", theremote.getString("LOCATION"));
    	
    	System.out.println("EQNUM = " + theremote.getString("EQNUM"));
    	
        if (!theremote.isNull("EQNUM"))
            theparent.setValue("EQNUM", theremote.getString("EQNUM"));
            
            
        theparent.setValue("REPORTEDBY", theremote.getString("CHANGEBY"));
        theparent.setValue("REPT_FAILURECODE", theremote.getString("FAILURECODE"), 11L);
        theparent.setValue("REPT_PROBLEMCODE", theremote.getString("PROBLEMCODE"), 11L);
        theparent.setValue("DESCRIPTION", theremote.getString("DESCRIPTION"));
        theparent.setValue("TASKID_LONGDESCRIPTION", theremote.getString("TASKID_LONGDESCRIPTION"));
        theparent.setValue("FAULT_DETECT_DT", theremote.getString("FAULT_DETECT_DT"));
        theparent.setValue("ALARM_ID", theremote.getString("ALARM_ID"));
        theparent.setValue("REPT_NAM", theremote.getString("REPT_NAM"));
        theparent.setValue("REPT_DT", theremote.getString("REPT_DT"));
        theparent.setValue("REPT_CNTCT_NUM", theremote.getString("REPT_CNTCT_NUM"));
        theparent.setValue("REPT_TYPE", theremote.getString("REPT_TYPE"));
        theparent.setValue("CSO_NAME", theremote.getString("CSO_NAME"));
        theparent.setValue("IS_CHARGEABLE", "N");
        theparent.setValue("RECTIFY_STATUS", "N");
        theparent.setValue("WORKTYPE","CM");
        theparent.setValue("IS_VERIFIED_PM", "N", 11L);
        theparent.setValue("HAS_FW_WO", "N", 11L);
        //theparent.setValue("ENV_COND","OTHERS",11L);
        theparent.setValue("origin_wo", theorigin, 2L);
        theparent.setValue("origin_tsk", theremote.getString("wonum"), 2L);
        theparent.setValue("super_origin", theorigin, 2L);
        theparent.setValue("wo2", "EMWO", 11L);
        
        
    	String wonum = theparent.getString("WONUM");
    	
        
        thesetremote.save();
        
        
        System.out.println("wonum " + theparent.getString("WONUM"));
        
        thesetremote = MXServer.getMXServer().getMboSet("WORKORDER",getMbo().getUserInfo());
        thesetremote.setWhere("wonum='"+wonum+"'");
        thesetremote.reset();
        theparent = (WORemote) thesetremote.getMbo(0);
        
        System.out.println("the children to be created........");
        
        
        WOSetRemote theparentsetremote = (WOSetRemote) MXServer.getMXServer().getMboSet("WORKORDER",getMbo().getUserInfo());
        WORemote thetask = (WORemote) theparentsetremote.add();
        
        thetask.setValue("IsTask", true, 11L);
        thetask.setValue("TASKID", 10, 11L);
        thetask.setValue("PARENT", theparent.getString("WONUM"));
        thetask.setValue("RECTIFY_STATUS", "N");
        
        thetask.setValue("LOCATION", theparent.getString("LOCATION"));
        
        if (!theparent.isNull("EQNUM")){        	
            thetask.setValue("EQNUM", theparent.getString("EQNUM"));
            
	        /*
	         *	Set wo priority
	         */
	        MboSetRemote mbosetremote = MXServer.getMXServer().getMboSet("EQUIPMENT",getMbo().getUserInfo());
	        mbosetremote.setWhere("eqnum='"+theparent.getString("EQNUM")+"' and siteid='"+theparent.getString("SITEID")+"'");
	        mbosetremote.reset();
	        
	        if(mbosetremote.count()>0){
	        MboRemote mboremote = mbosetremote.getMbo(0);
	        
        	thetask.setValue("wopriority", mboremote.getString("priority"));
        	theparent.setValue("wopriority", mboremote.getString("priority"));  
        	}   
        }	

        if (!theparent.isNull("REPT_FAILURECODE")){
            /*
             *	Check for failure class
             */
             
	        MboSetRemote mbosetremote = MXServer.getMXServer().getMboSet("failurelist",getMbo().getUserInfo());	        
		    mbosetremote.setWhere("type is null and failurecode='"+theparent.getString("rept_failurecode")+"' and siteid='"+theparent.getString("siteid")+"' ");
	        mbosetremote.reset();	        
	        
	        if(mbosetremote.count()>0){
	        MboRemote mboremote = mbosetremote.getMbo(0);
	        
            if (Integer.parseInt(theparent.getString("wopriority")) < mboremote.getInt("priority")){            	
	        	thetask.setValue("wopriority", mboremote.getString("priority"));
	        	theparent.setValue("wopriority", mboremote.getString("priority"));  
            }
            }
	                   
        }
        
        
        if (!theparent.isNull("REPT_PROBLEMCODE")){
        
            /*
             *	Check for Problem code 
             */
            
            MboSetRemote mbosetremote = MXServer.getMXServer().getMboSet("failurelist",getMbo().getUserInfo());	  	        
		    mbosetremote.setWhere("type='PROBLEM' and failurecode='"+theparent.getString("rept_problemcode")+"' and siteid='"+theparent.getString("siteid")+"' ");
	        mbosetremote.reset();
	        if(mbosetremote.count()>0){
	        MboRemote mboremote = mbosetremote.getMbo(0);        
        
            if (Integer.parseInt(theparent.getString("wopriority")) < mboremote.getInt("priority")){            	
	        	thetask.setValue("wopriority", mboremote.getString("priority"));
	        	theparent.setValue("wopriority", mboremote.getString("priority"));  
            }
        	}
        }
        
//        thetask.setValue("WOPRIORITY", theparent.getString("WOPRIORITY"));
        thetask.setValue("REPORTEDBY", theparent.getString("REPORTEDBY"));
        thetask.setValue("REPT_FAILURECODE", theparent.getString("REPT_FAILURECODE"), 11L);
        thetask.setValue("REPT_PROBLEMCODE", theparent.getString("REPT_PROBLEMCODE"), 11L);
        thetask.setValue("DESCRIPTION", theparent.getString("DESCRIPTION"));
        thetask.setValue("REPORTDATE", theparent.getDate("REPORTDATE")); 
        thetask.setValue("TASKID_LONGDESCRIPTION", theparent.getString("TASKID_LONGDESCRIPTION"));
        thetask.setValue("FAULT_DETECT_DT", theparent.getString("FAULT_DETECT_DT"));
        thetask.setValue("ALARM_ID", theparent.getString("ALARM_ID"));
        thetask.setValue("REPT_NAM", theparent.getString("REPT_NAM"));
        thetask.setValue("REPT_DT", theparent.getDate("REPT_DT"));
        thetask.setValue("REPT_CNTCT_NUM", theparent.getString("REPT_CNTCT_NUM"));
        thetask.setValue("REPT_TYPE", theparent.getString("REPT_TYPE"));
        thetask.setValue("CSO_NAME", theparent.getString("CSO_NAME"));
        thetask.setValue("IS_CHARGEABLE","N");
        thetask.setValue("WORKTYPE","CM");
        thetask.setValue("IS_VERIFIED_PM", "N", 11L);
        thetask.setValue("HAS_FW_WO", "N", 11L);
        //thetask.setValue("ENV_COND","OTHERS",11L);
        thetask.setValue("origin_wo", theorigin, 2L);
        thetask.setValue("origin_tsk", theremote.getString("wonum"), 2L);
        thetask.setValue("super_origin", theorigin, 2L);
        thetask.setValue("wo2", "EMWO", 11L);
        
        theparentsetremote.save();
        
        
        
        return theparent;
    }
    
    protected void updateHasChildren(String wonum) throws MXException, RemoteException
    {
        MXServer mxserver = MXServer.getMXServer();
        UserInfo ui = mxserver.getSystemUserInfo();
        Connection connection = null;
        try{
            connection = mxserver.getDBManager().getConnection(ui.getConnectionKey());
            Statement statement = connection.createStatement();
            String sqlstatement = "UPDATE WORKORDER SET HASCHILDREN = 'Y' WHERE WONUM = '" + wonum + "'";
            statement.execute(sqlstatement);
            connection.commit();
            statement.close();
            connection.close();
        }
        catch (SQLException e){
            System.out.println(e);
        }
    }
    
    protected boolean isContractor(MboRemote theremote) throws MXException, RemoteException
    {
        UserInfo theinfo = theremote.getUserInfo();
        String laborcode = theinfo.getLaborCode();
        
        LaborSetRemote thelaborsetremote = (LaborSetRemote) theremote.getMboSet("WO_LABOR");
        thelaborsetremote.setWhere("laborcode ='" + laborcode + "'");
        thelaborsetremote.reset();
        
        LaborRemote thelaborremote = (LaborRemote) thelaborsetremote.getMbo(0);
        return thelaborremote.getBoolean("is_contractor");
    }
}
