import java.sql.*;
import java.text.*;
import java.util.Properties;
import java.io.*;

public class ITPTftpFilesThread extends Thread
{	
	/*
	 *	This function is to process the file and put the data into their
	 *	respective table.
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		10 Nov 2004
	 *	
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTftpFilesThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/06/07 02:54:15  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,dat modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */	
	 
	static String filename[];
	static long Msg_Sent_Date_Time;
	static UMH.FTPDone[] iftpbulk;
	//static String  fileReprocess[];
	
	public static void passValue(UMH.FTPDone[] iftp){
		iftpbulk = iftp;
	}	

	public void run()
	{	
		Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		try
		{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}
		
		try
		{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_FTPDONE"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(fileItpt);

			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        Statement statement = connection.createStatement();

	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
 
			for(int count=0;count<iftpbulk.length;count++)
			{	
				filename = iftpbulk[count].Filenames;

				//Msg_Sent_Date_Time = iftpbulk[count].Msg_Sent_Date_Time;
				java.util.Date Msg_Sent_Date_Time = new Date(iftpbulk[count].MsgSentDateTime);
				String Msg_Sent_Date_TimeString = sdf.format(Msg_Sent_Date_Time);

				String ProcessedOK ="false";

		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        // Get System Date/Time
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();

		        String datetime = rset.getString(1);
		        //System.out.println(datetime);

		        String SQLstatement = new String();
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);

				// Get the Filename array size
				for(int j=0;j<filename.length;j++)
				{
					//System.out.println("FileName :"+filename[j]);
					fileOutput.println("FILENAME :"+filename[j]);

					//System.out.println("Message Sent Date/Time :"+Msg_Sent_Date_TimeString);
					fileOutput.println("FTP MESSAGE SENT DATE/TIME :"+Msg_Sent_Date_TimeString);

					fileOutput.println("DATE/TIME MESSAGE RECEIVED :"+datetime);

					pstmt = connection.prepareStatement("SELECT FILENAME "+
							"FROM ITPT_FTPDONE_TEMP_T WHERE FILENAME LIKE '"+filename[j]+"'");
			        rset = pstmt.executeQuery();

			        // Check if there is any entry for this filename.
			        // If the filename exist in the database, it means that this filename
			        // is being resend again.

			        if(!rset.next())
			        {
			        	// Writing into ITPT_FTP_TEMP_T table
			        	if(filename[j].length()!=0)
			        	{
				        	SQLstatement = "INSERT INTO ITPT_FTPDONE_TEMP_T VALUES('"+ datetime+"','"+
									filename[j]+"','"+Msg_Sent_Date_TimeString+
									"',0,'false','true')";
							statement.executeUpdate(SQLstatement);
							fileOutput.println("INSERT INTO ITPT_FTPDONE_TEMP_T "+filename[j]);
							//System.out.println("Writing "+filename[j]);
							//System.out.println("Writing "+filename[j]);
							//System.out.println("Updated");	
			        	}
			        	else
			        	{
			        		//System.out.println("Empty filename");
			        	}
			        }
				}

				// Write into ITPT_FTP_TEMP_T table
				//System.out.println("Writing into ITPT_FTPDONE_TEMP_T table");
				//System.out.println("Please wait... ");
				Thread.sleep(1000);
			
				// Call FTPfiles function to process each files at one time
				String fileReprocess[] = new String[filename.length];
				//String fileTobeReprocess = new String();
				int j=0;
				for(int i=0;i<filename.length;i++)
				{
					if(filename[i].length()!=0)
					{
						pstmt = connection.prepareStatement("SELECT FILENAME,PROCESSEDALREADY,PROCESSEDOK "+
							"FROM ITPT_FTPDONE_TEMP_T WHERE FILENAME LIKE '"+filename[i]+"'");

				        rset = pstmt.executeQuery();

						if(rset.next())
						{
							String processedAlready = rset.getString(2);
							String processedOK = rset.getString(3);

							if(processedAlready.equalsIgnoreCase("false") )
							{
								//System.out.println("File will be re-processed");
								fileOutput.println(filename[i]+" will be re-processed");
								SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
									"SET PROCESSEDOK='false', PROCESSEDALREADY='true' "+
									"WHERE FILENAME ='"+filename[i]+"'";

								statement.executeUpdate(SQLstatement);
								fileOutput.flush();
								fileReprocess[j]=filename[i];
								//fileOutput.println("fileTobeReprocess "+fileTobeReprocess);
								//fileOutput.println("fileReprocess["+j+"]"+fileReprocess[j]);
								//fileOutput.flush();
								j++;
								//ITPTftpFiles.ITPTftpFiles(filename[i],fileOutput);	
							}
							else
							{
								//System.out.println("File already been processed");
								fileOutput.println(filename[i]+" already been processed");
							}
						}
						else
						{
							//System.out.println("File not yet been processed");
							fileOutput.println(filename[i]+" not yet been processed");
							fileOutput.println(filename[i]+": Processing file starting");
							SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
									"SET PROCESSEDOK='false', PROCESSEDALREADY='true' "+
									"WHERE FILENAME ='"+filename[i]+"'";

							statement.executeUpdate(SQLstatement);
							fileReprocess[j]=filename[i];
							j++;
							//ITPTftpFiles.ITPTftpFiles(fileReprocess[i],fileOutput);	
						}
						// Time Interval between file process
						Thread.sleep(3000);	
					}
					else
					{
						//System.out.println("Empty filename");
						fileOutput.println(filename[i]+" Empty filename");
					}
					fileOutput.println();
				}

				for(int i=0;i<fileReprocess.length;i++)
				{
					fileOutput.println(fileReprocess[i]+" Processing");
					fileOutput.flush();
					if(fileReprocess[i]!=null && !fileReprocess[i].equalsIgnoreCase("null") && !fileReprocess[i].equalsIgnoreCase(""))
					{
						fileOutput.println("1 :"+fileReprocess[i]+" Processing");
						ITPTftpFiles.ITPTftpFiles(fileReprocess[i],fileOutput);
						fileOutput.println("2 :"+fileReprocess[i]+" Processing done");
					}
				}				

				/*	
				 *	Get those file which is not being sent upon retry or
				 * 	i-transport unable to find the file when there is
				 * 	ftp retry request.
				 * 	This part is executed after the file sent by i-transport 
				 *	has been finish processed. 
				 *	
				 *	IF the file is Successfully being
				 *	processed, the ProcessedOK field in ITPT_FTPDONE_TEMP_T
				 *	table is set to true and FTP_Fail flag is false.
				 *	
				 *	IF the file is NOT Successfully being processed, the ProcessedOK
				 *	field is false and the FTP_Fail is true.
				 *
				 *	IF the file is Successfully being processed after a number of
				 *	retry, the ProcessedOK field is true and FTP_Fail is false but
				 *	the ftpretry will not equal to 0;
				 *	
				 *	IF the file is NOT Successfully being processed for 3 times, 
				 *	the ProcessedOK is set to true and FTP_Fail is true and 
				 *	ftpretry = 4.
				 */

				pstmt = connection.prepareStatement("SELECT FILENAME FROM "+
					"ITPT_FTPDONE_TEMP_T WHERE PROCESSEDOK ='false' and PROCESSEDALREADY='false'");

			    rset = pstmt.executeQuery();

			    /*	
			     *	Insert into UMH_FTPRETRY_TEMP_T table for file resend request
			     */
			    while(rset.next())
			    {
			    	String filenameResent=rset.getString(1);
					SQLstatement= "INSERT INTO UMH_FTPRETRY_TEMP_T "+
							"VALUES('','"+filenameResent+
							"','false')";

					statement.executeUpdate(SQLstatement);

					SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
									"SET PROCESSEDOK='true', PROCESSEDALREADY='false' "+
									"WHERE FILENAME ='"+filenameResent+"'";
		
					statement.executeUpdate(SQLstatement);
			    }

				rset.close();
		        rset = null;
		        pstmt.close();  
			}
			
			// Close database connection
			fileOutput.println();
			fileOutput.close();
			statement.close();
			connection.close();
		}
		catch(Exception e)
		{
			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//FTPFilesExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println(ioe);
			}// end catch (IOException ioe)	
	    }// end catch (Exception e)	
	}
}