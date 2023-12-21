package ste.tls.app.location;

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


public class ste_discrepancy_list_location {


	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.9 $
 	 *	@Date Modified $Date: 2006/02/15 07:07:41 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: ste_discrepancy_list_location.java,v $
 	 *	@Revision History Revision 1.9  2006/02/15 07:07:41  adji
 	 *	@Revision History adji20060215: additional function for road opening restriction
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2006/01/25 04:04:18  adji
 	 *	@Revision History adji20060125: updating status and dept/agency for faulty loops listing
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2006/01/25 01:48:08  adji
 	 *	@Revision History adji20060125: updating for road opening restriction
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/07/18 07:36:32  adji
 	 *	@Revision History adji20050718: additional requirement to exclude disabled location , FF_TL_017, FF_TL_018
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/22 13:01:07  adji
 	 *	@Revision History adji20050622: update connection properties for connection with MXServer and modify highlighted column
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:23:19  adji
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
     public  String location_code_list;
     private String selectMethod = "cursor";
     private String temp_path = "";
     private String maximoDirectory = "";
     private String location_description_list = "";
     private String dbServerSID = "";
     private String dbUser = "";
     private String dbUserPassword = "";
     Format formatter;
     	    
     public ste_discrepancy_list_location(){    	
     	
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in masterCron.properties
	         */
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
	 		
	 		
	 		dbServerSID = mxserver.getConfig().getProperty("mxe.db.url");
	 		dbUser = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	 		dbUserPassword = pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
	 	
	 		//dbSite = pt.getProperty("MAX_SITE");
			dbSite = "TLS";
			 		
			}catch(IOException ioe){
				System.out.println("IO Exception :"+ioe);
			}
			
     	
     	}




        
     	public void setLocation_code_list(String value)
	    {
	        this.location_code_list = value;
	    }
	    
	    
     	public void setdbSite(String value)
	    {
	        this.dbSite = value;
	    }
	    
	    public String getLocation_code_list()
	    {
	        return location_code_list;
	    }
	    
	    public String getLocation_description(){
	    	    	
	    	return location_description_list;
	    }
	    
	    
     	public void setLocation_location_list(String value)
	    {
	        this.location_description_list = value;
	    }
	    
	    
	    public String updateMaximoLocation(){
        	
        	
        	StringTokenizer st = new StringTokenizer(location_code_list,",");
        	StringTokenizer st1 = new StringTokenizer(location_description_list,"*;-,");
        	UpdateByMax ICD = new UpdateByMax();
        	String mystring,errormsg,location_desc;
        	errormsg = "";        	
	        ResultSet rs;
	        Statement stmt;
        	String a,b;
        	
        	try{
        		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
        		con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
					
        		}
        	catch(Exception exception5)
			{
			     System.out.println(exception5.getMessage());
			     exception5.printStackTrace();
			}
				
        	
        	
					//creating stuff in MAXIMO for LOCATION
					MXSession mxsession = MXSession.getSession();
					mxsession.setUserName(dbUserName);
					mxsession.setPassword(dbPassword);
					mxsession.setHost(dbServerName);
					mxsession.setSite(dbSite);
					
					try
					{
					    mxsession.connect();
					}
					catch(Throwable throwable)
					{
					    System.out.println("UNABLE TO CONNECT TO MAXIMO SERVER....");
					    throwable.printStackTrace();
					    
					}
				
							
							
							
        			while(st.hasMoreTokens()){
						
						
						mystring = st.nextToken();
						location_desc = st1.nextToken();
						
						if(ICD.UpdatedLocation(mystring,maximoDirectory)){
							errormsg = mystring + " Successfully updated<br>";
							
							
							// begin LOCATION creation in MAXIMO
							try {
							
			                stmt = con.createStatement();
							rs = stmt.executeQuery("SELECT * FROM UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T where CONTROLLER_BOX_NUMBER = '" + mystring  + "'" );
							
						
							rs.next();
				
				    		a = rs.getString("CONTROLLER_BOX_NUMBER");
							
							
							long l1 = System.currentTimeMillis();
				            MboSetRemote mbosetremote = mxsession.getMboSet("LOCATIONS");
				            mbosetremote.setWhere(" LOCATION = '" + a.toUpperCase() + "'" );
				            mbosetremote.reset();
				            MboRemote mboremote;
				            
				            int s7int = mbosetremote.count();
				            String s6 = "";
				            if(s7int>0){
				            	//update the record data
				            	mboremote = mbosetremote.getMbo(0);
								mboremote.setValue("DESCRIPTION",location_desc);
								mboremote.setValue("PARENT",rs.getString("RC_NO"));
								mboremote.setValue("LEASE_LINE_NUM",rs.getString("LINE_NO"));
								mboremote.setValue("INTERSEC_NUM",rs.getString("SITE_ID"));
								s6 = mboremote.getString("LOCATION");
								mboremote.toBeSaved();
								mbosetremote.save();
								
								
				            }
				            else{
					            //add if the no such record in MAXIMO
								mboremote = mbosetremote.add();
												
								//LOCATION Properties
								mboremote.setValue("LOCATION",a.toUpperCase());
								mboremote.setValue("DESCRIPTION",location_desc);
								mboremote.setValue("TYPE","OPERATING");
								mboremote.setValue("LOC_TYP","JUNCTION");
								mboremote.setValue("is_priority","N");
								mboremote.setValue("is_vip","N");
								mboremote.setValue("has_dl","N");
								mboremote.setValue("is_part_tm","N");
								mboremote.setValue("glide_ind","N");
								s6 = mboremote.getString("LOCATION");
								mbosetremote.save();
				            }
							
							long l3 = System.currentTimeMillis();
				            long l4 = l3 - l1;
				            System.out.println("Location (" + s6 + ") successfully created/updated, time taken : " + l4 + " ms.");
				            mbosetremote.reset();
				            
				            
				            
		        			rs.close();
		                    rs = null;
		                    closeConnection();
		                    
		                    
				            }catch(Exception exception5)
					        {
					            System.out.println(exception5.getMessage());
					            exception5.printStackTrace();
					        }
						}else{
							errormsg = "Error updating ICD";
						}
						
						
					}
					
					
        return errormsg;
        
        	
        	
       	}
       	
	    
	    
	    
	    public String generateFileOutput(){
        	
				java.util.Date now = new java.util.Date(); 
				
				formatter = new SimpleDateFormat("yyyyMMdd");
				
			 StringBuffer l_sb = new StringBuffer();
			 String myfilename = "MLOC"+ formatter.format(now) +".txt";	
				
             File myfile = new File(temp_path + myfilename);
             PrintStream p; // declare a print stream object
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

				String a,b;
				
				rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where ADD_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY DISABLED,JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				
				
			
				while (rs.next()) {
					
					
					b = "";
				    a = rs.getString("RC_NO");
				    b = a;
				    a = rs.getString("CONTROLLER_BOX_NUMBER");
				    b = b+ "," + a;
				    a = rs.getString("SITE_ID");
				    b = b+ "," + a;
				    a = rs.getString("LINE_NO");
				    b = b+ "," + a;
				    a = rs.getString("LOCATION");
				    b = b+ "," + a;
				    a = rs.getString("DISABLED");
				    b = b+ "," + a;
				    a = rs.getString("JUNC_TYP");		
				    b = b+ "," + a;
		
				
				    
                    // Connect print stream to the output stream
                    p.println (b);
					
				    
				}
				
				
                    
                rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where ADD_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is not null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY DISABLED,JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				
				
			
				while (rs.next()) {
					
					
					b = "";
				    a = rs.getString("RC_NO");
				    b = a;
				    a = rs.getString("CONTROLLER_BOX_NUMBER");
				    b = b+ "," + a;
				    a = rs.getString("SITE_ID");
				    b = b+ "," + a;
				    a = rs.getString("LINE_NO");
				    b = b+ "," + a;
				    a = rs.getString("LOCATION");
				    b = b+ "," + a;
				    a = rs.getString("DISABLED");
				    b = b+ "," + a;
				    a = rs.getString("JUNC_TYP");		
				    b = b+ "," + a;
		
				
				    
                    // Connect print stream to the output stream
                    p.println (b);
					
				    
				}
				
				
        			p.close();
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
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
        
        
        
        public String generateExcelOutput(){
        	
			java.util.Date now = new java.util.Date(); 
			
			formatter = new SimpleDateFormat("yyyyMMdd");
				
			 StringBuffer l_sb = new StringBuffer();
			 String myfilename = "MLOC"+ formatter.format(now) +".xls";	
				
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

				
//				rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where ADD_MAX = 'true'  ORDER BY SITE_ID");
				
				String a,b,c,d,e,f,g;
				
				
				
				p.println("<table align=\"center\" width=\"100%\"  border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
        		" ><tr><td width=\"100%\">" +
				" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
				" 	<tr>" +
				" <td align=\"center\" width=\"50\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">RC No</td>" +
				" <td align=\"center\" width=\"50\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Controller Box No</td>" +
				" <td align=\"center\" width=\"120\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Intersection No</td>" +
				" <td align=\"center\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Line No</td>" +
				" <td align=\"center\" width=\"*\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Location</td>" +
				" <td align=\"center\" width=\"*\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Inactive</td>" +
				" <td align=\"center\" width=\"*\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Junction Type</td>" +
				" </tr>" );
				
				
				rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where ADD_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N' ORDER BY DISABLED,JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				//rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where ADD_MAX = 'true'  ORDER BY SITE_ID");
				
				

				while (rs.next()) {
					
					
				    a = rs.getString("SITE_ID");
				    b = rs.getString("LINE_NO");
				    c = rs.getString("RC_NO");
				    d = rs.getString("LOCATION");
				    e = rs.getString("CONTROLLER_BOX_NUMBER");
				    f = rs.getString("DISABLED");
				    g = rs.getString("JUNC_TYP");			
				
				    
				    if(myrownum % 2 == 0){
				    p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + c + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + e + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + a + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + b + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + d + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + f + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + g + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				   		p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + c + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + e + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + a + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + b + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + d + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + f + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + g + "</td>" +
				" 	</tr>");
				
				   	}
				   	
				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    
                    
                rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where ADD_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is not null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N' ORDER BY DISABLED,JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				//rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where ADD_MAX = 'true'  ORDER BY SITE_ID");
				
				

				while (rs.next()) {
					
					
				    a = rs.getString("SITE_ID");
				    b = rs.getString("LINE_NO");
				    c = rs.getString("RC_NO");
				    d = rs.getString("LOCATION");
				    e = rs.getString("CONTROLLER_BOX_NUMBER");
				    f = rs.getString("DISABLED");
				    g = rs.getString("JUNC_TYP");
				    
				
				
				    
				    if(myrownum % 2 == 0){
				    p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + c + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + e + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + a + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + b + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + d + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + f + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + g + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				   		p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + c + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + e + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + a + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + b + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + d + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + f + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + g + "</td>" +
				" 	</tr>");
				
				   	}
				   	
				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                
                    
				
				 p.println("</table></td>" +
				" </tr>" +
				" </table>" );
				
				
				
        			p.close();
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		         p.println ("Could not connect to the database");
		        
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
        
	    
	    
	    
	    
        public String getResult(){
        	
		
        
        StringBuffer l_sb = new StringBuffer();
        
        ResultSet rs;
        Statement stmt;
        
        l_sb.append("<div id=\"tableContainer\" class=\"tableContainer\"><table align=\"center\" width=\"100%\" class=\"scrollTable\" class=\"MFParentTableBgColor\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
        		" ><tr><td width=\"100%\">" +
				" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
				" 	<thead class=\"fixedHeader\"><tr>" +
				" <td align=\"center\" width=\"30\" class=\"MFTableHeader\"><input type=\"checkbox\" onclick=\"checkAll();\" name=\"headerchecker\"></td>" +
				" 	    <td align=\"center\" width=\"50\" class=\"MFTableHeader\">RC No</td>" +
				" 	    <td align=\"center\" width=\"50\" class=\"MFTableHeader\">Controller Box No</td>" +
				" <td align=\"center\" width=\"120\" class=\"MFTableHeader\">Intersection No</td>" +
				" 	    <td align=\"center\" class=\"MFTableHeader\">Line No</td>" +
				" 	    <td align=\"center\" width=\"*\" class=\"MFTableHeader\">Location</td>" +
				" 	    <td align=\"center\" width=\"50\" class=\"MFTableHeader\">Inactive</td>" +
				" 	    <td align=\"center\" width=\"120\" class=\"MFTableHeader\">Junction Type</td>" +
				" 	</tr></thead>" );
				
				int myrownum = 0;
        
		    try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
		
		   
                stmt = con.createStatement();
                
				
				String a,b,c,d,e,f,g,tempString;
				
				rs = stmt.executeQuery("SELECT DIFF_CTRLBOX,DIFF_SITEID,DIFF_LINENO,DIFF_RCNO,SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where ADD_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY DISABLED,JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				//rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where ADD_MAX = 'true'  ORDER BY SITE_ID");
				
				

				while (rs.next()) {
					
					
				    a = rs.getString("SITE_ID");
				    b = rs.getString("LINE_NO");
				    c = rs.getString("RC_NO");
				    d = rs.getString("LOCATION");
				    e = rs.getString("CONTROLLER_BOX_NUMBER");
				    f = rs.getString("DISABLED");
				    g = rs.getString("JUNC_TYP");
				    
					//DIFF_CTRLBOX,DIFF_SITEID,DIFF_LINENO,DIFF_RCNO
					
					
//				    if(myrownum % 2 == 0){
//				    l_sb.append("<tr>" +
//				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowEven\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_location\" value=\"" + e + "\"></td>" +
//				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
//				" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" +
//				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
//				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
//				" 	<td class=\"MFTableContentRowEven\"><textarea name=\""+Integer.toString(myrownum)+"_location_desc\" id=\""+Integer.toString(myrownum)+"_location_desc\">" + d + "</textarea></td>" +
//				" 	<td class=\"MFTableContentRowEven\" align=\"center\" >" + f + "</td>" +
//				" 	<td class=\"MFTableContentRowEven\">" + g + "</td>" +
//				" 	</tr>");
//				    	}
//				   	else{
//				   		
//				   		l_sb.append("<tr>" +
//				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowOdd\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_location\" value=\"" + e + "\"></td>" +
//				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
//				" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" +
//				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
//				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
//				" 	<td class=\"MFTableContentRowOdd\"><textarea name=\""+Integer.toString(myrownum)+"_location_desc\" id=\""+Integer.toString(myrownum)+"_location_desc\">" + d + "</textarea></td>" +
//				" 	<td class=\"MFTableContentRowOdd\" align=\"center\" >" + f + "</td>" +
//				" 	<td class=\"MFTableContentRowOdd\">" + g + "</td>" +
//				" 	</tr>");
//				
//				   	}



				if(myrownum % 2 == 0){
				l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowEven\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_location\" value=\"" + e + "\"></td>");
				
				tempString = rs.getString("DIFF_RCNO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + c + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" );
				}
				
				tempString = rs.getString("DIFF_CTRLBOX");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + e + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" );
				}
				tempString = rs.getString("DIFF_SITEID");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + a + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" );
				}
				tempString = rs.getString("DIFF_LINENO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + b + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" );
					}
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" );
				}
				
				
				
				l_sb.append(" 	<td class=\"MFTableContentRowEven\"><textarea name=\""+Integer.toString(myrownum)+"_location_desc\" id=\""+Integer.toString(myrownum)+"_location_desc\">" + d + "</textarea></td>" +
				" 	<td class=\"MFTableContentRowEven\" align=\"center\" >" + f + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + g + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowOdd\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_location\" value=\"" + e + "\"></td>");
				
				
				
				tempString = rs.getString("DIFF_RCNO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + c + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" );
				}
				
				tempString = rs.getString("DIFF_CTRLBOX");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + e + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" );
				}
				tempString = rs.getString("DIFF_SITEID");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + a + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" );
				}
				tempString = rs.getString("DIFF_LINENO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + b + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" );
				}
				
				
				l_sb.append(" 	<td class=\"MFTableContentRowEven\"><textarea name=\""+Integer.toString(myrownum)+"_location_desc\" id=\""+Integer.toString(myrownum)+"_location_desc\">" + d + "</textarea></td>" +
				" 	<td class=\"MFTableContentRowOdd\" align=\"center\" >" + f + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + g + "</td>" +
				" 	</tr>");
				
				   	}

				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    
                    
                rs = stmt.executeQuery("SELECT DIFF_CTRLBOX,DIFF_SITEID,DIFF_LINENO,DIFF_RCNO,SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where ADD_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is not null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY DISABLED,JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				//rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where ADD_MAX = 'true'  ORDER BY SITE_ID");
				
				

				while (rs.next()) {
					
					
				    a = rs.getString("SITE_ID");
				    b = rs.getString("LINE_NO");
				    c = rs.getString("RC_NO");
				    d = rs.getString("LOCATION");
				    e = rs.getString("CONTROLLER_BOX_NUMBER");
				    f = rs.getString("DISABLED");
				    g = rs.getString("JUNC_TYP");
				    tempString = "";
				
				    if(myrownum % 2 == 0){
				l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowEven\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_location\" value=\"" + e + "\"></td>");
				
				tempString = rs.getString("DIFF_RCNO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + c + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" );
				}
				
				tempString = rs.getString("DIFF_CTRLBOX");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + e + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" );
				}
				tempString = rs.getString("DIFF_SITEID");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + a + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" );
				}
				tempString = rs.getString("DIFF_LINENO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + b + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" );
				}
				
				
				
				l_sb.append(" 	<td class=\"MFTableContentRowEven\"><textarea name=\""+Integer.toString(myrownum)+"_location_desc\" id=\""+Integer.toString(myrownum)+"_location_desc\">" + d + "</textarea></td>" +
				" 	<td class=\"MFTableContentRowEven\" align=\"center\" >" + f + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + g + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowOdd\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_location\" value=\"" + e + "\"></td>");
				
				
				
				tempString = rs.getString("DIFF_RCNO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + c + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" );
				}
				
				tempString = rs.getString("DIFF_CTRLBOX");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + e + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" );
				}
				tempString = rs.getString("DIFF_SITEID");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + a + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" );
				}
				tempString = rs.getString("DIFF_LINENO");
				if(tempString!=null){
					
					if(tempString.equalsIgnoreCase("true")){
						l_sb.append(" 	<td bgcolor=\"yellow\">" + b + "</td>" );
					}
					else{
						l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" );
					}
					
				}else{
					l_sb.append(" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" );
				}
				
				
				l_sb.append(" 	<td class=\"MFTableContentRowEven\"><textarea name=\""+Integer.toString(myrownum)+"_location_desc\" id=\""+Integer.toString(myrownum)+"_location_desc\">" + d + "</textarea></td>" +
				" 	<td class=\"MFTableContentRowOdd\" align=\"center\" >" + f + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + g + "</td>" +
				" 	</tr>");
				
				   	}
				   	
				   	
				   	
				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                
                    
                    
                    
                    closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		        l_sb.append(e.toString());
		    }


         l_sb.append("</table>" +
				" 	</td>" +
				" </tr>" +
				" </table><input type=\"hidden\" name=\"records_total\" value=\"" + Integer.toString(myrownum) + "\"></div>" );
				
				
                    return  l_sb.toString();
        
       	}
       	
	    
	    
	    
	    
	    
	    
	    
	    public String getResult1(){
        	
		
        
        StringBuffer l_sb = new StringBuffer();
        
        ResultSet rs;
        Statement stmt;
        
        l_sb.append("<div id=\"tableContainer\" class=\"tableContainer\"><table align=\"center\" width=\"100%\" class=\"scrollTable\" class=\"MFParentTableBgColor\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
        		" ><tr><td width=\"100%\">" +
				" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
				" 	<thead class=\"fixedHeader\"><tr>" +
				" 	    <td align=\"center\" width=\"50\" class=\"MFTableHeader\">RC No</td>" +
				" 	    <td align=\"center\" width=\"50\" class=\"MFTableHeader\">Controller Box No</td>" +
				" <td align=\"center\" width=\"120\" class=\"MFTableHeader\">Intersection No</td>" +
				" 	    <td align=\"center\" class=\"MFTableHeader\">Line No</td>" +
				" 	    <td align=\"center\" width=\"*\" class=\"MFTableHeader\">Location</td>" +
				" 	    <td align=\"center\" width=\"120\" class=\"MFTableHeader\">Junction Type</td>" +
				" 	</tr></thead>" );
				
				
				
				
				
				int myrownum = 0;
        
		    try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
		
		   
                stmt = con.createStatement();

				
				
				String a,b,c,d,e,f;
				
				//rs = stmt.executeQuery("SELECT * FROM MAXIMO.LOCATIONS WHERE LOCATION IN (SELECT CONTROLLER_BOX_NUMBER FROM ITPT_LL_LEASELINE_TEMP_T where EXIST_MAX = 'true' ) ORDER BY LOC_TYP,LOCATION ");
				
				rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where EXIST_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				

				while (rs.next()) {
					
//					
//				    a = rs.getString("INTERSEC_NUM");
//				    b = rs.getString("LEASE_LINE_NUM");
//				    c = rs.getString("PARENT");
//				    d = rs.getString("DESCRIPTION");
//				    e = rs.getString("LOCATION");
//				    f = rs.getString("LOC_TYP");
				    
				    
					
					
				    a = rs.getString("SITE_ID");
				    b = rs.getString("LINE_NO");
				    c = rs.getString("RC_NO");
				    d = rs.getString("LOCATION");
				    e = rs.getString("CONTROLLER_BOX_NUMBER");
				    f = rs.getString("JUNC_TYP");
				    
				    
				    if(myrownum % 2 == 0){
				    l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + f + "</td>" +
				" 	</tr>");
				
				    	}
				   	else{
				   		
				   		l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + f + "</td>" +
				" 	</tr>");
				
				   	}
				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    
                rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where EXIST_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is not null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				

				while (rs.next()) {
					
//					
//				    a = rs.getString("INTERSEC_NUM");
//				    b = rs.getString("LEASE_LINE_NUM");
//				    c = rs.getString("PARENT");
//				    d = rs.getString("DESCRIPTION");
//				    e = rs.getString("LOCATION");
//				    f = rs.getString("LOC_TYP");
				    
				    
					
					
				    a = rs.getString("SITE_ID");
				    b = rs.getString("LINE_NO");
				    c = rs.getString("RC_NO");
				    d = rs.getString("LOCATION");
				    e = rs.getString("CONTROLLER_BOX_NUMBER");
				    f = rs.getString("JUNC_TYP");
				    
				    
				    if(myrownum % 2 == 0){
				    l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + e + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + f + "</td>" +
				" 	</tr>");
				
				    	}
				   	else{
				   		
				   		l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + e + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + f + "</td>" +
				" 	</tr>");
				
				   	}
				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    
                    closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		        l_sb.append(e.toString());
		    }


         l_sb.append("</table>" +
				" 	</td>" +
				" </tr>" +
				" </table><input type=\"hidden\" name=\"records_total\" value=\"" + Integer.toString(myrownum) + "\"></div>" );
				
				
                    return  l_sb.toString();
        
       	}
       	
	    
	    
	    
	    
	    
	 
	 public String generateFileOutput1(){
        	
			java.util.Date now = new java.util.Date(); 
			
			formatter = new SimpleDateFormat("yyyyMMdd");
				
			 StringBuffer l_sb = new StringBuffer();
			 String myfilename = "MDLOC"+ formatter.format(now) +".txt";	
				
             File myfile = new File(temp_path + myfilename);
             PrintStream p; // declare a print stream object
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
				
				//rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where EXIST_MAX = 'true'  ORDER BY SITE_ID");
				
				//rs = stmt.executeQuery("SELECT * FROM MAXIMO.LOCATIONS WHERE LOCATION IN (SELECT CONTROLLER_BOX_NUMBER FROM ITPT_LL_LEASELINE_TEMP_T where EXIST_MAX = 'true' ) ORDER BY LOC_TYP,LOCATION ");
				
				
				
				String a,b;
				
				rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where EXIST_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				
				
			
				while (rs.next()) {
					
					
					b = "";
				    a = rs.getString("RC_NO");
				    b = a;
				    a = rs.getString("CONTROLLER_BOX_NUMBER");
				    b = b+ "," + a;
				    a = rs.getString("SITE_ID");
				    b = b+ "," + a;
				    a = rs.getString("LINE_NO");
				    b = b+ "," + a;
				    a = rs.getString("LOCATION");
				    b = b+ "," + a;
				    a = rs.getString("JUNC_TYP");
				    b = b+ "," + a;
				    
				    
				    
				    
//				    b = "";
//				    a = rs.getString("INTERSEC_NUM");
//				    b = a;
//				    a = rs.getString("LEASE_LINE_NUM");
//				    b = b+ "," + a;
//				    a = rs.getString("PARENT");
//				    b = b+ "," + a;
//				    a = rs.getString("DESCRIPTION");
//				    b = b+ "," + a;
//				    a = rs.getString("LOCATION");
//				    b = b+ "," + a;
//				    a = rs.getString("LOC_TYP");
//				    b = b+ "," + a;
				    

				    
                    // Connect print stream to the output stream
                    p.println (b);
					
				    
				}
				
				
		
                rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
				"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
				" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
				" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
				" where EXIST_MAX = 'true' and MAXIMO.LOCATIONS.JUNC_TYP is not null" +
				" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY JUNC_TYP,CONTROLLER_BOX_NUMBER ");
				
				
				
			
				while (rs.next()) {
					
					
					b = "";
				    a = rs.getString("RC_NO");
				    b = a;
				    a = rs.getString("CONTROLLER_BOX_NUMBER");
				    b = b+ "," + a;
				    a = rs.getString("SITE_ID");
				    b = b+ "," + a;
				    a = rs.getString("LINE_NO");
				    b = b+ "," + a;
				    a = rs.getString("LOCATION");
				    b = b+ "," + a;
				    a = rs.getString("JUNC_TYP");
				    b = b+ "," + a;
				    

				    
                    // Connect print stream to the output stream
                    p.println (b);
					
				    
				}
				
				
        			p.close();
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		         p.println ("Could not connect to the database");
		        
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
        
        
        
	public String generateExcelOutput1(){
	
		java.util.Date now = new java.util.Date(); 
		
		formatter = new SimpleDateFormat("yyyyMMdd");
		
		StringBuffer l_sb = new StringBuffer();
		String myfilename = "MDLOC"+ formatter.format(now) +".xls";	
		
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
		
			//rs = stmt.executeQuery("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T where EXIST_MAX = 'true'  ORDER BY SITE_ID");
			//rs = stmt.executeQuery("SELECT * FROM MAXIMO.LOCATIONS WHERE LOCATION IN (SELECT CONTROLLER_BOX_NUMBER FROM ITPT_LL_LEASELINE_TEMP_T where EXIST_MAX = 'true' ) ORDER BY LOC_TYP,LOCATION ");
			
			rs = stmt.executeQuery("SELECT SITE_ID,LINE_NO,RC_NO,UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.LOCATION, " +
			"CONTROLLER_BOX_NUMBER,MAXIMO.LOCATIONS.DISABLED,MAXIMO.LOCATIONS.JUNC_TYP FROM " +
			" UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T LEFT JOIN MAXIMO.LOCATIONS " +
			" ON UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T.CONTROLLER_BOX_NUMBER  = MAXIMO.LOCATIONS.LOCATION " +
			" where EXIST_MAX = 'true' " +
			" and MAXIMO.LOCATIONS.DISABLED = 'N'  ORDER BY JUNC_TYP,CONTROLLER_BOX_NUMBER ");
		
			
			String a,b,c,d,e,f;
			
			
			
			p.println("<table align=\"center\" width=\"100%\"  border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
			" ><tr><td width=\"100%\">" +
			" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
			" 	<tr>" +
			" <td align=\"center\" width=\"120\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">RC No</td>" +
			" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Controller Box No</td>" +
			" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Intersection No</td>" +
			" <td align=\"center\" width=\"*\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Line No</td>" +
			" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Location</td>" +
			" <td align=\"center\" width=\"120\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Junction Type</td>" +
			" </tr>" );
			
			
			while (rs.next()) {
				
				
			    a = rs.getString("SITE_ID");
			    b = rs.getString("LINE_NO");
			    c = rs.getString("RC_NO");
			    d = rs.getString("LOCATION");
			    e = rs.getString("CONTROLLER_BOX_NUMBER");
			    f = rs.getString("JUNC_TYP");
			    
			    
		//				    a = rs.getString("INTERSEC_NUM");
		//				    b = rs.getString("LEASE_LINE_NUM");
		//				    c = rs.getString("PARENT");
		//				    d = rs.getString("DESCRIPTION");
		//				    e = rs.getString("LOCATION");
		//				    f = rs.getString("LOC_TYP");
			    
			    
			    
			    if(myrownum % 2 == 0){
			    p.println("<tr>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + c + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + e + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + a + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + b + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + d + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + f + "</td>" +
			" 	</tr>");
			    	}
			   	else{
			   		
			   		p.println("<tr>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + c + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + e + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + a + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + b + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + d + "</td>" +
			" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + f + "</td>" +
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
			
		} catch (SQLException e) {
		    // Could not connect to the database
		     p.println ("Could not connect to the database");
		    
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
        
        
	public String generateRoarFileOutput(){
           
	    return "";
	}
	
	
	public String generateDLRoarExcelOutput(){
		 java.util.Date now = new java.util.Date(); 
		
		formatter = new SimpleDateFormat("yyyyMMdd");
    	SimpleDateFormat sdf2 = new SimpleDateFormat("HH:mm:ss");
		
		StringBuffer l_sb = new StringBuffer();
		String myfilename = "WorkingFile.xls";	
		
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
		    
		    System.out.println(dbServerSID);
		    System.out.println(dbUser);
		    System.out.println(dbUserPassword);
			con=DriverManager.getConnection(dbServerSID, dbUser, dbUserPassword);
		
		    stmt = con.createStatement();
		    
		    
		    
			p.println("<table align=\"center\" width=\"100%\"  border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
			" ><tr><td width=\"100%\">" +
			" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
			" 	<tr>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">DATE</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">REGION</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">INTERSECTION NO</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">DETECTOR ALARM</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">NEW FAULT</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">WOID</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Follow Up Parent WOID</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Status</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Dept/Agency</td>" +
			" </tr>" );
			
			
		    
			String sLocation,sFunc,sIntNo,sVIP,sLst_Reinst_Dt,sEqNum,sRegion,sDivision,sLocDesc,sCauseCode,sReinstatementDate,sCTRemarks,sStatus,sDept,sParent,sOrigin,sFaultDetected,sWorkflow;
			
			java.util.Date tempDate = null;
			formatter = new SimpleDateFormat("dd MMMM yyyy");
			
			
			
		    rs = stmt.executeQuery(" select DADATE ,DAREGION ,DAINTERSECNO ,DETECTORALARM,NEWFAULT  ,WOID ,FOLLOWUPWOID ,DEPTAGENCY ,DIVISION ,STATUS  from umhinterface.detloopdeptagency where DEPTAGENCY IS NULL order by DAREGION ,DAINTERSECNO ,DETECTORALARM  ");
			 
			
			while (rs.next()) {
				
				
				if(myrownum % 2 == 0){
				p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DADATE") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DAREGION") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DAINTERSECNO") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DETECTORALARM") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("NEWFAULT") + "</td>" );
				
				if(rs.getString("WOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("WOID") + "</td>" );
				
				
				if(rs.getString("FOLLOWUPWOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("FOLLOWUPWOID") + "</td>" );
				
				
				if(rs.getString("STATUS")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("STATUS") + "</td>" );
				
				
				if(rs.getString("DEPTAGENCY")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DEPTAGENCY") + "</td>" );
				
					p.println(" 	</tr>");
					
					
				    	}
				   	else{
				   		
				p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DADATE") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DAREGION") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DAINTERSECNO") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DETECTORALARM") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("NEWFAULT") + "</td>" );
				
				
				if(rs.getString("WOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("WOID") + "</td>" );
				
				
				if(rs.getString("FOLLOWUPWOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("FOLLOWUPWOID") + "</td>" );
				
				
				if(rs.getString("STATUS")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("STATUS") + "</td>" );
				
				
				if(rs.getString("DEPTAGENCY")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DEPTAGENCY") + "</td>" );
				
					p.println(" 	</tr>");
					
				
				   	}
			    
		        myrownum++;
	        
	        
			}
			
			rs.close();
	        rs = null;
				
				
				
			rs = stmt.executeQuery(" select DADATE ,DAREGION ,DAINTERSECNO ,DETECTORALARM,NEWFAULT  ,WOID ,FOLLOWUPWOID ,DEPTAGENCY ,DIVISION ,STATUS  from umhinterface.detloopdeptagency where DEPTAGENCY IS NOT NULL order by DAREGION ,DAINTERSECNO ,DETECTORALARM  ");
			 
			
			while (rs.next()) {
				
				
				if(myrownum % 2 == 0){
				p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DADATE") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DAREGION") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DAINTERSECNO") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DETECTORALARM") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("NEWFAULT") + "</td>" );
				
				if(rs.getString("WOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("WOID") + "</td>" );
				
				
				if(rs.getString("FOLLOWUPWOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("FOLLOWUPWOID") + "</td>" );
				
				
				if(rs.getString("STATUS")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("STATUS") + "</td>" );
				
				
				if(rs.getString("DEPTAGENCY")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + rs.getString("DEPTAGENCY") + "</td>" );
				
					p.println(" 	</tr>");
					
					
				    	}
				   	else{
				   		
				p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DADATE") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DAREGION") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DAINTERSECNO") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DETECTORALARM") + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("NEWFAULT") + "</td>" );
				
				
				if(rs.getString("WOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("WOID") + "</td>" );
				
				
				if(rs.getString("FOLLOWUPWOID")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("FOLLOWUPWOID") + "</td>" );
				
				
				if(rs.getString("STATUS")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("STATUS") + "</td>" );
				
				
				if(rs.getString("DEPTAGENCY")==null)
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">&nbsp;</td>" );
				else
					p.println("<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + rs.getString("DEPTAGENCY") + "</td>" );
				
					p.println(" 	</tr>");
					
				
				   	}
			    
		        myrownum++;
	        
	        
			}
			
			rs.close();
	        rs = null;
				
				
				
				
				
				
				
			
			
			 p.println("</table></td>" +
			" </tr>" +
			" </table>" );
			
		
			p.close();
	        
			
		} catch (SQLException e) {
		    // Could not connect to the database
		     System.out.println (e.toString());
		     p.println ("Could not connect to the database");
		    
		}
		
		
		
		}
		catch (Exception e)
		{
		     	System.out.println (e.toString());
		        System.err.println ("Error writing to file");
		}
		
		
		
		l_sb.append("<form action=\"ste_download.jsp\" method=\"post\" name=\"downloadForm\" target=\"_self\">" +
					"<input type=\"hidden\" name=\"filepath\" value=\""+temp_path+"\">"+      			  
					"<input type=\"hidden\" name=\"file\" value=\""+myfilename+"\"></form>");
					
					
					
		return l_sb.toString();         	
	
	
	
	}	
	     
	public String generateRoarExcelOutput(String sDivisionID){
        
        java.util.Date now = new java.util.Date(); 
		
		formatter = new SimpleDateFormat("yyyyMMdd");
    	SimpleDateFormat sdf2 = new SimpleDateFormat("HH:mm:ss");
		
		StringBuffer l_sb = new StringBuffer();
		String myfilename = sDivisionID + "_Listing_of_Outstanding_Faulty_Detector_Details.xls";	
		
		File myfile = new File(temp_path + myfilename);
		PrintStream p; // declare a print stream object
		
		try
		{
		       
	        FileOutputStream fout = new FileOutputStream (myfile);
		
		
			ResultSet rs,rs1,rs2;
			Statement stmt,stmt1,stmt2;
		
			p = new PrintStream(fout);
			
			int myrownum = 0;
		    
		 
		 try {
		
		    // Load the JDBC driver
		   
		    DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		    
		    System.out.println(dbServerSID);
		    System.out.println(dbUser);
		    System.out.println(dbUserPassword);
			con=DriverManager.getConnection(dbServerSID, dbUser, dbUserPassword);
		
		    stmt = con.createStatement();
		    stmt1 = con.createStatement();
		    stmt2 = con.createStatement();
		    
		    
		    
			p.println("<table align=\"center\" width=\"100%\"  border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
			" ><tr><td width=\"100%\">" +
			" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
			" 	<tr>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Division</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Region</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Intersection No</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Location</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">VIP</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Fault Detected On</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Loop No</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Function</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Cause Code</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">CT Remarks</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Dept/Agency</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">WO Status</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">In Workflow</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Parent WO</td>" +
			" <td align=\"center\"  style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Origin WO</td>" +
			" </tr>" );
		    
			String sLocation,sFunc,sIntNo,sVIP,sLst_Reinst_Dt,sEqNum,sRegion,sDivision,sLocDesc,sCauseCode,sReinstatementDate,sCTRemarks,sStatus,sDept,sParent,sOrigin,sFaultDetected,sWorkflow;
			java.util.Date tempDate = null;
			formatter = new SimpleDateFormat("dd MMMM yyyy");
			
			
			
		    rs1 = stmt1.executeQuery(" SELECT INTERSEC_NUM,LOCATION,EQNUM,LOC_DIVISION,LOC_REGION,LOC_DESC,REINST_DT, " +
			" FAULT_DETECT_DT,TSK_CAUSECODE,RMK_CT,DEPARTMENT,STATUS,PARENT,ORIGIN_WO " +
			" FROM MAXIMO.WORKORDER WHERE LOC_DIVISION='"+sDivisionID+"' AND PROBLEMCODE='FAULTY' AND SITEID='TLS' AND WOJP1 IN ('TSDWO','TSDWOCON')  AND WO19 IS NULL AND ISTASK='Y' AND STATUS NOT IN ('CAN') ORDER BY LOC_DIVISION,LOC_REGION,INTERSEC_NUM,EQNUM " );
			
			
			while (rs1.next()) {
				
				
				sEqNum = rs1.getString("EQNUM");
				sRegion = rs1.getString("LOC_REGION");
				sDivision = rs1.getString("LOC_DIVISION");
				sLocDesc = rs1.getString("LOC_DESC");
				sCauseCode = rs1.getString("TSK_CAUSECODE");
				if(rs1.getDate("REINST_DT")!=null){
					sReinstatementDate = formatter.format(rs1.getDate("REINST_DT"));
				}else{
					sReinstatementDate = "";
				}
				sCTRemarks = rs1.getString("RMK_CT");
				sStatus = rs1.getString("STATUS");
				sDept = rs1.getString("DEPARTMENT");
				sStatus = rs1.getString("STATUS");
				sParent = rs1.getString("PARENT");
				sOrigin = rs1.getString("ORIGIN_WO");
				sLocation=rs1.getString("LOCATION");
				sIntNo=rs1.getString("INTERSEC_NUM");
		    	System.out.println("Location = " + sLocation);
				if(rs1.getDate("FAULT_DETECT_DT")!=null){						
					sFaultDetected = formatter.format(rs1.getDate("FAULT_DETECT_DT"));
					sFaultDetected = sFaultDetected + " " + sdf2.format(rs1.getTime("FAULT_DETECT_DT"));
				}
				else{
					
					sFaultDetected = "";
					
				}
				
	    		System.out.println("check 1");
		    		
				rs = stmt.executeQuery(" SELECT IS_VIP,LST_REINST_DT FROM MAXIMO.LOCATIONS WHERE SITEID='TLS' AND DISABLED='N' " +
	    		" AND LOCATION='"+sLocation+"'  " );
	    		
	    		if(rs.next()) {
				
					if(rs.getDate("LST_REINST_DT")!=null){
						sLst_Reinst_Dt=formatter.format(rs.getDate("LST_REINST_DT"));
					}else{
						sLst_Reinst_Dt="";
					}
					sVIP=rs.getString("IS_VIP");
					
			
				}else{
					sVIP = "";
					sLst_Reinst_Dt="";
				}
				rs.close();
		        rs = null;
			
		    System.out.println("check 2");
		    
				if(sParent!=null && sParent.length()>1){
					rs2 = stmt2.executeQuery(" SELECT WFACTIVE FROM MAXIMO.WORKORDER WHERE SITEID='TLS' AND WONUM='"+sParent+"' " );
					if(rs2.next()){
						sWorkflow = rs2.getString("WFACTIVE");
					}else{
						sWorkflow = "N";
					}
					rs2.close();
	        		rs2 = null;						
				}else{
					sWorkflow = "N";
				}
					
					
		    System.out.println("check 3");
		    
				if(sEqNum!=null && sEqNum.length()>1){
				
					rs2 = stmt2.executeQuery(" SELECT FUNC FROM MAXIMO.EQUIPMENT WHERE SITEID='TLS' AND EQNUM='"+sEqNum+"' " );
					if(rs2.next()){
						sFunc = rs2.getString("FUNC");
					}else{
						sFunc = "";
					}
					rs2.close();
	        		rs2 = null;	
        		
				}else{
					
					sFunc = "";
					
				}
				
					
		    System.out.println("check 4");
				if(myrownum % 2 == 0){
				p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sDivision + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sRegion + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sIntNo + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sLocation + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sVIP + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sFaultDetected + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sEqNum + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sFunc + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sCauseCode + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sCTRemarks + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sDept + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sStatus + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sWorkflow + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sParent + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + sOrigin + "</td>" +
				" 	</tr>");
				
				    	}
				   	else{
				   		
				p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sDivision + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sRegion + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sIntNo + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sLocation + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sVIP + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sFaultDetected + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sEqNum + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sFunc + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sCauseCode + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sCTRemarks + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sDept + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sStatus + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sWorkflow + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sParent + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + sOrigin + "</td>" +
				" 	</tr>");
				
				   	}
			    
		        myrownum++;
	        
	        
			}
			
			rs1.close();
	        rs1 = null;
				
			
			
			 p.println("</table></td>" +
			" </tr>" +
			" </table>" );
			
		
			p.close();
	        
			
		} catch (SQLException e) {
		    // Could not connect to the database
		     System.out.println (e.toString());
		     p.println ("Could not connect to the database");
		    
		}
		
		
		
		}
		catch (Exception e)
		{
		     	System.out.println (e.toString());
		        System.err.println ("Error writing to file");
		}
		
		
		
		l_sb.append("<form action=\"ste_download.jsp\" method=\"post\" name=\"downloadForm\" target=\"_self\">" +
					"<input type=\"hidden\" name=\"filepath\" value=\""+temp_path+"\">"+      			  
					"<input type=\"hidden\" name=\"file\" value=\""+myfilename+"\"></form>");
					
					
					
		return l_sb.toString();         	
	
	    
	}
	
        
	private void closeConnection(){
		try{
		   if(con!=null)
		        con.close();
		   con=null;
		}catch(Exception e){
		   e.printStackTrace();
		}
	}
	
     
     
 }


