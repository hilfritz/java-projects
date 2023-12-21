package unit.test;

//import ITPTftpFiles;

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Properties;
import java.util.StringTokenizer;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class PBGMPTest extends TestCase 
{
	private Class classObj = null;

	private String serverName = "";
	private String portNumber = "";
	private String sid = "";
	private String DBusername = "";
	private String DBpassword="";
	private String encDbPassword = "";
	private String decDbPassword = "";

	private String GMP_PED_NO = "";
	private String IRS_PED_NO = "";
	private String GMP_IRS_THRESHOLD_OCCURENCE = "";

	public PBGMPTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(PBGMPTest.suite());
    }

	public static Test suite() 
	{
		 TestSuite suite = new TestSuite("Run all tests");
	     suite.addTest(new PBGMPTest("readFile") {
	     	protected void runTest() { readFile(); } 
	     });
	     return suite;
	}

	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("unit.test.PBGMPTest");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		}

		Properties pt = new Properties();
		try
		{
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");

			GMP_IRS_THRESHOLD_OCCURENCE = pt.getProperty("PTY_GMP_IRS_THRESHOLD_OCCURENCE");
			if (GMP_IRS_THRESHOLD_OCCURENCE == null || GMP_IRS_THRESHOLD_OCCURENCE.trim().length() <= 0)
			{
				GMP_IRS_THRESHOLD_OCCURENCE = "3";
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public void readFile()
	{
		try 
		{
			//yyyymmdd (Note: Month starts from zero for January) 
			Calendar cal = Calendar.getInstance();
			cal.set(2011, 5, 06); 

			//ITPTftpFiles.ITPTftpPB("C:\\UMH\\UMHINTF\\SCATS\\SCMS_201106\\SCMS20110606.txt", cal.getTime());
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		} 
	}

	public void extractGMP()
	{
		Connection connection = null;
		Statement statement = null;
		PrintWriter fileOutput = null;

		try
		{
			FileWriter file2 = new FileWriter("PBEventLogOutput.txt");
			fileOutput = new PrintWriter(file2);

			String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			System.out.println(url);
	        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        statement = connection.createStatement();

	        String SQLstatement = "";
	        String todayDate = "06-JUN-2011";
			int totalPB = 0;
			PreparedStatement pstmt = connection.prepareStatement("SELECT distinct (PBINTERSECNO) "+
					"FROM ITPT_FTP_PBTODAY_TEMP_T "+
					"WHERE PBDATE='"+todayDate+"' ");
			ResultSet rset = pstmt.executeQuery();
	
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
	
				PreparedStatement pstmt6 = connection.prepareStatement("select count(*) count from maximo.equipment "+
							"WHERE  SITEID='TLS' AND EQPT_TYP='PUSHBUTTON' "+
							"and location in (select location from maximo.locations where intersec_num='205')");
				ResultSet rset6 = pstmt6.executeQuery();
	
				if(rset6.next()){
					totalPB = rset6.getInt("count");
				}
	
				pstmt6.close();
				rset6.close();
	
				String prevGMPIntersecNum="";
				String prevGMPDate="";
				String prevGMPPushButton = "";
				String prevIRSIntersecNum="";
				String prevIRSDate="";
				String prevIRSPushButton = "";
				
				int gmpOccurrence = 0;
				int irsOccurrence = 0;
				boolean isGMPAlarmOpen = false;
				boolean isIRSAlarmOpen = false;
	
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

					boolean isGMP = false;
					boolean isIRS = false;

					for(int i=0;i<arrayTempStr.length;i++)
					{
						arrayTempStr[i] = 0;
					}
	
					while(stn01.hasMoreTokens())
					{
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
						
						NumberFormat nf = NumberFormat.getInstance();
						String detectorAlarm = nf.format(pbNo);

						PreparedStatement pstmt4 = connection.prepareStatement("SELECT LOCATION,DISABLED,HAS_DL FROM "+
								"MAXIMO.LOCATIONS "+
								"WHERE INTERSEC_NUM ='"+pbIntNo+"'");
						ResultSet rset4 = pstmt4.executeQuery();
						if(rset4.next())
						{
							String TSID = rset4.getString(1);
							String loc_disabled = rset4.getString(2);

							if("N".equalsIgnoreCase(loc_disabled))
							{
								String gmpEqNumAlarm =  TSID + "_GMP_" + detectorAlarm;
								String irsEqNumAlarm =  TSID + "_IRS_" + detectorAlarm;
		
								PreparedStatement pstmt5 = connection.prepareStatement("SELECT EQNUM, DISABLED  "+
									      "FROM MAXIMO.EQUIPMENT "+
									      "WHERE SITEID='TLS' AND UPPER(FUNTYPE) IN ('GMP', 'GREENMAN PLUS', 'IRS', 'INTELLIGENT ROAD STUD')");
								System.out.println("(PBalarmOpenLoop) SELECT EQNUM, DISABLED  "+
									      "FROM MAXIMO.EQUIPMENT "+
									      "WHERE SITEID='TLS' AND UPPER(FUNTYPE) IN ('GMP', 'GREENMAN PLUS', 'IRS', 'INTELLIGENT ROAD STUD')");
								
								ResultSet rset5 = pstmt5.executeQuery();
								if (rset5.next())
								{
									String eqnum = rset5.getString(1);
									String activeIndicator = rset5.getString(2);
								
									if(eqnum != null && eqnum.equalsIgnoreCase(gmpEqNumAlarm) && 
									   "N".equalsIgnoreCase(activeIndicator))
									{
										isGMP = true;
										GMP_PED_NO = Integer.toString(pbNo);
									}
									
									if(eqnum != null && eqnum.equalsIgnoreCase(irsEqNumAlarm) && 
									   "N".equalsIgnoreCase(activeIndicator))
									{
										isIRS = true;
										IRS_PED_NO = Integer.toString(pbNo);
									}
								}
								if (rset5 != null)
									rset5.close();
								if (pstmt5 != null)
									pstmt5.close();
							}
							//end loc_disabled
						}
					}
					System.out.println("isGMP = "+ isGMP + ", pbNo = "+ GMP_PED_NO);
					fileOutput.println("isGMP = "+ isGMP + ", pbNo = "+ GMP_PED_NO);
					System.out.println("isIRS = "+ isIRS + ", pbNo = "+ IRS_PED_NO);
					fileOutput.println("isIRS = "+ isIRS + ", pbNo = "+ IRS_PED_NO);

					for(int i=0; i < arrayTempStr.length; i++)
					{
		        		System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arrayTempStr[" + i + "]= "+ arrayTempStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);
		        		fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arrayTempStr[" + i + "]= "+ arrayTempStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);
		        		if (!isGMP && !isIRS)
						{
							if(arrayStr[i] < arrayTempStr[i])
							{
								arrayCountStr[i]++;
							}
	
							arrayStr[i] = arrayTempStr[i];
						}
					}
					
					if (isGMP)
					{
						System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a GMP");
						fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a GMP");
			        	if (prevGMPIntersecNum != null &&
			        		prevGMPDate != null &&
			        		prevGMPPushButton != null)
			        	{
			        		isGMPAlarmOpen = true;
			        		gmpOccurrence++;
			        		System.out.println("GMP occurrence = "+ gmpOccurrence);
			        		fileOutput.println("GMP occurrence = "+ gmpOccurrence);

			        		//GMP alarms occurred 3 times or more for the same traffic signal
			        		if (gmpOccurrence >= new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
			        		{
			        			fileOutput.println("Create record for GMP on PBCREATE table.");
			        			if(arrayStr[Integer.parseInt(GMP_PED_NO)-1] < arrayTempStr[Integer.parseInt(GMP_PED_NO)-1])
								{
									arrayCountStr[Integer.parseInt(GMP_PED_NO)-1]++;
								}
			        			arrayStr[Integer.parseInt(GMP_PED_NO)-1] = Integer.parseInt(GMP_PED_NO);
			        		}
			        	}
					}
					
					if (isIRS)
					{
						System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a IRS");
						fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a IRS");
			        	if (prevIRSIntersecNum != null &&
			        		prevIRSDate != null &&
			        		prevIRSPushButton != null)
			        	{
			        		isIRSAlarmOpen = true;
			        		irsOccurrence++;
			        		System.out.println("IRS occurrence = "+ irsOccurrence);
			        		fileOutput.println("IRS occurrence = "+ irsOccurrence);

			        		//IRS alarms occurred 3 times or more for the same traffic signal
			        		if (irsOccurrence >= new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
			        		{
			        			fileOutput.println("Create record for IRS on PBCREATE table.");
			        			if(arrayStr[Integer.parseInt(IRS_PED_NO)-1] < arrayTempStr[Integer.parseInt(IRS_PED_NO)-1])
								{
									arrayCountStr[Integer.parseInt(IRS_PED_NO)-1]++;
								}
			        			arrayStr[Integer.parseInt(IRS_PED_NO)-1] = Integer.parseInt(IRS_PED_NO);
			        		}
			        	}
					}

					//check for alarm close
					if (!isGMP && !isIRS)
					{
						if (gmpOccurrence > 0 && gmpOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
		        		{
							isGMPAlarmOpen = false;
		        		}
						else if (irsOccurrence > 0 && irsOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
		        		{
							isIRSAlarmOpen = false;
		        		}
					}

					prevGMPIntersecNum = pbIntNo;
					prevGMPDate = pbDate;
					prevGMPPushButton = pbCurrent;
					
					prevIRSIntersecNum = pbIntNo;
					prevIRSDate = pbDate;
					prevIRSPushButton = pbCurrent;
				}

				rset3.close();
	        	pstmt3.close();

	        	System.out.println("isGMPAlarmOpen = "+ isGMPAlarmOpen);
        		fileOutput.println("isGMPAlarmOpen = "+ isGMPAlarmOpen);
	        	//A GMP or IRS alarm occurred and has not been cleared within the day
	        	if (isGMPAlarmOpen && gmpOccurrence > 0 && gmpOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
	    		{
	        		System.out.println("Found GMP occurrence["+gmpOccurrence+"] and alarm is not close.");
	        		fileOutput.println("Found GMP occurrence["+gmpOccurrence+"] and alarm is not close.");

	        		if(arrayStr[Integer.parseInt(GMP_PED_NO)-1] < arrayTempStr[Integer.parseInt(GMP_PED_NO)-1])
					{
						arrayCountStr[Integer.parseInt(GMP_PED_NO)-1]++;
					}
	    			arrayStr[Integer.parseInt(GMP_PED_NO)-1] = Integer.parseInt(GMP_PED_NO);
	    		}

	        	System.out.println("isIRSAlarmOpen = "+ isIRSAlarmOpen);
        		fileOutput.println("isIRSAlarmOpen = "+ isIRSAlarmOpen);
	        	if (isIRSAlarmOpen && irsOccurrence > 0 && irsOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
	    		{
	        		System.out.println("Found IRS occurrence["+irsOccurrence+"] and alarm is not close.");
	        		fileOutput.println("Found IRS occurrence["+irsOccurrence+"] and alarm is not close.");

					if(arrayStr[Integer.parseInt(IRS_PED_NO)-1] < arrayTempStr[Integer.parseInt(IRS_PED_NO)-1])
					{
						arrayCountStr[Integer.parseInt(IRS_PED_NO)-1]++;
					}
	    			arrayStr[Integer.parseInt(IRS_PED_NO)-1] = Integer.parseInt(IRS_PED_NO);
	    		}

	        	isGMPAlarmOpen = false;
	        	isIRSAlarmOpen = false;

	        	for(int i=0; i < totalPB; i++)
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
	
						System.out.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									(i+1) +"','false','N',"+arrayCountStr[i]+")");
	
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
	        			System.out.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									(i+1) +"','false','Y',"+arrayCountStr[i]+")");
	
						statement.executeUpdate(SQLstatement);
	        		}
	        		else if(arrayStr[i] > 0 && arrayCountStr[i] >= 3)
	        		{
	        			SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
								"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
								pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
								(i+1) +"','false','Y',"+arrayCountStr[i]+")";
	        			System.out.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									(i+1) +"','false','Y',"+arrayCountStr[i]+")");
	
						statement.executeUpdate(SQLstatement);
	        		}
	        	}
			}

			if (rset != null)
				rset.close();
			
			if (pstmt != null)
				pstmt.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				if (statement != null)
					statement.close();

				if (connection != null)
					connection.close();
				
				fileOutput.flush();
				fileOutput.close();
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
		}
	}

	/*public void extractGMP()
	{
		Connection connection = null;
		Statement statement = null;
		PrintWriter fileOutput = null;

		try
		{
			FileWriter file2 = new FileWriter("PBEventLogOutput.txt");
			fileOutput = new PrintWriter(file2);

			String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			System.out.println(url);
	        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        statement = connection.createStatement();

	        String SQLstatement = "";
	        String todayDate = "06-JUN-2011";
			int totalPB = 0;
			PreparedStatement pstmt = connection.prepareStatement("SELECT distinct (PBINTERSECNO) "+
					"FROM ITPT_FTP_PBTODAY_TEMP_T "+
					"WHERE PBDATE='"+todayDate+"' ");
			ResultSet rset = pstmt.executeQuery();
	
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
	
				PreparedStatement pstmt6 = connection.prepareStatement("select count(*) count from maximo.equipment "+
							"WHERE  SITEID='TLS' AND EQPT_TYP='PUSHBUTTON' "+
							"and location in (select location from maximo.locations where intersec_num='205')");
				ResultSet rset6 = pstmt6.executeQuery();
	
				if(rset6.next()){
					totalPB = rset6.getInt("count");
				}
	
				pstmt6.close();
				rset6.close();
	
				String prevGMPIntersecNum="";
				String prevGMPDate="";
				String prevGMPPushButton = "";
				String prevIRSIntersecNum="";
				String prevIRSDate="";
				String prevIRSPushButton = "";
				
				int gmpOccurrence = 0;
				int irsOccurrence = 0;
				boolean isGMPAlarmOpen = false;
				boolean isIRSAlarmOpen = false;
	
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
	
					boolean isGMP = false;
					boolean isIRS = false;
					for(int i=0; i < arrayTempStr.length; i++)
					{
		        		System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arrayTempStr[" + i + "]= "+ arrayTempStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);
		        		fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+ pbIntNo +"] arraystr[" + i +"]= " + arrayStr[i] + " arrayTempStr[" + i + "]= "+ arrayTempStr[i] + " arraycountstr["+i+"]=" + arrayCountStr[i]);
						if (GMP_PED_NO != null && Integer.parseInt(GMP_PED_NO) == arrayTempStr[i])
						{
							isGMP = true;
						}
						else if (IRS_PED_NO != null && Integer.parseInt(IRS_PED_NO) == arrayTempStr[i])
						{
							isIRS = true;
						}
						else
						{
							if(arrayStr[i] < arrayTempStr[i])
							{
								arrayCountStr[i]++;
							}
	
							arrayStr[i] = arrayTempStr[i];
						}
					}
					
					boolean canCreateWO = false;
					if (isGMP)
					{
						System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a GMP");
						fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a GMP");
			        	if (prevGMPIntersecNum != null && prevGMPIntersecNum.trim().length() > 0 &&
			        		prevGMPDate != null && prevGMPDate.trim().length() > 0 &&
			        		prevGMPPushButton != null && prevGMPPushButton.trim().length() > 0)
			        	{
			        		isGMPAlarmOpen = true;
			        		gmpOccurrence++;
			        		System.out.println("GMP occurrence = "+ gmpOccurrence);
			        		fileOutput.println("GMP occurrence = "+ gmpOccurrence);

			        		//GMP alarms occurred 3 times or more for the same traffic signal
			        		if (gmpOccurrence >= new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
			        		{
			        			fileOutput.println("Create record for GMP on PBCREATE table.");
			        			if(arrayStr[Integer.parseInt(GMP_PED_NO)-1] < arrayTempStr[Integer.parseInt(GMP_PED_NO)-1])
								{
									arrayCountStr[Integer.parseInt(GMP_PED_NO)-1]++;
								}
			        			arrayStr[Integer.parseInt(GMP_PED_NO)-1] = Integer.parseInt(GMP_PED_NO);
			        		}
			        	}
					}
					
					if (isIRS)
					{
						System.out.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a IRS");
						fileOutput.println("date["+pbDate+"] time["+pbTime+"] intersecNo["+pbIntNo+"] - It's a IRS");
			        	if (prevIRSIntersecNum != null && prevIRSIntersecNum.trim().length() > 0 &&
			        		prevIRSDate != null && prevIRSDate.trim().length() > 0 &&
			        		prevIRSPushButton != null && prevIRSPushButton.trim().length() > 0)
			        	{
			        		isIRSAlarmOpen = true;
			        		irsOccurrence++;
			        		System.out.println("IRS occurrence = "+ irsOccurrence);
			        		fileOutput.println("IRS occurrence = "+ irsOccurrence);

			        		//IRS alarms occurred 3 times or more for the same traffic signal
			        		if (irsOccurrence >= new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
			        		{
			        			fileOutput.println("Create record for IRS on PBCREATE table.");
			        			if(arrayStr[Integer.parseInt(IRS_PED_NO)-1] < arrayTempStr[Integer.parseInt(IRS_PED_NO)-1])
								{
									arrayCountStr[Integer.parseInt(IRS_PED_NO)-1]++;
								}
			        			arrayStr[Integer.parseInt(IRS_PED_NO)-1] = Integer.parseInt(IRS_PED_NO);
			        		}
			        	}
					}

					//check for alarm close
					if (!isGMP && !isIRS)
					{
						if (gmpOccurrence > 0 && gmpOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
		        		{
							isGMPAlarmOpen = false;
		        		}
						else if (irsOccurrence > 0 && irsOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
		        		{
							isIRSAlarmOpen = false;
		        		}
					}

					prevGMPIntersecNum = pbIntNo;
					prevGMPDate = pbDate;
					prevGMPPushButton = pbCurrent;
					
					prevIRSIntersecNum = pbIntNo;
					prevIRSDate = pbDate;
					prevIRSPushButton = pbCurrent;
				}

				rset3.close();
	        	pstmt3.close();

	        	System.out.println("isGMPAlarmOpen = "+ isGMPAlarmOpen);
        		fileOutput.println("isGMPAlarmOpen = "+ isGMPAlarmOpen);
	        	//A GMP or IRS alarm occurred and has not been cleared within the day
	        	if (isGMPAlarmOpen && gmpOccurrence > 0 && gmpOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
	    		{
	        		System.out.println("Found GMP occurrence["+gmpOccurrence+"] and alarm is not close.");
	        		fileOutput.println("Found GMP occurrence["+gmpOccurrence+"] and alarm is not close.");

	        		if(arrayStr[Integer.parseInt(GMP_PED_NO)-1] < arrayTempStr[Integer.parseInt(GMP_PED_NO)-1])
					{
						arrayCountStr[Integer.parseInt(GMP_PED_NO)-1]++;
					}
	    			arrayStr[Integer.parseInt(GMP_PED_NO)-1] = Integer.parseInt(GMP_PED_NO);
	    		}

	        	System.out.println("isIRSAlarmOpen = "+ isIRSAlarmOpen);
        		fileOutput.println("isIRSAlarmOpen = "+ isIRSAlarmOpen);
	        	if (isIRSAlarmOpen && irsOccurrence > 0 && irsOccurrence < new Integer(GMP_IRS_THRESHOLD_OCCURENCE).intValue())
	    		{
	        		System.out.println("Found IRS occurrence["+irsOccurrence+"] and alarm is not close.");
	        		fileOutput.println("Found IRS occurrence["+irsOccurrence+"] and alarm is not close.");

					if(arrayStr[Integer.parseInt(IRS_PED_NO)-1] < arrayTempStr[Integer.parseInt(IRS_PED_NO)-1])
					{
						arrayCountStr[Integer.parseInt(IRS_PED_NO)-1]++;
					}
	    			arrayStr[Integer.parseInt(IRS_PED_NO)-1] = Integer.parseInt(IRS_PED_NO);
	    		}

	        	isGMPAlarmOpen = false;
	        	isIRSAlarmOpen = false;

	        	for(int i=0; i < totalPB; i++)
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
	
						System.out.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									(i+1) +"','false','N',"+arrayCountStr[i]+")");
	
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
	        			System.out.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									(i+1) +"','false','Y',"+arrayCountStr[i]+")");
	
						statement.executeUpdate(SQLstatement);
	        		}
	        		else if(arrayStr[i] > 0 && arrayCountStr[i] >= 3)
	        		{
	        			SQLstatement = "INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
								"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
								pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
								(i+1) +"','false','Y',"+arrayCountStr[i]+")";
	        			System.out.println(new java.util.Date()+ " insert stmt : INSERT INTO ITPT_FTP_PBCREATE_TEMP_T (PBDATE,PBTIME,PBREGION,PBINTERSECNO,"+
									"PUSHBUTTON,PROCESSEDOK,ISINTERMITTENT,FAULTCOUNT) VALUES('"+ pbDate+"','"+
									pbTime+"','"+pbRegion+"','"+pbIntNo+"','"+
									(i+1) +"','false','Y',"+arrayCountStr[i]+")");
	
						statement.executeUpdate(SQLstatement);
	        		}
	        	}
			}

			if (rset != null)
				rset.close();
			
			if (pstmt != null)
				pstmt.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				if (statement != null)
					statement.close();

				if (connection != null)
					connection.close();
				
				fileOutput.flush();
				fileOutput.close();
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
		}
	}*/
	
	private int checkOccurrence(PrintWriter fileOutput, Connection connection, String region, String intersecNum, String pushButton, String pbDate ) throws Exception
    {
		int totalWonum = 1;

		if (GMP_PED_NO.equals(pushButton))
		{
			System.out.println("Check occurrence for GMP.");
			fileOutput.println("Check occurrence for GMP.");
		}
		else if (IRS_PED_NO.equals(pushButton))
		{
			System.out.println("Check occurrence for IRS.");
			fileOutput.println("Check occurrence for IRS.");
		}

		//Checks if there is already a workorder been created within the selection criteria date range
		StringBuffer SQLStatement3 = new StringBuffer("SELECT COUNT(WOID) FROM UMHINTERFACE.ITPT_FTP_PBCREATE_TEMP_T WHERE ");
		SQLStatement3.append("PUSHBUTTON='"+pushButton.trim()+"' ");
		SQLStatement3.append("AND WOID IS NOT NULL ");
		SQLStatement3.append("AND PBREGION = '"+ region +"' ");
		SQLStatement3.append("AND PBINTERSECNO = '"+ intersecNum +"' ");
		SQLStatement3.append("AND PBDATE = '"+pbDate+"'");
		PreparedStatement pstmt3 = connection.prepareStatement(SQLStatement3.toString());
		fileOutput.println("CheckOccurrence SQL = "+ SQLStatement3.toString());
		ResultSet rs3 = pstmt3.executeQuery();
		if (rs3.next())
		{
			totalWonum = rs3.getInt(1);
		}

		if (rs3 != null)
			rs3.close();
		if (pstmt3 != null)
			pstmt3.close();

		System.out.println("totalWonum = "+ totalWonum);

		return totalWonum;
	}
}
