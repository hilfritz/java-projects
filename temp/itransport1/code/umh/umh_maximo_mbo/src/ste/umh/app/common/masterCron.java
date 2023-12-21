
package ste.umh.app.common;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Properties;
import java.util.StringTokenizer;

import psdi.server.MXServer;
import psdi.server.SimpleCronTask;

public class masterCron extends SimpleCronTask
{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.8 $
 	 *	@Date Modified $Date: 2006/03/23 07:56:55 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: masterCron.java,v $
 	 *	@Revision History Revision 1.8  2006/03/23 07:56:55  thauhuang
 	 *	@Revision History athau20060323 : to exclude the class RetrieveJeyesAsset and RetrieveShortTunnelAsset from being excuted since it executed by class staticLeaseLine
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/09/23 09:56:04  adji
 	 *	@Revision History adji20050923: exclude CLASS_NAME not like '%SendERMSData%'  from master cron execution
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/09/22 10:13:32  adji
 	 *	@Revision History adji20050922: shifted the time now to the time when master cron is being called by maximo
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/07/21 03:08:34  adji
 	 *	@Revision History adji20050721: added start time of master cron execution and end time of master cron execution
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 10:27:54  adji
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
    
    public masterCron()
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
            System.out.println("Master Cron Jobs - Exception.");
            exception.printStackTrace();
            return;
        }
    }

    public String getName()
    {
        return "STE Master Cron Job";
    }

    public void cronAction()
    {
		//start query to master cron table
		
		ResultSet rs;
		Statement stmt;
		java.util.Date now = new java.util.Date(); 
		Format formatter;
		formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");
		java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");	
		
		System.out.println("Master Cron Starts Execution at " + sdf.format(now));
		
		try 
		{
		    // Load the JDBC driver
		    DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		    
			con=DriverManager.getConnection("jdbc:oracle:thin:@" + dbServerName + ":" + dbPortNumber + ":"+ dbDatabaseName, dbUserName, dbPassword);

			stmt = con.createStatement();
		   	
		   	//start execution for type 1 ---- repetition type
		   	
			rs = stmt.executeQuery("SELECT * FROM CRON_MASTER " + 
			"WHERE CLASS_TYPE = 1 AND START_TIME <= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')   AND ( CLASS_NAME not like '%SendERMSData%' and CLASS_NAME not like '%SendStaticData%' and CLASS_NAME not like '%RetrieveLeaseLine%' and CLASS_NAME not like '%RetrieveJeyesAsset%' and CLASS_NAME not like '%RetrieveShortTunnelAsset%' and CLASS_NAME not like '%RetrieveEAAsset%' and CLASS_NAME not like '%RetrieveITPTAsset%' and CLASS_NAME not like '%RetrievePGSAsset%' )    ORDER BY CLASS_NAME");

			int myrownum = 0;
			String ste_classname,task_uid,interval_time,interval_type,temp;

			while (rs.next()) 
			{	
				System.gc();
			    ste_classname = rs.getString("CLASS_NAME");
			    task_uid = rs.getString("TASK_UID");

			    String s1 = rs.getString("START_TIME");
				String d1 = rs.getString("LAST_EXECUTION");

				if(d1 == null || d1.equalsIgnoreCase("") )
				{
					//first time execution of class
					formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

					System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

					System.out.println(getRunningClassResult(ste_classname));

					String updatestmt = "";
					//update last execution time of the class
					updatestmt = "  UPDATE CRON_MASTER SET " +
								" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
								" WHERE TASK_UID = " + task_uid ;
    		
					stmt = con.createStatement();
					stmt.executeUpdate(updatestmt); 
				}
				else
				{
					try
					{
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

						if(interval_type.equals("m"))
						{
				    		min_interval = Integer.parseInt(interval_time);

			    			if(min_interval <= interval_difference)
			    			{
			    				//if less execute the class
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );											
								System.out.println(getRunningClassResult(ste_classname));

								String updatestmt = "";
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		

								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
			    			}
				    	}
				    	else if(interval_type.equals("H"))
				    	{
				    		min_interval = 60 * Integer.parseInt(interval_time);

				    		if(min_interval <= interval_difference)
				    		{
			    				//if less execute the class
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

								System.out.println(getRunningClassResult(ste_classname));

								String updatestmt = "";
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		

								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
				    		}
				    	}
				    	else if(interval_type.equals("D"))
				    	{
				    		min_interval = Integer.parseInt(interval_time);
							Calendar thecalendar = new GregorianCalendar();
							thecalendar.setTime(ReportTimeD);
							thecalendar.add(thecalendar.DATE, min_interval);
							java.util.Date targetDate = thecalendar.getTime();

							//SHN: Fixed for SCMS 30/04/2012
							if (isSCMSBatch(ste_classname)) 
							{
								Date startDate = sdf.parse(s1);
								Calendar cal = GregorianCalendar.getInstance();
								cal.setTime(startDate);

								//just override the time
								thecalendar.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY));
								thecalendar.set(Calendar.MINUTE, cal.get(Calendar.MINUTE));
								thecalendar.set(Calendar.SECOND, 0);
								thecalendar.set(Calendar.MILLISECOND, 0);

								targetDate = thecalendar.getTime();
							}

							if(now.after(targetDate))
							{
								//execute the class
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
								
								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

								System.out.println(getRunningClassResult(ste_classname));
								
								String updatestmt = "";
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		
		        		
								
								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
							}
				    	}
				    	else if(interval_type.equals("w"))
				    	{
				    		min_interval = 7 * Integer.parseInt(interval_time);
							Calendar thecalendar = new GregorianCalendar();
							thecalendar.setTime(ReportTimeD);
							thecalendar.add(thecalendar.DATE, min_interval);
							java.util.Date targetDate = thecalendar.getTime();

							//SHN: Fixed for SCMS 30/04/2012
							if (isSCMSBatch(ste_classname)) 
							{
								Date startDate = sdf.parse(s1);
								Calendar cal = GregorianCalendar.getInstance();
								cal.setTime(startDate);

								//just override the time
								thecalendar.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY));
								thecalendar.set(Calendar.MINUTE, cal.get(Calendar.MINUTE));
								thecalendar.set(Calendar.SECOND, 0);
								thecalendar.set(Calendar.MILLISECOND, 0);

								targetDate = thecalendar.getTime();
							}

							if(now.after(targetDate))
							{
								//execute the class
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

								System.out.println(getRunningClassResult(ste_classname));

								String updatestmt = "";
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		

								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
							}
				    	}
				    	else if(interval_type.equals("M"))
				    	{
			    			min_interval = Integer.parseInt(interval_time);
	    					Calendar thecalendar = new GregorianCalendar();
	    					thecalendar.setTime(ReportTimeD);
	    					thecalendar.add(thecalendar.MONTH, min_interval);
	    					java.util.Date targetDate = thecalendar.getTime();

	    					//SHN: Fixed for SCMS 30/04/2012
							if (isSCMSBatch(ste_classname)) 
							{
								Date startDate = sdf.parse(s1);
								Calendar cal = GregorianCalendar.getInstance();
								cal.setTime(startDate);

								//just override the time
								thecalendar.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY));
								thecalendar.set(Calendar.MINUTE, cal.get(Calendar.MINUTE));
								thecalendar.set(Calendar.SECOND, 0);
								thecalendar.set(Calendar.MILLISECOND, 0);

								targetDate = thecalendar.getTime();
							}

	    					if(now.after(targetDate))
	    					{
	    						//execute the class
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

								System.out.println(getRunningClassResult(ste_classname));

								String updatestmt = "";
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		

								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
	    					}
				    	}
				    	else if(interval_type.equals("y"))
				    	{
			    			min_interval = Integer.parseInt(interval_time);
	    					Calendar thecalendar = new GregorianCalendar();
	    					thecalendar.setTime(ReportTimeD);
	    					thecalendar.add(thecalendar.YEAR, min_interval);
	    					java.util.Date targetDate = thecalendar.getTime();

	    					String querydate = sdf.format(thecalendar.getTime());

	    					if(now.after(targetDate))
	    					{
	    						//execute the class
								formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

								System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

								System.out.println(getRunningClassResult(ste_classname));

								String updatestmt = "";
								//update last execution time of the class
								updatestmt = "  UPDATE CRON_MASTER SET " +
					                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
					                		" WHERE TASK_UID = " + task_uid ;        		

								stmt = con.createStatement();
								stmt.executeUpdate(updatestmt); 
	    					}
				    	}
			    	}
					catch(ParseException poe)
					{
						System.out.println(poe.toString());
					}
				}
			}

			rs.close();
		    rs = null;

		    //start execution for type 2 --- fixed type
		    rs = stmt.executeQuery("SELECT * FROM CRON_MASTER " + 
			"WHERE CLASS_TYPE = 2  AND EXECUTION_TIME <= to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss') AND ( CLASS_NAME not like '%SendERMSData%' and CLASS_NAME not like '%SendStaticData%' and CLASS_NAME not like '%RetrieveLeaseLine%' )    ORDER BY CLASS_NAME");

			while (rs.next()) 
			{
				System.gc();

				try
				{
				    ste_classname = rs.getString("CLASS_NAME");
				    task_uid = rs.getString("TASK_UID");

					String d1 = rs.getString("EXECUTION_TIME");

				    long ExecutionTime = sdf.parse(d1).getTime();
					java.util.Date ExecutionTimeD = new java.util.Date(ExecutionTime);

					if(now.after(ExecutionTimeD))
					{
						//execute the class
						formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	

						System.out.println(formatter.format(now) + " master cron is executing " + ste_classname );

						System.out.println(getRunningClassResult(ste_classname));

						String updatestmt = "";

						//update last execution time of the class
						updatestmt = "  UPDATE CRON_MASTER SET " +
			                		" LAST_EXECUTION = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " +
			                		" WHERE TASK_UID = " + task_uid ;        		

						stmt = con.createStatement();
						stmt.executeUpdate(updatestmt); 
					}
				}
				catch(ParseException poe){
					System.out.println(poe.toString());
				}
			}

			rs.close();
		    rs = null;

			if(con!=null)
				con.close();
			con=null;

			now = new java.util.Date(); 

			System.out.println("Master Cron Ends Execution at " + sdf.format(now));
		}
		catch (Exception e) 
		{
		     System.out.println(e.toString());
		}
    }

	public String getRunningClassResult(String steRunningClass)
	{		
		String outputResult = "";
		
		try
		{
			/*
			 * Please make sure the CLASSPATH global variable is set:
			 * In UNIX: /app/mxadmin/.profile
			 * In Windows: Environment variables
			 * CLASSPATH="${CLASSPATH}:/app/mxadmin/MAXIMO/log4j-1.2.16.jar:/app/mxadmin/MAXIMO/build/mbo.jar:/app/mxadmin/MAXIMO/xml.jar:/app/mxadmin/MAXIMO/lib/xercesImpl.jar:/app/mxadmin/MAXIMO/lib/oraclethin.jar:/app/mxadmin/MAXIMO/actfiles/mgmtconsole/WEB-INF/lib/axis.jar:/app/mxadmin/MAXIMO/:."
			 */
			String classpath = System.getProperty("java.class.path", ".");
			Runtime ste_run = Runtime.getRuntime();
			Process ste_process;
			//ste_process = ste_run.exec("java " + steRunningClass + "    " + maximoDirectory);
			
			StringTokenizer st = new StringTokenizer(steRunningClass, " ");
			//the first part should be the class name
			if (st.hasMoreTokens())
			{
				steRunningClass = st.nextToken();
			}

			StringBuffer command = new StringBuffer("java -D64 -cp " + classpath + " " + steRunningClass + "    " + maximoDirectory);
			while(st.hasMoreTokens())
			{
				command.append(" " + st.nextToken());
			}
			System.out.println("Execute cronJob = "+ command.toString());

			ste_process = ste_run.exec(command.toString());
			outputResult = OutputStrmInOut(ste_process, steRunningClass);

    	}
		catch(Exception e)
		{	
			outputResult = e.toString();	
		}

		return outputResult;
	}
      
    
	public String OutputStrmInOut(Process a,String className)
	{
		StringBuffer l_sb = new StringBuffer();
		l_sb.append("Process started for " + className + "\n");
		
		try
		{
			InputStream stdnoerr = a.getInputStream();
	      	String line = null;
	      	InputStreamReader isr = new InputStreamReader(stdnoerr);
			BufferedReader br = new BufferedReader(isr);

	        while((line =br.readLine())  != null ){
	        	l_sb.append(line + "\n");
	        }

	        //int exitVal = a.waitFor();
	        //System.out.println(exitVal);
		}
		catch(Exception e)
		{	
			l_sb.append(e.toString());
		}

		return l_sb.toString();
	}
	
	private boolean isSCMSBatch(String className) 
	{
		if (className != null && className.trim().indexOf("SCMSFaultBatch") != -1)
		{
			return true;
		}
		
		return false;
	}

}