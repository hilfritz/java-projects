import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;

import org.apache.regexp.RE;

public class SCMSFaultBatchFiles 
{
	public static void main(String[] args)
	{
		if (args != null && args.length > 0)
		{
			String filename = args[0];

			SCMSFaultBatchFiles scmsFaultBatch = new SCMSFaultBatchFiles();
			scmsFaultBatch.processSCATSFile(filename);
		}
	}
	
	public void processSCATSFile(String filename)
	{
		Connection connection = null;
		Statement statement = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		Properties pt = new Properties();

		String faultTypes = "PL,LF";
		FileReader file = null;
		BufferedReader fileInput = null;
		Hashtable sites = new Hashtable();
		
		try
		{
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
	
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");

	 		//just for test
	 		//dirLog = "C:\\UMH\\UMHINTF\\SCATS\\SCMS_201012\\";

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");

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
			FileWriter fileScms = new FileWriter(dirLog+"SCMSFaultBatch"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(fileScms);	

			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			String currentDate = sdf.format(new Date());

			String foldername = ".//ITPT_FTP_LOG/";
			String folderfilename = filename;
			folderfilename = foldername.concat(filename);

			//just for testing
			//foldername = "C:\\UMH\\UMHINTF\\SCATS\\SCMS_201106\\";
			//filename = "SCMS20110602.txt";

			// Open the file
			file = new FileReader(folderfilename);
			fileInput = new BufferedReader(file);

			// Connect to ITPT_FTP_SCMS_FAULT_TEMP_T database table
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decDbPassword);

	        String SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        statement = connection.createStatement();
	    	statement.executeUpdate(SQLstatement);
	    	statement.close();

	    	fileOutput.println("Processing "+filename+" file on "+ currentDate + ".");

			String text = new String();
	        StringBuffer debugMessage = null;
	        while((text = fileInput.readLine())!= null)
			{
				debugMessage = new StringBuffer();

				RE r = new RE("RC([:digit:]*)[:space:]*([:digit:][:digit:]+) ");
	    		boolean matched = r.match(text.trim());
	    		if (matched)
	    		{
	    			String sourceName = "";
	    			String siteName = "";
	    			String faultDate = "";
	    			String faultTime = "";
	    			StringBuffer sb = new StringBuffer();

					//Iterate with spaces
					int tokenIdx = 1;
					StringTokenizer stspace = new StringTokenizer(text, " ");
					while(stspace.hasMoreTokens())
					{
						//Date
						if (tokenIdx == 1)
						{
							faultDate = stspace.nextToken();
							tokenIdx++;

							System.out.print("Date["+ faultDate +"] ");
							debugMessage.append("Date["+ faultDate+"] ");
						}
						//Time
						else if (tokenIdx == 2)
						{
							faultTime = stspace.nextToken();
							tokenIdx++;

							System.out.print("Time["+ faultTime +"] ");
							debugMessage.append("Time["+ faultTime +"] ");
						}
						//Source
						else if (tokenIdx == 3)
						{
							sourceName = stspace.nextToken();
							tokenIdx++;

							System.out.print("Source["+ sourceName +"] ");
							debugMessage.append("Source["+ sourceName +"] ");
						}
						//Site
						else if (tokenIdx == 4)
						{
							siteName = stspace.nextToken();
							tokenIdx++;

							System.out.print("Site["+ siteName +"] ");
							debugMessage.append("Site["+ siteName +"] ");
						}
						else
						{
							if (sb.length() > 0)
							{
								sb.append(" ");
							}
							sb.append(stspace.nextToken());
						}
					}

					String lastLine = sb.toString();
					System.out.print("LastLine["+ lastLine+"] ");
					System.out.println("");

					fileOutput.println(debugMessage);
					fileOutput.println("LastLine["+ lastLine+"] ");

					String strCode = "";
					int lastFoundSpaceIdx =  lastLine.lastIndexOf(" ");
					if (lastLine != null && lastFoundSpaceIdx != -1)
					{
						strCode = lastLine.substring(lastFoundSpaceIdx+1, lastLine.length());
						System.out.println("found String = "+ strCode);
						fileOutput.println("found String = "+ strCode);
					}

					List faultTypeList = new ArrayList();
					StringTokenizer faultToken = new StringTokenizer(faultTypes, ",");
					while (faultToken.hasMoreTokens())
					{
						faultTypeList.add(faultToken.nextToken().trim());
					}

					boolean faultTypePattern = false;
					for(int i = 0; i < faultTypeList.size(); i++)
					{
						if (lastLine.startsWith(faultTypeList.get(i).toString()))
							faultTypePattern = true;
					}

					//System.out.println("LF index = "+ lastLine.toString().indexOf("LF"));
					//System.out.println("LF code index = "+ lastLine.toString().indexOf(LFCode));
					//System.out.println("LFStatus = "+ LFStatus);
					if (faultTypePattern)
					{
						System.out.println("sourceName = "+ (sourceName+siteName));
						fileOutput.println("sourceName = "+ (sourceName+siteName));

						if (!sites.containsKey(sourceName+siteName))
						{
							sites.put(sourceName+siteName, new TLSStatus());
						}

						TLSStatus tlsStatus = (TLSStatus) sites.get(sourceName+siteName);

						if (lastLine.startsWith("LF"))
						{
							int seqNo = 0;

							//Alarm Open
							if (!tlsStatus.getLFStatus() && 
								strCode != null && 
								lastLine.toString().indexOf(tlsStatus.getLFCode()) == -1)
							{
								StringTokenizer st = new StringTokenizer(strCode, ":");
								while(st.hasMoreTokens())
								{
									tlsStatus.setLFCode(st.nextToken());
								}
								tlsStatus.setLFStatus(true);
								System.out.println("----> Alarm Open for LF");
								fileOutput.println("Alarm Open for LF");

								seqNo = getSeqNo(connection);
								tlsStatus.setLFSeqNo(seqNo);

								SQLstatement = "INSERT INTO UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T (SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME, WONUM, PROCESSEDOK) ";
								SQLstatement += "VALUES("+seqNo+",'"+faultDate+"','"+faultTime+"','"+sourceName+"','"+siteName+"','LF','OPEN','','','', 'false')";

								System.out.println("SQL Alarm Open for LF = "+ SQLstatement);
								fileOutput.println("SQL Alarm Open for LF = "+ SQLstatement);

						        statement = connection.createStatement();
						    	statement.executeUpdate(SQLstatement);
						    	statement.close();
							}

							//Alarm Close
							if (tlsStatus.getLFStatus() && lastLine.endsWith("0"))
							{
								seqNo = tlsStatus.getLFSeqNo();

								tlsStatus.setLFStatus(false);
								tlsStatus.setLFCode("@@");
								System.out.println("----> Alarm Close for LF");
								fileOutput.println("Alarm Close for LF");

								//remove the close alarm to save up the memory heap
								if (sites.containsKey(sourceName+siteName))
								{
									sites.remove(sourceName+siteName);
								}

								SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET SCMS_STATUS = 'CLOSE', SCMS_RESOLVEDATE = '"+faultDate+"', SCMS_RESOLVETIME = '"+faultTime+"' ";
								SQLstatement += "WHERE SCMS_SEQ = " + seqNo;

								System.out.println("SQL Alarm Close for LF = "+ SQLstatement);
								fileOutput.println("SQL Alarm Close for LF = "+ SQLstatement);

						        statement = connection.createStatement();
						    	statement.executeUpdate(SQLstatement);
						    	statement.close();
							}
						}
						
						if (lastLine.startsWith("PL"))
						{
							boolean canInsert = false;
							boolean canUpdate = false;
							String faultType = "";
							int seqNo = 0;

							//Alarm Open
							if (!tlsStatus.getWDStatus() && strCode.indexOf("WD") != -1)
							{
								seqNo = getSeqNo(connection);
								tlsStatus.setWDSeqNo(seqNo);
								
								faultType = "WD";
								tlsStatus.setWDStatus(true);
								canInsert = true;

								System.out.println("----> Alarm Open for WD");
								fileOutput.println("Alarm Open for WD");
							}
							if (!tlsStatus.getBOStatus() && strCode.indexOf("BO") != -1)
							{
								seqNo = getSeqNo(connection);
								tlsStatus.setBOSeqNo(seqNo);

								faultType = "BO";
								tlsStatus.setBOStatus(true);
								canInsert = true;

								System.out.println("----> Alarm Open for BO");
								fileOutput.println("Alarm Open for BO");
							}
							if (!tlsStatus.getFYStatus() && strCode.indexOf("FY") != -1)
							{
								seqNo = getSeqNo(connection);
								tlsStatus.setFYSeqNo(seqNo);

								faultType = "FY";
								tlsStatus.setFYStatus(true);
								canInsert = true;

								System.out.println("----> Alarm Open for FY");
								fileOutput.println("Alarm Open for FY");
                            }

							if (canInsert)
							{
								SQLstatement = "INSERT INTO UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T (SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME, WONUM, PROCESSEDOK) ";
								SQLstatement += "VALUES("+seqNo+",'"+faultDate+"','"+faultTime+"','"+sourceName+"','"+siteName+"','"+faultType+"','OPEN','','','', 'false')";
								
								System.out.println("SQL Alarm Open = "+ SQLstatement);
								fileOutput.println("SQL Alarm Open = "+ SQLstatement);

						        statement = connection.createStatement();
						    	statement.executeUpdate(SQLstatement);
						    	statement.close();
							}

							seqNo = 0;
							//Alarm Close
							if (tlsStatus.getWDStatus() && strCode.indexOf("WD") == -1)
							{
								seqNo = tlsStatus.getWDSeqNo();
								tlsStatus.setWDStatus(false);
								canUpdate = true;

								System.out.println("----> Alarm Close for WD");
								fileOutput.println("Alarm Close for WD");
							}
							if (tlsStatus.getBOStatus() && strCode.indexOf("BO") == -1)
							{
								seqNo = tlsStatus.getBOSeqNo();
								tlsStatus.setBOStatus(false);
								canUpdate = true;

								System.out.println("----> Alarm Close for BO");
								fileOutput.println("Alarm Close for BO");
							}
							if (tlsStatus.getFYStatus() && strCode.indexOf("FY") == -1)
							{
								seqNo = tlsStatus.getFYSeqNo();
								tlsStatus.setFYStatus(false);
								canUpdate = true;

								System.out.println("----> Alarm Close for FY");
								fileOutput.println("Alarm Close for FY");
							}
							
							if (canUpdate)
							{
								//remove the close alarm to save up the memory heap
								if (sites.containsKey(sourceName+siteName))
								{
									sites.remove(sourceName+siteName);
								}

								SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET SCMS_STATUS = 'CLOSE', SCMS_RESOLVEDATE = '"+faultDate+"', SCMS_RESOLVETIME = '"+faultTime+"' ";
								SQLstatement += "WHERE SCMS_SEQ = " + seqNo;

								System.out.println("SQL Alarm Close = "+ SQLstatement);
								fileOutput.println("SQL Alarm Close = "+ SQLstatement);

						        statement = connection.createStatement();
						    	statement.executeUpdate(SQLstatement);
						    	statement.close();
							}
						}

						sites.put(sourceName+siteName, tlsStatus);
					}
					System.out.println("===========================================================");
					fileOutput.println("===========================================================");
	    		}
			}
	        
	        fileOutput.println();
	        fileOutput.close();
		}
		catch(Exception e)
		{
			System.out.println("Encountered Exception = "+ e);
			
			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//SCMSFaultBatchFilesErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println("(SCMSFaultBatchFiles) IOException error = "+ ioe);
			}
		}
		finally
		{
			try
			{
				if (statement != null)
					statement.close();

				if (connection != null)
					connection.close();

				if (file != null)
					file.close();
	
				if (fileInput != null)
					fileInput.close();
			}
			catch(IOException e)
			{
				System.out.println("Encountered IOException upon closing the file = "+ e);
			}
			catch(SQLException e)
			{
				System.out.println("Encountered SQLException upon closing the statement = "+ e);
			}
		}
	}
	
	private int getSeqNo(Connection conn)
		throws SQLException
	{
		PreparedStatement pstmt = conn.prepareStatement("SELECT SCMSFAULTSEQ.NEXTVAL FROM DUAL");
		ResultSet rset = pstmt.executeQuery();
		rset.next();

		int result = rset.getInt(1);
		
		rset.close();
		pstmt.close();

		return result;
	}

	private class TLSStatus
	{
		private boolean LFStatus = false;
		private boolean WDStatus = false;
		private boolean BOStatus = false;
		private boolean FYStatus = false;
		private String LFCode = "@@";
		
		private int LFSeqNo = 0;
		private int WDSeqNo = 0;
		private int BOSeqNo = 0;
		private int FYSeqNo = 0;

		public boolean getLFStatus() {
			return this.LFStatus;
		}
		public void setLFStatus(boolean lFStatus) {
			this.LFStatus = lFStatus;
		}
		public boolean getWDStatus() {
			return this.WDStatus;
		}
		public void setWDStatus(boolean wDStatus) {
			this.WDStatus = wDStatus;
		}
		public boolean getBOStatus() {
			return this.BOStatus;
		}
		public void setBOStatus(boolean bOStatus) {
			this.BOStatus = bOStatus;
		}
		public boolean getFYStatus() {
			return this.FYStatus;
		}
		public void setFYStatus(boolean fYStatus) {
			this.FYStatus = fYStatus;
		}
		public String getLFCode() {
			return this.LFCode;
		}
		public void setLFCode(String lFCode) {
			this.LFCode = lFCode;
		}
		public int getLFSeqNo() {
			return this.LFSeqNo;
		}
		public void setLFSeqNo(int lFSeqNo) {
			this.LFSeqNo = lFSeqNo;
		}
		public int getWDSeqNo() {
			return this.WDSeqNo;
		}
		public void setWDSeqNo(int wDSeqNo) {
			this.WDSeqNo = wDSeqNo;
		}
		public int getBOSeqNo() {
			return this.BOSeqNo;
		}
		public void setBOSeqNo(int bOSeqNo) {
			this.BOSeqNo = bOSeqNo;
		}
		public int getFYSeqNo() {
			return this.FYSeqNo;
		}
		public void setFYSeqNo(int fYSeqNo) {
			this.FYSeqNo = fYSeqNo;
		}
	}
}
