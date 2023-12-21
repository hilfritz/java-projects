/*
 * STEWO.java
 *
 * Created on December 8, 2004, 3:11 PM
 */
package ste.emas.app.workorder;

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
import psdi.workflow.*;
import psdi.jsp.util.Util;

/**
 *
 * @author  henry
 */
public class STEWO extends WO implements STEWORemote 
{
 	/*
         *      EMAS Work Order Class 
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_32 $
 	 *	@CVS $Revision: 1.43 $
 	 *	@Date Modified $Date: 2009/03/19 08:56:24 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEWO.java,v $
 	 *	@Revision History Revision 1.43  2009/03/19 08:56:24  thauhuang
 	 *	@Revision History athau20090319 : VO 014_11_2009 : added calculation of is in PM duration
 	 *	@Revision History
 	 *	@Revision History Revision 1.42  2009/01/06 02:49:17  thauhuang
 	 *	@Revision History athau20090106 : amended update_dur to store in hours
 	 *	@Revision History
 	 *	@Revision History Revision 1.41  2009/01/05 03:02:02  thauhuang
 	 *	@Revision History athau20090105 : Fault ID - 009/12/2008 : added EOTDATE, JOBDONEDATE and UPDATE_DUR fields. This is to enable the EMAS Fault Report to pick up the field directly instead of querying the WOSTATUS table. this will improve the query time.
 	 *	@Revision History
 	 *	@Revision History Revision 1.40  2008/04/24 02:31:55  thauhuang
 	 *	@Revision History athau20080424 : CR 009/07/2008 Default the value for the Reporting Party to OPERATION
 	 *	@Revision History
 	 *	@Revision History Revision 1.39  2006/10/25 03:08:48  thauhuang
 	 *	@Revision History athau20061025 : added comparison of equipment priority and failure code priority. work order priority will be whichever is the hightest.
 	 *	@Revision History
 	 *	@Revision History Revision 1.38  2006/06/06 04:41:41  thauhuang
 	 *	@Revision History athau20060606 : change the condition of the status if it is jobdone or fltfound, then check the manual acknowlegded, arrived on site and jobdone date/time, failure class and problem code must not be null.
 	 *	@Revision History
 	 *	@Revision History Revision 1.37  2006/05/19 07:27:13  adji
 	 *	@Revision History adji20060519: update additional check on arrive on site, acknowledgement and job completion date for status JOBDONE and FAULTFOUND
 	 *	@Revision History
 	 *	@Revision History Revision 1.36  2006/05/16 12:18:49  adji
 	 *	@Revision History adji200605016: added additional check for arrived on site,job completed and acknowledge date/time for status jobdone and faultfound
 	 *	@Revision History
 	 *	@Revision History Revision 1.35  2006/05/16 08:42:51  adji
 	 *	@Revision History adji200605016: remove 72 hours duplication check period for duplication check method
 	 *	@Revision History
 	 *	@Revision History Revision 1.34  2006/05/16 08:40:07  adji
 	 *	@Revision History adji200605016: additional check for status JOBDONE and FLTFOUND to check for failurecode,problemcode
 	 *	@Revision History
 	 *	@Revision History Revision 1.33  2006/04/10 09:16:09  adji
 	 *	@Revision History adji20060410: add alarm_close_time to copy field for interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.32  2006/04/10 06:20:58  adji
 	 *	@Revision History adji20060410: added copy field to cso_name,rept_dt,rept_cntct_num,rept_name,contract field from parent to task
 	 *	@Revision History and copy field to failruecode and problemcode from first task to parent
 	 *	@Revision History
 	 *	@Revision History Revision 1.31  2006/01/11 05:17:14  adji
 	 *	@Revision History adji20060111: modify contract from equipment to take installation contractor if
 	 *	@Revision History fault detected date equals to equipment dlp end date
 	 *	@Revision History
 	 *	@Revision History Revision 1.30  2005/12/15 05:08:02  adji
 	 *	@Revision History adji20051215: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.29  2005/10/05 06:35:45  henry
 	 *	@Revision History henry20051005:
 	 *	@Revision History added setValue for 4 new fields in WO table
 	 *	@Revision History
 	 *	@Revision History Revision 1.28  2005/07/22 09:21:40  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History version update after fault free.
 	 *	@Revision History fixed the problem for WO without route to contractor
 	 *	@Revision History fixed the problem when deleting the eqnum from task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.27  2005/07/22 09:15:11  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History version update after fault free.
 	 *	@Revision History fixed the problem when deleting an equipment id from task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.26  2005/06/29 00:47:18  henry
 	 *	@Revision History henry20050628:
 	 *	@Revision History added a code to make fault_detect_dt to be readonly on task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.25  2005/06/28 23:44:42  henry
 	 *	@Revision History henry20050628:
 	 *	@Revision History added a code to make fault detected date to be readonly after the WO is
 	 *	@Revision History routed
 	 *	@Revision History
 	 *	@Revision History Revision 1.24  2005/06/22 09:41:24  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */        
    public STEWO(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
        if (!inChildSubSet() && ms.getApp() != null)
        {
            if (ms.getApp().equalsIgnoreCase("EMWO"))
                ms.setWhere("worktype='CM'");
            else if (ms.getApp().equalsIgnoreCase("EMWOPM"))
                ms.setWhere("worktype='PM'");
        }
        
        // set variables for lookup
        setValue("wo1", "Loctype");
        setValue("wo3", "EnvCondWO");
        setValue("wo4", "Agency");
        setValue("wo6", "FltyStsWO");
        setValue("wo7", "TelcStsWO");
        setValue("wo8", "TelcStsWO");
        
        if (getString("wo2").equals(""))
        {
            setValue("wo2", ms.getApp(), 11L);
        }
    }
    
    public void add() throws MXException, RemoteException
    {
        setValue("fault_detect_dt", MXServer.getMXServer().getDate(), 11L);
        setValue("is_chargeable", "N", 11L);
        setValue("worktype", "CM", 11L);
        setValue("IS_TELCO_FAULT", "N", 11L);
        setValue("IS_PWGRD_FAULT", "N", 11L);
        setValue("rectify_status", "N", 11L);
        setValue("defect_found", "N", 11L);
        setValue("ROUTE_TO_MTEAM", "N", 11L);
        setValue("LOOPS_FAULTY", "N", 11L);
        setValue("IS_DLP", "N", 11L);
        setValue("IS_VERIFIED_PM", "N", 11L);
        setValue("HAS_FW_WO", "N", 11L);
        
        // new YORN fields from phase 2
        setValue("is_downtime", "Y", 11L);
        setValue("is_av_to_ops", "Y", 11L);
        setValue("is_cm_sch", "N", 11L);
        setValue("is_ld", "N", 11L);
        //setValue("env_cond", "OTHERS", 11L);
        setValue("REPT_TYPE", "OPERATION", 11L);
        setValue("IS_PM_WITHIN_RANGE", "N", 11L);
        
        super.add();
        
        if(inChildSubSet())
        {
            WO wo = (WO)getOwner();
            setValue("wo2", wo.getString("wo2"));
            setValue("fault_detect_dt", wo.getDate("fault_detect_dt"), 11L);
            setValue("is_chargeable", "N", 11L);
            setValue("worktype", "CM", 11L);
            setValue("IS_TELCO_FAULT", "N", 11L);
            setValue("IS_PWGRD_FAULT", "N", 11L);
            setValue("rectify_status", "N", 11L);
            setValue("defect_found", "N", 11L);
            setValue("ROUTE_TO_MTEAM", "N", 11L);
            setValue("LOOPS_FAULTY", "N", 11L);
            setValue("IS_DLP", "N", 11L);
            setValue("IS_VERIFIED_PM", "N", 11L);
            setValue("HAS_FW_WO", "N", 11L);
            
            setValue("eqnum", "", 11L);
            setValue("eqpt_typ", "", 11L);
            setValue("loc_typ", "", 11L);
            setValue("location", "", 11L);
            setValue("rept_failurecode", "", 11L);
            setValue("rept_problemcode", "", 11L);
            setValue("rmk_mt", "", 11L);
            
            // new YORN fields from phase 2
            setValue("is_downtime", "Y", 11L);
            setValue("is_av_to_ops", "Y", 11L);
            setValue("is_cm_sch", "N", 11L);
            setValue("is_ld", "N", 11L);
        	setValue("IS_PM_WITHIN_RANGE", "N", 11L);            
        	//setValue("env_cond", "", 11L);

        }
        
    }
    
    public void modify() throws MXException, RemoteException
    {
        if (isNew() || toBeUpdated()  && (!getString("status").equalsIgnoreCase("CLOSE")))
        {
            super.modify();
            if (inChildSubSet())
            {
                WO owner = (WO) getOwner();
                owner.modify();
            }
            String wo2 = getString("wo2").trim();
            // for CM
            if (getString("worktype").trim().equalsIgnoreCase("CM"))
            {
//                if (!isNull("eot_prop_dt") && !isNull("targcompdate"))
//                {
//                    Date theeotdate = getDate("EOT_PROP_DT");
//                    Date thetargcompdate = getDate("TARGCOMPDATE");
//                    long totaldays = theeotdate.getTime() - thetargcompdate.getTime();
//                    double extensionduration = (double) totaldays / 1000 / 60 / 60 / 24;
//                    setValue("EOT_DUR_DAY", extensionduration);
//                }
                
                if (!isNull("wopriority") && !getString("status").equalsIgnoreCase("CLOSE") )
                    setDownTimeResponse(getString("wopriority"));
                
               /* if (!isNull("eot_dur_day") && !isNull("targcompdate"))
                {
//                    Date eot_prop_dt = addDay(getDate("targcompdate"), getInt("eot_dur_day"));
                    
                    Date eot_prop_dt = addDayFloat(getDate("targcompdate"), getFloat("eot_dur_day"));
                    
                    
                    //int holidayperiod = getHolidayPeriod(eot_prop_dt, getDate("targcompdate")) ;
                    //eot_prop_dt = addDay(eot_prop_dt, holidayperiod);
                    setValue("EOT_PROP_DT", eot_prop_dt);
                }
                else
                    setValue("EOT_PROP_DT", ""); */


				// Set Proposed Completion Date/Time based on Initial Extension Period
                if (!isNull("INITIAL_EOT_DUR_DA") && !isNull("targcompdate"))
                {
                    Date INITIAL_EOT_PROP_D = addDayFloat1(getDate("targcompdate"), getFloat("INITIAL_EOT_DUR_DA"));
                    setValue("INITIAL_EOT_PROP_D", INITIAL_EOT_PROP_D);
                }
                else
                    setValue("INITIAL_EOT_PROP_D", "");

				// Set Proposed Completion Date/Time based on Second Extension Period
                if (!isNull("SECOND_EOT_DUR_DAY") && !isNull("targcompdate"))
                {
                    Date SECOND_EOT_PROP_DT = addDayFloat2(getDate("targcompdate"), getFloat("SECOND_EOT_DUR_DAY"));
                    setValue("SECOND_EOT_PROP_DT", SECOND_EOT_PROP_DT);
                }
                else
                    setValue("SECOND_EOT_PROP_DT", "");

				// Set Proposed Completion Date/Time based on Final Extension Period
                if (!isNull("FINAL_EOT_DUR_DAY") && !isNull("targcompdate"))
                {
                    Date FINAL_EOT_PROP_DT = addDayFloat3(getDate("targcompdate"), getFloat("FINAL_EOT_DUR_DAY"));
                    setValue("FINAL_EOT_PROP_DT", FINAL_EOT_PROP_DT);
                }
                else
                    setValue("FINAL_EOT_PROP_DT", "");

                if (!isNull("man_jobdone_tm") && !isNull("notify_dt"))
                {
                    Date manjobdate = getDate("man_jobdone_tm");
                    Date notify_dt = getDate("notify_dt");
                    
                    long totaldays = manjobdate.getTime() - notify_dt.getTime(); // miliseconds
                    
                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
                    setValue("total_down_tm", total_down_tm);
                    setValue("down_dur", total_down_tm);
                    
                    double allow_down_tm = getDouble("allow_down_tm");
                    if (total_down_tm > allow_down_tm ) {
                        setValue("is_chargeable", "Y", 11L);
					}
                }
                
                if ( !isNull("man_inprg_tm") && !isNull("notify_dt") )
                {
                    Date man_inprg_tm = getDate("man_inprg_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("response_dur", response_dur);

					double allow_resp_tm = getDouble("allow_resp_tm");
                    if (response_dur > allow_resp_tm) {
                        setValue("is_chargeable", "Y", 11L);
                    }
                }
                
//                if (getString("status").equalsIgnoreCase("comp"))
//                {
//                    System.out.println("cat 1");
//                    Date compdate = getDate("statusdate");
//                    System.out.println("cat 2");
//                    Date notify_dt = getDate("notify_dt");
//                    System.out.println("cat 3");
//                    long totaldays = compdate.getTime() - notify_dt.getTime();
//                    System.out.println("cat 4");
//                    double total_comp_tm = (double) totaldays / 1000 / 60 / 60 / 24;
//                    System.out.println("cat 6");
//                    setValue("total_comp_tm", total_comp_tm);
//                    System.out.println("cat 7");
//                }

				if( getString("status").equalsIgnoreCase("EOT") ){
					//Date eotStatusDate = new Date();
					setValue("eotdate",getDate("statusdate") );
					System.out.println("getString(eotdate) " + getString("eotdate"));
				}


				if( getString("status").equalsIgnoreCase("JOBDONE") && !isNull("notify_dt") ){
					Date jobdoneStatusDate = getDate("statusdate") ;
					Date notify_dt = getDate("notify_dt");
					setValue("jobdonedate",jobdoneStatusDate );
					System.out.println("getString(jobdonedate) " + getString("jobdonedate"));
					
					long totaltime = jobdoneStatusDate.getTime() - notify_dt.getTime();
					double update_dur = (double) totaltime / 1000 / 60 / 60;
					setValue("UPDATE_DUR", update_dur);
					
					MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;

                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                        try
                        {
                            wo.setValue("UPDATE_DUR", getString("update_dur"));
                            wo.setValue("jobdonedate", getString("jobdonedate"));
                        }
                        catch(Throwable throwable) { }
                        i++;
                    }
				}
				
                if (!isNull("contract"))
                {
                    setValue("phone", getString("Contract.SERV_COMP.phone"), 11L);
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
                    setValue("ass_contractor", "", 11L);
                    MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;

                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                        try
                        {
                            wo.setValue("contract", "");
                        }
                        catch(Throwable throwable) { }
                        i++;
                    }
                }
                
                /*if (!isNull("env_cond"))
                {
                    MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;

                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                        try
                        {
                            wo.setValue("env_cond", getString("env_cond"));
                        }
                        catch(Throwable throwable) { }
                        i++;
                    }
                }*/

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
                        String s1 = getString("LOCATION.LOC_TYP");
                        setValue("LOC_TYP", s1);
                        setValue("loc_desc", getString("location.description"), 11L);
                    }
                }

                if (!isNull("eqnum"))
                {
                    String s1 = getString("EQUIPMENT.EQPT_TYP");
                    setValue("EQPT_TYP", s1, 11L);
                    if (isNull("location"))
                    {
                        String s2 = getString("EQUIPMENT.LOCATION");
                        setValue("LOCATION", s2, 11L);
                        String s3 = getString("LOCATION.LOC_TYP");
                        setValue("LOC_TYP", s3, 11L);
                    }
                }
                else
                {
                	
                }
                
                
            }
            // if PM
            else if (getString("worktype").trim().equalsIgnoreCase("PM"))
            {
//                if (!isNull("Rept_FailureCode"))
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                else
//                    setValue("wo5", "");

				int durationLowerLimit=0;
				int durationHigherLimit=0;
				long durationLowerLimit_long=0;
				long durationHigherLimit_long=0;
				Date last_act_comp_date = getDate("LST_SVC_DT");
				Date current_act_comp_date = getDate("ACT_COMP_PM_DT");
		
				durationLowerLimit = getInt("pm.DUR_MIN_DAY")  ;				
				durationLowerLimit_long = (long)durationLowerLimit * 24 * 3600 ;
				durationHigherLimit = getInt("pm.DUR_MAX_DAY") ;
				durationHigherLimit_long = (long)durationHigherLimit  * 24 * 3600;
				System.out.println("EMAS : durationLowerLimit_long : " +durationLowerLimit_long);
				System.out.println("EMAS : durationHigherLimit_long : " +durationHigherLimit_long);
				System.out.println("EMAS : getInt(pm.DUR_MIN_DAY) : " +getInt("pm.DUR_MIN_DAY"));
				
				if(last_act_comp_date!=null && current_act_comp_date!=null  ){
					long totaldays = ( current_act_comp_date.getTime() - last_act_comp_date.getTime() )/1000;
                
                	if( (durationLowerLimit_long <  totaldays) &&  (totaldays<  durationHigherLimit_long)){
                	
                		setValue("IS_PM_WITHIN_RANGE", "Y", 11L);
						System.out.println("EMAS : IS_PM_WITHIN_RANGE : Y : " +totaldays);
                	}
                	else{
                		setValue("IS_PM_WITHIN_RANGE", "N", 11L);
						System.out.println("EMAS : IS_PM_WITHIN_RANGE : N : " +totaldays);
                	}
				}
                
                
                
                
            }
        } 
    }
    
    public void save() throws MXException, RemoteException
    {
        String wo2 = getString("wo2").trim();
        if (toBeAdded() || toBeUpdated())
        {
            if (getString("worktype").equalsIgnoreCase("CM"))
            //if (wo2.equalsIgnoreCase("EMWO") || wo2.equalsIgnoreCase("EMWOCON"))
            {
                if (!getBoolean("HistoryFlag"))
                {
                    if (getString("status").equalsIgnoreCase("comp") && !inChildSubSet())
                    {
                        Date compdate = getDate("statusdate");
                        Date notify_dt = getDate("notify_dt");
                        long totaldays = compdate.getTime() - notify_dt.getTime();
                        double total_comp_tm = (double) totaldays / 1000.00 / 60.00 / 60.00;
                        setValue("total_comp_tm", total_comp_tm);
                    }

                    
                    if (getString("status").equalsIgnoreCase("weot") && !inChildSubSet())
                        setValue("eot_req_dt", new java.util.Date(), 11L);

					//Copy Initial EOT to old EOT fields
					if (getString("status").equalsIgnoreCase("EOT") && (getString("wo2").equalsIgnoreCase("EMWO") || getString("wo2").equalsIgnoreCase("EMWOCON")) && !inChildSubSet())
					{
						if(!isNull("FINAL_EOT_DUR_DAY"))
						{
							//System.out.println("Final EOT 1");
							setValue("EOT_DUR_DAY",getString("FINAL_EOT_DUR_DAY"), 11L);
							setValue("rmk_ext_reason", getString("FINAL_RMK_EXT_REAS"), 11L);
							setValue("eot_prop_dt", getString("FINAL_EOT_PROP_DT"), 11L);
							//System.out.println("Final EOT 2");
						}
						else if (!isNull("SECOND_EOT_DUR_DAY"))
						{
							//System.out.println("SECOND EOT 1");
							setValue("EOT_DUR_DAY",getString("SECOND_EOT_DUR_DAY"), 11L);
							setValue("rmk_ext_reason", getString("SECOND_RMK_EXT_REA"), 11L);
							setValue("eot_prop_dt", getString("SECOND_EOT_PROP_DT"), 11L);
							//System.out.println("SECOND EOT 2");
						}
						else if (!isNull("INITIAL_EOT_DUR_DA"))
						{
							//System.out.println("INITIAL EOT 1");
							setValue("EOT_DUR_DAY",getString("INITIAL_EOT_DUR_DA"), 11L);
							setValue("rmk_ext_reason", getString("INITIAL_RMK_EXT_RE"), 11L);
							setValue("eot_prop_dt", getString("INITIAL_EOT_PROP_D"), 11L);
							//System.out.println("INITIAL EOT 2");
						}
						else 
						{
							//System.out.println("Else EOT 1");
							setValue("EOT_DUR_DAY","", 11L);
							setValue("rmk_ext_reason", "", 11L);
							setValue("eot_prop_dt", "", 11L);
							//System.out.println("Else EOT 2");
						}
					}

                    
                    if (getString("status").equalsIgnoreCase("reject") && !inChildSubSet())
                        setValue("man_jobdone_tm", "", 11L);
                    
                    if (isNull("wopriority"))
                    {
                        if (!isNull("EqNum"))
                        {
                            if (isNull("equipment.priority"))
                                setValue("wopriority", 1);
                            else if (getString("equipment.priority").trim().equalsIgnoreCase(""))
                                setValue("wopriority", 1);
                            else{
                            	FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
            					failurelistsetremote.setWhere("failurecode='" + getString("Rept_FailureCode") + "'");
            					FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
            					failurelistsetremote.reset();
            
                            	
                            	
                            	if(failurelistremote!= null){
                            		int eq_priority = getInt("equipment.priority");
	                            	int failure_priority = failurelistremote.getInt("PRIORITY");
	                            	
	                            	
	                            	System.out.println(eq_priority);
	                            	System.out.println(failure_priority);
	                            	
	                            	if(eq_priority > failure_priority){
	                            		setValue("wopriority",eq_priority );
	                            		
	                            	}
	                            	else if(eq_priority < failure_priority){
	                            		setValue("wopriority",failure_priority );
	                            		
	                            	}else{
	                            		setValue("wopriority",eq_priority );
	                            		
	                            	}	
                            		
                            	}
                            	else{
                            		setValue("wopriority",getString("equipment.priority"));
                            		
                            	}
                            	
                            	
                            	
                            }
                                
                        }
                        else
                            setValue("wopriority", 1);
                    }
                    
//                    if (!isNull("wopriority"))
//                        setDownTimeResponse(getString("wopriority"));
                    // set contract
                    if (isNull("contract"))
                    {
                        String contract = getContractWO();
                        if (contract.equals("conflict"))
                            throw new MXApplicationException("steworkorder", "STE_ContractExpired");
                        else
                            setValue("contract", contract);    
                    }
                    
                    
                    if (inChildSubSet())
                    {
                        WO wo = (WO)getOwner();
                        
                        setValue("contract", wo.getString("contract"));
                        setValue("worktype", wo.getString("worktype"));
                        setValue("env_cond", wo.getString("env_cond"), 11L);

						 if (wo.getString("status").equalsIgnoreCase("JOBDONE") || wo.getString("status").equalsIgnoreCase("FAULTFOUND"))
							{
							if (isNull("failurecode"))
	                        throw new MXApplicationException("steworkorder", "STE_EnterActualFailureClassdetails");
							if (isNull("problemcode"))
	                        throw new MXApplicationException("steworkorder", "STE_EnterActualFailProblemdetails");
							if (isNull("tsk_causecode"))
	                        throw new MXApplicationException("steworkorder", "STE_EnterActualFailCausedetails");
							if (isNull("tsk_remedycode"))
	                        throw new MXApplicationException("steworkorder", "STE_EnterActualFailRemedydetails");
							}
                        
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
                    
					

					/*
					 *	Impose check when status equals to JOBDONE and FAULTFOUND
					 */

                    if (!inChildSubSet() && ( getString("status").equalsIgnoreCase("JOBDONE") 
                    	|| getString("status").equalsIgnoreCase("FLTFOUND") ) )
                    {
	                    if (isNull("man_ack_tm"))
	                        throw new MXApplicationException("steworkorder", "STE_mustAcknowledged");
	
	                    if (isNull("man_inprg_tm"))
	                        throw new MXApplicationException("steworkorder", "STE_mustArrived");
	                        
	                    if (isNull("man_jobdone_tm"))
	                        throw new MXApplicationException("steworkorder", "STE_mustJobCompleted");

						if (isNull("VER_DT"))
	                        throw new MXApplicationException("steworkorder", "STE_rectifiedDate");

						if (isNull("MT_VERIFY_NAME"))
	                        throw new MXApplicationException("steworkorder", "STE_rectifiedName");
	                        
                    	MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    	
                    	if(mbosetremote.count()>0){
                    		MboRemote mboremote = null;
                    		
                    		for(int i=0;i<mbosetremote.count();i++){
                    			mboremote =	mbosetremote.getMbo(i);
                    			
	                    		if(mboremote!=null){
	                    		
	                    			Object aobj[]  = { mboremote.getString("wonum") };
		                    			
				                    if (mboremote.isNull("failurecode"))
				                        throw new MXApplicationException("steworkorder", "STE_mustfailureTaskWO", aobj);
				
				                    if (mboremote.isNull("problemcode"))
				                        throw new MXApplicationException("steworkorder", "STE_mustproblemTaskWO", aobj);
				                        
			
	                    		}
                    		}
                    		
                    	}
                    }


                }
                
                
                
                super.save();
                






            }
            // code for saving PM workorder
            else if (getString("worktype").equalsIgnoreCase("PM"))
            //else if (wo2.equalsIgnoreCase("EMWOPM"))
            {
                if (toBeAdded() || toBeUpdated())
                {
                    if (!getBoolean("HistoryFlag"))
                    {
                        super.save();	
                    }
                }
            }
        }
        
        if (!isNull("Rept_FailureCode") && !inChildSubSet())
        {
            FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
            failurelistsetremote.setWhere("failurecode='" + getString("Rept_FailureCode") + "'");
            FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
            failurelistsetremote.reset();
            if (getString("worktype").trim().equals("CM") && !getString("status").equalsIgnoreCase("WAPPR") && failurelistremote.getString("to_itpt").equalsIgnoreCase("Y"))
            {
                WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
                String status = woremote.getString("status");
                
                ste.umh.app.workorder.MAXSendWO.SendWO(woremote, failurelistsetremote, status);
                if (woremote.hasChildren())
                {
                    WOSetRemote childrensetremote = (WOSetRemote) woremote.getChildren();
                    for (int i = 0; i<childrensetremote.count(); i++)
                    {
                        WORemote childrenremote = (WORemote) childrensetremote.getMbo(i);
                        ste.umh.app.workorder.MAXSendWO.SendWO(childrenremote, failurelistsetremote, status);
                    }
                }
            }
        }
        
    }
    
    /*protected void setFieldEditibilityFlags() throws MXException, RemoteException
    {
        if (getString("wo2").equalsIgnoreCase("EMWO") || getString("wo2").equalsIgnoreCase("EMWOCON"))
        {
            if (!getBoolean("wfactive"))
            {
                setFieldFlag("env_cond", 11L, true);
                super.setFieldEditibilityFlags();
            }
        }
        if (getString("wo2").equalsIgnoreCase("EMWOPM"))
        {
            
        }
    }*/
	

	 protected void setFieldEditibilityFlags() throws MXException, RemoteException
    {
        // Set Field Editibility
        if (getString("worktype").equalsIgnoreCase("CM"))
        {

			if (!inChildSubSet() && ( getString("status").equalsIgnoreCase("EOT") 
                    	|| getString("status").equalsIgnoreCase("WEOT") || getString("status").equalsIgnoreCase("RJEOT")) )
                    {
								//System.out.println("Initial Stage : 2");
							if(!isNull("INITIAL_EOT_DUR_DA") && !isNull("INITIAL_RMK_EXT_RE"))
							{
								 setFieldFlag("INITIAL_EOT_DUR_DA", 7L, true);
								 setFieldFlag("INITIAL_RMK_EXT_RE", 7L, true);
								  super.setFieldEditibilityFlags();							
							}	
							else 
								{
									setFieldFlag("INITIAL_EOT_DUR_DA", 7L, false);
									setFieldFlag("INITIAL_RMK_EXT_RE", 7L, false);
									super.setFieldEditibilityFlags();
								}
							if(!isNull("SECOND_EOT_DUR_DAY") && !isNull("SECOND_RMK_EXT_REA") && !isNull("INITIAL_EOT_DUR_DA"))
								{
								setFieldFlag("SECOND_EOT_DUR_DAY", 7L, true);
								setFieldFlag("SECOND_RMK_EXT_REA", 7L, true);
								super.setFieldEditibilityFlags();
								}
							else 
								{
									setFieldFlag("SECOND_EOT_DUR_DAY", 7L, false);
									setFieldFlag("SECOND_RMK_EXT_REA", 7L, false);
									super.setFieldEditibilityFlags();
								}
							if(!isNull("FINAL_EOT_DUR_DAY") && !isNull("FINAL_RMK_EXT_REAS")  && !isNull("SECOND_EOT_DUR_DAY"))
								{
								setFieldFlag("FINAL_EOT_DUR_DAY", 7L, true);
								setFieldFlag("FINAL_RMK_EXT_REAS",7L, true);
								super.setFieldEditibilityFlags();
								}
//							else 
//								{
//									setFieldFlag("FINAL_EOT_DUR_DAY", 7L, false);
//									setFieldFlag("FINAL_RMK_EXT_REAS", 7L, false);
//									super.setFieldEditibilityFlags();
//								}
						}

				else{
						if(!isNull("INITIAL_EOT_DUR_DA") && !isNull("SECOND_EOT_DUR_DAY"))
							{
								 setFieldFlag("INITIAL_EOT_DUR_DA", 7L, true);
								 setFieldFlag("INITIAL_RMK_EXT_RE", 7L, true);
								  super.setFieldEditibilityFlags();							
							}
						if(!isNull("INITIAL_EOT_DUR_DA") && !isNull("SECOND_EOT_DUR_DAY") && !isNull("FINAL_EOT_DUR_DAY"))
							{
								 setFieldFlag("INITIAL_EOT_DUR_DA", 7L, true);
								 setFieldFlag("INITIAL_RMK_EXT_RE", 7L, true);
								 setFieldFlag("SECOND_EOT_DUR_DAY", 7L, true);
								 setFieldFlag("SECOND_RMK_EXT_REA", 7L, true);
								  super.setFieldEditibilityFlags();							
							}
						if (!inChildSubSet() && (getString("status").equalsIgnoreCase("COMP") || getString("status").equalsIgnoreCase("JOBDONE")))
							{
								 setFieldFlag("INITIAL_EOT_DUR_DA", 7L, true);
								 setFieldFlag("INITIAL_RMK_EXT_RE", 7L, true);
								 setFieldFlag("SECOND_EOT_DUR_DAY", 7L, true);
								 setFieldFlag("SECOND_RMK_EXT_REA", 7L, true);
								setFieldFlag("FINAL_EOT_DUR_DAY", 7L, true);
								setFieldFlag("FINAL_RMK_EXT_REAS",7L, true);
								super.setFieldEditibilityFlags();
							}

				}
				
				if (!inChildSubSet() && getString("status").equalsIgnoreCase("INPRG"))
                    {
						if(!isNull("INITIAL_EOT_DUR_DA") && !isNull("INITIAL_RMK_EXT_RE"))
							{
								 setFieldFlag("INITIAL_EOT_DUR_DA", 7L, true);
								 setFieldFlag("INITIAL_RMK_EXT_RE", 7L, true);
								  super.setFieldEditibilityFlags();							
							}	
							
						if(!isNull("SECOND_EOT_DUR_DAY") && !isNull("SECOND_RMK_EXT_REA") && !isNull("INITIAL_EOT_DUR_DA"))
								{
								setFieldFlag("SECOND_EOT_DUR_DAY", 7L, true);
								setFieldFlag("SECOND_RMK_EXT_REA", 7L, true);
								super.setFieldEditibilityFlags();
								}
							
							if(!isNull("FINAL_EOT_DUR_DAY") && !isNull("FINAL_RMK_EXT_REAS")  && !isNull("SECOND_EOT_DUR_DAY"))
								{
								setFieldFlag("FINAL_EOT_DUR_DAY", 7L, true);
								setFieldFlag("FINAL_RMK_EXT_REAS",7L, true);
								super.setFieldEditibilityFlags();
								}
					}
	
        }
        if (getString("worktype").equalsIgnoreCase("PM"))
        {
            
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
        String s = getTranslator().toExternalList("WOSTATUS", as);
        String s1 = "status not in (" + s + ") and rept_failurecode = :rept_failurecode ";
        String s2;
        if(flag2 && flag3)
            s2 = "and eqnum = :eqnum ";
        else
        if(flag2)
            s2 = "and location = :location";
        else
            s2 = "and eqnum = :eqnum";
        String s3 = s1 + s2 + " and wonum !=:wonum";
        WO wo = this;
        s3 = s3 + " and WORKTYPE = 'CM' ";
        
//        String querydate = " and ReportDate > (to_date ('" + calculateDate_String() + "', 'yyyy/mm/dd HH24:MI:SS'))";
//        s3 = s3 + querydate;
        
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
            thecalendar1.add(thecalendar1.HOUR, getInt("allow_down_tm"));
            setValue("targcompdate", thecalendar1.getTime());
            
            Calendar thecalendar2 = new GregorianCalendar();
            thecalendar2.setTime(notify_dt);
            thecalendar2.add(thecalendar2.HOUR, getInt("allow_resp_tm"));
            setValue("targ_resp_dt", thecalendar2.getTime());
        }
        return super.initiateWorkflow(memo);
    }
    
//    public void applyEqLoc() throws MXException, RemoteException
//    {
//        if (inChildSubSet())
//        {
//            if (!isNull("eqnum"))
//            {
//                if (!isNull("eqnum") && !isNull("location"))
//                {
//                    if (!getString("equipment.location").equalsIgnoreCase(getString("location")))
//                        System.out.println("test test");
//                        //throw new MXApplicationException("workorder", "LocChangeEq");
//                }
//                if (isNull("rept_failurecode"))
//                    setValue("rept_failurecode", getString("equipment.failurecode"));
//            }
//        }
//    }
    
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
//                        System.out.println("test test");
//                        //throw new MXApplicationException("workorder", "LocChangeEq");
//                }
                if (isNull("rept_failurecode"))
                    setValue("rept_failurecode", getString("equipment.failurecode"));
            }   
        }
    }

    protected int calculateHolidayWeekendDuration (java.util.Date theDate, int duration) throws MXException, RemoteException
    {
        if (isHoliday(theDate))
        {
            duration = duration + 24;
            theDate = addOneDay(theDate);
            calculateHolidayWeekendDuration(theDate, duration);
        }
        else if (isSaturday(theDate))
        {
            duration = duration + 48;
            theDate = addOneDay(theDate);
            theDate = addOneDay(theDate);
            calculateHolidayWeekendDuration(theDate, duration);
        }
        else if (isSunday(theDate))
        {
            duration = duration + 48;
            theDate = addOneDay(theDate);
            theDate = addOneDay(theDate);
            calculateHolidayWeekendDuration(theDate, duration);
        }
        else
        {
            return duration;
        }
        return 0;
    }
    
    protected java.util.Date addOneDay(java.util.Date theDate) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
        thecalendar.add(thecalendar.DATE, 1);
        return thecalendar.getTime();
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
    
    protected String getContractWO() throws MXException, RemoteException
    {
        String contract = "";
        
        if (!isNull("eqnum"))
        {
            contract = getContractfromEquipment();
        }
        
        return contract;
    }
    
    protected String getContractfromEquipment() throws MXException, RemoteException
    {
        String contract = "";
        
        if (!isNull("equipment.dlp_end_dt"))
        {
            java.util.Date dlp_end_dt = getDate("equipment.DLP_END_DT");
            java.util.Date fault_detect_dt = getDate("fault_detect_dt");

            if (fault_detect_dt.before(dlp_end_dt))
            {
                contract = getString("equipment.INSTL_CTRT");
            }
            else if (fault_detect_dt.after(dlp_end_dt))
            {
                contract = getString("equipment.MAINT_CTRT");
            }
            else
            {
//                contract = "";
                contract = getString("equipment.INSTL_CTRT");
            }
        }
        else
            contract = getString("equipment.MAINT_CTRT");

        return contract;
    }
    
    protected String getContractfromLocation(LocationSetRemote locationsetremote, String Location) throws MXException, RemoteException
    {
        String contract = "";
        locationsetremote.setWhere("Location='" + Location + "'");
        
        LocationRemote locationremote = (LocationRemote) locationsetremote.getMbo(0);
        
        if (locationremote.getString("CNTRT_ROUTE_FLG").equals("D")){
            contract = locationremote.getString("INSTL_CTRT");
        }
        else if (locationremote.getString("CNTRT_ROUTE_FLG").equals("M")){
            contract = locationremote.getString("MAINT_CTRT");
        }
        else if (!locationremote.getString("parent").trim().equals("")){
            locationsetremote.reset();
            String parent = locationremote.getString("parent").trim();
            locationsetremote.setWhere("Location='" + parent + "'");
            locationremote = null;
            contract = getContractfromLocation(locationsetremote, parent);
        }
        else if (locationremote.getString("CNTRT_ROUTE_FLG").equals("-1")){
            contract = "conflict";
        }
        else{
            contract = "";
        }
        
        return contract;
    }
    
    protected void generateFollowUpWOfromTask() throws MXException, RemoteException
    {
        WOSetRemote wosetremote = (WOSetRemote) getChildren();
        wosetremote.setWhere("rectify_status='N'");
        for (int i=0; i < wosetremote.count(); i++){
            WORemote wofaulty = (WORemote) wosetremote.getMbo(i);
            wofaulty.setValue("followupfromwonum", getString("wonum"), 2L);
        }
    }
    
    protected void setDownTimeResponse(String priority) throws MXException, RemoteException
    {
        String downtime = "-1";
        String resptime = "-1";
        
        Date faultdetectdt = getDate("Fault_Detect_Dt");
        
        DateFormat dateformat = new SimpleDateFormat("H");
        int currenthour = Integer.parseInt(dateformat.format(faultdetectdt));
        
        dateformat = new SimpleDateFormat("m");
        int currentminute = Integer.parseInt(dateformat.format(faultdetectdt));
        
        int totalminutes = currenthour * 60 + currentminute;
        
        int totalstartminutes = 8 * 60;
        int totalendminutes = 17 * 60 + 30;
        
        boolean isofficehour = true;
        if (totalminutes > totalstartminutes && totalminutes < totalendminutes)
            isofficehour = true;
        else
            isofficehour = false;
        
//        Calendar thecalendar = new GregorianCalendar();
//        thecalendar.setTime(faultdetectdt);
//        int year = thecalendar.YEAR;
//        int month = thecalendar.MONTH + 1;
//        int day = thecalendar.DAY_OF_YEAR;
        
//        Calendar startofficehour = new GregorianCalendar();
        //startofficehour.set(year, month, day, 8, 0);
        //startofficehour.setTime(faildate);
        
//        Calendar endofficehour = new GregorianCalendar();
        //endofficehour.set(year, month, day, 17, 30);
        //endofficehour.setTime(faildate);
        
        
        
//        System.out.println("my hour is: " + thecalendar.HOUR);
//        System.out.println("my minute is: " + thecalendar.MINUTE);
//        
//        if (thecalendar.after(startofficehour) && thecalendar.before(endofficehour))
//            isofficehour = true;
//        else
//            isofficehour = false;
        
        WorkPrioritySetRemote workprioritysetremote = (WorkPrioritySetRemote) getMboSet("WO_WOPRIORITY");
        workprioritysetremote.setWhere("Priority='" + priority + "'");
        WorkPriorityRemote workpriorityremote = (WorkPriorityRemote) workprioritysetremote.getMbo(0);
        
        if (isofficehour)
        {
            downtime = workpriorityremote.getString("DWNTIME");
            resptime = workpriorityremote.getString("RESPONSETIME");
        }
        else
        {
            downtime = workpriorityremote.getString("AFRO_DWNTIME");
            resptime = workpriorityremote.getString("AFTO_RESP_TM");
        }
        
        setValue("Allow_Down_Tm", downtime);
        setValue("Allow_Resp_Tm", resptime);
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
    
//    public void changeStatus(String s, Date date, String s1, long l)
//        throws MXException, RemoteException
//    {
//        System.out.println("                                    ");
//        System.out.println("------------------------------------");
//        System.out.println("                                    ");
//        changeStatus(s, date, s1, l);
//    }
    
    protected java.util.Date addDay(java.util.Date theDate, int Day) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
        thecalendar.add(thecalendar.DATE, Day);
        return thecalendar.getTime();
    }
    
    
    private java.util.Date addDayFloat(java.util.Date theDate, float eot_dur_day) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
		eot_dur_day = eot_dur_day * 24 * 60;
        thecalendar.add(thecalendar.MINUTE, (int)eot_dur_day);
        return thecalendar.getTime();
    }    

	private java.util.Date addDayFloat1(java.util.Date theDate, float INITIAL_EOT_DUR_DA) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
		INITIAL_EOT_DUR_DA = INITIAL_EOT_DUR_DA * 24 * 60;
        thecalendar.add(thecalendar.MINUTE, (int)INITIAL_EOT_DUR_DA);
        return thecalendar.getTime();
    } 

	private java.util.Date addDayFloat2(java.util.Date theDate, float SECOND_EOT_DUR_DAY) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
		SECOND_EOT_DUR_DAY = SECOND_EOT_DUR_DAY * 24 * 60;
        thecalendar.add(thecalendar.MINUTE, (int)SECOND_EOT_DUR_DAY);
        return thecalendar.getTime();
    } 

	private java.util.Date addDayFloat3(java.util.Date theDate, float FINAL_EOT_DUR_DAY) throws MXException, RemoteException
    {
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(theDate);
		FINAL_EOT_DUR_DAY = FINAL_EOT_DUR_DAY * 24 * 60;
        thecalendar.add(thecalendar.MINUTE, (int)FINAL_EOT_DUR_DAY);
        return thecalendar.getTime();
    } 
    
    
//    protected int getBackDatePeriod(java.util.Date theDate) throws RemoteException, MXException
//    {
//        int BackDatePeriod = 1;
//        theDate = addDay(theDate, -1);
//        while (isHoliday(theDate) || isSaturday(theDate) || isSunday(theDate))
//        {
//            BackDatePeriod = BackDatePeriod + 1;
//            theDate = addDay(theDate, -1);
//        }
//        return BackDatePeriod;
//    }
    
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
    
    public void init()
        throws MXException
    {
        super.init();
        try{
            if (isRecordInWorkflow())
            {
                setFieldFlag("notify_dt", 7L, true);
                setFieldFlag("wopriority", 7L, true);
                if (!isNull("contract"))
                    setFieldFlag("contract", 7L, true);
                setFieldFlag("fault_detect_dt", 7L, true);
            }
            
            if (inChildSubSet())
                if (getParentMbo().isRecordInWorkflow())
                    setFieldFlag("fault_detect_dt", 7L, true);
            
        }
        catch(RemoteException re)
        {
            
        }
    }
    

}
