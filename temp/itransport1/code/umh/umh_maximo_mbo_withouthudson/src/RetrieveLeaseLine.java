import java.sql.*;
import java.util.Properties;
import java.util.Date;
import java.util.StringTokenizer;
import java.io.*;
import java.text.*;

public class RetrieveLeaseLine
{
	public static void main(String [] args)
	{
		Connection connectionSS = null;
		Connection connectionUMH = null;

 		String SS_serverName = new String();
 		String SS_portNumber = new String();
 		String SS_sid = new String();
 		String SS_DBusername = new String();
 		//String SS_DBpassword=new String();
 		String encSSPassword = new String();
		String decSSPassword = new String();
		
  		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encPassword = new String();
		String decPassword = new String();

 		String maximoRoot = args[0];
 
 		String umhProp = args[0]+"umh.properties";

		System.out.println(umhProp);
		String dirLog = new String();
		try
		{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			SS_serverName = pt.getProperty("PTY_SS_DBSERVERNAME");
	 		SS_portNumber = pt.getProperty("PTY_SS_DBPORTNUMBER");
	 		SS_sid = pt.getProperty("PTY_SS_DBSID");
	 		SS_DBusername = pt.getProperty("PTY_SS_DBUSERNAME");
	 		//SS_DBpassword=pt.getProperty("PTY_SS_DBPASSWORD");
	 		encSSPassword=pt.getProperty("PTY_ENCSSDBLOGIN");
	 		byte[] decSS = new sun.misc.BASE64Decoder().decodeBuffer(encSSPassword);
			decSSPassword = new String(decSS, "UTF8");
			
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}

		try
		{
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the STAGING SERVER database
	        String urlSS = "jdbc:oracle:thin:@" + SS_serverName.trim() + ":" + SS_portNumber.trim() + ":" + SS_sid.trim();
	        System.out.println(urlSS);
	        connectionSS = DriverManager.getConnection(urlSS, SS_DBusername.trim(), decSSPassword.trim());
	        Statement statementSS = connectionSS.createStatement();
	        PreparedStatement pstmtSS = null;
	        String SQLstatementSS = new String();

	        // Create a connection to the UMH DATABASE SERVER database
	        String urlUMH = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connectionUMH = DriverManager.getConnection(urlUMH, DBusername, decPassword);
	        Statement statementUMH = connectionUMH.createStatement();
	        PreparedStatement pstmtUMH = null;
	        String SQLstatementUMH = new String();

	        /*
	         *	Get the Last Updated Time from ITPT_Leaseline_LastUpdTime
	         */
	        pstmtSS = connectionSS.prepareStatement("SELECT * FROM ITPT_LEASELINE_LASTUPDTIME");
	        ResultSet rsetSS = pstmtSS.executeQuery();
	        rsetSS.next();
	        String LLLastUpdTimeSS = rsetSS.getString(1);

	        /*
	         *	Get the Last Updated Time from ITPT_LL_Leaseline_LastUpdTime_Temp_T
	         */
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM ITPT_LL_LASTUPDTIME_TEMP_T");
	        ResultSet rsetUMH = pstmtUMH.executeQuery();	        
	        rsetUMH.next();
	        String LLLastUpdTimeUMH = rsetUMH.getString(1);

	        /*
	         *	Compare LLLastUpdTimeUMH with LLLastUpdTimeSS.
	         *	If LLLastUpdTimeSS > LLLastUpdTimeUMH, it is the updated information
	         *	in Staging Server.
	         */
	        if(LLLastUpdTimeSS.compareToIgnoreCase(LLLastUpdTimeUMH)>0 )
	        {
	        	System.out.println("LEASELINE :UPDATING UMH");
		        /*
		         *	Delete all the contents in table
		         *	ITPT_LL_LineNum_Temp_T, ITPT_LL_RegCompNum_Temp_T, ITPT_LL_LocName_Temp_T,
		         *	ITPT_LL_CtrlBoxNum_Temp_T, ITPT_LL_Leaseline_LastUpdTime_Temp_T
		         */

		        SQLstatementUMH = "DELETE FROM ITPT_LL_LINENUM_TEMP_T";
		        statementUMH.executeUpdate(SQLstatementUMH);

		        System.out.println("UPDATING UMH ITPT_LL_LINENUM_TEMP_T");

		        SQLstatementUMH = "DELETE FROM ITPT_LL_REGCOMPNUM_TEMP_T";
	        	statementUMH.executeUpdate(SQLstatementUMH);

	        	System.out.println("UPDATING UMH ITPT_LL_REGCOMPNUM_TEMP_T");

	        	SQLstatementUMH = "DELETE FROM ITPT_LL_LOCNAME_TEMP_T";
	        	statementUMH.executeUpdate(SQLstatementUMH);

	        	System.out.println("UPDATING UMH ITPT_LL_LOCNAME_TEMP_T");

	        	SQLstatementUMH = "DELETE FROM ITPT_LL_CTRLBOXNUM_TEMP_T";
		        statementUMH.executeUpdate(SQLstatementUMH);

		        //System.out.println("UPDATING UMH ITPT_LL_CTRLBOXNUM_TEMP_T");

		        SQLstatementUMH = "DELETE FROM ITPT_LL_LASTUPDTIME_TEMP_T";
	        	statementUMH.executeUpdate(SQLstatementUMH);

	        	/*
	        	 *	Update ITPT_LL_LEASELINE_LASTUPDTIME_TEMP_T
	        	 */
	        	SQLstatementUMH = "INSERT INTO ITPT_LL_LASTUPDTIME_TEMP_T VALUES('"+
	        				LLLastUpdTimeSS
	        				+"')";
	        	statementUMH.executeUpdate(SQLstatementUMH);

	        	System.out.println("Update ITPT_LL_LASTUPDTIME_TEMP_T");
			
	        	/*
	        	 *	Update ITPT_LL_LINENUM_TEMP_T
	        	 */
	        	 pstmtSS = connectionSS.prepareStatement("SELECT * FROM ITPT_LINENUM");
	        	 rsetSS = pstmtSS.executeQuery();

	        	 System.out.println("Update ITPT_LL_LINENUM_TEMP_T");

	        	 while(rsetSS.next())
	        	 {
	        	 	String SiteID = rsetSS.getString(1).trim();
	        	 	String LineNum = rsetSS.getString(2);

	        	 	if(LineNum!=null && !LineNum.equalsIgnoreCase(""))
	        	 	{
	        	 		LineNum = LineNum.trim();
	        	 	}

	        	 	SQLstatementUMH="INSERT INTO ITPT_LL_LINENUM_TEMP_T VALUES('"+
	        	 				SiteID+"','"+LineNum+"')";
	        	 	//System.out.println(SQLstatementUMH);
	        	 	statementUMH.executeUpdate(SQLstatementUMH);
	        	 }
	        	 rsetSS.close();
	        	 pstmtSS.close();

	        	 /*
	        	  *	Update ITPT_LL_REGCOMPNUM_TEMP_T
	        	  */
	        	 pstmtSS = connectionSS.prepareStatement("SELECT * FROM ITPT_REGCOMPNUM");
	        	 rsetSS = pstmtSS.executeQuery();
	        	 System.out.println("Update ITPT_LL_REGCOMPNUM_TEMP_T");
	        	 while(rsetSS.next())
	        	 {
	        	 	String SiteID = rsetSS.getString(1).trim();
	        	 	String RCNo = rsetSS.getString(2).trim();

	        	 	StringTokenizer st1 = new StringTokenizer(RCNo,"C");
	        	 	String RCNoAm = new String();

	        	 	while(st1.hasMoreTokens())
	        	 	{
	        	 		RCNoAm = RCNoAm.concat(st1.nextToken());
	        	 	}

	        	 	SQLstatementUMH="INSERT INTO ITPT_LL_REGCOMPNUM_TEMP_T VALUES('"+
	        	 				SiteID+"','"+RCNoAm+"')";
	        	 	//System.out.println(SQLstatementUMH);
	        	 	statementUMH.executeUpdate(SQLstatementUMH);
	        	 }
	        	 rsetSS.close();
	        	 pstmtSS.close();

	        	 /*
	        	  *	Update ITPT_LL_LOCNAME_TEMP_T
	        	  */
	        	 pstmtSS = connectionSS.prepareStatement("SELECT * FROM ITPT_LOCNAME");
	        	 rsetSS = pstmtSS.executeQuery();
	        	 System.out.println("Update ITPT_LL_LOCNAME_TEMP_T");
	        	 while(rsetSS.next())
	        	 {
	        	 	String SiteID = rsetSS.getString(1).trim();
	        	 	String Location = rsetSS.getString(2);
	        	 	String locNameString = new String();
	        	 	//System.out.println(Location);

	        	 	if(Location != null &&!Location.equalsIgnoreCase("null") )
	        	 	{
	        	 		char [] locNameArray = Location.toCharArray();

	        	 		for(int i=0;i<locNameArray.length;i++)
	        	 		{
							if(new Character(locNameArray[i]).toString().equals("'"))
							{
								locNameString = locNameString.concat("'");
							}
							locNameString = locNameString.concat(new Character(locNameArray[i]).toString());
						}	
	        	 	}

	        	 	SQLstatementUMH="INSERT INTO ITPT_LL_LOCNAME_TEMP_T VALUES('"+
	        	 				SiteID+"','"+locNameString+"')";

	        	 	//System.out.println(SQLstatementUMH);		
	        	 	statementUMH.executeUpdate(SQLstatementUMH);
	        	 }
	        	 rsetSS.close();
	        	 pstmtSS.close();

	        	 /*
	        	  *	Update ITPT_LL_CTRLBOXNUM_TEMP_T
	        	  */
	        	pstmtSS = connectionSS.prepareStatement("SELECT * FROM ITPT_CTRLBOXNUM");
	        	rsetSS = pstmtSS.executeQuery();
	        	System.out.println("Update ITPT_LL_CTRLBOXNUM_TEMP_T");
	        	while(rsetSS.next())
	        	{
	        	 	String SiteID = rsetSS.getString(1).trim();
	        	 	String Controller_Box_Number = rsetSS.getString(2).trim();

	        	 	System.out.println(Controller_Box_Number+"'");
	        	 	try
	        	 	{
	        	 		NumberFormat nf = NumberFormat.getInstance();
						nf.setMinimumIntegerDigits(4);
						nf.setGroupingUsed(false);
						String locString = nf.format(Integer.parseInt(Controller_Box_Number));

		        	 	if(Controller_Box_Number!=null && Controller_Box_Number.length()<=4)
		        	 	{
			        	 	SQLstatementUMH="INSERT INTO ITPT_LL_CTRLBOXNUM_TEMP_T VALUES('"+
			        	 				SiteID+"','"+locString+"')";
			        	 	//System.out.println(SQLstatementUMH);
			        	 	statementUMH.executeUpdate(SQLstatementUMH);	
		        	 	}	
	        	 	}
	        	 	catch(Exception e)
	        	 	{
	        	 		System.out.println(e);
	        	 		FileWriter file2 = new FileWriter(dirLog+"LeaseLineExceptionErrorLog.txt",true);
						PrintWriter fileOutput = new PrintWriter(file2);
						fileOutput.println("Exception: Controller Box Number :"+e);
						fileOutput.println();
						fileOutput.close();
	        	 	}
	        	 }
	        	 rsetSS.close();
	        	 pstmtSS.close();
	        	 /*
		         *	Get Discrepancy List
		         */
	        	 getDiscrepancyList(umhProp);       	
	        }
	        else
	        {
	        	System.out.println("NEED NOT TO UPDATE UMH");
				FileWriter file2 = new FileWriter(dirLog+"LeaseLineExceptionErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Not Updated.");
				fileOutput.println("Staging Server Lease Line Date/Time :"+LLLastUpdTimeSS);
				fileOutput.println("UMH Lease Line Date/Time :"+LLLastUpdTimeUMH);
				fileOutput.println();
				fileOutput.close();		        	
	        	
	        }

	        statementSS.close();
	        statementUMH.close();
	        connectionSS.close();
	        connectionUMH.close();
		}
		catch (Exception e) 
		{
	    	System.out.println(e);
	    	try
	    	{
				FileWriter file2 = new FileWriter(dirLog+"LeaseLineExceptionErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
	    	catch(IOException ioe)
	    	{
				System.out.println(ioe);
			}
		}
	}
	
	public static void getDiscrepancyList(String umhProp)
	{
		Connection connection = null;

		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encPassword = new String();
		String decPassword = new String();
		String dirLog = new String();
		
		try
		{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}

		try
		{
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decPassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();

	        SQLstatement = "DELETE FROM ITPT_LL_LEASELINE_TEMP_T";
        	statement.executeUpdate(SQLstatement);
	        System.out.println("DELETE FROM ITPT_LL_LEASELINE_TEMP_T");
	        /*
	         *	Combine all the 4 tables in to 1 main table ITPT_LL_LEASELINE_TEMP_T
	         *
	         */
	        pstmt = connection.prepareStatement("SELECT * FROM ITPT_LL_CTRLBOXNUM_TEMP_T");
	        ResultSet rset = pstmt.executeQuery();

	        System.out.println("SELECT * FROM ITPT_LL_CTRLBOXNUM_TEMP_T");

	        while(rset.next())
	        {
	        	String intersecNum = rset.getString(1);
	        	String ctrlBoxNum = rset.getString(2);

	        	SQLstatement ="INSERT INTO ITPT_LL_LEASELINE_TEMP_T VALUES ('"+intersecNum+"',"+
	        				"'','','','"+ctrlBoxNum+"','','','','','','')";
	        	statement.executeUpdate(SQLstatement);
	        }

	        rset.close();
	        pstmt.close();

	        pstmt = connection.prepareStatement("SELECT * FROM ITPT_LL_REGCOMPNUM_TEMP_T");
	        rset = pstmt.executeQuery();
	        System.out.println("SELECT * FROM ITPT_LL_REGCOMPNUM_TEMP_T");

	        while(rset.next())
	        {
	        	String intersecNum = rset.getString(1);
	        	String regComp = rset.getString(2);

	        	SQLstatement ="UPDATE ITPT_LL_LEASELINE_TEMP_T SET RC_NO='"+regComp+"' "+
	        					"WHERE SITE_ID = '"+intersecNum+"'";
	        	statement.executeUpdate(SQLstatement);
	        }

	        rset.close();
	        pstmt.close();

	        pstmt = connection.prepareStatement("SELECT * FROM ITPT_LL_LINENUM_TEMP_T");
	        rset = pstmt.executeQuery();

	        System.out.println("SELECT * FROM ITPT_LL_LINENUM_TEMP_T");

	        while(rset.next())
	        {
	        	String intersecNum = rset.getString(1);
	        	String lineNum = rset.getString(2);

	        	SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET LINE_NO ='"+lineNum+"' "+
	        					"WHERE SITE_ID ='"+intersecNum+"'";
	        	statement.executeUpdate(SQLstatement);
	        }

	        rset.close();
	        pstmt.close();

	        pstmt = connection.prepareStatement("SELECT DISTINCT(SITE_ID) FROM ITPT_LL_LOCNAME_TEMP_T");
	        rset = pstmt.executeQuery();

	        System.out.println("SELECT * FROM ITPT_LL_LOCNAME_TEMP_T");

	        while(rset.next())
	        {
	        	String intersecNum = rset.getString(1);
	        	
	        	PreparedStatement pstmt1 = connection.prepareStatement("SELECT LOCATION FROM "+
	        								"ITPT_LL_LOCNAME_TEMP_T WHERE SITE_ID='"+intersecNum+"'");
	        	ResultSet rset1 = pstmt1.executeQuery();

	        	String locationAll = new String();
	        	String location = new String();
	        	
	        	while(rset1.next())
	        	{
	        		location = rset1.getString(1);
	        		//System.out.println("Location :"+location);
	        		if(location != null && !location.equalsIgnoreCase("null")){
		        		locationAll = locationAll.concat(location).concat("/");
		        		//System.out.println("Location aa:"+locationAll);	
	        		}
	        	}

	        	if(location == null || location.equalsIgnoreCase("null")){
	        		locationAll ="null";
	        		//System.out.println("Location ac:"+locationAll);	
        		}

	        	String locationAll1 = new String();
	        	//System.out.println("Location ab:"+locationAll);

	        	if(locationAll != null && !locationAll.equalsIgnoreCase("null"))
	        	{
		        	int endindex = locationAll.lastIndexOf("/");
		        	locationAll1 = locationAll.substring(0,endindex);
	        	}

	        	//System.out.println("Location All = "+locationAll1);

	        	String locNameString = new String();

	        	if(locationAll1 != null &&!locationAll1.equalsIgnoreCase("null") )
	        	{
		        	char [] locNameArray = locationAll1.toCharArray();

					for(int i=0;i<locNameArray.length;i++)
					{
						if(new Character(locNameArray[i]).toString().equals("'"))
						{
							locNameString = locNameString.concat("'");
						}
						locNameString = locNameString.concat(new Character(locNameArray[i]).toString());
					}	
	        	}
	        		        	
	        	SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET LOCATION ='"+locNameString+"' "+
	        					"WHERE SITE_ID='"+intersecNum+"'";
	        	statement.executeUpdate(SQLstatement);

	        	rset1.close();
	        	pstmt1.close();
	        }

	        rset.close();
	        pstmt.close();

	        /*
	         *	Start to compare the different between UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T 
	         *	with MAXIMO.LOCATIONS table
	         */
	        String intersecNum = new String();
        	String leaseLine = new String();
        	String regComp =new String();
        	String location = new String();
        	String ctrlBox = new String();

	        pstmt = connection.prepareStatement("SELECT * FROM ITPT_LL_LEASELINE_TEMP_T");
	        rset = pstmt.executeQuery();

	        System.out.println("Check for update from GLIDE");
	        while(rset.next())
	        {
	        	intersecNum = rset.getString(1);
	        	leaseLine = rset.getString(2);
	        	regComp =rset.getString(3);
	        	location = rset.getString(4);
	        	ctrlBox = rset.getString(5);

	        	if(ctrlBox!=null && !ctrlBox.equalsIgnoreCase("null") && !ctrlBox.equalsIgnoreCase(""))
	        	{
		        	/*
		        	 *	Check for new Controller Box Number in MAXIMO
		        	 */
		        	//System.out.println("Check for new Controller Box Number");

		        	PreparedStatement pstmt1 = connection.prepareStatement("SELECT * FROM "+
		        									"MAXIMO.LOCATIONS WHERE LOCATION ='"+
		        									ctrlBox+"'");
		        	ResultSet rset1 = pstmt1.executeQuery();
		        	if(!rset1.next()){
		        		SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET ADD_MAX ='true', "+
		        					"DIFF_CTRLBOX='true' WHERE CONTROLLER_BOX_NUMBER='"+ctrlBox+"'";
			        	statement.executeUpdate(SQLstatement);
		        	}

		        	rset1.close();
		        	pstmt1.close();

		        	/*
		        	 *	Check for update Lease Line Number for Intersection Number in MAXIMO
		        	 */
		        	//System.out.println("Check for update Lease Line Number");

		        	pstmt1 = connection.prepareStatement("SELECT * FROM "+
		        									"MAXIMO.LOCATIONS WHERE LOCATION ='"+
		        									ctrlBox+"' AND LEASE_LINE_NUM ='"+leaseLine+"'");
		        	rset1 = pstmt1.executeQuery();
		        	if(!rset1.next()){
		        		SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET ADD_MAX ='true', "+
		        					"DIFF_LINENO='true' WHERE CONTROLLER_BOX_NUMBER='"+ctrlBox+"'";
			        	statement.executeUpdate(SQLstatement);
		        		
		        	}

		        	rset1.close();
		        	pstmt1.close();

		        	/*
		        	 *	Check for update Regional Computer Number for Intersection Number in MAXIMO
		        	 */
		        	//System.out.println("Check for update Regional Computer Number");

		        	pstmt1 = connection.prepareStatement("SELECT * FROM "+
		        									"MAXIMO.LOCATIONS WHERE LOCATION ='"+
		        									ctrlBox+"' AND PARENT ='"+regComp+"'");
		        	rset1 = pstmt1.executeQuery();
		        	if(!rset1.next())
		        	{
		        		SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET ADD_MAX ='true', "+
		        					"DIFF_RCNO='true'WHERE CONTROLLER_BOX_NUMBER='"+ctrlBox+"'";
			        	statement.executeUpdate(SQLstatement);
		        	}

		        	rset1.close();
		        	pstmt1.close();

		        	/*
		        	 *	Check for update Intersection Number for Intersection Number in MAXIMO
		        	 */
		        	//System.out.println("Check for update Intersection Number");

		        	pstmt1 = connection.prepareStatement("SELECT * FROM "+
		        									"MAXIMO.LOCATIONS WHERE INTERSEC_NUM='"+
		        									intersecNum+"' "+
		        									"AND LOCATION ='"+
		        									ctrlBox+"'");
		        	rset1 = pstmt1.executeQuery();

		        	if(!rset1.next())
		        	{
		        		SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET ADD_MAX ='true', "+
		        					"DIFF_SITEID='true' WHERE CONTROLLER_BOX_NUMBER='"+ctrlBox+"'";
			        	statement.executeUpdate(SQLstatement);
		        	}

		        	rset1.close();
		        	pstmt1.close();	

		        	/*
		        	 *	Check for update Location Description for Intersection Number in MAXIMO
		        	 *	No need to check for any Location Description Discrepancy
					 */
	        	}
	        	else if(ctrlBox==null || ctrlBox.equalsIgnoreCase("null") || ctrlBox.equalsIgnoreCase(""))
	        	{
	        		System.out.println("Controller Box Number of Intersec Num "+intersecNum+" is null");

	        		SQLstatement = "UPDATE ITPT_LL_LEASELINE_TEMP_T SET EXIST_MAX ='true' "+
		        					"WHERE SITE_ID='"+intersecNum+"'";
		        	statement.executeUpdate(SQLstatement);
	        	}
	        }

	        rset.close();
	        pstmt.close();

	        /*
	         *	Start to compare the different between MAXIMO.LOCATIONS 
	         *	with UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T table
	         */
	        pstmt = connection.prepareStatement("SELECT INTERSEC_NUM,LEASE_LINE_NUM,"+
	        		"PARENT,DESCRIPTION,LOCATION FROM MAXIMO.LOCATIONS WHERE SITEID='TLS' "+
	        		"AND LOC_TYP='JUNCTION'");
	        rset = pstmt.executeQuery();
	        System.out.println("Check for controller box number exist in MAXIMO but not in GLIDE");
	        while(rset.next())
	        {
	        	intersecNum = rset.getString(1);
	        	leaseLine = rset.getString(2);
	        	regComp =rset.getString(3);
	        	location = rset.getString(4);
	        	ctrlBox = rset.getString(5);

	        	String locNameString = new String();
	        	System.out.println(location);
	        	System.out.println(ctrlBox +" "+intersecNum);

	        	if(location != null && location.length() >0 &&  !location.equalsIgnoreCase("null") )
	        	{
		        	char [] locNameArray = location.toCharArray();

					for(int i=0;i<locNameArray.length;i++)
					{
						if(new Character(locNameArray[i]).toString().equals("'"))
						{
							locNameString = locNameString.concat("'");
						}
						locNameString = locNameString.concat(new Character(locNameArray[i]).toString());
					}	
	        	}

	        	/*
	        	 *	Check for new Intersection Number in MAXIMO
	        	 */
	        	PreparedStatement pstmt1 = connection.prepareStatement("SELECT * FROM "+
	        									"ITPT_LL_LEASELINE_TEMP_T "+
	        									"WHERE CONTROLLER_BOX_NUMBER ='"+
	        									ctrlBox+"'");
	        	ResultSet rset1 = pstmt1.executeQuery();

	        	if(!rset1.next() )
	        	{
	        		SQLstatement ="INSERT INTO ITPT_LL_LEASELINE_TEMP_T VALUES ('"+intersecNum+"',"+
	        				"'"+leaseLine+"','"+regComp+"','"+locNameString+"','"+ctrlBox+"','true','','true','','','')";
	        				
	        		//System.out.println(SQLstatement);
		        	statement.executeUpdate(SQLstatement);
	        	}

	        	rset1.close();
	        	pstmt1.close();
	        }

	        rset.close();
	        pstmt.close();
	        statement.close();
	        connection.close();
		}
		catch (Exception e) 
		{
	    	System.out.println(e);
	        try
	        {
				FileWriter file2 = new FileWriter(dirLog+"LeaseLineExceptionErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
	        catch(IOException ioe)
	        {
				System.out.println(ioe);
			}
		}// end catch (Exception e)
	}
}