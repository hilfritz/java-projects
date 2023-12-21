import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class SendERMSData{
	
	/*
	 *	To send eRMS Traffic Signal Information to Staging Server
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		15 Sep 2005
	 *
 	 *	@Delivery Tag $Name: RD119_MAX_03_13 $
	 * 	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/09/15 08:42:30 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: SendERMSData.java,v $
 	 *	@Revision History Revision 1.2  2005/09/15 08:42:30  thauhuang
 	 *	@Revision History athau20050915: add file comment and cvs log
 	 *	@Revision History
 	 *
	 */
	 
	public static void main(String [] args){
		
	Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String encPassword = new String();
		String decPassword = new String();
 		String maximoRoot = args[0];
 		
 		String umhProp = args[0]+"umh.properties";
		
		System.out.println(umhProp);
		String dirLog = new String();
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		System.out.println(serverName);
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter file2 = new FileWriter(dirLog+"SendERMSData"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(file2);
			/*
			 *	Load the JDBC driver
			 */
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        /*
	         *	Create a connection to the database
	         */
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decPassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
	        
	        /*
	         *	Delete all the contents in temporary table
	         *	UMH_SS_ERMS_TEMP_T
	         */
	        SQLstatement = "DELETE FROM UMH_SS_ERMS_TEMP_T";
	        statement.executeUpdate(SQLstatement);
	        
	        /*
	         *	Alter Date/Time format in Oracle Database
	         */
	        SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        statement.executeUpdate(SQLstatement);
	        
	        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        /*
	         *	Populate UMH_SS_PROBLEMCODE_TEMP_T Table.
	         *
	         */
	        SQLstatement = "SELECT LOCATION,DESCRIPTION,INTERSEC_NUM,"+
	        				"CHANGEDATE,DISABLED "+
								"FROM MAXIMO.LOCATIONS "+
								"WHERE SITEID = 'TLS' AND LOC_TYP='JUNCTION'";
	        pstmt = connection.prepareStatement(SQLstatement);
	        
	        ResultSet rset = pstmt.executeQuery();
	        System.out.println("Populate UMH_SS_ERMS_TEMP_T");
	        int count1=0;
	        while(rset.next()){
	        	String location = rset.getString(1);
	        	String description = rset.getString(2);
	        	String intersecNum = rset.getString(3);
	        	
	        	long changeDateTime = sdf1.parse(rset.getString(4)).getTime();
				java.util.Date changeDateTimeD = new java.util.Date(changeDateTime);
				String changeDate = sdf1.format(changeDateTimeD);
//	        	String changeDate = rset.getString(4);
	        	String disabled=rset.getString(5);
	        			        	 
		        String DescriptionString = new String();
	        	if(description!=null && !description.equalsIgnoreCase("null")){
	       			char [] DescriptionChar = description.toCharArray();
		        	for(int i=0;i<description.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}
		        	
	        	}
	        	else{
	        		DescriptionString=description;
	        	}
	        	    	   	
	        	
	        	System.out.println(location+" "+description+" "+intersecNum+" "+changeDate+" "+disabled);
	        	fileOutput.println(count1+": "+location+" "+description+" "+intersecNum+" "+changeDate+" "+disabled);
		        fileOutput.flush();
		        SQLstatement = "INSERT INTO UMH_SS_ERMS_TEMP_T"+
		        				"(TSID,ROAD_NAME,INTERSEC_NUM,DATE_MODIFIED,DISABLED) "+
		        				"VALUES('"+location+"','"+DescriptionString+"','"+
		        					intersecNum+"','"+changeDate+"','"+disabled+"')";
		        statement.executeUpdate(SQLstatement);
     	
	        	count1++;
	        }

	        System.out.println("Total Record :"+count1);
	        pstmt.close();	        	        
	        rset.close();
	        statement.close();
	        connection.close();
	        
	        
	        /*
	         *	Start to send to Staging Server
	         */
	        SendData2Staging(umhProp,fileOutput);
	        
	        fileOutput.close();

		}catch (Exception e) {
	    	System.out.println(e);
	        try{
	        	SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERMSDataExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}// end catch(IOException ioe)
	    }// end catch (Exception e)
		
	}// end public static void main(String [] args)
	
	public static void SendData2Staging(String umhProp,PrintWriter fileOutput) throws Exception{
	
		Connection connection = null;
		Connection connectionUMH = null;

 		String SS_serverName = new String();
 		String SS_portNumber = new String();
 		String SS_sid = new String();
 		String SS_DBusername = new String();
// 		String SS_DBpassword=new String();
 		String encSSPassword = new String();
		String decSSPassword = new String();
		
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String encPassword = new String();
		String decPassword = new String();

			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			SS_serverName = pt.getProperty("PTY_SS_DBSERVERNAME");
	 		SS_portNumber = pt.getProperty("PTY_SS_DBPORTNUMBER");
	 		SS_sid = pt.getProperty("PTY_SS_DBSID");
	 		SS_DBusername = pt.getProperty("PTY_SS_DBUSERNAME");
//	 		SS_DBpassword=pt.getProperty("PTY_SS_DBPASSWORD");
	 		System.out.println(SS_serverName);
	 		System.out.println(SS_sid);
	 		encSSPassword=pt.getProperty("PTY_ENCSSDBLOGIN");
	 		byte[] decSS = new sun.misc.BASE64Decoder().decodeBuffer(encSSPassword);
			decSSPassword = new String(decSS, "UTF8");
			
	 		serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		System.out.println(serverName);
	 		System.out.println(sid);
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			/*
			 *	Load the JDBC driver
			 */
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        /*
	         *	Create a connection to the STAGING SERVER database
	         */
	        String url = "jdbc:oracle:thin:@" + SS_serverName.trim() + ":" + SS_portNumber.trim() + ":" + SS_sid.trim();
	        connection = DriverManager.getConnection(url, SS_DBusername.trim(), decSSPassword.trim());
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
	        
	        // Create a connection to the UMH DATABASE SERVER database
	        String urlUMH = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connectionUMH = DriverManager.getConnection(urlUMH, DBusername, decPassword);
	        Statement statementUMH = connectionUMH.createStatement();
	        PreparedStatement pstmtUMH = null;
	        String SQLstatementUMH = new String();
	        
			/*
	         *	Delete all the contents in table in Staging Server
	         *	UMH_ERMS
	         */
	        
	        SQLstatement = "DELETE FROM UMH_ERMS";
	        statement.executeUpdate(SQLstatement);
        	
        	/*
	         *	Alter Date/Time format in Oracle Database
	         */
	        SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        statement.executeUpdate(SQLstatement);
        	SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        	
        	/*
	         *	Populate UMH_ERMS Table.
	         *
	         */
	        SQLstatement="SELECT TSID,ROAD_NAME,INTERSEC_NUM,"+
	        				"DATE_MODIFIED,DISABLED "+
	        					"FROM UMH_SS_ERMS_TEMP_T";
	        pstmtUMH = connectionUMH.prepareStatement(SQLstatement);
	        
	        ResultSet rset = pstmtUMH.executeQuery();
			System.out.println("Populate UMH_ERMS");
			fileOutput.println("Start Writing to Staging Server");
			fileOutput.flush();
	        while(rset.next()){
	        	
	        	String TSID = rset.getString(1);
	        	String roadName = rset.getString(2);
	        	String intersecNum = rset.getString(3);
	        	
	        	long changeDateTime = sdf1.parse(rset.getString(4)).getTime();
				java.util.Date changeDateTimeD = new java.util.Date(changeDateTime);
				String dateModified = sdf1.format(changeDateTimeD);
//	        	String dateModified = rset.getString(4);
	        	String disabled = rset.getString(5);
	        	
	        	System.out.println(TSID+" "+roadName+" "+intersecNum+" "+dateModified+" "+disabled);
	        	fileOutput.println(TSID+" "+roadName+" "+intersecNum+" "+dateModified+" "+disabled);
	        	fileOutput.flush();
	        	String DescriptionString = new String();
	        	if(roadName!=null && !roadName.equalsIgnoreCase("null")){
		        	char [] DescriptionChar = roadName.toCharArray();
		        	for(int i=0;i<roadName.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString=roadName;
	        	}
	        	
	        	
	        	SQLstatement = "INSERT INTO UMH_ERMS "+
	        					"(TSID,ROAD_NAME,INTERSEC_NUM,DATE_MODIFIED,DISABLED) "+
	        						"VALUES('"+TSID+"','"+
	        						DescriptionString+"','"+intersecNum+"','"+
	        						dateModified+"','"+disabled+"')";
	        	System.out.println(SQLstatement);
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        }

	        rset.close();
	        pstmtUMH.close();

	        statement.close();
	        connection.close();
	        
	        connectionUMH.close();
	        fileOutput.println("Finish Writing to Staging Server");     	        	        	        
	        fileOutput.println();
	}// end public static void SendData2Staging()
}// end public class SendERMSData