
/*
 * STEWO.java
 *
 * Created on December 8, 2004, 3:11 PM
 */

package ste.tls.app.workorder;

import psdi.mbo.*;
import java.rmi.*;
import java.util.*;
import java.util.Date;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.app.po.*;
import psdi.app.labor.*;
import psdi.server.MXServer;
import psdi.util.MXApplicationException;
import psdi.security.*;
import java.sql.*;
import java.text.*;
import psdi.app.failure.*;
import psdi.app.location.*;
import psdi.app.equipment.*;
import psdi.app.system.*;
import oracle.jdbc.driver.*;
import psdi.workflow.*;
import psdi.app.servicecontract.*;
import ste.umh.app.cop.*;

/**
 *
 * @author  henry
 */

public class STEWO extends WO implements STEWORemote
{
    
 	/*
         *      TLS Work Order Class  
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_25 $
 	 *	@CVS $Revision: 1.60 $
 	 *	@Date Modified $Date: 2007/10/18 03:23:09 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEWO.java,v $
 	 *	@Revision History Revision 1.60  2007/10/18 03:23:09  thauhuang
 	 *	@Revision History athau20071018 : PR ID : 003/10/2007 :  Added checking if the contractor information is empty string, it will update the contractor.
 	 *	@Revision History
 	 *	@Revision History Revision 1.59  2007/09/27 02:40:35  thauhuang
 	 *	@Revision History athau20070927 : 1) comment out the set field flag for notify date. Notify date will be editable for maintenance team and non editable for contractor.
 	 *	@Revision History 2) the contractor field only can be auto updated when the TSID changed only in WAPPR status.
 	 *	@Revision History
 	 *	@Revision History Revision 1.58  2007/09/10 02:24:54  thauhuang
 	 *	@Revision History CMT_TL_012 : change the contractor id when the tsid changed. checking done when it is not in workflow and not in COMP status
 	 *	@Revision History
 	 *	@Revision History Revision 1.57  2006/10/25 04:05:15  thauhuang
 	 *	@Revision History athau20061025 : change the contractor ID when the location is changed
 	 *	@Revision History
 	 *	@Revision History Revision 1.56  2006/04/10 09:18:42  adji
 	 *	@Revision History adji20060410: add alarm_close_time to copy field for interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.55  2006/04/10 06:30:50  adji
 	 *	@Revision History adji20060410: added copy field to cso_name,rept_dt,rept_cntct_num,rept_name,contract field from parent to task
 	 *	@Revision History and copy field to failruecode and problemcode from first task to parent
 	 *	@Revision History
 	 *	@Revision History Revision 1.54  2006/01/26 02:39:37  adji
 	 *	@Revision History adji20060125: no checking pm field for act_pm_dt
 	 *	@Revision History
 	 *	@Revision History Revision 1.53  2006/01/25 08:59:26  adji
 	 *	@Revision History adji20060125: updating pm field for act_pm_dt
 	 *	@Revision History
 	 *	@Revision History Revision 1.52  2006/01/25 01:52:11  adji
 	 *	@Revision History adji20060125: updating job completion time and notify date time
 	 *	@Revision History
 	 *	@Revision History Revision 1.51  2006/01/20 10:28:54  adji
 	 *	@Revision History adji20060120: phase 2 loops requirement for loops reinstatement date
 	 *	@Revision History
 	 *	@Revision History Revision 1.50  2006/01/17 14:30:39  adji
 	 *	@Revision History adji20060117: updating changes for DL Road Restriction
 	 *	@Revision History
 	 *	@Revision History Revision 1.49  2006/01/17 02:57:14  adji
 	 *	@Revision History adji20060117: updating follow up cm requirement for DL WO
 	 *	@Revision History
 	 *	@Revision History Revision 1.48  2006/01/12 04:17:19  adji
 	 *	@Revision History adji20060112: added Additional Check for PM WO and Latest reinstatement Date
 	 *	@Revision History
 	 *	@Revision History Revision 1.47  2005/11/28 10:43:34  adji
 	 *	@Revision History adji20051128: Modify
 	 *	@Revision History Actual Response Time = Arrived on Site - Notify Date/ Time
 	 *	@Revision History Actual Down Time = Job Completed - Notify Date/ Time
 	 *	@Revision History
 	 *	@Revision History Revision 1.46  2005/10/05 06:39:55  henry
 	 *	@Revision History henry20051005:
 	 *	@Revision History added setValue for 4 new fields in WO table
 	 *	@Revision History
 	 *	@Revision History Revision 1.45  2005/07/22 09:19:09  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History version update after fault free.
 	 *	@Revision History fixed the problem for WO without route to contractor
 	 *	@Revision History
 	 *	@Revision History Revision 1.44  2005/06/29 00:53:13  henry
 	 *	@Revision History henry20050628:
 	 *	@Revision History added a code to make fault_detect_dt to be readonly on task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.43  2005/06/28 23:48:09  henry
 	 *	@Revision History henry20050628:
 	 *	@Revision History added a code to make fault detected date to be readonly after the WO is
 	 *	@Revision History routed
 	 *	@Revision History
 	 *	@Revision History Revision 1.42  2005/06/22 09:56:34  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    

    
    private String app_indicator = "";
    
    /** Creates a new instance of STEWO */
    public STEWO(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
        // to filter workorder based on TS or LOOP
        if (!inChildSubSet())
        {
            if (ms.getApp() != null){
                if ( ms.getApp().equals("TSTWOPM") || ms.getApp().equals("TSDWOPM") )
                {
                    ms.setWhere("worktype = 'PM' and wo9 = '" + ms.getApp() + "' and siteid = 'TLS'");
                }
                else if (ms.getApp().indexOf("TSTWO") >= 0)
                {
                    ms.setWhere("worktype = 'CM' and wo9 like 'TSTWO%' and siteid = 'TLS'");
                }
                else if (ms.getApp().indexOf("TSDWO") >= 0)
                {
                    ms.setWhere("worktype = 'CM' and wo9 like 'TSDWO%' and siteid = 'TLS'");
                }
//                else
//                {
//                    //throw new MXApplicationException("steworkorder", "STE_ManInpro");
//                    ////System.out.println("error, site id is TLS but application is not");
//                }
            }
        }
        
        setValue("wo1", "LocTypeWO");
        setValue("wo2", "EQtype");
        setValue("wo3", "EnvCondWO");
        setValue("wo4", "Agency");
        setValue("wo6", "FltyStsWO");
        setValue("wo7", "TelcStsWO");
        setValue("wo8", "TelcStsWO");
        
        if (getString("wo9").trim().equalsIgnoreCase(""))
        {
            setValue("wo9", ms.getApp(), 11L);
            app_indicator = ms.getApp();
        }
    }
    
    public void add() throws MXException, RemoteException
    {
        String wo9 = getString("wo9").trim();
        
        
        //if (app_indicator.equalsIgnoreCase("TSTWO"))
        if (wo9.indexOf("TSTWO") >= 0 )
        {
            if(inChildSubSet())
            {
                WO wo = (WO)getOwner();
                setValue("Loc_Typ", wo.getString("Loc_Typ"), 11L);
                setValue("wo9", wo.getString("wo9"), 11L);
                setValue("worktype", wo.getString("worktype"), 11L);
                setValue("location", wo.getString("location"), 11L);
                
                setValue("wojp1", "TSTWO", 11L);
                
                // new YORN fields from phase 2
                setValue("is_downtime", "Y", 11L);
                setValue("is_av_to_ops", "Y", 11L);
                setValue("is_cm_sch", "N", 11L);
                setValue("is_ld", "N", 11L);
				 //setValue("rectify_status", "Y", 11L);
            }
            
            super.add();
            String wonum = getString("wonum");
            setValue("fault_detect_dt", MXServer.getMXServer().getDate(), 11L);
            
            setValue("rept_dt", MXServer.getMXServer().getDate(), 11L);
            setValue("is_chargeable", "N", 11L);
            setValue("Loc_Typ", "JUNCTION", 11L);
            setValue("worktype", "CM", 11L);
            setValue("IS_TELCO_FAULT", "N", 11L);
            setValue("IS_PWGRD_FAULT", "N", 11L);
            setValue("rectify_status", "N", 11L);
            setValue("defect_found", "N", 11L);
            setValue("ROUTE_TO_MTEAM", "N", 11L);
            setValue("LOOPS_FAULTY", "N", 11L);
            setValue("IS_VERIFIED_PM", "N", 11L);
            setValue("HAS_FW_WO", "N", 11L);
            
            setValue("wojp1", "TSTWO", 11L);
            
            // new YORN fields from phase 2
            setValue("is_downtime", "Y", 11L);
            setValue("is_av_to_ops", "Y", 11L);
            setValue("is_cm_sch", "N", 11L);
            setValue("is_ld", "N", 11L);
            
        }
        //else if (app_indicator.equalsIgnoreCase("TSDWO"))
        else if (wo9.indexOf("TSDWO") >= 0)
        {
            if(inChildSubSet())
            {
                WO wo = (WO)getOwner();
                
                setValue("wo9", wo.getString("wo9"), 11L);
                setValue("Loc_Typ", wo.getString("Loc_Typ"), 2L);
                setValue("IS_TELCO_FAULT", "N", 11L);
                setValue("IS_PWGRD_FAULT", "N", 11L);
                setValue("is_chargeable", "N", 11L);
                setValue("rectify_status", "N", 11L);
                setValue("ROUTE_TO_MTEAM", "N", 11L);
                setValue("LOOPS_FAULTY", "Y", 11L);

                setValue("rept_failurecode", wo.getString("rept_failurecode"), 11L);
                setValue("rept_problemcode", wo.getString("rept_problemcode"), 11L);
                setValue("failurecode", wo.getString("rept_failurecode"), 11L);
                setValue("problemcode", wo.getString("rept_problemcode"), 11L);
                setValue("location", wo.getString("location"), 11L);
                
                setValue("wojp1", "TSDWO", 11L);
                
                // new YORN fields from phase 2
                setValue("is_downtime", "Y", 11L);
                setValue("is_av_to_ops", "Y", 11L);
                setValue("is_cm_sch", "N", 11L);
                setValue("is_ld", "N", 11L);
                                        
            
            
                
                
            }
            
                
            super.add();
            String wonum = getString("wonum");
            
            setValue("fault_detect_dt", MXServer.getMXServer().getDate(), 11L);
            setValue("rept_dt", MXServer.getMXServer().getDate(), 11L);
            setValue("is_chargeable", "N", 11L);
            setValue("Loc_Typ", "JUNCTION", 11L);
            setValue("worktype", "CM", 11L);
            setValue("IS_TELCO_FAULT", "N", 11L);
            setValue("IS_PWGRD_FAULT", "N", 11L);
            setValue("rectify_status", "N", 11L);
            setValue("defect_found", "N", 11L);
            setValue("ROUTE_TO_MTEAM", "N", 11L);
            setValue("LOOPS_FAULTY", "N", 11L);
            setValue("failurecode", "LOOP", 11L);
            setValue("IS_VERIFIED_PM", "N", 11L);
            setValue("HAS_FW_WO", "N", 11L);
            setValue("rept_failurecode", "LOOP", 11L);
            setValue("rept_problemcode", "FAULTY", 11L);
            
            setValue("wojp1", "TSDWO", 11L);
            
            // new YORN fields from phase 2
            setValue("is_downtime", "Y", 11L);
            setValue("is_av_to_ops", "Y", 11L);
            setValue("is_cm_sch", "N", 11L);
            setValue("is_ld", "N", 11L);
        }
        else
        {
            if(inChildSubSet())
            {
                WO wo = (WO)getOwner();
                String wo9parent = wo.getString("wo9").trim();
                setValue("Loc_Typ", wo.getString("Loc_Typ"), 2L);
                setValue("IS_TELCO_FAULT", "N", 11L);
                setValue("IS_PWGRD_FAULT", "N", 11L);
                setValue("is_chargeable", "N", 11L);
                setValue("rectify_status", "N", 11L);
                setValue("wo9", wo9parent, 11L);
                setValue("worktype", "CM", 11L);
                setValue("Contract", wo.getString("Contract"), 11L);
                setValue("defect_found", "N", 11L);
                setValue("LOOPS_FAULTY", "N", 11L);
                setValue("ROUTE_TO_MTEAM", "N", 11L);
                setValue("location", wo.getString("location"), 11L);
                
                if (wo9parent.equals("TSDWO") || wo9parent.equals("TSDWOCON"))
                {
                    setValue("Eqpt_Typ", "DETECTOR LOOP", 11L);
                    setValue("failurecode", "LOOP", 11L);
                    //setValue("problemcode", "FAULTY", 11L);
                    setValue("LOOPS_FAULTY", "Y", 11L);
                }
                
                setValue("wojp1", wo.getString("wo9"), 11L);
                
                // new YORN fields from phase 2
                setValue("is_downtime", "Y", 11L);
                setValue("is_av_to_ops", "Y", 11L);
                setValue("is_cm_sch", "N", 11L);
                setValue("is_ld", "N", 11L);
            }
            super.add();

            setValue("fault_detect_dt", MXServer.getMXServer().getDate(), 11L);
            setValue("rept_dt", MXServer.getMXServer().getDate(), 11L);
            setValue("is_chargeable", "N", 11L);
            setValue("worktype", "CM", 11L);
            setValue("IS_TELCO_FAULT", "N", 11L);
            setValue("IS_PWGRD_FAULT", "N", 11L);
            setValue("rectify_status", "N", 11L);
            setValue("defect_found", "N", 11L);
            setValue("ROUTE_TO_MTEAM", "N", 11L);
            setValue("LOOPS_FAULTY", "Y", 11L);
            setValue("IS_VERIFIED_PM", "N", 11L);
            setValue("HAS_FW_WO", "N", 11L);
            
            setValue("wojp1", wo9, 11L);
            
            // new YORN fields from phase 2
            setValue("is_downtime", "Y", 11L);
            setValue("is_av_to_ops", "Y", 11L);
            setValue("is_cm_sch", "N", 11L);
            setValue("is_ld", "N", 11L);
            
            
            
            
        }
        
        
    }

    public void modify() throws MXException, RemoteException
    {
        if ( (isNew() || toBeUpdated() )  && (!getString("status").equalsIgnoreCase("CLOSE")) && (!getString("status").equalsIgnoreCase("CAN")))
        {
            super.modify();

			if (inChildSubSet() )
            {
                WO owner = (WO) getOwner();
                owner.modify();
            }
            
//            if (!isNull("Rept_FailureCode"))
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                else
//                    setValue("wo5", "");
            
//            if (!isNull("tsk_causecode"))
//                setValue("woeq3", getCodefromFailureClass(getString("tsk_causecode").trim(), getString("woeq2") ));
//            else
//                setValue("woeq3", "");
            
            java.util.Date currentDate = new java.util.Date();
            
            String wo9 = getString("wo9").trim();
            String wojp1 = getString("wojp1").trim();
            
            if (wojp1.equalsIgnoreCase("TSTWOPM"))
            //if ( getString("worktype").equalsIgnoreCase("PM") )
            {
                //////System.out.println("modify TSTWOPM");
//                if (!isNull("Rept_FailureCode"))
//                {
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                }
//                else
//                {
//                    setValue("wo5", "");
//                }
            }
            else if ( getString("wojp1").equalsIgnoreCase("TSTWO") || getString("wojp1").equalsIgnoreCase("TSTWOCON") )
            //else if (getString("worktype").equalsIgnoreCase("CM") && !getString("rept_failurecode").equalsIgnoreCase("LOOP"))
            {
                //////System.out.println("bun 1");
                if (!isNull("wopriority") && ( getString("status").equalsIgnoreCase("WAPPR") || getString("status").equalsIgnoreCase("APPR") ) )
                {
                    setDownTimeResponse(getString("wopriority"));
                }
                
                //////System.out.println("bun 2");
                //////System.out.println("modify TSTWO");


//		////////////checking weather conditions	
//    	String sREPTFAILURECODE="",sAckDate="",sArrivedOnSiteDate="",sJobCompletedDate="";
//    	sREPTFAILURECODE = getMboValue("REPT_FAILURECODE").getString();
//
//		if(sREPTFAILURECODE!="" && sREPTFAILURECODE.length()>1)
//			{ 
//			  		 //getMboValue("WEATHER_COND_SUNNY" || "WEATHER_COND_DRIZZ" || "WEATHER_COND_RAIN" || "WEATHER_COND_HRAIN" || "WEATHER_COND_LIGHT" ).setRequired(true);  
//				  
//				 String sunny=  getMboValue("WEATHER_COND_SUNNY").getString();
//				 String drizz=  getMboValue("WEATHER_COND_DRIZZ").getString();
//				 String rain=  getMboValue("WEATHER_COND_RAIN").getString();
//				 String hrain=  getMboValue("WEATHER_COND_HRAIN").getString();
//				 String light=  getMboValue("WEATHER_COND_LIGHT").getString();
//				if ((sunny=="N" || sunny.equals("N")) && (drizz=="N" || drizz.equals("N")) && (rain=="N" || rain.equals("N")) && (hrain=="N" || hrain.equals("N")) && (light=="N" || light.equals("N")))
//				{
//					 throw new MXApplicationException("workorder", "Please Select any one of the Weather Conditions in Contractors Report");
//				}
//			}		
//        
//         ////////////completed weather conditions       
                
                if ( !isNull("man_inprg_tm") && !isNull("notify_dt") )
                {
                    Date man_inprg_tm = getDate("man_inprg_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("response_dur", response_dur);
                }
                
				
                //////System.out.println("bun 3");
                // The date when CT route WO back to MT
                // To fulfill form 29 SN 30: Submission Date/Time (by UMH System).
                String status = getString("status");
                if (isNull("rept_fdbck_dt"))
                    if (status.equalsIgnoreCase("JOBDONE") || status.equalsIgnoreCase("FLTFOUND") 
                        || status.equalsIgnoreCase("WEOT") || status.equalsIgnoreCase("PENDING")) 
                    {
                        setValue("REPT_FDBCK_DT", new java.util.Date(), 11L);
                    }
                
                //////System.out.println("bun 4");
                if (!isNull("rept_fdbck_dt") && !isNull("notify_dt"))
                {
                    java.util.Date rept_fdbck_dt = getDate("rept_fdbck_dt");
                    java.util.Date notify_dt = getDate("notify_dt");
                    
                    //long HolWeekendDur = (long) calculateHolidayWeekendDuration(notify_dt, rept_fdbck_dt, 0);
                    //long HolWeekendDur = 0;
                    int HolWeekendDur = getHolidayPeriod(rept_fdbck_dt, notify_dt) * 24;
                    
                    long rept_fdbck_dt_long = rept_fdbck_dt.getTime();
                    long notify_dt_long = notify_dt.getTime();
                    
                    double feedback_resp_dur = (double) ( (rept_fdbck_dt_long - notify_dt_long) / 1000.00 / 60.00 / 60.00) - (HolWeekendDur);
                    
                    setValue("FDBCK_RESP_DUR", feedback_resp_dur, 11L);
                }
                 
				 

				if (!isNull("MAN_FINAL_TM") && !isNull("notify_dt"))
                {
                    java.util.Date MAN_FINAL_TM = getDate("MAN_FINAL_TM");
                    java.util.Date notify_dt = getDate("notify_dt");
                    
                    //long HolWeekendDur = (long) calculateHolidayWeekendDuration(notify_dt, rept_fdbck_dt, 0);
                    //long HolWeekendDur = 0;
                    int HolWeekendDur = getHolidayPeriod(MAN_FINAL_TM, notify_dt) * 24;
                    
                    long MAN_FINAL_TM_long = MAN_FINAL_TM.getTime();
                    long notify_dt_long = notify_dt.getTime();
                    
                    double final_resp_dur = (double) ( (MAN_FINAL_TM_long - notify_dt_long) / 1000.00 / 60.00 / 60.00);
                    
                    setValue("FINAL_RESP_TM", final_resp_dur, 11L);
                }
				else {
						setValue("FINAL_RESP_TM", 0, 11L);
				}
                  
				   if (!isNull("man_inprg_tm") && !isNull("notify_dt"))
                {
                    java.util.Date man_inprg_tm = getDate("man_inprg_tm");
                    java.util.Date notify_dt = getDate("notify_dt");
                    
                    //long HolWeekendDur = (long) calculateHolidayWeekendDuration(notify_dt, rept_fdbck_dt, 0);
                    //long HolWeekendDur = 0;
                    int HolWeekendDur = getHolidayPeriod(man_inprg_tm, notify_dt) * 24;
                    
                    long man_inprg_tm_long = man_inprg_tm.getTime();
                    long notify_dt_long = notify_dt.getTime();
                    
                    double final_resp_dur = (double) ( (man_inprg_tm_long - notify_dt_long) / 1000.00 / 60.00 / 60.00);
                   
                    setValue("INITIAL_RESP_TM", final_resp_dur, 11L);
                }
				else {
						setValue("INITIAL_RESP_TM", 0, 11L);
				}
                //////System.out.println("bun 5");
                
                if ( !isNull("man_jobdone_tm") && !isNull("notify_dt") )
                {
                    Date man_jobdone_tm = getDate("man_jobdone_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_jobdone_tm.getTime() - notify_dt.getTime();
                    double down_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("down_dur", down_dur);
                }
            
                //////System.out.println("bun 6");
//                if (!isNull("Rept_FailureCode"))
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                else
//                    setValue("wo5", "");
                
//                if (!isNull("tsk_causecode"))
//                    setValue("woeq3", getCodefromFailureClass(getString("tsk_causecode").trim(), getString("woeq2") ));
//                else
//                    setValue("woeq3", "");
                
                if (!isNull("location"))
                {
                    if (!getBoolean("location.disabled"))
                    {
                        setValue("Intersec_Num", getString("location.intersec_num"), 11L);
                        setValue("loc_desc", getString("location.description"), 11L);
                        if (!isNull("location.parent"))
                        {
                            setValue("loc_region", getString("location.parent"), 11L);
                            setValue("loc_division", getDivision(getString("loc_region").trim()), 11L);
                        }
                    }
                }
                
				 MboSetRemote mbosetremote1 = getMboSet("CHILDREN");
                    int j = 0;
                    for(WO wo = (WO)mbosetremote1.getMbo(j); wo != null; wo = (WO)mbosetremote1.getMbo(j))
                    {
                        try
                        {
							//System.out.println("Inside Modify");
                         wo.setValue("WEATHER_COND_SUNNY", getString("WEATHER_COND_SUNNY"),11L);
						wo.setValue("WEATHER_COND_DRIZZ", getString("WEATHER_COND_DRIZZ"),11L);
						wo.setValue("WEATHER_COND_RAIN",getString("WEATHER_COND_RAIN"),11L);
						wo.setValue("WEATHER_COND_HRAIN", getString("WEATHER_COND_HRAIN"),11L);
						wo.setValue("WEATHER_COND_LIGHT", getString("WEATHER_COND_LIGHT"),11L);
						wo.setValue("WEATHER_COND_THUND", getString("WEATHER_COND_THUND"),11L);
                        }
                        catch(Throwable throwable) { }
                        j++;
                    }
				

                //////System.out.println("bun 7");
                if (!isNull("contract"))
                {
                    setValue("phone", getString("Contract.SERV_COMP.Phone"), 11L);
                    setValue("ass_contractor", getString("contract.vendor"), 11L);
                    MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;
                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                        try
                        {
                            wo.setValue("contract", getString("contract"));
                        }
                        catch(Throwable throwable) { }
                        i++;
                    }
                }
                else
                {
                    setValue("phone", "", 11L);
                }
            
                //////System.out.println("bun 8");
            }
            else if ( getString("wojp1").equalsIgnoreCase("TSDWO") || getString("wojp1").equalsIgnoreCase("TSDWOCON") )
            //else if (getString("worktype").equalsIgnoreCase("CM") && getString("rept_failurecode").equals("LOOP"))
            {
            	
            	
                if (!isNull("wopriority") && !getString("status").equalsIgnoreCase("CLOSE") )
                    setDownTimeResponse(getString("wopriority"));
                
                //////System.out.println("modify TSDWO");
                if (!isNull("man_inprg_tm") && !isNull("notify_dt"))
                {
                    Date man_inprg_tm = getDate("man_inprg_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("INITIAL_RESP_TM", response_dur);
                }
                
                // The date when CT route WO back to MT
                // To fulfill form 29 SN 30: Submission Date/Time (by UMH System).
                String status = getString("status");
                if (isNull("rept_fdbck_dt"))
                    if (status.equalsIgnoreCase("JOBDONE") || status.equalsIgnoreCase("FLTFOUND") 
                        || status.equalsIgnoreCase("WEOT") || status.equalsIgnoreCase("PENDING")) 
                    {
                        setValue("REPT_FDBCK_DT", new java.util.Date(), 11L);
                    }
                
                if ( !isNull("man_jobdone_tm") && !isNull("notify_dt") )
                {
                    Date man_jobdone_tm = getDate("man_jobdone_tm");
                    Date notify_dt = getDate("notify_dt");
                    if (man_jobdone_tm.after(notify_dt))
                    {
                        long totalhours = man_jobdone_tm.getTime() - notify_dt.getTime();
                        double down_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                        setValue("down_dur", down_dur);
                    }
                }
                
//                if (!isNull("Rept_FailureCode"))
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                else
//                    setValue("wo5", "");
                
                if (!isNull("location"))
                {
                    if (!getBoolean("location.disabled"))
                    {
                        String s1 = getString("Location.Intersec_Num");
                        setValue("loc_desc", getString("location.description"), 11L);
                        setValue("Intersec_Num", s1, 11L);
                        if (!isNull("location.parent"))
                        {
                            setValue("loc_region", getString("location.parent"), 11L);
                            setValue("loc_division", getDivision(getString("loc_region").trim()), 11L);
                        }
                    }
                }
                
                if (!isNull("rept_fdbck_dt") && !isNull("notify_dt"))
                {
                    java.util.Date rept_fdbck_dt = getDate("rept_fdbck_dt");
                    java.util.Date notify_dt = getDate("notify_dt");
                    
                    //long HolWeekendDur = (long) calculateHolidayWeekendDuration(notify_dt, rept_fdbck_dt, 0);
                    int HolWeekendDur = getHolidayPeriod(rept_fdbck_dt, notify_dt) * 24;
                    
                    long rept_fdbck_dt_long = rept_fdbck_dt.getTime();
                    long notify_dt_long = notify_dt.getTime();
                    
                    double feedback_resp_dur = (double) ( (rept_fdbck_dt_long - notify_dt_long) / 1000.00 / 60.00 / 60.00) - (HolWeekendDur);
                    
                    setValue("FDBCK_RESP_DUR", feedback_resp_dur, 11L);
                }
                
                if (!isNull("contract")){
                    setValue("phone", getString("Contract.SERV_COMP.Phone"), 11L);
                    setValue("ass_contractor", getString("contract.vendor"), 11L);
                    MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;
                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                        try
                        {
                            wo.setValue("contract", getString("contract"));
                        }
                        catch(Throwable throwable) { }
                        i++;
                    }
                }
                else{
                    setValue("phone", "", 11L);
                }
                
                
                /*
                 *	Set the blank data for the child with current WO date and department
                 */
                
	            if (!inChildSubSet())
	            {
	            	
//	            	/*
//	            	 *	Loop Additional Check for follow Up WO
//	            	 */
//	            	if(!isNull("notify_dt") && !isNull("REINST_DT") && !isNull("origin_wo")){
//	            		if(getDate("REINST_DT").before(getDate("notify_dt"))){
////	            		if(getDate("notify_dt").after(getDate("REINST_DT"))){	            			
//                        	throw new MXApplicationException("steworkorder", "FollowUpCMWOLoopReinstatementNotifyDate");
//	            		}
//	            	}
            	
	                MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;
                    String department = getString("department");
					setValue("loopdepartment", department, 11L);
                    java.util.Date reinstatementDate = getDate("REINST_DT");
                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                        try
                        {

                    	if(wo.isNull("REINST_DT")){
                    		wo.setValue("REINST_DT", reinstatementDate);
							//wo.setValue("LASTREPAIRDT", reinstatementDate);
                    	}
                    	if(wo.isNull("department")){
                            wo.setValue("department", department);
                    	}
                    	
                        	}
                        catch(Throwable throwable){}
                        
//                    	/*
//		            	 *	Loop Additional Check for follow Up WO
//		            	 */
//		            	if(!isNull("notify_dt") && !wo.isNull("REINST_DT") && !isNull("origin_wo")){
//		            		if(wo.getDate("REINST_DT").before(getDate("notify_dt"))){
////		            		if(getDate("notify_dt").after(wo.getDate("REINST_DT"))){	            			
//	                        	throw new MXApplicationException("steworkorder", "FollowUpCMWOLoopReinstatementNotifyDate");
//		            		}
//		            	}
                        
                        i++;
                    }
	            }
	            	
                /*
                 *	Get Latest Reinstatement Date from task WO if all is not empty
                 */
                
                
	            if (!inChildSubSet() && !isNew())
	            {
	                MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;
                    boolean dirtyDate = false;
                    java.util.Date latestReinstatementDate = null;
                    java.util.Date jobCompletedWO = null;
                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                    	if(wo.isNull("REINST_DT") && wo.getString("problemcode").equalsIgnoreCase("FAULTY")){
                    		dirtyDate=true;
                    		break;
                    	}else{
                    		if(wo.getString("problemcode").equalsIgnoreCase("FAULTY")){
                    			if(i==0 || latestReinstatementDate==null){
	                    			latestReinstatementDate=wo.getDate("REINST_DT");
	                    		}
	                    		else{
	                    			if(latestReinstatementDate!=null && latestReinstatementDate.before(wo.getDate("REINST_DT"))){
	                    				latestReinstatementDate=wo.getDate("REINST_DT");
	                    			}
	                    		}

                    		}
                    	}
                    	
                    	if(!wo.isNull("REINST_DT") && wo.getString("problemcode").equalsIgnoreCase("FAULTY")){
                    		
                    		
                    		if(wo.getString("problemcode").equalsIgnoreCase("FAULTY")){
                    			if(i==0 || jobCompletedWO==null){
	                    			jobCompletedWO=wo.getDate("REINST_DT");
	                    		}
	                    		else{
	                    			if(jobCompletedWO!=null && jobCompletedWO.before(wo.getDate("REINST_DT"))){
	                    				jobCompletedWO=wo.getDate("REINST_DT");
	                    			}
	                    		}

                    		}
                    		
                    		
                    	}
                    	
                        try
                        {
                            wo.setValue("contract", getString("contract"));
                        }
                        catch(Throwable throwable){}
                        i++;
                    }
                    if(!dirtyDate && latestReinstatementDate!=null){
                    	setValue("LTST_REINST_DT",latestReinstatementDate,11L);
                    	
                    }else{
                    	setValue("LTST_REINST_DT","",11L);
                    }
                    
                    if(!isNull("origin_wo"))
                		setValue("man_jobdone_tm",jobCompletedWO,11L);
                    
                    
	            }
                
                
                
                
                
            }
            
            
            
            
        }
    }
    
    public void save() throws MXException, RemoteException
    {
        String wo9 = getString("wo9").trim();
        String wojp1 = getString("wojp1").trim();
		//String status = getString("status").trim();
        //if (getString("worktype").equalsIgnoreCase("CM") && !getString("rept_failurecode").equalsIgnoreCase("LOOP"))
        //if (wo9.indexOf("TSTWO") >= 0)
        if (wojp1.equalsIgnoreCase("TSTWO") || wojp1.equalsIgnoreCase("TSTWOCON") )
        {
			if(!getString("status").trim().equalsIgnoreCase("WAPPR") && !getString("status").trim().equalsIgnoreCase("ACK") && !getString("status").trim().equalsIgnoreCase("APPR") 
				&& !getString("status").trim().equalsIgnoreCase("INPRG") && !getString("status").trim().equalsIgnoreCase("EOT") && !getString("status").trim().equalsIgnoreCase("WEOT") && !getString("status").trim().equalsIgnoreCase("RJEOT") && !getString("status").trim().equalsIgnoreCase("CAN"))
			if(getString("WEATHER_COND_SUNNY").equals("N") && getString("WEATHER_COND_DRIZZ").equals("N") && getString("WEATHER_COND_RAIN").equals("N") && getString("WEATHER_COND_HRAIN").equals("N") && getString("WEATHER_COND_LIGHT").equals("N") && getString("WEATHER_COND_THUND").equals("N") )
				{	
					/*System.out.println(" INSIDE YES CONDITIONS");
					getMboValue("WEATHER_COND_SUNNY").setRequired(true);
					getMboValue("WEATHER_COND_DRIZZ").setRequired(true);
					getMboValue("WEATHER_COND_RAIN").setRequired(true);
					getMboValue("WEATHER_COND_HRAIN").setRequired(true);
					getMboValue("WEATHER_COND_THUND").setRequired(true);
					getMboValue("WEATHER_COND_LIGHT").setRequired(true);*/
					throw new MXApplicationException("", "Please select atleast one weather condition.");
				}
					
            //////System.out.println("sardin 1");
            if ( ( toBeAdded() || toBeUpdated() ) && (!getBoolean("HistoryFlag")) )
            {
                //////System.out.println("sardin 2");
                if (isNull("wopriority"))
                {
                    String priority = getWorkPriorityfromFailureLocation();
                    setValue("wopriority", priority, 11L);
                }
                
                //////System.out.println("sardin 3");
//                if (getString("Contract").equals(""))
//                {
					if(getString("Contract").equals("") || getString("status").trim().equalsIgnoreCase("WAPPR")){
						String contract = getContractWO();
				                    if (contract.equals("conflict"))
				                        throw new MXApplicationException("steworkorder", "STE_ContractExpired");
				                    else
				                        setValue("contract", contract);
					}
                    
//                }
//				if(!isNull("notify_dt")){
//					
//					Date notify_dt = getDate("notify_dt");
//		            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
//		            
//		            Calendar thecalendar1 = new GregorianCalendar();
//		            thecalendar1.setTime(notify_dt);
//		            thecalendar1.add(thecalendar1.HOUR, getInt("allow_down_tm"));
//		            setValue("targcompdate", thecalendar1.getTime());
//		            
//		            Calendar thecalendar2 = new GregorianCalendar();
//		            thecalendar2.setTime(notify_dt); 
//		            
//		            double allow_resp_tm = 60.00 * getDouble("allow_resp_tm");
//		            
//		            thecalendar2.add(thecalendar2.MINUTE, (int)allow_resp_tm);
//		            
//		            setValue("targ_resp_dt", thecalendar2.getTime());
//		            
//		            java.util.Date targ_rept_fdbck_dt = addDay(notify_dt, 1);
//		            int HolidayandWeekend = getHolidayPeriod(targ_rept_fdbck_dt, targ_rept_fdbck_dt) * 24;
//		            targ_rept_fdbck_dt = addDay(targ_rept_fdbck_dt, HolidayandWeekend/24);
//		            setValue("targ_rept_fdbck_dt", targ_rept_fdbck_dt, 11L); 
//					
//				}
                
                //////System.out.println("sardin 4");
                if (inChildSubSet())
                {
					 
                    WO wo = (WO)getOwner();
                    if (isNull("contract"))
                        setValue("contract", wo.getString("contract"));
						
                    if (isNull("worktype"))
                        setValue("worktype", wo.getString("worktype"));
                        
                    
                        /*
                         *	Copy Field for Interface Data
                         */
						
                        setValue("location", wo.getString("location"),11L);
                        setValue("CTRT_LTA_OFFICER", wo.getString("CTRT_LTA_OFFICER"),11L);
                        setValue("cso_name", wo.getString("cso_name"),11L);
                        setValue("rept_dt", wo.getDate("rept_dt"),11L);
                        setValue("rept_cntct_num", wo.getString("rept_cntct_num"),11L);
                        setValue("rept_nam", wo.getString("rept_nam"),11L);
                        setValue("contract", wo.getString("contract"),11L);
                        setValue("alarm_close_time", wo.getDate("alarm_close_time"),11L);
						setValue("WEATHER_COND_SUNNY", wo.getString("WEATHER_COND_SUNNY"),11L);
						setValue("WEATHER_COND_DRIZZ", wo.getString("WEATHER_COND_DRIZZ"),11L);
						setValue("WEATHER_COND_RAIN", wo.getString("WEATHER_COND_RAIN"),11L);
						setValue("WEATHER_COND_HRAIN", wo.getString("WEATHER_COND_HRAIN"),11L);
						setValue("WEATHER_COND_LIGHT", wo.getString("WEATHER_COND_LIGHT"),11L);
						setValue("WEATHER_COND_THUND", wo.getString("WEATHER_COND_THUND"),11L);
						
	            
                }




                    if (!inChildSubSet())
                    {
                    	MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    	if(mbosetremote.count()>0){
                    		MboRemote mboremote = mbosetremote.getMbo(0);
							 
                    		if(mboremote!=null){
                    			
                        		setValue("failurecode", mboremote.getString("failurecode"),11L);
                        		setValue("problemcode", mboremote.getString("problemcode"),11L);
                    			
                    		}
                    	}
                    }
                    
					                
                
                
                //////System.out.println("sardin 5");
                if (isNull("dlp_info"))
                    setValue("DLP_Info", getDLPInfo().trim(), 11L);
            
                //////System.out.println("sardin 6");
            }
            
            
        }
        //else if (getString("worktype").equalsIgnoreCase("CM") && getString("rept_failurecode").equals("LOOP"))
        //else if (wo9.indexOf("TSDWO") >= 0)
        else if (wojp1.equalsIgnoreCase("TSDWO") || wojp1.equalsIgnoreCase("TSDWOCON"))
        {
            //////System.out.println("save TSDWO");
            
            
//            if (getString("worktype").equalsIgnoreCase("CM") && inChildSubSet() &&
//            	getString("status").equalsIgnoreCase("CLOSE") && !isNull("parent") && !isNull("origin_wo")) {
//            	
//                    WO wo = (WO)getOwner();
//            	if(wo.getString("problemcode").equalsIgnoreCase("FAULTY")
//            		&& wo.isNull("department") ){            		
//                        throw new MXApplicationException("steworkorder", "FollowUpCMWOLoopDeptBlank");
//            	}
//            	
//            	if(wo.getString("problemcode").equalsIgnoreCase("FAULTY")
//            		&& wo.isNull("REINST_DT") ){            		
//                        throw new MXApplicationException("steworkorder", "FollowUpCMWOLoopReisntatementDateBlank");
//            	}
//            }
                
                
            if ( ( toBeAdded() || toBeUpdated() ) && (!getBoolean("HistoryFlag")) )
            {
            		
                if (getString("status").equalsIgnoreCase("APPR") && !inChildSubSet() &&
                getString("worktype").equalsIgnoreCase("CM") && isNull("parent") && !isNull("origin_wo")
            		){
            			////System.out.println("modifying the to repair");
            				////System.out.println("modifying the to repair == " + getString("description").indexOf("To Repair ")) ;
            				
            		if(getString("description").indexOf("To Repair ")==-1){
            			setValue("description","To Repair " + getString("description"));
            			}
                }
                
                if (isNull("wopriority"))
                {
                    String priority = getWorkPriorityfromFailureLocation();
                    setValue("wopriority", priority, 11L);
                }
                
//                if (!isNull("wopriority"))
//                    setDownTimeResponse(getString("wopriority"));
                
                if (getString("Contract").equals(""))
                {
                    String contract = getContractWO();
                    if (contract.equals("conflict"))
                        throw new MXApplicationException("steworkorder", "STE_ContractExpired");
                    else
                        setValue("contract", contract);
                }
                
                

                    if (!inChildSubSet())
                    {
                    	MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    	if(mbosetremote.count()>0){
                    		MboRemote mboremote = mbosetremote.getMbo(0);
                    		if(mboremote!=null){
                    			
                        		setValue("failurecode", mboremote.getString("failurecode"),11L);
                        		setValue("problemcode", mboremote.getString("problemcode"),11L);
                    			
                    		}
                    	}
                    }
                    
                
                if (inChildSubSet())
                {
                    WO wo = (WO)getOwner();
                    if (isNull("contract"))
                        setValue("contract", wo.getString("contract"));
                    if (isNull("worktype"))
                        setValue("worktype", wo.getString("worktype"));
                    
                    
                        /*
                         *	Copy Field for Interface Data
                         */
                        
                        setValue("CTRT_LTA_OFFICER", wo.getString("CTRT_LTA_OFFICER"),11L);
                        setValue("cso_name", wo.getString("cso_name"),11L);
                        setValue("rept_dt", wo.getDate("rept_dt"),11L);
                        setValue("rept_cntct_num", wo.getString("rept_cntct_num"),11L);
                        setValue("rept_nam", wo.getString("rept_nam"),11L);
                        setValue("contract", wo.getString("contract"),11L);
                        setValue("alarm_close_time", wo.getDate("alarm_close_time"),11L);

                         
                    if(toBeAdded()){
//			            ////System.out.println("adding tsd wo list for =" + wo.getString("wonum"));
//			            ////System.out.println("deparment =" + wo.getString("department"));
//			            ////System.out.println("reinstatement date =" + wo.getString("REINST_DT"));
			            /*
			             *	Get Reinstatement Date and Department from Parent WO
			             */
			            if(!wo.isNull("department") && isNull("department"))
			            setValue("department", wo.getString("department"), 11L);
			            if(!wo.isNull("REINST_DT") && isNull("REINST_DT"))
			            setValue("REINST_DT", wo.getDate("REINST_DT"), 11L);
                    }
                    
                    
                    
                    
                     
                }
                
                if(isNull("dlp_info"))
                    setValue("DLP_Info", getDLPInfo().trim(), 11L);
                    
                    
                    
//                if(!inChildSubSet() && !isNull("LTST_REINST_DT")){
//            		/*
//                	 *	Check with the location latest date 
//                	 */
//                	 
//					MboSetRemote mbosetremote = MXServer.getMXServer().getMboSet("LOCATIONS",getUserInfo());
//					mbosetremote.setWhere("location='"+getString("location")+"' and siteid='"+getString("siteid")+"'");
//    				mbosetremote.reset();
//    				if(mbosetremote.count()>0){
//    					
//    					MboRemote mboremote = mbosetremote.getMbo(0);
//    					if(mboremote.isNull("LTST_REINST_DT")){
//    						
//    						mboremote.setValue("LTST_REINST_DT",getDate("LTST_REINST_DT"),11L);
//    					}else{
//    						
//        					if(mboremote.getDate("LTST_REINST_DT").before(getDate("LTST_REINST_DT"))){
//        						
//	        					mboremote.setValue("LTST_REINST_DT",getDate("LTST_REINST_DT"),11L);
//	        					
//        					}
//    					}
//    					
//    					mbosetremote.save();
//    				}
//                }
                
                 
        				
        				
                
            }
        }
        //else if ( getString("worktype").equalsIgnoreCase("PM") )
        //else if(wo9.indexOf("TSDWOPM") >= 0 || wo9.indexOf("TSTWOPM") >= 0 )
        else if (getString("worktype").equalsIgnoreCase("PM"))
        {
            if (toBeAdded() || toBeUpdated())
                {
                    if (!getBoolean("HistoryFlag"))
                    {

						if (!isNull("ACT_COMP_DT") && !isNull("ACT_PM_DT"))
                {
                    java.util.Date ACT_COMP_DT = getDate("ACT_COMP_DT");
                    java.util.Date ACT_PM_DT = getDate("ACT_PM_DT");
                    
                    //long HolWeekendDur = (long) calculateHolidayWeekendDuration(notify_dt, rept_fdbck_dt, 0);
                    //long HolWeekendDur = 0;
                    int HolWeekendDur = getHolidayPeriod(ACT_COMP_DT, ACT_PM_DT) * 24;
                    
                    long ACT_COMP_DT_long = ACT_COMP_DT.getTime();
                    long ACT_PM_DT_long = ACT_PM_DT.getTime();
                    
                    double act_comp_dur = (double) ( (ACT_COMP_DT_long - ACT_PM_DT_long) / 1000.00 / 60.00 / 60.00) ;
                    
                    setValue("ACT_PM_DUR", act_comp_dur, 11L);
                }
				else {
						setValue("ACT_PM_DUR", 0, 11L);
				}
                    	
//	                    if (inChildSubSet())
//	                    {
//	                    	
//	                    	if(getBoolean("defect_found")){
//	                    		/*
//	                    		 *	Check for reported problem code and failure class
//	                    		 */
//            					Object aobj[] = { getString("wonum") };
//	                        	if(isNull("rept_failurecode")){	                        		
//                        			throw new MXApplicationException("ste_custom", "PMWOReportedFailureCode", aobj);
//	                        	}
//	                    		 
//	                    		 
//	                    	}
//	                    	
//	                        WO wo = (WO)getOwner();
//	                        
////	                        || wo.getString("status").equalsIgnoreCase("FLTFOUND")
//	                        
//	                        if(wo.getString("status").equalsIgnoreCase("JOBDONE") ){
//	                        	
//            					Object aobj[] = { getString("wonum") };
//	                        	if(isNull("act_pm_dt")){	                        		
//                        			throw new MXApplicationException("ste_custom", "PMWOActualServiceCompDate", aobj);
//	                        	}
//	                        }
//                    	}
                    	
                    	
                    	
                    		
                    }
                    
                    
                    	
                }
        }
        
        
        super.save();
        
        
//        if (!isNull("Rept_FailureCode"))
//        {
//            FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
//            failurelistsetremote.setWhere("failurecode='" + getString("Rept_FailureCode") + "' and parent is null");
//            FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
//            failurelistsetremote.reset();
//            if (getString("worktype").trim().equals("CM") && !getString("status").equalsIgnoreCase("WAPPR") && failurelistremote.getString("to_itpt").equalsIgnoreCase("Y")){
//                WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
//                ste.umh.app.workorder.MAXSendWO.SendWO(woremote,failurelistsetremote);
//            }
//        }
        
        //////System.out.println("sardin 7");
        if (!isNull("Rept_FailureCode") && !inChildSubSet())
        {
            //////System.out.println("sardin 8");
            FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
            failurelistsetremote.setWhere("failurecode='" + getString("Rept_FailureCode") + "'");
            FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
            failurelistsetremote.reset();
            //////System.out.println("sardin 9");
            if (getString("worktype").trim().equals("CM") && !getString("status").equalsIgnoreCase("WAPPR") && failurelistremote.getString("to_itpt").equalsIgnoreCase("Y"))
            {
                WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
                String status = woremote.getString("status");
                //////System.out.println("sardin 10");
//                ////System.out.println("------------------------");
//                ////System.out.println("I am sending you the parent: " + woremote.getString("wonum"));
                ste.umh.app.workorder.MAXSendWO.SendWO(woremote, failurelistsetremote, status);
                //////System.out.println("sardin 11");
                if (woremote.hasChildren())
                {
                    WOSetRemote childrensetremote = (WOSetRemote) woremote.getChildren();
                    for (int i = 0; i<childrensetremote.count(); i++)
                    {
                        WORemote childrenremote = (WORemote) childrensetremote.getMbo(i);
//                        ////System.out.println("and the child: " + childrenremote.getString("wonum"));
                        ste.umh.app.workorder.MAXSendWO.SendWO(childrenremote, failurelistsetremote, status);
                    }
                }
                //////System.out.println("sardin 12");
            }
        }
        
    }
    
    public WOSetRemote getSimilarWorkOrders() throws MXException, RemoteException
    {
        return null;
    }
    
    public WOSetRemote getSimilarWorkOrders2() throws MXException, RemoteException
    {
        if (!getInternalStatus().trim().equals("WAPPR"))
            return null;
        if(isNull("Rept_FailureCode"))
            return null;
        boolean flag = getMboServer().getMaxVar().getBoolean("SHOWDUPATLOC", getUserInfo());
        boolean flag1 = getMboServer().getMaxVar().getBoolean("SHOWDUPWITHEQ", getUserInfo());
        if(!flag && !flag1)
            return null;
        boolean flag2 = flag && !isNull("location");
        boolean flag3 = flag1 && !isNull("eqnum");
        if(!flag2 && !flag3)
            return null;
        String as[] = { "CLOSE", "CAN", "COMP", "WAPPR" };
		 //String as[] = { "CLOSE", "CAN", "COMP" };
        String s = getTranslator().toExternalList("WOSTATUS", as);
        String s1 = "status not in (" + s + ") and rept_failurecode = :rept_failurecode ";
        String s2;
        if(flag2 && flag3)
            s2 = "and (eqnum = :eqnum and location = :location) ";
        else
        if(flag2)
            s2 = "and location = :location";
        else
            s2 = "and eqnum = :eqnum";
        String s3 = s1 + s2 + " and wonum !=:wonum";
        WO wo = this;
        s3 = s3 + " and WORKTYPE = 'CM' ";
        String querydate = " and istask = 'Y' and ReportDate > (to_date ('" + calculateDate_String() + "', 'yyyy/mm/dd HH24:MI:SS'))";
        s3 = s3 + querydate;
        return (WOSetRemote)wo.getMboSet("$similarWOs", "WORKORDER", s3);
    }
    
    public WFActionSetRemote initiateWorkflow(java.lang.String memo) throws RemoteException, MXException
    {
        if (getString("status").equalsIgnoreCase("APPR"))
        {
            if (isNull("notify_dt"))
            {
                setValue("notify_dt", MXServer.getMXServer().getDate(), 11L);
            }
        
            Date notify_dt = getDate("notify_dt");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            
            Calendar thecalendar1 = new GregorianCalendar();
            thecalendar1.setTime(notify_dt);

			double allow_down_tm = getDouble("allow_down_tm");
            int minute = new Double((allow_down_tm * 60) % 60).intValue();

            thecalendar1.add(thecalendar1.HOUR, getInt("allow_down_tm"));
			if (minute > 0)
			{
				thecalendar1.add(thecalendar1.MINUTE, minute);
			}
            setValue("targcompdate", thecalendar1.getTime());
            
            Calendar thecalendar2 = new GregorianCalendar();
            thecalendar2.setTime(notify_dt); 
            
            double allow_resp_tm = 60.00 * getDouble("allow_resp_tm");
            
            thecalendar2.add(thecalendar2.MINUTE, (int)allow_resp_tm);
            
            setValue("targ_resp_dt", thecalendar2.getTime());
            
            java.util.Date targ_rept_fdbck_dt = addDay(notify_dt, 1);
            int HolidayandWeekend = getHolidayPeriod(targ_rept_fdbck_dt, targ_rept_fdbck_dt) * 24;
            targ_rept_fdbck_dt = addDay(targ_rept_fdbck_dt, HolidayandWeekend/24);
            setValue("targ_rept_fdbck_dt", targ_rept_fdbck_dt, 11L);                    
        
        }
        return super.initiateWorkflow(memo);
    }
    
    protected String getDLPInfo() throws RemoteException, MXException
    {
        String LED_Info = "";
        String POLE_Info = "";
        String CTLR_Info = "";
        String ASPECT_Info = "";
        String Junc_Info = "";
        
        java.util.Date fault_detect_dt = getDate("fault_detect_dt");
        
        if (!isNull("location.LED_DLP_END_DT"))
            if (fault_detect_dt.before(getDate("location.LED_DLP_END_DT")))
                LED_Info = "LED in DLP till " + getDate("location.LED_DLP_END_DT") + 
                " by " + getString("location.LED_INSTL_CTRTR") + "\n";
//                LED_Info = "LED in DLP till " + getDate("location.LED_DLP_END_DT") + 
//                " by " + getContractorfromContract(getString("location.LED_INSTL_CTRT")) + "\n";

        if (!isNull("location.POLE_DLP_END_DT"))
            if (fault_detect_dt.before(getDate("location.POLE_DLP_END_DT")))
                POLE_Info = "POLE in DLP till " + getDate("location.POLE_DLP_END_DT") +
                    " by " + getString("location.POLE_INSTL_CTRTR") + "\n";
//                POLE_Info = "POLE in DLP till " + getDate("location.POLE_DLP_END_DT") +
//                    " by " + getContractorfromContract(getString("location.POLE_INSTL_CTRT")) + "\n";

        if (!isNull("location.CTLR_DLP_END_DT"))
            if (fault_detect_dt.before(getDate("location.CTLR_DLP_END_DT")))
                CTLR_Info = "CONTROLLER in DLP till " + getDate("location.CTLR_DLP_END_DT") + 
                    " by " + getString("location.CTLR_INSTL_CTRTR") + "\n";
//                CTLR_Info = "CONTROLLER in DLP till " + getDate("location.CTLR_DLP_END_DT") + 
//                    " by " + getContractorfromContract(getString("location.CTLR_INSTL_CTRT")) + "\n";

        if (!isNull("location.ASP_DLP_END_DT"))
            if (fault_detect_dt.before(getDate("location.ASP_DLP_END_DT")))
                ASPECT_Info = "ASPECT in DLP till " + getDate("location.ASP_DLP_END_DT") + 
                    " by " + getString("location.ASP_INSTL_CTRTR") + "\n";
//                ASPECT_Info = "ASPECT in DLP till " + getDate("location.ASP_DLP_END_DT") + 
//                    " by " + getContractorfromContract(getString("location.ASP_INSTL_CTRT")) + "\n";
        
        if (!isNull("location.DLP_END_DT"))
            if (fault_detect_dt.before(getDate("location.DLP_END_DT")))
                Junc_Info = "JUNCTION in DLP till " + getDate("location.DLP_END_DT") + 
                    " by " + getString("location.INSTL_CTRTR");
        
        String DLP_Info = LED_Info + POLE_Info + CTLR_Info + ASPECT_Info + Junc_Info;
        
        return DLP_Info;
        //return "";
    }
    
    protected String getContractorfromContract(String contract) throws RemoteException, MXException
    {
        if (!contract.equalsIgnoreCase(""))
        {
            ServiceContractSetRemote thesetremote = (ServiceContractSetRemote) getMboSet("WO_CTRT");
            thesetremote.setWhere("contract = '" + contract + "'");
            thesetremote.reset();
            ServiceContractRemote theremote = (ServiceContractRemote) thesetremote.getMbo(0);
            return theremote.getString("vendor");
        }
        return null;
    }
    
    public boolean autoCreateTaskWOLoops(WORemote thewo, MboSetRemote mbosetremote) throws MXException, RemoteException
    {
        String location = getString("location");
        EquipmentSetRemote equipmentsetremote = (EquipmentSetRemote) getMboSet("WO_WOEquipment");
        equipmentsetremote.setWhere("Location = '" + location + "'");
        equipmentsetremote.setOrderBy("EqNum");
        int taskid = 0;
        boolean created = false;
        for (int i=0; i<equipmentsetremote.count(); i++)
        {
            taskid = taskid + 10;
            EquipmentRemote equipmentremote = (EquipmentRemote) equipmentsetremote.getMbo(i);
            if (!equipmentremote.getBoolean("disabled"))
            {
                MboRemote mboremote = (MboRemote) mbosetremote.add();
                mboremote.setValue("WO9","TSDWO");
                mboremote.setValue("WOJP1", "TSDWO");
                mboremote.setValue("PARENT", thewo.getString("wonum"));
                mboremote.setValue("TASKID", taskid, 11L);
                mboremote.setValue("RECTIFY_STATUS", "N");
                mboremote.setValue("IsTask", true, 11L);
                mboremote.setValue("LOC_TYP", "JUNCTION");
                mboremote.setValue("location", equipmentremote.getString("location"));
                mboremote.setValue("Eqpt_Typ", "DETECTOR LOOP", 11L);
                mboremote.setValue("eqnum", equipmentremote.getString("eqnum"));
                mboremote.setValue("WOPRIORITY", thewo.getString("WOPRIORITY"));
                mboremote.setValue("REPORTEDBY", thewo.getString("REPORTEDBY"));
                mboremote.setValue("REPT_FAILURECODE", thewo.getString("REPT_FAILURECODE"), 11L);
                mboremote.setValue("REPT_PROBLEMCODE", thewo.getString("REPT_PROBLEMCODE"), 11L);
                mboremote.setValue("DESCRIPTION", thewo.getString("DESCRIPTION"));
                mboremote.setValue("REPORTDATE", thewo.getDate("REPORTDATE")); 
                mboremote.setValue("TASKID_LONGDESCRIPTION", thewo.getString("TASKID_LONGDESCRIPTION"));
                mboremote.setValue("FAULT_DETECT_DT", thewo.getString("FAULT_DETECT_DT"));
                mboremote.setValue("ALARM_ID", thewo.getString("ALARM_ID"));
                mboremote.setValue("REPT_NAM", thewo.getString("REPT_NAM"));
                mboremote.setValue("REPT_DT", thewo.getDate("REPT_DT"));
                mboremote.setValue("REPT_CNTCT_NUM", thewo.getString("REPT_CNTCT_NUM"));
                mboremote.setValue("REPT_TYPE", thewo.getString("REPT_TYPE"));
                mboremote.setValue("CSO_NAME", thewo.getString("CSO_NAME"));
                mboremote.setValue("IS_CHARGEABLE","N");
                mboremote.setValue("WORKTYPE","CM");
                mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
                mboremote.setValue("HAS_FW_WO", "N", 11L);
                mboremote.setValue("ENV_COND","OTHERS");
                
                ////System.out.println("New fault has been created on loop no: " + equipmentremote.getString("eqnum"));
                
                mbosetremote.save();
                created = true;
            }
        }
        return created;
    }
    
    public void deleteTaskWOLoops(WORemote thewo) throws MXException, RemoteException
    {
        WOSetRemote thetaskswo = (WOSetRemote) thewo.getChildren();
        for (int i=0; i<thetaskswo.count(); i++)
        {
            WORemote thetask = (WORemote) thetaskswo.getMbo(i);
            if (!thetask.getBoolean("Loops_Faulty"))
                thetask.delete(i);
        }
        thetaskswo.save();
    }
    
    protected String getDivision(String region) throws MXException, RemoteException
    {
        LocationSetRemote thesetremote = (LocationSetRemote) getMboSet("WO_REGION");
        LocationRemote theremote = (LocationRemote) thesetremote.getMbo(0);
        return theremote.getString("parent");
    }
    
    protected String getCodefromFailureClass(String failurecode, String theparent) throws MXException, RemoteException
    {
        String thecode = "";
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
        if (theparent != "")
            failurelistsetremote.setWhere("failurecode='" + failurecode + "' and parent = '" + theparent + "'");
        else
            failurelistsetremote.setWhere("failurecode='" + failurecode + "'");
        failurelistsetremote.reset();
        FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
        thecode = String.valueOf(failurelistremote.getInt("failurelist"));
        return thecode;
    }
    
    protected java.util.Date addDay(java.util.Date theDate, int Day) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
        thecalendar.add(thecalendar.DATE, Day);
        return thecalendar.getTime();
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
    
    protected String getContractWO() throws MXException, RemoteException
    {
        String contract = "";
        EquipmentSetRemote equipmentsetremote = (EquipmentSetRemote) getMboSet("WO_WOEquipment");
        String EqNum = getString("EqNum").trim();
        LocationSetRemote locationsetremote = (LocationSetRemote) getMboSet("WO_WOLocation");
        String Location = getString("Location").trim();
        String Rept_FailureCode = getString("rept_failurecode").trim();
        
        if (!Location.equals("")){
            locationsetremote.setWhere("Location='" + Location + "'");
            contract = getContractfromLocation(locationsetremote, Location, Rept_FailureCode);
        }
        
        locationsetremote.reset();
        
        return contract;
    }
    
    protected String getContractfromLocation(LocationSetRemote locationsetremote, String Location,
        String Rept_FailureCode) throws MXException, RemoteException
    {
        LocationRemote locationremote = (LocationRemote) locationsetremote.getMbo(0);
        
        if (Rept_FailureCode.equalsIgnoreCase("LED")){
            return locationremote.getString("LED_MAINT_CTRT");
        }
        else if (Rept_FailureCode.equalsIgnoreCase("POLES")){
            return locationremote.getString("POLE_MAINT_CTRT");
        }
        else if (Rept_FailureCode.equalsIgnoreCase("CONTL")){
            return locationremote.getString("CTLR_MAINT_CTRT");
        }
        else if (Rept_FailureCode.indexOf("PB") != -1 ){
            return locationremote.getString("POLE_MAINT_CTRT");
        }
        else if (Rept_FailureCode.indexOf("ASPECT") != -1 ){
            return locationremote.getString("POLE_MAINT_CTRT");
        }
        else
            return locationremote.getString("MAINT_CTRT");
    }
    
    protected String getWorkPriorityfromFailureLocation() throws MXException, RemoteException
    {
        String priority = "";
		String chk="";
        int problem_priority = 2;
        int location_priority = 2;
		int problempriority=2;
		int vippriority =3;
        if (!isNull("Rept_ProblemCode"))
        {
            FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
            failurelistsetremote.setWhere("failurecode='" + getString("Rept_ProblemCode") + "'");
            FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
            problem_priority = Integer.parseInt(failurelistremote.getString("priority").trim());
			System.out.println("Problem prio : "+problem_priority);
        }
        if (!isNull("location"))
        {
            LocationSetRemote locationsetremote = (LocationSetRemote) getMboSet("WO_WOLocation");
            locationsetremote.setWhere("location='" + getString("Location") + "'");
            LocationRemote locationremote = (LocationRemote) locationsetremote.getMbo(0);
            location_priority = Integer.parseInt(locationremote.getString("priority").trim());
			System.out.println("Location prio : "+location_priority);
			String vip =locationremote.getString("is_vip").trim();
			String prio= locationremote.getString("is_priority").trim();
			if(vip.equals("Y") && prio.equals("Y"))
			chk="Y";
			System.out.println("Location Chk : "+chk);
        }

		if(chk=="Y" && (!isNull("Rept_ProblemCode")) && (problem_priority > location_priority))
			priority= String.valueOf(vippriority);			 
        else if (problem_priority > location_priority)
            priority = String.valueOf(problem_priority);		
        else
            priority = String.valueOf(location_priority);
		
        
        return priority;
    }
    
    protected void setDownTimeResponse(String priority) throws MXException, RemoteException
    {   
        //if (isNull("allow_down_tm"))
            setValue("Allow_Down_Tm", getString("WO_WOPRIORITY.DWNTIME"));
        //if (isNull("allow_resp_tm"))
            setValue("Allow_Resp_Tm", getString("WO_WOPRIORITY.RESP_TM"));
    }
    
    private String calculateDate_String() throws MXException, RemoteException
    {
        int duration = 0;
        int dayhours = 1;
        
        duration = getMboServer().getMaxVar().getInt("DUPLI_DURATION", getUserInfo());
        dayhours = getMboServer().getMaxVar().getInt("DUPLI_DAYHOURS", getUserInfo());
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date thedate = getDate("ReportDate");
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(thedate);
        thecalendar.add(thecalendar.DATE, -(duration/dayhours));
        String querydate = sdf.format(thecalendar.getTime());
        
        return querydate;
    }
    
    private int getHolidayPeriod(java.util.Date endDate, java.util.Date startDate) throws RemoteException, MXException
    {
        int BackDatePeriod = 0;
        
        if (isHoliday(endDate) || isSaturday(endDate) || isSunday(endDate))
        {
            if (isSaturday(endDate))
            {
                BackDatePeriod = BackDatePeriod + 2;
                endDate = addDay(endDate, -2);
            }
            else
            {
                BackDatePeriod = BackDatePeriod + 1;
                endDate = addDay(endDate, -1);
            }
        }
        else
            endDate = addDay(endDate, -1);
        
        while (endDate.after(startDate))
        {
            if (isHoliday(endDate) || isSaturday(endDate) || isSunday(endDate))
            {
                BackDatePeriod = BackDatePeriod + 1;
            }
            endDate = addDay(endDate, -1);
            
        }
        return BackDatePeriod;
    }
    
    protected int calculateHolidayWeekendDuration (java.util.Date theDate, java.util.Date maxDate, int duration) throws MXException, RemoteException
    {
        if (isHoliday(theDate) && isSunday(theDate) && theDate.before(maxDate))
        {
            duration = duration + 48;
            theDate = addDay(theDate, 2);
            calculateHolidayWeekendDuration(theDate, maxDate, duration);
        }
        else if (isHoliday(theDate) && theDate.before(maxDate))
        {
            duration = duration + 24;
            theDate = addDay(theDate, 1);
            calculateHolidayWeekendDuration(theDate, maxDate, duration);
        }
        else if ( ( isSaturday(theDate) || isSunday(theDate)) && theDate.before(maxDate) )
        {
            duration = duration + 24;
            theDate = addDay(theDate, 1);
            calculateHolidayWeekendDuration(theDate, maxDate, duration);
        }
        else if (theDate.before(maxDate))
        {
            duration = duration + 0;
            theDate = addDay(theDate, 1);
            calculateHolidayWeekendDuration(theDate, maxDate, duration);
        }
        else
        {
            return duration;
        }
        
        return calculateHolidayWeekendDuration(theDate, maxDate, duration);
    }
    
    protected boolean isHoliday(java.util.Date theDate) throws MXException, RemoteException
    {
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");
        String theDateDay = sdf1.format(theDate);

        psdi.app.calendar.HolidaySetRemote holidaysetremote = (psdi.app.calendar.HolidaySetRemote) getMboSet("WO_HOLIDAY");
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
    
    public void createCOP() throws MXException, RemoteException
    {
        COPSetRemote copsetremote = (COPSetRemote) getMboSet("WO_COP");
        COPRemote copremote = (COPRemote) copsetremote.add();
        
        //copremote.generateAutoKey();
        copremote.setValue("pay_id", MXServer.getMXServer().getDate().toString(), 11L);
        copremote.setValue("JMS_APPR", "OUTSTANDING", 11L);
        copremote.setValue("WONUM", getString("WONUM"), 11L);
        copremote.setValue("CHANGE_BY", getUserInfo().getUserName(), 11L);
        copremote.setValue("CHANGE_DATE", MXServer.getMXServer().getDate(), 11L);
        copsetremote.save();
    }
    
    public void init()
        throws MXException
    {
        super.init();
        try{
            if (isRecordInWorkflow())
            {
            	/*
            	 *	Changed by athau 20070920 : Comment out the set field flag for notify date. Notify date will be editable for 
            	 *	maintenance team and non editable for contractor.
            	 */
//                setFieldFlag("notify_dt", 7L, true);
                setFieldFlag("wopriority", 7L, true);
                if (!isNull("contract"))
                    setFieldFlag("contract", 7L, true);
                setFieldFlag("fault_detect_dt", 7L, true);
            }
            
            if (inChildSubSet())
                if (getParentMbo().isRecordInWorkflow())				
                    setFieldFlag("fault_detect_dt", 7L, true);
			            
					          
        }
        catch (RemoteException re)
        {
            
        }
    }
    
	protected void setFieldEditibilityFlags() throws MXException, RemoteException
    {
		if (getString("worktype").equalsIgnoreCase("CM"))
        {
					if (getString("wojp1").equalsIgnoreCase("TSTWO") || getString("wojp1").equalsIgnoreCase("TSTWOCON"))
			{
					 if (getString("status").trim().equalsIgnoreCase("JOBDONE"))
						{		
							 if(inChildSubSet())
							 {
								WO wo = (WO)getOwner();
								 setValue("rectify_status", "Y", 11L);
							}
						    setValue("rectify_status","Y",11L);						   			
					}
			}
		}
	}

    public void getLocForEq()
        throws MXException, RemoteException
    {
        if (!isNull("eqnum"))
        {
            String s = getString("equipment.location");
            if(s != null && !s.equals(""))
            {
                MboRemote mboremote = getMboSet("EQUIPMENT").getMbo(0);
                LocationRemote locationremote = (LocationRemote)mboremote.getMboSet("LOCATION").getMbo(0);
                if(locationremote != null && !locationremote.isInventory())
                    if(isNull("Location"))
                        setValue("location", s, 2L);
                    else
                    if(!s.equals(getString("Location")))
                    {
                        Object aobj[] = {
                            s
                        };
                        //((WOSet)getThisMboSet()).addWarning(new MXApplicationException("workorder", "EqChangeLoc", aobj));
                        throw new MXApplicationException("steworkorder", "STE_novalidlocequipment", aobj);
                    }
            }
        }
    }
    
    public void applyEqLoc()
        throws MXException, RemoteException
    {
        if (inChildSubSet())
        {
            if (!isNull("eqnum"))
            {
//                if (!isNull("eqnum") && !isNull("location"))
//                {
//                    if (!getString("equipment.location").equalsIgnoreCase(getString("location")))
//                        ////System.out.println("test test");
//                        //throw new MXApplicationException("workorder", "LocChangeEq");
//                }
                if (isNull("rept_failurecode"))
                    setValue("rept_failurecode", getString("equipment.failurecode"));
            }   
        }
    }
}
