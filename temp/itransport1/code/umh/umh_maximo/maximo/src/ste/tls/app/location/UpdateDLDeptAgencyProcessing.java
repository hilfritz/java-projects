package ste.tls.app.location;

import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.*;
import java.util.*;

public class UpdateDLDeptAgencyProcessing{
	
	/*
	 *	
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		20 Jan 2006
	 *
 	 *	@Delivery Tag $Name: RD119_MAX_03_14 $
	 * 	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2006/03/27 08:49:51 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: UpdateDLDeptAgencyProcessing.java,v $
 	 *	@Revision History Revision 1.2  2006/03/27 08:49:51  adji
 	 *	@Revision History adji20060327: commented system.out.println to free buffer output
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2006/03/27 06:49:15  adji
 	 *	@Revision History adji20060327: Detector Loop Agency Additional Processing Classes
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
 		String usr_dadate = args[1];
		
		//System.out.println(umhProp);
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
			FileWriter file2 = new FileWriter(dirLog+"DetectorLoopDeptAgency"+dailylogDate+".txt",true);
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
	        SQLstatement = "DELETE FROM DETLOOPDEPTAGENCY";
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
	        SQLstatement = "SELECT DADATE,DAREGION,DAINTERSECNO,DETECTORALARM,NEWFAULT,WOID "+
								"FROM ITPT_FTP_DACREATE_TEMP_T "+
								"WHERE PROCESSEDOK = 'true' AND NEWFAULT IN ('Y','N') "+
//								"AND DAINTERSECNO IN ('11101') "+
								"AND DADATE = '"+usr_dadate.toUpperCase()+"'";
	        //System.out.println(SQLstatement);
	        pstmt = connection.prepareStatement(SQLstatement);
	        
	        ResultSet rset = pstmt.executeQuery();
	        //System.out.println("Populate DETLOOPDEPTAGENCY");
	        int count1=0;
	        while(rset.next()){
	        	String dadate = rset.getString("DADATE");
	        	String region = rset.getString("DAREGION");
	        	String intersecNum = rset.getString("DAINTERSECNO");	        	
	        	String detectoralarm = rset.getString("DETECTORALARM");
	        	String newFault = rset.getString("NEWFAULT");
	        	String woid = rset.getString("WOID");
	        	String followupwoid="";
	        	String deptagency="";
	        	String location="";
	        	String loopEqnum="";
	        	String hasfollowup="";
	        	String followupwoidparent="";
	        	String division="";
	        	String status="";
	        	
	        	
	        	/*
	        	 *	GET LOCATIONS OF THE INTESECTION NUMBER
	        	 */
	        	PreparedStatement pstmtLoc = connection.prepareStatement("SELECT LOCATION "+
						"FROM MAXIMO.LOCATIONS "+
						"WHERE INTERSEC_NUM ='"+intersecNum+"' AND SITEID='TLS'");
				ResultSet rsetLoc = pstmtLoc.executeQuery();
				
				if(rsetLoc.next()){
					location=rsetLoc.getString("LOCATION");
					//System.out.println("location "+location);
				}
				rsetLoc.close();
				pstmtLoc.close();
				
				/*
	        	 *	GET DIVISION OF THE REGION
	        	 */
	        	PreparedStatement pstmtReg = connection.prepareStatement("SELECT PARENT "+
						"FROM MAXIMO.LOCATIONS "+
						"WHERE LOCATION ='"+region+"' AND SITEID='TLS'");
				ResultSet rsetReg = pstmtReg.executeQuery();
				
				if(rsetReg.next()){
					division=rsetReg.getString("PARENT");
					//System.out.println("division "+division);
				}
				rsetReg.close();
				pstmtReg.close();
				
				/*
				 *	CONSTRUCT THE EQUIPMENT NUMBER OF THE DETECTOR LOOP
				 */	
	        	NumberFormat nf = NumberFormat.getInstance();
	        	nf.setMinimumIntegerDigits(2);
				String detectorAlarm = nf.format(Integer.parseInt(detectoralarm));
				loopEqnum = location.concat("_").concat(detectorAlarm);
								
	        	//System.out.println(dadate+" "+division+" "+region+" "+intersecNum+" "+detectoralarm+" "+loopEqnum+" "+newFault+" "+woid);
	        	fileOutput.println(count1+": "+dadate+" "+division+" "+region+" "+intersecNum+" "+detectoralarm+" "+loopEqnum+" "+newFault+" "+woid);
		        fileOutput.flush();
		        
		        if(newFault.equalsIgnoreCase("Y")){
		        	
		        	SQLstatement="SELECT HAS_FW_WO "+
		        				"FROM MAXIMO.WORKORDER "+
		        				"WHERE WONUM='"+woid+"' ";
		        	PreparedStatement pstmtCheckFW=connection.prepareStatement(SQLstatement);
		        	ResultSet rsetCheckFW = pstmtCheckFW.executeQuery();
		        	
		        	if(rsetCheckFW.next()){
		        		hasfollowup=rsetCheckFW.getString("HAS_FW_WO");
		        	}
		        	
		        	rsetCheckFW.close();
		        	pstmtCheckFW.close();
		        	
		        	if(hasfollowup.equalsIgnoreCase("Y")){
		        		SQLstatement="SELECT WONUM,PARENT,DEPARTMENT,STATUS "+
		        					"FROM MAXIMO.WORKORDER "+
		        					"WHERE ORIGIN_WO='"+woid+"' "+
		        					"AND SITEID='TLS'";
		        		fileOutput.println(SQLstatement);
			        	fileOutput.flush();
		        		PreparedStatement pstmtFollowupWO=connection.prepareStatement(SQLstatement);
		        		ResultSet rsetFollowupWO = pstmtFollowupWO.executeQuery();
		        		
		        		if(rsetFollowupWO.next()){
		        			followupwoidparent=rsetFollowupWO.getString("WONUM");
		        			status=rsetFollowupWO.getString("STATUS");
		        			SQLstatement="SELECT WONUM,PARENT,DEPARTMENT "+
		        					"FROM MAXIMO.WORKORDER "+
		        					"WHERE PARENT='"+followupwoidparent+"' "+
		        					"AND EQNUM='"+loopEqnum+"' "+
		        					"AND INTERSEC_NUM='"+intersecNum+"' "+
		        					"AND SITEID='TLS'";
		        			fileOutput.println(SQLstatement);
				        	fileOutput.flush();
		        			PreparedStatement pstmtFollowupWOparent=connection.prepareStatement(SQLstatement);
		        			ResultSet rsetFollowupWOparent = pstmtFollowupWOparent.executeQuery();
		        			
		        			if(rsetFollowupWOparent.next()){
			        			followupwoid=rsetFollowupWOparent.getString("PARENT");
			        			deptagency=rsetFollowupWOparent.getString("DEPARTMENT");	
		        			}
		        			
		        			rsetFollowupWOparent.close();
		        			pstmtFollowupWOparent.close();
		        		}
		        		
		        		rsetFollowupWO.close();
		        		pstmtFollowupWO.close();
		        		
		        	}
		        	else if(hasfollowup.equalsIgnoreCase("N")){

		        		deptagency="ITSC";
//		        		woid="";

		        	}
		        	
		        }
		        else if(newFault.equalsIgnoreCase("N")){
		        	
		        	long startTime = new java.util.Date().getTime();
		        	//System.out.println(new java.util.Date());
		        	woid="";
		        	String FaultDt ="";
		        	String parent="";
		        	String taskWO="";
		        	
		        	SQLstatement="SELECT WONUM,STATUS,DEPARTMENT,PARENT,FAULT_DETECT_DT "+
			        					 "FROM MAXIMO.WORKORDER "+
			        					 "WHERE EQNUM='"+loopEqnum+"' "+
			        					 "AND INTERSEC_NUM='"+intersecNum+"' "+
			        					 "AND REPT_PROBLEMCODE='FAULTY' "+
//			        					 "AND STATUS IN ('COMP','CLOSE') "+
			        					 "AND SITEID='TLS' ";
//			        					 "AND ORIGIN_WO IS NOT NULL ";
//			        					 "AND HAS_FW_WO ='Y'";
			        //System.out.println("OLD FAULT "+SQLstatement);
		        	fileOutput.println(SQLstatement);
		        	fileOutput.flush();
			        PreparedStatement pstmtTaskWO = connection.prepareStatement(SQLstatement);
		        	ResultSet rsetTaskWO=pstmtTaskWO.executeQuery();
		        	
		        	while(rsetTaskWO.next()){
		        		long FaultDtL = sdf1.parse(rsetTaskWO.getString("FAULT_DETECT_DT")).getTime();
						java.util.Date FaultDtD = new java.util.Date(FaultDtL);
						String FaultDtStr = sdf1.format(FaultDtD);
						String taskWOStr = rsetTaskWO.getString("WONUM");
						String statusStr = rsetTaskWO.getString("STATUS");
						String deptagencyStr = rsetTaskWO.getString("DEPARTMENT");
						String parentStr = rsetTaskWO.getString("PARENT");
		        		
		        		SQLstatement="SELECT WONUM "+
			        					 "FROM MAXIMO.WORKORDER "+
			        					 "WHERE WONUM='"+parentStr+"' "+
//			        					 "AND INTERSEC_NUM='"+intersecNum+"' "+
//			        					 "AND REPT_PROBLEMCODE='FAULTY' "+
//			        					 "AND STATUS IN ('COMP','CLOSE') "+
			        					 "AND SITEID='TLS' "+
			        					 "AND ORIGIN_WO IS NOT NULL ";
//			        					 "AND HAS_FW_WO ='Y'";
				        //System.out.println("OLD FAULT "+SQLstatement);
		        		
		        		PreparedStatement pstmtCheckIfFollowup = connection.prepareStatement(SQLstatement);
			        	ResultSet rsetCheckIfFollowup=pstmtCheckIfFollowup.executeQuery();
			        	
			        	if(rsetCheckIfFollowup.next()){
//			        		long FaultDtLtemp = sdf1.parse(rsetTaskWO.getString("FAULT_DETECT_DT")).getTime();
//							java.util.Date FaultDtDtemp = new java.util.Date(FaultDtLtemp);
//							String FaultDttemp = sdf1.format(FaultDtDtemp);
			        		//System.out.println(FaultDtStr +" '"+FaultDt +"'");
			        		if(FaultDtStr.compareTo(FaultDt)>0){
								//System.out.println(FaultDtStr +" > "+FaultDt);
								
								FaultDt=FaultDtStr;
								taskWO = taskWOStr;
								status = statusStr;
								deptagency = deptagencyStr;
								followupwoidparent = parentStr;
//								parent = rsetMaxFaultDt.getString("WONUM");
	//							deptagency = rsetMaxFaultDt.getString("DEPARTMENT");
							}
//							else{
//								FaultDt=FaultDtStr;								
//							}
							//System.out.println("FaultDt "+FaultDt);
			        		
			        	}
			        	rsetCheckIfFollowup.close();
			        	pstmtCheckIfFollowup.close();
		        	}
		        	
		        	rsetTaskWO.close();
		        	pstmtTaskWO.close();
		        	
		        	
		        	
//		        	while(rsetMaxFaultDt.next()){
////		        		String FaultDt = rsetMaxFaultDt.getString(1);
//			        	long AlarmCloseTime = sdf1.parse(rsetMaxFaultDt.getString(1)).getTime();
//						java.util.Date AlarmCloseTimeD = new java.util.Date(AlarmCloseTime);
//						String FaultDtString = sdf1.format(AlarmCloseTimeD);
//						//System.out.println(FaultDtString +" "+FaultDt);
//						if(FaultDtString.compareTo(FaultDt)>0){
//							//System.out.println(FaultDtString +" > "+FaultDt);
//							
//							FaultDt=FaultDtString;
//							parent = rsetMaxFaultDt.getString("WONUM");
////							deptagency = rsetMaxFaultDt.getString("DEPARTMENT");
//						}
//						//System.out.println("FaultDt "+FaultDt);
			        		
		        		
//		        	}
//		        	rsetMaxFaultDt.close();
//		        	pstmtMaxFaultDt.close();
//		        	
//		        	SQLstatement="SELECT DEPARTMENT,STATUS "+
//		        				"FROM MAXIMO.WORKORDER "+
//		        				"WHERE WONUM='"+parent+"'";
		        	
//		        	SQLstatement="SELECT WONUM,PARENT,DEPARTMENT,STATUS "+
//		        				"FROM MAXIMO.WORKORDER "+
//		        				"WHERE "+
//		        				"WONUM IN ( SELECT PARENT "+
//		        					"FROM MAXIMO.WORKORDER "+
//		        					"WHERE EQNUM='"+loopEqnum+"' "+ 
//		        				    "AND INTERSEC_NUM='"+intersecNum+"' "+
//		        				    "AND REPT_FAILURECODE='LOOP' "+
//		        				    "AND SITEID='TLS' "+
////		        				    "AND STATUS IN ('COMP','CLOSE') "+
//		        				    "AND TO_DATE(FAULT_DETECT_DT,'YYYY-MM-DD HH24:MI:SS') = "+
//			        				"TO_DATE('"+FaultDt+"','YYYY-MM-DD HH24:MI:SS') "+	
//			        				 
//		        				") "+
////		        				"AND STATUS IN ('COMP','CLOSE') "+
//		        				"origin_wo is not null "+ 
//		        				"AND SITEID='TLS' ";
		        		
		        	
//		        	//System.out.println("OLD FAULT "+SQLstatement);
//		        	fileOutput.println(SQLstatement);
//		        	fileOutput.flush();
//		        	PreparedStatement pstmtLatestFollowup = connection.prepareStatement(SQLstatement);
//		        	ResultSet rsetLatestFollowup=pstmtLatestFollowup.executeQuery();
//		        	
//		        	if(rsetLatestFollowup.next()){
//		        		followupwoidparent=rsetLatestFollowup.getString("WONUM");
//		        		status=rsetLatestFollowup.getString("STATUS");
//		        		//System.out.println("OLD FAULT "+followupwoidparent);
//			        	/*
//		        		 *	Look for the task follow up
//		        		 */	
//		        		SQLstatement="SELECT WONUM,PARENT,DEPARTMENT "+
//	        					"FROM MAXIMO.WORKORDER "+
//	        					"WHERE PARENT='"+followupwoidparent+"' "+
//	        					"AND EQNUM='"+loopEqnum+"' "+
//	        					"AND INTERSEC_NUM='"+intersecNum+"' "+
//	        					"AND SITEID='TLS'";
//	        			//System.out.println("OLD FAULT "+SQLstatement);
//	        			fileOutput.println(SQLstatement);
//			        	fileOutput.flush();
//	        			PreparedStatement pstmtFollowupWOparent=connection.prepareStatement(SQLstatement);
//	        			ResultSet rsetFollowupWOparent = pstmtFollowupWOparent.executeQuery();
//	        			
//	        			if(rsetFollowupWOparent.next()){
//		        			deptagency=rsetFollowupWOparent.getString("DEPARTMENT");
//		        			//System.out.println("OLD FAULT DEPARTMENT "+deptagency);
//			        			
//	        			}
//		        		rsetFollowupWOparent.close();
//		        		pstmtFollowupWOparent.close();
//		        	}
//		        	rsetLatestFollowup.close();
//		        	pstmtLatestFollowup.close();
		        	
		        	long endTime = new java.util.Date().getTime();
		        	//System.out.println(new java.util.Date());
		        	//System.out.println(endTime-startTime);
		        	
		        } 
		        
		        
		        if(woid==null || woid.equalsIgnoreCase("null")){
		        	woid="";
		        }
		        if(followupwoidparent==null || followupwoidparent.equalsIgnoreCase("null")){
		        	followupwoidparent="";
		        }
		        if(deptagency==null || deptagency.equalsIgnoreCase("null")){
		        	deptagency="";
		        }
		        if(status==null || status.equalsIgnoreCase("null")){
		        	status="";
		        }
		        if(division==null || division.equalsIgnoreCase("null")){
		        	division="";
		        }
		        
		        SQLstatement = "INSERT INTO DETLOOPDEPTAGENCY "+
		        				"(DADATE,DAREGION,DAINTERSECNO,DETECTORALARM,"+
		        				"NEWFAULT,WOID,FOLLOWUPWOID,DEPTAGENCY,STATUS,DIVISION) "+
		        				"VALUES('"+dadate+"','"+region+"','"+
		        					intersecNum+"','"+detectoralarm+"','"+
		        					newFault+"','"+woid+"','"+
		        					followupwoidparent+"','"+deptagency+"','"+
		        					status+"','"+division+"')";
		        fileOutput.println(SQLstatement);
	        	fileOutput.flush();
		        statement.executeUpdate(SQLstatement);
     	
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
				FileWriter file2 = new FileWriter(".//DLDeptAgencyExceptionErrorLog"+dailylogDate+".txt",true);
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
	
	
}// end public class UpdateDLDeptAgencyProcessing