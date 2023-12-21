/*
 * STEWO.java
 *
 * Created on September 7, 2005, 9:27 AM
 */

package ste.emasart.app.workorder;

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
 * @author  Henry Ongkojoyo
 */
public class STEWO extends WO implements STEWORemote 
{
 	/*
         *      J-Eyes Work Order Class 
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_32 $
 	 *	@CVS $Revision: 1.18 $
 	 *	@Date Modified $Date: 2009/03/26 08:09:18 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEWO.java,v $
 	 *	@Revision History Revision 1.18  2009/03/26 08:09:18  thauhuang
 	 *	@Revision History athau20090326 : modified check rept_failuecode to failurecode
 	 *	@Revision History
 	 *	@Revision History Revision 1.17  2009/03/19 08:56:53  thauhuang
 	 *	@Revision History athau20090319 : VO 014_11_2009 : added calculation of is in PM duration
 	 *	@Revision History
 	 *	@Revision History Revision 1.16  2006/04/18 15:30:40  adji
 	 *	@Revision History adji20060418: added additional check for defect found and reported failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.15  2006/04/17 07:27:27  adji
 	 *	@Revision History adji20060417: Clear down duration and response time if either of alarm_close_time or notify_dt or man_jobdone_tm or man_inprg_tm data is blank
 	 *	@Revision History
 	 *	@Revision History Revision 1.14  2006/04/10 09:17:23  adji
 	 *	@Revision History adji20060410: add alarm_close_time to copy field for interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.13  2006/04/10 06:24:36  adji
 	 *	@Revision History adji20060410: added copy field to cso_name,rept_dt,rept_cntct_num,rept_name,contract field from parent to task
 	 *	@Revision History and copy field to failruecode and problemcode from first task to parent
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2006/03/27 04:06:50  adji
 	 *	@Revision History adji20060327: actual down time value taken directly from alarm close date/time or manual job completion date/time
 	 *	@Revision History
 	 *	@Revision History Revision 1.11  2006/03/02 08:54:15  adji
 	 *	@Revision History adji20060302: wopriority update
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2006/03/02 04:33:45  adji
 	 *	@Revision History adji20060302: wopriority at task level added
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2006/02/08 09:01:04  thauhuang
 	 *	@Revision History athau20060208 : set wopriority if it is null
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2006/02/07 10:48:30  adji
 	 *	@Revision History adji20060207: update wopriority based on requirement if it is null and workorder is not in workflow
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2006/01/11 05:16:46  adji
 	 *	@Revision History adji20060111: modify contract from equipment to take installation contractor if
 	 *	@Revision History fault detected date equals to equipment dlp end date
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/12/14 03:52:31  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/12/09 13:28:55  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/09 08:22:48  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/13 09:20:14  henry
 	 *	@Revision History henry20051013:
 	 *	@Revision History added the code to populate the 4 new YORN fields on work order table.
 	 *	@Revision History added the code to populate MT_Code based on equipment MT Code
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/10/08 10:04:51  henry
 	 *	@Revision History henry20051008:
 	 *	@Revision History changed the calculation of work priority
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/09 07:19:07  henry
 	 *	@Revision History henry20050909:
 	 *	@Revision History STEWO.java for J-Eyes. Base development.
 	 *	@Revision History
 	 */        
    public STEWO(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
        if (!inChildSubSet() && ms.getApp() != null)
        {
            if (ms.getApp().equalsIgnoreCase("EARTWOCM"))
                ms.setWhere("worktype='CM'");
            else if (ms.getApp().equalsIgnoreCase("EARTWOPM"))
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
        //System.out.println("emasart STEWO add");
        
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
        setValue("is_downtime", "Y", 11L);
        
        // new YORN fields from phase 2
        setValue("is_downtime", "Y", 11L);
        setValue("is_av_to_ops", "Y", 11L);
        setValue("is_cm_sch", "N", 11L);
        setValue("is_ld", "N", 11L);
        setValue("IS_PM_WITHIN_RANGE", "N", 11L);
        
        super.add();
        
        if(inChildSubSet())
        {
            WO wo = (WO)getOwner();
            setValue("wo2", wo.getString("wo2"));
            setValue("env_cond", wo.getString("env_cond"));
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
            setValue("is_downtime", "Y", 11L);
            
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
            
            //******************************************************************
            // Modify CM Work Order
            if (getString("worktype").trim().equalsIgnoreCase("CM"))
            {
                
                // Set Allowable Down Time and Allowable Response Time
                if (!isNull("wopriority") && !getString("status").equalsIgnoreCase("CLOSE") )
                    setDownTimeResponse(getString("wopriority"));
                
                // Set Proposed Completion Date/Time based on Extension Period
                if (!isNull("eot_dur_day") && !isNull("targcompdate"))
                {
                    Date eot_prop_dt = addDayFloat(getDate("targcompdate"), getFloat("eot_dur_day"));
                    setValue("EOT_PROP_DT", eot_prop_dt);
                }
                else
                    setValue("EOT_PROP_DT", "");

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
                
                // Set Actual Response Time
                if ( !isNull("man_inprg_tm") && !isNull("notify_dt") )
                {
                    Date man_inprg_tm = getDate("man_inprg_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("response_dur", response_dur);
                }
                
                
                /*
                 *	Clear down duration and response time if either of notify_dt or man_jobdone_tm or man_inprg_tm data is blank
                 */
                if(isNull("notify_dt") )
                {
                	setValue("down_dur", "",11L);
                	setValue("response_dur", "",11L);
                }
                

                if(isNull("alarm_close_time") && isNull("man_jobdone_tm")){
                    setValue("down_dur", "");
                } 
                 
                if(isNull("man_inprg_tm") )
                {
                	setValue("response_dur", "",11L);
                }
           
                
                // Set Actual Down Time
//                if (!isNull("man_jobdone_tm") && !isNull("notify_dt"))
//                {
//                    long totaltelcohr = 0;
//                    if (!isNull("telco_clear_dt") && !isNull("telco_refer_dt"))
//                    {
//                        Date telco_clear_dt = getDate("telco_clear_dt");
//                        Date telco_refer_dt = getDate("telco_refer_dt");
//                        totaltelcohr = telco_clear_dt.getTime() - telco_refer_dt.getTime();
//                    }
//                    
//                    long totalpwrgdhr = 0; 
//                    if (!isNull("pwgrd_clear_dt") && !isNull("pwgrd_refer_dt"))
//                    {
//                        Date pwgrd_clear_dt = getDate("pwgrd_clear_dt");
//                        Date pwgrd_refer_dt = getDate("pwgrd_refer_dt");
//                        totalpwrgdhr = pwgrd_clear_dt.getTime() - pwgrd_refer_dt.getTime();
//                    }
//                    
//                    Date manjobdate = getDate("man_jobdone_tm");
//                    Date notify_dt = getDate("notify_dt");
//                    long totaldays = manjobdate.getTime() - notify_dt.getTime() - totaltelcohr - totalpwrgdhr;
//                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
//                    setValue("down_dur", total_down_tm);
//                }


                if(!isNull("alarm_close_time") && !isNull("notify_dt")){
                	
                    Date alarm_close_time = getDate("alarm_close_time");
                    Date notify_dt = getDate("notify_dt");
                    long totaldays = alarm_close_time.getTime() - notify_dt.getTime() ;
                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
                    setValue("down_dur", total_down_tm);
                }else if(!isNull("man_jobdone_tm") && !isNull("notify_dt")){
                	
                    Date manjobdate = getDate("man_jobdone_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totaldays = manjobdate.getTime() - notify_dt.getTime() ;
                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
                    setValue("down_dur", total_down_tm);
                }
                
                
                
                // Set Contractor's Phone and Contractor
                if (!isNull("contract"))
                {
                    setValue("phone", getString("Contract.SERV_COMP.phone"), 11L);
                    setValue("ass_contractor", getString("contract.vendor"), 11L);
                    
                    MboSetRemote mbosetremote = getMboSet("CHILDREN");
                    int i = 0;

                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
                    {
                    	if(wo.getString("contract").equalsIgnoreCase(getString("contract")))break;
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
                    	if(wo.isNull("contract"))break;
                        try
                        {
                            wo.setValue("contract", "");
                        }
                        catch(Throwable throwable) { }
                        i++;
                    }
                }
                
//                // Copy Environment Condition from 1st task WO to Parent WO
//                if (!isNull("env_cond"))
//                {
//                    //****@@@@****
//                }
//                
//                // Set Location Details if the location is not disabled
//                if (!isNull("location"))
//                {
//                    if (!getBoolean("location.disabled"))
//                    {
//                        String s1 = getString("LOCATION.LOC_TYP");
//                        setValue("LOC_TYP", s1);
//                        setValue("loc_desc", getString("location.description"), 11L);
//                    }
//                }
//
//                // Set Equipment Details
//                if (!isNull("eqnum"))
//                {
//                    String s1 = getString("EQUIPMENT.EQPT_TYP");
//                    setValue("EQPT_TYP", s1, 11L);
//                    if (isNull("location"))
//                    {
//                        String s2 = getString("EQUIPMENT.LOCATION");
//                        setValue("LOCATION", s2, 11L);
//                        String s3 = getString("LOCATION.LOC_TYP");
//                        setValue("LOC_TYP", s3, 11L);
//                    }
//                }
                
            }
            // End of Modify CM Work Order
            //******************************************************************
            
            //******************************************************************
            // Modify PM Work Order
            else if (getString("worktype").trim().equalsIgnoreCase("PM"))
            {
                //****@@@@****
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
            // End of Modify PM Work Order
            //******************************************************************
        } 
    }
    
    public void save() throws MXException, RemoteException
    {
        if (toBeAdded() || toBeUpdated())
        {
            //******************************************************************
            // Save CM Work Order
            if (getString("worktype").equalsIgnoreCase("CM"))
            {
				
                if (!getBoolean("HistoryFlag"))
                {
                    
                    if (!isNull("EqNum"))
                    {
                        setValue("mt_code", getString("equipment.mt_code"));
                    }

					//Copy Initial EOT to old EOT fields
					if (getString("status").equalsIgnoreCase("EOT") && getString("wo2").equalsIgnoreCase("EARTWOCM") && !inChildSubSet())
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
                    
                    
                    // Set Contract ID
                    if (isNull("contract"))
                    {
                        String contract = getContractWO();
                        if (contract.equals("conflict"))
                            throw new MXApplicationException("steworkorder", "STE_ContractExpired");
                        else
                            setValue("contract", contract);    
                    }
                    if (inChildSubSet()){
                    	if(!isNull("eqnum"))
                    	setValue("wopriority", getString("equipment.priority"));
                    }
                    
					if (!inChildSubSet() && ( getString("status").equalsIgnoreCase("JOBDONE") 
                    	|| getString("status").equalsIgnoreCase("FLTFOUND") ) )
                    {
	                    if (isNull("VER_DT"))
	                        throw new MXApplicationException("steworkorder", "STE_rectifiedDate");

						if (isNull("MT_VERIFY_NAME"))
	                        throw new MXApplicationException("steworkorder", "STE_rectifiedName");
					}
					
					/*if (!inChildSubSet() && ( getString("status").equalsIgnoreCase("EOT") 
                    	|| getString("status").equalsIgnoreCase("WEOT") ) )
                    {
								System.out.println("Initial Stage : 2");
							if(!isNull("INITIAL_EOT_DUR_DA"))
							{
								System.out.println("Initial Stage : 2 2 : "+getString("INITIAL_EOT_DUR_DA"));
								 setFieldFlag("INITIAL_EOT_DUR_DA", 7L, true);
								 setFieldFlag("INITIAL_RMK_EXT_RE", 7L, true);
								System.out.println("Initial Stage : 2 2 2  :"+getString("INITIAL_RMK_EXT_RE"));
							}	
							else 
								{
									setFieldFlag("INITIAL_EOT_DUR_DA", 11L, true);
									setFieldFlag("INITIAL_RMK_EXT_RE", 11L, true);
								}
							if(!isNull("SECOND_EOT_DUR_DAY"))
								{
								setFieldFlag("SECOND_EOT_DUR_DAY", 7L, true);
								setFieldFlag("SECOND_RMK_EXT_REA", 7L, true);
								}
							else 
								{
									setFieldFlag("SECOND_EOT_DUR_DAY", 11L, true);
									setFieldFlag("SECOND_RMK_EXT_REA", 11L, true);
								}
							if(!isNull("FINAL_EOT_DUR_DAY"))
								{
								setFieldFlag("FINAL_EOT_DUR_DAY", 7L, true);
								setFieldFlag("FINAL_RMK_EXT_REAS",7L, true);
								}
							else 
								{
									setFieldFlag("FINAL_EOT_DUR_DAY", 11L, true);
									setFieldFlag("FINAL_RMK_EXT_REAS", 11L, true);
								}
						}*/

                    
					if (!inChildSubSet() && !getBoolean("wfactive") && isNull("wopriority"))
					{
						WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
                    	WOSetRemote childrenset =  (WOSetRemote) woremote.getChildren();
						if (woremote.hasChildren())
						{
						    WORemote child = (WORemote) childrenset.getMbo(0);						    
						    if (!getBoolean("wfactive") && isNull("wopriority"))
						    {
						        setValue("wopriority", child.getString("equipment.priority"));
						        for (int i=1; i<childrenset.count(); i++)
						        {
						            child = (WORemote) childrenset.getMbo(i);
						            if (Integer.parseInt(getString("wopriority")) < child.getInt("equipment.priority")){						            	
						                setValue("wopriority", child.getString("equipment.priority"));
						            }
						        }
						    }
						    
						}
					}
					
                    // Copy the details of Parent WO to Task WOs
                    if (inChildSubSet())
                    {
                        WO wo = (WO)getOwner();
                        setValue("contract", wo.getString("contract"));
                        setValue("worktype", wo.getString("worktype"));
                        setValue("wopriority", wo.getString("wopriority"));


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
                    
			/*	System.out.println("Initial Stage : 1");
				if(getString("STATUS").equalsIgnoreCase("WEOT") || getString("STATUS").equalsIgnoreCase("EOT"))
				{
					System.out.println("Initial Stage : 2");
					if(!isNull("INITIAL_EOT_DUR_DA"))
					{
						System.out.println("Initial Stage : 2 2 : "+getString("INITIAL_EOT_DUR_DA"));
						 //setFieldFlag("INITIAL_EOT_DUR_DA", 2L, true);
						 //debug("READONLY = " getString("INITIAL_EOT_DUR_DA").READONLY);
						 setFieldFlag("INITIAL_RMK_EXT_RE", 2L, true);
						System.out.println("Initial Stage : 2 2 2  :"+getString("INITIAL_RMK_EXT_RE"));
					}	
					else 
						{
							setFieldFlag("INITIAL_EOT_DUR_DA", 11L, true);
						    setFieldFlag("INITIAL_RMK_EXT_RE", 11L, true);
					}
					if(!isNull("SECOND_EOT_DUR_DAY"))
					{
						setFieldFlag("SECOND_EOT_DUR_DAY", 2L, true);
						setFieldFlag("SECOND_RMK_EXT_REA", 2L, true);
					}
					else 
						{
							setFieldFlag("SECOND_EOT_DUR_DAY", 11L, true);
						    setFieldFlag("SECOND_RMK_EXT_REA", 11L, true);
					}
					if(!isNull("FINAL_EOT_DUR_DAY"))
					{
						setFieldFlag("FINAL_EOT_DUR_DAY", 2L, true);
						setFieldFlag("FINAL_RMK_EXT_REAS", 2L, true);
					}
					else 
						{
							setFieldFlag("FINAL_EOT_DUR_DAY", 11L, true);
						    setFieldFlag("FINAL_RMK_EXT_REAS", 11L, true);
					}
				}
				System.out.println("Initial Stage : 3"); */                 
                    
                }
                super.save();
            }
            // End of Save CM Work Order
            //******************************************************************
        
            // code for saving PM workorder
            else if (getString("worktype").equalsIgnoreCase("PM"))
            {
                if (toBeAdded() || toBeUpdated())
                {
                	
                	if (!getBoolean("HistoryFlag"))
                    {
                    	
                    	
                    	
	                    if (!inChildSubSet() && getString("status").equalsIgnoreCase("FLTFOUND"))
	                    {
	                    	
	                        boolean faultyFound = true;
                    	 	MboSetRemote mbosetremote = getMboSet("CHILDREN");
		                    int i = 0;
		
		                    for(WO wo = (WO)mbosetremote.getMbo(i); wo != null; wo = (WO)mbosetremote.getMbo(i))
		                    {
		                    	
	                        	if(wo.getBoolean("defect_found")){
	                        		faultyFound = false;
	                        	}
		                        i++;
		                    }
		                    
		                    
							if(faultyFound){
								throw new MXApplicationException("ste_custom", "PMWORequiredDefectFoundWO");
							} 
	                    	
                    	}

	                    if (inChildSubSet())
	                    {
	                    	
	                    	
//	                        WO wo = (WO)getOwner();
//	                        if(wo.getString("status").equalsIgnoreCase("JOBDONE") || wo.getString("status").equalsIgnoreCase("FLTFOUND")
//	                        	|| wo.getString("status").equalsIgnoreCase("COMP")	){
//	                        	
//        						Object aobj[] = { getString("wonum") };
//	                        	if(isNull("ACT_STRT_PM_DT")){	                        		
//                        			throw new MXApplicationException("ste_custom", "PMWOActualServiceStartDate", aobj);
//	                        	}
//	                        	if(isNull("ACT_COMP_PM_DT")){	                        		
//                        			throw new MXApplicationException("ste_custom", "PMWOActualServiceCompDate", aobj);
//	                        	}
//	                        	
//	                        }
//	                        
	                        
	                        
	                    	if(getBoolean("defect_found")){
	                    		/*
	                    		 *	Check for reported problem code and failure class
	                    		 */
            					Object aobj[] = { getString("wonum") };
	                        	if(isNull("failurecode")){	                        		
//                        			throw new MXApplicationException("ste_custom", "PMWOReportedFailureCode", aobj);
									throw new MXApplicationException("ste_custom", "PMWORequiredDefectFound");
	                        	}
	                        	
	                    	}
	                    	
	                        
	                        
                    	}
                    	
	        	
                    	
                        super.save();	
                    }
                    
                    
                    
                }
            }
        }
        
        // Inform Interface about the WO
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
    
    protected void setFieldEditibilityFlags() throws MXException, RemoteException
    {
        // Set Field Editibility
        if (getString("worktype").equalsIgnoreCase("CM"))
        {

			if (!inChildSubSet() && ( getString("status").equalsIgnoreCase("EOT") 
                    	|| getString("status").equalsIgnoreCase("WEOT") || getString("status").equalsIgnoreCase("RJEOT")) )
                    {
								//System.out.println("Initial Stage : 2");
							if(!isNull("INITIAL_EOT_DUR_DA"))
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
							if(!isNull("SECOND_EOT_DUR_DAY"))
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
							if(!isNull("FINAL_EOT_DUR_DAY"))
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
		 
        }
        if (getString("worktype").equalsIgnoreCase("PM"))
        {
            
        }
    }

	    
    public WOSetRemote getSimilarWorkOrders() throws MXException, RemoteException
    {
        // This method is standard MAXIMO's and is not needed in UMH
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
        String querydate = " and ReportDate > (to_date ('" + calculateDate_String() + "', 'yyyy/mm/dd HH24:MI:SS'))";
        s3 = s3 + querydate;
        
        return (WOSetRemote)wo.getMboSet("$similarWOs", "WORKORDER", s3);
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
    
    public WFActionSetRemote initiateWorkflow(java.lang.String memo) throws RemoteException, MXException
    {
        if (getString("status").equalsIgnoreCase("APPR"))
        {
        	float tempTime = 0;
            // Set the Notify Date
            if (isNull("notify_dt"))
            {
                setValue("notify_dt", MXServer.getMXServer().getDate(), 11L);
            }
        
            Date notify_dt = getDate("notify_dt");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            
            // Set Target End Date/Time
            Calendar thecalendar1 = new GregorianCalendar();
            thecalendar1.setTime(notify_dt);
            tempTime = getFloat("allow_down_tm") * 60;
            thecalendar1.add(thecalendar1.MINUTE, (int)tempTime);            
//            thecalendar1.add(thecalendar1.HOUR, getInt("allow_down_tm"));
            setValue("targcompdate", thecalendar1.getTime());
            
            // Set Target Response Date/Time
            Calendar thecalendar2 = new GregorianCalendar();
            thecalendar2.setTime(notify_dt);
//            thecalendar2.add(thecalendar2.HOUR, getInt("allow_resp_tm"));
            tempTime = getFloat("allow_resp_tm") * 60;
            thecalendar2.add(thecalendar2.MINUTE, (int)tempTime);
            setValue("targ_resp_dt", thecalendar2.getTime());
        }
        return super.initiateWorkflow(memo);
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
                        // Throw exception if the equipment does not reside in the location
                        throw new MXApplicationException("steworkorder", "STE_novalidlocequipment", aobj);
                    }
            }
        }
    }
    
    public void applyEqLoc()
        throws MXException, RemoteException
    {
//        if (inChildSubSet())
//        {
//            if (!isNull("eqnum"))
//            {
//                // Set Reported Failure Code based on the equipment
//                if (isNull("rept_failurecode"))
//                    setValue("rept_failurecode", getString("equipment.failurecode"));
//            }   
//        }
    }
    
    private String getContractWO() throws MXException, RemoteException
    {
        String contract = "";
        
        if (!isNull("eqnum"))
        {
            contract = getContractfromEquipment();
        }
        
        return contract;
    }
    
    private String getContractfromEquipment() throws MXException, RemoteException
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
    
    private void setDownTimeResponse(String priority) throws MXException, RemoteException
    {
//        String downtime = "-1";
//        String resptime = "-1";
//        
//        Date faultdetectdt = getDate("Fault_Detect_Dt");
//        
//        DateFormat dateformat = new SimpleDateFormat("H");
//        int currenthour = Integer.parseInt(dateformat.format(faultdetectdt));
//        
//        dateformat = new SimpleDateFormat("m");
//        int currentminute = Integer.parseInt(dateformat.format(faultdetectdt));
//        
//        int totalminutes = currenthour * 60 + currentminute;
//        
//        int totalstartminutes = 8 * 60;
//        int totalendminutes = 17 * 60 + 30;
//        
//        boolean isofficehour = true;
//        if (totalminutes > totalstartminutes && totalminutes < totalendminutes)
//            isofficehour = true;
//        else
//            isofficehour = false;
        
        WorkPrioritySetRemote workprioritysetremote = (WorkPrioritySetRemote) getMboSet("WO_WOPRIORITY");
        workprioritysetremote.setWhere("Priority='" + priority + "'");
        WorkPriorityRemote workpriorityremote = (WorkPriorityRemote) workprioritysetremote.getMbo(0);
//        
//        if (isofficehour)
//        {
//            downtime = workpriorityremote.getString("DWNTIME");
//            resptime = workpriorityremote.getString("RESPONSETIME");
//        }
//        else
//        {
//            downtime = workpriorityremote.getString("AFRO_DWNTIME");
//            resptime = workpriorityremote.getString("AFTO_RESP_TM");
//        }
        
        setValue("Allow_Down_Tm", workpriorityremote.getString("DWNTIME"));
        setValue("Allow_Resp_Tm", workpriorityremote.getString("RESPONSETIME"));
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
    
    private java.util.Date addDay(java.util.Date theDate, int Day) throws MXException, RemoteException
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
    
    private boolean isHoliday(java.util.Date theDate) throws MXException, RemoteException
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
    
    private boolean isSaturday(java.util.Date theDate) throws MXException, RemoteException
    {
        DateFormat dateformat = new SimpleDateFormat("EEEE");
        String theday = dateformat.format(theDate);
        if (theday.equalsIgnoreCase("saturday"))
            return true;
        return false;
    }
    
    private boolean isSunday(java.util.Date theDate) throws MXException, RemoteException
    {
        DateFormat dateformat = new SimpleDateFormat("EEEE");
        String theday = dateformat.format(theDate);
        if (theday.equalsIgnoreCase("sunday"))
            return true;
        return false;
    }
    
    
}
