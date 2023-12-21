package ste.das.app.equipment;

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
	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/26 06:45:08 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: ste_discrepancy_list.java,v $
 	 *	@Revision History Revision 1.1  2005/09/26 06:45:08  florence
 	 *	@Revision History Florence : 26092005 : ste.das.app.equipment classes committed for interface program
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
     public  String asset_code_list;
     private String maximoDirectory = "";
     private  String selectMethod = "cursor";
     private String temp_path = "";
     Format formatter;
     	    
	        

     // Constructor
     public ste_discrepancy_list(){    	
     	
		try{
					//
			        // 	Get the time interval of each message from 
			        // 	properties file in masterCron.properties
			        //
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
					dbSite = "DAS";
					
					System.out.println("finish intializing data");
			 		
				}catch(IOException ioe){
					System.out.println("IO Exception :"+ioe);
				}
				
		
     	
     	
     	}

        
        
     	public void setAsset_code_list(String value)
	    {
	        this.asset_code_list = value;
	    }
	    
	    
     	public void setdbSite(String value)
	    {
	        this.dbSite = value;
	    }
	    
	    public String getAsset_code_list()
	    {
	        return asset_code_list;
	    }
    
        
        public String generateFileOutput(){
        	
				java.util.Date now = new java.util.Date(); 
				
				formatter = new SimpleDateFormat("yyyyMMdd");
				
			 StringBuffer l_sb = new StringBuffer();
			 String myfilename = "MEQP"+ formatter.format(now) +".txt";	
				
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
				System.err.println (" Geeting Data from table");
				
				rs = stmt.executeQuery("SELECT * FROM UMHINTERFACE.DAS_FTP_EQTI_TEMP_T where ADD_MAX = 'true'  ORDER BY ASSETCODE");
				
				String a,b;
				
				System.err.println (" End Data from table");
			
				while (rs.next()) {
					
					
					b = "";
				    a = rs.getString("ASSETCODE");
				    b = a;
				    a = rs.getString("FELS_CODE");
				    b = b+ "," + a;
				    a = rs.getString("EQT_CODE");
				    b = b+ "," + a;
				    a = rs.getString("EQI_CODE");
				    b = b+ "," + a;
				    a = rs.getString("EQI_NAME");
				    b = b+ "," + a;
				    a = rs.getString("EQI_DIR");
				    b = b+ "," + a;
				    a = rs.getString("EQI_RP");
				    b = b+ "," + a;
				    a = rs.getString("EQI_LOC");
				    b = b+ "," + a;
				    a = rs.getString("EQI_IST");
				    b = b+ "," + a;
				    a = rs.getString("EQI_SNAME");
				    b = b+ "," + a;
				    a = rs.getString("EQI_ISTAGGABLE");
				    b = b+ "," + a;
				    a = rs.getString("EQT_NOLANE");
				    b = b+ "," + a;

                    // Connect print stream to the output stream
                    p.println (b);
					
				    
				}
				
				
        			p.close();
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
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

				
				rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.DAS_FTP_EQTI_TEMP_T where ADD_MAX = 'true'  ORDER BY ASSETCODE");
				
				String a,b,c;
				
				
				
				p.println("<table align=\"center\" width=\"100%\"  border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
        		" ><tr><td width=\"100%\">" +
				" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
				" 	<tr>" +
				" <td align=\"center\" width=\"*\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Asset Code</td>" +
				" <td align=\"center\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Equipment Name</td>" +
				" <td align=\"center\" width=\"80\" style=\"font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1\">Location</td>" +
				" </tr>" );
				
				
			
				while (rs.next()) {
					
					
					
					
					a = rs.getString("ASSETCODE");
				    b = rs.getString("EQI_NAME");
				    c = rs.getString("EQI_LOC");
				    
				    
				    if(myrownum % 2 == 0){
				    p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + a + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + b + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #CCFFFF\">" + c + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				   		p.println("<tr>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + a + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + b + "</td>" +
				" 	<td style=\"font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF\">" + c + "</td>" +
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
				
		    }  catch (SQLException e) {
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
        
        
        
        
        
        
        
        public String updateMaximoEquipment(){
        	
        	System.out.println("Geeting in Uploaded Method....1");
        	StringTokenizer st = new StringTokenizer(asset_code_list,",");
        	UpdateByMax ICD = new UpdateByMax();
        	String mystring,errormsg;
        	errormsg = "";        	
	        ResultSet rs;
	        Statement stmt;
        	String a,b;
        	System.out.println("Geeting in Uploaded Method....2");
        	try{
        		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				System.out.println("Geeting in Uploaded Method....3");
        		}
        	catch(Exception exception5)
			{
				System.out.println("Geeting in Uploaded Method....4");
			     System.out.println(exception5.getMessage());
			     exception5.printStackTrace();
			}
				
        	
        			while(st.hasMoreTokens()){
						System.out.println("Geeting in Uploaded Method....5");
						
						mystring = st.nextToken();
						
						if(ICD.UpdatedEquipment(mystring,maximoDirectory)){
							errormsg = mystring + " Successfully updated<br>";
							System.out.println("Geeting in Uploaded Method....6");
							//creating stuff in MAXIMO for EQUIPMENT
							MXSession mxsession = MXSession.getSession();
							mxsession.setUserName(dbUserName);
							mxsession.setPassword(dbPassword);
							mxsession.setHost(dbServerName);
							mxsession.setSite(dbSite);
							
							System.out.println("Geeting in Uploaded Method....7");
							try
							{
							    mxsession.connect();
								System.out.println("Geeting in Uploaded Method....8");
							}
							catch(Throwable throwable)
							{
							    System.out.println("UNABLE TO CONNECT TO MAXIMO SERVER....");
							    throwable.printStackTrace();
							}
							
							
							
							// begin EQUIPMENT creation in MAXIMO
							try {
		        
							con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
					
			                System.out.println("Geeting in Uploaded Method....9");
			                stmt = con.createStatement();
			
							
							rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.DAS_FTP_EQTI_TEMP_T where ASSETCODE = '" + mystring  + "'" );
							
						
							rs.next();
				
				    		a = rs.getString("ASSETCODE");
							
							
							long l1 = System.currentTimeMillis();
							
				            MboSetRemote mbosetremote = mxsession.getMboSet("EQUIPMENT");
							MboRemote mboremote = mbosetremote.add();
							
							//EQUIPMENT Properties
//							mboremote.setValue("EQNUM",a.toUpperCase());
							mboremote.setValue("DESCRIPTION",rs.getString("EQI_NAME"));
							mboremote.setValue("DIRECTION",rs.getString("EQI_DIR"));
							mboremote.setValue("LOC_DESC",rs.getString("EQI_LOC"));
							mboremote.setValue("KM_MARKING",rs.getString("EQI_RP"));
							mboremote.setValue("EXPRESSWAYCODE",rs.getString("EX_CODE"));
							mboremote.setValue("eqcode",rs.getString("EQI_CODE"));
							mboremote.setValue("EQPT_TYP",rs.getString("EQT_CODE"));
							mboremote.setValue("FELCODE",rs.getString("FELS_CODE"));
							mboremote.setValue("LOCATION",rs.getString("LOCATION"));
							
							String s6 = mboremote.getString("EQNUM");
							mbosetremote.save();
							
							
							long l3 = System.currentTimeMillis();
				            long l4 = l3 - l1;
				            System.out.println("Equipment (" + s6 + ") successfully created, time taken : " + l4 + " ms.");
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
				" 	    <td align=\"center\" class=\"MFTableHeader\">Equipment Name</td>" +
				" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Location</td>" +
				" 	</tr></thead>" );
				
				
				int myrownum = 0;
        
		    try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
		
                
                stmt = con.createStatement();

				
				rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.DAS_FTP_EQTI_TEMP_T where EXIST_MAX = 'true'  ORDER BY ASSETCODE");
				
				String a,b,c,d,e;
				

				while (rs.next()) {
					
					
				    a = rs.getString("ASSETCODE");
				    b = rs.getString("EQI_NAME");
				    c = rs.getString("EQI_LOC");
				    
				    
				    if(myrownum % 2 == 0){
				    l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				   		l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
				" 	</tr>");
				
				   	}
				    
				    myrownum++;
				    
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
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
				" 	    <td align=\"center\" class=\"MFTableHeader\">Equipment Name</td>" +
				" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Location</td>" +
				" 	</tr></thead>" );
				
				int myrownum = 0;
        
		    try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				con=DriverManager.getConnection("jdbc:oracle:thin:@"+ serverName +":"+portNumber +":"+ databaseName, userName, password);
		
		   
                stmt = con.createStatement();

				
				rs = stmt.executeQuery("SELECT * FROM  UMHINTERFACE.DAS_FTP_EQTI_TEMP_T where ADD_MAX = 'true'  ORDER BY ASSETCODE");
				
				String a,b,c,d,e;
				

				while (rs.next()) {
					
					
				    a = rs.getString("ASSETCODE");
				    b = rs.getString("EQI_NAME");
				    c = rs.getString("EQI_LOC");
				    
				    
				    if(myrownum % 2 == 0){
				    l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowEven\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_asset\" value=\"" + a + "\"></td>" +
				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				   		l_sb.append("<tr>" +
				"   <td align=\"center\" width=\"30\" class=\"MFTableContentRowOdd\"><input type=\"checkbox\" value=\"\" name=\""+Integer.toString(myrownum)+"_check\"><input type=\"hidden\" name=\""+Integer.toString(myrownum)+"_asset\" value=\"" + a + "\"></td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
				" 	</tr>");
				
				   	}
				    
				    myrownum++;
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
		        l_sb.append(e.toString());
		    }


         l_sb.append("</table>" +
				" 	</td>" +
				" </tr>" +
				" </table><input type=\"hidden\" name=\"records_total\" value=\"" + Integer.toString(myrownum) + "\"></div>" );
				
				
                    return  l_sb.toString();
        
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
