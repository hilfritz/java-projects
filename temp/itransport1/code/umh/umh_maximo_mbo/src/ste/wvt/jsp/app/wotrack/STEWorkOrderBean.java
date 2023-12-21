/*
 * STEWorkOrderBean.java
 *
 * Created on September 2, 2005, 6:07 AM
 */

package ste.wvt.jsp.app.wotrack;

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
 * @author  Henry Ongkojoyo
 */
public class STEWorkOrderBean extends psdi.jsp.app.wotrack.WorkOrderBean
{
 	/*
 	 *	wvt Work Order Bean - to manage request from JSP interface
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_32 $
 	 *	@CVS $Revision: 1.10 $
 	 *	@Date Modified $Date: 2009/03/26 07:33:03 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEWorkOrderBean.java,v $
 	 *	@Revision History Revision 1.10  2009/03/26 07:33:03  thauhuang
 	 *	@Revision History athau20090326 : modified check rept_failuecode to failurecode
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2006/04/10 04:34:27  adji
 	 *	@Revision History adji20060410: Update and modify Follow-up WO method to be able to generate folow-up WO when defect found and follo-up check boxes are ticked
 	 *	@Revision History Additional Check for non-empty schedule date,actual service date and completion date
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2006/03/07 08:08:23  adji
 	 *	@Revision History adji20060302: weot check updated
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2006/01/17 02:55:56  adji
 	 *	@Revision History adji20060117: wopriority field
 	 *	@Revision History can be over written by LTA Staff.
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/12/14 08:41:18  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/12/14 03:59:13  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/09 13:25:48  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/12/08 10:10:01  adji
 	 *	@Revision History adji20051208: bug fixing
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/11/17 08:05:17  henry
 	 *	@Revision History henry20051117:
 	 *	@Revision History changes on the code to generate follow up WO
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/06 08:29:58  henry
 	 *	@Revision History henry20050906:
 	 *	@Revision History STEWorkOrderBean.java for WVT. Base development.
 	 *	@Revision History
 	 */
    
    protected void resetMboSetBean()
    {
        super.resetMboSetBean();
    }
        
    public void insert() throws MXException, java.rmi.RemoteException
    {
        // Users are not allowed to create PM WO manually
        if (getString("worktype").equalsIgnoreCase("PM"))
            throw new MXApplicationException("steworkorder", "STE_noPM");
        super.insert();
    }
    
    public synchronized void save()
        throws MXException, RemoteException
    {
        if (getMbo() != null)
        {
            // Validation checking upon Save on CM WO
            if (getMbo().getString("worktype").equalsIgnoreCase("CM"))
            {
                MXException mxexception = null;
                
                
                /*
                 *	EOT validation
                 */
                mxexception = eotDateValidate();
                if (mxexception != null)
                    throw mxexception;
                    
				/*
                 *	Cancel validation
                 */
                mxexception = cancelValidate();
                if (mxexception != null)
                    throw mxexception;
                    
                // Users have to create at least one task WO
                mxexception = taskExistenceValidate();
                if (mxexception != null)
                    throw mxexception;
                
                // Users have to enter at least location id
                mxexception = mustLocValidate();
                if (mxexception != null)
                    throw mxexception;
                
                // Users have to enter a reported failure class
                mxexception = mustReptFailureValidate();
                if (mxexception != null)
                    throw mxexception;
                
                // Contractor's Response Date Validation
                mxexception = manDateValidate();
                if (mxexception != null)
                    throw mxexception;
                
                // Copy the details of the first task WO to parent WO:
                // 1. Location Type
                // 2. Location
                // 3. Equipment Type
                // 4. Equipment
                // 5. Environmental Condition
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
                        
                        if (!getMbo().getBoolean("wfactive") && getMbo().isNull("wopriority"))
                        {
                            setValue("wopriority", child.getString("equipment.priority"));
                    		MboSetRemote mbosetRemote = MXServer.getMXServer().getMboSet("failurelist",getMbo().getUserInfo()); 
                            MboRemote mboremote = null;
                            for (int i=1; i<childrenset.count(); i++)
                            {
                                child = (WORemote) childrenset.getMbo(i);
                                if (Integer.parseInt(getString("wopriority")) < child.getInt("equipment.priority"))
                                    setValue("wopriority", child.getString("equipment.priority"));
                                    
                                /*
                                 *	Check for Problem code and failure class
                                 */
                                
							    mbosetRemote.setWhere("type is null and failurecode='"+child.getString("rept_failurecode")+"' and siteid='"+child.getString("siteid")+"' and orgid='"+child.getString("orgid")+"'");
						        mbosetRemote.reset();
						        
	        					if(mbosetRemote.count()>0){
							        mboremote = mbosetRemote.getMbo(0);
							        
	                                if (Integer.parseInt(getString("wopriority")) < mboremote.getInt("priority"))
	                                    setValue("wopriority",  mboremote.getString("priority"));
						        }
						        
							    mbosetRemote.setWhere("type='PROBLEM' and failurecode='"+child.getString("rept_problemcode")+"' and siteid='"+child.getString("siteid")+"' and orgid='"+child.getString("orgid")+"'");
						        mbosetRemote.reset();
						        
	        					if(mbosetRemote.count()>0){
							        mboremote = mbosetRemote.getMbo(0);
							        
	                                if (Integer.parseInt(getString("wopriority")) < mboremote.getInt("priority"))
	                                    setValue("wopriority",  mboremote.getString("priority"));
	                          	}
                                 
                            }
                            //end of for
                            
                            
                        }//end of if wfactive
                        
                    }//end of childrenset.count
                }
                
                System.out.println("wo priority = "+getString("wopriority"));
            }
            // Validation checking upon Save on PM WO
            else
            {
                // PM Date Validation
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
    
    
    public MXException validateScheduleDate() throws MXException, RemoteException
    {
    	
        // this validation only applies for PM
        if (!getUserName().equalsIgnoreCase("usr_int") 
        && ((WORemote)getMbo()).hasChildren() 
        && getMbo().getString("worktype").equalsIgnoreCase("PM")
        && getMbo().getString("status").equalsIgnoreCase("WAPPR")
        && getMbo().getString("wfactive").equalsIgnoreCase("Y")
        ){
        	
	        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
	        
	        if (childrenset.count() > 0)
	        {
	            WORemote child = null;
	            	
        		
                for(int i=0;i<childrenset.count();i++)
                {
                	child = (WORemote) childrenset.getMbo(i);
                	
                	if(child.isNull("SCH_PM_DT")){	            
                	 	return new MXApplicationException("ste_custom", "PMWORequiredScheduleDate");  
                	}
                }
	        
	        
	        
	            		
	         }
	         
        }
            
        return null;
    }
    
    
    public MXException validateDefectFound() throws MXException, RemoteException
    {
    	
        // this validation only applies for PM
        if (!getUserName().equalsIgnoreCase("usr_int") 
        && ((WORemote)getMbo()).hasChildren() 
        && getMbo().getString("worktype").equalsIgnoreCase("PM")
        && getMbo().getString("wfactive").equalsIgnoreCase("Y")
        ){
        	
	        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
	        
	        if (childrenset.count() > 0)
	        {
	            WORemote child = null;
	            	
        		
                for(int i=0;i<childrenset.count();i++)
                {
                	child = (WORemote) childrenset.getMbo(i);
                	
                	System.out.println("child = " + i);
                	
                	System.out.println(child.getBoolean("defect_found"));
                	System.out.println(child.isNull("failurecode"));
                    if(child.getBoolean("defect_found") && child.isNull("failurecode")){        
                	 	return new MXApplicationException("ste_custom", "PMWORequiredDefectFound");  
                	}
                }
	        
	        
	        
	            		
	         }
	         
        }
            
        return null;
    }
    
    
    public MXException taskExistenceValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        if (!getUserName().equalsIgnoreCase("usr_int") && !((WORemote)getMbo()).hasChildren() && getMbo().getString("worktype").equalsIgnoreCase("CM"))
            return new MXApplicationException("steworkorder", "STE_MustTask");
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
    
    public MXException mustReptFailureValidate() throws MXException, RemoteException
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
                    if (thewo.isNull("rept_failurecode"))
                        return new MXApplicationException("steworkorder", "STE_mustreptfailureTaskWO", aobj);
                }
            }
        }
        return null;
    }
    
    public MXException apprValidate() throws MXException, RemoteException
    {
        // CM WO has to be approved before it can be routed
        WORemote thewo = (WORemote) getMbo();
        if (thewo.getString("status").equalsIgnoreCase("WAPPR") && thewo.getString("worktype").equalsIgnoreCase("CM"))
            return new MXApplicationException("steworkorder", "STE_cmnoapprnoroute");
        return null;
    }
    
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
    
//    public synchronized boolean autoGenerateFollowup()
//        throws MXException, RemoteException
//    {
//        if (getString("worktype").equalsIgnoreCase("PM"))
//        {
//            psdi.mbo.MboRemote mboremote = getMbo();
//            WORemote theorgwo = (WORemote) mboremote;
//            WORemote thefollowup = null;
//            boolean followup_generated = false;
//            String navmsg = "The following follow up workorders have been created: ";
//            
//            if (theorgwo.hasChildren())
//            {
//                WOSetRemote thechildren = (WOSetRemote) theorgwo.getChildren();
//                
//                for (int i=0; i<thechildren.count(); i++)
//                {
//                    WORemote thechild = (WORemote) thechildren.getMbo(i);
//                    
//                    if (thechild.getBoolean("to_gen_pm_followup") && thechild.getBoolean("defect_found"))
//                    {
//                    	
//                        WORemote followupremote = duplicateChildtoFollowup(thechild, theorgwo.getString("wonum"));
//                        navmsg = navmsg + " " + followupremote.getString("wonum");
//                        followup_generated = true;
//                        updateHasChildren(followupremote.getString("wonum"));
//                    }
//
//                }
//
//            }
//            
//            if (followup_generated)
//            {
//                setValue("wo10", "N", 2L);
//                setValue("has_fw_wo", "Y", 2L);
//                theorgwo.getOwnSet().save();
//                Util.showNavBarMessage(getPageContext(), navmsg);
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
//        }
//        
//        return false;
//    }
    
    public synchronized boolean autoGenerateFollowup()
        throws MXException, RemoteException
    {
        if (getString("worktype").equalsIgnoreCase("PM"))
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
    	System.out.println("starting the duplication of child to follow up");
    	

		MboSetRemote thesetremote = MXServer.getMXServer().getMboSet("WORKORDER",getMbo().getUserInfo());
        
        WORemote theparent = (WORemote) thesetremote.add();
        theparent.setValue("LOCATION", theremote.getString("LOCATION"));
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
        theparent.setValue("ENV_COND","OTHERS");
        theparent.setValue("origin_wo", theorigin, 2L);
        theparent.setValue("origin_tsk", theremote.getString("wonum"), 2L);
        theparent.setValue("super_origin", theorigin, 2L);
        theparent.setValue("wo2", "WVTWOCM", 11L);
        
        
        if (!theparent.isNull("EQNUM")){        	
            
	        /*
	         *	Set wo priority
	         */
	        MboSetRemote mbosetremote = MXServer.getMXServer().getMboSet("EQUIPMENT",getMbo().getUserInfo());
	        mbosetremote.setWhere("eqnum='"+theparent.getString("EQNUM")+"' and siteid='"+theparent.getString("SITEID")+"'");
	        mbosetremote.reset();
	        
	        if(mbosetremote.count()>0){
		        MboRemote mboremote = mbosetremote.getMbo(0);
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
		        	theparent.setValue("wopriority", mboremote.getString("priority"));  
	            }
            }
        
        }
        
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
        

        thetask.setValue("EQNUM", theparent.getString("EQNUM"));
        
        thetask.setValue("WOPRIORITY", theparent.getString("WOPRIORITY"));
        
        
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
        thetask.setValue("ENV_COND","OTHERS");
        thetask.setValue("origin_wo", theorigin, 2L);
        thetask.setValue("origin_tsk", theremote.getString("wonum"), 2L);
        thetask.setValue("super_origin", theorigin, 2L);
        thetask.setValue("wo2", "WVTWOCM", 11L);
        
//        thesetremote.save();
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
    
    public MXException eotDateValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        
        System.out.println("EOT Validation ");
        
        if (((WORemote)getMbo()).hasChildren())
        {
        	
	        WORemote thewo = (WORemote) getMbo();
	        
	        if(thewo.getString("worktype").equalsIgnoreCase("CM")){
	        	
		        if((thewo.getString("STATUS").equalsIgnoreCase("WEOT") || thewo.getString("STATUS").equalsIgnoreCase("EOT") || thewo.getString("STATUS").equalsIgnoreCase("RJEOT")) && thewo.getString("wo2").equalsIgnoreCase("WVTWOCON"))
		        {
		        	if(thewo.isNull("eot_prop_dt")  || thewo.isNull("rmk_ext_reason"))
		        	return new MXApplicationException("steworkorder", "STE_EOTValues");
		        }
		        

//		        if (!thewo.isNull("EOT_PROP_DT") && !thewo.isNull("EOT_REQ_DT") )
//		            if (thewo.getDate("EOT_PROP_DT").before(thewo.getDate("EOT_REQ_DT")))
//		                return new MXApplicationException("steworkorder", "STE_EOTPropDate");
//		        
//		        if (!thewo.isNull("EOT_ACT_COMP_DT") && !thewo.isNull("eot_req_dt") )
//		            if (getDate("EOT_ACT_COMP_DT").before(getDate("eot_req_dt")))
//		                return new MXApplicationException("steworkorder", "STE_ActCompDate");
	        }
        
        	
        }
        return null;
    }

	public MXException cancelValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        
        System.out.println("Cancel Validation ");
        
        if (((WORemote)getMbo()).hasChildren())
        {
        	
	        WORemote thewo = (WORemote) getMbo();
	        
	        if(thewo.getString("worktype").equalsIgnoreCase("CM")){
	        	
		        if((thewo.getString("STATUS").equalsIgnoreCase("CAN") || thewo.getString("STATUS").equalsIgnoreCase("COMP")) && thewo.getString("WO17").equalsIgnoreCase("Y"))
		        {
					 System.out.println("Cancel Validation ::"+thewo.getString("STATUS"));
					 System.out.println("WO17 Validation "+thewo.getString("WO17"));
		        	return new MXApplicationException("steworkorder", "STE_CancelValues");
		        }	
				if(thewo.getString("STATUS").equalsIgnoreCase("COMP") && thewo.getString("WO17").equalsIgnoreCase("ERRCAN"))
		        {
					 System.out.println("Cancel Validation ::"+thewo.getString("STATUS"));
					 System.out.println("WO17 Validation "+thewo.getString("WO17"));
		        	return new MXApplicationException("steworkorder", "STE_CancelValuesRemove");
		        }	
	        }
        
        	
        }
        return null;
    }
    
}