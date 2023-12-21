/*
 * MAXSendSMS.java
 *
 * Created on January 11, 2005, 4:05 PM
 */
package ste.umh.workflow;

import psdi.mbo.*;
import psdi.app.workorder.*;
import psdi.util.*;
import java.rmi.*;
import psdi.server.*;
import java.net.InetAddress;
import psdi.security.SecurityServiceRemote;
import psdi.util.MXAccessException;
import psdi.util.MXSession;
import psdi.security.*;
import java.text.*;
import java.util.*;
import java.io.*;
import psdi.app.workorder.*;
import psdi.workflow.*;
import java.sql.*;
import oracle.jdbc.driver.*;
import java.sql.*;
import psdi.app.company.*;
import psdi.app.signature.*;
import psdi.app.labor.*;
import psdi.workflow.*;
import java.sql.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class MAXSendSMSSpcEqpt extends psdi.workflow.CustomAction implements psdi.workflow.CustomActionInterface 
{

     	/*
 	 *	This class is used to send SMS
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 11:13:39 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: MAXSendSMSSpcEqpt.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 11:13:39  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public boolean applyCustomAction(WFMboRemote wfmboremote, String s, java.util.Date date)
        throws MXException, RemoteException
    {
        System.out.println("sending sms");
        SendSMS(wfmboremote);
        return true;
    }
    
    protected static void SendSMS(WFMboRemote wfmboremote) throws MXException, RemoteException
    {
        MXServer mxserver = MXServer.getMXServer();
        UserInfo ui = mxserver.getSystemUserInfo();
        
        String WO_ID = "";
        String Equipment_No = "";
        String Location_Code = "";
        String Work_Order_Priority = "";
        String Reported_Problem_Code = "";
        String Problem_Desc = "";
        String Contract = "";
//        String Phone_No [] = new String[0];
        String Phone_No [] = getPhoneforSMS(wfmboremote);
        String Password = "";
        String SiteID = "";
        
        String WFID = "";
        
        String SID = mxserver.getConfig().getProperty("mxe.db.url");
    	String maximoPassword = mxserver.getConfig().getProperty("mxe.db.password");
    	String maximoUserName = mxserver.getConfig().getProperty("mxe.db.user");
        
        if (!wfmboremote.isNull("wonum"))
            WO_ID = wfmboremote.getString("wonum");
        if (!wfmboremote.isNull("eqnum"))
            Equipment_No = wfmboremote.getString("eqnum");
        if (!wfmboremote.isNull("location"))
            Location_Code = wfmboremote.getString("location");
        if (!wfmboremote.isNull("rept_problemcode")){
        	
        	try{
        		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				
				java.sql.Connection  con = null;
				Statement stmt;
				ResultSet rs;	
				
				con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
				
				stmt = con.createStatement();
				
				// query records from database						
				rs = stmt.executeQuery("select FC_TO_ITPT from maximo.failurelist " +
				"where failurecode='" + wfmboremote.getString("rept_problemcode") + "' "+
				"and parent =(select failurelist from maximo.failurelist "+
				"where failurecode='"+wfmboremote.getString("rept_failurecode")+"' and parent is null)");
				
				System.out.println("select FC_TO_ITPT from maximo.failurelist " +
				"where failurecode='" + wfmboremote.getString("rept_problemcode") + "' "+
				"and parent =(select failurelist from maximo.failurelist "+
				"where failurecode='"+wfmboremote.getString("rept_failurecode")+"' and parent is null)");
				
				if(rs.next()){
					System.out.println("Retrieve problem code");
					Reported_Problem_Code = rs.getString(1);
				}
				
				System.out.println("Retrieve problem code finish");
				
        	}catch(Exception e){
        		System.out.println(e);
        	}
//        	FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
//            failurelistsetremote.setWhere("failurecode='" + wfmboremote.getString("rept_problemcode") + "'");
//            FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
//            failurelistsetremote.reset();
            
        }
        if (!wfmboremote.isNull("wopriority"))
            Work_Order_Priority = wfmboremote.getString("wopriority");
        if (!wfmboremote.isNull("description"))
            Problem_Desc = wfmboremote.getString("description");
        if (!wfmboremote.isNull("contract"))
            Contract = wfmboremote.getString("contract");
        if (!wfmboremote.isNull("wfid"))
            WFID = wfmboremote.getString("wfid");
        if (!wfmboremote.isNull("siteid"))
            SiteID = wfmboremote.getString("siteid");
		
		Connection connection = null;
        try{
            /*
             *	Construct SMS message
             */
            String smsMessage = new String();
		    smsMessage = smsMessage.concat("#");
            smsMessage = smsMessage.concat(WO_ID);
            smsMessage = smsMessage.concat("#");
            smsMessage = smsMessage.concat(Reported_Problem_Code);
            smsMessage = smsMessage.concat("#");
            smsMessage = smsMessage.concat(Equipment_No);
            smsMessage = smsMessage.concat(" is Up");
            
            String themessage = "";
            if (smsMessage.length()>148)
                themessage = smsMessage.substring(0, 148);
            else
                themessage = smsMessage;
            /*
		     *	Create a connection to the database
		     */
		    
	            connection = mxserver.getDBManager().getConnection(ui.getConnectionKey());
	            
	            Statement statement = connection.createStatement();
		    PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'MM-DD-YYYY HH24:MI:SS') from dual");
		    
		    /*
		     *	Get System Date/Time
		     */
		    ResultSet rset = pstmt.executeQuery();
		    rset.next();
		    String datetime = rset.getString(1);
		    rset.close();
		    rset = null;
		    pstmt.close();
		    
		    String SQLstatement = new String();
	            SQLstatement= "alter session set NLS_DATE_FORMAT = 'MM-DD-YYYY HH24:MI:SS'";
		    statement.executeUpdate(SQLstatement);
            
            /*
             *	Connect to MAXIMO Database to retrieve the Contractor Phone No.
             *	Copy it into String array.
             *	Save each phone number into UMH_SMS_TEMP_T table
             */
            for(int totalPhone =0;totalPhone<Phone_No.length;totalPhone++)
            {
                SQLstatement = "INSERT INTO UMHINTERFACE.UMH_SMS_TEMP_T VALUES('" + datetime + "', '" + 
                    themessage + "','" + Phone_No[totalPhone] + "', 'false')";
            
                statement.executeUpdate(SQLstatement);
            }
            
            /*
             *	INSERT INTO UMH_SMS_WORKFLOW
             */
//            SQLstatement = "INSERT INTO UMHINTERFACE.UMH_SMS_WORKFLOW VALUES('" + WO_ID + "', '" + 
//                    WFID + "','" +SiteID + "', '')";
//            
//            statement.executeUpdate(SQLstatement);
            
            /*
             *	Close UMH_SMS_TEMP_T table connection.
             *	Close database connection.
             */
            
            statement.close();
            connection.close();
		}
        catch (SQLException e) 
        {
            System.out.println("SQL Exception :"+e);
	    // Could not connect to the database
		}	
    }
    
    protected static String [] getPhoneforSMS(WFMboRemote wfmboremote) throws RemoteException, MXException
    {
        String EqNum = wfmboremote.getString("eqnum").trim();
        String wopriority = wfmboremote.getString("wopriority").trim();
        String contract = wfmboremote.getString("contract").trim();
        String phoneno[] = new String[0];
        String siteid = wfmboremote.getString("siteid").trim();
        Vector thevector = new Vector();
        
        if (siteid.equals("EMAS"))
        {
            if ( EqNum.equalsIgnoreCase("staging") || EqNum.equalsIgnoreCase("emaslink") 
                || EqNum.equalsIgnoreCase("glidelink") || EqNum.equalsIgnoreCase("ftpfail") || EqNum.equalsIgnoreCase("ealink")
				|| EqNum.equalsIgnoreCase("pgslink") ){
                
                // get the labor code of each user under maintenance team
                MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote) wfmboremote.getMboSet("WO_MXUSRGRP");
                mxgrp.setWhere("grpname='GP_SYSADM'");
                String laborcode [] = new String [mxgrp.count()];
                String temp1[] = new String[mxgrp.count()];
                //phoneno = new String[mxgrp.count()];
        
                for (int i=0; i<mxgrp.count(); i++){
                    MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote) mxgrp.getMbo(i);
                    laborcode[i] = mxusr.getString("usrname");
                }

                // get the phone number of each labor code
                LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");
                for (int i=0; i<laborcode.length; i++){
                    laborset.setWhere("laborcode='" + laborcode[i] + "'");
                    laborset.reset();
                    if (!laborset.isEmpty()){
                        LaborRemote labor = (LaborRemote) laborset.getMbo(0);
                        if (!labor.isNull("mobilephone")){
                            thevector.add(labor.getString("mobilephone"));
                        }
                    }
                }
                
            }

            if ( wopriority.equals("3")){

                // get the labor code of each user under system admin
                MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote) wfmboremote.getMboSet("WO_MXUSRGRP");
                mxgrp.setWhere("grpname='EM_SUPERVISOR'");
                String laborcode [] = new String[mxgrp.count()];
                String temp1 [] = new String[mxgrp.count()];
                
                for (int i=0; i<mxgrp.count(); i++){
                    MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote) mxgrp.getMbo(i);
                    laborcode[i] = mxusr.getString("usrname");
                }
                
                // get the phone number of each labor code
                LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");
                for (int i=0; i<laborcode.length; i++)
                {
                    laborset.setWhere("laborcode='" + laborcode[i] + "'");
                    laborset.reset();
                    if (!laborset.isEmpty())
                    {
                        LaborRemote labor = (LaborRemote) laborset.getMbo(0);
                        if (!labor.isNull("mobilephone"))
                        {
                            thevector.add(labor.getString("mobilephone"));
                        }
                    }
                }
            }
            
            
        }
        
        if (!contract.equalsIgnoreCase("") && !EqNum.equalsIgnoreCase("smsservice") &&
        	!EqNum.equalsIgnoreCase("staging") && !EqNum.equalsIgnoreCase("emaslink") &&
        	!EqNum.equalsIgnoreCase("glidelink") && !EqNum.equalsIgnoreCase("ftpfail") &&
			!EqNum.equalsIgnoreCase("ealink") && !EqNum.equalsIgnoreCase("pgslink"))
        {
        	System.out.println("contract.SERV_COMP.wrk_staff_grp");
            if (!wfmboremote.isNull("contract.SERV_COMP.wrk_staff_grp")){
            	
            	String wrk_staff_grp = wfmboremote.getString("contract.SERV_COMP.wrk_staff_grp");
            	
            	System.out.println("contract.SERV_COMP.wrk_staff_grp = " + wrk_staff_grp);
            	// NEW CODE
		            	
		        MXServer mxServer =  MXServer.getMXServer();
		    	String SID = mxServer.getConfig().getProperty("mxe.db.url");
		    	String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
		    	String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
		    	
				
		    	try{
			
				DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				
				java.sql.Connection  con = null;
				Statement stmt;
				ResultSet rs;	
				
				con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
				
				stmt = con.createStatement();
				
				// query records from database						
				rs = stmt.executeQuery("select distinct mobilephone from maximo.labor " +
				" where laborcode in (select distinct laborcode from maximo.maxusergroups where grpname = '"+wrk_staff_grp+"') ");
			
				String mobilephonenum="";
				while (rs.next()) {
					
					mobilephonenum=rs.getString("mobilephone");
					if(mobilephonenum!=null&&!mobilephonenum.equalsIgnoreCase("null")&&
							!mobilephonenum.equalsIgnoreCase("")){
					
					    thevector.add(rs.getString("mobilephone"));
				    }
				    
				}
				    
				
				rs.close();
                rs = null;
              
				if(con!=null)con.close();
				con=null;	
				
				}				
				catch(Exception e){
					System.out.println(e.toString());
				}
				    	
				
//		
//                
//                MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote) wfmboremote.getMboSet("WO_MXUSRGRP");
//                mxgrp.setWhere("grpname='"+wrk_staff_grp+"'");
//                String laborcode [] = new String [mxgrp.count()];
//                String temp1[] = new String[mxgrp.count()];
//                //phoneno = new String[mxgrp.count()];
//        		System.out.println("grpname='"+wrk_staff_grp+"'");
//                for (int i=0; i<mxgrp.count(); i++){
//                	System.out.println("for 12='"+laborcode[i]+"'");
//                    MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote) mxgrp.getMbo(i);
//                    laborcode[i] = mxusr.getString("usrname");
//                    System.out.println("grpname='"+laborcode[i]+"'");
//                }
//
//                // get the phone number of each labor code
//                LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");
//                for (int i=0; i<laborcode.length; i++){
//                    laborset.setWhere("laborcode='" + laborcode[i] + "'");
//                    laborset.reset();
//                    if (!laborset.isEmpty()){
//                        LaborRemote labor = (LaborRemote) laborset.getMbo(i);
//                        if (!labor.isNull("mobilephone")){
//                            thevector.add(labor.getString("mobilephone"));
//                        }
//                    }
//                }
                
                
            	
            }
       
        }
        
        phoneno = new String[thevector.size()];
        thevector.copyInto(phoneno);
        
        return phoneno;
    }
}
