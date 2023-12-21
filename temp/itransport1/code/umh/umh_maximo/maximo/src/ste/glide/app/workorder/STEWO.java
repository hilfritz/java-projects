/*
 * STEWO.java
 *
 * Created on January 31, 2005, 10:09 AM
 */
package ste.glide.app.workorder;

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
import psdi.workflow.*;

/*
 *
 * @author  Henry Ongkojoyo
 */

public class STEWO extends WO implements STEWORemote 
{  
     	/*
         *      GLIDE Work Order Class  
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_16 $
 	 *	@CVS $Revision: 1.24 $
 	 *	@Date Modified $Date: 2006/04/10 09:16:51 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEWO.java,v $
 	 *	@Revision History Revision 1.24  2006/04/10 09:16:51  adji
 	 *	@Revision History adji20060410: add alarm_close_time to copy field for interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.23  2006/04/10 06:22:57  adji
 	 *	@Revision History adji20060410: added copy field to cso_name,rept_dt,rept_cntct_num,rept_name,contract field from parent to task
 	 *	@Revision History and copy field to failruecode and problemcode from first task to parent
 	 *	@Revision History
 	 *	@Revision History Revision 1.22  2006/01/11 05:17:01  adji
 	 *	@Revision History adji20060111: modify contract from equipment to take installation contractor if
 	 *	@Revision History fault detected date equals to equipment dlp end date
 	 *	@Revision History
 	 *	@Revision History Revision 1.21  2005/10/05 03:21:10  henry
 	 *	@Revision History henry20051005:
 	 *	@Revision History ECR_GL_005 - added calculations for 2 new fields on CM WO
 	 *	@Revision History Contractor's Report screen
 	 *	@Revision History 1. allowable repair time
 	 *	@Revision History 2. actual repair time
 	 *	@Revision History
 	 *	@Revision History added setValue for 4 new fields on WO table
 	 *	@Revision History
 	 *	@Revision History Revision 1.20  2005/07/22 09:20:30  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History version update after fault free.
 	 *	@Revision History fixed the problem for WO without route to contractor
 	 *	@Revision History fixed the problem when deleting the eqnum from task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.19  2005/07/22 09:16:44  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History version update after fault free.
 	 *	@Revision History fixed the problem when deleting an equipment id from task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.18  2005/06/29 00:51:04  henry
 	 *	@Revision History henry20050628:
 	 *	@Revision History added a code to make fault_detect_dt to be readonly on task work order
 	 *	@Revision History
 	 *	@Revision History Revision 1.17  2005/06/28 23:46:15  henry
 	 *	@Revision History henry20050628:
 	 *	@Revision History added a code to make fault detected date to be readonly after the WO is
 	 *	@Revision History routed
 	 *	@Revision History
 	 *	@Revision History Revision 1.16  2005/06/22 09:49:35  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEWO */
    public STEWO(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
        if (!inChildSubSet() && ms.getApp() != null)
        {
            if (ms.getApp().equalsIgnoreCase("GLWO"))
                ms.setWhere("worktype='CM'");
            else if (ms.getApp().equalsIgnoreCase("GLWOPM"))
            {
                //System.out.println("glwopm");
                ms.setWhere("worktype='PM'");
            }
//            else
//                //throw new MXApplicationException("steworkorder", "STE_ManInpro");
//                System.out.println("error, site id is GLIDE but application is not");
        }
        
        setValue("wo1", "LocTypeWO");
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
    
    /**
     * a method to add new instance of Work Order
     * @throws MXException
     * @throws RemoteException
     */    
    public void add() throws MXException, RemoteException
    {
        String wonum = getString("wonum");
        
        setValue("fault_detect_dt", MXServer.getMXServer().getDate(), 11L);
        setValue("is_chargeable", "N", 11L);
        setValue("Loc_Typ", "LOCATION", 11L);
        setValue("worktype", "CM", 11L);
        setValue("IS_TELCO_FAULT", "N", 11L);
        setValue("IS_PWGRD_FAULT", "N", 11L);
        setValue("rectify_status", "N", 11L);
        setValue("defect_found", "N", 11L);
        setValue("ROUTE_TO_MTEAM", "N", 11L);
        setValue("loops_faulty", "N", 11L);
        setValue("is_dlp", "N", 11L);
        setValue("IS_VERIFIED_PM", "N", 11L);
        setValue("HAS_FW_WO", "N", 11L);
        setValue("rept_type", "DEPARTMENT");
        
        // new YORN fields from phase 2
        setValue("is_downtime", "Y", 11L);
        setValue("is_av_to_ops", "Y", 11L);
        setValue("is_cm_sch", "N", 11L);
        setValue("is_ld", "N", 11L);
        
        super.add();
        
        if(inChildSubSet())
        {
            WO wo = (WO)getOwner();
            setValue("wo2", wo.getString("wo2"));
            setValue("fault_detect_dt", MXServer.getMXServer().getDate(), 11L);
            setValue("is_chargeable", "N", 11L);
            setValue("Loc_Typ", "LOCATION", 11L);
            setValue("worktype", "CM", 11L);
            setValue("IS_TELCO_FAULT", "N", 11L);
            setValue("IS_PWGRD_FAULT", "N", 11L);
            setValue("rectify_status", "N", 11L);
            setValue("defect_found", "N", 11L);
            setValue("ROUTE_TO_MTEAM", "N", 11L);
            setValue("loops_faulty", "N", 11L);
            setValue("is_dlp", "N", 11L);
            setValue("IS_VERIFIED_PM", "N", 11L);
            setValue("HAS_FW_WO", "N", 11L);
            setValue("rept_type", "DEPARTMENT");
            
            setValue("eqnum", "", 11L);
            setValue("eqpt_typ", "", 11L);
            setValue("location", "", 11L);
            setValue("rept_failurecode", "", 11L);
            setValue("rept_problemcode", "", 11L);
            setValue("rmk_mt", "", 11L);
            
            // new YORN fields from phase 2
            setValue("is_downtime", "Y", 11L);
            setValue("is_av_to_ops", "Y", 11L);
            setValue("is_cm_sch", "N", 11L);
            setValue("is_ld", "N", 11L);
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
//                        System.out.println("test test");
//                        //throw new MXApplicationException("workorder", "LocChangeEq");
//                }
                if (isNull("rept_failurecode"))
                    setValue("rept_failurecode", getString("equipment.failurecode"));
            }   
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
            if (getString("worktype").trim().equalsIgnoreCase("CM"))
            {
//                if (!isNull("Rept_FailureCode"))
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                else
//                    setValue("wo5", "");
                
//                if (!isNull("tsk_causecode"))
//                    setValue("woeq3", getCodefromFailureClass(getString("tsk_causecode").trim(), getString("woeq2") ));
//                else
//                    setValue("woeq3", "");

                if (!isNull("eot_prop_dt") && !isNull("targcompdate"))
                {
                    // there is no calculation for saturday, sunday, and public holiday
                    Date eot_prop_dt = getDate("eot_prop_dt");
                    Date targcompdate = getDate("targcompdate");
                    long totaltime = eot_prop_dt.getTime() - targcompdate.getTime();
                    double totalhours = (double) totaltime / 1000.00 / 60.00 / 60.00;
                    setValue("eot_dur_hr", totalhours);
                }
                else
                    setValue("eot_dur_hr", "");

                if ( !isNull("man_inprg_tm") && !isNull("notify_dt") )
                {
                    Date man_inprg_tm = getDate("man_inprg_tm");
                    Date notify_dt = getDate("notify_dt");
                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
                    setValue("response_dur", response_dur);
                }
                
                //==============================================================
                // ECR_GL_005
                if (!isNull("man_jobdone_tm") && !isNull("notify_dt"))
                {
                    Date manjobdate = getDate("man_jobdone_tm");
                    Date notify_dt = getDate("notify_dt");
                    
                    long totaldays = manjobdate.getTime() - notify_dt.getTime(); // miliseconds
                    
                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
                    setValue("total_down_tm", total_down_tm);
                }
                //==============================================================

                if (!isNull("EqNum"))
                {
                    String s1 = getString("Equipment.Eqpt_Typ");
                    setValue("Eqpt_Typ", s1, 11L);
                    if (isNull("location"))
                    {
                        String s2 = getString("Equipment.Location");
                        setValue("Location", s2, 11L);
                    }
                }
                
                if (!isNull("wopriority") && !getString("status").equalsIgnoreCase("CLOSE") )
                    setDownTimeResponse(getString("wopriority"));

                if (!isNull("location"))
                {
                    if (!getBoolean("location.disabled"))
                    {
                        String s1 = getString("location.loc_typ");
                        setValue("Loc_Typ", s1, 11L);
                        setValue("loc_desc", getString("location.description"), 11L);
                    }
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
            }
            else if (getString("worktype").equalsIgnoreCase("PM"))
            {
//                if (!isNull("Rept_FailureCode"))
//                    setValue("wo5", getCodefromFailureClass( getString("rept_failurecode").trim(), "" ));
//                else
//                    setValue("wo5", "");
            }
            
        }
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
    
    public void save() throws MXException, RemoteException
    {
        if (toBeAdded() || toBeUpdated())
        {
            String wo2 = getString("wo2").trim();
	    if(wo2.equalsIgnoreCase("GLWO") || wo2.equalsIgnoreCase("GLWOCON"))
            {
                if (!getBoolean("HistoryFlag"))
                {
                    if (isNull("wopriority"))
                    {
                        if (!isNull("EqNum"))
                        {
                            if (isNull("equipment.priority"))
                                setValue("wopriority", 1);
                            else if (getString("equipment.priority").trim().equalsIgnoreCase(""))
                                setValue("wopriority", 1);
                            else
                                setValue("wopriority", getString("equipment.priority"));
                        }
                        else
                            setValue("wopriority", 1);
                    }
                    
                    if (getString("status").equalsIgnoreCase("weot") && !inChildSubSet())
                        setValue("eot_req_dt", new java.util.Date(), 11L);
                    
//                    if (!isNull("wopriority"))
//                    	setDownTimeResponse(getString("wopriority"));
                                            
                    if (inChildSubSet()){
                        WO wo = (WO)getOwner();
                        setValue("contract", wo.getString("contract"));
                        
                        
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
                    
					
		
		            // set contract
                    if (isNull("contract")){
                        String contract = getContractWO();
                        if (contract.equals("conflict"))
                            throw new MXApplicationException("steworkorder", "STE_ContractConflict");
                        else
                            setValue("contract", contract);
                    }
                    super.save();
                }
            }
            
            else if(wo2.equalsIgnoreCase("GLWOPM"))
            {
                if (!getBoolean("HistoryFlag"))
                {
                    super.save();
                    
//                    if (getString("status").equalsIgnoreCase("jobdone") || getString("status").equalsIgnoreCase("fltfound"))
//                    {
//                        if (isNull("ACT_STRT_PM_DT"))
//                            throw new MXApplicationException("steworkorder", "STE_MustActServStartDate");
//                    }
                }
            }	
        }
        
//        if (!isNull("Rept_FailureCode"))
//        {
//            FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
//            failurelistsetremote.setWhere("failurecode='" + getString("Rept_FailureCode") + "' and parent is null");
//            FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
//            failurelistsetremote.reset();
//            if (getString("worktype").trim().equals("CM") && 
//                !getString("status").equalsIgnoreCase("WAPPR") && 
//                failurelistremote.getString("to_itpt").equalsIgnoreCase("Y"))
//            {
//            	WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
//                ste.umh.app.workorder.MAXSendWO.SendWO(woremote,failurelistsetremote);
//            }
//        }
        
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
//                System.out.println("------------------------");
//                System.out.println("I am sending you the parent: " + woremote.getString("wonum"));
                ste.umh.app.workorder.MAXSendWO.SendWO(woremote, failurelistsetremote, status);
                if (woremote.hasChildren())
                {
                    WOSetRemote childrensetremote = (WOSetRemote) woremote.getChildren();
                    for (int i = 0; i<childrensetremote.count(); i++)
                    {
                        WORemote childrenremote = (WORemote) childrensetremote.getMbo(i);
//                        System.out.println("and the child: " + childrenremote.getString("wonum"));
                        ste.umh.app.workorder.MAXSendWO.SendWO(childrenremote, failurelistsetremote, status);
                    }
                }
            }
        }
        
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
            setValue("targ_resp_dt", thecalendar1.getTime());
        }
        return super.initiateWorkflow(memo);
    }
    
    protected void setFieldEditibilityFlags() throws MXException, RemoteException
    {
        if (getString("wo2").equalsIgnoreCase("GLWO") || getString("wo2").equalsIgnoreCase("GLWOCON"))
        {
            super.setFieldEditibilityFlags();
            
        }
        if (getString("wo2").equalsIgnoreCase("GLWOPM"))
        {
            
        }
    }
    
    protected String getContractWO() throws MXException, RemoteException{
        String contract = "";
        if (!isNull("eqnum"))
        {
            contract = getContractfromEquipment();
        }
        else if (!isNull("location"))
        {
            contract = getContractfromLocation();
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
                contract = "";
            }
        }
        else
            contract = getString("equipment.MAINT_CTRT");

        return contract;
    }
    
    protected String getContractfromLocation() throws MXException, RemoteException
    {
        String contract = "";
        
        if (!isNull("location.dlp_end_dt"))
        {
            java.util.Date dlp_end_dt = getDate("location.DLP_END_DT");
            java.util.Date fault_detect_dt = getDate("fault_detect_dt");

            if (fault_detect_dt.before(dlp_end_dt))
            {
                contract = getString("location.INSTL_CTRT");
            }
            else if (fault_detect_dt.after(dlp_end_dt))
            {
                contract = getString("location.MAINT_CTRT");
            }
            else
            {
//                contract = "";
                contract = getString("equipment.INSTL_CTRT");
            }
        }
        else
            contract = getString("location.MAINT_CTRT");

        return contract;
    }
    
    protected void setDownTimeResponse(String priority) throws MXException, RemoteException
    {   
        //if (isNull("allow_down_tm"))
            setValue("Allow_Down_Tm", getString("WO_WOPRIORITY.DWNTIME"));
        //if (isNull("allow_resp_tm"))
            setValue("Allow_Resp_Tm", getString("WO_WOPRIORITY.RESPONSETIME"));
    }
    
    public WOSetRemote getSimilarWorkOrders() throws MXException, RemoteException
    {
        return null;
    }
    
    public WOSetRemote getSimilarWorkOrders2() throws MXException, RemoteException
    {
        if (!getInternalStatus().trim().equals("WAPPR"))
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
            s2 = "and eqnum = :eqnum and location = :location ";
        else
        if(flag2)
            s2 = "and location = :location and eqnum is null";
        else
            s2 = "and eqnum = :eqnum";
        String s3 = s1 + s2 + " and wonum !=:wonum";
        WO wo = this;
        s3 = s3 + " and WORKTYPE = 'CM' ";
        String querydate = " and ReportDate > (to_date ('" + calculateDate_String() + "', 'yyyy/mm/dd HH24:MI:SS'))";
        s3 = s3 + querydate;
        return (WOSetRemote)wo.getMboSet("$similarWOs", "WORKORDER", s3);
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
