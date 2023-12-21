/*
 * STEWorkOrderBean.java
 *
 * Created on January 6, 2005, 10:01 AM
 */

package ste.tls.jsp.app.wotrack;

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
 	 *	EMAS Change Status Handler - to manage change status
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_11 $
 	 *	@CVS $Revision: 1.29 $
 	 *	@Date Modified $Date: 2006/01/20 10:28:40 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEWorkOrderBean.java,v $
 	 *	@Revision History Revision 1.29  2006/01/20 10:28:40  adji
 	 *	@Revision History adji20060120: phase 2 loops requirement for loops reinstatement date
 	 *	@Revision History
 	 *	@Revision History Revision 1.28  2006/01/17 14:30:59  adji
 	 *	@Revision History adji20060117: updating changes for DL Road Restriction
 	 *	@Revision History
 	 *	@Revision History Revision 1.27  2006/01/17 02:57:00  adji
 	 *	@Revision History adji20060117: updating follow up cm requirement for DL WO
 	 *	@Revision History
 	 *	@Revision History Revision 1.26  2005/12/14 08:37:38  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.25  2005/07/22 09:29:03  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History FF_DL_004: disabled the backdatevalidate method for both CT and MT
 	 *	@Revision History
 	 *	@Revision History Revision 1.24  2005/06/22 09:59:06  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public STEWorkOrderBean()
    {
        super();
//        try
//        {
//            WO thewo = (WO) getMbo();
//            System.out.println(thewo.getName());
//        }
//        catch (MXException mx)
//        {
//            System.out.println(mx);
//        }
//        catch (RemoteException rm)
//        {
//            System.out.println(rm);
//        }
        
    }
    
    public void insert() throws MXException, java.rmi.RemoteException
    {
        if (getString("worktype").equalsIgnoreCase("PM"))
            throw new MXApplicationException("steworkorder", "STE_noPM");
        super.insert();
    }
    
    public synchronized void save()
        throws MXException, RemoteException
    {
        if (getMbo() != null && !getMbo().getString("STATUS").equalsIgnoreCase("CAN") )
        {
            MXException mxexception = null;
            if (getMbo().getString("worktype").equalsIgnoreCase("CM") && getMbo().getString("wo9").indexOf("TSTWO") >= 0)
            {
                if (getMbo().isNull("Location"))
                    throw new MXApplicationException("steworkorder", "STE_MustLocation");
                
                mxexception = taskExistenceValidate();
                if (mxexception != null)
                    throw mxexception;
                
                mxexception = eotDateValidate();
                if (mxexception != null)
                    throw mxexception;
                
                mxexception = manDateValidate();
                if (mxexception != null)
                    throw mxexception;
                
                mxexception = rectifyValidateTS();
                if (mxexception != null)
                    throw mxexception;
                
                if (((WORemote)getMbo()).hasChildren())
                {
                    WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
                    if (childrenset.count() > 0)
                    {
                        //System.out.println("My children1: " + childrenset.count());
                        WORemote child = (WORemote) childrenset.getMbo(0);
                        setValue("rept_failurecode", child.getString("rept_failurecode"), 11L);
                        setValue("failurecode", child.getString("failurecode"), 11L);
                        if (!child.isNull("rept_problemcode"))
                            setValue("rept_problemcode", child.getString("rept_problemcode"), 11L);
                        setValue("loc_typ", child.getString("loc_typ"), 11L);
                    }
                    
                    // to create a COP record
                    if (getMbo().isNull("WOJP2"))
                    {
                        for (int i=0; i<childrenset.count(); i++)
                        {
                            ste.tls.app.workorder.STEWORemote child = (ste.tls.app.workorder.STEWORemote) childrenset.getMbo(i);
                            if (child.getBoolean("IS_CHARGEABLE"))
                            {
                                ((ste.tls.app.workorder.STEWORemote)getMbo()).createCOP();
                                getMbo().setValue("WOJP2", "COP", 11L);
                                break;
                            }
                        }
                    }
                }
            }
            else if (getMbo().getString("worktype").equalsIgnoreCase("CM") && getMbo().getString("wo9").indexOf("TSDWO") >= 0)
            {
            	
                WORemote thewo = (WORemote) getMbo();
                
                /*
                 *	Added for addition check on Follow Up CM WO DL
                 */
                 
                 
                mxexception = followUpCMDL();
                if (mxexception != null)
                    throw mxexception;
                    
                    
                /*
                 *	End of addition
                 */
            	    
                mxexception = taskExistenceValidate();
                if (mxexception != null)
                    throw mxexception;
                
                mxexception = rectifyValidateDL();
                if (mxexception != null)
                    throw mxexception;
                
//                mxexception = backdateValidate();
//                if (mxexception != null)
//                    throw mxexception;
                
                mxexception = manDateValidate();
                if (mxexception != null)
                    throw mxexception;
                
                mxexception = eotDateValidate();
                if (mxexception != null)
                    throw mxexception;
                    
                
                
            
                
            }
        }
        
        
        if (getString("WO10").trim().equalsIgnoreCase("Y"))
        {
            if (getString("WO9").trim().equalsIgnoreCase("TSDWO"))
            {   
            	System.out.println("origin wo = " + getMbo().isNull("origin_wo")) ;        	
                if (((WORemote)getMbo()).hasChildren() && getMbo().isNull("origin_wo"))
                {                   	       	
                	autoGenerateFollowupDL();
                	setValue("wo19","1",11L);
                	
        			WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
                	
		            for (int i=0; i<childrenset.count(); i++)
		            {
		                WORemote thewo = (WORemote) childrenset.getMbo(i);
		                
		                if (thewo.isNull("wo19") && thewo.getString("problemcode").equalsIgnoreCase("FAULTY") )
		                {
		                    thewo.setValue("wo19","1",11L);
		                }
		                
		            }
		            
		            childrenset.save();
		            
		            
                }
            }
            else if (getString("WO9").trim().indexOf("TSTWO") >= 0)
            {
                autoGenerateFollowupTS();
            }
        }
        
        if (getMboSet().getApp().equalsIgnoreCase("TSDWO"))
        {
            ste.tls.app.workorder.STEWORemote theremote = (ste.tls.app.workorder.STEWORemote) super.getMbo();
            if (theremote.hasChildren())
                theremote.deleteTaskWOLoops(theremote);
        }
        
        if (getString("wo17").trim().equalsIgnoreCase("ERRORPENDING"))
        {
            
        }
        
        if (getString("wo17").trim().equalsIgnoreCase("REQFAILCLASSPROBCODE"))
        {
            
        }
        
        
        
        super.save();
        
        
    }
    
    public MXException apprValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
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
    
    public MXException eotDateValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        WORemote thewo = (WORemote) getMbo();
        if (!thewo.isNull("EOT_PROP_DT") && !thewo.isNull("EOT_REQ_DT") && thewo.getString("worktype").equalsIgnoreCase("CM"))
            if (thewo.getDate("EOT_PROP_DT").before(thewo.getDate("EOT_REQ_DT")))
                return new MXApplicationException("steworkorder", "STE_EOTPropDate");
        
        if (!thewo.isNull("EOT_ACT_COMP_DT") && !thewo.isNull("eot_req_dt") && thewo.getString("worktype").equalsIgnoreCase("CM"))
            if (getDate("EOT_ACT_COMP_DT").before(getDate("eot_req_dt")))
                return new MXApplicationException("steworkorder", "STE_ActCompDate");
        
        return null;
    }
    
    public MXException taskExistenceValidate() throws MXException, RemoteException
    {
        // this validation only applies for CM
        if (!getUserName().equalsIgnoreCase("usr_int") && !((WORemote)getMbo()).hasChildren() && getMbo().getString("worktype").equalsIgnoreCase("CM"))
            return new MXApplicationException("steworkorder", "STE_MustTask");
        return null;
    }
    
    public MXException backdateValidate() throws MXException, RemoteException
    {
        // this validation only applies for DL CM
        WORemote thewo = (WORemote) getMbo();
        
        if (thewo.getString("worktype").equalsIgnoreCase("PM"))
            return null;
        
        if (thewo.getString("WOJP1").equalsIgnoreCase("TSTWO") || thewo.getString("WOJP1").equalsIgnoreCase("TSTWOCON"))
            return null;
        
        java.util.Date theDate = null;
        java.util.Date currentDate = new java.util.Date();
        java.util.Date backDate = addDay(currentDate, getBackDatePeriod(currentDate) * -1);
        
        if (!thewo.isNull("man_ack_tm"))
        {
            theDate = getDate("man_ack_tm");
            if (theDate.before(backDate))
                return new MXApplicationException("steworkorder", "STE_nobackdatemanack");
        }
                  
        if (!thewo.isNull("man_inprg_tm"))
        {
            theDate = getDate("man_inprg_tm");
            if (theDate.before(backDate))
                return new MXApplicationException("steworkorder", "STE_nobackdatemanarrived");
        }
                
        if (!thewo.isNull("man_jobdone_tm"))
        {
            theDate = getDate("man_jobdone_tm");
            if (theDate.before(backDate))
                return new MXApplicationException("steworkorder", "STE_nobackdatemanjobcomp");
        }
        return null;
    }
    
    public MXException rectifyValidateTS() throws MXException, RemoteException
    {
        // this validation only applies for TLS CM
        
        if (getMbo().getString("WOJP1").equalsIgnoreCase("TSDWO") || getMbo().getString("WOJP1").equalsIgnoreCase("TSDWOCON"))
            return null;
        
        if (getMbo().getString("worktype").equalsIgnoreCase("PM"))
            return null;
        
        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
        
        if (isContractor(getMbo()))
        {
            for (int i=0; i<childrenset.count(); i++)
            {
                WORemote thewo = (WORemote) childrenset.getMbo(i);
                Object aobj[] = { thewo.getString("wonum") };
                
                if (thewo.getBoolean("RECTIFY_STATUS"))
                {
                    if (thewo.isNull("failurecode"))
                        return new MXApplicationException("steworkorder", "STE_mustacttfailureTaskWO", aobj);
                    
                    if (thewo.isNull("problemcode"))
                        return new MXApplicationException("steworkorder", "STE_mustactproblemTaskWO", aobj);

                    if (thewo.isNull("rmk_remedy"))
                        return new MXApplicationException("steworkorder", "STE_mustremedyDescTaskWO", aobj);
                    
                }
            }
        }
        else
        {
            for (int i=0; i<childrenset.count(); i++)
            {
                WORemote thewo = (WORemote) childrenset.getMbo(i);
                Object aobj[] = { thewo.getString("wonum") };
                
                if (!thewo.isRecordInWorkflow() && thewo.getString("status").equalsIgnoreCase("APPR"))
                {
                    if (thewo.isNull("rept_failurecode"))
                        return new MXApplicationException("steworkorder", "STE_mustreptfailureTaskWO", aobj);
                    
                    if (thewo.isNull("rept_problemcode"))
                        return new MXApplicationException("steworkorder", "STE_mustreptproblemTaskWO", aobj);
                }
            }
        }
        
        return null;
    }
    
    public MXException rectifyValidateDL() throws MXException, RemoteException
    {
        // this validation only applies for DL CM
        
        if (getMbo().getString("WOJP1").equalsIgnoreCase("TSTWO") || getMbo().getString("WOJP1").equalsIgnoreCase("TSTWOCON"))
            return null;
        
        if (getMbo().getString("worktype").equalsIgnoreCase("PM"))
            return null;
        
        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
        
        if (isContractor(getMbo()))
        {
            for (int i=0; i<childrenset.count(); i++)
            {
                WORemote thewo = (WORemote) childrenset.getMbo(i);
                Object aobj[] = { thewo.getString("wonum") };
                
                if (thewo.getBoolean("RECTIFY_STATUS"))
                {
                    if (thewo.isNull("problemcode"))
                        return new MXApplicationException("steworkorder", "STE_mustproblemTaskWO", aobj);

                    if (thewo.isNull("tsk_causecode"))
                        return new MXApplicationException("steworkorder", "STE_mustcauseTaskWO", aobj);

                    if (thewo.isNull("tsk_remedycode"))
                        return new MXApplicationException("steworkorder", "STE_mustremedyTaskWO", aobj);
                }
                else
                {
                    if (thewo.isNull("problemcode"))
                    {
                        return new MXApplicationException("steworkorder", "STE_mustproblemTaskWO", aobj);
                    }
                    if (thewo.isNull("tsk_causecode"))
                        return new MXApplicationException("steworkorder", "STE_mustcauseTaskWO", aobj);
                }
            }
        }
        return null;
    }
    
    
    public MXException followUpCMDL() throws MXException, RemoteException
    {
        // this validation only applies for DL CM
        
        if (getMbo().getString("worktype").equalsIgnoreCase("PM"))
            return null;
                	
        if (getMbo().getString("WOJP1").equalsIgnoreCase("TSTWO") || getMbo().getString("WOJP1").equalsIgnoreCase("TSTWOCON"))
            return null;
        
            
//        if (!getMbo().getString("status").equalsIgnoreCase("JOBDONE"))
//        	return null;
        
//    	/*
//    	 *	Loop Additional Check for follow Up WO
//    	 */
//    	 
//    	System.out.println(!getMbo().isNull("notify_dt"));
//    	System.out.println(!getMbo().isNull("REINST_DT"));
//    	System.out.println(!getMbo().isNull("origin_wo"));
//    	
//    	if(!getMbo().isNull("notify_dt") && !getMbo().isNull("REINST_DT") && !getMbo().isNull("origin_wo")){
//    		
//    	System.out.println(getMbo().getDate("REINST_DT").before(getMbo().getDate("notify_dt")));
//    		if(getMbo().getDate("REINST_DT").after(getMbo().getDate("notify_dt"))){	            			
////    		if(getMbo().getDate("notify_dt").after(getMbo().getDate("REINST_DT"))){	            			
//    		}else{
//            	return new MXApplicationException("steworkorder", "FollowUpCMWOLoopReinstatementNotifyDate");
//    		}
//    	}
//            	
        
        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
        
		    
        for (int i=0; i<childrenset.count(); i++)
        {
            WORemote thewo = (WORemote) childrenset.getMbo(i);
//            Object aobj[] = { thewo.getString("wonum") };
            
            
        	System.out.println("wonum children = " + thewo.getString("wonum"));
//        	System.out.println("wonum children status = " + thewo.getString("status"));
//        	System.out.println("wonum children origin_wo = " + !getMbo().isNull("origin_wo"));
//        	System.out.println("wonum children worktype = " + thewo.getString("worktype"));
//        	System.out.println("wonum children problemcode = " + thewo.getString("problemcode"));
//        	System.out.println("wonum children REINST_DT = " + thewo.isNull("REINST_DT"));
        	

    		System.out.println(!getMbo().isNull("notify_dt"));
    		System.out.println(!thewo.isNull("REINST_DT"));
    		System.out.println(!getMbo().isNull("origin_wo"));
    		
//        	/*
//    		System.out.println(!thewo.isNull("REINST_DT"));
//        	 *	Loop Additional Check for follow Up WO
//        	 */
//        	if(thewo.getString("problemcode").equalsIgnoreCase("FAULTY") &&
//        	!getMbo().isNull("notify_dt") && !thewo.isNull("REINST_DT") && !getMbo().isNull("origin_wo")){
//        		
//    		System.out.println(thewo.getDate("REINST_DT").before(getMbo().getDate("notify_dt")));
//        		     
//        		
//        		if(thewo.getDate("REINST_DT").after(getMbo().getDate("notify_dt"))){	     
////        		if(getMbo().getDate("notify_dt").after(thewo.getDate("REINST_DT"))){	            			
//                	
//        		}else{
//        			throw new MXApplicationException("steworkorder", "FollowUpCMWOLoopReinstatementNotifyDate");
//        		}
//        	}
            
                        
            if (thewo.getString("status").equalsIgnoreCase("JOBDONE") &&
            	!getMbo().isNull("origin_wo")	&& thewo.getString("worktype").equalsIgnoreCase("CM"))
            {
            		            	
            	if(thewo.getString("problemcode").equalsIgnoreCase("FAULTY")
            		&& thewo.isNull("REINST_DT") ){            		
                        return new MXApplicationException("steworkorder", "FollowUpCMWOLoopReisntatementDateBlank");
            	}
            }
            
        }
        
        return null;
        
    }
    
    
    
    public MXException followUpCMCloseDL() throws MXException, RemoteException
    {
        // this validation only applies for DL CM
        
        if (getMbo().getString("worktype").equalsIgnoreCase("PM"))
            return null;
                	
        if (getMbo().getString("WOJP1").equalsIgnoreCase("TSTWO") || getMbo().getString("WOJP1").equalsIgnoreCase("TSTWOCON"))
            return null;
        
            
//        if (!getMbo().getString("status").equalsIgnoreCase("CLOSE"))
//        	return null;
        
        
        WOSetRemote childrenset = (WOSetRemote) ((WORemote)getMbo()).getChildren();
        
		    
        for (int i=0; i<childrenset.count(); i++)
        {
            WORemote thewo = (WORemote) childrenset.getMbo(i);
            
        	
//            if (thewo.getString("status").equalsIgnoreCase("CLOSE") &&
//            	!getMbo().isNull("origin_wo")	&& thewo.getString("worktype").equalsIgnoreCase("CM"))

            	if(thewo.getString("problemcode").equalsIgnoreCase("FAULTY")
            		&& thewo.isNull("REINST_DT") ){   
            		        		
                        return new MXApplicationException("steworkorder", "FollowUpCMWOLoopReisntatementDateBlank");
            	}
            	
            	         	
            	if(thewo.getString("problemcode").equalsIgnoreCase("FAULTY")
            		&& thewo.isNull("department") ){ 
            		          		
                        return new MXApplicationException("steworkorder", "FollowUpCMWOLoopDeptBlank");
            	}
            
        }
        
             
        return null;
        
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
    
    protected void resetMboSetBean()
    {
        super.resetMboSetBean();
    }
    
    public synchronized void setValue(int i, String s, String s1)
        throws MXException, RemoteException
    {
        super.setValue(i, s, s1);
    }
    

    public synchronized void setValue(int i, String s, String s1, long l)
        throws MXException, RemoteException
    {     
        super.setValue(i, s, s1, l);
        
        if (getMboSet().getApp().equalsIgnoreCase("TSDWO") && (s.equalsIgnoreCase("intersec_num") || s.equalsIgnoreCase("location")))
        {
            super.save();
            ste.tls.app.workorder.STEWORemote theremote = (ste.tls.app.workorder.STEWORemote) super.getMbo();
            if (theremote.autoCreateTaskWOLoops(theremote, super.getMboSet()))
                updateHasChildren(theremote.getString("wonum"));
        }
    }

    public synchronized boolean generateFollowup()
        throws MXException, RemoteException
    {
        psdi.mbo.MboRemote mboremote = getMbo();
        if(mboremote != null && ((WORemote)mboremote).genFollowUpWo() != null)
        {
            super.currentRow = -1;
            setCurrentRow(super.mboSetRemote.getCurrentPosition());
            return true;
        } else
        {
            return false;
        }
    }
    
    public synchronized boolean autoGenerateFollowupDL()
        throws MXException, RemoteException
    {
    	
        psdi.mbo.MboSetRemote mbosetremote = getMboSet();
        psdi.mbo.MboRemote mboremote = getMbo();
        WORemote theparent = (WORemote) mboremote;
        WORemote thefollowup = null;
        
        boolean to_generate = false;
        boolean rectify_status = true;
        String navmsg = "The following follow up workorders have been created: ";
        
        String super_origin = getSuperOrigin(theparent);
        
        // delete all task workorder that is rectified, problem code not faulty, cause code null
        if (theparent.hasChildren())
        {
            WOSetRemote thechildren = (WOSetRemote) theparent.getChildren();
            for (int i=0; i<thechildren.count(); i++)
            {
                WORemote thechild = (WORemote) thechildren.getMbo(i);
                rectify_status = thechild.getBoolean("rectify_status");
                if (!rectify_status && thechild.getString("problemcode").equalsIgnoreCase("faulty") && !thechild.isNull("tsk_causecode"))
                {
                    to_generate = true;
                    break;
                }
            }
            
            if (to_generate)
            {
                thefollowup = (WORemote) theparent.duplicate();
                thefollowup.setValue("origin_wo", theparent.getString("wonum"), 2L);
                thefollowup.setValue("super_origin", super_origin, 11L);
                thefollowup.setValue("wo10", "N", 2L);
                thefollowup.setValue("WOJP1", "TSDWO", 11L);
                thefollowup.setValue("contract", getString("location.LOOP_MAINT_CTRT"));
                cleanFollowupWODL(thefollowup);
                navmsg = navmsg + " " + thefollowup.getString("wonum");
                thechildren = (WOSetRemote) thefollowup.getChildren();
                for (int i=0; i<thechildren.count(); i++)
                {
                    WORemote thechild = (WORemote) thechildren.getMbo(i);
                    rectify_status = thechild.getBoolean("rectify_status");
                    thechild.setValue("loops_faulty", "Y", 11L);
                    thechild.setValue("WOJP1", "TSDWO", 11L);
                    
                    if (rectify_status || !thechild.getString("problemcode").equalsIgnoreCase("faulty") || thechild.isNull("tsk_causecode"))
                    {
                        System.out.println("delete: " + thechild.getString("wonum"));
                        thechild.delete();
                    }
                }
                
                theparent.setValue("has_fw_wo", true, 2L);
                theparent.setValue("wo10", "N", 2L);
                mbosetremote.save();
                
                Util.showNavBarMessage(getPageContext(), navmsg);
            }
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
    
    public synchronized boolean autoGenerateFollowupTS()
        throws MXException, RemoteException
    {
        if (getString("worktype").equalsIgnoreCase("CM"))
        {
            psdi.mbo.MboSetRemote mbosetremote = getMboSet();
            psdi.mbo.MboRemote mboremote = getMbo();
            WORemote theparent = (WORemote) mboremote;
            WORemote thefollowup = null;
            
            boolean to_generate = false;
            boolean rectify_status = true;
            String navmsg = "The following follow up workorders have been created: ";
            
            String super_origin = getSuperOrigin(theparent);
            
            // delete all task workorder that is rectified, problem code not faulty, cause code null
            if (theparent.hasChildren())
            {
                WOSetRemote thechildren = (WOSetRemote) theparent.getChildren();
                for (int i=0; i<thechildren.count(); i++)
                {
                    WORemote thechild = (WORemote) thechildren.getMbo(i);
                    rectify_status = thechild.getBoolean("rectify_status");
                    if (!rectify_status)
                    {
                        to_generate = true;
                        break;
                    }
                }
                
                if (to_generate)
                {
                    thefollowup = (WORemote) theparent.duplicate();
                    thefollowup.setValue("origin_wo", theparent.getString("wonum"), 2L);
                    thefollowup.setValue("super_origin", super_origin, 11L);
                    thefollowup.setValue("wo10", "N", 2L);
                    
                    cleanFollowupWO(thefollowup);
                    
                    navmsg = navmsg + " " + thefollowup.getString("wonum");
                    thechildren = (WOSetRemote) thefollowup.getChildren();
                    for (int i=0; i<thechildren.count(); i++){
                        WORemote thechild = (WORemote) thechildren.getMbo(i);
                        rectify_status = thechild.getBoolean("rectify_status");

                        if (rectify_status){
                            thechild.delete();
                        }
                    }
                    // set the flag to indicate that the original wo has follow up wo
                    theparent.setValue("has_fw_wo", true, 11L);
                    theparent.setValue("wo10", "N", 2L);
                    mbosetremote.save();
                    
                    Util.showNavBarMessage(getPageContext(), navmsg);
                }
            }

            // set the value of wo10 to "N" so no more follow up WO will be generated
            
            if(mboremote != null && thefollowup != null)
            {
                return true;
            } 
            else
            {
                return false;
            }
            
        }
        else if (getString("worktype").equalsIgnoreCase("PM"))
        {
            psdi.mbo.MboRemote mboremote = getMbo();
            WORemote theorgwo = (WORemote) mboremote;
            WORemote thefollowup = null;
            boolean followup_generated = false;
            String navmsg = "The following follow up workorders have been created: ";
            
            if (theorgwo.hasChildren())
            {
                WOSetRemote thechildren = (WOSetRemote) theorgwo.getChildren();
                
                for (int i=0; i<thechildren.count(); i++)
                {
                    WORemote thechild = (WORemote) thechildren.getMbo(i);
                    if (thechild.getBoolean("to_gen_pm_followup") && thechild.getBoolean("defect_found"))
                    {
                        WORemote followupremote = duplicateChildtoFollowup(thechild, theorgwo.getString("wonum"));
                        navmsg = navmsg + " " + followupremote.getString("wonum");
                        followup_generated = true;
                        updateHasChildren(followupremote.getString("wonum"));
                    }
                }
            }
            
            if (followup_generated)
            {
                setValue("wo10", "N", 2L);
                setValue("has_fw_wo", "Y", 2L);
                theorgwo.getOwnSet().save();
                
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
    
//    private WORemote duplicateChildtoFollowup(WORemote theremote, String theorigin) throws MXException, RemoteException
//    {
//        WOSetRemote thesetremote = (WOSetRemote) getMboSet();
//        
//        WORemote theparent = (WORemote) thesetremote.add();
//        
//        theparent.setValue("WO9","TSTWO");
//        theparent.setValue("WOJP1", "TSTWO");
//        theparent.setValue("LOC_TYP", "JUNCTION");
//        //theparent.setValue("WOPRIORITY", theremote.getString("WOPRIORITY"));
//        theparent.setValue("LOCATION", theremote.getString("LOCATION"));
//        theparent.setValue("REPORTEDBY", theremote.getString("CHANGEBY"));
//        System.out.println("updating reported failurecode 1");
//        theparent.setValue("REPT_FAILURECODE", theremote.getString("REPT_FAILURECODE"), 2L);
//        System.out.println("updating reported failurecode 2");
//        theparent.setValue("REPT_PROBLEMCODE", theremote.getString("REPT_PROBLEMCODE"), 11L);
//        theparent.setValue("DESCRIPTION", theremote.getString("DESCRIPTION"));
//        //theparent.setValue("REPORTDATE", theremote.getDate("REPORTDATE"));
//        theparent.setValue("TASKID_LONGDESCRIPTION", theremote.getString("TASKID_LONGDESCRIPTION"));
//        theparent.setValue("FAULT_DETECT_DT", theremote.getString("FAULT_DETECT_DT"));
//        theparent.setValue("ALARM_ID", theremote.getString("ALARM_ID"));
//        theparent.setValue("REPT_NAM", theremote.getString("REPT_NAM"));
//        theparent.setValue("REPT_DT", theremote.getString("REPT_DT"));
//        theparent.setValue("REPT_CNTCT_NUM", theremote.getString("REPT_CNTCT_NUM"));
//        theparent.setValue("REPT_TYPE", theremote.getString("REPT_TYPE"));
//        theparent.setValue("CSO_NAME", theremote.getString("CSO_NAME"));
//        theparent.setValue("IS_CHARGEABLE", "N");
//        theparent.setValue("RECTIFY_STATUS", "N");
//        theparent.setValue("WORKTYPE","CM");
//        theparent.setValue("IS_VERIFIED_PM", "N", 11L);
//        theparent.setValue("HAS_FW_WO", "N", 11L);
//        theparent.setValue("ENV_COND","OTHERS");
//        theparent.setValue("origin_wo", theorigin, 2L);
//        theparent.setValue("origin_tsk", theremote.getString("wonum"), 2L);
//        theparent.setValue("super_origin", theorigin, 2L);
//        
//        String parentwonum = theparent.getString("wonum");
//        thesetremote.save();
//        
//        WOSetRemote theparentsetremote = (WOSetRemote) theparent.getOwnSet();
//        WO thetask = (WO) theparentsetremote.add();
//        
//        thetask.setValue("WO9","TSTWO");
//        thetask.setValue("WOJP1", "TSTWO");
//        thetask.setValue("IsTask", true, 11L);
//        thetask.setValue("TASKID", 10, 11L);
//        thetask.setValue("PARENT", parentwonum);
//
//        thetask.setValue("RECTIFY_STATUS", "N");
//        thetask.setValue("LOC_TYP", "JUNCTION");
//        thetask.setValue("WOPRIORITY", theparent.getString("WOPRIORITY"));
//        thetask.setValue("LOCATION", theparent.getString("LOCATION"));
//        thetask.setValue("REPORTEDBY", theparent.getString("REPORTEDBY"));
//        System.out.println("updating task reported failure code 1");
//        thetask.setValue("REPT_FAILURECODE", theparent.getString("REPT_FAILURECODE"), 2L);
//        System.out.println("updating task reported failure code 2");
//        thetask.setValue("REPT_PROBLEMCODE", theparent.getString("REPT_PROBLEMCODE"), 11L);
//        thetask.setValue("DESCRIPTION", theparent.getString("DESCRIPTION"));
//        thetask.setValue("REPORTDATE", theparent.getDate("REPORTDATE")); 
//        thetask.setValue("TASKID_LONGDESCRIPTION", theparent.getString("TASKID_LONGDESCRIPTION"));
//        thetask.setValue("FAULT_DETECT_DT", theparent.getString("FAULT_DETECT_DT"));
//        thetask.setValue("ALARM_ID", theparent.getString("ALARM_ID"));
//        thetask.setValue("REPT_NAM", theparent.getString("REPT_NAM"));
//        thetask.setValue("REPT_DT", theparent.getDate("REPT_DT"));
//        thetask.setValue("REPT_CNTCT_NUM", theparent.getString("REPT_CNTCT_NUM"));
//        thetask.setValue("REPT_TYPE", theparent.getString("REPT_TYPE"));
//        thetask.setValue("CSO_NAME", theparent.getString("CSO_NAME"));
//        thetask.setValue("IS_CHARGEABLE","N");
//        thetask.setValue("WORKTYPE","CM");
//        thetask.setValue("IS_VERIFIED_PM", "N", 11L);
//        thetask.setValue("HAS_FW_WO", "N", 11L);
//        thetask.setValue("ENV_COND","OTHERS");
//        thetask.setValue("origin_wo", theorigin, 2L);
//        thetask.setValue("origin_tsk", theremote.getString("wonum"), 2L);
//        thetask.setValue("super_origin", theorigin, 2L);
//        
//        thesetremote.save();
//        
//        return theparent;
//    }
    
    private WORemote duplicateChildtoFollowup(WORemote theremote, String theorigin) throws MXException, RemoteException
    {
    	System.out.println("starting the duplication of child to follow up");
    	

		MboSetRemote thesetremote = MXServer.getMXServer().getMboSet("WORKORDER",getMbo().getUserInfo());
        
        WORemote theparent = (WORemote) thesetremote.add();
        
        theparent.setValue("WO9","TSTWO");
        theparent.setValue("WOJP1", "TSTWO");
        theparent.setValue("LOCATION", theremote.getString("LOCATION"));
        if (!theremote.isNull("EQNUM"))
            theparent.setValue("EQNUM", theremote.getString("EQNUM"));
        theparent.setValue("REPORTEDBY", theremote.getString("CHANGEBY"));
        theparent.setValue("REPT_FAILURECODE", theremote.getString("REPT_FAILURECODE"), 11L);
        theparent.setValue("REPT_PROBLEMCODE", theremote.getString("REPT_PROBLEMCODE"), 11L);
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
        theparent.setValue("wo2", "TSTWO", 11L);
        
        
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
        
        thetask.setValue("WO9","TSTWO");
        thetask.setValue("WOJP1", "TSTWO");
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
        
        
        if (!theparent.isNull("LOCATION")){
	        /*
	         *	Set wo priority
	         */
	        MboSetRemote mbosetremote = MXServer.getMXServer().getMboSet("LOCATIONS",getMbo().getUserInfo());
	        mbosetremote.setWhere("location='"+theparent.getString("LOCATION")+"' and siteid='"+theparent.getString("SITEID")+"'");
	        mbosetremote.reset();
	        
	        if(mbosetremote.count()>0){
	        	MboRemote mboremote = mbosetremote.getMbo(0);
	        
	        
	            if (Integer.parseInt(theparent.getString("wopriority")) < mboremote.getInt("priority")){
	        		thetask.setValue("wopriority", mboremote.getString("priority"));
	        		theparent.setValue("wopriority", mboremote.getString("priority"));  
	            }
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
        thetask.setValue("ENV_COND","OTHERS");
        thetask.setValue("origin_wo", theorigin, 2L);
        thetask.setValue("FDBCK_RESP_DUR", "", 11L);
        thetask.setValue("origin_tsk", theremote.getString("wonum"), 2L);
        thetask.setValue("super_origin", theorigin, 2L);
        thetask.setValue("wo2", "TSTWO", 11L);
        
        theparentsetremote.save();
        
        return theparent;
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
    
    protected boolean isHoliday(java.util.Date theDate) throws MXException, RemoteException
    {
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");
        String theDateDay = sdf1.format(theDate);
        WORemote thewo = (WORemote) getMbo();
        psdi.app.calendar.HolidaySetRemote holidaysetremote = (psdi.app.calendar.HolidaySetRemote) thewo.getMboSet("WO_HOLIDAY");
        for (int i=0; i<holidaysetremote.count(); i++)
        {
            psdi.app.calendar.HolidayRemote holidayremote = (psdi.app.calendar.HolidayRemote) holidaysetremote.getMbo(i);
            java.util.Date holidayDate = holidayremote.getDate("holidaydate");
            
            SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");
            String holidayDateDay = sdf2.format(holidayDate);
            
            if (theDateDay.equals(holidayDateDay))
                return true;
        }
        holidaysetremote.reset();
        return false;
    }
    
    protected boolean isSaturday(java.util.Date theDate) throws MXException, RemoteException
    {
        DateFormat dateformat = new SimpleDateFormat("EEEE");
        String theday = dateformat.format(theDate);
        if (theday.equalsIgnoreCase("saturday"))
            return true;
        return false;
    }
    
    protected boolean isSunday(java.util.Date theDate) throws MXException, RemoteException
    {
        DateFormat dateformat = new SimpleDateFormat("EEEE");
        String theday = dateformat.format(theDate);
        if (theday.equalsIgnoreCase("sunday"))
            return true;
        return false;
    }
    
    protected int getBackDatePeriod(java.util.Date theDate) throws RemoteException, MXException
    {
        int BackDatePeriod = 1;
        theDate = addDay(theDate, -1);
        while (isHoliday(theDate) || isSaturday(theDate) || isSunday(theDate))
        {
            BackDatePeriod = BackDatePeriod + 1;
            theDate = addDay(theDate, -1);
        }
        return BackDatePeriod;
    }
    
    protected java.util.Date addDay(java.util.Date theDate, int Day) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
        thecalendar.add(thecalendar.DATE, Day);
        return thecalendar.getTime();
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
    
    private void cleanFollowupWODL(WORemote thefollowup) throws MXException, RemoteException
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
            //thechild.setValue("failurecode", "", 11L);
            //thechild.setValue("problemcode", "", 11L);
            //thechild.setValue("tsk_causecode", "", 11L);
            //thechild.setValue("tsk_remedycode", "", 11L);
            //thechild.setValue("rmk_ct", "", 11L);
            thechild.setValue("rmk_remedy", "", 11L);
            thechild.setValue("IS_CHARGEABLE", "N", 11L);
            thechild.setValue("cmp_pole_no", "", 11L);
            thechild.setValue("cmp_model", "", 11L);
            thechild.setValue("cmp_type", "", 11L);
            thechild.setValue("cmp_qty_repl", "", 11L);
            thechild.setValue("rmk_chargeable", "", 11L);
        }
    }
}
