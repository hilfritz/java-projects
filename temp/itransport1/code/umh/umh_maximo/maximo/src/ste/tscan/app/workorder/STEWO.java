/*
 * STEWO.java
 *
 * Created on September 7, 2005, 4:02 AM
 */

package ste.tscan.app.workorder;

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
         *      TScan Work Order Class 
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_21 $
 	 *	@CVS $Revision: 1.22 $
 	 *	@Date Modified $Date: 2007/01/03 07:57:31 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEWO.java,v $
 	 *	@Revision History Revision 1.22  2007/01/03 07:57:31  adji
 	 *	@Revision History adji20070103: ECR_TS_002
 	 *	@Revision History modify workorder duplication check
 	 *	@Revision History
 	 *	@Revision History Revision 1.21  2007/01/03 03:12:42  adji
 	 *	@Revision History adji20070103: ECR_TS_002
 	 *	@Revision History Remove 18 hours time check for actual down time calculation
 	 *	@Revision History add WOSTATUS = JOBDONE for duplication check
 	 *	@Revision History
 	 *	@Revision History Revision 1.20  2006/07/03 01:59:51  thauhuang
 	 *	@Revision History athau20060703 : remove calculation of response duration.
 	 *	@Revision History
 	 *	@Revision History Revision 1.19  2006/07/03 01:21:39  thauhuang
 	 *	@Revision History athau20060703 : modify thecalendarNotify to thecalendarCTFrame for the calculation of the response duration
 	 *	@Revision History
 	 *	@Revision History Revision 1.18  2006/06/28 03:26:57  thauhuang
 	 *	@Revision History athau20060628 : modify the calendar variable thecalendarCTFrame from thecalendarCT
 	 *	@Revision History
 	 *	@Revision History Revision 1.17  2006/06/15 07:08:40  thauhuang
 	 *	@Revision History athau20060615 : change the set time from current date to get the man_inprg_tm, alarm_close_time and man_jobdone_tm. this is to prevent it recursive endlessly which it become a moving time frame.
 	 *	@Revision History
 	 *	@Revision History Revision 1.16  2006/05/18 08:13:24  adji
 	 *	@Revision History adji20060518: update actual response calculation to exclude non-working hours of TSCAN for after 10pm and before 4am
 	 *	@Revision History
 	 *	@Revision History Revision 1.15  2006/04/18 20:37:52  adji
 	 *	@Revision History adji20060418: added additional check for defect found and reported failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.14  2006/04/17 07:29:07  adji
 	 *	@Revision History adji20060417: Clear down duration and response time if either of alarm_close_time or notify_dt or man_jobdone_tm or man_inprg_tm data is blank
 	 *	@Revision History
 	 *	@Revision History Revision 1.13  2006/04/10 09:19:29  adji
 	 *	@Revision History adji20060410: add alarm_close_time to copy field for interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2006/04/10 06:32:24  adji
 	 *	@Revision History adji20060410: added copy field to cso_name,rept_dt,rept_cntct_num,rept_name,contract field from parent to task
 	 *	@Revision History and copy field to failruecode and problemcode from first task to parent
 	 *	@Revision History
 	 *	@Revision History Revision 1.11  2006/03/02 08:54:02  adji
 	 *	@Revision History adji20060302: wopriority update
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2006/03/02 04:33:26  adji
 	 *	@Revision History adji20060302: wopriority at task level added
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2006/02/09 12:14:07  adji
 	 *	@Revision History adji20060209: add eot validation check
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2006/02/09 02:14:12  adji
 	 *	@Revision History adji20060207: update notify_dt
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2006/02/08 09:01:13  thauhuang
 	 *	@Revision History athau20060208 : set wopriority if it is null
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2006/02/07 10:49:34  adji
 	 *	@Revision History adji20060207: update wopriority based on requirement if it is null and workorder is not in workflow
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2006/01/11 05:16:07  adji
 	 *	@Revision History adji20060111: modify contract from equipment to take installation contractor if
 	 *	@Revision History fault detected date equals to equipment dlp end date
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/14 03:56:07  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/13 10:06:06  henry
 	 *	@Revision History henry20051013:
 	 *	@Revision History changed the calculation of actual down time
 	 *	@Revision History removed the calculation of wopriority
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/10/08 10:13:44  henry
 	 *	@Revision History henry20051008:
 	 *	@Revision History changed the calculation for actual down time
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/09 07:12:24  henry
 	 *	@Revision History henry20050909:
 	 *	@Revision History STEWO.java for TScan. Base development.
 	 *	@Revision History
 	 */        
    public STEWO(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
        if (!inChildSubSet() && ms.getApp() != null)
        {
            if (ms.getApp().equalsIgnoreCase("TSCWOCM"))
                ms.setWhere("worktype='CM'");
            else if (ms.getApp().equalsIgnoreCase("TSCWOPM"))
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
        //System.out.println("TSC STEWO add");
        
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
        setValue("is_av_to_ops", "N", 11L);
        setValue("is_cm_sch", "N", 11L);
        setValue("is_ld", "N", 11L);
        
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
            
            setValue("eqnum", "", 11L);
            setValue("eqpt_typ", "", 11L);
            setValue("loc_typ", "", 11L);
            setValue("location", "", 11L);
            setValue("rept_failurecode", "", 11L);
            setValue("rept_problemcode", "", 11L);
            setValue("rmk_mt", "", 11L);
            
            // new YORN fields from phase 2
            setValue("is_downtime", "Y", 11L);
            setValue("is_av_to_ops", "N", 11L);
            setValue("is_cm_sch", "N", 11L);
            setValue("is_ld", "N", 11L);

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
                
				
				// Set Actual Response Time
                if ( !isNull("man_inprg_tm") && !isNull("notify_dt") )
                {
                    Date man_inprg_tm = getDate("man_inprg_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("response_dur", response_dur);
                }
//                if(hasChildren() && isNull("alarm_close_time") && isNull("man_jobdone_tm")){
//                    setValue("down_dur", "");
//                } 


                /*
                 *	Clear down duration and response time if either of alarm_close_time or notify_dt or man_jobdone_tm or man_inprg_tm data is blank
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
                if (hasChildren() && (!isNull("alarm_close_time") || !isNull("man_jobdone_tm")) )
                {
                    Date closetime = null;
                    DateFormat dateformat = null;
                    int closetime_hr = 0;
                    int closetime_mt = 0;
                    int total_closetime_mt = 0;
					Calendar thecalendarCT = new GregorianCalendar();					
					Calendar thecalendarNotify = new GregorianCalendar();
					Calendar thecalendarCTFrame = new GregorianCalendar();	
                    
                    if (hasChildren() && !isNull("alarm_close_time") && !isNull("notify_dt"))
                    {
                    	
//                    	//System.out.println("alarm_close_time");             
						thecalendarCT.setTime(getDate("alarm_close_time"));
//                        closetime = getDate("alarm_close_time");           
//                        dateformat = new SimpleDateFormat("H");
//                        closetime_hr = Integer.parseInt(dateformat.format(closetime));
//                        dateformat = new SimpleDateFormat("m");
//                        closetime_mt = Integer.parseInt(dateformat.format(closetime));
//                        total_closetime_mt = closetime_hr * 60 + closetime_mt;
                    }
                    else if (hasChildren()&& !isNull("man_jobdone_tm") && !isNull("notify_dt"))
                    {
                    	
//                    	//System.out.println("man_jobdone_tm");   
						thecalendarCT.setTime(getDate("man_jobdone_tm"));
//                        closetime = getDate("man_jobdone_tm");            
//                        dateformat = new SimpleDateFormat("H");
//                        closetime_hr = Integer.parseInt(dateformat.format(closetime));
//                        dateformat = new SimpleDateFormat("m");
//                        closetime_mt = Integer.parseInt(dateformat.format(closetime));
//                        total_closetime_mt = closetime_hr * 60 + closetime_mt;
                    }
                
                	if(hasChildren() && !isNull("notify_dt") && (!isNull("alarm_close_time") || !isNull("man_jobdone_tm"))){
                		
	                    Date notify_dt = getDate("notify_dt"); 
	                    Date closeDate = thecalendarCT.getTime();
	                    long totaldays = closeDate.getTime() - notify_dt.getTime();
	                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
	                    setValue("down_dur", total_down_tm);
			                         
//	                    dateformat = new SimpleDateFormat("H");
//	                    int notify_hr = Integer.parseInt(dateformat.format(notify_dt));
//	                    dateformat = new SimpleDateFormat("m");
//	                    int notify_mt = Integer.parseInt(dateformat.format(notify_dt));
//	                    int total_notify_mt = notify_hr * 60 + notify_mt;
//	
//	
//						thecalendarNotify.setTime(getDate("notify_dt"));
//                    	thecalendarNotify.set(thecalendarNotify.get(Calendar.YEAR),thecalendarNotify.get(Calendar.MONTH),thecalendarNotify.get(Calendar.DAY_OF_MONTH),22,0,0);
//						java.util.Date DateNT10pm = thecalendarNotify.getTime();
//                    	
//						thecalendarNotify.setTime(getDate("notify_dt"));
//						thecalendarNotify.add(thecalendarNotify.DATE, 1);
//						thecalendarNotify.set(thecalendarNotify.get(Calendar.YEAR),thecalendarNotify.get(Calendar.MONTH),thecalendarNotify.get(Calendar.DAY_OF_MONTH),4,0,0);
//						java.util.Date DateNTNextDay4am = thecalendarNotify.getTime();
//							
//	                    long totaldays = 0;
//	                    double total_down_tm = 0;
//	                    int tm_4am_mt = 4 * 60;
//	                    int tm_10pm_mt = 22 * 60;
//	
////	                    //System.out.println("total_notify_mt: " + total_notify_mt);
//////	                    //System.out.println("notify date/time: " + notify_dt);
////	                    //System.out.println("tm_4am_mt: " + tm_4am_mt);
////	                    //System.out.println("tm_10pm_mt: " + tm_10pm_mt);
//	                    
//	                    if ( (tm_4am_mt < total_notify_mt) &&  (total_notify_mt <= tm_10pm_mt) )
//	                    {
//	                    	
//	                    	if(thecalendarCT.getTime().before(DateNT10pm)){
//	                    		
//			                    Date closeDate = thecalendarCT.getTime();
//			                    notify_dt = getDate("notify_dt");
//			                    totaldays = closeDate.getTime() - notify_dt.getTime();
//			                    total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
////	                    		//System.out.println("thecalendarCT.getTime().before(thecalendarNotify.getTime(): " + total_down_tm);
//			                    setValue("down_dur", total_down_tm);
//			                    
//	                    	}else if( (thecalendarCT.getTime().after(DateNT10pm)) &&
//	                    			(thecalendarCT.getTime().before(DateNTNextDay4am))	 ){
//	                    			                    	
//			                    notify_dt = getDate("notify_dt");
//			                    totaldays = DateNT10pm.getTime() - notify_dt.getTime();
//			                    total_down_tm  = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
////	                    		//System.out.println("(thecalendarCT.getTime().after(DateNT10pm)) && (thecalendarCT.getTime().before(DateNTNextDay4am)): " + total_down_tm);
//			                    setValue("down_dur", total_down_tm);
//	                    		
//	                    		
//	                    	}else if(thecalendarCT.getTime().after(DateNTNextDay4am)){
//	                    		
//	                    		
//			                    Date closeDate = thecalendarCT.getTime();
//			                    int dateDiffInt = dateDiff(closeDate,getDate("notify_dt"));
//								thecalendarNotify.setTime(getDate("notify_dt"));
//								dateDiffInt = dateDiffInt * 6;								
//								thecalendarNotify.add(thecalendarNotify.HOUR, dateDiffInt);
//			                    notify_dt = thecalendarNotify.getTime();
//			                    totaldays = closeDate.getTime() - notify_dt.getTime();
//			                    total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
////	                    		//System.out.println("thecalendarCT.getTime().after(DateNTNextDay4am): " + total_down_tm);
//			                    setValue("down_dur", total_down_tm);
//	                    		
//	                    	}
//	                    	
//	                        
//	                    }
//	                    else
//	                    {
//	                    	
//	                    	if (hasChildren() && !isNull("alarm_close_time") && !isNull("notify_dt"))
//		                    {
//								thecalendarCTFrame.setTime(getDate("alarm_close_time"));
//		                    }
//		                    else if (hasChildren()&& !isNull("man_jobdone_tm") && !isNull("notify_dt"))
//		                    {
//								thecalendarCTFrame.setTime(getDate("man_jobdone_tm"));
//		
//		                    }
//	                    	thecalendarCTFrame.set(thecalendarCT.get(Calendar.YEAR),thecalendarCT.get(Calendar.MONTH),thecalendarCT.get(Calendar.DAY_OF_MONTH),22,0,0);
//							java.util.Date DateCT10pm = thecalendarCTFrame.getTime();
//							
//							if (hasChildren() && !isNull("alarm_close_time") && !isNull("notify_dt"))
//		                    {
//								thecalendarCTFrame.setTime(getDate("alarm_close_time"));
//		                    }
//		                    else if (hasChildren()&& !isNull("man_jobdone_tm") && !isNull("notify_dt"))
//		                    {
//								thecalendarCTFrame.setTime(getDate("man_jobdone_tm"));
//		
//		                    }
//							thecalendarCTFrame.set(thecalendarCT.get(Calendar.YEAR),thecalendarCT.get(Calendar.MONTH),thecalendarCT.get(Calendar.DAY_OF_MONTH),4,0,0);
//							java.util.Date DateCT4am = thecalendarCTFrame.getTime();
//							
//							if(thecalendarCT.getTime().after(DateCT10pm)){
//								total_down_tm = 18;
//							}else if(thecalendarCT.getTime().after(DateCT4am)){	
//										
//			                    Date closeDate = thecalendarCT.getTime();
//			                    notify_dt = DateCT4am;
//			                    totaldays = closeDate.getTime() - notify_dt.getTime();
//			                    total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
//							}else{
//								
//								total_down_tm = 0;
//							}
//	                    	
//	                    	
//		                    int dateDiffInt = dateDiff(thecalendarCT.getTime(),getDate("notify_dt")); 
//	                    	if(total_notify_mt > tm_10pm_mt){
//	                    		dateDiffInt--;
//	                    	}else if(tm_4am_mt >= total_notify_mt){
//	                    		
//	                    	}
//	                    	
//	                    	total_down_tm = total_down_tm + (dateDiffInt*18);
//	                    	setValue("down_dur", total_down_tm);		
//	                    	
//	                        
//	                        
//	                        
//	                    }
                    
                	}
                    
                    
                    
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
                
                
                /*
                 *	Timing check for down duration and response duration
                 */
                
                timeCheck();
                
                
                
            }
            // End of Modify CM Work Order
            //******************************************************************
            
            //******************************************************************
            // Modify PM Work Order
            else if (getString("worktype").trim().equalsIgnoreCase("PM"))
            {
                //****@@@@****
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
                    
                    // Set Work Priority based on Equipment Priority
//                    if (isNull("wopriority"))
//                    {
//                        if (!isNull("EqNum"))
//                        {
//                            if (isNull("equipment.priority"))
//                                setValue("wopriority", 1);
//                            else if (getString("equipment.priority").trim().equalsIgnoreCase(""))
//                                setValue("wopriority", 1);
//                            else
//                                setValue("wopriority", getString("equipment.priority"));
//                        }
//                        else
//                            setValue("wopriority", 1);
//                    }


                    if (inChildSubSet()){
                    	if(!isNull("eqnum"))
                    	setValue("wopriority", getString("equipment.priority"));
                    }
                    

//					 if (!inChildSubSet() && ( getString("status").equalsIgnoreCase("JOBDONE") 
//                    	|| getString("status").equalsIgnoreCase("FLTFOUND") ) )
//                    {
//	                    if (isNull("VER_DT"))
//	                        throw new MXApplicationException("steworkorder", "STE_rectifiedDate");
//
//						if (isNull("MT_VERIFY_NAME"))
//	                        throw new MXApplicationException("steworkorder", "STE_rectifiedName");
//					}
                    
                    
				if (!inChildSubSet() && !getBoolean("wfactive") && isNull("wopriority"))
                {
                	//System.out.println();
                	WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
                    WOSetRemote childrenset = (WOSetRemote) woremote.getChildren();
                    if (woremote.hasChildren() )
                    {
                        WORemote child = (WORemote) childrenset.getMbo(0);
                        //System.out.println(childrenset.count());
                        if (!getBoolean("wfactive") && isNull("wopriority"))
                        {
                            if (isNull("wopriority"))
                            {
                                setValue("wopriority", child.getString("equipment.priority"));
                                if (isNull("eq_priority"))
                                setValue("eq_priority", child.getString("equipment.priority"));
                                for (int i=1; i<childrenset.count(); i++)
                                {
                                	//System.out.println("compare  child equipment priority");	
                                    child = (WORemote) childrenset.getMbo(i);
                                    if (Integer.parseInt(getString("wopriority")) < child.getInt("equipment.priority"))
                                    {
                                        setValue("wopriority", child.getString("equipment.priority"));
                                        if (isNull("eq_priority"))
                                        setValue("eq_priority", child.getString("equipment.priority"));
                                    }
                                }
                            }
                            
                            
                        }
                        
                    }
                }

//				if (hasChildren() && !getBoolean("wfactive") && isNull("wopriority"))
//                {
//                    MboSetRemote childrenset =  getMboSet("CHILDREN");
//                    if (childrenset.count() > 0)
//                    {
//                        WORemote child = (WORemote) childrenset.getMbo(0);
//                        
//                        if (!getBoolean("wfactive") && isNull("wopriority"))
//                        {
//                            if (isNull("wopriority"))
//                            {
//                                setValue("wopriority", child.getString("equipment.priority"));
//                                if (isNull("eq_priority"))
//                                setValue("eq_priority", child.getString("equipment.priority"));
//                                for (int i=1; i<childrenset.count(); i++)
//                                {
//                                    child = (WORemote) childrenset.getMbo(i);
//                                    if (Integer.parseInt(getString("wopriority")) < child.getInt("equipment.priority"))
//                                    {
//                                        setValue("wopriority", child.getString("equipment.priority"));
//                                        if (isNull("eq_priority"))
//                                        setValue("eq_priority", child.getString("equipment.priority"));
//                                    }
//                                }
//                            }
//                            
//                            
//                        }
//                        
//                    }
//                }
                    
                    // Set Contract ID
                    if (isNull("contract"))
                    {
                        String contract = getContractWO();
                        if (contract.equals("conflict"))
                            throw new MXApplicationException("steworkorder", "STE_ContractExpired");
                        else
                            setValue("contract", contract);    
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
	                        	if(isNull("rept_failurecode")){	                        		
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
//        String as[] = { "CLOSE", "CAN", "COMP", "WAPPR", "JOBDONE" };
//        String s = getTranslator().toExternalList("WOSTATUS", as);
 		String s = "'CLOSE', 'CAN', 'COMP', 'WAPPR', 'JOBDONE'";
        String s1 = "status not in (" + s + ") and rept_failurecode = :rept_failurecode ";
//        System.out.println(s1);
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
    
  /*  public WFActionSetRemote initiateWorkflow(java.lang.String memo) throws RemoteException, MXException
    {
        if (getString("status").equalsIgnoreCase("APPR"))
        {
        	float tempTime = 0;
            // Set the Notify Date
            if (isNull("notify_dt"))
            {
				 setValue("notify_dt", MXServer.getMXServer().getDate(), 11L);
            }

			if((getString("worktype").equalsIgnoreCase("PM")))
			{
				System.out.println("Checking New Conditions for PM 1");
				setValue("TargStartDate", MXServer.getMXServer().getDate(), 11L);
				setValue("SchedStart", MXServer.getMXServer().getDate(), 11L);
				setValue("ActStart", MXServer.getMXServer().getDate(), 11L);
				System.out.println("Checking New Conditions for PM 2");
			}
        
            Date notify_dt = getDate("notify_dt");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            
            // Set Target End Date/Time
            Calendar thecalendar1 = new GregorianCalendar();
            thecalendar1.setTime(notify_dt);
            tempTime = getFloat("allow_down_tm") * 60;
			
			

            thecalendar1.add(thecalendar1.MINUTE, (int)tempTime);  
			System.out.println("Checking New Conditions for PM 3");
//            thecalendar1.add(thecalendar1.HOUR, getInt("allow_down_tm"));
            setValue("targcompdate", thecalendar1.getTime());
			System.out.println("Checking New Conditions for PM 4");
            
            // Set Target Response Date/Time
            Calendar thecalendar2 = new GregorianCalendar();
            thecalendar2.setTime(notify_dt);
//            thecalendar2.add(thecalendar2.HOUR, getInt("allow_resp_tm"));
            tempTime = getFloat("allow_resp_tm") * 60;
            thecalendar2.add(thecalendar2.MINUTE, (int)tempTime);
			System.out.println("Checking New Conditions for PM 5");
            setValue("targ_resp_dt", thecalendar2.getTime());
			System.out.println("Checking New Conditions for PM 6");
        }
		System.out.println("Checking New Conditions for PM 7");
        return super.initiateWorkflow(memo);
		
    }*/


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
			System.out.println("Checking New Conditions for PM 6");
			if((getString("worktype").equalsIgnoreCase("CM")))
			{
            setValue("targcompdate", thecalendar1.getTime());
			}
			System.out.println("Checking New Conditions for PM 7");
            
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
    
    public void timeCheck()
        throws MXException, RemoteException
    {
    
        float tempFloat = 0;
        if(hasChildren() && !isNull("down_dur")){
            tempFloat = (float) getInt("down_dur");
            tempFloat = getFloat("down_dur") - tempFloat;
            if(tempFloat>=0.984){
            	tempFloat = (float)getInt("down_dur") + 1;
            	setValue("down_dur", tempFloat,11L);
            }
        }
        
        if(hasChildren() && !isNull("response_dur")){
            tempFloat = (float) getInt("response_dur");
            tempFloat = getFloat("response_dur") - tempFloat;
            if(tempFloat>=0.984){
            	tempFloat = (float)getInt("response_dur") + 1;
            	setValue("response_dur", tempFloat,11L);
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
        WorkPrioritySetRemote workprioritysetremote = (WorkPrioritySetRemote) getMboSet("WO_WOPRIORITY");
        workprioritysetremote.setWhere("Priority='" + priority + "'");
        WorkPriorityRemote workpriorityremote = (WorkPriorityRemote) workprioritysetremote.getMbo(0);        
        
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
    
    public int dateDiff(java.util.Date theDate1,java.util.Date theDate2)throws MXException, RemoteException
    {
    	
		Calendar thecalendar1 = new GregorianCalendar();					
		Calendar thecalendar2 = new GregorianCalendar(); 
		   
		thecalendar1.setTime(theDate1);
    	thecalendar1.set(thecalendar1.get(Calendar.YEAR),thecalendar1.get(Calendar.MONTH),thecalendar1.get(Calendar.DAY_OF_MONTH),0,0,1);
		  
		thecalendar2.setTime(theDate2);
    	thecalendar2.set(thecalendar2.get(Calendar.YEAR),thecalendar2.get(Calendar.MONTH),thecalendar2.get(Calendar.DAY_OF_MONTH),0,0,1);
						
    	long diff = thecalendar1.getTime().getTime() - thecalendar2.getTime().getTime();

    	return (int)(diff / (1000 * 60 * 60 * 24));
    }
}