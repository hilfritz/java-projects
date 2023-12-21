
package ste.tls.app.location;


import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.AppServiceRemote;
import psdi.server.MXServer;
import psdi.util.MXException;
import psdi.util.MXSystemException;
import psdi.util.*;
import psdi.mbo.MboValue;
import psdi.server.*;
import psdi.security.UserInfo;
import psdi.mbo.MboSet ;
import java.sql.*;
import java.util.Calendar;
import java.util.GregorianCalendar;




public class FldYStart  extends MboValueAdapter
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2006/03/27 02:23:04 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: FldYStart.java,v $
 	 *	@Revision History Revision 1.1  2006/03/27 02:23:04  adji
 	 *	@Revision History adji20060327: update Y_Start field for Road Opening Restriction Application
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:46:17  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */

	

    public FldYStart(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    
    
    public void validate()
        throws MXException, RemoteException
    {	
		
    	/*
    	 *	Date Validation
    	 */
    	String sY_Start = "",sSiteID="",sOrgID="",sY_End_Last="",sSQL="";
    	sY_Start = getMboValue("Y_START").getString();
    	sSiteID = getMboValue("SITEID").getString();
    	sOrgID = getMboValue("ORGID").getString();
    	
    	java.util.Date ltstLoopReinstatementDt = null;
		Connection connection = null;
		ResultSet rs;   
		String sLocation = getMboValue("location").getString();
    	
    	connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
		
		try{
					
			Statement stmt = connection.createStatement();
			/*
			 *	Query the latest end date
			 */
			 
			sSQL = " select max(reinst_dt) as LatestDate from maximo.workorder where " +
			" wojp1 in ('TSDWO','TSDWOCON') and " +
			" location='"+sLocation+"' and siteid='"+sSiteID+"' and eqnum in ( " +
			" select distinct eqnum from maximo.equipment where siteid='"+sSiteID+"' and " +
			" location='"+sLocation+"' and disabled='N' ) and wo19 is null and status='CLOSE' and problemcode='FAULTY' " +
			" and parent in (select distinct wonum from workorder where siteid='"+sSiteID+"' " +
			" and wojp1 in ('TSDWO','TSDWOCON') and origin_wo is not null and wo19 is null and status='CLOSE' ) " ;
		
			rs = stmt.executeQuery(sSQL);
	    	if(rs.next()){	
	    	
	    		ltstLoopReinstatementDt = rs.getDate("LatestDate");					
				
			}
			
			rs.close();
			rs = null;
	
			
		
		}				
		catch(Exception e){
			System.out.println(e.toString());
		}
    
    	
    	
    	
        sY_End_Last = getMboValue("Y_END_LAST").getString();
        Calendar thecalendar = new GregorianCalendar();
    	
    	if(sY_Start!="" && sY_Start.length()>1){
    	
			/*
			 *	Begin calculation for others 
			 */
			 
            java.util.Date y_start = getMboValue("Y_START").getDate();
    		
    		if(ltstLoopReinstatementDt!=null){
    			
            	System.out.println("ltstLoopReinstatementDt = "+ ltstLoopReinstatementDt )	;
            	System.out.println("ltstLoopReinstatementDt.after(y_start) = "+ ltstLoopReinstatementDt.after(y_start) );
            	
    			if(ltstLoopReinstatementDt.after(y_start)){    				
					throw new MXApplicationException("ste_custom", "YstartLessThanLatest");
    			}
    		}
    		
    		/*
    		 *	Getting the parameter
    		 */
    		 
    		int numDays = 0;
    		int numMonths = 0;
    		
       		try{
       			
			Statement stmt;	
			stmt= connection.createStatement();
			rs = stmt.executeQuery("select * from dyna_list where list_name='RoadRestrictionVar' " +
			" and orgid = '"+sOrgID+"' and siteid = '"+sSiteID+"' ");
			
			
	    	
			while (rs.next()) {
				if(rs.getString("name").equalsIgnoreCase("NumDays")){
					numDays = rs.getInt("value");
				}
				if(rs.getString("name").equalsIgnoreCase("NumMonths")){
					numMonths = rs.getInt("value");
				}
			}
			rs.close();
			rs=null;
			
			System.out.println("variable days used = " + numDays);
			System.out.println("variable months used = " + numMonths);
    		
	
			}				
			catch(Exception e){
				System.out.println(e.toString());
			}
			
            if(sY_End_Last!="" && sY_End_Last.length()>1){
            
            	java.util.Date y_end_last = getMboValue("Y_END_LAST").getDate();
            	java.util.Date y_start_last = getMboValue("Y_START_LAST").getDate();
            	if(y_start.after(y_start_last) && y_start.before(y_end_last)){
					throw new MXApplicationException("ste_custom", "YstartInBetweenStart");
            	}
            	
	            thecalendar.setTime(y_end_last);
	            thecalendar.add(thecalendar.DATE, numDays);
	            java.util.Date y_start1 = thecalendar.getTime();
	            
	            if(y_start.before(y_start1)){
	            	/*
	            	 *	Y_START must be greater than Y_END_LAST + numDays
	            	 */
	                    Object aobj1[] = {
	                        Integer.toString(numDays)
	                    };
					throw new MXApplicationException("ste_custom", "YstartLessThanRequired",aobj1);
	            }
            
            }
            
            thecalendar.setTime(y_start);
            thecalendar.add(thecalendar.MONTH, numMonths);
            java.util.Date y_end = thecalendar.getTime();            
			getMboValue("y_end").setValue(y_end);            
    	
    	
    		try{
    			
				if(connection!=null){
					connection.close();
					connection=null;
				}
			
			
			}				
			catch(Exception e){
				System.out.println(e.toString());
			}
			
    	}
    	
		

		
        
    }

}