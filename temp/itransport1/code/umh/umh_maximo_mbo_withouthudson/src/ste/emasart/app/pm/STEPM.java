package ste.emasart.app.pm;



import java.rmi.RemoteException;
import java.util.*;
import psdi.app.common.AncMbo;
import psdi.app.common.AncestorManager;
import psdi.app.equipment.EquipmentSetRemote;
import psdi.app.jobplan.JobMaterial;
import psdi.app.jobplan.JobPlan;
import psdi.app.location.LocOperSetRemote;
import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOServiceRemote;
import psdi.mbo.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import psdi.app.pm.*;
import java.sql.*;

/**
 *
 * @author  adji
 */

public class STEPM extends PM 
     implements PMRemote, HierarchicalMboRemote, LinkedMboRemote, AncMbo
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.7 $
 	 *	@Date Modified $Date: 2009/03/19 09:05:51 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: STEPM.java,v $
 	 *	@Revision History Revision 1.7  2009/03/19 09:05:51  thauhuang
 	 *	@Revision History athau20090319 : VO 014_11_2009 : add check if the DUR_MIN_DAY > DUR_MAX_DAY
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2006/04/27 09:02:27  adji
 	 *	@Revision History adji20060428: added additional check to prevent user from entering frequency less than 1
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2006/02/15 07:08:52  adji
 	 *	@Revision History adji20060215: additional check for null MT Code
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/09 08:51:42  adji
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/12/08 10:11:30  adji
 	 *	@Revision History adji20051208: bug fixing
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/10/08 10:25:29  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Added for tunfort pm class
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:58:30  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	
    public STEPM(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
        
    }
    
    
    public void add()
        throws MXException, RemoteException
    {
    	super.add();    	
		setValue("wostatus","WAPPR");
    
    }    
    
    
    protected java.util.Date getContractExpiry(String sSiteID,String contractID)
    throws MXException, RemoteException
    {
    	
        MboSetRemote mbosetremote = getMboSet("PM_SERV");
        mbosetremote.setWhere("CONTRACT = '" + contractID + "' AND SITEID = '"+sSiteID+"' ");
	    mbosetremote.reset();
		
		if(mbosetremote==null){
		
			throw new MXApplicationException("ste_custom", "missingservicecontract");
		}
		else{
		
        MboRemote mboremote1 = mbosetremote.getMbo(0);
        java.util.Date sDLPEndDate = null;
        
        sDLPEndDate = mboremote1.getDate("EXT_EXP_DT");
		if(sDLPEndDate == null){
			sDLPEndDate = mboremote1.getDate("EXT_DT");
			if(sDLPEndDate == null){
				sDLPEndDate = mboremote1.getDate("EXP_DT");
				if(sDLPEndDate == null){
					sDLPEndDate = mboremote1.getDate("END_DT");
				}
			}							
		}
        
    	return sDLPEndDate;
    	}
    	
    }
    
    
    
    public void save()
        throws MXException, RemoteException
    {
    	if(isNull("MT_CODE")){
		   throw new MXApplicationException("ste_custom", "requiredmtcode");
    	}
    	
    	
	    if(!isNull("frequency") && getInt("frequency")<1){
	    	throw new MXApplicationException("ste_custom", "invalidFrequency");
	    }
	    
    	String sPMnum="",checkString = "",sPmType= "",sRoute= "",sTargetContract="",sCompany="",sLaborCode,sLoginID,sSiteID,sOrgID;
    	String SID="",maximoPassword="",maximoUserName="",maximoDirectory="";
    	int checkInt = 0,pmcounter,tempInt;
        MXServer mxServer =  MXServer.getMXServer();
    	maximoDirectory = mxServer.getConfig().getProperty("mxe.home");
    	SID = mxServer.getConfig().getProperty("mxe.db.url");
    	maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
    	maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
    	
    
		sPmType = getString("PM_TYP");
		sPMnum = getString("PMNUM");
		sTargetContract = getString("contract");
		sSiteID = getString("siteid");
		sOrgID = getString("orgid");
		
//		
//		setValue("exp_dt",getContractExpiry(sSiteID,sTargetContract));
       	
			
    	System.out.println("entering  1 saving of mother --------------------------------");
	    
	    // UPDATE NEXT DATE IF PMCOUNTER = 0
	    
	    if(getInt("frequency")<1){
	    	throw new MXApplicationException("ste_custom", "invalidFrequency");
	    }
	    
	    pmcounter = getInt("pmcounter");
	    if(pmcounter == 0){
	    	
	    		
//		    	checkString = getString("frequency");
//		    	if(checkString == null)
//		  	  	throw new MXApplicationException("ste_custom", "missingFrequency");
//		    	
//		    	checkString = getString("frequnit");
//		    	if(checkString == null)
//		  	  	throw new MXApplicationException("ste_custom", "missingFrequencyUnit");
		    	
		    	
		    	checkString = getString("firstdate");
		    	
		    	 if(checkString != null ){
		    	 	
		    	 	Calendar thecalendar = Calendar.getInstance();
		    	 	
		    		checkString = getString("frequnit");
		    		
		    	 	java.util.Date lastCompDate = getDate("firstdate");
			    	thecalendar.setTime(lastCompDate);
					if(checkString.equalsIgnoreCase("DAYS")){
						//Days Case					
			    	 	tempInt = getInt("frequency");
			    	 	thecalendar.add(thecalendar.DATE, tempInt);
					}else if(checkString.equalsIgnoreCase("WEEKS")){
						//Week Case
			    	 	tempInt = getInt("frequency") * 7;
			    	 	thecalendar.add(thecalendar.DATE, tempInt);
					}
					else if(checkString.equalsIgnoreCase("MONTHS")){
						//Months Case
			    	 	tempInt = getInt("frequency");
			    	 	thecalendar.add(thecalendar.MONTH, tempInt);
					}
					else{
						//Year Case
			    	 	tempInt = getInt("frequency");
			    	 	thecalendar.add(thecalendar.YEAR, tempInt);
					}
					
					
					java.util.Date nextDate = thecalendar.getTime();
					java.util.Date actnextdue_dt = null;
		    	 	
		    	 	
//		    	 	
//		    	 	java.util.Date nextDate = getDate("firstdate");
//		    	 	java.util.Date lastCompDate = null;
//					java.util.Date actnextdue_dt = null;
//					java.util.Date now = new java.util.Date(); 
//					
					
					
					java.util.Date now = new java.util.Date(); 
					while(nextDate.before(now)){
						lastCompDate = nextDate;
				    	thecalendar.setTime(lastCompDate);
						if(checkString.equalsIgnoreCase("DAYS")){
							//Days Case					
				    	 	tempInt = getInt("frequency");
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}else if(checkString.equalsIgnoreCase("WEEKS")){
							//Week Case
				    	 	tempInt = getInt("frequency") * 7;
				    	 	thecalendar.add(thecalendar.DATE, tempInt);
						}
						else if(checkString.equalsIgnoreCase("MONTHS")){
							//Months Case
				    	 	tempInt = getInt("frequency");
				    	 	thecalendar.add(thecalendar.MONTH, tempInt);
						}
						else{
							//Year Case
				    	 	tempInt = getInt("frequency");
				    	 	thecalendar.add(thecalendar.YEAR, tempInt);
						}
						
						nextDate = thecalendar.getTime();
						
					}
		    	 	
		    	 	
		    	 	
		    	 	
		    	 	
		    	 	
		    	 	
		    	 	
		    	 	String sLeadtimeactive = getString("is_leadtime");
			 		int leadtimeInt = getInt("leadtime");
					//
					//	Lead Time Case
					//
					
				    if(leadtimeInt < 0){
				    	leadtimeInt = 0;
				    }
				    leadtimeInt = -1 * leadtimeInt;	
				    			
					if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("Y")){							
			    	 	thecalendar.setTime(nextDate);
			    	 	thecalendar.add(thecalendar.DATE, leadtimeInt);
			    	 	actnextdue_dt = thecalendar.getTime();
					}else if(nextDate != null && sLeadtimeactive.equalsIgnoreCase("N")){
						actnextdue_dt = nextDate;
					}
					
					
					//
					//	End of Lead Time Case
					//
					
					
					// set the computed value to the field
					
					
		    	 	setValue("nextDate",nextDate,11L);
		    	 	setValue("lastCompDate",lastCompDate,11L);
		    	 	setValue("actnextdue_dt",actnextdue_dt,11L);
		    	 	
		    	 	
		    	 	
		    	 	
		    	 }
		    	 else{
		    	 	
		    	 	setValue("nextDate","",11L);
		    	 	setValue("lastCompDate","",11L);
		    	 	setValue("actnextdue_dt","",11L);
		    	 }
	    	 
	    }
	    
	   	if(!isNull("DUR_MAX_DAY") && getInt("DUR_MAX_DAY")<getInt("DUR_MIN_DAY")){
	    	throw new MXApplicationException("ste_custom", "maxdaylessthanminday");
	    }
	    if(!isNull("DUR_MIN_DAY") && getInt("DUR_MAX_DAY")<getInt("DUR_MIN_DAY")){
	    	throw new MXApplicationException("ste_custom", "maxdaylessthanminday");
	    }
	    
	    super.save();
	    
    
    	
    	
    
		
    		
    }	
    
    
    public void appValidate()
        throws MXException, RemoteException
    {
    	
    	
    }



    public void validateEqLoc(boolean flag, boolean flag1)
        throws MXException, RemoteException
    {
        
    }
    
    
}