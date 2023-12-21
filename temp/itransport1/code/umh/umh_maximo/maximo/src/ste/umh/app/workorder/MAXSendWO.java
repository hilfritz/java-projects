/*
 * MAXSendWO.java
 *
 * Created on January 11, 2005, 5:04 PM
 */

package ste.umh.app.workorder;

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
import oracle.jdbc.driver.*;
import java.sql.*;
import psdi.app.system.*;
import psdi.app.servicecontract.*;
import psdi.app.failure.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class MAXSendWO 
{
    
     	/*
 	 *	This class is used to send work order information to i-transport
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_23 $
 	 *	@CVS $Revision: 1.9 $
 	 *	@Date Modified $Date: 2007/09/10 02:27:09 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: MAXSendWO.java,v $
 	 *	@Revision History Revision 1.9  2007/09/10 02:27:09  thauhuang
 	 *	@Revision History athau20070910 : get the failure code based on siteid
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2006/01/19 06:23:38  thauhuang
 	 *	@Revision History athau20060119: add ' in front of every ' to prevent exception during inserting any string have ' character into database.
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public static void SendWO(WORemote woremote,FailureListSetRemote failurelistsetremote, String Status) throws MXException, RemoteException 
    {
//        System.out.println("My WONUM is: " + woremote.getString("wonum"));
//        System.out.println("My Status is: " + Status);
//        System.out.println("------------------------");
        String Work_Order_Num = "";
        String Parent_Work_Order_ID = "";
        int Work_Order_Hierarchy = 1;
//        String Status = "";
        String Status_Time = getDateifNull();
        String Equipment_Code = "";
        String Location_Code = "";
        String Reported_Failure_Class = "";
        String Reported_Problem_Code = "";
        String Problem_Code = "";
        String Failure_Class = "";
        String WO_Description = "";
        String Alarm_ID = "";
        String Remarks = "";
        String Problem_Occured_Time = getDateifNull();
        String Contractor_ID = "";
        String Contract_ID = "";
        int Priority = 1;
        int Fault_Onsite_Indicator = -1;
        String Caller_Name = "";
        String Caller_Contact_No = "";
        String Caller_Time = getDateifNull();
        String CSO_Name = "";
        String Alarm_Close_Time = getDateifNull();
        if (!woremote.isNull("wonum"))
            Work_Order_Num = woremote.getString("wonum");
        if (!woremote.isNull("parent"))
            Parent_Work_Order_ID = woremote.getString("parent");
        Work_Order_Hierarchy = getWOHierarchy(woremote);
//        if (!woremote.isNull("status"))
//            Status = woremote.getString("status");
        if (!woremote.isNull("statusdate"))
            Status_Time = formatDate(woremote.getDate("statusdate"));
        if (!woremote.isNull("eqnum"))
            Equipment_Code = woremote.getString("eqnum");
        if (!woremote.isNull("location"))
            Location_Code = woremote.getString("location");
        if (!woremote.isNull("rept_failurecode"))
            Reported_Failure_Class = woremote.getString("rept_failurecode");
        if (!woremote.isNull("rept_problemcode")){
//        	FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
        	failurelistsetremote.setWhere("failurecode='" + woremote.getString("rept_problemcode") + "' "+
        				"and parent =(select failurelist from maximo.failurelist "+
        				"where failurecode='"+Reported_Failure_Class+"' and parent is null and siteid='"+woremote.getString("siteid")+"')");
        	FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
            failurelistsetremote.reset();
        	Reported_Problem_Code = failurelistremote.getString("FC_TO_ITPT");
        } 
            
        if (!woremote.isNull("failurecode"))
            Failure_Class = woremote.getString("failurecode");
            
        if (!woremote.isNull("problemcode")){
//        	FailureListSetRemote failurelistsetremote = (FailureListSetRemote) getMboSet("WO_FailureList");
        	failurelistsetremote.setWhere("failurecode='" + 
        					woremote.getString("problemcode") + "' "+
        				"and parent =(select failurelist from maximo.failurelist "+
        				"where failurecode='"+Failure_Class+"' and parent is null and siteid='"+woremote.getString("siteid")+"') ");
        	FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
            failurelistsetremote.reset();
        	Problem_Code = failurelistremote.getString("FC_TO_ITPT");
        	
        }
        if (!woremote.isNull("description")){
        	
        	String WO_DescriptionStr = woremote.getString("description");
        	char [] DescriptionChar = WO_DescriptionStr.toCharArray();
        	for(int i=0;i<WO_DescriptionStr.length();i++){
        		if(new Character(DescriptionChar[i]).toString().equals("'")){
        			WO_Description = WO_Description.concat("'");
        		}
        		WO_Description=WO_Description.concat(new Character(DescriptionChar[i]).toString());
        	}
        }
        System.out.println(WO_Description);  
        if (!woremote.isNull("alarm_id"))
            Alarm_ID = woremote.getString("alarm_id");
        if (!woremote.isNull("ldkey"))
            Remarks = woremote.getString("taskid_longdescription");
        if (!woremote.isNull("fault_detect_dt"))
            Problem_Occured_Time = formatDate(woremote.getDate("fault_detect_dt"));
        if (!woremote.isNull("contract"))
            Contractor_ID = woremote.getString("contract.vendor");
        if (!woremote.isNull("wopriority"))
            Priority = Integer.parseInt(woremote.getString("wopriority"));
        if (!woremote.isNull("fault_on_site_indi"))
            Fault_Onsite_Indicator = Integer.parseInt(woremote.getString("fault_on_site_indi"));
        if (!woremote.isNull("rept_nam"))
            Caller_Name = woremote.getString("rept_nam");
        if (!woremote.isNull("rept_cntct_num"))
            Caller_Contact_No = woremote.getString("rept_cntct_num");
        if (!woremote.isNull("rept_dt"))
            Caller_Time = formatDate(woremote.getDate("rept_dt"));
        else
            Caller_Time = getDateifNull();
        if (!woremote.isNull("cso_name"))
            CSO_Name = woremote.getString("cso_name");
        if (!woremote.isNull("alarm_close_time"))
            Alarm_Close_Time = formatDate(woremote.getDate("alarm_close_time"));
        Connection connection = null;
	
        try{
            /*
	     *	Create a connection to the database
	     */
	    MXServer mxserver = MXServer.getMXServer();
            UserInfo ui = mxserver.getSystemUserInfo();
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
	     *	Write into UMH_WOStatus_TEMP_T table
	     */
            
            //Contractor_ID = getContractorId(Contract_ID);
            SQLstatement = "INSERT INTO UMHINTERFACE.UMH_WO_TEMP_T VALUES ('" + datetime + "', '" +
                Work_Order_Num + "', '" + Parent_Work_Order_ID + "', " + Work_Order_Hierarchy + ", '" +
                Status + "', '" + Status_Time + "', '" + Equipment_Code + "', '" + Location_Code + "', '" +
                Reported_Failure_Class + "', '" + Reported_Problem_Code + "', '" + 
                Problem_Code + "', '" + Failure_Class + "', '" + 
                WO_Description + "', '" + Alarm_ID + "', '" + Remarks + "', '" + Problem_Occured_Time + "', '" +
                Contractor_ID + "', " + Priority + ", " + Fault_Onsite_Indicator + ", '" + "false" + "', '" +
                Caller_Name + "', '" + Caller_Contact_No + "', '" + Caller_Time + "', '" + CSO_Name + "', '" + Alarm_Close_Time + "')";
            statement.executeUpdate(SQLstatement);
            /*
             *	Close database connection
             */
            statement.close();
            connection.close();
        }
        catch (SQLException e) {
	    System.out.println("SQL Exception on MAXSendWO: " + e);
	    // Could not connect to the database
	}
    }
    
    private static int getWOHierarchy(WORemote woremote) throws RemoteException, MXException
    {
        if (!woremote.hasParents() && !woremote.hasChildren())
            return 0;
        else if (woremote.getString("istask").equals("Y"))
            return 1;
        else if (woremote.hasParents())
            return 2;
        return 0;
    }
    
    private static String formatDate(java.util.Date theDate)
    {
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy HH:mm:ss");
        return sdf.format(theDate);
    }
    
    private static String getDateifNull()
    {
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy HH:mm:ss");
	java.util.Date thedate = new java.util.Date(0);
	return sdf.format(thedate);
    }
    
} // end UMHwo class
