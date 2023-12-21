package ste.tls.app.pm;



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



public class STEPM extends PM 
     implements PMRemote, HierarchicalMboRemote, LinkedMboRemote, AncMbo
{
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2006/04/27 09:03:36 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEPM.java,v $
 	 *	@Revision History Revision 1.5  2006/04/27 09:03:36  adji
 	 *	@Revision History adji20060428: added additional check to prevent user from entering frequency less than 1
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:24:24  adji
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
		
		setValue("exp_dt",getContractExpiry(sSiteID,sTargetContract));
       	
    	
    	
		
//			
//			if(sPmType.equalsIgnoreCase("D")){
//				sTargetContract = "INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("M")){
//				sTargetContract = "MAINT_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("POLE_P")){
//				sTargetContract = "PAINT_CTRT_AFT";
//			}
//			else if(sPmType.equalsIgnoreCase("POLE_M")){
//				sTargetContract = "POLE_MAINT_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("POLE_D")){
//				sTargetContract = "POLE_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("LED_D")){
//				sTargetContract = "LED_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("LED_M")){
//				sTargetContract = "LED_MAINT_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("LED_W")){
//				sTargetContract = "LED_WRTY_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("ASP_D")){
//				sTargetContract = "ASP_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("PEST")){
//				sTargetContract = "CTLR_MAINT_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("LOOP_M")){
//				sTargetContract = "LOOP_MAINT_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("PB_D")){
//				sTargetContract = "PB_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("BUZZ_D")){
//				sTargetContract = "BZ_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("CD_D")){
//				sTargetContract = "CD_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("CTLR_D")){
//				sTargetContract = "CTLR_INSTL_CTRT";
//			}
//			else if(sPmType.equalsIgnoreCase("CTLR_M")){
//				sTargetContract = "CTLR_MAINT_CTRT";
//			}
//			
	    	
			
	    
	    // UPDATE NEXT DATE IF PMCOUNTER = 0
	    pmcounter = getInt("pmcounter");
	    if(pmcounter == 0){
	    	
//	    	if(sSiteID.equalsIgnoreCase("TLS")){
//	    		    		
//		    	 	setValue("nextDate","",11L);
////		    	 	setValue("lastCompDate","",11L);
//		    	 	setValue("actnextdue_dt","",11L);
//		    	 	
//	    	}
//	    	else{
	    		
	    		
//    			System.out.println("Updating PM data for site  " + sSiteID);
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
	    	 
//	    	}
	    	
	    	
	    	
	    	
	    	
	    }
	    
	    
	    
    	checkString = getString("IS_CNTRTOR_SCHD");
    	
    	
	    super.save();
		
//		//initialize contractor schedule if necessary based on contract ID
//		if(toBeAdded() || checkString.equalsIgnoreCase("Y") ){
//			
//					
//				
//			String SQLstatement = "";
//				
//			try{
//				
//			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
//			
//			java.sql.Connection  con = null;
//			ResultSet rs,rs1;
//			Statement stmt,stmt1;	
//			
//			con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
//			
//			stmt = con.createStatement();
//			stmt1 = con.createStatement();
//		
//		
//			//inserting new records into database						
//			stmt1.executeUpdate("delete from maximo.pm_schd_dt where pmnum = '"+sPMnum+"' and siteid = '"+sSiteID+"' and ORGID = '" + sOrgID + "'");
//				
//			
//			if(!isNull("PM_TYP") && !isNull("contract")){	
//				
//				//getting company ID 
//				sCompany = "";
//				rs = stmt.executeQuery("SELECT VENDOR FROM SERVICECONTRACT WHERE CONTRACT = '"+sTargetContract+"'  " + 
//					" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  ORDER BY VENDOR");
//					   
//				
//				if(rs.next()){			
//				sCompany = rs.getString("VENDOR");
//				}
//				rs.close();
//				rs = null;
//				
//				
//				
//				if(sCompany != null){
//					
//					checkInt = 0;
//					//check if company record already exist in the Contractor Schedule database
//					rs = stmt.executeQuery("select count(*) as checkingInt from maximo.pm_schd_lst where LST_UID = '"+sCompany+"'  " + 
//					" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "'  ");
//					
//			    	if(rs.next()){			
//					checkInt = rs.getInt("checkingInt");
//					}
//					rs.close();
//					rs = null;	
//			
//					if(checkInt == 0){
//						//initialize contractor schedule data to insert new records
//						//getting laborcode and login ID
//						sLaborCode = "";
//						sLoginID = "";
//						
////						rs = stmt.executeQuery("select usrname,laborcode from maxusergroups where laborcode in  " + 
////						" (select distinct laborcode from companies where company = '"+sCompany+"' " +
////						" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' )  ");
////						   
////				    	if(rs.next()){
////						sLaborCode = rs.getString("laborcode");
////						sLoginID = rs.getString("usrname");
////						}
////						rs.close();
////						rs = null;
////						
////						if(sLoginID.length() > 1){
////							
////							//initialize contractor schedule based on give contract ID 
////							
////							rs = stmt.executeQuery("select usrname,laborcode from maxusergroups where laborcode in  " + 
////							" (select distinct laborcode from companies where company = '"+sCompany+"' " +
////							" and ORGID = '" + sOrgID + "' and SITEID = '" + sSiteID + "' )  ");
////							   
////					    	if(rs.next()){
////							sLaborCode = rs.getString("laborcode");
////							sLoginID = rs.getString("usrname");
////							}
////							rs.close();
////							rs = null;
////							
////					
////						} //end of sLaborCode.length() > 1 && sLoginID.length() > 1	
//						
//							
//							
//						//inserting new records into database						
//						stmt.executeUpdate("INSERT INTO maximo.pm_schd_lst (LST_UID,USRNAME,LABORCODE,SITEID,ORGID,LST_DESC) " +
//						" VALUES ('"+sCompany+"','"+sLoginID+"','"+sLaborCode+"','"+sSiteID+"','"+sOrgID+"','"+sCompany+" Schedule Data' )" );
//						
//						
//								
//						
//						
//						
//						
//					}//end of checkInt == 0
//					
//					
//					//insert new records to Company Schedule Date				
//					rs = stmt.executeQuery("SELECT * FROM pm_routes where LOC_TYP <> 'JUNCTION' and pmnum = '"+sPMnum+"' and siteid = '"+sSiteID+"'  ORDER BY JUNC_TYP");
//					
//					
//					String sLocation = "",sJunc_typ = "",sLoc_typ = "";
//					
//					SQLstatement = "select distinct location from pm_routes where location is not null and LOC_TYP = 'JUNCTION' and pmnum = '"+sPMnum+"' and siteid = '"+sSiteID+"'    " ;
//					
//					
//					
//					while (rs.next()) {
//						
//						sJunc_typ = rs.getString("junc_typ");
//						sLocation = rs.getString("location");
//						sLoc_typ = rs.getString("loc_typ");
//						
//						if(sLocation != null ){
//							
//							if(sLoc_typ.equalsIgnoreCase("DIVISION") && sJunc_typ != null){
//								//division case
//								SQLstatement = SQLstatement + " UNION " +
//								"select distinct location from locations where parent in ( " +
//								" select distinct location from locations where parent = '"+sLocation+"' " +
//								" ) and junc_typ = '"+sJunc_typ+"'   and loc_typ = 'JUNCTION'  and siteid = '"+sSiteID+"' " ;
//								
//					
//							}else if(sLoc_typ.equalsIgnoreCase("REGION")  && sJunc_typ != null){
//								//region case
//								SQLstatement = SQLstatement + " UNION " +
//								"select distinct location from locations where parent = '"+sLocation+"' " +
//								"  and junc_typ = '"+sJunc_typ+"'   and loc_typ = 'JUNCTION'  and siteid = '"+sSiteID+"' " ;
//								
//							}else if(sLoc_typ.equalsIgnoreCase("DIVISION") && sJunc_typ == null){
//								//division case with null junction type
//								SQLstatement = SQLstatement + " UNION " +
//								"select distinct location from locations where parent in ( " +
//								" select distinct location from locations where parent = '"+sLocation+"' " +
//								" ) and loc_typ = 'JUNCTION'  and siteid = '"+sSiteID+"' " ;
//								
//					
//							}else if(sLoc_typ.equalsIgnoreCase("REGION")  && sJunc_typ == null){
//								//region case with null junction type
//								SQLstatement = SQLstatement + " UNION " +
//								"select distinct location from locations where parent = '"+sLocation+"' " +
//								"  and loc_typ = 'JUNCTION'  and siteid = '"+sSiteID+"' " ;
//								
//							}
//							
//							
//							
//						}else if(sJunc_typ != null ){
//							//Global Junction Case							
//							SQLstatement = SQLstatement + " UNION " +
//							"select distinct location from locations where junc_typ = '"+sJunc_typ+"'  and loc_typ = 'JUNCTION' and siteid = '"+sSiteID+"' ";
//						}
//						
//						
//						
//						
//						
//						
//					}
//					
//					rs.close();
//					rs = null;
//					
//					
//					//System.out.println(SQLstatement);
//					
//					//getting location ID to insert into contractor Schedule
//					rs = stmt.executeQuery(SQLstatement);
//					
//					while (rs.next()) {
//						
//						sLocation = rs.getString("location");
//					
//						checkInt = 1;
//						//getting unique ID
//						rs1 = stmt1.executeQuery("select max(LST_ID) as MAXJOB from maximo.pm_schd_dt  ");
//						
//				    	if(rs1.next()){			
//						checkInt = rs1.getInt("MAXJOB");
//						checkInt++;
//						}
//						rs1.close();
//						rs1 = null;	
//					
//						
//						//inserting new records into database						
//						stmt1.executeUpdate("INSERT INTO maximo.pm_schd_dt (LST_ID,LST_UID,PMNUM,PM_TYP,LOCATION,SITEID,ORGID) " +
//						" VALUES ("+checkInt+",'"+sCompany+"','"+sPMnum+"','"+sPmType+"','"+sLocation+"','"+sSiteID+"','"+sOrgID+"' )" );
//						
//						
//						
//					}
//					rs.close();
//					rs = null;
//					
//					
//	    
//					
//					
//				}//end of sCompany != null
//				
//				
//				
//			
//			
//	    	}// end of PMtype and contract
//			    	
//		    	
//		    	
//			if(con!=null)con.close();
//			con=null;
//		    	
//		    	
//		    	
//		    	
//		    	
//				
//			}				
//			catch(Exception e){
//				System.out.println(e.toString());
//			}
//			    	
//		    		
//		    	
//		    
//		    	
//		    checkString = getString("pm2");
//    	
//			if(!checkString.equalsIgnoreCase("-1")){
//	  	  		
//	  	  		
//		    	setValue("IS_CNTRTOR_SCHD","N");
//				
//		    	super.save();
//		    	
//		    	//throw message to the user that Contractor Schedule has been created/reset
//		    	if(!toBeAdded())
//	  	  		throw new MXApplicationException("ste_custom", "updatedContractorSchedule");
//	  	  		
//			}else{
//				setValue("pm2","");
//		    	setValue("IS_CNTRTOR_SCHD","N");
//		    	super.save();
//			}
//		
//		    	
//		    	
//		    	
//		}//end of toBeAdded() 
    	
    	
    	
    
		
		
    		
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