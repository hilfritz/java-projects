/*
 * MAXSendSMS.java
 * Created on January 11, 2005, 4:05 PM
 */
package ste.umh.workflow;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.util.Vector;

import psdi.app.labor.LaborRemote;
import psdi.app.labor.LaborSetRemote;
import psdi.app.laborgroup.AssignmntPartyRemote;
import psdi.app.laborgroup.AssignmntPartySetRemote;
import psdi.app.signature.MaxUserGroupsRemote;
import psdi.app.signature.MaxUserGroupsSetRemote;
import psdi.mbo.WFMboRemote;
import psdi.security.UserInfo;
import psdi.server.MXServer;
import psdi.util.MXException;

/**
 * @author Henry Ongkojoyo
 */
public class MAXSendSMS extends psdi.workflow.CustomAction implements psdi.workflow.CustomActionInterface {

	/*
	 * This class is used to send SMS
	 * 
	 * @Author Henry Ongkojoyo
	 * 
	 * @Delivery Tag $Name: RD119_MAX_03_22 $
	 * 
	 * @CVS $Revision: 1.9 $
	 * 
	 * @Date Modified $Date: 2007/02/12 05:36:34 $
	 * 
	 * @Modify By $Author: thauhuang $
	 * 
	 * @Revision History $Log: MAXSendSMS.java,v $
	 * 
	 * @Revision History Revision 1.9 2007/02/12 05:36:34 thauhuang
	 * 
	 * @Revision History athau20070112 : Modified to send sms to telco
	 * contractor
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.8 2006/03/28 12:25:22 thauhuang
	 * 
	 * @Revision History athau20060328 : close preparestatement connection to
	 * database
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.7 2006/03/28 12:21:32 thauhuang
	 * 
	 * @Revision History athau20060328 : add check if sms_flag for the company =
	 * 'Y', then send sms. if sms_flag for the
	 * company ='N' then no need to send sms.
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.6 2006/01/19 06:24:02 thauhuang
	 * 
	 * @Revision History athau20060119: add ' in front of every ' to prevent
	 * exception during inserting any string have
	 * ' character into database.
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.5 2005/06/22 11:13:39 henry
	 * 
	 * @Revision History henry20050622:
	 * 
	 * @Revision History added cvs revision history
	 * 
	 * @Revision History
	 */

	public boolean applyCustomAction(WFMboRemote wfmboremote, String s, java.util.Date date)
	        throws MXException, RemoteException {
		System.out.println("sending sms");
		SendSMS(wfmboremote);
		return true;
	}

	protected static void SendSMS(WFMboRemote wfmboremote) throws MXException, RemoteException {
		MXServer mxserver = MXServer.getMXServer();
		UserInfo ui = mxserver.getSystemUserInfo();

		String WO_ID = "";
		String Equipment_No = "";
		String Location_Code = "";
		String Work_Order_Priority = "";
		String Reported_Problem_Code = "";
		String Problem_Desc = "";
		String Contract = "";
		// String Phone_No [] = new String[0];
		String Phone_No[] = getPhoneforSMS(wfmboremote);
		String Password = "";
		String SiteID = "";

		String WFID = "";
		String Contractor = "";
		String sms_flag = "";

		String SID = mxserver.getConfig().getProperty("mxe.db.url");
		String maximoPassword = mxserver.getConfig().getProperty("mxe.db.password");
		String maximoUserName = mxserver.getConfig().getProperty("mxe.db.user");

		if (!wfmboremote.isNull("wonum"))
			WO_ID = wfmboremote.getString("wonum");
		if (!wfmboremote.isNull("eqnum"))
			Equipment_No = wfmboremote.getString("eqnum");
		if (!wfmboremote.isNull("location"))
			Location_Code = wfmboremote.getString("location");
		if (!wfmboremote.isNull("wopriority"))
			Work_Order_Priority = wfmboremote.getString("wopriority");
		if (!wfmboremote.isNull("rept_problemcode")) {

			try {
				DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

				java.sql.Connection con = null;
				Statement stmt;
				ResultSet rs;

				con = DriverManager.getConnection(SID, maximoUserName, maximoPassword);

				stmt = con.createStatement();

				// query records from database
				rs = stmt.executeQuery("select FC_TO_ITPT from maximo.failurelist " + "where failurecode='"
				        + wfmboremote.getString("rept_problemcode") + "' "
				        + "and parent =(select failurelist from maximo.failurelist " + "where failurecode='"
				        + wfmboremote.getString("rept_failurecode") + "' and parent is null)");

				System.out.println("select FC_TO_ITPT from maximo.failurelist " + "where failurecode='"
				        + wfmboremote.getString("rept_problemcode") + "' "
				        + "and parent =(select failurelist from maximo.failurelist " + "where failurecode='"
				        + wfmboremote.getString("rept_failurecode") + "' and parent is null)");

				if (rs.next()) {
					System.out.println("Retrieve problem code");
					Reported_Problem_Code = rs.getString(1);
				}

				System.out.println("Retrieve problem code finish");

			}
			catch (Exception e) {
				System.out.println(e);
			}
			// FailureListSetRemote failurelistsetremote =
			// (FailureListSetRemote) getMboSet("WO_FailureList");
			// failurelistsetremote.setWhere("failurecode='" +
			// wfmboremote.getString("rept_problemcode") + "'");
			// FailureListRemote failurelistremote = (FailureListRemote)
			// failurelistsetremote.getMbo(0);
			// failurelistsetremote.reset();

		}

		if (!wfmboremote.isNull("description")) {
			String Problem_DescStr = wfmboremote.getString("description");
			char[] DescriptionChar = Problem_DescStr.toCharArray();
			for (int i = 0; i < Problem_DescStr.length(); i++) {
				if (new Character(DescriptionChar[i]).toString().equals("'")) {
					Problem_Desc = Problem_Desc.concat("'");
				}
				Problem_Desc = Problem_Desc.concat(new Character(DescriptionChar[i]).toString());
			}
		}

		if (!wfmboremote.isNull("contract"))
			Contract = wfmboremote.getString("contract");
		if (!wfmboremote.isNull("wfid"))
			WFID = wfmboremote.getString("wfid");
		if (!wfmboremote.isNull("siteid"))
			SiteID = wfmboremote.getString("siteid");
		if (!wfmboremote.isNull("ass_contractor"))
			Contractor = wfmboremote.getString("ass_contractor");

		Connection connection = null;
		try {
			/*
			 * Construct SMS message
			 */
			String smsMessage = new String();
			smsMessage = smsMessage.concat("#");
			smsMessage = smsMessage.concat(WO_ID);
			smsMessage = smsMessage.concat("#");
			smsMessage = smsMessage.concat(Equipment_No);
			smsMessage = smsMessage.concat("#");
			smsMessage = smsMessage.concat(Location_Code);
			smsMessage = smsMessage.concat("#");
			smsMessage = smsMessage.concat(Work_Order_Priority);
			smsMessage = smsMessage.concat("#");
			smsMessage = smsMessage.concat(Reported_Problem_Code);
			smsMessage = smsMessage.concat("#");
			smsMessage = smsMessage.concat(Problem_Desc);

			String themessage = "";
			if (smsMessage.length() > 148)
				themessage = smsMessage.substring(0, 148);
			else
				themessage = smsMessage;
			/*
			 * Create a connection to the database
			 */

			connection = mxserver.getDBManager().getConnection(ui.getConnectionKey());

			Statement statement = connection.createStatement();
			PreparedStatement pstmt = connection
			        .prepareStatement("select to_char(sysdate,'MM-DD-YYYY HH24:MI:SS') from dual");

			/*
			 * Get System Date/Time
			 */
			ResultSet rset = pstmt.executeQuery();
			rset.next();
			String datetime = rset.getString(1);
			rset.close();
			rset = null;
			pstmt.close();

			String SQLstatement = new String();
			SQLstatement = "alter session set NLS_DATE_FORMAT = 'MM-DD-YYYY HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);

			SQLstatement = "select sms_flag " + " from companies where company='" + Contractor + "'";
			System.out.println(SQLstatement);
			PreparedStatement pstmt_contractor = connection.prepareStatement(SQLstatement);
			ResultSet rset_contractor = pstmt_contractor.executeQuery();

			if (rset_contractor.next()) {

				sms_flag = rset_contractor.getString("sms_flag");

				if (sms_flag.equalsIgnoreCase("Y")) {
					/*
					 * Connect to MAXIMO Database to retrieve the Contractor
					 * Phone No.
					 * Copy it into String array.
					 * Save each phone number into UMH_SMS_TEMP_T table
					 */
					for (int totalPhone = 0; totalPhone < Phone_No.length; totalPhone++) {
						SQLstatement = "INSERT INTO UMHINTERFACE.UMH_SMS_TEMP_T (LOGDATETIME,MESSAGE,PHONE_NO,SENTOK) VALUES('"
						        + datetime + "', '" + themessage + "','" + Phone_No[totalPhone] + "', 'false')";

						System.out.println(
						        "INSERT INTO UMHINTERFACE.UMH_SMS_TEMP_T (LOGDATETIME,MESSAGE,PHONE_NO,SENTOK) VALUES('"
						                + datetime + "', '" + themessage + "','" + Phone_No[totalPhone]
						                + "', 'false')");
						statement.executeUpdate(SQLstatement);
					}

					System.out.println("NUmber formatting");
					/*
					 * INSERT INTO UMH_SMS_WORKFLOW
					 */
					java.text.NumberFormat nf = java.text.NumberFormat.getInstance();
					nf.setMinimumIntegerDigits(0);
					nf.setParseIntegerOnly(false);

					System.out.println(" " + WFID);
					Number WFIDNumber = nf.parse(WFID);
					nf.setGroupingUsed(false);
					String WFIDFormat = nf.format(WFIDNumber);
					System.out.println(" Set Grouping ");

					System.out.println("WFID " + WFIDFormat);
					SQLstatement = "INSERT INTO UMHINTERFACE.UMH_SMS_WORKFLOW VALUES('" + WO_ID + "', '" + WFIDFormat
					        + "','" + SiteID + "', '')";

					statement.executeUpdate(SQLstatement);

				}
				else {

					System.out.println("sms_flag " + sms_flag);
				}

			}

			rset_contractor.close();
			pstmt_contractor.close();
			/*
			 * Close UMH_SMS_TEMP_T table connection.
			 * Close database connection.
			 */

			statement.close();
			connection.close();
		}
		catch (SQLException e) {
			System.out.println("SQL Exception :" + e);
			// Could not connect to the database
		}
		catch (ParseException pe) {
			System.out.println("Parse Exception :" + pe);
		}
	}

	protected static String[] getPhoneforSMS(WFMboRemote wfmboremote) throws RemoteException, MXException {
		Connection connection = null;
		MXServer mxserver = MXServer.getMXServer();
		UserInfo ui = mxserver.getSystemUserInfo();
		String EqNum = wfmboremote.getString("eqnum").trim();
		String wopriority = wfmboremote.getString("wopriority").trim();
		String contract = wfmboremote.getString("contract").trim();
		String phoneno[] = new String[0];
		String siteid = wfmboremote.getString("siteid").trim();
		Vector thevector = new Vector();

		if (siteid.equals("EMAS")) {
			if (EqNum.equalsIgnoreCase("staging") || EqNum.equalsIgnoreCase("emaslink")
			        || EqNum.equalsIgnoreCase("glidelink") || EqNum.equalsIgnoreCase("ftpfail")
			        || EqNum.equalsIgnoreCase("ealink") || EqNum.equalsIgnoreCase("stlink")
			        || EqNum.equalsIgnoreCase("pgslink") || EqNum.equalsIgnoreCase("itptlink")
			        || EqNum.equalsIgnoreCase("tcslink")) {

				// get the labor code of each user under maintenance team
				MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote) wfmboremote.getMboSet("WO_MXUSRGRP");
				mxgrp.setWhere("grpname='GP_SYSADM'");
				String laborcode[] = new String[mxgrp.count()];
				String temp1[] = new String[mxgrp.count()];
				// phoneno = new String[mxgrp.count()];

				for (int i = 0; i < mxgrp.count(); i++) {
					MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote) mxgrp.getMbo(i);
					laborcode[i] = mxusr.getString("usrname");
				}

				// get the phone number of each labor code
				LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");
				for (int i = 0; i < laborcode.length; i++) {
					laborset.setWhere("laborcode='" + laborcode[i] + "'");
					laborset.reset();
					if (!laborset.isEmpty()) {
						LaborRemote labor = (LaborRemote) laborset.getMbo(0);
						if (!labor.isNull("mobilephone")) {
							thevector.add(labor.getString("mobilephone"));
						}
					}
				}

			}

			if (wopriority.equals("3")) {
				// get the labor code of each user under system admin
				MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote) wfmboremote.getMboSet("WO_MXUSRGRP");
				mxgrp.setWhere("grpname='EM_SUPERVISOR'");
				String laborcode[] = new String[mxgrp.count()];
				String temp1[] = new String[mxgrp.count()];

				for (int i = 0; i < mxgrp.count(); i++) {
					MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote) mxgrp.getMbo(i);
					laborcode[i] = mxusr.getString("usrname");
				}

				// get the phone number of each labor code
				LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");
				for (int i = 0; i < laborcode.length; i++) {
					laborset.setWhere("laborcode='" + laborcode[i] + "'");
					laborset.reset();
					if (!laborset.isEmpty()) {
						LaborRemote labor = (LaborRemote) laborset.getMbo(0);
						if (!labor.isNull("mobilephone")) {
							thevector.add(labor.getString("mobilephone"));
						}
					}
				}
			}

			// SMS send to emas contractor
			if (EqNum.equalsIgnoreCase("emaslink")) {
				System.out.println("Send SMS to GP_EM_LINK.");

				// get the labor code of each user under GP_EM_LINK
				AssignmntPartySetRemote laborGrp = (AssignmntPartySetRemote) wfmboremote.getMboSet("WO_LABOR_PARTY");
				laborGrp.setWhere("WOASSIGNMNTQUEUEID='GP_EM_LINK'");

				AssignmntPartyRemote mxusr = (AssignmntPartyRemote) laborGrp.getMbo(0);
				String usrname = mxusr.getString("RESPPARTYGROUP");

				// get the phone number of each labor code
				LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");
				laborset.setWhere("laborcode='" + usrname + "'");
				laborset.reset();
				if (!laborset.isEmpty()) {
					LaborRemote labor = (LaborRemote) laborset.getMbo(0);
					if ("Y".equalsIgnoreCase(labor.getString("is_contractor")) && !labor.isNull("mobilephone")) {
						thevector.add(labor.getString("mobilephone"));
					}
				}
			}

			try {

				connection = mxserver.getDBManager().getConnection(ui.getConnectionKey());
				String sqlString = "SELECT EQ22 FROM EQUIPMENT WHERE EQNUM='" + EqNum + "' AND EQ22='Y'";
				Statement statement = connection.createStatement();
				PreparedStatement pstmt = connection.prepareStatement(sqlString);
				ResultSet rset = pstmt.executeQuery();

				if (rset.next()) {

					// String eq22 = rset.getString("EQ22");
					// if(eq22.equalsIgnoreCase("Y")){

					LaborSetRemote laborset = (LaborSetRemote) wfmboremote.getMboSet("WO_LABOR");

					laborset.setWhere("laborcode='EM_TELCO'");
					laborset.reset();
					if (!laborset.isEmpty()) {
						LaborRemote labor = (LaborRemote) laborset.getMbo(0);

						if (!labor.isNull("mobilephone")) {
							thevector.add(labor.getString("mobilephone"));
						}
					}

					// }
				}

				rset.close();
				pstmt.close();
				statement.close();
				connection.close();

			}
			catch (Exception e) {

				System.out.println("[MAXSendSMS] Exception : " + e.toString());
			}

		}

		/*
		 * if (siteid.equals("PGS")){
		 * // get the labor code of each user under Main team User
		 * // MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote)
		 * wfmboremote.getMboSet("WO_MXUSRGRP");
		 * MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote)
		 * wfmboremote.getMboSet("WO_MXUSRGRP");
		 * mxgrp.setWhere("grpname='GP_PG_USER'");
		 * String laborcode [] = new String [mxgrp.count()];
		 * String temp1[] = new String[mxgrp.count()];
		 * //phoneno = new String[mxgrp.count()];
		 * for (int i=0; i<mxgrp.count(); i++){
		 * MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote) mxgrp.getMbo(i);
		 * laborcode[i] = mxusr.getString("usrname");
		 * }
		 * // get the phone number of each labor code
		 * LaborSetRemote laborset = (LaborSetRemote)
		 * wfmboremote.getMboSet("WO_LABOR");
		 * for (int i=0; i<laborcode.length; i++){
		 * laborset.setWhere("laborcode='" + laborcode[i] + "'");
		 * laborset.reset();
		 * if (!laborset.isEmpty()){
		 * LaborRemote labor = (LaborRemote) laborset.getMbo(0);
		 * if (!labor.isNull("mobilephone")){
		 * thevector.add(labor.getString("mobilephone"));
		 * }
		 * }
		 * }
		 * }
		 */

		if (!contract.equalsIgnoreCase("") && !EqNum.equalsIgnoreCase("smsservice")
		        && !EqNum.equalsIgnoreCase("staging") && !EqNum.equalsIgnoreCase("emaslink")
		        && !EqNum.equalsIgnoreCase("glidelink") && !EqNum.equalsIgnoreCase("ftpfail")
		        && !EqNum.equalsIgnoreCase("ealink") && !EqNum.equalsIgnoreCase("stlink")
		        && !EqNum.equalsIgnoreCase("pgslink") && !EqNum.equalsIgnoreCase("itptlink")
		        && !EqNum.equalsIgnoreCase("tcslink")) {
			System.out.println("contract.SERV_COMP.wrk_staff_grp");
			if (!wfmboremote.isNull("contract.SERV_COMP.wrk_staff_grp")) {

				String wrk_staff_grp = wfmboremote.getString("contract.SERV_COMP.wrk_staff_grp");

				System.out.println("contract.SERV_COMP.wrk_staff_grp = " + wrk_staff_grp);
				// NEW CODE

				MXServer mxServer = MXServer.getMXServer();
				String SID = mxServer.getConfig().getProperty("mxe.db.url");
				String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
				String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");

				try {

					DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

					java.sql.Connection con = null;
					Statement stmt;
					ResultSet rs;

					con = DriverManager.getConnection(SID, maximoUserName, maximoPassword);

					stmt = con.createStatement();

					// query records from database
					if (siteid.equals("PGS")) {
						System.out.println("Inside PGS SMS site");
						rs = stmt.executeQuery("select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct laborcode from maximo.maxusergroups where grpname = '"
						        + wrk_staff_grp + "') " + " union all  "
						        + " select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct respparty from maximo.WOASSIGNMNTPARTY where WOASSIGNMNTqueueid= 'GP_PG_USER') ");
						// " where laborcode in (select distinct respparty from
						// maximo.WOASSIGNMNTPARTY where WOASSIGNMNTqueueid=
						// '"+wrk_staff_grp+"') ");
					}
					else if (siteid.equals("TCS")) {
						System.out.println("Inside TCS SMS site");
						rs = stmt.executeQuery("select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct laborcode from maximo.maxusergroups where grpname = '"
						        + wrk_staff_grp + "') " + " union all  "
						        + " select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct respparty from maximo.WOASSIGNMNTPARTY where WOASSIGNMNTqueueid= 'GP_TCS_USER') ");
					}
					else if (siteid.equals("RCS")) {
						System.out.println("Inside RCS SMS site");
						rs = stmt.executeQuery("select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct laborcode from maximo.maxusergroups where grpname = '"
						        + wrk_staff_grp + "') " + " union all  "
						        + " select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct respparty from maximo.WOASSIGNMNTPARTY where WOASSIGNMNTqueueid= 'GP_RCS_USER') ");
					}
					else if (siteid.equals("EA")) {
						System.out.println("Inside EA SMS site");
						rs = stmt.executeQuery("select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct laborcode from maximo.maxusergroups where grpname = '"
						        + wrk_staff_grp + "') " + " union all  "
						        + " select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct respparty from maximo.WOASSIGNMNTPARTY where WOASSIGNMNTqueueid= 'GP_EA_CON') ");
					}
					else {
						System.out.println("OUTSIDE PGS SMS site");
						rs = stmt.executeQuery("select distinct mobilephone from maximo.labor "
						        + " where laborcode in (select distinct laborcode from maximo.maxusergroups where grpname = '"
						        + wrk_staff_grp + "') ");
					}

					String mobilephonenum = "";
					while (rs.next()) {

						mobilephonenum = rs.getString("mobilephone");
						if (mobilephonenum != null && !mobilephonenum.equalsIgnoreCase("null")
						        && !mobilephonenum.equalsIgnoreCase("")) {

							thevector.add(mobilephonenum);
						}

					}

					rs.close();
					rs = null;

					if (con != null)
						con.close();
					con = null;

				}
				catch (Exception e) {
					System.out.println(e.toString());
				}

				//
				//
				// MaxUserGroupsSetRemote mxgrp = (MaxUserGroupsSetRemote)
				// wfmboremote.getMboSet("WO_MXUSRGRP");
				// mxgrp.setWhere("grpname='"+wrk_staff_grp+"'");
				// String laborcode [] = new String [mxgrp.count()];
				// String temp1[] = new String[mxgrp.count()];
				// //phoneno = new String[mxgrp.count()];
				// System.out.println("grpname='"+wrk_staff_grp+"'");
				// for (int i=0; i<mxgrp.count(); i++){
				// System.out.println("for 12='"+laborcode[i]+"'");
				// MaxUserGroupsRemote mxusr = (MaxUserGroupsRemote)
				// mxgrp.getMbo(i);
				// laborcode[i] = mxusr.getString("usrname");
				// System.out.println("grpname='"+laborcode[i]+"'");
				// }
				//
				// // get the phone number of each labor code
				// LaborSetRemote laborset = (LaborSetRemote)
				// wfmboremote.getMboSet("WO_LABOR");
				// for (int i=0; i<laborcode.length; i++){
				// laborset.setWhere("laborcode='" + laborcode[i] + "'");
				// laborset.reset();
				// if (!laborset.isEmpty()){
				// LaborRemote labor = (LaborRemote) laborset.getMbo(i);
				// if (!labor.isNull("mobilephone")){
				// thevector.add(labor.getString("mobilephone"));
				// }
				// }
				// }

			}

		}

		phoneno = new String[thevector.size()];
		thevector.copyInto(phoneno);

		return phoneno;
	}
}
