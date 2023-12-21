package ste.tls.app.location;

import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.*;
import java.util.*;

public class UpdateDLDeptAgencyCount{
	
	/*
	 *	
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		20 Jan 2006
	 *
 	 *	@Delivery Tag $Name: RD119_MAX_03_14 $
	 * 	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2006/03/27 08:51:20 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: UpdateDLDeptAgencyCount.java,v $
 	 *	@Revision History Revision 1.2  2006/03/27 08:51:20  adji
 	 *	@Revision History adji20060327: commented system.out.println to free buffer output
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2006/03/27 05:58:11  thauhuang
 	 *	@Revision History athau20060327 : Road Opening Restriction detector loop counting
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
// 		String usr_dadate = args[1];
		
		//System.out.println(umhProp);
		String dirLog = new String();
//		String chkDt = "";
//		String usr_dadate ="";
		String dadateString = "";
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		//System.out.println(serverName);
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
			FileWriter file2 = new FileWriter(dirLog+"DetectorLoopDeptAgencyCnt"+dailylogDate+".txt",true);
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
	         *	Alter Date/Time format in Oracle Database
	         */
//	        SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'MON-YYYY'";
//	        statement.executeUpdate(SQLstatement);
	        
	        /*
	         *	Delete all the contents in table 
	         *	DETLOOPDEPTAGENCYCNT if there is any existing record of the same month found.
	         */
	        SQLstatement ="SELECT DISTINCT(DADATE) "+
		        			"FROM DETLOOPDEPTAGENCY ";
		        	
	    	PreparedStatement pstmtChkDt=connection.prepareStatement(SQLstatement);
	    	ResultSet rsetChkDt = pstmtChkDt.executeQuery();
	    	if(rsetChkDt.next()){
	    		String chkDt = rsetChkDt.getString(1);
	    		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");
				SimpleDateFormat sdf2 = new SimpleDateFormat("MMM-yyyy");
				long dadateLong = sdf1.parse(chkDt).getTime();
				java.util.Date dadateD = new java.util.Date(dadateLong);
				dadateString = sdf2.format(dadateD).toUpperCase();
			
	    		SQLstatement ="SELECT DISTINCT(RPT_MONTH) "+
		        			"FROM DETLOOPDEPTAGENCYCNT "+
		        			"WHERE RPT_MONTH=TO_DATE('"+dadateString+"','MON-YYYY')";
		        //System.out.println(SQLstatement);
		    	PreparedStatement pstmtChkDt1=connection.prepareStatement(SQLstatement);
		    	ResultSet rsetChkDt1 = pstmtChkDt1.executeQuery();
		    	if(rsetChkDt1.next()){
			    	SQLstatement = "DELETE FROM DETLOOPDEPTAGENCYCNT "+
			    		"WHERE RPT_MONTH=TO_DATE('"+dadateString+"','MON-YYYY')";
			        //System.out.println(SQLstatement);
			        statement.executeUpdate(SQLstatement);	
		    	}
	    	}
//	    	chkDt=usr_dadate;
//	    	SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");
//			SimpleDateFormat sdf2 = new SimpleDateFormat("MMM-yyyy");
//			long dadateLong = sdf1.parse(usr_dadate).getTime();
//			java.util.Date dadateD = new java.util.Date(dadateLong);
//			String dadateString = sdf2.format(dadateD).toUpperCase();
			
			//System.out.println("Month Year "+dadateString);
	        
        	

        	
        	/*
	         *	Populate DETLOOPDEPTAGENCYCNT Table.
	         *
	         */
	        SQLstatement="SELECT NAME FROM MAXIMO.DYNA_LIST WHERE LIST_NAME='DepartmentList' AND DISABLED='N'";
	        pstmt = connection.prepareStatement(SQLstatement);
	        
	        ResultSet rset = pstmt.executeQuery();
			//System.out.println("Populate DETLOOPDEPTAGENCYCNT");
			fileOutput.println("Populate DETLOOPDEPTAGENCYCNT");
			fileOutput.flush();
		    int count1=0;   
   	        while(rset.next()){
	        	
	        	String Department = rset.getString("NAME");
        		//System.out.println(Department);
	        	fileOutput.println(Department);
	        	fileOutput.flush();
	        	
        		SQLstatement ="SELECT LOCATION "+
	        			"FROM MAXIMO.LOCATIONS "+
	        			"WHERE PARENT IS NULL AND SITEID='TLS' AND LOC_TYP='DIVISION'";
	        	
	        	PreparedStatement pstmtDiv=connection.prepareStatement(SQLstatement);
	        	ResultSet rsetDiv = pstmtDiv.executeQuery();
	        	while(rsetDiv.next()){
	        		
	        		String division = rsetDiv.getString("LOCATION");
		        	SQLstatement ="SELECT COUNT(*) "+
		        			"FROM DETLOOPDEPTAGENCY "+
		        			"WHERE DEPTAGENCY='"+Department+"' "+
		        			"AND DIVISION='"+division+"' ";
		        	fileOutput.println(SQLstatement);
		        	fileOutput.flush();
		        	PreparedStatement pstmtRetDept=connection.prepareStatement(SQLstatement);
		        	ResultSet rsetRetDept = pstmtRetDept.executeQuery();
		        	
		        	if(rsetRetDept.next()){
		        		
		        		int totalCnt=rsetRetDept.getInt(1);
		        		
		        		SQLstatement = "INSERT INTO DETLOOPDEPTAGENCYCNT "+
		        					"(RPT_MONTH,DEPTAGENCY,DIVISION,TOTAL_CNT) "+
		        						"VALUES(TO_DATE('"+ dadateString+"','MON-YYYY'),'"+
		        						Department+"','"+division+"',"+totalCnt+")";
			        	//System.out.println(SQLstatement);
			        	fileOutput.println(SQLstatement);
			        	fileOutput.flush();
			        	statement.executeUpdate(SQLstatement);
		        		
		        	}
		        	else{
		        		SQLstatement = "INSERT INTO DETLOOPDEPTAGENCYCNT "+
		        					"(RPT_MONTH,DEPTAGENCY,DIVISION,TOTAL_CNT) "+
		        						"VALUES(TO_DATE('"+dadateString+"','MON-YYYY'),'"+
		        						division+"','"+
		        						Department+"',0)";
			        	//System.out.println(SQLstatement);
			        	fileOutput.println(SQLstatement);
			        	fileOutput.flush();
			        	statement.executeUpdate(SQLstatement);
		        	}
		        	rsetRetDept.close();
		        	pstmtRetDept.close();	
	        		
	        		
	        	}
	        	
	        	count1++;
	        }

	        //System.out.println("Total Record :"+count1);
	        pstmt.close();	        	        
	        rset.close();
	        statement.close();
	        connection.close();
	        fileOutput.close();

		}catch (Exception e) {
	    	System.out.println(e);
	        try{
	        	SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//DLDeptAgencyCntExceptionErrorLog"+dailylogDate+".txt",true);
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
	

}// end public class UpdateDLDeptAgency