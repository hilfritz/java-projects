package ste.jeyes.app.equipment;

import java.sql.*;
import java.io.*;
import java.io.File;
import java.text.*;
import java.util.*;
import java.text.DateFormat;
import java.io.Serializable;
import ste.umh.app.common.*;
import java.rmi.Naming;
import java.util.Enumeration;
import java.util.Properties;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSetRemote;
import psdi.util.Version;
import psdi.mbo.*;
import psdi.app.equipment.*;
import psdi.util.*;
import java.rmi.*;
import psdi.server.*;
import java.net.InetAddress;
import psdi.security.SecurityServiceRemote;
import psdi.util.MXAccessException;
import psdi.util.MXSession;
import psdi.security.*;



public class ste_discrepancy_list {



/*
*	Author : Adji	
*
*	@CVS $Revision: 1.5 $
*	@Date Modified $Date: 2006/02/11 14:31:18 $
*	@Modify By $Author: thauhuang $
*	@Revision History $Log: ste_discrepancy_list.java,v $
*	@Revision History Revision 1.5  2006/02/11 14:31:18  thauhuang
*	@Revision History athau20060211 : add new field mt_code input by user
*	@Revision History
*	@Revision History Revision 1.4  2006/02/06 04:24:26  thauhuang
*	@Revision History athau20060206 : added new tab for jeyes equipment discrepancy listing
*	@Revision History
*	@Revision History Revision 1.3  2006/01/19 06:27:45  thauhuang
*	@Revision History athau20060119: added discrepancy listing for jeyes
*	@Revision History
*	@Revision History Revision 1.6  2005/12/14 06:07:59  adji
*	@Revision History adji20051214: updating changes
*	@Revision History
*	@Revision History Revision 1.5  2005/06/22 13:42:12  adji
*	@Revision History adji20050622: remove system.exit(0)
*	@Revision History
*	@Revision History Revision 1.4  2005/06/22 09:43:02  adji
*	@Revision History adji20050622 : add in cvs log
*	@Revision History
*
*/


private java.sql.Connection  con = null;
private String serverName,dbServerName,dbSite;
private String portNumber,dbPortNumber;
private String databaseName,dbDatabaseName;
private String userName,dbUserName ;
private String password,dbPassword ;
private String downloadpath ;
public  String asset_list;
public  String mt_code_list;
private String maximoDirectory = "";
private  String selectMethod = "cursor";
private String temp_path = "";
Format formatter;



	// Constructor
	public ste_discrepancy_list(){    	
	
		try{
			Properties pt = new Properties();
			
			MXServer mxserver = MXServer.getMXServer();
			maximoDirectory = mxserver.getConfig().getProperty("mxe.home") + "/";
			
			InputStream configStream = new FileInputStream(maximoDirectory + "masterCron.properties");
			
			pt.load(configStream);
			temp_path = pt.getProperty("MAX_TEMP_PATH").trim();			
			serverName = pt.getProperty("PTY_DBSERVERNAME").trim();
			portNumber = pt.getProperty("PTY_DBPORTNUMBER").trim();
			databaseName = pt.getProperty("PTY_DBSID").trim();
			userName = pt.getProperty("PTY_DBUSERNAME").trim();
			password=pt.getProperty("PTY_DBPASSWORD").trim();
			downloadpath=pt.getProperty("MAX_TEMP_DL_PATH").trim();
			
			dbServerName = pt.getProperty("MAX_WEBSERVERNAME").trim();
			dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
			dbDatabaseName = pt.getProperty("MAX_SID").trim();
			dbUserName = pt.getProperty("MAX_USERNAME").trim();
			dbPassword=pt.getProperty("MAX_PASSWORD").trim();
			//dbSite = pt.getProperty("MAX_SITE");
			dbSite = "JEYES";
			
			System.out.println("finish intializing data");
		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
	
	
	
	
	}



	public void setAsset_code_list(String value)
	{
		this.asset_list = value;
	}

	public void setMT_code_list(String value)
	{
		this.mt_code_list = value;
	}

	public void setdbSite(String value)
	{
		this.dbSite = value;
	}
	
	public String getAsset_code_list()
	{
		return asset_list;
	}
	
	public String getMT_code_list()
	{
		return mt_code_list;
	}


	public String generateFileOutput(){
	
		java.util.Date now = new java.util.Date(); 
		
		formatter = new SimpleDateFormat("yyyyMMdd");
		
		StringBuffer l_sb = new StringBuffer();
		String myfilename = "MEQP"+ formatter.format(now) +".txt";	
		
		File myfile = new File(temp_path + myfilename);
		PrintStream p; 
		
		try
		{
			FileOutputStream fout = new FileOutputStream (myfile);
			
			
			ResultSet rs;
			Statement stmt;
			
			p = new PrintStream(fout);
			
			try {
			
				// Load the JDBC driver
				
				DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
				
				
				stmt = con.createStatement();
				
				
				rs = stmt.executeQuery("SELECT * FROM UMHINTERFACE.JEYES_EQPT_TEMP_T where ADD_MAX = 'true'  ORDER BY EQPT_CODE");
				
				String a,b;

				
				while (rs.next()) {
				
				
					b = "";
					a = rs.getString("EQPT_CODE");
					b = a;
					a = rs.getString("EQPT_TYP");
					b = b+ "," + a;
					a = rs.getString("EQUIPMENT_DESCRIPTION");
					b = b+ "," + a;
					a = rs.getString("LOCATION_CODE");
					b = b+ "," + a;
					a = rs.getString("LOCATION_DESCRIPTION");
					b = b+ "," + a;
					a = rs.getString("TYPE_OF_POLE");
					b = b+ "," + a;
					a = rs.getString("ASSET_NO");
					b = b+ "," + a;
					a = rs.getString("TELCO_NO");
					b = b+ "," + a;
					a = rs.getString("ASSET_COST");
					b = b+ "," + a;
					a = rs.getString("PHASE_NO");
					b = b+ "," + a;
					a = rs.getString("FAILURE_CLASS");
					b = b+ "," + a;
					a = rs.getString("DISABLE");
					b = b+ "," + a;
					
					// Connect print stream to the output stream
					p.println (b);
				
				
				}
				
				
				p.close();
				rs.close();
				rs = null;
				
				closeConnection();
		
		}catch(SQLException e){
			
			p.println(e.toString());
		
		}
		
		
		
		}
		catch (Exception e)
		{
		System.err.println ("Error writing to file");
		}
		
		
		
		l_sb.append("<form action=\"ste_download.jsp\" method=\"post\" name=\"downloadForm\" target=\"_self\">" +
		"<input type=\"hidden\" name=\"filepath\" value=\""+temp_path+"\">"+      			  
		"<input type=\"hidden\" name=\"file\" value=\""+myfilename+"\"></form>");
		
		
		
		return l_sb.toString();         	
	
	
	
	
	
	}


	public String generateExcelOutput(){
	
		java.util.Date now = new java.util.Date(); 
		
		formatter = new SimpleDateFormat("yyyyMMdd");
		
		StringBuffer l_sb = new StringBuffer();
		String myfilename = "MEQP"+ formatter.format(now) +".xls";	
		
		File myfile = new File(temp_path + myfilename);
		PrintStream p; // declare a print stream object
		
		try
		{
			
			FileOutputStream fout = new FileOutputStream (myfile);
			
			
			ResultSet rs;
			Statement stmt;
			
			p = new PrintStream(fout);
			
			int myrownum = 0;
			
			
			try {
			
				// Load the JDBC driver
				
				DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
				
				
				stmt = con.createStatement();
				
				
				rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.JEYES_EQPT_TEMP_T where ADD_MAX = 'true'  ORDER BY EQPT_CODE");
				
				String a,b,c,d,e,f,g,h,i,j,k,l;
				
				
				
				p.println("<table align=\"center\" width=\"100%\"  border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
				" ><tr><td width=\"100%\">" +
				" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
				" 	<tr>" +
				" <td align=\"center\" width=\"*\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Asset Code</td>" +
				" <td align=\"center\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Equipment Type</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Equipment Description</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Location</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Location Description</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Pole Type</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Asset No</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Phase No</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Failure Code</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Disabled</td>" +
				" </tr>" );
				
				
				
				while (rs.next()) {
				
				
//					a = rs.getString("ASSETCODE");
//					b = rs.getString("EQI_NAME");
//					c = rs.getString("EQI_LOC");
					a = rs.getString("EQPT_CODE");
					b = rs.getString("EQPT_TYP");
					c = rs.getString("EQUIPMENT_DESCRIPTION");
					d = rs.getString("LOCATION_CODE");
					e = rs.getString("LOCATION_DESCRIPTION");
					f = rs.getString("TYPE_OF_POLE");
					g = rs.getString("ASSET_NO");
					h = rs.getString("TELCO_NO");
					i = rs.getString("ASSET_COST");
					j = rs.getString("PHASE_NO");
					k = rs.getString("FAILURE_CLASS");
					l = rs.getString("DISABLE");
			
				
					if(myrownum % 2 == 0){
						p.println("<tr>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + a + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + b + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + c + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + d + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + e + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + f + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + g + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + h + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + i + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + j + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + k + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + l + "</td>" +
						" 	</tr>");
					}
					else{
					
						p.println("<tr>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + a + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + b + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + c + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + d + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + e + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + f + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + g + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + h + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + i + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + j + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + k + "</td>" +
						" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + l + "</td>" +
						" 	</tr>");
					
					}
					myrownum++;
					
				
				}
				
				
				
				p.println("</table></td>" +
				" </tr>" +
				" </table>" );
				
				
				
				p.close();
				rs.close();
				rs = null;
			
				closeConnection();
			
			}catch(SQLException e) {
			
				p.println (e.toString());
			
			}
		
		
		
		}
		catch (Exception e)
		{
			System.err.println ("Error writing to file");
		}
		
		
		
		l_sb.append("<form action=\"ste_download.jsp\" method=\"post\" name=\"downloadForm\" target=\"_self\">" +
		"<input type=\"hidden\" name=\"filepath\" value=\""+temp_path+"\">"+      			  
		"<input type=\"hidden\" name=\"file\" value=\""+myfilename+"\"></form>");
		
		
		
		return l_sb.toString();         	
	
	
	
	
	
	}







	public String updateMaximoEquipment() throws Exception{
	
		
		StringTokenizer st = new StringTokenizer(asset_list,",");
		StringTokenizer st1 = new StringTokenizer(mt_code_list,",");
		UpdateByMax ICD = new UpdateByMax();
		String mystring,errormsg,mt_code;
		errormsg = "";        	
		ResultSet rs,rs1;
		Statement stmt,stmt1;
		String a,b,c,d,e,f,g,h,i,j,k,l;
		
		try{
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		}
		catch(Exception exception5)
		{
			System.out.println(exception5.getMessage());
			exception5.printStackTrace();
		}
		
		
		while(st.hasMoreTokens()){
		
		
			mystring = st.nextToken();
			mt_code=st1.nextToken();
			
			System.out.println("EQPT CODE"+mystring);
			
//			if(ICD.UpdatedJeyesEquipment(mystring,maximoDirectory)){
				
				errormsg = mystring + " Successfully updated<br>";
				
				//creating stuff in MAXIMO for EQUIPMENT
				MXSession mxsession = MXSession.getSession();
				mxsession.setUserName(dbUserName);
				mxsession.setPassword(dbPassword);
				mxsession.setHost(dbServerName);
				mxsession.setSite(dbSite);
			
			
//			try
//			{
				mxsession.connect();
//			}
//			catch(Throwable throwable)
//			{
//				System.out.println("UNABLE TO CONNECT TO MAXIMO SERVER....");
//				throwable.printStackTrace();
//			}
			
			
			
			// begin EQUIPMENT creation in MAXIMO
			try {
			
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
				
				
				stmt = con.createStatement();
				stmt1=con.createStatement();
				
				rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.JEYES_EQPT_TEMP_T where EQPT_CODE = '" + mystring  + "'" );
				
				
				rs.next();
				
				a = rs.getString("EQPT_CODE");
				b=rs.getString("ASSET_COST");
				c=rs.getString("PHASE_NO");
				d=rs.getString("ASSET_NO");
				e=rs.getString("TYPE_OF_POLE");
				f=rs.getString("EQPT_TYP");
				
				if(b == null || b.equalsIgnoreCase("") || b.equalsIgnoreCase("null")){
					b="";
				}
				if(c == null || c.equalsIgnoreCase("") || c.equalsIgnoreCase("null")){
					c="";
				}
				if(d == null || d.equalsIgnoreCase("") || d.equalsIgnoreCase("null")){
					d="";
				}
				if(e == null || e.equalsIgnoreCase("") || e.equalsIgnoreCase("null")){
					d="";
				}
				
				rs1 = stmt1.executeQuery("SELECT * FROM  MAXIMO.DYNA_LIST where NAME = '" + f  + 
							"' AND SITEID='JEYES' AND LIST_NAME='EQtype'" );
				if(!rs1.next()){
					stmt1.executeUpdate("INSERT INTO MAXIMO.DYNA_LIST "+
							"(NAME,DESCRIPTION,LIST_NAME,SITEID,ORGID,DISABLED) "+
							"VALUES('"+f+"','"+f+"','EQtype','JEYES','LTA','N')" );
				}
				
				long l1 = System.currentTimeMillis();
				
				MboSetRemote mbosetremote = mxsession.getMboSet("EQUIPMENT");
				MboRemote mboremote = mbosetremote.add();
				
				//EQUIPMENT Properties
				mboremote.setValue("EQNUM",a.toUpperCase());
				mboremote.setValue("DESCRIPTION",rs.getString("EQUIPMENT_DESCRIPTION"));
				mboremote.setValue("LOC_DESC",rs.getString("LOCATION_DESCRIPTION"));
				mboremote.setValue("POLE_TYP",e);
				mboremote.setValue("ASSETNUM",d);
//				mboremote.setValue("eqcode",rs.getString("TELCO_NO"));
				mboremote.setValue("EQPT_TYP",f);
				mboremote.setValue("ASSET_COST",b);
				mboremote.setValue("LOCATION",rs.getString("LOCATION_CODE"));
				mboremote.setValue("PHASE",c);
				mboremote.setValue("FAILURECODE",rs.getString("FAILURE_CLASS"));
				mboremote.setValue("DISABLED",rs.getString("DISABLE"));
				mboremote.setValue("MT_CODE",mt_code);
				
				String s6 = mboremote.getString("EQNUM");
				mbosetremote.save();

				
				long l3 = System.currentTimeMillis();
				long l4 = l3 - l1;
				System.out.println("Equipment (" + s6 + ") successfully created, time taken : " + l4 + " ms.");
				mbosetremote.reset();
					
				rs.close();
				rs = null;
				rs1.close();
				rs1=null;
				stmt1.close();
				closeConnection();

				ICD.UpdatedJeyesEquipment(mystring,maximoDirectory);
			}
            catch(Exception mxe)
			{
				System.out.println(mxe.getMessage());
				mxe.printStackTrace();

				errormsg = "Error on uploading equipment = "+ mxe.getMessage();
			}
			
			
		
		
//			}else{
//				errormsg = "Error updating ICD";
//			}
		
		
		}
		
		
		return errormsg;
	
	
	
	}





	public String getResult1(){
	
	
	
		StringBuffer l_sb = new StringBuffer();
		
		ResultSet rs;
		Statement stmt;
		
		l_sb.append("<div id=\"tableContainer\" class=\"tableContainer\"><table align=\"center\" width=\"100%\" class=\"scrollTable\" class=\"MFParentTableBgColor\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
		" ><tr><td width=\"100%\">" +
		" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
		" 	<thead class=\"fixedHeader\"><tr>" +
		//				" <td align=\"center\" width=\"30\" class=\"MFTableHeader\"><input type=\"checkbox\" onclick=\"checkAll();\" name=\"headerchecker\"></td>" +
		" <td align=\"center\" width=\"*\" class=\"MFTableHeader\">Asset Code</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Equipment Type</td>" +
		" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Equipment Description</td>" +
		" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Location</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Location Description</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Pole Type</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Asset No</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Telco No</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Asset Cost</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Phase No</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Failure Code</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Disabled</td>" +
		" 	</tr></thead>" );
		
		
		int myrownum = 0;
		
		try {
		
			// Load the JDBC driver
			
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			
			con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
			
			
			stmt = con.createStatement();
			
			
			rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.JEYES_EQPT_TEMP_T where EXIST_MAX = 'true'  ORDER BY EQPT_CODE");
			
			String a,b,c,d,e,f,g,h,i,j,k,l;
			
			
			while (rs.next()) {
			
			
//			a = rs.getString("ASSETCODE");
//			b = rs.getString("EQI_NAME");
//			c = rs.getString("EQI_LOC");
			a = rs.getString("EQPT_CODE");
			b = rs.getString("EQPT_TYP");
			c = rs.getString("EQUIPMENT_DESCRIPTION");
			d = rs.getString("LOCATION_CODE");
			e = rs.getString("LOCATION_DESCRIPTION");
			f = rs.getString("TYPE_OF_POLE");
			g = rs.getString("ASSET_NO");
			h = rs.getString("TELCO_NO");
			i = rs.getString("ASSET_COST");
			j = rs.getString("PHASE_NO");
			k = rs.getString("FAILURE_CLASS");
			l = rs.getString("DISABLE");
			
			if (c == null || c.trim().length() <= 0) 
			{
				c = "";
			}

            if (e == null || e.trim().length() <= 0) 
            {
	           e = "";
            }

			if(myrownum % 2 == 0){
			l_sb.append("<tr>" +
			" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + d + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + f + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + g + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + h + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + i + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + j + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + k + "</td>" +
			" 	<td class=\"MFTableContentRowEven\">" + l + "</td>" +
			" 	</tr>");
			}
			else{
			
			l_sb.append("<tr>" +
			" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + d + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + f + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + g + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + h + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + i + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + j + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + k + "</td>" +
			" 	<td class=\"MFTableContentRowOdd\">" + l + "</td>" +
			" 	</tr>");
			
			}
			
			myrownum++;
			
			
			
			}
			
			
			
			rs.close();
			rs = null;
			closeConnection();
		
		}catch (SQLException e) {
			l_sb.append(e.toString());
		}
		
		
		l_sb.append("</table>" +
		" 	</td>" +
		" </tr>" +
		" </table><input type=\"hidden\" name=\"records_total\" value=\"" + Integer.toString(myrownum) + "\"></div>" );
		
		
		return  l_sb.toString();
	
	
	
	}



	public String getResult(){
			
		
		StringBuffer l_sb = new StringBuffer();
		
		ResultSet rs;
		Statement stmt;
		
		l_sb.append("<div id=\"tableContainer\" class=\"tableContainer\"><table align=\"center\" width=\"100%\" class=\"scrollTable\" class=\"MFParentTableBgColor\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
		" ><tr><td width=\"100%\">" +
		" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
		" 	<thead class=\"fixedHeader\"><tr>" +
		" <td align=\"center\" width=\"30\" class=\"MFTableHeader\"><input type=\"checkbox\" onclick=\"checkAll();\" name=\"headerchecker\"></td>" +
		" <td align=\"center\" width=\"*\" class=\"MFTableHeader\">Asset Code</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Equipment Type</td>" +
		" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Equipment Description</td>" +
		" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Location</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Location Description</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Pole Type</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Asset No</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Telco No</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Asset Cost</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Phase No</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Failure Code</td>" +
		" 	    <td align=\"center\" class=\"MFTableHeader\">Disabled</td>" +		
		" 	    <td align=\"center\" width=\"10\" class=\"MFTableHeader\">MT_Code</td>" +
		" 	</tr></thead>" );
		
		int myrownum = 0;
		
		try {
		
			// Load the JDBC driver
			
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			
			con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
			
			
			stmt = con.createStatement();
			
			
			rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.JEYES_EQPT_TEMP_T where ADD_MAX = 'true'  ORDER BY EQPT_CODE");
			
			String a,b,c,d,e,f,g,h,i,j,k,l;
			
			
			while (rs.next()) {
			
			
//				a = rs.getString("ASSETCODE");
//				b = rs.getString("EQI_NAME");
//				c = rs.getString("EQI_LOC");
				a = rs.getString("EQPT_CODE");
				b = rs.getString("EQPT_TYP");
				c = rs.getString("EQUIPMENT_DESCRIPTION");
				d = rs.getString("LOCATION_CODE");
				e = rs.getString("LOCATION_DESCRIPTION");
				f = rs.getString("TYPE_OF_POLE");
				g = rs.getString("ASSET_NO");
				h = rs.getString("TELCO_NO");
				i = rs.getString("ASSET_COST");
				j = rs.getString("PHASE_NO");
				k = rs.getString("FAILURE_CLASS");
				l = rs.getString("DISABLE");

				    if (c == null || c.trim().length() <= 0) 
			        {
				       c = "";
			        }

                    if (e == null || e.trim().length() <= 0) 
                    {
	                  e = "";
                    }

			if(myrownum % 2 == 0){
				l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowEven\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\" id=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_asset\" id=\""+Integer.toString(myrownum)+"_asset\" value=\"" + a + "\"></td>" +
				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + f + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + g + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + h + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + i + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + j + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + k + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + l + "</td>" +
				"	<td class=\"MFTableContentRowEven\" width=\"10\" ><input type =\"text\" size=\"1\" name=\""+Integer.toString(myrownum)+"_mt_code\" id=\""+Integer.toString(myrownum)+"_mt_code\" value=\"T\"></input></td>"+
				" 	</tr>");
			}
			else{
			
				l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowOdd\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\" id=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_asset\" id=\""+Integer.toString(myrownum)+"_asset\" value=\"" + a + "\"></td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + f + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + g + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + h + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + i + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + j + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + k + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + l + "</td>" +
				"	<td class=\"MFTableContentRowOdd\" width=\"10\"><input type =\"text\" size=\"10\"  name=\""+Integer.toString(myrownum)+"_mt_code\" id=\""+Integer.toString(myrownum)+"_mt_code\" value=\"T\"></input></td>"+
				" 	</tr>");
				
				}
				
				myrownum++;
		
			
			}
			
			
			
			rs.close();
			rs = null;
			closeConnection();
		
		}catch(SQLException e) {
			l_sb.append(e.toString());
		}
		
		
		l_sb.append("</table>" +
		" 	</td>" +
		" </tr>" +
		" </table><input type=\"hidden\" name=\"records_total\" id=\"records_total\" value=\"" + Integer.toString(myrownum) + "\"></div>" );
		
		
		return  l_sb.toString();
	
	}
	
	
	
	
	private void closeConnection(){
		try{
			if(con!=null)con.close();
			con=null;
		}catch(Exception e){
			e.printStackTrace();
		}
	}



}
