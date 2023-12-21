/*
 *
 *	Filename: ITPTftpFiles.java
 *
 */

import java.io.*;
import java.sql.*;
import java.text.*;
import java.util.*;

public class ITPTftpFiles
{
	/*
	 *	This function is to process the file and put the data into their
	 *	respective table.
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		10 Nov 2004
	 *	
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2009/02/25 09:33:42 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTftpFiles.java,v $
 	 *	@Revision History Revision 1.4  2009/02/25 09:33:42  thauhuang
 	 *	@Revision History athau20090225 : change in the processing logic of getting PB fault and clearance. if there is no PB fault log, it mean the PB fault have been clear/no fault.
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2009/02/02 06:48:24  thauhuang
 	 *	@Revision History athau20090202 :  CRF No : 013/10/2008 : Add processing TLS Push Button when processing SCMS files
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2006/02/09 08:29:51  thauhuang
 	 *	@Revision History athau20060209 : check the asset_code length is more than 20 characters
 	 *	@Revision History
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2005/06/07 03:47:26  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History The counting of the total outstanding, rectified and new DA will be performed whenever the DAPB has been processed.
 	 *	@Revision History The counting after the creation of workorder may be incorrect if creation of workorder started while the processing of DAPB files is still in progress. Then the counting will not included those have not been processed from the file.
 	 *	@Revision History SCMS file processing only check on STOPPED and STARTUP instead of SHUTDOWN and STARTUP. The STOPPED and STARTUP is due to CM.
 	 *	@Revision History
	 *	
	 */	
 	static int length;
	static char lineChar[];
	static int IntArray[];
	static Statement statement;
	
	public static void ITPTftpFiles(String filename,PrintWriter fileOutput)
	{
		Connection connection =null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		//System.out.println("Start Proccess File"+filename);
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
		}
		catch(IOException ioe)
		{
			//System.out.println("IO Exception :"+ioe);
		}		

		try
		{
			/*
			 *	Connect to Database
			 */
			String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

	        /*
	         *	Create a connection to the database
	         */
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			statement = connection.createStatement();

			/*
			 *	Extract out the first 4 characters and put into tempString
			 */
			String tempString = new String();
			String filedateString = new String();
			String fileyearString = new String();
			String filemonthString = new String();
			String filedayString = new String();

			/*	The filename format is EQTIYYYYMMDD.txt for EMAS Equipment List,
			 *							DAPBYYYYMMDD.txt for Batch Detector Alarm,
			 *							SCMSYYYYMMDD.txt for SCMS/VAX alarms
			 *	YYYY denotes Year. Eg. 2004
			 *	MM denotes Month in number format. Eg. 10 (October)
			 *	DD denotes day of month in number format. Eg. 20 (Day 20 of Month)
			 */
			//System.out.println(filename);
			int i=0;
			for(i=0;i<4;i++)
			{
				tempString = tempString.concat(new Character(filename.charAt(i)).toString());
			}

			/*
			 *	Get the Date of the file from the filename
			 */
			while(Character.isDigit(filename.charAt(i)))
			{
				filedateString = filedateString.concat(new Character(filename.charAt(i)).toString());
				i++;
			}

			/*
			 *	Get the Year from the filedateString
			 */
	       	i=0;
	       	while(i<4)
	       	{
	       		fileyearString = fileyearString.concat(new Character(filedateString.charAt(i)).toString());
	       		i++;
	       	}

	       	/*
	       	 *	Get the Month from the filedateString
	       	 */
	       	while(i<6)
	       	{
	       		filemonthString=filemonthString.concat(new Character(filedateString.charAt(i)).toString());
	       		i++;
	       	}

	       	/*
	       	 *	Get the Day from the filedateString
	       	 */
	       	while(i<8)
	       	{
	       		filedayString=filedayString.concat(new Character(filedateString.charAt(i)).toString());
	       		i++;
	       	}

	       	/*
	       	 *	Convert the Year, Month, Day from String format to Integer format
	       	 */
	       	int fileyearInt = Integer.parseInt(fileyearString);
	       	int filemonthInt = Integer.parseInt(filemonthString);
	       	int filedayInt = Integer.parseInt(filedayString);

	       	//System.out.println(tempString);
	       	//System.out.println("Date of file: "+filedateString);
	       	//System.out.println();
			
			fileOutput.println("Date of file: "+filedateString);
			fileOutput.flush();
			if( tempString.equals("DAPB"))
			{
				java.util.Date d1 = (new GregorianCalendar(fileyearInt,(filemonthInt-1),filedayInt)).getTime();
					
				DateFormat df1 = new SimpleDateFormat("EEEE");
				String dayofweekString = df1.format(d1);
				//System.out.println("The Day of Week is "+dayofweekString);
				fileOutput.println("The Day of Week is "+dayofweekString);
				fileOutput.flush();
				/* 
				 *	Holiday date will be read from either database or file.
				 *	The file processing day need not be on WeekDay.
				 *	Sometimes Saturday and Sunday also need to be processed
				 *	Thus, it will be made configurable.
				 */
				//String holiday1="20041008";
				PreparedStatement pstmt = connection.prepareStatement("Select m.HOLIDAYDATE from MAXIMO.HOLIDAY m where ORGID='LTA'");
		        ResultSet rset = pstmt.executeQuery();
		        //String hday = rset.getString(1);
		        
		        String SQLstatement = new String();
		        SQLstatement= "alter session set NLS_DATE_FORMAT = 'YYYYMMDD'";
	        	statement.executeUpdate(SQLstatement);

	        	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

	        	Properties pt = new Properties();
				InputStream configStream = new FileInputStream("umh.properties");

				pt.load(configStream);
				String Sat_Proc = pt.getProperty("PTY_SATURDAY");
				//System.out.println("PTY_SATURDAY :"+Sat_Proc);
				fileOutput.println("PTY_SATURDAY :"+Sat_Proc);

				String Sun_Proc = pt.getProperty("PTY_SUNDAY");
				//System.out.println("PTY_SUNDAY :"+Sun_Proc);
				fileOutput.println("PTY_SUNDAY :"+Sun_Proc);

				String Hol_Proc = pt.getProperty("PTY_HOLIDAY");
				//System.out.println("PTY_HOLIDAY :"+Hol_Proc);
				fileOutput.println("PTY_HOLIDAY :"+Hol_Proc);
				fileOutput.flush();
	        	boolean holiday = false;
	        	boolean saturday = false;
	        	boolean sunday = false;

	        	while(rset.next())
	        	{
		        	java.util.Date hdays = rset.getDate(1);
		        	String hdayd = sdf.format(hdays);
		        	//System.out.println(hdayd);

		        	if(hdayd.equals(filedateString))
		        	{
		        		if(Hol_Proc.equals("NO"))
		        		{
		        			//System.out.println("It is Holiday!! Need not to process!! Discarding file...");
			        		fileOutput.println("It is Holiday!! Need not to process!! Discarding file..." +filename);
			        		SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
									"SET ProcessedOK='true', PROCESSEDALREADY='true'"+
									"WHERE filename ='"+filename+"'";
							
							statement.executeUpdate(SQLstatement);
						}
						else
						{
							//System.out.println("NEED to process DAPB file on Holiday");
							fileOutput.println("NEED to process DAPB file on Holiday"+filename);
							ITPTftpDAPB(filename);
							//System.out.println("Finish Process DAPB file...");
							fileOutput.println("Finish Process DAPB file...");
						}
						holiday = true;
		        	}
			    }// end while(rset.next())	        		

				/*
				 *	If holiday == false, it mean need to processs the file on Holiday.
				 *	If Holiday falls on Saturday or Sunday and holiday == false,
				 *	it means need to process the file on Saturday or Sunday.
				 *
				 */
			    if(holiday==false)
			    {
				    if(dayofweekString.toUpperCase().equals("SATURDAY"))
				    {
			        	if(Sat_Proc.equals("NO"))
			        	{
			        		//System.out.println("It is SATURDAY");
			        		//System.out.println("NO need to process");
				        	fileOutput.println("It is SATURDAY. NO need to process "+filename);
				        	SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
									"SET ProcessedOK='true', PROCESSEDALREADY='true'"+
									"WHERE filename ='"+filename+"'";

							statement.executeUpdate(SQLstatement);

							saturday= true;	
			        	}
			        	else
			        	{
			        		//System.out.println("SATURDAY NEED to process DAPB file");
			        		fileOutput.println("SATURDAY NEED to process DAPB file"+filename);
			        		fileOutput.flush();
			        		ITPTftpDAPB(filename);
			        		//System.out.println("Finish Process DAPB file...");
			        		fileOutput.println("Finish Process DAPB file..."+filename);
			        		fileOutput.flush();
			        	}	
			        }
			        else if(dayofweekString.toUpperCase().equals("SUNDAY"))
			        {
						if(Sun_Proc.equals("NO")){
							//System.out.println("It is SUNDAY");
							//System.out.println("NO need to process");
				        	fileOutput.println("It is SUNDAY. NO need to process "+filename);
				        	fileOutput.flush();
				        	SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
									"SET ProcessedOK='true', PROCESSEDALREADY='true'"+
									"WHERE filename ='"+filename+"'";

							statement.executeUpdate(SQLstatement);
							
							sunday=true;					
						}
						else
						{
							//System.out.println("SUNDAY NEED to process DAPB file");
							fileOutput.println("SUNDAY NEED to process DAPB file "+filename);
							fileOutput.flush();
							ITPTftpDAPB(filename);
							//System.out.println("Finish Process DAPB file...");
							fileOutput.println("Finish Process DAPB file... "+filename);
							fileOutput.flush();
						}
			        }// end of else if(dayofweekString.toUpperCase().equals("SUNDAY"))
			        
			        else
			        {
			        	//System.out.println("Processing DAPB file.....");
			        	fileOutput.println("WEEKDAY NEED to process DAPB file"+filename);
			        	fileOutput.flush();
			        	ITPTftpDAPB(filename);
			        	//System.out.println("Finish Process DAPB file...");
			        	fileOutput.println("Finish Process DAPB file..."+filename);
			        	fileOutput.flush();
			        }
			    }// end of if(holiday==false)

		        /*
				else if(holiday1.equals(filedateString)){
		       		System.out.println("It is Holiday!! Need not to process!! Discarding file...");
		       		String SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
							"SET ProcessedOK='true'"+
							"WHERE filename ='"+filename+"'";
					
					statement.executeUpdate(SQLstatement);
		       	}
		       	*/
	        }

			/*
			 *	This is to process SCMS file
			 *
			 */
			else if(tempString.equals("SCMS"))
			{
				java.util.Date d1 = (new GregorianCalendar(fileyearInt,(filemonthInt-1),filedayInt)).getTime();

				DateFormat df1 = new SimpleDateFormat("EEEE");
				String dayofweekString = df1.format(d1);
				//System.out.println("The Day of Week is "+dayofweekString);

				/* 
				 *	Holiday date will be read from either database or file.
				 *	The file processing day need not be on WeekDay.
				 *	Sometimes Saturday and Sunday also need to be processed
				 *	Thus, it will be made configurable.
				 */
				//String holiday1="20041008";
				PreparedStatement pstmt = connection.prepareStatement("Select m.HOLIDAYDATE from MAXIMO.HOLIDAY m where ORGID='LTA'");
		        ResultSet rset = pstmt.executeQuery();
		        //String hday = rset.getString(1);

		        String SQLstatement = new String();
		        SQLstatement= "alter session set NLS_DATE_FORMAT = 'YYYYMMDD'";
	        	statement.executeUpdate(SQLstatement);

	        	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

	        	Properties pt = new Properties();
				InputStream configStream = new FileInputStream("umh.properties");
	
				pt.load(configStream);
				String Sat_Proc = pt.getProperty("PTY_SATURDAY");
				//System.out.println("PTY_SATURDAY :"+Sat_Proc);
				fileOutput.println("PTY_SATURDAY :"+Sat_Proc);

				String Sun_Proc = pt.getProperty("PTY_SUNDAY");
				//System.out.println("PTY_SUNDAY :"+Sun_Proc);
				fileOutput.println("PTY_SUNDAY :"+Sun_Proc);
				
				String Hol_Proc = pt.getProperty("PTY_HOLIDAY");
				//System.out.println("PTY_HOLIDAY :"+Hol_Proc);
				fileOutput.println("PTY_HOLIDAY :"+Hol_Proc);

	        	boolean holiday = false;
	        	boolean saturday = false;
	        	boolean sunday = false;

	        	while(rset.next())
	        	{
		        	java.util.Date hdays = rset.getDate(1);
		        	String hdayd = sdf.format(hdays);
		        	//System.out.println(hdayd);
		        	
		        	if(hdayd.equals(filedateString))
		        	{
		        		if(Hol_Proc.equals("NO"))
		        		{
		        			//System.out.println("It is Holiday!! Need not to process!! Discarding file...");
			        		fileOutput.println("It is Holiday!! Need not to process!! Discarding file...");
			        		fileOutput.flush();
			        		SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
									"SET PROCESSEDOK='true', PROCESSEDALREADY='true'"+
									"WHERE filename ='"+filename+"'";
							
							statement.executeUpdate(SQLstatement);
						}
						else
						{
							//System.out.println("NEED to process SCMS file on Holiday");
							fileOutput.println("NEED to process SCMS file on Holiday"+filename);
							fileOutput.flush();
							ITPTftpSCMS(filename);
							//System.out.println("Finish Process SCMS file...");
							fileOutput.println("Finish Process SCMS file... "+filename);
							fileOutput.flush();
						}
						holiday = true;
		        	}
			    }// end while(rset.next())	        		
	        	
				/*
				 *	If holiday == false, it mean need to processs the file on Holiday.
				 *	If Holiday falls on Saturday or Sunday and holiday == false,
				 *	it means need to process the file on Saturday or Sunday.
				 *
				 */
			    if(holiday==false)
			    {
				    if(dayofweekString.toUpperCase().equals("SATURDAY"))
				    {
			        	if(Sat_Proc.equals("NO"))
			        	{
			        		//System.out.println("It is SATURDAY");
			        		//System.out.println("NO need to process");
				        	fileOutput.println("It is SATURDAY. NO need to process :"+filename);
				        	SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
									"SET ProcessedOK='true', PROCESSEDALREADY='true'"+
									"WHERE filename ='"+filename+"'";

							statement.executeUpdate(SQLstatement);

							saturday= true;	
			        	}
			        	else
			        	{
			        		//System.out.println("SATURDAY NEED to process SCMS file");
			        		fileOutput.println("SATURDAY NEED to process SCMS file "+filename);
			        		ITPTftpSCMS(filename);
			        		//System.out.println("Finish Process SCMS file...");
			        		fileOutput.println("Finish Process SCMS file... "+filename);
			        	}
			        }
			        else if(dayofweekString.toUpperCase().equals("SUNDAY"))
			        {
						if(Sun_Proc.equals("NO"))
						{
							//System.out.println("It is SUNDAY");
							//System.out.println("NO need to process");
				        	fileOutput.println("It is SUNDAY. NO need to process :"+filename);
				        	SQLstatement= "Update ITPT_FTPDONE_TEMP_T "+
									"SET ProcessedOK='true', PROCESSEDALREADY='true'"+
									"WHERE filename ='"+filename+"'";

							statement.executeUpdate(SQLstatement);

							sunday=true;					
						}
						else
						{
							//System.out.println("SUNDAY NEED to process SCMS file");
							fileOutput.println("SUNDAY NEED to process SCMS file "+filename);
							ITPTftpSCMS(filename);
							//System.out.println("Finish Process SCMS file...");
							fileOutput.println("Finish Process SCMS file... "+filename);
						}
	
			        }// end of else if(dayofweekString.toUpperCase().equals("SUNDAY"))
			        
			        else
			        {
			        	//System.out.println("Processing SCMS file.....");
			        	fileOutput.println("SATURDAY NEED to process SCMS file "+filename);
			        	ITPTftpSCMS(filename);
			        	//System.out.println("Finish Process SCMS file...");
			        	fileOutput.println("Finish Process SCMS file... "+filename);
			        }
	
			    }// end of if(holiday==false)
			    
			    ITPTftpPB(filename,d1);
			}

			/*
			 *	This is to process EQTI file
			 *
			 */
			else if(tempString.equals("EQTI"))
			{
				/*
				 *	Call FTP_EQTI function
				 *	EMAS Equipment list will be updated regardless of holiday
				 *	It will be updated anytime.
				 */
				fileOutput.println("Start Process EQTI file... "+filename);
				ITPTftpEQTI(filename);
				fileOutput.println("Finish Process EQTI file... "+filename);
				//System.out.println("Finish Process EQTI file...");
			}
			else
			{
				//System.out.println("Unknown fileType");
			 	/*
			 	 *	Writing error into ITPT_FTP_TEMP_T table in remark
			 	 */
			 	SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file3 = new FileWriter(".//ERRORLOG//FTPFilesExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput1 = new PrintWriter(file3);
				fileOutput1.println("Unknown File Type :"+filename);
				fileOutput1.println();
				fileOutput1.close();			 	 
			}	
		}
		catch (Exception e) 
		{
			try
			{
				String SQLstatement = new String();
		        SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
									"SET PROCESSEDOK='false', PROCESSEDALREADY='false' "+
									"WHERE FILENAME ='"+filename+"'";

	        	Statement stmt = connection.createStatement();
	        	stmt.executeUpdate(SQLstatement);

				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file3 = new FileWriter(".//ERRORLOG//FTPFilesExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput1 = new PrintWriter(file3);

				System.out.println(e);

				fileOutput1.println("Exception Error :"+e);
				fileOutput1.println();
				fileOutput1.close();				
			}
			catch(IOException ioe)
			{
				System.out.println(ioe);
			}// end catch (IOException ioe)	
			catch(SQLException sqle)
			{
				System.out.println(sqle);
			}
		}
	}

	/*
	 *	This function is to read and parse the batch Detector Alarm and
	 *	Push Button from Event Log (DAPB) file.
	 *	The Detector Alarm which the work order will be created will be
	 *	stored in the ITPT_FTP_DA_TEMP_T table.
	 *	The Push Button which the work order will be created will be 
	 *	stored in the ITPT_FTP_PB_TEMP_T table.
	 */
	public static void ITPTftpDAPB(String filename) throws Exception
	{	
		Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		
 		String todayEvDate = new String();
 		String todayDate = new String();
 		String firstChar = new String();
 		String secondChar = new String();
		String dirLog = new String();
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

 		firstChar= pt.getProperty("PTY_FIRSTLINECHAR");
 		secondChar= pt.getProperty("PTY_SECONDLINECHAR");
 		dirLog = pt.getProperty("PTY_DIR_LOG");

 		configStream.close();

		String foldername = ".//ITPT_FTP_LOG/";
		String folderfilename = filename;
		folderfilename = foldername.concat(filename);

		/*
		 *	Load the JDBC driver
		 */
        String driverName = "oracle.jdbc.driver.OracleDriver";
        Class.forName(driverName);

        /*
         *	Create a connection to the database
         */
        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
        statement = connection.createStatement();
        String SQLstatement = new String();
        PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'YYYY-MM-DD HH:MI:SS AM') from dual");
        ResultSet rset = pstmt.executeQuery();
        //rset.next();

		//String folderfilename = "C://TestProgram/DAPB20041015.TXT";

        /*
		 *	Open the file
		 */
		FileReader file = new FileReader(folderfilename);
		BufferedReader fileInput = new BufferedReader(file);
		String text = "init";

		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
		java.util.Date now = new java.util.Date();
		String dailylogDate=simpledateformat.format(now);
		FileWriter file2 = new FileWriter(dirLog+"EventLogOutput"+dailylogDate+".txt");
		PrintWriter fileOutput = new PrintWriter(file2);
		// Start process file

		fileOutput.println(new java.util.Date()+": Part 1 :Get all rows with PL");
		while( (text = fileInput.readLine())!= null)
		{		
			length = text.length();
			//lineChar=text.toCharArray();
			String DA = new String();
			String lineDate=new String();

			String lineTime = new String();
			String lineRegion = new String();
			String lineIntersectionNo = new String();
			String lineOtherInfo = new String();

			// Get the Date
			int tokenNo = 1;	
			StringTokenizer stspace = new StringTokenizer(text);
			while(stspace.hasMoreTokens())
			{
				if(tokenNo==1)
				{
					lineDate = stspace.nextToken();
					todayEvDate = lineDate;
					tokenNo = 2;	
				}
				else if(tokenNo==2)
				{
					lineTime = stspace.nextToken();
					tokenNo=3;
				}
				else if(tokenNo==3)
				{
					lineRegion= stspace.nextToken();
					tokenNo=4;
				}
				else if(tokenNo==4)
				{
					lineIntersectionNo=stspace.nextToken();
					// Initialize to zero as this variable will be use
					// at below for parsing the DA.
					// This is to ensure the tokenNo is not mix up with
					// the below code for parsing DA.
					tokenNo=0;
					
				}
				else
				{
					lineOtherInfo = lineOtherInfo.concat(stspace.nextToken());
				}
			}

			StringTokenizer st1 = new StringTokenizer(lineRegion,"C");
    	 	String lineRegionNo = new String();

    	 	while(st1.hasMoreTokens())
    	 	{
    	 		lineRegionNo = lineRegionNo.concat(st1.nextToken());
    	 	}

    	 	//System.out.println("lineOtherInfo "+lineOtherInfo)	;
			if(lineOtherInfo!=null && !lineOtherInfo.equalsIgnoreCase("") &&
				new Character(lineOtherInfo.charAt(0)).toString().equalsIgnoreCase(firstChar) && 
				new Character(lineOtherInfo.charAt(1)).toString().equalsIgnoreCase(secondChar))
			{
				SQLstatement = "INSERT INTO ITPT_FTP_DAPBALLPL_TEMP_T VALUES('"+ lineDate+"','"+
									lineTime+"','"+lineRegionNo+"','"+lineIntersectionNo+"','"+
									lineOtherInfo+"')";

				statement.executeUpdate(SQLstatement);

				//System.out.println(lineOtherInfo);
			}
			todayDate = todayEvDate;
		}

		/*
		 *
		 *	Part 1.1 To check RC is exist in today Event Log
		 *
		 */
		fileOutput.println(new java.util.Date()+": Check ALL RC is exist in today Event Log");
		fileOutput.flush();
		pstmt = connection.prepareStatement("SELECT LOCATION "+
					"FROM MAXIMO.LOCATIONS "+
					"WHERE LOC_TYP ='REGION'");
		rset = pstmt.executeQuery();

		String  RCString = new String ();
		while(rset.next())
		{
			String region = rset.getString(1);
			StringTokenizer st1 = new StringTokenizer(region,"C");
    	 	String regionNo = new String();

    	 	while(st1.hasMoreTokens())
    	 	{
    	 		regionNo = regionNo.concat(st1.nextToken());
    	 	}

			RCString = RCString.concat(regionNo).concat(",");
		}
		//System.out.println("RCString "+RCString);
		StringTokenizer stDA = new StringTokenizer(RCString,",");
			
		int countDA = stDA.countTokens();

		String RCArray[] = new String[countDA];
		
		//String RCArray[] ={"RC1","RC2","RC3","RC4","RC5",
			//"RC6","RC7","RC8","RC9","RC10","RC11","RC12","RC13","RC14",
			//"RC15","RC16","RC17"};
		int count1 =0;
		while(stDA.hasMoreTokens()){
			String detectorAlarm = stDA.nextToken();
			RCArray[count1]=detectorAlarm;
			//System.out.println(RCArray[count1]);
			count1++;
		}			

		//for(int i= 0;i<RCArray.length;i++){
		//	RCString = RCString.concat(RCArray[i]).concat(",");
		//}
		//System.out.println(RCString);

		pstmt =connection.prepareStatement("SELECT DISTINCT(DAPBREGION) "+
						"FROM ITPT_FTP_DAPBALLPL_TEMP_T WHERE DAPBDATE ='"+todayDate+"' ORDER BY DAPBREGION");

		rset = pstmt.executeQuery();
		//System.out.println("SELECT DISTINCT(DAPBREGION) "+
		//"FROM ITPT_FTP_DAPBALLPL_TEMP_T WHERE DAPBDATE ='"+todayDate+"' ORDER BY DAPBREGION");

		String dARegionString = new String();
		while(rset.next())
		{
			String dARegion = rset.getString(1);
			//System.out.println(dARegion);
			//System.out.println(RCString.indexOf(dARegion)<0);
			if(RCString.indexOf(dARegion)<0)
			{
				//System.out.println(dARegion+" not found in RCString");
				fileOutput.println("New RC Found "+dARegion);
				fileOutput.println();
				//SQLstatement ="DELETE FROM ITPT_FTP_DAPBALLPL_TEMP_T "+
				//"WHERE DAPBREGION='"+dARegion+"'";
				//statement.executeUpdate(SQLstatement);
				//System.out.println(SQLstatement);
			}
			else
			{
				dARegionString = dARegionString.concat(dARegion).concat(",");	
			}
		}

		//System.out.println(dARegionString);

		//System.out.println(RCArray.length);
		for(int i=0;i<RCArray.length;i++)
		{
			//System.out.println(dARegionString.indexOf( RCArray[i] ) <0);
			//System.out.println( RCArray[i] );
			if(dARegionString.indexOf( RCArray[i] ) <0)
			{
				//System.out.println(RCArray[i]+" not found in DARegionString");
				fileOutput.println(new java.util.Date()+": "+RCArray[i]+" not found in DARegionString");
				pstmt =connection.prepareStatement("SELECT * "+				    
						"FROM ITPT_FTP_DAPBALLPL_TEMP_T "+
						"WHERE DAPBDATE =(SELECT MAX(to_date(DAPBDATE,'dd-mon-yyyy')) "+
										"FROM ITPT_FTP_DAPBALLPL_TEMP_T "+
										"WHERE DAPBREGION='"+RCArray[i]+"') "+
						"AND DAPBREGION ='"+RCArray[i]+"'");

				rset = pstmt.executeQuery();
				while(rset.next())
				{
					String dATime=rset.getString(2);
					String dARegion=rset.getString(3);
					String dAInterNo=rset.getString(4);
					String otherInfo=rset.getString(5);

					SQLstatement ="INSERT INTO ITPT_FTP_DAPBALLPL_TEMP_T VALUES('"+todayDate+"','"+dATime+"','"+dARegion+"','"+
							         dAInterNo+"','"+otherInfo+"')";
					statement.executeUpdate(SQLstatement);
					//System.out.println(SQLstatement);
				}
			}
			//System.out.println(i+" "+RCArray[i]);
		}

		rset.close();
		pstmt.close();

		/*
		 *
		 *	Part 2
		 *
		 */
		//System.out.println(todayDate);
		fileOutput.println(new java.util.Date()+ "Part 2: Get the max time for each intersection no");
		fileOutput.flush();
		pstmt = connection.prepareStatement("SELECT DAPBINTERSECNO, max(DAPBTIME) "+
			"FROM ITPT_FTP_DAPBALLPL_TEMP_T "+
			"WHERE DAPBDATE='"+todayDate+"' "+
			"GROUP BY DAPBINTERSECNO");
		rset = pstmt.executeQuery();
		//System.out.println("Part 2");
		while(rset.next())
		{
			PreparedStatement pstmt1 = connection.prepareStatement("SELECT * "+
				 "FROM ITPT_FTP_DAPBALLPL_TEMP_T "+
				 "WHERE DAPBINTERSECNO='"+rset.getString(1)+
				 "' AND DAPBTIME='"+rset.getString(2)+
				 "' AND DAPBDATE='"+todayDate+"'");
			ResultSet rset1 = pstmt1.executeQuery();

			//System.out.println("SELECT * "+
			//"FROM ITPT_FTP_DAPBALLPL_TEMP_T "+
			//"WHERE DAPBINTERSECNO='"+rset.getString(1)+
			//"' AND DAPBTIME='"+rset.getString(2)+
			//"' AND DAPBDATE='"+todayDate+"'");

			if(rset1.next())
			{
				SQLstatement = "INSERT INTO ITPT_FTP_DAPBMAXTIME_TEMP_T VALUES('"+
					rset1.getString(1)+"','"+rset1.getString(2)+
					"','"+rset1.getString(3)+"','"+rset1.getString(4)+"','"+
					rset1.getString(5)+"')";

				statement.executeUpdate(SQLstatement);
				//System.out.println(SQLstatement);
			}	

			rset1.close();
			rset1=null;
			pstmt1.close();
		}
	
		/*
		 *
		 *	Part 3
		 *
		 */
		//System.out.println("Part 3");
		fileOutput.println(new java.util.Date()+ "Part 3: Extracting all DA and PB");
		fileOutput.flush();
		pstmt = connection.prepareStatement("SELECT * "+
				"FROM ITPT_FTP_DAPBMAXTIME_TEMP_T "+
				"WHERE DAPBDATE='"+todayDate+"' ");
		rset = pstmt.executeQuery();
		
		while(rset.next())
		{
			String lineDate = new String();
			String lineTime = new String();
			String lineRegion = new String();
			String lineIntersectionNo = new String();
			String lineOtherInfo = new String();

			lineDate=rset.getString(1);
			lineTime=rset.getString(2);
			lineRegion=rset.getString(3);
			lineIntersectionNo =rset.getString(4);
			lineOtherInfo = rset.getString(5);

			/*
			 *	Extract DA
			 */
			extractDA(lineDate,lineTime,lineRegion,lineIntersectionNo,lineOtherInfo);

			/*
			 *	Extract PB
			 */
			//extractPB(lineDate,lineTime,lineRegion,lineIntersectionNo,lineOtherInfo);
		}

		/*
		 *
		 *	Part 4.1.1 - To get the Today DA by comparing with previous day
		 *
		 */
		fileOutput.println(new java.util.Date()+ "Part 4.1.1: To get the Today DA by comparing with previous day");
		fileOutput.flush();
		//System.out.println("Part 4.1.1 - To get the Today DA by comparing with previous day");
		pstmt = connection.prepareStatement("SELECT * FROM ITPT_FTP_DATODAY_TEMP_T");
		rset = pstmt.executeQuery();
		
		Connection conn =DriverManager.getConnection(url, DBusername, decDbPassword);
        Statement stmt = conn.createStatement();
        conn.setAutoCommit(false);
		int count=1;
		while(rset.next())
		{
			PreparedStatement pstmt1=conn.prepareStatement("SELECT * "+
					"FROM ITPT_FTP_DAPREV_TEMP_T "+
					"WHERE DAINTERSECNO ='"+rset.getString(4)+"' "+
					"AND DETECTORALARM='"+rset.getString(5)+"'");
	
			ResultSet rset1=pstmt1.executeQuery();

			if(!rset1.next())
			{
				/*
				 *	Check for the region exist in MAXIMO
				 */
				PreparedStatement pstmt5 = connection.prepareStatement("SELECT "+
						"LOCATION FROM "+
						"MAXIMO.LOCATIONS "+
						"WHERE LOCATION ='"+rset.getString(3)+"' "+
						"AND LOC_TYP ='REGION' " +
						"AND SITEID='TLS'");
				ResultSet rset5 = pstmt5.executeQuery();

				if(!rset5.next())
				{
					SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
							rset.getString(1)+"','"+rset.getString(2)+
							"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
							rset.getString(5)+"','newRg','Y','')";

					stmt.executeUpdate(SQLstatement);	
				}
				else
				{
					/*
					 *	Check for the location exist in MAXIMO
					 */
					PreparedStatement pstmt4 = connection.prepareStatement("SELECT "+
							"LOCATION,DISABLED,HAS_DL FROM "+
							"MAXIMO.LOCATIONS "+
							"WHERE INTERSEC_NUM ='"+rset.getString(4)+"' AND SITEID='TLS'");
					ResultSet rset4 = pstmt4.executeQuery();

					if(rset4.next())
					{
						String TSID = rset4.getString(1);
						String loc_disabled=rset4.getString(2);
						String loc_has_dl=rset4.getString(3);

//						System.out.println(rset.getString(4));
//						System.out.println(TSID);
//						System.out.println(loc_disabled);
//						System.out.println(loc_has_dl);

						if(loc_disabled.equalsIgnoreCase("Y"))
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
								rset.getString(1)+"','"+rset.getString(2)+
								"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
								rset.getString(5)+"','locDis','Y','')";

							stmt.executeUpdate(SQLstatement);
						}
						if(loc_has_dl.equalsIgnoreCase("N"))
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
								rset.getString(1)+"','"+rset.getString(2)+
								"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
								rset.getString(5)+"','noDL','Y','')";

							stmt.executeUpdate(SQLstatement);	
						}
						if(loc_disabled.equalsIgnoreCase("N") && loc_has_dl.equalsIgnoreCase("Y"))
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
								rset.getString(1)+"','"+rset.getString(2)+
								"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
								rset.getString(5)+"','false','Y','')";
							//System.out.println(SQLstatement);
							stmt.executeUpdate(SQLstatement);	 	
						}
							
					}
					else
					{
						SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
							rset.getString(1)+"','"+rset.getString(2)+
							"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
							rset.getString(5)+"','noLoc','Y','')";

						stmt.executeUpdate(SQLstatement);
					}

					rset4.close();
					pstmt4.close();
					//Thread.sleep(1000);	
					
				} // end if else checking for new region
				rset5.close();
				pstmt5.close();
			}
			else
			{
				/*
				 *	Check for the region exist in MAXIMO
				 */
				PreparedStatement pstmt5 = connection.prepareStatement("SELECT "+
						"LOCATION FROM "+
						"MAXIMO.LOCATIONS "+
						"WHERE LOCATION ='"+rset.getString(3)+"' "+
						"AND LOC_TYP ='REGION' " +
						"AND SITEID='TLS'");
				ResultSet rset5 = pstmt5.executeQuery();

				if(!rset5.next())
				{
					SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
							rset.getString(1)+"','"+rset.getString(2)+
							"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
							rset.getString(5)+"','newRg','N','')";

					stmt.executeUpdate(SQLstatement);	
				}
				else
				{
					/*
					 *	Check for the location exist in MAXIMO
					 */
					PreparedStatement pstmt4 = connection.prepareStatement("SELECT "+
							"LOCATION,DISABLED,HAS_DL FROM "+
							"MAXIMO.LOCATIONS "+
							"WHERE INTERSEC_NUM ='"+rset.getString(4)+"' AND SITEID='TLS'");
					ResultSet rset4 = pstmt4.executeQuery();					

					if(rset4.next())
					{
						String TSID = rset4.getString(1);
						String loc_disabled=rset4.getString(2);
						String loc_has_dl=rset4.getString(3);
						
						if(loc_disabled.equalsIgnoreCase("Y"))
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
								rset.getString(1)+"','"+rset.getString(2)+
								"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
								rset.getString(5)+"','locDis','N','')";

							stmt.executeUpdate(SQLstatement);	
						}
						if(loc_has_dl.equalsIgnoreCase("N"))
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
								rset.getString(1)+"','"+rset.getString(2)+
								"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
								rset.getString(5)+"','noDL','N','')";

							stmt.executeUpdate(SQLstatement);
						}
						if(loc_disabled.equalsIgnoreCase("N") && loc_has_dl.equalsIgnoreCase("Y"))
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
								rset.getString(1)+"','"+rset.getString(2)+
								"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
								rset.getString(5)+"','true','N','')";
							//System.out.println(SQLstatement);
							stmt.executeUpdate(SQLstatement);
						}
					}
					else
					{
						SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
							rset.getString(1)+"','"+rset.getString(2)+
							"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
							rset.getString(5)+"','noLoc','N','')";
					
						stmt.executeUpdate(SQLstatement);
					}
					
					rset4.close();
					pstmt4.close();
					//Thread.sleep(1000);	
				}
				rset5.close();
				pstmt5.close();
				
				
			}
			//System.out.println(count);
			count++;
			rset1.close();
			rset1=null;
			pstmt1.close();
		}
		conn.commit();
		stmt.close();
		conn.close();

		/*
		 *
		 *	Part 4.1.2 - To get the Today Rectify DA by comparing with today and
		 *					previous day
		 *
		 */
		fileOutput.println(new java.util.Date()+ "Part 4.1.2: To get the Today Rectified DA");
		fileOutput.flush();
		//System.out.println("Part 4.1.2 - To get the Today Rectify DA by comparing with today and");
		pstmt = connection.prepareStatement("SELECT * "+
				"FROM ITPT_FTP_DAPREV_TEMP_T");
		rset = pstmt.executeQuery();

		count=1;
		while(rset.next())
		{
			PreparedStatement pstmt1=connection.prepareStatement("SELECT * "+
					"FROM ITPT_FTP_DATODAY_TEMP_T "+
					"WHERE DAINTERSECNO ='"+rset.getString(4)+"' "+
					"AND DETECTORALARM='"+rset.getString(5)+"'");
					
			ResultSet rset1=pstmt1.executeQuery();

			if(!rset1.next())
			{
//					SQLstatement = "INSERT INTO ITPT_FTP_DARECTIFY_TEMP_T VALUES('"+
//						todayDate+"','"+rset.getString(2)+
//						"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
//						rset.getString(5)+"','false')";
				
				SQLstatement = "INSERT INTO ITPT_FTP_DACREATE_TEMP_T VALUES('"+
					todayDate+"','"+rset.getString(2)+
					"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
					rset.getString(5)+"','true','R','')";
					
				statement.executeUpdate(SQLstatement);
				
			}
			//System.out.println(count);
			count++;
			rset1.close();
			rset1=null;
			pstmt1.close();
		}
		
		/*
		 *	Part 5.1 : Count today new detector fault
		 */
		fileOutput.println(new java.util.Date()+ "Part 5.1: Count today new detector fault");
		fileOutput.flush();
//			System.out.println("Part 5.1");
//			pstmt = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
//							"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE ='"+todayDate+"' "+
//							"AND NEWFAULT='Y' "+
//							"GROUP BY DAREGION");
//			rset = pstmt.executeQuery();
		
		PreparedStatement pstmt6 = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
						"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE ='"+todayDate+"' "+
						"AND NEWFAULT='Y' "+
						"AND PROCESSEDOK NOT IN ('noLoc','noDL','locDis','newRg') "+
						"GROUP BY DAREGION");
		ResultSet rset6 = pstmt6.executeQuery();

		while(rset6.next())
		{
			SQLstatement = "INSERT INTO NEW_DETECT_FAULT(DADATE,DATOTAL,DAREGION) VALUES(to_date('"+
					todayDate+"','DD-MON-YYYY'),'"+rset6.getString(1)+
					"','"+rset6.getString(2)+"')";
			//System.out.println(SQLstatement);
			statement.executeUpdate(SQLstatement);

		}
		rset6.close();
		pstmt6.close();
					
		/*
		 *	Part 5.2 : Count rectified detector fault
		 */
		fileOutput.println(new java.util.Date()+ "Part 5.2: Count today rectified detector fault");
		fileOutput.flush();
//			System.out.println("Part 5.2");
//			pstmt = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
//							"FROM ITPT_FTP_DARECTIFY_TEMP_T WHERE DADATE ='"+todayDate+"' "+
//							"GROUP BY DAREGION");
//			rset = pstmt.executeQuery();

		pstmt6 = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
						"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE ='"+todayDate+"' "+
						"AND NEWFAULT='R' "+
						"AND PROCESSEDOK NOT IN ('noLoc','noDL','locDis','newRg') "+
						"GROUP BY DAREGION");
		rset6 = pstmt6.executeQuery();
		while(rset6.next())
		{
			SQLstatement = "INSERT INTO RECTIFY_DETECT_FAULT(DADATE,DATOTAL,DAREGION) VALUES(to_date('"+
					todayDate+"','DD-MON-YYYY'),'"+rset6.getString(1)+
					"','"+rset6.getString(2)+"')";
			
			//System.out.println(SQLstatement);
			statement.executeUpdate(SQLstatement);
		}

		rset6.close();
		pstmt6.close();

		/*
		 *	Part 5.3 : Count total detector fault found today
		 */
		fileOutput.println(new java.util.Date()+ "Part 5.3: Count total detector fault found today");
		fileOutput.flush();
		//System.out.println("Part 5.3");
		//pstmt = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
		//          "FROM ITPT_FTP_DATODAY_TEMP_T WHERE DADATE='"+todayDate+"' "+
		//           "GROUP BY DAREGION");
		//rset = pstmt.executeQuery();
		
		pstmt6 = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
						"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE='"+todayDate+"' "+
						"AND NEWFAULT IN ('Y','N') "+
						"AND PROCESSEDOK NOT IN ('noLoc','noDL','locDis','newRg') "+
						"GROUP BY DAREGION");
		rset6 = pstmt6.executeQuery();
		
		while(rset6.next())
		{
			SQLstatement = "INSERT INTO OUTSTANDING_DETECT_FAULT(DADATE,DATOTAL,DAREGION) VALUES(to_date('"+
					todayDate+"','DD-MON-YYYY'),'"+rset6.getString(1)+
					"','"+rset6.getString(2)+"')";

			//System.out.println(SQLstatement);
			statement.executeUpdate(SQLstatement);
		}
		
		rset6.close();
		pstmt6.close();

		/*
		 *	Part 6 : Move all the today DA table to previous day table
		 */
		fileOutput.println(new java.util.Date()+ "Part 6: Move all the today DA table to previous day table");
		fileOutput.flush();
		//System.out.println("Part 6.0 Move Today to Prev");
		SQLstatement = "DELETE FROM ITPT_FTP_DAPREV_TEMP_T";
		statement.executeUpdate(SQLstatement);

		pstmt = connection.prepareStatement("SELECT * "+
				"FROM ITPT_FTP_DATODAY_TEMP_T");
		rset = pstmt.executeQuery();
			
		while(rset.next())
		{	
			SQLstatement = "INSERT INTO ITPT_FTP_DAPREV_TEMP_T VALUES('"+
					rset.getString(1)+"','"+rset.getString(2)+
					"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
					rset.getString(5)+"')";

				statement.executeUpdate(SQLstatement);
		}

		SQLstatement = "DELETE FROM ITPT_FTP_DATODAY_TEMP_T";
		statement.executeUpdate(SQLstatement);

		/*
		 *
		 *	Part 7 - To get the Today PB by comparing with previous day
		 *
		 */
//			System.out.println("Part 7.0 get TOday PB");
//			fileOutput.println(new java.util.Date()+ "Part 7: To get the Today PB by comparing with previous day");
//			fileOutput.flush();
//			pstmt = connection.prepareStatement("select * "+
//					"from ITPT_FTP_PBTODAY_TEMP_T");
//			rset = pstmt.executeQuery();
//			Connection connPB =DriverManager.getConnection(url, DBusername, decDbPassword);
//	        Statement stmtPB = connPB.createStatement();
//	        connPB.setAutoCommit(false);
//			count=1;
//			while(rset.next()){
//				
//				PreparedStatement pstmt1=connection.prepareStatement("select * "+
//						"from ITPT_FTP_PBPREV_TEMP_T "+
//						"where PBINTERSECNO ='"+rset.getString(4)+"' "+
//						"AND PUSHBUTTON='"+rset.getString(5)+"'");
//						
//				ResultSet rset1=pstmt1.executeQuery();
//
//				if(!rset1.next()){
//
//					SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T VALUES('"+
//						rset.getString(1)+"','"+rset.getString(2)+
//						"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
//						rset.getString(5)+"','false','')";
//				
//					stmtPB.executeUpdate(SQLstatement);
//					
//				}
//				//System.out.println(count);
//				count++;
//				rset1.close();
//				rset1=null;
//				pstmt1.close();
//			}
//			stmtPB.close();
//			connPB.close();

//			SQLstatement = "DELETE FROM ITPT_FTP_PBPREV_TEMP_T";
//			statement.executeUpdate(SQLstatement);
//			
//			rset= pstmt.executeQuery();
//			
//			while(rset.next()){
//				
//				SQLstatement = "INSERT INTO ITPT_FTP_PBPREV_TEMP_T VALUES('"+
//						rset.getString(1)+"','"+rset.getString(2)+
//						"','"+rset.getString(3)+"','"+rset.getString(4)+"','"+
//						rset.getString(5)+"')";
//				
//					statement.executeUpdate(SQLstatement);
//				
//			}
//
//			SQLstatement = "DELETE FROM ITPT_FTP_PBTODAY_TEMP_T";
//			statement.executeUpdate(SQLstatement);
		

		/*
		 *	Set ProcessedOK = true if successfully process the file
		 */
		SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
								"SET PROCESSEDOK='true', PROCESSEDALREADY='true' "+
								"WHERE FILENAME ='"+filename+"'";
						
		statement.executeUpdate(SQLstatement);			
		
		//System.out.println("Finish");
		fileOutput.println(new java.util.Date()+ "Finish Processed :"+filename);
		fileOutput.println();
		fileOutput.close();
		rset.close();
		pstmt.close();
		statement.close();
		connection.close();
		//System.out.flush();
	}

	/*	This function is to read and parse the EMAS Equipment List (EQTI) file.
	 *	The information will be inserted into ITPT_FTP_EQTI_TEMP_T table.
	 */
	public static void ITPTftpEQTI(String filename) throws Exception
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
		
		Properties pt = new Properties();
		InputStream configStream = new FileInputStream("umh.properties");
		pt.load(configStream);

		serverName = pt.getProperty("PTY_DBSERVERNAME");
 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
 		sid = pt.getProperty("PTY_DBSID");
 		DBusername = pt.getProperty("PTY_DBUSERNAME");
 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
 		dirLog = pt.getProperty("PTY_DIR_LOG");
 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
		decDbPassword = new String(dec, "UTF8");

		configStream.close();

		String foldername = ".//ITPT_FTP_LOG/";
		String folderfilename = filename;
		folderfilename = foldername.concat(filename);

		// Connect to ITPT_FTP_GLDA_TEMP_T database table
		// Load the JDBC driver
        String driverName = "oracle.jdbc.driver.OracleDriver";
        Class.forName(driverName);

        // Create a connection to the database
        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
        Statement statement = connection.createStatement();
        String SQLstatement = new String();

        // Get EQTI file Date
        PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'YYYY-MM-DD') from dual");
		ResultSet rset = pstmt.executeQuery();
        rset.next();
        String datetime = rset.getString(1);
        rset.close();
        rset = null;
        pstmt.close();
        //System.out.println("DateTime processing :"+datetime);

        SQLstatement= "DELETE FROM ITPT_FTP_EQTI_TEMP_T";
        statement.executeUpdate(SQLstatement);

        SQLstatement= "DELETE FROM ITPT_FTP_EQTI_CTE";
        statement.executeUpdate(SQLstatement);

        //System.out.println(SQLstatement);

        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
        statement.executeUpdate(SQLstatement);

        //System.out.println(SQLstatement);
		//String folderfilename = "C://ITPT_FTP_LOG//EQTI20041217.txt";

		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
		java.util.Date now = new java.util.Date();
		String dailylogDate=simpledateformat.format(now);
		FileWriter file2 = new FileWriter(dirLog+"EQTILogOutput"+dailylogDate+".txt");
		PrintWriter fileOutput = new PrintWriter(file2);

		// Open the file
		FileReader file = new FileReader(folderfilename);
		BufferedReader fileInput = new BufferedReader(file);
		String text = "text";

		// Start process file
		fileOutput.println(new java.util.Date()+": Start Extract each component");
		while((text=fileInput.readLine())!=null)
		{
			length = text.length();
			lineChar=text.toCharArray();
			String FELS_CODE = new String();
			String EQT_CODE=new String();
			String EQI_CODE = new String();
			String EQI_NAME = new String();
			String EX_CODE = new String();

			String EQI_DIR = new String();
			String EQI_RP=new String();
			String EQI_LOC = new String();
			String EQI_IST = new String();
			String EQI_SNAME = new String();

			String EQI_ISTAGGABLE = new String();
			String EQT_NOLANE = new String();
			String Asset_Code=new String();

			String CopyText = new String();

			int countcomma=0;

			for(int i=0; i<text.length();i++)
			{
				//System.out.println("HWYYYY");
				if(!new Character(lineChar[0]).toString().equals("#"))
				{
					if(new Character(lineChar[i]).toString().equals("'"))
					{
						CopyText = CopyText.concat("'");
					}
					CopyText = CopyText.concat(new Character(lineChar[i]).toString());
					
					//if( new Character(lineChar[i]).toString().equals(",")){
					//	countcomma++;
					//}					
				}	
			}

			//System.out.println(text);
			char [] lineChar1 = CopyText.toCharArray();

			//System.out.println(CopyText);

			int countx=0;
			int county=0;

			if(CopyText.length() !=0 && !new Character(lineChar1[0]).toString().equals("#") //&& 
					/*countcomma>0*/ )
			{
				while(countx<CopyText.length()&&county<20 && !new Character(lineChar1[countx]).toString().equals(","))
				{
					FELS_CODE = FELS_CODE.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(FELS_CODE);
					countx++;
					county++;
				}

				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20 && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQT_CODE = EQT_CODE.concat(new Character(lineChar1[countx]).toString());

					//System.out.println(EQT_CODE);
					countx++;
					county++;
				}
//					if(EQT_CODE.equalsIgnoreCase("vms")){
//						EQT_CODE="tid";	
//					}
//					else if(EQT_CODE.equalsIgnoreCase("asi")){
//						EQT_CODE="TSD";
//					}

				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20  && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_CODE = EQI_CODE.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_CODE);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<40  && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_NAME = EQI_NAME.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_NAME);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20  && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EX_CODE= EX_CODE.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_NAME);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20  && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_DIR= EQI_DIR.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_DIR);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20  && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_RP = EQI_RP.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_RP);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<120  && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_LOC = EQI_LOC.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_LOC);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20 && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_IST = EQI_IST.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_IST);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20  && !new Character(lineChar1[countx]).toString().equals(","))
				{

					EQI_SNAME = EQI_SNAME.concat(new Character(lineChar1[countx]).toString());
					//System.out.println(EQI_SNAME);
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length() && county<20 && !new Character(lineChar1[countx]).toString().equals(","))
				{
					EQI_ISTAGGABLE = EQI_ISTAGGABLE.concat(new Character(lineChar1[countx]).toString());
					countx++;
					county++;
				}
				countx++;
				county=0;
				while(countx<CopyText.length()&&county<20)
				{
					EQT_NOLANE = EQT_NOLANE.concat(new Character(lineChar1[countx]).toString());
					countx++;
					county++;						
				}

				Asset_Code=Asset_Code.concat(FELS_CODE).concat(EQT_CODE).concat("_").concat(EQI_CODE).toUpperCase();
				//Asset_Code=Asset_Code.concat(FELS_CODE).concat(EQT_CODE).concat(EQI_CODE).toUpperCase();
				//System.out.println(text);
				//System.out.println("Asset_Code :"+Asset_Code);
				//Asset_Code=Asset_Code.concat(EQI_CODE);
				
				/*
				 *	Get the location for equipment based on FELS_CODE,
				 *	EXPRESSWAY CODE AND DIRECTION.
				 *	If FELS_CODE = CC, then default location will be ITSC.
				 *	else location will be determined using EXPRESSWAYCODE AND DIRECTION.
				 */
				String location = new String();
				if(FELS_CODE.equalsIgnoreCase("cc"))
				{
					location  = "ITSC";
				}
				else
				{
					if(EQI_DIR.equalsIgnoreCase("3"))
					{
						EQI_DIR="0";
					}
					pstmt = connection.prepareStatement("SELECT LOCATION "+
								"FROM MAXIMO.LOCATIONS "+
								"WHERE EXPRESSWAYCODE='"+EX_CODE+"' "+
								"AND DIRECTION='"+EQI_DIR+"'");
					rset=pstmt.executeQuery();
					if(rset.next())
					{
						location = rset.getString(1);
					}	
				}
				rset.close();
				pstmt.close();

				if( !EQT_CODE.equalsIgnoreCase("bri")&&!EQT_CODE.equalsIgnoreCase("exi")&&
					 !EQT_CODE.equalsIgnoreCase("int")&&!EQT_CODE.equalsIgnoreCase("ent") &&
					 !FELS_CODE.equalsIgnoreCase("ax") && !FELS_CODE.equalsIgnoreCase("af") )
				{
					if( !(EQT_CODE.equalsIgnoreCase("PTZ") && EQI_CODE.length() == 6))
					{
						pstmt = connection.prepareStatement("SELECT *"+
							"FROM MAXIMO.EQUIPMENT "+
							"WHERE EQNUM ='"+Asset_Code.toUpperCase()+"' AND SITEID = 'EMAS'");
						rset = pstmt.executeQuery();

						if(rset.next())
						{
							// Write all the result into ITPT_FTP_EQTI_TEMP_T database table
							SQLstatement = "INSERT INTO ITPT_FTP_EQTI_TEMP_T VALUES('"+ datetime+"','"+
								Asset_Code.toUpperCase()+"','"+FELS_CODE.toUpperCase()+"','"+
								EQT_CODE.toUpperCase()+"','"+EQI_CODE.toUpperCase()+"','"+
								EQI_NAME.toUpperCase()+"','"+
								EX_CODE.toUpperCase()+"','"+EQI_DIR.toUpperCase()+"','"+
								EQI_RP.toUpperCase()+"','"+EQI_LOC.toUpperCase()+"','"+
								EQI_IST.toUpperCase()+"','"+EQI_SNAME.toUpperCase()+"','"+
								EQI_ISTAGGABLE.toUpperCase()+"','"+
								EQT_NOLANE.toUpperCase()+"','false','','"+location+"')";
							
							//System.out.println("Writing "+filename[j]);
							//System.out.println(SQLstatement);
							statement.executeUpdate(SQLstatement);
						}
						else
						{
							// Write all the result into ITPT_FTP_EQTI_TEMP_T database table
							SQLstatement = "INSERT INTO ITPT_FTP_EQTI_TEMP_T VALUES('"+ datetime+"','"+
								Asset_Code+"','"+FELS_CODE.toUpperCase()+"','"+
								EQT_CODE.toUpperCase()+"','"+EQI_CODE.toUpperCase()+"','"+
								EQI_NAME.toUpperCase()+"','"+
								EX_CODE.toUpperCase()+"','"+EQI_DIR.toUpperCase()+"','"+
								EQI_RP.toUpperCase()+"','"+EQI_LOC.toUpperCase()+"','"+
								EQI_IST.toUpperCase()+"','"+EQI_SNAME.toUpperCase()+"','"+
								EQI_ISTAGGABLE.toUpperCase()+"','"+
								EQT_NOLANE.toUpperCase()+"','true','','"+location+"')";
							
							//System.out.println("Writing "+filename[j]);
							//System.out.println(SQLstatement);
							statement.executeUpdate(SQLstatement);
						}
					}// end if( !(EQT_CODE.equalsIgnoreCase("PTZ") && EQI_CODE.length() == 6))
					rset.close();
					pstmt.close();
					
				}
				if(FELS_CODE.equalsIgnoreCase("ax") || FELS_CODE.equalsIgnoreCase("af"))
				{
					location="CTE TUN";
					pstmt = connection.prepareStatement("SELECT *"+
						"FROM MAXIMO.EQUIPMENT "+
						"WHERE EQNUM ='"+Asset_Code.toUpperCase()+"' AND SITEID = 'CTE'");
					rset = pstmt.executeQuery();

					if(Asset_Code.length()>=20)
					{
						Asset_Code=Asset_Code.substring(1,19);
					}

					if(rset.next())
					{
						// Write all the result into ITPT_FTP_EQTI_TEMP_T database table
						SQLstatement = "INSERT INTO ITPT_FTP_EQTI_CTE VALUES('"+ datetime+"','"+
							Asset_Code.toUpperCase() +"','"+FELS_CODE.toUpperCase()+"','"+
							EQT_CODE.toUpperCase()+"','"+EQI_CODE.toUpperCase()+"','"+
							EQI_NAME.toUpperCase()+"','"+
							EX_CODE.toUpperCase()+"','"+EQI_DIR.toUpperCase()+"','"+
							EQI_RP.toUpperCase()+"','"+EQI_LOC.toUpperCase()+"','"+
							EQI_IST.toUpperCase()+"','"+EQI_SNAME.toUpperCase()+"','"+
							EQI_ISTAGGABLE.toUpperCase()+"','"+
							EQT_NOLANE.toUpperCase()+"','false','','"+location+"')";
						
						//System.out.println("Writing "+filename[j]);
						//System.out.println(SQLstatement);
						statement.executeUpdate(SQLstatement);
					}
					else
					{
						// Write all the result into ITPT_FTP_EQTI_TEMP_T database table
						SQLstatement = "INSERT INTO ITPT_FTP_EQTI_CTE VALUES('"+ datetime+"','"+
							Asset_Code+"','"+FELS_CODE.toUpperCase()+"','"+
							EQT_CODE.toUpperCase()+"','"+EQI_CODE.toUpperCase()+"','"+
							EQI_NAME.toUpperCase()+"','"+
							EX_CODE.toUpperCase()+"','"+EQI_DIR.toUpperCase()+"','"+
							EQI_RP.toUpperCase()+"','"+EQI_LOC.toUpperCase()+"','"+
							EQI_IST.toUpperCase()+"','"+EQI_SNAME.toUpperCase()+"','"+
							EQI_ISTAGGABLE.toUpperCase()+"','"+
							EQT_NOLANE.toUpperCase()+"','true','','"+location+"')";
						
						//System.out.println("Writing "+filename[j]);
						//System.out.println(SQLstatement);
						statement.executeUpdate(SQLstatement);
					}
					rset.close();
					pstmt.close();
				}// end else if(FELS_CODE.equalsIgnoreCase("ax"))
			}
		}

		fileOutput.println(new java.util.Date()+": Finish Extract each component");
		fileOutput.println(new java.util.Date()+": Start Get Equipment exist in MAXIMO but not in EQTI file "+filename);
		fileOutput.flush();
		pstmt = connection.prepareStatement("SELECT EQNUM,DESCRIPTION,EQPT_TYP, "+
			"EXPRESSWAYCODE,DIRECTION,KM_MARKING,LOC_DESC,LOCATION,FELCODE,EQCODE "+
			"FROM MAXIMO.EQUIPMENT WHERE SITEID ='EMAS' "+
			"AND EQNUM NOT IN('STAGING','SMSSERVICE','EMASLINK','GLIDELINK','FTPFAIL')");
		rset = pstmt.executeQuery();
		while(rset.next())
		{
			String Asset_Code=rset.getString(1);
			String FELS_CODE = rset.getString(9);
			String EQT_CODE=rset.getString(3);
			String EQI_CODE = rset.getString(10);
			String EQI_NAME = rset.getString(2);
			String EX_CODE =rset.getString(4);
			String EQI_DIR =rset.getString(5);
			String EQI_RP=rset.getString(6);
			String EQI_LOC = rset.getString(7);
			String EQI_IST = new String();
			String EQI_SNAME =new String();
			String EQI_ISTAGGABLE = new String();
			String EQT_NOLANE = new String();
			
			String EQI_NAME_STRING = new String();
			String location = rset.getString(8);
			
			if(EQI_NAME!=null&& !EQI_NAME.equalsIgnoreCase("null"))
			{
				char []EQI_NAME_TEMP = EQI_NAME.toCharArray();
				for(int i =0;i<EQI_NAME.length();i++)
				{
					if(new Character(EQI_NAME_TEMP[i]).toString().equals("'"))
					{
						EQI_NAME_STRING = EQI_NAME_STRING.concat("'");
					}
					EQI_NAME_STRING = EQI_NAME_STRING.concat(new Character(EQI_NAME_TEMP[i]).toString());
				}	
			}

			//System.out.println("EQI_NAME_STRING"+EQI_NAME_STRING);
			//System.out.println("EQI_LOC_STRING 1 "+EQI_LOC);

			String EQI_LOC_STRING = new String();

			if(EQI_LOC!=null && !EQI_LOC.equalsIgnoreCase("null") )
			{
				char []EQI_LOC_TEMP = EQI_LOC.toCharArray();

				for(int i =0;i<EQI_LOC.length();i++)
				{
					if(new Character(EQI_LOC_TEMP[i]).toString().equals("'"))
					{
						EQI_LOC_STRING = EQI_LOC_STRING.concat("'");
					}
					EQI_LOC_STRING = EQI_LOC_STRING.concat(new Character(EQI_LOC_TEMP[i]).toString());
				}
				//System.out.println("EQI_LOC_STRING"+EQI_LOC_STRING);	
			}

			PreparedStatement pstmt1 = connection.prepareStatement("SELECT * "+
						"FROM ITPT_FTP_EQTI_TEMP_T "+
						"WHERE ASSETCODE ='"+Asset_Code+"'");
			ResultSet rset1 = pstmt1.executeQuery();

			if(!rset1.next())
			{
				// Write all the result into ITPT_FTP_EQTI_TEMP_T database table
				SQLstatement = "INSERT INTO ITPT_FTP_EQTI_TEMP_T VALUES('"+ datetime+"','"+
							Asset_Code+"','"+FELS_CODE+"','"+EQT_CODE+"','"+EQI_CODE+"','"+
							EQI_NAME_STRING+"','"+
							EX_CODE+"','"+EQI_DIR+"','"+EQI_RP+"','"+EQI_LOC_STRING+"','"+
							EQI_IST+"','"+EQI_SNAME+"','"+EQI_ISTAGGABLE+"','"+
							EQT_NOLANE+"','','true','"+location+"')";

				statement.executeUpdate(SQLstatement);
			}

			rset1.close();
			pstmt1.close();
		}// end checking EMAS equipment exist in UMH but not in EQTI 

		pstmt = connection.prepareStatement("SELECT EQNUM,DESCRIPTION,EQPT_TYP, "+
			"EXPRESSWAYCODE,DIRECTION,KM_MARKING,LOC_DESC,LOCATION,FELCODE,EQCODE "+
			"FROM MAXIMO.EQUIPMENT WHERE SITEID ='CTE' ");
		rset = pstmt.executeQuery();
		while(rset.next())
		{
			String Asset_Code=rset.getString(1);
			String FELS_CODE = rset.getString(9);
			String EQT_CODE=rset.getString(3);
			String EQI_CODE = rset.getString(10);
			String EQI_NAME = rset.getString(2);
			String EX_CODE =rset.getString(4);
			String EQI_DIR =rset.getString(5);
			String EQI_RP=rset.getString(6);
			String EQI_LOC = rset.getString(7);
			String EQI_IST = new String();
			String EQI_SNAME =new String();
			String EQI_ISTAGGABLE = new String();
			String EQT_NOLANE = new String();

			String EQI_NAME_STRING = new String();
			String location = rset.getString(8);

			if(EQI_NAME!=null&& !EQI_NAME.equalsIgnoreCase("null"))
			{
				char []EQI_NAME_TEMP = EQI_NAME.toCharArray();
				for(int i =0;i<EQI_NAME.length();i++)
				{
					if(new Character(EQI_NAME_TEMP[i]).toString().equals("'"))
					{
						EQI_NAME_STRING = EQI_NAME_STRING.concat("'");
					}
					EQI_NAME_STRING = EQI_NAME_STRING.concat(new Character(EQI_NAME_TEMP[i]).toString());
				}	
			}

			//System.out.println("EQI_NAME_STRING"+EQI_NAME_STRING);
			//System.out.println("EQI_LOC_STRING 1 "+EQI_LOC);

			String EQI_LOC_STRING = new String();

			if(EQI_LOC!=null && !EQI_LOC.equalsIgnoreCase("null") ){
				char []EQI_LOC_TEMP = EQI_LOC.toCharArray();
				
				for(int i =0;i<EQI_LOC.length();i++){
					
					if(new Character(EQI_LOC_TEMP[i]).toString().equals("'")){
						EQI_LOC_STRING = EQI_LOC_STRING.concat("'");
					}
					EQI_LOC_STRING = EQI_LOC_STRING.concat(new Character(EQI_LOC_TEMP[i]).toString());
				}
				//System.out.println("EQI_LOC_STRING"+EQI_LOC_STRING);	
			}

			PreparedStatement pstmt1 = connection.prepareStatement("SELECT * "+
						"FROM ITPT_FTP_EQTI_CTE "+
						"WHERE ASSETCODE ='"+Asset_Code+"'");
			ResultSet rset1 = pstmt1.executeQuery();

			if(!rset1.next())
			{
				// Write all the result into ITPT_FTP_EQTI_TEMP_T database table
				SQLstatement = "INSERT INTO ITPT_FTP_EQTI_CTE VALUES('"+ datetime+"','"+
							Asset_Code+"','"+FELS_CODE+"','"+EQT_CODE+"','"+EQI_CODE+"','"+
							EQI_NAME_STRING+"','"+
							EX_CODE+"','"+EQI_DIR+"','"+EQI_RP+"','"+EQI_LOC_STRING+"','"+
							EQI_IST+"','"+EQI_SNAME+"','"+EQI_ISTAGGABLE+"','"+
							EQT_NOLANE+"','','true','"+location+"')";
				
				
				statement.executeUpdate(SQLstatement);
			}

			rset1.close();
			pstmt1.close();
		}// end checking CTE Tunnel equipment exist in UMH but not in EQTI

		/*
		 *	Set ProcessedOK = true if successfully process the file
		 */
		SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
								"SET PROCESSEDOK='true', PROCESSEDALREADY='true'"+
								"WHERE FILENAME ='"+filename+"'";
						
		statement.executeUpdate(SQLstatement);

		fileOutput.println(new java.util.Date()+": Finish Processed EQTI file "+filename);
		fileOutput.println();
		fileOutput.close();
		rset.close();
		pstmt.close();
		statement.close();
		connection.close();
	}

	/*
	 *	This function is to read and parse the information of SCMS file.
	 *	The information extracted from this file will be inserted into
	 *	ITPT_FTP_SCMS_TEMP_T table.
	 */
	public static void ITPTftpSCMS(String filename) throws Exception
	{	
		Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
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

		String foldername = ".//ITPT_FTP_LOG/";
		String folderfilename = filename;
		folderfilename = foldername.concat(filename);

		// Connect to ITPT_FTP_GLDA_TEMP_T database table
		// Load the JDBC driver
        String driverName = "oracle.jdbc.driver.OracleDriver";
        Class.forName(driverName);

        // Create a connection to the database	        
        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
        connection = DriverManager.getConnection(url, DBusername, decDbPassword);

        Statement statement = connection.createStatement();
        String SQLstatement = new String();
        PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'YYYY-MM-DD HH:MI:SS AM') from dual");
        ResultSet rset = pstmt.executeQuery();
        //rset.next();

        SQLstatement= "alter session set NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
    	statement.executeUpdate(SQLstatement);

		//String folderfilename = "C://TestProgram/SCMS20041122.txt";

		// Open the file
		FileReader file = new FileReader(folderfilename);
		BufferedReader fileInput = new BufferedReader(file);
		String text = new String();

		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
		java.util.Date now = new java.util.Date();
		String dailylogDate=simpledateformat.format(now);
		FileWriter file2 = new FileWriter(dirLog+"SCMSLogOutput"+dailylogDate+".txt");
		PrintWriter fileOutput = new PrintWriter(file2);

		//FileWriter file2 = new FileWriter("C://parseFile2.txt");
		//PrintWriter fileOutput = new PrintWriter(file2);
		// Start process file
		int i=0;
		//char a = ',';

		//System.out.println(Character.isLetter(a));
		while((text = fileInput.readLine())!= null)
		{
			//text = fileInput.readLine();
			//int length = text.length();
			//char []lineChar=text.toCharArray();
			//String PB = new String();
			String lineDate=new String();
			String lineTime = new String();
			String lineSCMS = new String();
			String line4backarrow = new String();
			String lineSystem = new String();
			String lineStatus = new String();
			boolean processLine = false;

			// Get the Date				
			int tokenNo = 1;	
			StringTokenizer stspace = new StringTokenizer(text);
			while(stspace.hasMoreTokens())
			{
				if(tokenNo==1)
				{
					lineDate = stspace.nextToken();
					tokenNo = 2;	
				}
				else if(tokenNo==2)
				{
					lineTime = stspace.nextToken();
					tokenNo=3;
				}
				else if(tokenNo==3)
				{
					lineSCMS= stspace.nextToken();
					tokenNo=4;
				}
				else if(tokenNo==4)
				{
					line4backarrow=stspace.nextToken();
					//System.out.println(line4backarrow);

					if(line4backarrow.equals("<<<<"))
					{
						//System.out.println(text);
						lineSystem=stspace.nextToken();
						//System.out.println(lineSystem);
						if(lineSystem.toUpperCase().equals("SYSTEM"))
						{
							lineStatus = stspace.nextToken();
							//System.out.println(lineStatus);
							processLine = true;
						}
					}
					// Initialize to zero as this variable will be use
					// at below for parsing the PB.
					// This is to ensure the tokenNo is not mix up with
					// the below code for parsing PB.
					tokenNo=0;
				}
				else
				{
					stspace.nextToken();
				}
			}

			String lineSCMSShutdown = new String();
			String lineDateSCMSShutdown = new String();
			String lineTimeSCMSShutdown = new String();
			String lineStatusSCMSShutdown = new String();
			if(processLine)
			{
				fileOutput.println(new java.util.Date()+ ", Date :"+lineDate+", Time"+
						lineTime+", Server:"+lineSCMS+", Status"+lineStatus);
				//System.out.println(text);
				if(lineStatus.equalsIgnoreCase("STOPPED"))
				{
					//System.out.println(text);
					pstmt = connection.prepareStatement("SELECT SCMSSEQ.NEXTVAL FROM DUAL");
					rset = pstmt.executeQuery();
					rset.next();
					int seqNo = rset.getInt(1);
					//fileOutput.println(SQLstatement);
					SQLstatement = "INSERT INTO ITPT_FTP_SCMS_TEMP_T VALUES('"+ lineDate+"','"+
									lineTime+"','"+lineSCMS+"','"+lineStatus+"','','','"+seqNo+"','','','')";
					
					statement.executeUpdate(SQLstatement);
					//fileOutput.println(SQLstatement);	
				}
				else if(lineStatus.equalsIgnoreCase("STARTUP"))
				{
					//fileOutput.println("CSEOMTIME here");
					fileOutput.flush();
					pstmt = connection.prepareStatement("SELECT SCMSSEQ "+
									"FROM ITPT_FTP_SCMS_TEMP_T "+
									"WHERE SCMS_DATE='"+lineDate+"' "+
									"AND SCMSSTATUS IN ('STOPPED') "+
									"AND SCMS_UPTIME IS NULL "+
									"AND SCMS_TIME = (SELECT MAX(SCMS_TIME) "+
										"FROM ITPT_FTP_SCMS_TEMP_T "+
										"WHERE SCMS_DATE='"+lineDate+"' "+
										"AND SCMS='"+lineSCMS+"' "+
										"AND SCMSSTATUS in ('STOPPED') "+
										"AND SCMS_UPTIME IS NULL)");
					rset=pstmt.executeQuery();
					//fileOutput.println("CSEOMTIME here 1");
					fileOutput.flush();

					if(rset.next())
					{
						String SCMSSeq = rset.getString(1);
						//fileOutput.println("CSEOMTIME here 2");
						fileOutput.flush();
						SQLstatement ="UPDATE ITPT_FTP_SCMS_TEMP_T "+
									"SET SCMS_UPTIME ='"+lineTime+"', "+
									"SCMSUPSTATUS='"+lineStatus+"' "+
									"WHERE SCMSSEQ='"+SCMSSeq+"'";

						statement.executeUpdate(SQLstatement);
						//fileOutput.println("CSEOMTIME here 4");
						fileOutput.flush();

						PreparedStatement pstmt6 = connection.prepareStatement("SELECT "+
								"SCMS_DATE,SCMS_TIME,SCMS_UPTIME "+
								"FROM ITPT_FTP_SCMS_TEMP_T "+
								"WHERE SCMSSEQ='"+SCMSSeq+"'");
						ResultSet rset6 = pstmt6.executeQuery();

						if(rset6.next())
						{
							String lineSCMSDate = rset6.getString(1);
							String lineSCMSDownTime = rset6.getString(2);
							String lineSCMSDUpTime = rset6.getString(3);

							/*
							 *	Combine the down date and down time
							 */
							String scmsDownDateTime = lineSCMSDate +" "+lineSCMSDownTime;

							/*
							 *	Combine the down date and up time
							 */
							String scmsUpDateTime = lineSCMSDate +" "+lineSCMSDUpTime;
							
							SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
							/*
							 * Convert Up Date/Time to long milliseconds
							 */
							long scmsUpDateTimeL =sdf1.parse(scmsUpDateTime).getTime();

							/*
							 *	Convert Down Date/Time to long milliseconds
							 */
							long scmsDownDateTimeL = sdf1.parse(scmsDownDateTime).getTime();

							/*
							 *	Calculate the time difference to get the total down time
							 */
							long DateTimeDiff = scmsUpDateTimeL - scmsDownDateTimeL;

							/*
							 *	Update ITPT_FTP_SCMS_TEMP_T table of the total down time
							 */
							SQLstatement= "UPDATE ITPT_FTP_SCMS_TEMP_T SET CMTOTALTIME = '"+DateTimeDiff+
									"' , CMORPM='CM' WHERE SCMSSEQ='"+SCMSSeq+"'";
				        	statement.executeUpdate(SQLstatement);
				        									
						}
						rset6.close();
						pstmt6.close();
					}
				}

				/*
				System.out.println(text);
				System.out.println(lineDate+", "+lineTime+", "+lineSCMS+", "+
					lineSystem+", "+lineStatus);*/
			}
		}

		fileOutput.println();
		fileOutput.close();
		/*
		 *	Set ProcessedOK = true if successfully process the file
		 */
		//System.out.println("UPdating ITPT_FTPDONE_TEMP_T");
		SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
								"SET PROCESSEDOK='true', PROCESSEDALREADY='true' "+
								"WHERE FILENAME ='"+filename+"'";
				
		statement.executeUpdate(SQLstatement);

		statement.close();
		connection.close();
	}

	/*
	 *	This function is to Update the ITPT_FTPDONE_TEMP_T table
	 *	to indicate there is file fail to be processed.
	 *	Later in ITPTftpFilesThread function, it will update 
	 *	ITPT_FTPRETRY_TEMP_T to request for file resend.
	 *
	 */
	public static void ITPTftpRetry(String filename) throws Exception
	{
		Connection connection = null;
	
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();

		Properties pt = new Properties();
		InputStream configStream = new FileInputStream("umh.properties");
		pt.load(configStream);

		serverName = pt.getProperty("PTY_DBSERVERNAME");
 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
 		sid = pt.getProperty("PTY_DBSID");
 		DBusername = pt.getProperty("PTY_DBUSERNAME");
 		DBpassword=pt.getProperty("PTY_DBPASSWORD");

		/*
		 *	Load the JDBC driver
		 */
        String driverName = "oracle.jdbc.driver.OracleDriver";
        Class.forName(driverName);

        /*
         *	Create a connection to the database
         */
        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
		connection = DriverManager.getConnection(url, DBusername, DBpassword);
		Statement statement = connection.createStatement();

		/*
		 *	Update ITPT_FTPDONE_TEMP_T table by setting FTP_Fail to true
		 */
		String SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
					"SET FTP_FAIL='true'"+
					"WHERE FILENAME ='"+filename+"'";

		statement.executeUpdate(SQLstatement);

		statement.close();
		connection.close();
	}
	
	/*
	 *
	 *	extractDa function : To get the DA out
	 *
	 */
	public static void extractDA (String lineDate,
                                  String lineTime,
                                  String lineRegion,
                                  String lineIntersectionNo,
                                  String lineOtherInfo)throws Exception
	{

		int tokenNo =1;
		String DA = new String();
		String SQLstatement = new String();
		char [] lineChar = lineOtherInfo.toCharArray();
		int length = lineOtherInfo.length();
		String firstChar = new String();
 		String secondChar = new String();

		Properties pt = new Properties();
		InputStream configStream = new FileInputStream("umh.properties");
		pt.load(configStream);

		firstChar = pt.getProperty("PTY_FIRSTDACHAR");
 		secondChar = pt.getProperty("PTY_SECONDDACHAR");

		for(int j=0;j<length;j++)
		{
			//System.out.print(lineChar[j]);
			if( ( new Character(lineChar[j]).toString().equals(firstChar)&&(j+1)< length) && 
					(new Character(lineChar[j+1]).toString().equals(secondChar) &&(j+2)< length) &&
					 (Character.isDigit(lineChar[j+2])&& (j+3)< length) )
			{
				//System.out.print(Character.toString(lineChar[j])+Character.toString(lineChar[j+1])+Character.toString(lineChar[j+2]));

				j+=2; // increase the pointer to the starting number skipping DA

				while(j<length && !Character.isLetter(lineChar[j]))
				{
					DA=DA.concat(new Character(lineChar[j]).toString());
						
					j++;
				}
				
				StringTokenizer stcomma = new StringTokenizer(DA,",");
				while(stcomma.hasMoreTokens())
				{
					String newTokens = stcomma.nextToken();

					StringTokenizer stdash = new StringTokenizer(newTokens,"-");

					int lowerLimit=0;
					int upperLimit=0;
					tokenNo=1;
					boolean dashHasNoToken=false;
					String dashHasNoTokenTOKEN = new String();

					while(stdash.hasMoreTokens())
					{
						if(tokenNo==1)
						{
							lowerLimit = Integer.parseInt(stdash.nextToken());
							tokenNo = 2;	
						}
						else if(tokenNo==2)
						{
							upperLimit = Integer.parseInt(stdash.nextToken());
							tokenNo=3;
						}
					}
					
					if(tokenNo==2)
					{
						//System.out.println(lowerLimit);
						if(lowerLimit!=0)
						{
							SQLstatement = "INSERT INTO ITPT_FTP_DATODAY_TEMP_T VALUES('"+ lineDate+"','"+
								lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','"+
								lowerLimit+"')";
							statement.executeUpdate(SQLstatement);	
						}
					}
					//System.out.println("Writing "+filename[j]);
						
					else if(tokenNo==3)
					{
						for(int countNo=lowerLimit;countNo<=upperLimit;countNo++)
						{
							//System.out.println(countNo);
							SQLstatement = "INSERT INTO ITPT_FTP_DATODAY_TEMP_T VALUES('"+ lineDate+"','"+
								lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','"+
								countNo+"')";

							//System.out.println("Writing "+filename[j]);
							statement.executeUpdate(SQLstatement);
													
						} // for loop	
						
					} // end else if statement
				
				}//end while(stcomma.hasMoreTokens()) loop
			
			}// end if statement

		}// end for(int j=0;j<length;j++) loop
	}// end extractDA function
	
	public static void extractPB (String lineDate,
				String lineTime,
				String lineRegion,
				String lineIntersectionNo,
				String lineOtherInfo)throws Exception 
	{	
		int tokenNo =1;
		String PB = new String();
		String SQLstatement = new String();
		char [] lineChar = lineOtherInfo.toCharArray();
		int length = lineOtherInfo.length();
		String firstChar = new String();
 		String secondChar = new String();
		
		Properties pt = new Properties();
		InputStream configStream = new FileInputStream("umh.properties");
		pt.load(configStream);

		firstChar = pt.getProperty("PTY_FIRSTPBCHAR");
 		secondChar = pt.getProperty("PTY_SECONDPBCHAR");
 		String strCompare1 = "NF";
 		String strCompare2 = "PB";
 		String countStr="";
 		boolean foundNF = false;
 		boolean foundDA = false;

//		for(int i=0;i<= (lineOtherInfo.length() - 2);i++ ){
//			if(lineOtherInfo.regionMatches(true,i,strCompare1,0,2)){
//				foundNF = true;
//				//System.out.println("[Contents compare] Found NF : " + lineOtherInfo.substring(i,i+2));
//				break;
//			}
//		}
			
		for(int i=0;i<= (lineOtherInfo.length() - 2);i++ ){
			if(lineOtherInfo.regionMatches(true,i,strCompare2,0,2)){
				foundDA = true;
				//System.out.println("[Contents compare] Found DA : " + lineOtherInfo.substring(i,i+2));
				break;
			}
		}

		if( !foundDA)
		{		
			SQLstatement = "INSERT INTO ITPT_FTP_PBTODAY_TEMP_T VALUES('"+ lineDate+"','"+
							lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','0')";
							
			//System.out.println("[Contents compare] " + SQLstatement);				
			statement.executeUpdate(SQLstatement);
			
		}
		if(foundDA)
		{
			for(int j=0;j<length;j++)
			{
				//System.out.print(lineChar[j]);
				/*if(( new Character(lineChar[j]).toString().equals("N") && (j+1)< length) && 
						(new Character(lineChar[j+1]).toString().equals("F") && (j+2) == length)){
							
					SQLstatement = "INSERT INTO ITPT_FTP_PBTODAY_TEMP_T VALUES('"+ lineDate+"','"+
									lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','0')";
					statement.executeUpdate(SQLstatement);
					
				}*/

				if( ( new Character(lineChar[j]).toString().equals(firstChar)&&(j+1)< length) && 
						(new Character(lineChar[j+1]).toString().equals(secondChar) &&(j+2)< length) &&
						 (Character.isDigit(lineChar[j+2])&& (j+3)<= length) )
				{
					//System.out.print(Character.toString(lineChar[j])+Character.toString(lineChar[j+1])+Character.toString(lineChar[j+2]));
					j+=2; // increase the pointer to the starting number skipping DA

					while(j<length && !Character.isLetter(lineChar[j]))
					{
						PB=PB.concat(new Character(lineChar[j]).toString());
						j++;
					}
					
					StringTokenizer stcomma = new StringTokenizer(PB,",");
					while(stcomma.hasMoreTokens())
					{	
						String newTokens = stcomma.nextToken();
						StringTokenizer stdash = new StringTokenizer(newTokens,"-");

						int lowerLimit=0;
						int upperLimit=0;
						tokenNo=1;
						boolean dashHasNoToken=false;
						String dashHasNoTokenTOKEN = new String();

						while(stdash.hasMoreTokens())
						{
							if(tokenNo==1)
							{
								lowerLimit = Integer.parseInt(stdash.nextToken());
								tokenNo = 2;	
							}
							else if(tokenNo==2)
							{
								upperLimit = Integer.parseInt(stdash.nextToken());
								tokenNo=3;
							}
						}

						if(tokenNo==2)
						{
							//System.out.println(lowerLimit);

							//if(lowerLimit!=0){
							
							
							/*SHN 19 Apr 2012
								SQLstatement = "INSERT INTO ITPT_FTP_PBTODAY_TEMP_T VALUES('"+ lineDate+"','"+
									lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','"+
									lowerLimit+"')";
								statement.executeUpdate(SQLstatement);
							*/

							countStr = countStr + lowerLimit + ",";
							
							//}
						}
						//System.out.println("Writing "+filename[j]);
							
						else if(tokenNo==3)
						{
							/*SHN 19 Apr 2012
						     * String countStr="";
							 */
							for(int countNo=lowerLimit;countNo<=upperLimit;countNo++){
								countStr = countStr + countNo + ",";
							} // for loop
							
							//System.out.println(countNo);
							/*SHN 19 Apr 2012
							SQLstatement = "INSERT INTO ITPT_FTP_PBTODAY_TEMP_T VALUES('"+ lineDate+"','"+
								lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','"+
								countStr.substring(0,countStr.length() -1 ) +"')";
								
							//System.out.println("Writing "+filename[j]);
							statement.executeUpdate(SQLstatement);	
							*/
							
						} // end else if statement
					}//end while(stcomma.hasMoreTokens()) loop
					
					SQLstatement = "INSERT INTO ITPT_FTP_PBTODAY_TEMP_T VALUES('"+ lineDate+"','"+
					lineTime+"','"+lineRegion+"','"+lineIntersectionNo+"','"+
					countStr.substring(0,countStr.length() -1 ) +"')";

					statement.executeUpdate(SQLstatement);	

				}// end if statement
			}// end for(int j=0;j<length;j++) loop
		}
	}// end extractPB function


	public static void ITPTftpPB(String filename,java.util.Date fileDate) throws Exception
	{
		String serverName = "";
 		String portNumber = "";
 		String sid = "";
 		String DBusername = "";
 		String DBpassword="";
		String encDbPassword = "";
		String decDbPassword = "";
		String dirLog = "";
 		String firstChar = "";
 		String secondChar = "";
 		String todayEvDate = "";
 		String todayDate = "";
 		String isIntermittent = "";
 		Connection connection = null;
		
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
 		
 		firstChar= pt.getProperty("PTY_FIRSTLINECHAR");
 		secondChar= pt.getProperty("PTY_SECONDLINECHAR");
 		dirLog = pt.getProperty("PTY_DIR_LOG");
 		
 		configStream.close();

 		String foldername = ".//ITPT_FTP_LOG/";
		String folderfilename = filename;
		folderfilename = foldername.concat(filename);

		/*
		 *	Load the JDBC driver
		 */
        String driverName = "oracle.jdbc.driver.OracleDriver";
        Class.forName(driverName);
    
        /*
         *	Create a connection to the database
         */
        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
        statement = connection.createStatement();
        String SQLstatement = new String();
        PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'YYYY-MM-DD HH:MI:SS AM') from dual");
        ResultSet rset = pstmt.executeQuery();
        pstmt.close();
        rset.close();

		/*
		 *	Open the file
		 */
		FileReader file = new FileReader(folderfilename);
		BufferedReader fileInput = new BufferedReader(file);
		String text = "init";
		
		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
		java.util.Date now = new java.util.Date();
		String dailylogDate=simpledateformat.format(now);
		FileWriter file2 = new FileWriter(dirLog+"PBEventLogOutput"+dailylogDate+".txt");
		PrintWriter fileOutput = new PrintWriter(file2);
		// Start process file

		fileOutput.println(new java.util.Date()+": PB Part 1 :Get all rows with PL");
		fileOutput.flush();
		
		simpledateformat = new SimpleDateFormat("dd-MMM-yyyy");
		String fileDateStr = simpledateformat.format(fileDate);
		fileDateStr = fileDateStr.toUpperCase();
		
		SQLstatement = "DELETE FROM ITPT_FTP_PBALLPL_TEMP_T WHERE DAPBDATE= '"+fileDateStr+"'";
	
		fileOutput.println(new java.util.Date()+": PB Part Init : Remove existing record : DELETE FROM ITPT_FTP_PBALLPL_TEMP_T WHERE DAPBDATE= '"+fileDateStr+"'" );
		fileOutput.flush();
		
		statement.executeUpdate(SQLstatement);
			
		while( (text = fileInput.readLine())!= null)
		{
			length = text.length();
			//lineChar=text.toCharArray();
			String DA = "";
			String lineDate="";
			
			String lineTime ="";
			String lineRegion = "";
			String lineIntersectionNo = "";
			String lineOtherInfo = "";

			// Get the Date
			
			int tokenNo = 1;	
			StringTokenizer stspace = new StringTokenizer(text);
			while(stspace.hasMoreTokens())
			{
				if(tokenNo==1)
				{
					lineDate = stspace.nextToken();
					todayEvDate = lineDate;
					tokenNo = 2;	
				}
				else if(tokenNo==2)
				{
					lineTime = stspace.nextToken();
					tokenNo=3;
				}
				else if(tokenNo==3)
				{
					lineRegion= stspace.nextToken();
					tokenNo=4;
				}
				else if(tokenNo==4)
				{
					lineIntersectionNo=stspace.nextToken();
					
					// Initialize to zero as this variable will be use
					// at below for parsing the DA.
					// This is to ensure the tokenNo is not mix up with
					// the below code for parsing DA.
					tokenNo=0;
				}
				else
				{
					lineOtherInfo = lineOtherInfo.concat(stspace.nextToken());
				}
			}

			StringTokenizer st1 = new StringTokenizer(lineRegion,"C");
    	 	String lineRegionNo = new String();

    	 	while(st1.hasMoreTokens())
    	 	{
    	 		lineRegionNo = lineRegionNo.concat(st1.nextToken());
    	 	}

    	 	//System.out.println("lineOtherInfo "+lineOtherInfo)	;
			if(lineOtherInfo!=null && !lineOtherInfo.equalsIgnoreCase("") &&
					new Character(lineOtherInfo.charAt(0)).toString().equalsIgnoreCase(firstChar) && 
					new Character(lineOtherInfo.charAt(1)).toString().equalsIgnoreCase(secondChar))
			{
					SQLstatement = "INSERT INTO ITPT_FTP_PBALLPL_TEMP_T VALUES('"+ lineDate+"','"+
										lineTime+"','"+lineRegionNo+"','"+lineIntersectionNo+"','"+
										lineOtherInfo+"')";

					statement.executeUpdate(SQLstatement);
					//System.out.println(lineOtherInfo);
			}
			todayDate = todayEvDate;
		}
			
		SQLstatement = "DELETE FROM ITPT_FTP_PBTODAY_TEMP_T";

		statement.executeUpdate(SQLstatement);

		/*
		 *	Extract PB
		 */
		fileOutput.println(new java.util.Date()+ "Part 2: Extracting all PB");
		fileOutput.flush();
		pstmt = connection.prepareStatement("SELECT distinct * "+
				"FROM ITPT_FTP_PBALLPL_TEMP_T "+
				"WHERE DAPBDATE='"+todayDate+"' ");
		rset = pstmt.executeQuery();

		while(rset.next())
		{
			String lineDate = new String();
			String lineTime = new String();
			String lineRegion = new String();
			String lineIntersectionNo = new String();
			String lineOtherInfo = new String();

			lineDate=rset.getString(1);
			lineTime=rset.getString(2);
			lineRegion=rset.getString(3);
			lineIntersectionNo =rset.getString(4);
			lineOtherInfo = rset.getString(5);
			
			/*
			 *	Extract PB
			 */
			extractPB(lineDate,lineTime,lineRegion,lineIntersectionNo,lineOtherInfo);
		}

		/*
		 *	Get faulty PB
		 */
		int totalPB = 0;
		fileOutput.println(new java.util.Date()+ "Part 3: Get faulty PB for each location");
		fileOutput.flush();
		pstmt = connection.prepareStatement("SELECT distinct (PBINTERSECNO) "+
				"FROM ITPT_FTP_PBTODAY_TEMP_T "+
				"WHERE PBDATE='"+todayDate+"' ");
		rset = pstmt.executeQuery();

		while(rset.next())
		{
			String intersecNo = "";	
			String pushButton = "";
        	boolean faultClr = true; 
        	String pbCurrent = "";
	        String pbPrevious = "";
	        String pbDate = "";
	        String pbTime = "";
	        String pbRegion = "";
	        String pbIntNo = ""; 
	        int count =0;  

			intersecNo=rset.getString("PBINTERSECNO");

			/*
			 *	Get number of PB active and create an array
			 */
			PreparedStatement pstmt6 = connection.prepareStatement("select count(*) count from maximo.equipment "+
						"WHERE  SITEID='TLS' AND EQPT_TYP='PUSHBUTTON' "+
						"and location in (select location from maximo.locations where intersec_num='205')");
			ResultSet rset6 = pstmt6.executeQuery();

			if(rset6.next()){
				totalPB = rset6.getInt("count");
			}

			pstmt6.close();
			rset6.close();

			int [] arrayStr = new int[totalPB];
			int [] arrayCountStr = new int[totalPB];
			int [] arrayTempStr = new int[totalPB];

			PreparedStatement pstmt3 = connection.prepareStatement("SELECT * "+
				"FROM ITPT_FTP_PBTODAY_TEMP_T "+
				"WHERE PBDATE='"+todayDate+"' "+
				"AND PBINTERSECNO='"+intersecNo+"' " +
				"ORDER BY PBDATE,PBTIME ASC");
        	ResultSet rset3 = pstmt3.executeQuery();

        	while(rset3.next())
        	{
        		//Push button ie: 1,2,3,4,5,6,7,8
				pbCurrent=rset3.getString("PUSHBUTTON");
				pbDate=rset3.getString("PBDATE");
				pbTime=rset3.getString("PBTIME");
				pbRegion=rset3.getString("PBREGION");
				pbIntNo=rset3.getString("PBINTERSECNO");
				int pbNo = 0;						

				StringTokenizer stn01 = new StringTokenizer(pbCurrent,",");

				for(int i=0;i<arrayTempStr.length;i++)
				{
					arrayTempStr[i] = 0;
				}

				while(stn01.hasMoreTokens())
				{
					System.out.println("====================================================================================================");
					fileOutput.println("====================================================================================================");

					pbNo = Integer.parseInt(stn01.nextToken());
					if(pbNo==0)
					{
						//for(int i=0;i<arrayTempStr.length;i++){
						//arrayTempStr[i] = 0;
						//}
					}
					else
					{
						arrayTempStr[pbNo - 1] = pbNo;							
					}					
				}

				for(int i=0; i < arrayTempStr.length; i++)
				{
	        		System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arrayTempStr[" + i + "]= "+ arrayTempStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);
	        		fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arrayTempStr[" + i + "]= "+ arrayTempStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);

					if(arrayStr[i] < arrayTempStr[i])
					{
						arrayCountStr[i]++;
					}

					arrayStr[i] = arrayTempStr[i];
				}
			}
			rset3.close();
        	pstmt3.close();

        	for(int i=0; i<totalPB; i++)
        	{	
        		System.out.println("TotalPB - date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);
        		fileOutput.println("TotalPB - date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);

        		if(arrayStr[i] == 0 && arrayCountStr[i] == 0  )
        		{
        		}
        		else if(arrayStr[i] > 0 && arrayCountStr[i] < 3)
        		{
        			SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
							"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
							pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
							(i+1) +"','false','N',"+arrayCountStr[i]+")";

					fileOutput.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
								"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
								pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
								(i+1) +"','false','N',"+arrayCountStr[i]+")");
					fileOutput.flush();

					statement.executeUpdate(SQLstatement);
        		}
        		else if(arrayStr[i] == 0 && arrayCountStr[i] < 3)
        		{	
        		}
        		else if(arrayStr[i] == 0 && arrayCountStr[i] >= 3)
        		{
        			SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
							"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
							pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
							(i+1) +"','false','Y',"+arrayCountStr[i]+")";
					fileOutput.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
								"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
								pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
								(i+1) +"','false','Y',"+arrayCountStr[i]+")");
					fileOutput.flush();

					statement.executeUpdate(SQLstatement);
        		}
        		else if(arrayStr[i] > 0 && arrayCountStr[i] >= 3)
        		{
        			SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
							"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
							pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
							(i+1) +"','false','Y',"+arrayCountStr[i]+")";
					fileOutput.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
								"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
								pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
								(i+1) +"','false','Y',"+arrayCountStr[i]+")");
					fileOutput.flush();

					statement.executeUpdate(SQLstatement);
        		}
        	}
				
			// previous comparison method - commented on 24/02/2009
			// this method does not take care the alarm clearance if it does not exist in the subsequent alarm log		
			/*PreparedStatement pstmt2 = connection.prepareStatement("SELECT distinct(PUSHBUTTON)"+
				"FROM ITPT_FTP_PBTODAY_TEMP_T "+
				"WHERE PBDATE='"+todayDate+"' "+
				"AND PBINTERSECNO='"+intersecNo+"' " +
				"AND PUSHBUTTON NOT IN ('0') " +
				"ORDER BY PUSHBUTTON ASC");
			fileOutput.println(new java.util.Date()+ " pstmt 2 : SELECT distinct(PUSHBUTTON) "+
					"FROM ITPT_FTP_PBTODAY_TEMP_T "+
					"WHERE PBDATE='"+todayDate+"' "+
					"AND PBINTERSECNO='"+intersecNo+"' " +
					"AND PUSHBUTTON NOT IN ('0') " +
					"ORDER BY PUSHBUTTON ASC");
			fileOutput.flush();
        	
        	ResultSet rset2 = pstmt2.executeQuery();
        	
        	while(rset2.next())
        	{
        		String pushButton = "";
        		boolean faultClr = true; 
        		String pbCurrent = "";
	        	String pbPrevious = "";
	        	String pbDate = "";
	        	String pbTime = "";
	        	String pbRegion = "";
	        	String pbIntNo = ""; 
	        	int count =0;  			
				
				pushButton=rset2.getString("PUSHBUTTON");
				
				fileOutput.println(new java.util.Date()+ " selected pushButton : " + pushButton);
				
				PreparedStatement pstmt3 = connection.prepareStatement("SELECT * "+
					"FROM ITPT_FTP_PBTODAY_TEMP_T "+
					"WHERE PBDATE='"+todayDate+"' "+
					"AND PBINTERSECNO='"+intersecNo+"' " +
					"AND PUSHBUTTON IN ('0','"+pushButton+"') " +
					"ORDER BY PBDATE,PBTIME,PUSHBUTTON ASC");
	        	ResultSet rset3 = pstmt3.executeQuery();
	        	
	        	while(rset3.next()){		        			      			
					
					pbCurrent=rset3.getString("PUSHBUTTON");
					pbDate=rset3.getString("PBDATE");
					pbTime=rset3.getString("PBTIME");
					pbRegion=rset3.getString("PBREGION");
					pbIntNo=rset3.getString("PBINTERSECNO");						
					
					fileOutput.println(new java.util.Date()+ " pbCurrent : " + pbCurrent + " : pbPrevious : "+pbPrevious);
				}

				if(pbCurrent.equalsIgnoreCase("0")){
					faultClr = true;
				}
				else{
					faultClr = false;
					
					if(!pbCurrent.equalsIgnoreCase(pbPrevious)){
						count++;
					}
				}						

					fileOutput.println(new java.util.Date()+ " Intersec number : "+pbIntNo+ " pbCurrent : "+pbCurrent);
					pbPrevious = pbCurrent;
					//fileOutput.println(new java.util.Date()+ " Intersec number : "+pbIntNo+ " pbCurrent : "+pbCurrent);
	        	}

	        	fileOutput.println(new java.util.Date()+ " Intersec number : "+pbIntNo+ " count : "+count);

	        	if(count >=3 || !faultClr){
	        		if(count >=3 ){
	        			isIntermittent = "Y";

	        		}
	        		else{
	        			isIntermittent = "N";
	        		}
	        		SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									pushButton+"','false','"+isIntermittent+"',"+count+")";
					fileOutput.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									pushButton+"','false','"+isIntermittent+"',"+count+")");
					fileOutput.flush();

					statement.executeUpdate(SQLstatement);
	        	}
        	}

        	rset2.close();
        	pstmt2.close();*/
		} //end while
		

		fileOutput.flush();
		fileOutput.close();
        rset.close();
        pstmt.close();
        statement.close();
	}
}