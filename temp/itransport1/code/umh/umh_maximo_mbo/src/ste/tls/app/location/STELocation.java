package ste.tls.app.location;


import psdi.app.location.*;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.*;
import psdi.app.assetcatalog.*;
import psdi.app.inventory.*;
import psdi.app.equipment.*;
import psdi.app.item.ItemSpecRemote;
import psdi.app.item.ItemStructRemote;
import psdi.app.po.POLineSetRemote;
import psdi.app.route.RouteStopRemote;
import psdi.app.safety.SafetyLexiconSetRemote;
import psdi.mbo.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import java.text.*;


public class STELocation extends Location
    implements LocationRemote, HierarchicalMboRemote
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.11 $
 	 *	@Date Modified $Date: 2006/01/25 01:48:08 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STELocation.java,v $
 	 *	@Revision History Revision 1.11  2006/01/25 01:48:08  adji
 	 *	@Revision History adji20060125: updating for road opening restriction
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2006/01/17 14:31:20  adji
 	 *	@Revision History adji20060117: updating changes for DL Road Restriction
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2006/01/12 04:18:04  adji
 	 *	@Revision History adji20060112: added road restriction application function
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2005/12/14 08:53:48  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/07/22 01:54:58  adji
 	 *	@Revision History adji20050722: update the modified by and modified date only when save method is performed
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/06/22 13:03:52  adji
 	 *	@Revision History adji20050622: added default value for priority and intersection no if no value specified
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/22 10:23:19  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	
    

    public STELocation(MboSet mboset)
        throws MXException, RemoteException
    {	
        super(mboset);
		 
        String KeyValue = mboset.getApp();
	    setValue("lo1", "DIVISION"); 
	    if(KeyValue != null){
	    	if(KeyValue.equalsIgnoreCase("TSTREG")){
	    		setValue("lo1", "DIVISION");    		
	    	}
	    	else if(KeyValue.equalsIgnoreCase("TSTLOC") || KeyValue.equalsIgnoreCase("TSDLOC")){
	    		setValue("lo1", "REGION");    		
	    	}
    	
	    }
	    
    }
    
	

	protected void generateDetectorLoop(String sLocation,String sHas_DL)
	throws MXException, RemoteException
	{
  		String EqNum;
  		String detectorAlarm ;
		NumberFormat nf = NumberFormat.getInstance();
		nf.setMinimumIntegerDigits(2);
			
		try{
			
			
			java.util.Date now = new java.util.Date(); 
			
    		Format formatter;
			formatter = new SimpleDateFormat("yyyy/MM/dd");	
			
			ResultSet rs;
			Statement stmt;	
			
			java.sql.Connection connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
          
			
			stmt = connection.createStatement();
			

			for(int j =1;j<41;j++){
			
				detectorAlarm = nf.format(j);
				EqNum = sLocation + "_" + detectorAlarm ;
						
				stmt.executeUpdate("INSERT INTO EQUIPMENT(FAILURECODE,METER2WEIGHTPRCNT,METER1WEIGHTPRCNT,INVCOST,AVGMETERUNIT2,METERREADING2,CHANGEDATE,CHANGEBY," +
				"TOTDOWNTIME,TOTUNCHARGEDCOST,UNCHARGEDCOST,BUDGETCOST,YTDCOST,TOTALCOST,AVGMETERUNIT,METERREADING,REPLACECOST,PURCHASEPRICE," +
				"ISRUNNING,SITEID,ORGID,EQNUM,LOCATION,DESCRIPTION," +
				"EQPT_TYP,DISABLED,EML_NTFY_SYSADM,EML_NTFY_USER,EQ21,LOOP_TYP,MON_LVL) " +
				" VALUES ('LOOP',0,0,0,0,0,to_date('" + formatter.format(now) + "', 'yyyy/mm/dd'),'"+getString("CHANGEBY")+"',0,0,0,0,0,0,0,0,0,0," + 
				"'Y','TLS','LTA','"+EqNum+"','"+sLocation+"','Detector Loop','DETECTOR LOOP','Y','N','N','"+detectorAlarm+"','S','N') " );
				
			
			
			
			}
		
		
		
			if(connection!=null)connection.close();
			connection=null;

		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
		
		if(!sHas_DL.equalsIgnoreCase("-1")){
  	  		//throw message to the user that Detector Loop has been created
  	  		throw new MXApplicationException("ste_custom", "updatedDetectorLoop");
		}
		
		
		
	}

    public void save()
        throws MXException, RemoteException
    {
       	
		String SID="",maximoPassword="",maximoUserName="",maximoDirectory="";
    	String checkingString = "",sHas_DL="",sParent="",sSiteID="",sOrgID="";
    	String sLocationID = "",sLoc_typ;
    	int nLoop = 0;
    	int tacticalLoop = 0,strategicLoop = 0,countingLoop = 0,bsl2Loop = 0,bsl1Loop = 0,totalLoop = 0;
    	int BsLoop = 0,FaLoop = 0,MiLoop = 0,RaLoop = 0;
    	String S_LOOP_NO,T_LOOP_NO,C_LOOP_NO,B1_LOOP_NO,B2_LOOP_NO,RA_LOOP_NO,MI_LOOP_NO,FA_LOOP_NO,BS_LOOP_NO;
       	MboSetRemote mbosetremote;
        MboRemote mboremote;
        
		sLocationID = getString("location");
		sSiteID =  getString("siteid");
		sOrgID = getString("orgid");
		
		
        setValue("CHANGEDATE", MXServer.getMXServer().getDate(), 2L);
        setValue("CHANGEBY", getUserInfo().getUserName(), 2L);
        setValue("SITEID", getUserInfo().getSite(), 2L);
		
		
        
        if(!toBeAdded() ){
        	
			      	  
       	}else{
       		
			
			sParent = getString("lo3").toUpperCase();
			setValue("lo3","");
			setValue("parent",sParent,2L);
       	}
       	
       	
       	setValue("priority","1");
       	
       	if(isNull("INTERSEC_NUM")){
       		setValue("INTERSEC_NUM","-");       		
       	}
       	
//       	if( getString("orr").equalsIgnoreCase("Y")){
//				setValue("orr","N");
//				setValue("orrirr","O");
//		}
//       	else if (getString("irr").equalsIgnoreCase("Y"))
//		{	
//				setValue("orr","N");
//				setValue("orrirr","I");
//		}
//		else
//				setValue("orrirr","");

        super.save();
        
       	sLoc_typ = getString("loc_typ");
        
       	checkingString = getString("HAS_DL");
       	sHas_DL = getString("lo2");
       	if(checkingString.equalsIgnoreCase("Y") ){
       		//check if Detector Loop Has Exist
       		
       		try{
       			
	       		java.sql.Connection connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
	          
				ResultSet rs;
				Statement stmt;	
				
				
				stmt = connection.createStatement();
	       		rs = stmt.executeQuery("select count(*) as noOfEqnum from equipment where location = '"+sLocationID+"' " +
				" and orgid = '"+sOrgID+"' and siteid = '"+sSiteID+"' and eqpt_typ = 'DETECTOR LOOP' ");
				
				if(rs.next()){
					nLoop =	rs.getInt("noOfEqnum");
					if(nLoop < 1){     
		      	  	 	  	generateDetectorLoop(sLocationID,sHas_DL);
					}
				}
				
				if(connection!=null)connection.close();
				connection=null;
	
			}				
			catch(Exception e){
				System.out.println(e.toString());
			}
		
			
      	    
				
		}
		
		
		/*
		 *	Road Opening Restriction
		 */
		 
		 
		String roarapp = getThisMboSet().getApp();

		if(roarapp!=null && roarapp.equalsIgnoreCase("TSDROAR")){
			
			
			if(isNull("IMP_RSTC")){
				
				setValue("LO14","",11L);
				
			}
			else if(!isNull("IMP_RSTC") && isNull("LO14")){
								
				setValue("LO14","2",11L);
			}			
			else if(!isNull("IMP_RSTC") && !isNull("LO14") && getInt("LO14")>1){
			
				if(!isNull("IMP_RSTC")){
					
					if(getString("IMP_RSTC").equalsIgnoreCase("Y")){
						/*
						 *	Move previous data to last entered data
						 */
						 if(isNull("Y_START")){					 	
							throw new MXApplicationException("ste_custom", "YImposeStart");
						 }
						 setValue("Y_START_LAST",getDate("Y_START"));
						 setValue("Y_END_LAST",getDate("Y_END"));
					}
					else if(getString("IMP_RSTC").equalsIgnoreCase("N")){
						
						if(isNull("N_DATE")){
							throw new MXApplicationException("ste_custom", "NImposeStart");
						}
						if(isNull("IMP_RMK")){						
							throw new MXApplicationException("ste_custom", "NImposeRestrictionRemark");
						}
						
						 setValue("N_DATE_LAST",getDate("N_DATE"));
					}
					
					
					
				}
				
				
					Connection connection = null;
					ResultSet rs;   
					String sLocation = getString("location");
					String sSiteid = getString("siteid");
					java.util.Date lastestReinstatementDate = null;
					String sSQL = "";
					int tempInt = 0;
					
					connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
		            
					
					
	//			try{
	//				
	//				Statement stmt = connection.createStatement();
	//				
	//				/*
	//				 *	Query to find at least 1 workoder which is not in status CLOSE or CAN and wo19 is null
	//				 */
	//				 
	//				sSQL = " select count(*) as outstandingWO from maximo.workorder where " +
	//				" wojp1 in ('TSDWO','TSDWOCON') and " +
	//				" wonum in ( " +
	//				" select distinct parent from maximo.workorder where " +
	//				" location='"+sLocation+"' and siteid='"+sSiteid+"' and eqnum in ( " +
	//				" select distinct eqnum from maximo.equipment where siteid='"+sSiteid+"' and " +
	//				" location='"+sLocation+"' and disabled='N' ) and wo19 is null and status not in ('CLOSE','CAN') and problemcode='FAULTY' " +
	//				" and wojp1 in ('TSDWO','TSDWOCON') " +
	//				" ) and siteid='"+sSiteid+"' and status not in ('CLOSE','CAN') and origin_wo is not null and wo19 is null " ;
	//				
	//				rs = stmt.executeQuery(sSQL);
	//		    	if(rs.next()){			    			
	//					tempInt = rs.getInt("outstandingWO");					
	//				}
	//				
	//				rs.close();
	//				rs = null;
	//				
	//				System.out.println("outstandingWO = "+tempInt);
	//				
	//			}				
	//			catch(Exception e){
	//				System.out.println(e.toString());
	//			}
	//				
	//				
	//				if(tempInt>0){
	//					/*
	//					 *	Set Error Message
	//					 */
	//					 throw new MXApplicationException("ste_custom", "OutStandingWOImposeRestriction");
	//				}
					
				try{
					
					Statement stmt = connection.createStatement();
					/*
					 *	Query the latest end date
					 */
					 
//					sSQL = " select max(reinst_dt) as LatestDate from maximo.workorder where " +
//					" wojp1 in ('TSDWO','TSDWOCON') and " +
//					" location='"+sLocation+"' and siteid='"+sSiteid+"' and eqnum in ( " +
//					" select distinct eqnum from maximo.equipment where siteid='"+sSiteid+"' and " +
//					" location='"+sLocation+"' and disabled='N' ) and wo19 is null and status='CLOSE' and problemcode='FAULTY' " +
//					" and parent in (select distinct wonum from workorder where siteid='"+sSiteid+"' " +
//					" and wojp1 in ('TSDWO','TSDWOCON') and origin_wo is not null and wo19 is null and status='CLOSE' ) " ;
//				
//				
				
					sSQL = " select max(reinst_dt) as LatestDate from maximo.workorder where " +
					" wojp1 in ('TSDWO','TSDWOCON') and " +
					" location='"+sLocation+"' and siteid='"+sSiteid+"' and status  in ('CLOSE') and eqnum like '"+sLocation+"_%'  and wo19 is null  and problemcode='FAULTY' " +
					" and parent in (select distinct wonum from workorder where siteid='"+sSiteid+"' " +
					" and wojp1 in ('TSDWO','TSDWOCON') and origin_wo is not null and wo19 is null  and status  in ('CLOSE')) " ;
				
				
				
					rs = stmt.executeQuery(sSQL);
			    	if(rs.next()){	
			    	
			    		lastestReinstatementDate = rs.getDate("LatestDate");					
						
					}
					
					rs.close();
					rs = null;
					
					
	//				/*
	//				 *	Move the latest end date
	//				 */
	//				
	//				if(!isNull("LTST_REINST_DT")){
	//					setValue("LST_REINST_DT",getDate("LTST_REINST_DT"));
	//				}
	
					if(lastestReinstatementDate!=null){
						
						
					System.out.println("lastestReinstatementDate = "+lastestReinstatementDate);
						setValue("LST_REINST_DT",lastestReinstatementDate);
						/*
						 *	Clear Impose Restriction Field and update wo19 to 1 for all related workorder
						 */
						 
						
						/*
						 *	Parent WO
						 */
						
//						sSQL=" UPDATE MAXIMO.WORKORDER SET WO19 = 1 WHERE " + 
//						" WOJP1 IN ('TSDWO','TSDWOCON') AND " +
//						" WONUM IN ( " +
//						" select distinct parent from maximo.workorder where " +
//						" location='"+sLocation+"' and siteid='"+sSiteid+"' and eqnum in ( " +
//						" select distinct eqnum from maximo.equipment where siteid='"+sSiteid+"' and " +
//						" location='"+sLocation+"' and disabled='N' ) and wo19 is null and problemcode='FAULTY' " +
//						" and wojp1 in ('TSDWO','TSDWOCON') and status='CLOSE' " +
//						" ) AND SITEID='"+sSiteid+"' AND STATUS='CLOSE' AND ORIGIN_WO IS NOT NULL AND WO19 IS NULL " ;
//					
						sSQL=" UPDATE MAXIMO.WORKORDER SET WO19 = 1 WHERE " + 
						" WONUM IN ( " +
						" select distinct parent from maximo.workorder where " +
						" location='"+sLocation+"' and problemcode like 'FAULTY' and wo19 is null  " +
						" and siteid='"+sSiteid+"' and wojp1 in ('TSDWO','TSDWOCON') " +
						" and status not in ('CAN') and istask='Y' )" ;
						
						
						stmt.executeUpdate(sSQL);
						
						/*
						 *	Task WO
						 */ 
						 
//						sSQL=" UPDATE MAXIMO.WORKORDER SET WO19 = 1 WHERE " + 
//						" WOJP1 IN ('TSDWO','TSDWOCON') AND " +
//						" LOCATION='"+sLocation+"' AND SITEID='"+sSiteid+"' AND EQNUM IN ( " +
//						" select distinct eqnum from maximo.equipment where siteid='"+sSiteid+"' and " +
//						" location='"+sLocation+"' and disabled='N' ) AND WO19 IS NULL AND STATUS='CLOSE' AND PROBLEMCODE='FAULTY' " +
//						" AND PARENT IN (select distinct wonum from workorder where siteid='"+sSiteid+"' " +
//						" and wojp1 in ('TSDWO','TSDWOCON') and origin_wo is not null and wo19=1 and status='CLOSE') " ;
//						
						sSQL=" UPDATE MAXIMO.WORKORDER SET WO19 = 1 WHERE " + 
						" location='"+sLocation+"' and problemcode like 'FAULTY' and wo19 is null  " +
						" and siteid='"+sSiteid+"' and wojp1 in ('TSDWO','TSDWOCON') " +
						" and status not in ('CAN') and istask='Y' " ;
						 
						stmt.executeUpdate(sSQL);
						
						
						setValue("IMP_RSTC","");
						setValue("N_DATE","");
						setValue("Y_START","");
						setValue("Y_End","");
						 
					}
					
					
					
					
					
					if(connection!=null){
						connection.close();
						connection=null;
					}
					
				
				}				
				catch(Exception e){
					System.out.println(e.toString());
				}

			
				setValue("LO14","",11L);
			
			}
			
			
			
			
			 
			
		}
			
        
    }
    


    public void add()
        throws MXException, RemoteException
    {
        super.add();
    }



    public void modify()
        throws MXException, RemoteException
    {
//		super.modify();
//		if (isNew() || toBeUpdated())
//        {
//               	System.out.println(" Inside Modify 2");
//				if  (getString("irr").equalsIgnoreCase("Y"))
//				{
//				System.out.println(" Inside Modify 3");
//				setValue("orr","N");
//				setValue("orrirr","I");
//				
//				}
//				else if( getString("orr").equalsIgnoreCase("Y"))
//				{
//				System.out.println(" Inside Modify 1");
//				setValue("irr","N");
//				setValue("orrirr","O");				
//				}	
//				else if(getString("orr").equalsIgnoreCase("N") && getString("irr").equalsIgnoreCase("N"))
//				{
//					setValue("orrirr","");	
//				}
//				else
//				setValue("orrirr","");	
//		}
//	super.modify();
	}	

}


