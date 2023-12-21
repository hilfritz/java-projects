
package ste.umh.app.cronjob;

import java.io.*;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import psdi.server.SimpleCronTask;
import psdi.server.*;
import java.*;
import java.lang.*;
import java.util.Properties;
import java.lang.reflect.*;
import java.io.InputStream;
import java.io.*;
import java.text.DateFormat;
import java.sql.*;
import java.text.*;
import java.util.*;
import java.text.DateFormat;
import java.io.Serializable;



public class staticDataLeaseLine extends SimpleCronTask
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2006/03/23 07:47:50 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: staticDataLeaseLine.java,v $
 	 *	@Revision History Revision 1.6  2006/03/23 07:47:50  thauhuang
 	 *	@Revision History athau20060323 : add new class RetrieveJeyesAsset and RetrieveShortTunnelAsset to be executed
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/09/23 09:58:19  adji
 	 *	@Revision History adji20050923: added CLASS_NAME like '%SendERMSData%' for execution
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	private String maximoDirectory = "";
	private String maximoPassword = "";
	private String maximoUserName = "";
	private java.sql.Connection  con = null;
    private String serverName,dbServerName,dbSite;
    private String portNumber,dbPortNumber;
    private String databaseName,dbDatabaseName;
    private String userName,dbUserName ;
    private String password,dbPassword ;
    private String downloadpath ;
    private String temp_path = "";
    
    public staticDataLeaseLine()
    {
    }

    public void init()
    {
        try
        {
        	MXServer mxServer =  MXServer.getMXServer();
        	maximoDirectory = mxServer.getConfig().getProperty("mxe.home") + "/";
        	maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
        	maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
        	
    		Properties pt = new Properties();
					
					
			InputStream configStream = new FileInputStream(maximoDirectory + "masterCron.properties");

			pt.load(configStream);
	 		
	 		dbServerName = pt.getProperty("MAX_SERVERNAME").trim();
	 		dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	 		dbDatabaseName = pt.getProperty("MAX_SID").trim();
	 		dbUserName = maximoUserName;
	 		dbPassword= maximoPassword;
        	
        	
        }
        catch(Exception exception)
        {
            System.out.println("staticDataLeaseLine Jobs - Exception.");
            exception.printStackTrace();
            return;
        }
    }

    public String getName()
    {
        return "staticDataLeaseLine Job";
    }

    public void cronAction()
    {
    	try{
    		
    		
       	//start query to master cron table
       	
		ResultSet rs;
		Statement stmt;
		java.util.Date now = new java.util.Date(); 
		
       	
       	Format formatter;
       	
				formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
		  try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				
				con=DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword);
				
				stmt = con.createStatement();
                
               	
               	
               	
               	//start execution for type 1 ---- repetition type
               	
				rs = stmt.executeQuery("SELECT * FROM CRON_MASTER " + 
				"WHERE CLASS_TYPE = 1 AND START_TIME <= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  AND ( CLASS_NAME like '%SendERMSData%' or CLASS_NAME like '%SendStaticData%' or CLASS_NAME like '%RetrieveLeaseLine%'  or CLASS_NAME like '%RetrieveJeyesAsset%' or CLASS_NAME like '%RetrieveShortTunnelAsset%' or CLASS_NAME like '%RetrieveEAAsset%' or CLASS_NAME like '%RetrieveITPTAsset%' or CLASS_NAME like '%RetrievePGSAsset%' )  ORDER BY CLASS_NAME");
				
				
				int myrownum = 0;
				String ste_classname,task_uid,interval_time,interval_type,temp;
				
				
				java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				
				while (rs.next()) {
					
					System.gc();
					Runtime ste_run = Runtime.getRuntime();
					Process ste_process;
				    ste_classname = rs.getString("CLASS_NAME");
				    task_uid = rs.getString("TASK_UID");
					
					String d1 = rs.getString("LAST_EXECUTION");
					
					if(d1 == null){
						
						
						//first time execution of class
						
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
								
								
								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );
								
    							System.out.println(getRunningClassResult(ste_classname));
								
								String updatestmt = "";
								now = new java.util.Date(); 
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		
                		
								
								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
								
					
						
						
						
						
						
					}
					else{
						
						
						try{
								
							long ReportTime = sdf.parse(d1).getTime();
							java.util.Date ReportTimeD = new java.util.Date(ReportTime);
							
		      				long l1 = ReportTimeD.getTime();
		      				long l2 = now.getTime();
		      				long difference = Math.abs(l2 - l1);
		      				
						    difference = difference / 60000;
						    temp = Long.toString(difference);
						    int interval_difference = Integer.parseInt(temp);
						    
						    
						    interval_time = rs.getString("INTERVAL_TIME");
							interval_type = rs.getString("INTERVAL_TYPE");
							
								
								
							int min_interval;
								
							if(interval_type.equals("m")){
					    		min_interval = Integer.parseInt(interval_time);
					    		
					    			if(min_interval <= interval_difference){
					    			
					    				//if less execute the class
							
										formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
										
										System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );											
										System.out.println(getRunningClassResult(ste_classname));
										
										String updatestmt = "";
										now = new java.util.Date(); 
										//update last execution time of the class
										updatestmt = "  UPDATE CRON_MASTER SET " +
							                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
							                		" WHERE TASK_UID = " + task_uid ;        		
		                		
										
										stmt = con.createStatement();
										stmt.executeUpdate(updatestmt); 
												
									
											
									
					    				
					    			}
					    		
					    			
					    		
					    		}
					    	else if(interval_type.equals("H")){
					    		min_interval = 60 * Integer.parseInt(interval_time);
					    		
					    		
					    		if(min_interval <= interval_difference){
					    			
					    				//if less execute the class
										formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
										
										System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );
												
										
										System.out.println(getRunningClassResult(ste_classname));
										
										String updatestmt = "";
										now = new java.util.Date(); 
										//update last execution time of the class
										updatestmt = "  UPDATE CRON_MASTER SET " +
							                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
							                		" WHERE TASK_UID = " + task_uid ;        		
		                		
										
										stmt = con.createStatement();
										stmt.executeUpdate(updatestmt); 
										
									
									
					    				
					    			}
					    			
					    			
					    		
					    		}
					    	else if(interval_type.equals("D")){
					    		
					    		min_interval = Integer.parseInt(interval_time);
            					Calendar thecalendar = new GregorianCalendar();
            					thecalendar.setTime(ReportTimeD);
            					thecalendar.add(thecalendar.DATE, min_interval);
            					java.util.Date targetDate = thecalendar.getTime();
            					now = new java.util.Date();
            					
            					String querydate = sdf.format(thecalendar.getTime());
            					
            					if(now.after(targetDate)){
            						
            						//execute the class
            						
									formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
									
									System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );
										
									
									System.out.println(getRunningClassResult(ste_classname));
									
									String updatestmt = "";
									now = new java.util.Date(); 
									//update last execution time of the class
									updatestmt = "  UPDATE CRON_MASTER SET " +
						                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
						                		" WHERE TASK_UID = " + task_uid ;        		
	                		
									
									stmt = con.createStatement();
									stmt.executeUpdate(updatestmt); 
													
											
            							
            						}
            					            					
					    		
					    		}
					    	else if(interval_type.equals("w")){
					    		
					    		min_interval = 7*Integer.parseInt(interval_time);
            					Calendar thecalendar = new GregorianCalendar();
            					thecalendar.setTime(ReportTimeD);
            					thecalendar.add(thecalendar.DATE, min_interval);
            					java.util.Date targetDate = thecalendar.getTime();
            					now = new java.util.Date();
            					
            					String querydate = sdf.format(thecalendar.getTime());
            					
            					if(now.after(targetDate)){
            						
            						//execute the class
									formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
									
									System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );
										
									
									System.out.println(getRunningClassResult(ste_classname));
									
									String updatestmt = "";
									now = new java.util.Date(); 
									//update last execution time of the class
									updatestmt = "  UPDATE CRON_MASTER SET " +
						                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
						                		" WHERE TASK_UID = " + task_uid ;        		
	                		
									
									stmt = con.createStatement();
									stmt.executeUpdate(updatestmt); 
													
										
            						}
            					
					    		
					    		}
					    	else if(interval_type.equals("M")){
					    		
					    		
					    			min_interval = Integer.parseInt(interval_time);
	            					Calendar thecalendar = new GregorianCalendar();
	            					thecalendar.setTime(ReportTimeD);
	            					thecalendar.add(thecalendar.MONTH, min_interval);
	            					java.util.Date targetDate = thecalendar.getTime();
	            					now = new java.util.Date();
	            					
	            					String querydate = sdf.format(thecalendar.getTime());
	            					
	            					if(now.after(targetDate)){
	            						
	            						//execute the class
										formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
										
										System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );
										
										
										System.out.println(getRunningClassResult(ste_classname));
										
										String updatestmt = "";
										now = new java.util.Date(); 
										//update last execution time of the class
										updatestmt = "  UPDATE CRON_MASTER SET " +
							                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
							                		" WHERE TASK_UID = " + task_uid ;        		
		                		
										
										stmt = con.createStatement();
										stmt.executeUpdate(updatestmt); 
														
											
	            						}
						    		
					    		
					    		}
					    	else if(interval_type.equals("y")){
					    		
					    		
					    			min_interval = Integer.parseInt(interval_time);
	            					Calendar thecalendar = new GregorianCalendar();
	            					thecalendar.setTime(ReportTimeD);
	            					thecalendar.add(thecalendar.YEAR, min_interval);
	            					java.util.Date targetDate = thecalendar.getTime();
	            					now = new java.util.Date();
	            					
	            					String querydate = sdf.format(thecalendar.getTime());
	            					
	            					if(now.after(targetDate)){
	            						
	            						//execute the class
										formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
										
										System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );
										
										System.out.println(getRunningClassResult(ste_classname));
										
										String updatestmt = "";
										now = new java.util.Date(); 
										//update last execution time of the class
										updatestmt = "  UPDATE CRON_MASTER SET " +
							                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
							                		" WHERE TASK_UID = " + task_uid ;        		
		                		
										
										stmt = con.createStatement();
										stmt.executeUpdate(updatestmt); 
														
											
												
	            							
	            						}
					    		
					    		
					    		}
							
				    	}
						catch(ParseException poe){
							
							System.out.println(poe.toString());
							
						}
						
					
				    		
					}
      
				    
				}
				
				
        		rs.close();
                rs = null;
                
                
                
                
                
	          try{
	               if(con!=null)
	                    con.close();
	               con=null;
	          }catch(Exception e){
	               e.printStackTrace();
	          }
				
		    }  catch (SQLException e) {
		    	
		         System.out.println(e.toString());
		        
		    }
    		
        
    	}
    	catch(Exception e){
    		System.out.println(e.toString());
    	}
    }





	public String getRunningClassResult(String steRunningClass){
			
			String outputResult = "";
				
				
				try{

				Runtime ste_run = Runtime.getRuntime();
				Process ste_process;
				ste_process = ste_run.exec("java " + steRunningClass + "    " + maximoDirectory);		
				outputResult = OutputStrmInOut(ste_process,steRunningClass);

				    	}
						catch(Exception e){
							
							outputResult = e.toString();
							
						}
			
			
			return outputResult;
			
			
		}
      
        
	      public String OutputStrmInOut(Process a,String className){
	      	
	      	
        		StringBuffer l_sb = new StringBuffer();
        		l_sb.append("Process started for " + className + "\n");
        		
				try{
					InputStream stdnoerr = a.getInputStream();
			      	String line = null;
			      	InputStreamReader isr = new InputStreamReader(stdnoerr);
					BufferedReader br = new BufferedReader(isr);
		                        
		 
		            while((line =br.readLine())  != null ){
		            	l_sb.append(line + "\n");
		            }
		            
		            //int exitVal = a.waitFor();
		            //System.out.println(exitVal);
		            
				}catch(Exception e){
					
					l_sb.append(e.toString());
				}
				
				
				return l_sb.toString();
			}
			
			
			
}