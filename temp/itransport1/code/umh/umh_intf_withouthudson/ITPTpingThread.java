
import java.util.Properties;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;

public class ITPTpingThread extends Thread
{	
	/*
	 *	This function is to test the connection between i-transport 
	 *	and UMH. It will return true when this function is called.
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		10 Nov 2004
	 *	
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTpingThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 03:23:14  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */	

	public void run()
	{
		Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_PING"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(fileItpt);
			//Thread.sleep(1000);
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'YYYY-MM-DD HH24:MI:SS') from dual");

	        
	        // Get System Date/Time
	        ResultSet rset = pstmt.executeQuery();
	        rset.next();
	        String datetime = rset.getString(1);
	        rset.close();
	        rset = null;
	        pstmt.close();
//	        System.out.println("Ping Date/Time " +datetime);
	        fileOutput.println("Ping Date/Time " +datetime);
	        fileOutput.println();
	        String SQLstatement = new String();
	        
	        SQLstatement= "alter session set NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        statement.executeUpdate(SQLstatement);
	        
	        // Write into ITPT_PING_TEMP_T table
	        SQLstatement = "INSERT INTO ITPT_PING_TEMP_T VALUES('"+ datetime+"')";
		
			statement.executeUpdate(SQLstatement);
			
//			System.out.println("Writing into ITPT_PING_TEMP_T table");
//			System.out.println("Please wait... ");
			
			// Close database connection
			fileOutput.close();
			statement.close();
			connection.close();
		}
		catch (Exception e) 
		{
			try{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//PingExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
//				System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println("IOException error = " + ioe);
				
			}// end catch (IOException ioe)	
		
		}// end catch (Exception e)
		
	}
}