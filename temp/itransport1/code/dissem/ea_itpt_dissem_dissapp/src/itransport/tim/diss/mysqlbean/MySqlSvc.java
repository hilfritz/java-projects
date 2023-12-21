// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   MySqlSvc.java

package itransport.tim.diss.mysqlbean;

import itransport.tim.diss.loginbean.UserData;
import itransport.tim.diss.mysqlbean.erp.ERPRate;
import itransport.tim.diss.mysqlbean.erp.ERPTimeRange;
import itransport.tim.diss.mysqlbean.erp.ERPZone;
import itransport.tim.diss.mysqlbean.traveltime.EATravelTime;
import itransport.tim.diss.mysqlbean.traveltime.EwaySegTravelTime;
import itransport.tim.diss.mysqlbean.traveltime.EwayTravelTime;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.List;
import java.util.Properties;
import java.util.Vector;

// Referenced classes of package itransport.tim.diss.mysqlbean:
//            Incident, RoadOpening, TechnicalAlarm, TrafficData, 
//            VMSMsg, PasswordProcess

public class MySqlSvc implements Serializable {

	private Connection mMySqlCon_;
	private String mMySqlDBHostname_;
	private String mMySqlDBPort_;
	private String mMySqlDBName_;
	private String mMySqlDBUsername_;
	private String mMySqlDBPassword_;
	private String mErrorLog_;
	Properties mWebSvcProp_;
	private final String OKFlag = "1111";
	private final String NotAvailable = "1001";
	private final String NotRegComp = "1002";
	private final String NotRegSvc = "1003";
	private final String OutLimit = "1004";
	private final String Unknow = "1000";

	public MySqlSvc() {
		this("./data/websvc.prop", true);
	}

	// Overload version to support passing in the location of properties file
	// customProp is not used, only to differentiate between public
	// MySqlSvc(String errorDir)
	public MySqlSvc(String propLocation, boolean customProp) {
		mErrorLog_ = "mysql.log";
		mWebSvcProp_ = null;
		try {
			FileInputStream fIPS = new FileInputStream(propLocation);
			mWebSvcProp_ = new Properties();
			mWebSvcProp_.load(fIPS);
			fIPS.close();
			setHostname(mWebSvcProp_.getProperty("MYSQL_HOSTNAME"));
			setPort(mWebSvcProp_.getProperty("MYSQL_PORT"));
			setDBname(mWebSvcProp_.getProperty("MYSQL_DBNAME"));
			setUsername(mWebSvcProp_.getProperty("WEBSVC_USRENAME"));
			setPassword(mWebSvcProp_.getProperty("WEBSVC_PASSWORD"));
			Class.forName("com.mysql.jdbc.Driver").newInstance();
			DriverManager.setLoginTimeout(120);
		} catch (FileNotFoundException e) {
			System.out
					.println("MySqlSvc: Properties file <./data/websvc.prop> not found");
			System.out
					.println("MySqlSvc: Exact Properties file trying to load: "
							+ new File(propLocation).getAbsolutePath()
									.toString());
		} catch (IOException e) {
			System.out
					.println("MySqlSvc: IO exception when reading properties file not found");
		} catch (Exception e) {
			System.err.println(this);
			System.err.println(e);
		}
	}

	public MySqlSvc(String errorDir) {
		mErrorLog_ = "mysql.log";
		mWebSvcProp_ = null;
		try {
			mMySqlDBHostname_ = "localhost";
			mMySqlDBPort_ = "3306";
			mMySqlDBName_ = "DissemDB";
			mMySqlDBUsername_ = "DissemCorba";
			mMySqlDBPassword_ = "i-tpt$03";
			Class.forName("com.mysql.jdbc.Driver").newInstance();
			if (errorDir.equals(""))
				mErrorLog_ = "mysql.log";
			else
				mErrorLog_ = String.valueOf(String.valueOf(errorDir)).concat(
						"/mysql.log");
			DriverManager.setLoginTimeout(120);
		} catch (Exception e) {
			System.err.println(this);
			System.err.println(e);
			System.exit(1);
		}
	}

	public void setHostname(String host) {
		mMySqlDBHostname_ = host;
	}

	public String getHostname() {
		return mMySqlDBHostname_;
	}

	public void setDBname(String db) {
		mMySqlDBName_ = db;
	}

	public String getDBname() {
		return mMySqlDBName_;
	}

	public void setPort(String port) {
		mMySqlDBPort_ = port;
	}

	public String getPort() {
		return mMySqlDBPort_;
	}

	public void setUsername(String user) {
		mMySqlDBUsername_ = user;
	}

	public String getUsername() {
		return mMySqlDBUsername_;
	}

	public void setPassword(String pwd) {
		mMySqlDBPassword_ = PasswordProcess.decrypt(pwd);
	}

	public String getPassword() {
		return mMySqlDBPassword_;
	}

	private void errorLog(Exception e, String msg) {
		try {
			System.out.println("errorLog:" + msg);
			Calendar exceptionTime = Calendar.getInstance();
			Timestamp ts = new Timestamp(exceptionTime.getTime().getTime());
			e.printStackTrace();
			PrintWriter pw = new PrintWriter(new FileOutputStream(mErrorLog_,
					true));
			pw.print(String.valueOf(String.valueOf((new StringBuffer(
					"\nMySqlSvc: ")).append(msg).append(". Time: ").append(ts)
					.append(" -\n"))));
			pw.print(e);
			pw.close();
		} catch (FileNotFoundException error) {
			System.out
					.println("errorLog-MySqlSvc: Error log file not found error -");
			System.out.println(mErrorLog_);
			error.printStackTrace();
		} catch (IOException error) {
			System.out
					.println("errorLog-MySqlSvc: IOException writing error log -");
			error.printStackTrace();
		} catch (Exception error) {
			System.out
					.println("errorLog-MySqlSvc: Exception writing error log -");
			error.printStackTrace();
		}
	}

	private void errorSql(String[] query) {
		try {
			PrintWriter pw = new PrintWriter(new FileOutputStream(mErrorLog_,
					true));
			pw.print(String.valueOf(String.valueOf((new StringBuffer(
					"\nMySqlSvc: ")).append("problem sql").append(" -\n"))));

			for (String sql : query) {
				pw.print(sql);
				pw.print("\n");
			}

			pw.close();
		} catch (FileNotFoundException error) {
			System.out
					.println("errorSql-MySqlSvc: Error log file not found error -");
			System.out.println(mErrorLog_);
			for (String sql : query) {
				System.out.println(sql);
				;
			}
			error.printStackTrace();
		} catch (IOException error) {
			System.out
					.println("errorSql-MySqlSvc: IOException writing error log -");
			for (String sql : query) {
				System.out.println(sql);
				
			}
			error.printStackTrace();
		} catch (Exception error) {
			System.out
					.println("errorSql-MySqlSvc: Exception writing error log -");
			for (String sql : query) {
				System.out.println(sql);
				
			}
			error.printStackTrace();
		}
	}

	public boolean connect() {
		String connectionString = String.valueOf((new StringBuffer(
				"jdbc:mysql://")).append(mMySqlDBHostname_).append(":")
				.append(mMySqlDBPort_).append("/").append(mMySqlDBName_)
				.append("?user=").append(mMySqlDBUsername_)
				.append("&password=").append(mMySqlDBPassword_));
		try {
			mMySqlCon_ = DriverManager.getConnection(connectionString);
		} catch (Exception e) {
			errorLog(e,
					"MySQL DB server connection error with connection String ["
							+ connectionString + "]");
			boolean flag = false;
			return flag;
		}
		return true;
	}

	public void disconnect() {
		try {
			mMySqlCon_.close();
		} catch (Exception e) {
			errorLog(e, "MySQL DB server disconnection error");
		}
	}

	public int executeUpdate(String query) {
		int nRecord = -1;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			nRecord = stmt.executeUpdate(query);
			stmt.close();
		} catch (Exception e) {
			// record error sql
			System.out.println("executeUpdate error!");
			System.out.println(e);
			System.out.println(query);

			errorLog(e, "Execute Update records error");
			byte byte0 = -1;
			return byte0;
		}
		return nRecord;
	}

	public int[] executeBatch(String query[]) {
		int nRecord[] = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			for (int i = 0; i < query.length; i++)
				stmt.addBatch(query[i]);

			stmt.setQueryTimeout(300);
			nRecord = stmt.executeBatch();
			stmt.close();
		} catch (Exception e) {
			// record error sql
			System.out.println("executeBatch error!");
			System.out.println(e);

			errorLog(e, "Execute batch records error");
			errorSql(query);
			int ai[] = null;
			return ai;
		}
		return nRecord;
	}

	public int[] executeInsertBatch(Vector<Incident> incidents,
			String tableName, boolean toDispatchOrSimTable) {
		int nRecord[] = null;
		byte congtStatus = 0;
		String tmcEnd = "0";
		int tpegVersion = 1;
		byte displayable = 1;
		String allIRStr = "";
		String insertSqlStr = "";
		byte important = 0;

		PreparedStatement pstmt = null;

		if (toDispatchOrSimTable) {
			insertSqlStr = "INSERT INTO "
					+ tableName
					+ " ("
					+ "IR_ID,ZONE_ID,TYPE,START_DATE,END_DATE,ROADNAME,DIR,UP_POINT,DN_POINT,"
					+ "UP_LINK_ID,DN_LINK_ID,START_X_COOR,START_Y_COOR,END_X_COOR,END_Y_COOR,"
					+ "UP_NODE_ID,DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC,DIST_TO_UPNODE,LOC_TYPE,"
					+ "LOC_CODE,LOC_DETAIL,LANE_BLOCKAGE,SOURCE,CONGT_STATUS,CONGT_START_DATE,"
					+ "CONGT_END_DATE,Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR,TIME_OF_REMOVAL,"
					+ "TYPE_DETAIL,FATAL_NO,SERIOUS_NO,SLIGHT_NO,MSG,COMMENTS,VERI_STATE,DISPATCH_VRS,"
					+ "DISPATCH_LTM,NB_OF_VEH,TMC_END,TPEG_VERSION,DISPLAY_ID,CAUSE,"
					+ "IMPORTANT,OTHER_SOURCE,CAM_ID,DIST_TO_LINK_UPNODE,UP_NODE_SITE_ID,DN_NODE_SITE_ID,"
					+ "MAX_Q_LENGTH,TUNNEL_X,TUNNEL_Y,FAX_COMMENTS) "
					+ "VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
					+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		} else {
			insertSqlStr = "INSERT INTO "
					+ tableName
					+ " ("
					+ "IR_ID,ZONE_ID,TYPE,START_DATE,END_DATE,ROADNAME,DIR,UP_POINT,DN_POINT,"
					+ "UP_LINK_ID,DN_LINK_ID,START_X_COOR,START_Y_COOR,END_X_COOR,END_Y_COOR,"
					+ "UP_NODE_ID,DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC,DIST_TO_UPNODE,LOC_TYPE,"
					+ "LOC_CODE,LOC_DETAIL,LANE_BLOCKAGE,SOURCE,CONGT_STATUS,CONGT_START_DATE,"
					+ "CONGT_END_DATE,Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR,TIME_OF_REMOVAL,"
					+ "TYPE_DETAIL,FATAL_NO,SERIOUS_NO,SLIGHT_NO,MSG,COMMENTS,VERI_STATE,DISPATCH_VRS,"
					+ "DISPATCH_LTM,NB_OF_VEH,TMC_END,TPEG_VERSION,DISPLAYABLE,DISPLAY_ID,CAUSE,"
					+ "IMPORTANT,OTHER_SOURCE,CAM_ID,DIST_TO_LINK_UPNODE,UP_NODE_SITE_ID,DN_NODE_SITE_ID,"
					+ "MAX_Q_LENGTH,TUNNEL_X,TUNNEL_Y,FAX_COMMENTS) "
					+ "VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
					+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		}

		// record all IR ID for tracing error
		for (Incident tempIC : incidents) {
			allIRStr += String.valueOf(tempIC.getIRID());
			allIRStr += ",";
		}

		allIRStr = allIRStr.substring(0, allIRStr.length() - 1);

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			pstmt = mMySqlCon_.prepareStatement(insertSqlStr);

			for (Incident tempIC : incidents) {
				if (tempIC.getCongStatus())
					congtStatus = 1;
				else
					congtStatus = 0;
				important = (byte) (tempIC.getImportant() == 1 ? 0 : 1); // IR_Item.java
																			// in
																			// OIE
																			// converts
																			// true/false
																			// to
																			// 0/1.
																			// To
																			// minimize
																			// the
																			// impact,
																			// fix
																			// the
																			// conversion
																			// here.

				pstmt.setInt(1, tempIC.getIRID());
				pstmt.setInt(2, tempIC.getZoneID());
				pstmt.setInt(3, tempIC.getType());
				pstmt.setTimestamp(4, tempIC.getStartDateTimeStamp());
				pstmt.setTimestamp(5, tempIC.getEndDateTimeStamp());
				pstmt.setString(6, tempIC.getRoadname());
				pstmt.setInt(7, tempIC.getDir());
				pstmt.setFloat(8, tempIC.getUpPt());
				pstmt.setFloat(9, tempIC.getDnPt());
				pstmt.setInt(10, tempIC.getUplink());
				pstmt.setInt(11, tempIC.getDnlink());
				pstmt.setFloat(12, (float) tempIC.getStartXCoor());
				pstmt.setFloat(13, (float) tempIC.getStartYCoor());
				pstmt.setFloat(14, (float) tempIC.getEndXCoor());
				pstmt.setFloat(15, (float) tempIC.getEndYCoor());
				pstmt.setInt(16, tempIC.getUpNodeID());
				pstmt.setInt(17, tempIC.getDnNodeID());
				pstmt.setString(18, tempIC.getUpNodeDesc());
				pstmt.setString(19, tempIC.getDnNodeDesc());
				pstmt.setInt(20, tempIC.getDistToUpNode());
				pstmt.setInt(21, tempIC.getLocType());
				pstmt.setInt(22, tempIC.getLocCode());
				pstmt.setString(23, tempIC.getLocDetail());
				pstmt.setString(24, tempIC.getLaneBlk());
				pstmt.setInt(25, tempIC.getSource());
				pstmt.setByte(26, congtStatus);
				pstmt.setTimestamp(27, tempIC.getCongtStartDateTimeStamp());
				pstmt.setTimestamp(28, tempIC.getCongtEndDateTimeStamp());
				pstmt.setFloat(29, (float) tempIC.getQEndPt());
				pstmt.setFloat(30, (float) tempIC.getQEndXCoor());
				pstmt.setFloat(31, (float) tempIC.getQEndYCoor());
				pstmt.setTimestamp(32, tempIC.getTimeOfRemovalTimeStamp());
				pstmt.setInt(33, tempIC.getTypeDetail());
				pstmt.setInt(34, tempIC.getNoOfFatal());
				pstmt.setInt(35, tempIC.getNoOfSerious());
				pstmt.setInt(36, tempIC.getNoOfSlight());
				pstmt.setString(37, tempIC.getMsg());
				pstmt.setString(38, tempIC.getComments());
				pstmt.setInt(39, tempIC.getVeriState());
				pstmt.setTimestamp(40, tempIC.getDispatchVRSTimeStamp());
				pstmt.setTimestamp(41, tempIC.getDispatchLTMTimeStamp());
				pstmt.setInt(42, tempIC.getNbOfVeh());
				pstmt.setString(43, tmcEnd);
				pstmt.setInt(44, tpegVersion);

				if (toDispatchOrSimTable) {
					pstmt.setInt(45, tempIC.getDisplayID());
					pstmt.setInt(46, tempIC.getCauseID());
					pstmt.setByte(47, important);
					pstmt.setString(48, tempIC.getOtherSource());
					pstmt.setString(49, tempIC.getCamID());
					pstmt.setFloat(50, (float) tempIC.getLinkUpNodeDist());
					pstmt.setInt(51, tempIC.getUpNodeSiteID());
					pstmt.setInt(52, tempIC.getDnNodeSiteID());
					pstmt.setFloat(53, (float) tempIC.getMaxQLength());
					pstmt.setFloat(54, (float) tempIC.getTunnelX());
					pstmt.setFloat(55, (float) tempIC.getTunnelY());
					pstmt.setString(56, tempIC.getFaxComments());
				} else {
					pstmt.setByte(45, displayable);
					pstmt.setInt(46, tempIC.getDisplayID());
					pstmt.setInt(47, tempIC.getCauseID());
					pstmt.setByte(48, important);
					pstmt.setString(49, tempIC.getOtherSource());
					pstmt.setString(50, tempIC.getCamID());
					pstmt.setFloat(51, (float) tempIC.getLinkUpNodeDist());
					pstmt.setInt(52, tempIC.getUpNodeSiteID());
					pstmt.setInt(53, tempIC.getDnNodeSiteID());
					pstmt.setFloat(54, (float) tempIC.getMaxQLength());
					pstmt.setFloat(55, (float) tempIC.getTunnelX());
					pstmt.setFloat(56, (float) tempIC.getTunnelY());
					pstmt.setString(57, tempIC.getFaxComments());
				}

				pstmt.addBatch();
			}

			nRecord = pstmt.executeBatch();
			if (nRecord != null) {
				System.out.println("executeInsertBatch|" + tableName + "|"
						+ nRecord.length + "|" + allIRStr);
			}
		} catch (Exception e) {
			System.out.println("executeInsertBatch error!");
			System.out.println(allIRStr);
			System.out.println(e);

			errorLog(e, "executeInsertBatch error");
			nRecord = null;
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
					pstmt = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing pstmt in executeInsertBatch");
				}
			}
		}

		return nRecord;
	}

	public int[] executeUpdateBatch(Vector<Incident> incidents,
			String tableName, boolean toDispatchOrSimTable) {
		int nRecord[] = null;
		String allIRStr = "";
		byte congtStatus = 0;
		String tmcEnd = "0";
		byte displayable = 1;
		String updateSqlStr = "";
		byte important = 0;

		PreparedStatement tpegPstmt = null;
		PreparedStatement updatePstmt = null;
		ResultSet rs = null;

		String getTPEGVersionStr = "SELECT TPEG_VERSION FROM " + tableName
				+ " WHERE IR_ID = ?";

		if (toDispatchOrSimTable) {
			updateSqlStr = "UPDATE "
					+ tableName
					+ " SET "
					+ "ZONE_ID=?,TYPE=?,START_DATE=?,END_DATE=?,ROADNAME=?,DIR=?,UP_POINT=?,DN_POINT=?,"
					+ "UP_LINK_ID=?,DN_LINK_ID=?,START_X_COOR=?,START_Y_COOR=?,END_X_COOR=?,END_Y_COOR=?,"
					+ "UP_NODE_ID=?,DN_NODE_ID=?,UP_NODE_DESC=?,DN_NODE_DESC=?,DIST_TO_UPNODE=?,LOC_TYPE=?,"
					+ "LOC_CODE=?,LOC_DETAIL=?,LANE_BLOCKAGE=?,SOURCE=?,CONGT_STATUS=?,CONGT_START_DATE=?,"
					+ "CONGT_END_DATE=?,Q_END_POINT=?,Q_END_X_COOR=?,Q_END_Y_COOR=?,TIME_OF_REMOVAL=?,"
					+ "TYPE_DETAIL=?,FATAL_NO=?,SERIOUS_NO=?,SLIGHT_NO=?,MSG=?,COMMENTS=?,VERI_STATE=?,DISPATCH_VRS=?,"
					+ "DISPATCH_LTM=?,NB_OF_VEH=?,TMC_END=?,TPEG_VERSION=?,DISPLAY_ID=?,CAUSE=?,"
					+ "IMPORTANT=?,OTHER_SOURCE=?,CAM_ID=?,DIST_TO_LINK_UPNODE=?,UP_NODE_SITE_ID=?,DN_NODE_SITE_ID=?,"
					+ "MAX_Q_LENGTH=?,TUNNEL_X=?,TUNNEL_Y=?,FAX_COMMENTS=? "
					+ ((tableName == "INCIDENT_HIS") ? ", LAST_UPDATE_TIME=?"
							: "") + " WHERE IR_ID=?";
		} else {
			updateSqlStr = "UPDATE "
					+ tableName
					+ " SET "
					+ "ZONE_ID=?,TYPE=?,START_DATE=?,END_DATE=?,ROADNAME=?,DIR=?,UP_POINT=?,DN_POINT=?,"
					+ "UP_LINK_ID=?,DN_LINK_ID=?,START_X_COOR=?,START_Y_COOR=?,END_X_COOR=?,END_Y_COOR=?,"
					+ "UP_NODE_ID=?,DN_NODE_ID=?,UP_NODE_DESC=?,DN_NODE_DESC=?,DIST_TO_UPNODE=?,LOC_TYPE=?,"
					+ "LOC_CODE=?,LOC_DETAIL=?,LANE_BLOCKAGE=?,SOURCE=?,CONGT_STATUS=?,CONGT_START_DATE=?,"
					+ "CONGT_END_DATE=?,Q_END_POINT=?,Q_END_X_COOR=?,Q_END_Y_COOR=?,TIME_OF_REMOVAL=?,"
					+ "TYPE_DETAIL=?,FATAL_NO=?,SERIOUS_NO=?,SLIGHT_NO=?,MSG=?,COMMENTS=?,VERI_STATE=?,DISPATCH_VRS=?,"
					+ "DISPATCH_LTM=?,NB_OF_VEH=?,TMC_END=?,TPEG_VERSION=?,DISPLAYABLE=?,DISPLAY_ID=?,CAUSE=?,"
					+ "IMPORTANT=?,OTHER_SOURCE=?,CAM_ID=?,DIST_TO_LINK_UPNODE=?,UP_NODE_SITE_ID=?,DN_NODE_SITE_ID=?,"
					+ "MAX_Q_LENGTH=?,TUNNEL_X=?,TUNNEL_Y=?,FAX_COMMENTS=? "
					+ ((tableName == "INCIDENT_HIS") ? ", LAST_UPDATE_TIME=?"
							: "") + " WHERE IR_ID=?";
		}

		// record all IR ID for tracing error
		for (Incident tempIC : incidents) {
			allIRStr += String.valueOf(tempIC.getIRID());
			allIRStr += ",";
		}

		allIRStr = allIRStr.substring(0, allIRStr.length() - 1);

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			tpegPstmt = mMySqlCon_.prepareStatement(getTPEGVersionStr);
			updatePstmt = mMySqlCon_.prepareStatement(updateSqlStr);

			rs = null;

			for (Incident tempIC : incidents) {
				int tpegVersion = 0;

				if (tempIC.getCongStatus())
					congtStatus = 1;
				else
					congtStatus = 0;
				important = (byte) (tempIC.getImportant() == 1 ? 0 : 1); // IR_Item.java
																			// in
																			// OIE
																			// converts
																			// true/false
																			// to
																			// 0/1.
																			// To
																			// minimize
																			// the
																			// impact,
																			// fix
																			// the
																			// conversion
																			// here.

				tpegPstmt.setInt(1, tempIC.getIRID());
				rs = tpegPstmt.executeQuery();

				while (rs.next()) {
					tpegVersion = rs.getInt("TPEG_VERSION");
				}

				updatePstmt.setInt(1, tempIC.getZoneID());
				updatePstmt.setInt(2, tempIC.getType());
				updatePstmt.setTimestamp(3, tempIC.getStartDateTimeStamp());
				updatePstmt.setTimestamp(4, tempIC.getEndDateTimeStamp());
				updatePstmt.setString(5, tempIC.getRoadname());
				updatePstmt.setInt(6, tempIC.getDir());
				updatePstmt.setFloat(7, tempIC.getUpPt());
				updatePstmt.setFloat(8, tempIC.getDnPt());
				updatePstmt.setInt(9, tempIC.getUplink());
				updatePstmt.setInt(10, tempIC.getDnlink());
				updatePstmt.setFloat(11, (float) tempIC.getStartXCoor());
				updatePstmt.setFloat(12, (float) tempIC.getStartYCoor());
				updatePstmt.setFloat(13, (float) tempIC.getEndXCoor());
				updatePstmt.setFloat(14, (float) tempIC.getEndYCoor());
				updatePstmt.setInt(15, tempIC.getUpNodeID());
				updatePstmt.setInt(16, tempIC.getDnNodeID());
				updatePstmt.setString(17, tempIC.getUpNodeDesc());
				updatePstmt.setString(18, tempIC.getDnNodeDesc());
				updatePstmt.setInt(19, tempIC.getDistToUpNode());
				updatePstmt.setInt(20, tempIC.getLocType());
				updatePstmt.setInt(21, tempIC.getLocCode());
				updatePstmt.setString(22, tempIC.getLocDetail());
				updatePstmt.setString(23, tempIC.getLaneBlk());
				updatePstmt.setInt(24, tempIC.getSource());
				updatePstmt.setByte(25, congtStatus);
				updatePstmt.setTimestamp(26,
						tempIC.getCongtStartDateTimeStamp());
				updatePstmt.setTimestamp(27, tempIC.getCongtEndDateTimeStamp());
				updatePstmt.setFloat(28, (float) tempIC.getQEndPt());
				updatePstmt.setFloat(29, (float) tempIC.getQEndXCoor());
				updatePstmt.setFloat(30, (float) tempIC.getQEndYCoor());
				updatePstmt
						.setTimestamp(31, tempIC.getTimeOfRemovalTimeStamp());
				updatePstmt.setInt(32, tempIC.getTypeDetail());
				updatePstmt.setInt(33, tempIC.getNoOfFatal());
				updatePstmt.setInt(34, tempIC.getNoOfSerious());
				updatePstmt.setInt(35, tempIC.getNoOfSlight());
				updatePstmt.setString(36, tempIC.getMsg());
				updatePstmt.setString(37, tempIC.getComments());
				updatePstmt.setInt(38, tempIC.getVeriState());
				updatePstmt.setTimestamp(39, tempIC.getDispatchVRSTimeStamp());
				updatePstmt.setTimestamp(40, tempIC.getDispatchLTMTimeStamp());
				updatePstmt.setInt(41, tempIC.getNbOfVeh());
				updatePstmt.setString(42, tmcEnd);
				updatePstmt.setInt(43, tpegVersion + 1);

				if (toDispatchOrSimTable) {
					updatePstmt.setInt(44, tempIC.getDisplayID());
					updatePstmt.setInt(45, tempIC.getCauseID());
					updatePstmt.setByte(46, important);
					updatePstmt.setString(47, tempIC.getOtherSource());
					updatePstmt.setString(48, tempIC.getCamID());
					updatePstmt
							.setFloat(49, (float) tempIC.getLinkUpNodeDist());
					updatePstmt.setInt(50, tempIC.getUpNodeSiteID());
					updatePstmt.setInt(51, tempIC.getDnNodeSiteID());
					updatePstmt.setFloat(52, (float) tempIC.getMaxQLength());
					updatePstmt.setFloat(53, (float) tempIC.getTunnelX());
					updatePstmt.setFloat(54, (float) tempIC.getTunnelY());
					updatePstmt.setString(55, tempIC.getFaxComments());
					
					if (tableName == "INCIDENT_HIS") {
						updatePstmt.setTimestamp(56,
								new Timestamp(System.currentTimeMillis()));
						updatePstmt.setInt(57, tempIC.getIRID());
					} else {
						updatePstmt.setInt(56, tempIC.getIRID());
					}
				} else {
					updatePstmt.setByte(44, displayable);
					updatePstmt.setInt(45, tempIC.getDisplayID());
					updatePstmt.setInt(46, tempIC.getCauseID());
					updatePstmt.setByte(47, important);
					updatePstmt.setString(48, tempIC.getOtherSource());
					updatePstmt.setString(49, tempIC.getCamID());
					updatePstmt
							.setFloat(50, (float) tempIC.getLinkUpNodeDist());
					updatePstmt.setInt(51, tempIC.getUpNodeSiteID());
					updatePstmt.setInt(52, tempIC.getDnNodeSiteID());
					updatePstmt.setFloat(53, (float) tempIC.getMaxQLength());
					updatePstmt.setFloat(54, (float) tempIC.getTunnelX());
					updatePstmt.setFloat(55, (float) tempIC.getTunnelY());
					updatePstmt.setString(56, tempIC.getFaxComments());
					if (tableName == "INCIDENT_HIS") {
						updatePstmt.setTimestamp(57,
								new Timestamp(System.currentTimeMillis()));
						updatePstmt.setInt(58, tempIC.getIRID());
					} else {
						updatePstmt.setInt(57, tempIC.getIRID());
					}
				}

				updatePstmt.addBatch();
			}

			nRecord = updatePstmt.executeBatch();
			if (nRecord != null) {
				System.out.println("executeUpdateBatch|" + tableName + "|"
						+ nRecord.length + "|" + allIRStr);
			}
		} catch (Exception e) {
			System.out.println("executeUpdateBatch error!");
			System.out.println(allIRStr);
			System.out.println(e);

			errorLog(e, "executeUpdateBatch error");
			nRecord = null;
		} finally {
			if (updatePstmt != null) {
				try {
					updatePstmt.close();
					updatePstmt = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing updatePstmt in executeUpdateBatch");
				}
			}

			if (tpegPstmt != null) {
				try {
					tpegPstmt.close();
					tpegPstmt = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing tpegPstmt in executeUpdateBatch");
				}
			}

			if (rs != null) {
				try {
					rs.close();
					rs = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing rs in executeUpdateBatch");
				}
			}
		}

		return nRecord;
	}

	public int[] executeUpdateBatchSync(Vector<Incident> incidents,
			String tableName) {
		int nRecord[] = null;
		String allIRStr = "";
		byte congtStatus = 0;
		byte displayable = 1;
		String updateSqlStr = "";
		byte important = 0;

		PreparedStatement tpegPstmt = null;
		PreparedStatement updatePstmt = null;
		ResultSet rs = null;

		updateSqlStr = "UPDATE "
				+ tableName
				+ " SET "
				+ "ZONE_ID=?,TYPE=?,START_DATE=?,END_DATE=?,ROADNAME=?,DIR=?,UP_POINT=?,DN_POINT=?,"
				+ "UP_LINK_ID=?,DN_LINK_ID=?,START_X_COOR=?,START_Y_COOR=?,END_X_COOR=?,END_Y_COOR=?,"
				+ "UP_NODE_ID=?,DN_NODE_ID=?,UP_NODE_DESC=?,DN_NODE_DESC=?,DIST_TO_UPNODE=?,LOC_TYPE=?,"
				+ "LOC_CODE=?,LOC_DETAIL=?,LANE_BLOCKAGE=?,SOURCE=?,CONGT_STATUS=?,CONGT_START_DATE=?,"
				+ "CONGT_END_DATE=?,Q_END_POINT=?,Q_END_X_COOR=?,Q_END_Y_COOR=?,"
				+ "COMMENTS=?,VERI_STATE=?,DISPATCH_VRS=?,"
				+ "DISPATCH_LTM=?,NB_OF_VEH=?,DISPLAYABLE=?,CAUSE=?,"
				+ "IMPORTANT=?,OTHER_SOURCE=?,CAM_ID=?,"
				+ "TUNNEL_X=?,TUNNEL_Y=?,FAX_COMMENTS=? "
				+ ", LAST_UPDATE_TIME=?" + " WHERE IR_ID=?";

		// record all IR ID for tracing error
		for (Incident tempIC : incidents) {
			allIRStr += String.valueOf(tempIC.getIRID());
			allIRStr += ",";
		}

		allIRStr = allIRStr.substring(0, allIRStr.length() - 1);

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			updatePstmt = mMySqlCon_.prepareStatement(updateSqlStr);

			rs = null;

			for (Incident tempIC : incidents) {

				if (tempIC.getCongStatus())
					congtStatus = 1;
				else
					congtStatus = 0;
				important = (byte) (tempIC.getImportant() == 1 ? 0 : 1); // IR_Item.java
																			// in
																			// OIE
																			// converts
																			// true/false
																			// to
																			// 0/1.
																			// To
																			// minimize
																			// the
																			// impact,
																			// fix
																			// the
																			// conversion
																			// here.

				updatePstmt.setInt(1, tempIC.getZoneID());
				updatePstmt.setInt(2, tempIC.getType());
				updatePstmt.setTimestamp(3, tempIC.getStartDateTimeStamp());
				updatePstmt.setTimestamp(4, tempIC.getEndDateTimeStamp());
				updatePstmt.setString(5, tempIC.getRoadname());
				updatePstmt.setInt(6, tempIC.getDir());
				updatePstmt.setFloat(7, tempIC.getUpPt());
				updatePstmt.setFloat(8, tempIC.getDnPt());
				updatePstmt.setInt(9, tempIC.getUplink());
				updatePstmt.setInt(10, tempIC.getDnlink());
				updatePstmt.setFloat(11, (float) tempIC.getStartXCoor());
				updatePstmt.setFloat(12, (float) tempIC.getStartYCoor());
				updatePstmt.setFloat(13, (float) tempIC.getEndXCoor());
				updatePstmt.setFloat(14, (float) tempIC.getEndYCoor());
				updatePstmt.setInt(15, tempIC.getUpNodeID());
				updatePstmt.setInt(16, tempIC.getDnNodeID());
				updatePstmt.setString(17, tempIC.getUpNodeDesc());
				updatePstmt.setString(18, tempIC.getDnNodeDesc());
				updatePstmt.setInt(19, tempIC.getDistToUpNode());
				updatePstmt.setInt(20, tempIC.getLocType());
				updatePstmt.setInt(21, tempIC.getLocCode());
				updatePstmt.setString(22, tempIC.getLocDetail());
				updatePstmt.setString(23, tempIC.getLaneBlk());
				updatePstmt.setInt(24, tempIC.getSource());
				updatePstmt.setByte(25, congtStatus);
				updatePstmt.setTimestamp(26,
						tempIC.getCongtStartDateTimeStamp());
				updatePstmt.setTimestamp(27, tempIC.getCongtEndDateTimeStamp());
				updatePstmt.setFloat(28, (float) tempIC.getQEndPt());
				updatePstmt.setFloat(29, (float) tempIC.getQEndXCoor());
				updatePstmt.setFloat(30, (float) tempIC.getQEndYCoor());

				updatePstmt.setString(31, tempIC.getComments());
				updatePstmt.setInt(32, tempIC.getVeriState());
				updatePstmt.setTimestamp(33, tempIC.getDispatchVRSTimeStamp());
				updatePstmt.setTimestamp(34, tempIC.getDispatchLTMTimeStamp());
				updatePstmt.setInt(35, tempIC.getNbOfVeh());
				updatePstmt.setByte(36, displayable);

				updatePstmt.setInt(37, tempIC.getCauseID());
				updatePstmt.setByte(38, important);
				updatePstmt.setString(39, tempIC.getOtherSource());
				updatePstmt.setString(40, tempIC.getCamID());

				updatePstmt.setFloat(41, (float) tempIC.getTunnelX());
				updatePstmt.setFloat(42, (float) tempIC.getTunnelY());
				updatePstmt.setString(43, tempIC.getFaxComments());

				updatePstmt.setTimestamp(44,
						new Timestamp(System.currentTimeMillis()));
				updatePstmt.setInt(45, tempIC.getIRID());
				updatePstmt.addBatch();
			}

			nRecord = updatePstmt.executeBatch();
			if (nRecord != null) {
				System.out.println("executeUpdateBatchSync|" + tableName + "|"
						+ nRecord.length + "|" + allIRStr);
			}
		} catch (Exception e) {
			System.out.println("executeUpdateBatchSync error!");
			System.out.println(allIRStr);
			System.out.println(e);

			errorLog(e, "executeUpdateBatchSync error");
			nRecord = null;
		} finally {
			if (updatePstmt != null) {
				try {
					updatePstmt.close();
					updatePstmt = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing updatePstmt in executeUpdateBatchSync");
				}
			}

			if (tpegPstmt != null) {
				try {
					tpegPstmt.close();
					tpegPstmt = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing tpegPstmt in executeUpdateBatchSync");
				}
			}

			if (rs != null) {
				try {
					rs.close();
					rs = null;
				} catch (Exception e) {
					System.out
							.println("Exception when closing rs in executeUpdateBatchSync");
				}
			}
		}

		return nRecord;
	}

	public Connection getConnection() {
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			return mMySqlCon_;
		} catch (Exception e) {
			errorLog(e, "getPreparedStatement error");
			return null;
		}
	}

	public void executeDelete(String query) {
		Statement stmt = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			stmt.execute(query);
			stmt.close();
		} catch (Exception e) {
			// record error sql
			System.out.println("executeDelete error!");
			System.out.println(e);
			System.out.println(query);

			errorLog(e, "Execute Delete records error");
		}
	}

	public ResultSetMetaData retrieveMetaData(String table) {
		ResultSetMetaData metaData;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record = stmt.executeQuery("select * from ".concat(String
					.valueOf(String.valueOf(table))));
			metaData = record.getMetaData();
			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Retrieve meta data error");
			ResultSetMetaData resultsetmetadata = null;
			return resultsetmetadata;
		}
		return metaData;
	}

	public String convertIntArrayToString(int[] intList, String delimiter) {
		String output = "";
		for (int val : intList) {
			if (output.length() > 0) {
				output += ",";
			}

			output += val;
		}

		return output;
	}

	public Vector retrieveVectRecord(String query) {
		Vector result = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record = stmt.executeQuery(query);
			int noCol = record.getMetaData().getColumnCount();
			Object resultArray[];
			for (; record.next(); result.add(((Object) (resultArray)))) {
				resultArray = new Object[noCol];
				for (int i = 1; i < noCol + 1; i++)
					resultArray[i - 1] = record.getObject(i);

			}

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Retrieve records error");
			Vector vector = null;
			return vector;
		}
		return result;
	}

	public Vector<Incident> retrieveIncident_Full(String sdate, String edate) {
		Vector<Incident> vecResult = new Vector<Incident>();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			StringBuffer sb = new StringBuffer();
			// return LIVE IR (no end time) + Over IR End time between specific timing - 20180917
			sb.append("SELECT * FROM INCIDENT_HIS WHERE DISPLAYABLE IS TRUE AND ")
					.append("(END_DATE IS NULL OR (VERI_STATE = 4 AND END_DATE >='" + sdate + "'");
			if (edate != null) {
				sb.append("AND END_DATE<='" + edate + "'");
			}
			sb.append(")) ORDER BY START_DATE DESC");

			System.out.println("retrieveIncident_Full: " + sb.toString());

			ResultSet record;

			record = stmt.executeQuery(sb.toString());

			Incident result = null;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Incident records error");
			vecResult = null;
			return vecResult;
		}

		return vecResult;
	}
	
	public Vector<Incident> retrieveIncident_FullSync(String sdate, String edate) {
		Vector<Incident> vecResult = new Vector<Incident>();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			StringBuffer sb = new StringBuffer();
			// return LIVE IR (no end time) + Over IR End time between specific timing - 20180917
			sb.append("SELECT * FROM INCIDENT_HIS WHERE DISPLAYABLE IS TRUE AND ")
					.append("((LAST_UPDATE_TIME >='" + sdate + "'")
					.append(") OR (END_DATE IS NULL OR (VERI_STATE = 4 AND END_DATE >='"+ sdate + "'");
			if (edate != null) {
				sb.append("AND END_DATE<='" + edate + "'");
			}
			sb.append("))) ORDER BY START_DATE DESC");

			System.out.println("retrieveIncident_FullSync: " + sb.toString());

			ResultSet record;

			record = stmt.executeQuery(sb.toString());

			Incident result = null;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Incident records error");
			vecResult = null;
			return vecResult;
		}

		return vecResult;
	}

	public Vector retrieveIncident(String sdate, String edate, boolean currentF) {
		Vector vecResult = new Vector();
		Calendar currentCal = Calendar.getInstance();
		Timestamp currentTime = new Timestamp(currentCal.getTime().getTime());
		Calendar tempTime = Calendar.getInstance();
		tempTime.add(Calendar.DAY_OF_YEAR, -2);
		Timestamp validDateRange = new Timestamp(tempTime.getTime().getTime());
		tempTime = Calendar.getInstance();
		tempTime.add(Calendar.MINUTE, -15);
		Timestamp UpperTimeLimit = new Timestamp(tempTime.getTime().getTime());
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (currentF) {
				StringBuffer sb = new StringBuffer();
				sb.append("SELECT * FROM ");
				sb.append("( ");
				sb.append("( ");
				sb.append("SELECT ");
				sb.append("IR_ID, " + "ZONE_ID, " + "TYPE, " + "START_DATE, "
						+ "END_DATE, " + "ROADNAME, " + "DIR, " + "UP_POINT, "
						+ "DN_POINT, " + "UP_LINK_ID, " + "DN_LINK_ID, "
						+ "START_X_COOR, " + "START_Y_COOR, " + "END_X_COOR, "
						+ "END_Y_COOR, " + "UP_NODE_ID, " + "DN_NODE_ID, "
						+ "UP_NODE_DESC, " + "DN_NODE_DESC, "
						+ "DIST_TO_UPNODE, " + "LOC_TYPE, " + "LOC_CODE, "
						+ "LOC_DETAIL, " + "LANE_BLOCKAGE, " + "SOURCE, "
						+ "CONGT_STATUS, " + "CONGT_START_DATE, "
						+ "CONGT_END_DATE, " + "Q_END_POINT, "
						+ "Q_END_X_COOR, " + "Q_END_Y_COOR, "
						+ "TIME_OF_REMOVAL, " + "TYPE_DETAIL, " + "FATAL_NO, "
						+ "SERIOUS_NO, " + "SLIGHT_NO, " + "MSG, "
						+ "COMMENTS, " + "VERI_STATE, " + "DISPATCH_VRS, "
						+ "DISPATCH_LTM, " + "NB_OF_VEH, " + "TMC_END, "
						+ "TPEG_VERSION, " + "DISPLAYABLE, " + "DISPLAY_ID, "
						+ "CAUSE, " + "IMPORTANT, " + "OTHER_SOURCE, "
						+ "CAM_ID, " + "DIST_TO_LINK_UPNODE, "
						+ "UP_NODE_SITE_ID, " + "DN_NODE_SITE_ID, "
						+ "MAX_Q_LENGTH, " + "TUNNEL_X, " + "TUNNEL_Y, "
						+ "FAX_COMMENTS ");
				sb.append("FROM INCIDENT WHERE ");
				sb.append("( ");
				sb.append("( ");
				sb.append("( ");
				sb.append("START_DATE>='" + sdate + "' AND ");
				sb.append("START_DATE<='" + edate + "' AND ");
				sb.append("END_DATE IS NULL ");
				sb.append(") ");
				sb.append("OR ");
				sb.append("( ");
				sb.append("END_DATE>='" + currentTime + "' AND "); // Future
																	// End_Date
				sb.append("START_DATE>='" + validDateRange + "' AND ");
				sb.append("START_DATE<='" + UpperTimeLimit + "' "); // (now - 2
																	// days) <<
																	// Start_Date
																	// << (now -
																	// 15 mins)
				sb.append(") ");
				sb.append(") ");
				sb.append(" AND DISPLAYABLE IS TRUE ");
				sb.append(") ");
				sb.append(") ");
				sb.append("UNION ");
				sb.append("( ");
				sb.append("SELECT ");
				sb.append("IR_ID, "
						+ "ZONE_ID, "
						+ "8 AS TYPE, "
						+ // force it to Heavy Traffic type
						"START_DATE, " + "END_DATE, " + "ROADNAME, " + "DIR, "
						+ "UP_POINT, " + "DN_POINT, " + "UP_LINK_ID, "
						+ "DN_LINK_ID, " + "START_X_COOR, " + "START_Y_COOR, "
						+ "END_X_COOR, " + "END_Y_COOR, " + "UP_NODE_ID, "
						+ "DN_NODE_ID, " + "UP_NODE_DESC, " + "DN_NODE_DESC, "
						+ "DIST_TO_UPNODE, " + "LOC_TYPE, " + "LOC_CODE, "
						+ "LOC_DETAIL, " + "LANE_BLOCKAGE, " + "SOURCE, "
						+ "CONGT_STATUS, " + "CONGT_START_DATE, "
						+ "CONGT_END_DATE, " + "Q_END_POINT, "
						+ "Q_END_X_COOR, " + "Q_END_Y_COOR, "
						+ "TIME_OF_REMOVAL, " + "TYPE_DETAIL, " + "FATAL_NO, "
						+ "SERIOUS_NO, " + "SLIGHT_NO, " + "MSG, "
						+ "COMMENTS, " + "VERI_STATE, " + "DISPATCH_VRS, "
						+ "DISPATCH_LTM, " + "NB_OF_VEH, " + "TMC_END, "
						+ "TPEG_VERSION, " + "DISPLAYABLE, " + "DISPLAY_ID, "
						+ "CAUSE, " + "IMPORTANT, " + "OTHER_SOURCE, "
						+ "CAM_ID, " + "DIST_TO_LINK_UPNODE, "
						+ "UP_NODE_SITE_ID, " + "DN_NODE_SITE_ID, "
						+ "MAX_Q_LENGTH, " + "TUNNEL_X, " + "TUNNEL_Y, "
						+ "FAX_COMMENTS ");
				sb.append("FROM INCIDENT WHERE ");
				sb.append("( ");
				sb.append("( ");
				sb.append("( ");
				sb.append("VERI_STATE <> 4 AND ");
				sb.append("CONGT_STATUS = TRUE AND ");
				sb.append("END_DATE IS NOT NULL AND ");
				sb.append("CONGT_END_DATE IS NULL AND ");
				sb.append("END_DATE<'" + currentTime + "' AND ");
				sb.append("START_DATE>='" + validDateRange + "' AND ");
				sb.append("START_DATE<='" + UpperTimeLimit + "'"); // (now - 2
																	// days) <<
																	// Start_Date
																	// << (now -
																	// 15 mins)
				sb.append(") ");
				sb.append(") ");
				sb.append("AND DISPLAYABLE IS TRUE ");
				sb.append(") ");
				sb.append(") ");
				sb.append(") AS INCIDENT_ALL ");
				sb.append("ORDER BY START_DATE DESC ");
				record = stmt.executeQuery(sb.toString());
			} else if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM INCIDENT WHERE DISPLAYABLE IS TRUE ORDER BY START_DATE DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM INCIDENT WHERE ((START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate).append("') OR ")
										.append("(END_DATE>='").append(sdate)
										.append("' AND END_DATE<='")
										.append(edate)
										.append("' AND START_DATE>='")
										.append(validDateRange)
										.append("' AND START_DATE<='")
										.append(UpperTimeLimit).append("')) ")
										.append(" AND DISPLAYABLE IS TRUE ")
										.append("ORDER BY START_DATE DESC"))));
			Incident result;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Incident records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveIncidentWithoutNonEWAYRoadWorks(String sdate,
			String edate, boolean currentF) {
		Vector vecResult = new Vector();
		Calendar currentCal = Calendar.getInstance();
		Timestamp currentTime = new Timestamp(currentCal.getTime().getTime());
		Calendar tempTime = Calendar.getInstance();
		tempTime.add(Calendar.DAY_OF_YEAR, -2);
		Timestamp validDateRange = new Timestamp(tempTime.getTime().getTime());
		tempTime = Calendar.getInstance();
		tempTime.add(Calendar.MINUTE, -15);
		Timestamp UpperTimeLimit = new Timestamp(tempTime.getTime().getTime());
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (currentF) {
				StringBuffer sb = new StringBuffer();
				sb.append("SELECT * FROM ");
				sb.append("( ");
				sb.append("( ");
				sb.append("SELECT ");
				sb.append("IR_ID, " + "ZONE_ID, " + "TYPE, " + "START_DATE, "
						+ "END_DATE, " + "ROADNAME, " + "DIR, " + "UP_POINT, "
						+ "DN_POINT, " + "UP_LINK_ID, " + "DN_LINK_ID, "
						+ "START_X_COOR, " + "START_Y_COOR, " + "END_X_COOR, "
						+ "END_Y_COOR, " + "UP_NODE_ID, " + "DN_NODE_ID, "
						+ "UP_NODE_DESC, " + "DN_NODE_DESC, "
						+ "DIST_TO_UPNODE, " + "LOC_TYPE, " + "LOC_CODE, "
						+ "LOC_DETAIL, " + "LANE_BLOCKAGE, " + "SOURCE, "
						+ "CONGT_STATUS, " + "CONGT_START_DATE, "
						+ "CONGT_END_DATE, " + "Q_END_POINT, "
						+ "Q_END_X_COOR, " + "Q_END_Y_COOR, "
						+ "TIME_OF_REMOVAL, " + "TYPE_DETAIL, " + "FATAL_NO, "
						+ "SERIOUS_NO, " + "SLIGHT_NO, " + "MSG, "
						+ "COMMENTS, " + "VERI_STATE, " + "DISPATCH_VRS, "
						+ "DISPATCH_LTM, " + "NB_OF_VEH, " + "TMC_END, "
						+ "TPEG_VERSION, " + "DISPLAYABLE " + "CAUSE, "
						+ "IMPORTANT, " + "OTHER_SOURCE, " + "CAM_ID, "
						+ "DIST_TO_LINK_UPNODE, " + "UP_NODE_SITE_ID, "
						+ "DN_NODE_SITE_ID, " + "MAX_Q_LENGTH, " + "TUNNEL_X, "
						+ "TUNNEL_Y, " + "FAX_COMMENTS ");
				sb.append("FROM INCIDENT WHERE ");
				sb.append("( ");
				sb.append("( ");
				sb.append("( ");
				sb.append("START_DATE>='" + sdate + "' AND ");
				sb.append("START_DATE<='" + edate + "' AND ");
				sb.append("END_DATE IS NULL ");
				sb.append(") ");
				sb.append("OR ");
				sb.append("( ");
				sb.append("END_DATE>='" + currentTime + "' AND "); // Future
																	// End_Date
				sb.append("START_DATE>='" + validDateRange + "' AND ");
				sb.append("START_DATE<='" + UpperTimeLimit + "' "); // (now - 2
																	// days) <<
																	// Start_Date
																	// << (now -
																	// 15 mins)
				sb.append(") ");
				sb.append(") ");
				sb.append("AND ");
				sb.append("( ");
				sb.append("TYPE <> 1 "); // All other incidents
				sb.append("OR ");
				sb.append("( ");
				sb.append("TYPE = 1 AND ");
				sb.append("LOC_TYPE IN ( 0 , 1 ) "); // only EWAY Road Works
				sb.append(") ");
				sb.append(") ");
				sb.append(" AND DISPLAYABLE IS TRUE ");
				sb.append(") ");
				sb.append(") ");
				sb.append("UNION ");
				sb.append("( ");
				sb.append("SELECT ");
				sb.append("IR_ID, "
						+ "ZONE_ID, "
						+ "8 AS TYPE, "
						+ // force it to Heavy Traffic type
						"START_DATE, " + "END_DATE, " + "ROADNAME, " + "DIR, "
						+ "UP_POINT, " + "DN_POINT, " + "UP_LINK_ID, "
						+ "DN_LINK_ID, " + "START_X_COOR, " + "START_Y_COOR, "
						+ "END_X_COOR, " + "END_Y_COOR, " + "UP_NODE_ID, "
						+ "DN_NODE_ID, " + "UP_NODE_DESC, " + "DN_NODE_DESC, "
						+ "DIST_TO_UPNODE, " + "LOC_TYPE, " + "LOC_CODE, "
						+ "LOC_DETAIL, " + "LANE_BLOCKAGE, " + "SOURCE, "
						+ "CONGT_STATUS, " + "CONGT_START_DATE, "
						+ "CONGT_END_DATE, " + "Q_END_POINT, "
						+ "Q_END_X_COOR, " + "Q_END_Y_COOR, "
						+ "TIME_OF_REMOVAL, " + "TYPE_DETAIL, " + "FATAL_NO, "
						+ "SERIOUS_NO, " + "SLIGHT_NO, " + "MSG, "
						+ "COMMENTS, " + "VERI_STATE, " + "DISPATCH_VRS, "
						+ "DISPATCH_LTM, " + "NB_OF_VEH, " + "TMC_END, "
						+ "TPEG_VERSION, " + "DISPLAYABLE " + "CAUSE, "
						+ "IMPORTANT, " + "OTHER_SOURCE, " + "CAM_ID, "
						+ "DIST_TO_LINK_UPNODE, " + "UP_NODE_SITE_ID, "
						+ "DN_NODE_SITE_ID, " + "MAX_Q_LENGTH, " + "TUNNEL_X, "
						+ "TUNNEL_Y, " + "FAX_COMMENTS ");
				sb.append("FROM INCIDENT WHERE ");
				sb.append("( ");
				sb.append("( ");
				sb.append("( ");
				sb.append("VERI_STATE <> 4 AND ");
				sb.append("CONGT_STATUS = TRUE AND ");
				sb.append("CONGT_END_DATE IS NULL AND ");
				sb.append("END_DATE<'" + currentTime + "' AND ");
				sb.append("START_DATE>='" + validDateRange + "' AND ");
				sb.append("START_DATE<='" + UpperTimeLimit + "'"); // (now - 2
																	// days) <<
																	// Start_Date
																	// << (now -
																	// 15 mins)
				sb.append(") ");
				sb.append("OR ");
				sb.append("( ");
				sb.append("TYPE = 1 AND ");
				sb.append("LOC_TYPE NOT IN ( 0 , 1 ) AND "); // only NON-EWAY
																// Road Works
				sb.append("CONGT_STATUS = TRUE AND ");
				sb.append("CONGT_END_DATE IS NULL ");
				sb.append(") ");
				sb.append(") ");
				sb.append("AND DISPLAYABLE IS TRUE ");
				sb.append(") ");
				sb.append(") ");
				sb.append(") AS INCIDENT_ALL ");
				sb.append("ORDER BY START_DATE DESC ");
				record = stmt.executeQuery(sb.toString());
			} else if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM INCIDENT WHERE DISPLAYABLE IS TRUE ORDER BY START_DATE DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM INCIDENT WHERE ((START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate).append("') OR ")
										.append("(END_DATE>='").append(sdate)
										.append("' AND END_DATE<='")
										.append(edate)
										.append("' AND START_DATE>='")
										.append(validDateRange)
										.append("' AND START_DATE<='")
										.append(UpperTimeLimit).append("')) ")
										.append(" AND DISPLAYABLE IS TRUE ")
										.append("ORDER BY START_DATE DESC"))));
			Incident result;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Incident records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveSimulatedIncident() {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record = stmt
					.executeQuery("SELECT * FROM SIM_INCIDENT ORDER BY START_DATE DESC");

			Incident result;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Simulated Incident records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveDispatchVRSIncident(String sdate, String edate,
			boolean currentF) {
		Vector vecResult = new Vector();
		Calendar currentCal = Calendar.getInstance();
		Timestamp currentTime = new Timestamp(currentCal.getTime().getTime());
		Calendar tempTime = Calendar.getInstance();
		tempTime.set(6, tempTime.get(6) - 2);
		Timestamp validDateRange = new Timestamp(tempTime.getTime().getTime());
		tempTime = Calendar.getInstance();
		tempTime.set(12, tempTime.get(12) - 15);
		Timestamp UpperTimeLimit = new Timestamp(tempTime.getTime().getTime());
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (currentF)
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM DISPATCH_INCIDENT WHERE (START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate)
										.append("' AND END_DATE IS NULL AND DISPATCH_VRS IS NOT NULL) OR ")
										.append("(END_DATE>='")
										.append(currentTime)
										.append("' AND START_DATE>='")
										.append(validDateRange)
										.append("' AND START_DATE<='")
										.append(UpperTimeLimit)
										.append("' AND DISPATCH_VRS IS NOT NULL) ")
										.append("ORDER BY DISPATCH_VRS DESC"))));
			else if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM DISPATCH_INCIDENT WHERE DISPATCH_VRS IS NOT NULL ORDER BY DISPATCH_VRS DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM DISPATCH_INCIDENT WHERE (START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate)
										.append("' AND DISPATCH_VRS IS NOT NULL) OR ")
										.append("(END_DATE>='")
										.append(sdate)
										.append("' AND END_DATE<='")
										.append(edate)
										.append("' AND START_DATE>='")
										.append(validDateRange)
										.append("' AND START_DATE<='")
										.append(UpperTimeLimit)
										.append("' AND DISPATCH_VRS IS NOT NULL) ")
										.append("ORDER BY DISPATCH_VRS DESC"))));
			Incident result;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Dispatch Incident records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveDispatchLTMIncident(String sdate, String edate,
			boolean currentF) {
		Vector vecResult = new Vector();
		Calendar currentCal = Calendar.getInstance();
		Timestamp currentTime = new Timestamp(currentCal.getTime().getTime());
		Calendar tempTime = Calendar.getInstance();
		tempTime.set(6, tempTime.get(6) - 2);
		Timestamp validDateRange = new Timestamp(tempTime.getTime().getTime());
		tempTime = Calendar.getInstance();
		tempTime.set(12, tempTime.get(12) - 15);
		Timestamp UpperTimeLimit = new Timestamp(tempTime.getTime().getTime());
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (currentF)
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM DISPATCH_INCIDENT WHERE (START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate)
										.append("' AND END_DATE IS NULL AND DISPATCH_LTM IS NOT NULL) OR ")
										.append("(END_DATE>='")
										.append(currentTime)
										.append("' AND START_DATE>='")
										.append(validDateRange)
										.append("' AND START_DATE<='")
										.append(UpperTimeLimit)
										.append("' AND DISPATCH_LTM IS NOT NULL) ")
										.append("ORDER BY DISPATCH_LTM DESC"))));
			else if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM DISPATCH_INCIDENT WHERE DISPATCH_LTM IS NOT NULL ORDER BY DISPATCH_LTM DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM DISPATCH_INCIDENT WHERE (START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate)
										.append("' AND DISPATCH_LTM IS NOT NULL) OR ")
										.append("(END_DATE>='")
										.append(sdate)
										.append("' AND END_DATE<='")
										.append(edate)
										.append("' AND START_DATE>='")
										.append(validDateRange)
										.append("' AND START_DATE<='")
										.append(UpperTimeLimit)
										.append("' AND DISPATCH_LTM IS NOT NULL) ")
										.append("ORDER BY DISPATCH_LTM DESC"))));
			Incident result;
			for (; record.next(); vecResult.add(result))
				result = new Incident(record.getInt("IR_ID"),
						record.getInt("ZONE_ID"), record.getInt("TYPE"),
						record.getTimestamp("START_DATE"),
						record.getTimestamp("END_DATE"),
						record.getString("ROADNAME"), record.getInt("DIR"),
						record.getFloat("UP_POINT"),
						record.getFloat("DN_POINT"),
						record.getInt("UP_LINK_ID"),
						record.getInt("DN_LINK_ID"),
						record.getDouble("START_X_COOR"),
						record.getDouble("START_Y_COOR"),
						record.getDouble("END_X_COOR"),
						record.getDouble("END_Y_COOR"),
						record.getInt("UP_NODE_ID"),
						record.getInt("DN_NODE_ID"),
						record.getString("UP_NODE_DESC"),
						record.getString("DN_NODE_DESC"),
						record.getInt("DIST_TO_UPNODE"),
						record.getInt("LOC_TYPE"), record.getInt("LOC_CODE"),
						record.getString("LOC_DETAIL"),
						record.getString("LANE_BLOCKAGE"),
						record.getInt("SOURCE"),
						record.getBoolean("CONGT_STATUS"),
						record.getTimestamp("CONGT_START_DATE"),
						record.getTimestamp("CONGT_END_DATE"),
						record.getFloat("Q_END_POINT"),
						record.getDouble("Q_END_X_COOR"),
						record.getDouble("Q_END_Y_COOR"),
						record.getTimestamp("TIME_OF_REMOVAL"),
						record.getInt("TYPE_DETAIL"),
						record.getInt("FATAL_NO"), record.getInt("SERIOUS_NO"),
						record.getInt("SLIGHT_NO"), record.getString("MSG"),
						record.getString("COMMENTS"),
						record.getInt("VERI_STATE"),
						record.getTimestamp("DISPATCH_VRS"),
						record.getTimestamp("DISPATCH_LTM"),
						record.getInt("NB_OF_VEH"),
						record.getInt("DISPLAY_ID"), record.getInt("CAUSE"),
						record.getInt("IMPORTANT"),
						record.getString("OTHER_SOURCE"),
						record.getString("CAM_ID"),
						record.getFloat("DIST_TO_LINK_UPNODE"),
						record.getInt("UP_NODE_SITE_ID"),
						record.getInt("DN_NODE_SITE_ID"),
						record.getDouble("MAX_Q_LENGTH"),
						record.getDouble("TUNNEL_X"),
						record.getDouble("TUNNEL_Y"),
						record.getString("FAX_COMMENTS"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Dispatch Incident records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveRoadOpening(String sdate, String edate) {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM ROAD_OPENING ORDER BY ROAD_NAME, START_DATE DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM ROAD_OPENING WHERE (START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate).append("') OR ")
										.append("(END_DATE>='").append(sdate)
										.append("' AND END_DATE<='")
										.append(edate).append("') ")
										.append("ORDER BY START_DATE DESC"))));
			RoadOpening result;
			for (; record.next(); vecResult.add(result))
				result = new RoadOpening(record.getString("ID"),
						record.getString("TYPE"), record.getDate("START_DATE"),
						record.getDate("END_DATE"),
						record.getString("SVC_DEPT_NAME"),
						record.getString("ROAD_NAME"),
						record.getString("LANE_CLOSURE"),
						record.getString("OTHER"), record.getString("MSG"),
						record.getDate("ADDED_DATE"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Road Opening records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrievePlannedRoadOpening(String sdate, String edate) {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM PLANNED_ROAD_OPENING ORDER BY ROAD_NAME, START_DATE DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM PLANNED_ROAD_OPENING WHERE (START_DATE>='"))
										.append(sdate)
										.append("' AND START_DATE<='")
										.append(edate).append("') OR ")
										.append("(END_DATE>='").append(sdate)
										.append("' AND END_DATE<='")
										.append(edate).append("') ")
										.append("ORDER BY START_DATE DESC"))));
			RoadOpening result;
			for (; record.next(); vecResult.add(result))
				result = new RoadOpening(record.getString("ID"),
						record.getString("TYPE"), record.getDate("START_DATE"),
						record.getDate("END_DATE"),
						record.getString("SVC_DEPT_NAME"),
						record.getString("ROAD_NAME"),
						record.getString("LANE_CLOSURE"),
						record.getString("OTHER"), record.getString("MSG"),
						record.getDate("ADDED_DATE"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Planned Road Opening records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveTechnicalAlarm(String sdate, String edate,
			boolean currentF) {
		Vector vecResult = new Vector();
		Calendar currentCal = Calendar.getInstance();
		Timestamp currentTime = new Timestamp(currentCal.getTime().getTime());
		Calendar tempTime = Calendar.getInstance();
		tempTime.set(6, tempTime.get(6) - 2);
		Timestamp validDateRange = new Timestamp(tempTime.getTime().getTime());
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (currentF)
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM TECHNICAL_ALARM WHERE ((START_TIME>='"))
										.append(sdate)
										.append("' AND START_TIME<='")
										.append(edate)
										.append("' AND END_TIME IS NULL) OR ")
										.append("(END_TIME>='")
										.append(currentTime)
										.append("'AND START_TIME>='")
										.append(validDateRange).append("')) ")
										.append(" AND DISPLAYABLE IS TRUE ")
										.append("ORDER BY START_TIME DESC"))));
			else if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM TECHNICAL_ALARM WHERE DISPLAYABLE IS TRUE ORDER BY START_TIME DESC");
			else
				record = stmt
						.executeQuery(String.valueOf(String
								.valueOf((new StringBuffer(
										"SELECT * FROM TECHNICAL_ALARM WHERE ((START_TIME>='"))
										.append(sdate)
										.append("' AND START_TIME<='")
										.append(edate).append("') OR ")
										.append("(END_TIME>='").append(sdate)
										.append("' AND END_TIME<='")
										.append(edate)
										.append("' AND START_TIME>='")
										.append(validDateRange).append("')) ")
										.append(" AND DISPLAYABLE IS TRUE ")
										.append("ORDER BY START_TIME DESC"))));
			TechnicalAlarm result;
			for (; record.next(); vecResult.add(result))
				result = new TechnicalAlarm(record.getString("ALARM_ID"),
						record.getInt("NODE_ID"),
						record.getTimestamp("START_TIME"),
						record.getTimestamp("END_TIME"), record.getInt("TYPE"),
						record.getString("MSG"), record.getDouble("X_COOR"),
						record.getDouble("Y_COOR"),
						record.getString("JUNCTION_NAME"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Technical Alarm records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveTrafficData() {
		// TS - Read speed band config from 2017 group by default.
		return retrieveTrafficData("2017_BANDS");
	}

	public Vector retrieveTrafficData(String speedBandID) {
		Vector vecResult = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs = getTrafficSpeedBandConfigs(speedBandID);

			// Combine the records of Non EA and EA Traffic Data
			vecResult = retrieveLatestNonEaTrafficData(trafficSpeedBandConfigs);
			vecResult
					.addAll(retrieveLatestEaTrafficData(trafficSpeedBandConfigs));

		} catch (Exception e) {
			errorLog(e, "Query Traffic Data records error");
			vecResult = null;
		}

		return vecResult;
	}

	private Vector retrieveLatestEaTrafficData(
			ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs)
			throws SQLException {
		Vector trafficDataList = new Vector();

		Statement stmt = mMySqlCon_.createStatement();
		stmt.setQueryTimeout(300);

		ResultSet record = stmt
				.executeQuery("SELECT * FROM TRAFFIC_DATA WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3) AND LINK_TYPE = 3");

		// Getting latest EA Traffic Data from DB
		while (record.next()) {
			TrafficData trafficData = new TrafficData(
					record.getTimestamp("DATE_TIME"), record.getInt("LINK_ID"),
					record.getInt("SPEED"), record.getInt("VOL"),
					record.getInt("LINK_TYPE"));
			trafficData.setBand(generateTrafficSpeedBand(
					record.getInt("SPEED"), trafficSpeedBandConfigs));
			trafficDataList.add(trafficData);
		}
		stmt.close();

		return trafficDataList;
	}

	private Vector retrieveLatestNonEaTrafficData(
			ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs)
			throws SQLException {
		Vector trafficDataList = new Vector();

		Statement stmt = mMySqlCon_.createStatement();
		stmt.setQueryTimeout(300);

		ResultSet record = stmt
				.executeQuery("SELECT * FROM TRAFFIC_DATA WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3) AND LINK_TYPE != 3");

		// Getting latest Non EA Traffic Data from DB
		while (record.next()) {
			TrafficData trafficData = new TrafficData(
					record.getTimestamp("DATE_TIME"), record.getInt("LINK_ID"),
					record.getInt("SPEED"), record.getInt("VOL"),
					record.getInt("LINK_TYPE"));
			trafficData.setBand(generateTrafficSpeedBand(
					record.getInt("SPEED"), trafficSpeedBandConfigs));
			trafficDataList.add(trafficData);
		}
		stmt.close();

		return trafficDataList;
	}

	/*-------------WangDa modified for SpeedBand Configuration--------------*/
	public ArrayList<TrafficSpeedBandConfig> getTrafficSpeedBandConfigs(
			String speedBandID) throws SQLException {
		ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs = new ArrayList<TrafficSpeedBandConfig>();

		Statement stmt = mMySqlCon_.createStatement();
		stmt.setQueryTimeout(300);

		// TS modify for new group of speed band configuration

		String query = "select BAND, SPEED_LOWER_BOUND, SPEED_UPPER_BOUND from TRAFFIC_SPEED_BAND_CONFIG where SPEED_BAND_GROUP_ID = '"
				+ speedBandID + "' ORDER BY BAND DESC";

		ResultSet record = stmt.executeQuery(query);

		// Getting Traffic Speed Band Config from DB
		while (record.next()) {
			trafficSpeedBandConfigs.add(new TrafficSpeedBandConfig(record
					.getInt("BAND"), record.getInt("SPEED_LOWER_BOUND"), record
					.getInt("SPEED_UPPER_BOUND")));
		}
		stmt.close();

		return trafficSpeedBandConfigs;
	}

	/**
	 * Generate the Traffic Speed Band based on the speed.<br>
	 * If not able to generate the band, return -1
	 */
	private int generateTrafficSpeedBand(int speed,
			ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs) {
		for (TrafficSpeedBandConfig trafficSpeedBandConfig : trafficSpeedBandConfigs) {
			if (speed >= trafficSpeedBandConfig.getSpeedLowerBound()) {
				return trafficSpeedBandConfig.getBand();
			}
		}

		return -1;
	}

	public Vector retrieveVMSMsg(String sdate, String edate) {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			if (sdate.length() == 0 || edate.length() == 0)
				record = stmt
						.executeQuery("SELECT * FROM VMS_MSG ORDER BY DATE_TIME DESC");
			else
				record = stmt.executeQuery(String.valueOf(String
						.valueOf((new StringBuffer(
								"SELECT * FROM VMS_MSG WHERE DATE_TIME>='"))
								.append(sdate).append("' AND DATE_TIME<='")
								.append(edate)
								.append("' ORDER BY DATE_TIME DESC"))));
			VMSMsg result;
			for (; record.next(); vecResult.add(result))
				result = new VMSMsg(record.getTimestamp("DATE_TIME"),
						record.getString("EQUIP_ID"), record.getString("ATTR"),
						record.getString("MSG"), record.getInt("LINK_ID"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query vms Msg records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public Vector retrieveTravelTimeEA() {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			record = stmt
					.executeQuery("SELECT * FROM TRAVEL_TIME_EA ORDER BY SEQ_NO ASC");

			EATravelTime result;
			for (; record.next(); vecResult.add(result))
				result = new EATravelTime(record.getString("ORIGIN"),
						record.getString("DESTINATION"),
						record.getInt("TRAVEL_TIME"),
						record.getInt("START_LINK_ID"),
						record.getInt("END_LINK_ID"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query EA Travel Time records error");
			vecResult.clear();
		}
		return vecResult;
	}

	public Vector retrievePGS(String username) {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			record = stmt
					.executeQuery("select pgs.* from PGS pgs, PGS_USER pgs_user where pgs.CMS_ID = pgs_user.CMS_ID and pgs_user.user_id = '"
							+ username + "'");

			PGS result;
			for (; record.next(); vecResult.add(result))
				result = new PGS(record.getInt("CMS_ID"),
						record.getString("AREA_NAME"),
						record.getString("CP_NAME"), record.getInt("CAPACITY"),
						record.getInt("AVAILABILITY"),
						record.getTimestamp("LAST_UPDATE"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query PGS records error");
			vecResult.clear();
		}
		return vecResult;
	}

	public Vector retrieveUserData() {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			UserData result;
			for (ResultSet record = stmt.executeQuery("SELECT * FROM USER"); record
					.next(); vecResult.add(result))
				result = new UserData(record.getString("USERNAME"),
						record.getString("PASSWORD"),
						record.getString("ERPRATE"), record.getString("IMAGE"),
						record.getString("INCIDENT"),
						record.getString("ROADOPENING"),
						record.getString("PLANNED_ROADOPENING"),
						record.getString("TECHNICALALARM"),
						record.getString("TRAFFICDATA"),
						record.getString("VMS"),
						record.getTimestamp("LAST_ACCESSED"));

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query User Data records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	public EwayTravelTime[] retrieveTravelTime() {
		int nEwayX2 = 0;
		int nRecord = 0;
		int dir = 0;
		EwayTravelTime ewayTT[] = null;
		EwaySegTravelTime segTT = null;
		Vector segTTDataVect = null;
		String ewayName = "";
		String farEndPt = "";
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record = stmt
					.executeQuery("SELECT COUNT(DISTINCT EWAYNAME, DIR) NEWAY FROM TRAVEL_TIME");
			record.next();
			nEwayX2 = record.getInt("NEWAY");
			ewayTT = new EwayTravelTime[nEwayX2];
			record = stmt
					.executeQuery("SELECT * FROM TRAVEL_TIME ORDER BY EWAYNAME, DIR, SEQ_NO");
			record.next();
			for (int i = 0; i < nEwayX2; i++) {
				ewayName = record.getString("EWAYNAME");
				farEndPt = record.getString("FAR_ENDPT");
				dir = record.getInt("DIR");
				segTTDataVect = new Vector();
				do {
					segTT = new EwaySegTravelTime(record.getString("STARTPT"),
							record.getString("ENDPT"),
							record.getInt("TRAVEL_TIME"));
					segTTDataVect.addElement(segTT);
					nRecord++;
				} while (record.next()
						&& ewayName.equals(record.getString("EWAYNAME"))
						&& farEndPt.equals(record.getString("FAR_ENDPT"))
						&& dir == record.getInt("DIR"));
				ewayTT[i] = new EwayTravelTime(ewayName, dir, farEndPt,
						segTTDataVect);
			}

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Travel Time records error");
			EwayTravelTime aewaytraveltime[] = null;
			return aewaytraveltime;
		}
		return ewayTT;
	}

	public ERPRate[] retrieveERPRate(boolean weekdayF) {
		String temp = "";
		int dayID = 0;
		int vccID = 0;
		boolean emptyResultsetF = false;
		Hashtable vccType = new Hashtable();
		Hashtable daytype = new Hashtable();
		ERPZone erpZone = null;
		ERPTimeRange erpTimeRange = null;
		Vector erpZoneVect = null;
		Vector erpTimeRangeVect = null;
		Vector erpRateVect = null;
		String zone = "";
		Timestamp effdate = null;
		Timestamp sTime = null;
		Timestamp eTime = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			for (record = stmt.executeQuery("SELECT * FROM ERP_VCC_TYPE"); record
					.next(); vccType.put(new Integer(record.getInt("VCC")),
					record.getString("VCC_DESC")))
				;
			if (vccType.isEmpty()) {
				ERPRate aerprate[] = null;
				return aerprate;
			}
			for (record = stmt.executeQuery("SELECT * FROM ERP_DAY_TYPE"); record
					.next(); daytype.put(
					new Integer(record.getInt("DAY_TYPE_ID")),
					record.getString("DAY_TYPE_DESC")))
				;
			if (daytype.isEmpty()) {
				ERPRate aerprate1[] = null;
				return aerprate1;
			}
			temp = "SELECT * FROM ERP_RATE ORDER BY VCC,DAY_TYPE_ID, START_TIME, END_TIME, ZONE";
			if (weekdayF)
				temp = "SELECT * FROM ERP_RATE WHERE DAY_TYPE_ID=1 ORDER BY VCC, START_TIME, END_TIME, ZONE";
			record = stmt.executeQuery(temp);
			if (!record.next()) {
				ERPRate aerprate2[] = null;
				return aerprate2;
			}
			erpRateVect = new Vector();
			do {
				if (emptyResultsetF)
					break;
				erpTimeRangeVect = new Vector();
				vccID = record.getInt("VCC");
				effdate = record.getTimestamp("EFF_START_DATE");
				dayID = record.getInt("DAY_TYPE_ID");
				do {
					if (vccID != record.getInt("VCC")
							|| dayID != record.getInt("DAY_TYPE_ID"))
						break;
					sTime = record.getTimestamp("START_TIME");
					eTime = record.getTimestamp("END_TIME");
					erpZoneVect = new Vector();
					do {
						if (!sTime.equals(record.getTimestamp("START_TIME"))
								|| !eTime.equals(record
										.getTimestamp("END_TIME"))
								|| dayID != record.getInt("DAY_TYPE_ID")
								|| vccID != record.getInt("VCC"))
							break;
						erpZone = new ERPZone(record.getString("ZONE"),
								record.getFloat("CHRG_AMT"));
						erpZoneVect.addElement(erpZone);
						if (record.next())
							continue;
						emptyResultsetF = true;
						break;
					} while (true);
					erpTimeRange = new ERPTimeRange(sTime, eTime, erpZoneVect);
					erpTimeRangeVect.addElement(erpTimeRange);
				} while (!emptyResultsetF);
				erpRateVect.add(new ERPRate((String) vccType.get(new Integer(
						vccID)), (String) daytype.get(new Integer(dayID)),
						effdate, erpTimeRangeVect));
			} while (!emptyResultsetF);
			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query ERP rate records error");
			ERPRate aerprate3[] = null;
			return aerprate3;
		}
		for (int i = 0; i < erpRateVect.size(); i++) {
			ERPRate mrate = (ERPRate) erpRateVect.get(i);
			Vector mv = mrate.getERPTimeRange();
			for (int j = 0; j < mv.size(); j++) {
				ERPTimeRange mrange = (ERPTimeRange) mv.get(j);
				Vector mvv = mrange.getERPZone();
				for (int k = 0; k < mvv.size(); k++) {
					ERPZone erpzone = (ERPZone) mvv.get(k);
				}

			}

		}

		return (ERPRate[]) erpRateVect.toArray(new ERPRate[0]);
	}

	public static void main(String args[]) {
		MySqlSvc ms = new MySqlSvc();
		System.out.println(args[0]);
		System.out.println(args[1]);
		ms.connect();
		System.out.println(ms.checkCompanyInfo(args[0], args[1]));
		ms.disconnect();
	}

	public String checkCompanyInfo(String companyID, String func) {
		String ret = null;
		String allow_func = null;
		String access_date = null;
		int allow_limit = 0;
		int accessed_times = 0;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String strCompany = "select ALLOW_FUNC from COMPANY_INFO where COMPANY_ID=?";
		String strFunc = "select ALLOW_LIMIT, ACCESS_DATE, ACCESSED_TIMES from COMPANY_INFO where COMPANY_ID=? and ALLOW_FUNC=?";
		String strDate = "update COMPANY_INFO set ACCESS_DATE=CURDATE(), ACCESSED_TIMES=1 where COMPANY_ID=? and ALLOW_FUNC=?";
		String strAccess = "update COMPANY_INFO set ACCESSED_TIMES=ACCESSED_TIMES+1 where COMPANY_ID=? and ALLOW_FUNC=?";
		String toDay = (new Timestamp((new java.util.Date()).getTime()))
				.toString().substring(0, 10);
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			ps = mMySqlCon_.prepareStatement(strCompany);
			ps.setString(1, companyID);
			ps.setQueryTimeout(300);
			rs = ps.executeQuery();
			if (rs.next()) {
				ps = mMySqlCon_.prepareStatement(strFunc);
				ps.setString(1, companyID);
				ps.setString(2, func);
				ps.setQueryTimeout(300);
				rs = ps.executeQuery();
				if (rs.next()) {
					allow_limit = rs.getInt(1);
					access_date = rs.getString(2);
					accessed_times = rs.getInt(3);
					if (access_date.equals(toDay)) {
						if (accessed_times < allow_limit) {
							ret = "1111";
							ps = mMySqlCon_.prepareStatement(strAccess);
							ps.setString(1, companyID);
							ps.setString(2, func);
							ps.setQueryTimeout(300);
							ps.executeUpdate();
						} else {
							ret = "1004";
						}
					} else {
						ret = "1111";
						ps = mMySqlCon_.prepareStatement(strDate);
						ps.setString(1, companyID);
						ps.setString(2, func);
						ps.setQueryTimeout(300);
						ps.executeUpdate();
					}
				} else {
					ret = "1003";
				}
			} else {
				ret = "1002";
			}
			rs.close();
			ps.close();
			mMySqlCon_.close();
		} catch (Exception e) {
			errorLog(e, "checkCompanyInfo records error");
			ret = "1001";
		}
		return ret;
	}

	public Vector retrievePGSUsers() {
		Vector vecResult = new Vector();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			record = stmt.executeQuery("select DISTINCT USER_ID from PGS_USER");

			while (record.next()) {
				vecResult.add(record.getString("USER_ID"));
			}

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query PGS users error");
			vecResult.clear();
		}
		return vecResult;
	}

	public List getPushFailures() {
		ArrayList vecResult = new ArrayList();
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			Statement stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);
			ResultSet record;
			record = stmt
					.executeQuery("select ALARM_ID, USER_NAME, IP, MSG, LAST_UPDATE from PUSH_FAILURE ORDER BY ALARM_ID");

			while (record.next()) {
				// Create new push failure object
				// and populate the followings
				record.getInt("ALARM_ID");
				record.getString("USER_NAME");
				record.getString("IP");
				record.getString("MSG");
				record.getTimestamp("LAST_UPDATE");

				vecResult.add(record.getString("USER_ID"));
			}

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Push Failure error");
			vecResult.clear();
		}
		return vecResult;
	}

	public List removePushFailures(int[] alarmIds) {
		String delQuery = "DELETE FROM PUSH_FAILURE WHERE ALARM_ID IN ("
				+ convertIntArrayToString(alarmIds, ",") + ");";
		executeDelete(delQuery);
		return getPushFailures();
	}

	/**
	 * Retrieve Full Graphic VMS Messages from Dissem DB
	 * 
	 * @author WangDa
	 * @param sdate
	 * @param edate
	 * @param type
	 * @param system
	 * @return
	 */
	public Vector retrieveFullGraphicVMSMsg(String sdate, String edate,
			String type, String system, String ewayname) {
		Vector vecResult = new Vector();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String query;

		if (sdate.length() == 0 || edate.length() == 0)
			query = "SELECT * FROM FG_VMS_MSG WHERE EQUIP_TYPE = ? AND SYSTEM_ID = ? AND EWAY_NAME = ? ORDER BY DATE_TIME DESC";

		else
			query = String
					.valueOf(String
							.valueOf((new StringBuffer(
									"SELECT * FROM FG_VMS_MSG WHERE DATE_TIME>='"))
									.append(sdate)
									.append("' AND DATE_TIME<='")
									.append(edate)
									.append("' AND EQUIP_TYPE = ? AND SYSTEM_ID = ? AND EWAY_NAME = ? ORDER BY DATE_TIME DESC")));
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			stmt = mMySqlCon_.prepareStatement(query);
			stmt.setQueryTimeout(300);

			stmt.setString(1, type);
			stmt.setString(2, system);
			stmt.setString(3, ewayname);
			rs = stmt.executeQuery();

			FullGraphicVMSMsg result;
			for (; rs.next(); vecResult.add(result))
				result = new FullGraphicVMSMsg(rs.getTimestamp("DATE_TIME"),
						rs.getString("EQUIP_ID"), rs.getString("SYSTEM_ID"),
						rs.getString("EQUIP_TYPE"), rs.getString("EWAY_NAME"),
						rs.getBytes("MSG"));
			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Full Graphic VMS Msg records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	/**
	 * Retrieve Full Graphic VMS Messages from Dissem DB
	 * 
	 * @author WangDa
	 * @param sdate
	 * @param edate
	 * @param type
	 * @param system
	 * @return
	 */
	public Vector retrieveFullGraphicVMSMsg(String sdate, String edate,
			String type, String system) {
		Vector vecResult = new Vector();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String query;

		if (sdate.length() == 0 || edate.length() == 0)
			query = "SELECT * FROM FG_VMS_MSG WHERE EQUIP_TYPE = ? AND SYSTEM_ID = ? AND EWAY_NAME = ? ORDER BY DATE_TIME DESC";

		else
			query = String
					.valueOf(String
							.valueOf((new StringBuffer(
									"SELECT * FROM FG_VMS_MSG WHERE DATE_TIME>='"))
									.append(sdate)
									.append("' AND DATE_TIME<='")
									.append(edate)
									.append("' AND EQUIP_TYPE = ? AND SYSTEM_ID = ? ORDER BY DATE_TIME DESC")));
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			stmt = mMySqlCon_.prepareStatement(query);
			stmt.setQueryTimeout(300);

			stmt.setString(1, type);
			stmt.setString(2, system);
			rs = stmt.executeQuery();

			FullGraphicVMSMsg result;
			for (; rs.next(); vecResult.add(result))
				result = new FullGraphicVMSMsg(rs.getTimestamp("DATE_TIME"),
						rs.getString("EQUIP_ID"), rs.getString("SYSTEM_ID"),
						rs.getString("EQUIP_TYPE"), rs.getString("EWAY_NAME"),
						rs.getBytes("MSG"));
			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Full Graphic VMS Msg records error");
			Vector vector = null;
			return vector;
		}
		return vecResult;
	}

	/**
	 * Get Image in Binary Format for a VMS Equipment
	 * 
	 * @author WangDa
	 * @param equipmentid
	 * @return
	 */
	public byte[] getImageFile(String equipmentid) {
		PreparedStatement stmt = null;
		ResultSet rs = null;
		byte[] image = null;

		String query = "SELECT MSG FROM FG_VMS_MSG" + " WHERE EQUIP_ID = ?";

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();

			stmt = mMySqlCon_.prepareStatement(query);
			stmt.setString(1, equipmentid);
			rs = stmt.executeQuery();

			while (rs.next()) {
				image = rs.getBytes("MSG");
			}
			stmt.close();
		} catch (final SQLException e) {
			e.printStackTrace();
		}
		return image;
	}

	/**
	 * Retrieve VMS Equipment Types Based on System ID
	 * 
	 * @author WangDa
	 * @param systemID
	 * @return
	 */
	public Vector<String> getFGVMSEquipmentTypeBasedOnSystem(String systemID) {
		Vector<String> equipmentType = new Vector<String>();
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "select EQT_TYPE from VMS_EQT_TYPE_MAPPING WHERE SYSTEM_ID = ?";

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.prepareStatement(query);
			stmt.setString(1, systemID);
			rs = stmt.executeQuery();

			while (rs.next()) {
				String tmp = rs.getString("EQT_TYPE");
				equipmentType.add(tmp);
			}

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Push Failure error");
		}
		return equipmentType;
	}

	/**
	 * Retrieve Expressway Name Based on System ID
	 * 
	 * @author WangDa
	 * @param systemID
	 * @return
	 */
	public Vector<String> getEwayNames(String systemID) {
		Vector<String> ewayNames = new Vector<String>();
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "select EWAY_NAME from EWAY_NAMES WHERE SYSTEM_ID = ? ORDER BY EWAY_NAME";

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.prepareStatement(query);
			stmt.setString(1, systemID);
			rs = stmt.executeQuery();

			while (rs.next()) {
				String tmp = rs.getString("EWAY_NAME");
				ewayNames.add(tmp);
			}

			stmt.close();
		} catch (Exception e) {
			errorLog(e, "Query Push Failure error");
		}
		return ewayNames;
	}

	public Vector retrieveRoadWorksRealTime() {
		Vector vecResult = new Vector();

		Statement stmt = null;
		ResultSet record = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			record = stmt
					.executeQuery("SELECT * FROM ROAD_WORK_REAL_TIME WHERE UPPER(ROAD_NAME) NOT IN (SELECT UPPER(NAME) FROM EWAYS) ORDER BY IR_ID");

			while (record.next()) {
				String ir_id = record.getString("ir_id");
				String type = record.getString("type");
				Timestamp start_date = record.getTimestamp("start_date");
				Timestamp end_date = record.getTimestamp("end_date");
				String svc_dept_name = record.getString("svc_dept_name");
				String road_name = record.getString("road_name");
				String dir = record.getString("dir");
				String state = record.getString("state");
				String subtyp = record.getString("subtyp");
				String subtyp_desc = record.getString("subtyp_desc");
				String ld1 = record.getString("ld1");
				String sv_name = record.getString("sv_name");
				String sv_name_no = record.getString("sv_name_no");
				String wo_permit = record.getString("wo_permit");
				String coord_id = record.getString("coord_id");
				String others = record.getString("others");

				System.out
						.println("Retrieving Coordinate for IR_ID = " + ir_id);

				List<RoadWorksRealTimeCoord> coords = new ArrayList<RoadWorksRealTimeCoord>();
				Statement coordStmt = mMySqlCon_.createStatement();
				ResultSet coordRecord = coordStmt
						.executeQuery("SELECT * FROM ROAD_WORK_REAL_TIME_COORD WHERE IR_ID = "
								+ ir_id
								+ " AND COORD_ID = "
								+ coord_id
								+ " ORDER BY SEQ");

				while (coordRecord.next()) {
					String coord_coord_id = coordRecord.getString("coord_id");
					String coord_ir_id = coordRecord.getString("ir_id");
					String coord_xcoord = coordRecord.getString("xcoord");
					String coord_ycoord = coordRecord.getString("ycoord");
					String coord_seq = coordRecord.getString("seq");
					String coord_length = coordRecord.getString("length");

					RoadWorksRealTimeCoord coord = new RoadWorksRealTimeCoord(
							coord_coord_id, coord_ir_id, coord_seq,
							coord_xcoord, coord_ycoord, coord_length);
					coords.add(coord);
				}
				coordRecord.close();
				coordStmt.close();

				RoadWorksRealTime RWRTrecord = new RoadWorksRealTime(ir_id,
						type, start_date.getTime(), end_date.getTime(),
						road_name, dir, state, subtyp, subtyp_desc, ld1,
						wo_permit, svc_dept_name, sv_name, sv_name_no, coords,
						coord_id, others);

				vecResult.add(RWRTrecord);
			}

			record.close();
			stmt.close();

		} catch (Exception e) {
			errorLog(e, "Query Road Opening records error");
			Vector vector = null;
			return vector;
		} finally {
			if (record != null) {
				try {
					record.close();
				} catch (SQLException e) {
					errorLog(e, "ResultSet closing error.");
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					errorLog(e, "Statement closing error.");
				}
			}
		}
		return vecResult;
	}

	public List<PubCCTVData> retrievePUBOriginalCCTVInfo(String CCTVID,
			String orderByCondition) {
		List<PubCCTVData> result = new ArrayList<PubCCTVData>();

		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			String condition = "";
			if (CCTVID != null && !CCTVID.isEmpty()) {
				condition += (" AND ID = '" + CCTVID + "'");
			}

			rs = stmt
					.executeQuery("SELECT ID, RD_NAME, PUB_X, PUB_Y, ITPT_X, ITPT_Y, DIST, LAT, LON, URL_SOURCE, URL_BIG, URL_SMALL, IMG, IMG_SMALL, PUB_DATE, RETRIEVAL_DATE FROM PUB_CCTV_INFO WHERE 1=1 "
							+ condition
							+ ((orderByCondition != null && !orderByCondition
									.isEmpty()) ? orderByCondition : ""));

			while (rs.next()) {
				String ID = rs.getString("ID");
				String RD_NAME = rs.getString("RD_NAME");
				Double PUB_X = rs.getDouble("PUB_X");
				Double PUB_Y = rs.getDouble("PUB_Y");
				Double ITPT_X = rs.getDouble("ITPT_X");
				Double ITPT_Y = rs.getDouble("ITPT_Y");
				Double DIST = rs.getDouble("DIST");
				Double LAT = rs.getDouble("LAT");
				Double LON = rs.getDouble("LON");
				String URL_SOURCE = rs.getString("URL_SOURCE");
				String URL_BIG = rs.getString("URL_BIG");
				String URL_SMALL = rs.getString("URL_SMALL");
				Blob IMG = rs.getBlob("IMG");
				Blob IMG_SMALL = rs.getBlob("IMG_SMALL");
				Timestamp PUB_DATE = rs.getTimestamp("PUB_DATE");
				Timestamp RETRIEVAL_DATE = rs.getTimestamp("RETRIEVAL_DATE");

				PubCCTVData pubCCTVData = new PubCCTVData();
				pubCCTVData.setID(ID);
				pubCCTVData.setRD_NAME(RD_NAME);
				pubCCTVData.setPUB_X(PUB_X);
				pubCCTVData.setPUB_Y(PUB_Y);
				pubCCTVData.setITPT_X(ITPT_X);
				pubCCTVData.setITPT_Y(ITPT_Y);
				pubCCTVData.setDIST(DIST);
				pubCCTVData.setLAT(LAT);
				pubCCTVData.setLON(LON);
				pubCCTVData.setURL_SOURCE(URL_SOURCE);
				pubCCTVData.setURL_BIG(URL_BIG);
				pubCCTVData.setURL_SMALL(URL_SMALL);
				pubCCTVData.setIMG(IMG.getBytes(1, (int) IMG.length()));
				pubCCTVData.setIMG_SMALL(IMG_SMALL.getBytes(1,
						(int) IMG_SMALL.length()));
				pubCCTVData.setPUB_DATE(PUB_DATE);
				pubCCTVData.setRETRIEVAL_DATE(RETRIEVAL_DATE);

				result.add(pubCCTVData);

				IMG.free();
				IMG_SMALL.free();
			}
		} catch (Exception e) {
			errorLog(e, "Error when retrieve PubCCTVData.");
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					errorLog(e, "Error when closing ResultSet.");
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					errorLog(e, "Error when closing Statment.");
				}
			}
		}
		return result;
	}

	public List<NEAAmbientPSI> retrieveLatestNEAAmbientPSI() {
		List<NEAAmbientPSI> result = new ArrayList<NEAAmbientPSI>();

		Statement stmt = null;
		ResultSet rs = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			rs = stmt
					.executeQuery(" SELECT"
							+ " 	RECORD_DATETIME,"
							+ " 	ID,"
							+ " 	NAME,"
							+ " 	STATUS,"
							+ " 	LATITUDE,"
							+ " 	LONGITUDE,"
							+ " 	NPSI,"
							+ " 	NPSI_CO,"
							+ " 	NPSI_SO2,"
							+ " 	NPSI_NO2,"
							+ " 	NPSI_O3,"
							+ " 	NPSI_PM10,"
							+ " 	NPSI_PM25,"
							+ " 	NPSI_PM25_3HR,"
							+ " 	NO2_1HR_MAX,"
							+ " 	NO2_1HR_MAX_UNIT,"
							+ " 	O3_8HR_MAX,"
							+ " 	O3_8HR_MAX_UNIT,"
							+ " 	SO2_24HR,"
							+ " 	SO2_24HR_UNIT,"
							+ " 	PM25_24HR,"
							+ " 	PM25_24HR_UNIT,"
							+ " 	PM10_24HR,"
							+ " 	PM10_24HR_UNIT,"
							+ " 	CO_8HR_MAX,"
							+ " 	CO_8HR_MAX_UNIT"
							+ " FROM"
							+ " 	NEA_AMBIENT_PSI_ARCHIVE"
							+ " WHERE 1=1"
							+ " 	AND RECORD_DATETIME = (SELECT MAX(RECORD_DATETIME) FROM NEA_AMBIENT_PSI_ARCHIVE)"
							+ " ORDER BY RECORD_DATETIME, ID ASC");

			while (rs.next()) {
				NEAAmbientPSI curr = new NEAAmbientPSI();

				curr.setRECORD_DATETIME(rs.getTimestamp("RECORD_DATETIME"));
				curr.setID(rs.getString("ID"));
				curr.setNAME(rs.getString("NAME"));
				curr.setSTATUS(rs.getString("STATUS"));
				curr.setLATITUDE(rs.getFloat("LATITUDE"));
				curr.setLONGITUDE(rs.getFloat("LONGITUDE"));
				curr.setNPSI(rs.getFloat("NPSI"));
				curr.setNPSI_CO(rs.getFloat("NPSI_CO"));
				curr.setNPSI_SO2(rs.getFloat("NPSI_SO2"));
				curr.setNPSI_NO2(rs.getFloat("NPSI_NO2"));
				curr.setNPSI_O3(rs.getFloat("NPSI_O3"));
				curr.setNPSI_PM10(rs.getFloat("NPSI_PM10"));
				curr.setNPSI_PM25(rs.getFloat("NPSI_PM25"));
				curr.setNPSI_PM25_3HR(rs.getFloat("NPSI_PM25_3HR"));
				curr.setNO2_1HR_MAX(rs.getFloat("NO2_1HR_MAX"));
				curr.setNO2_1HR_MAX_UNIT(rs.getString("NO2_1HR_MAX_UNIT"));
				curr.setO3_8HR_MAX(rs.getFloat("O3_8HR_MAX"));
				curr.setO3_8HR_MAX_UNIT(rs.getString("O3_8HR_MAX_UNIT"));
				curr.setSO2_24HR(rs.getFloat("SO2_24HR"));
				curr.setSO2_24HR_UNIT(rs.getString("SO2_24HR_UNIT"));
				curr.setPM25_24HR(rs.getFloat("PM25_24HR"));
				curr.setPM25_24HR_UNIT(rs.getString("PM25_24HR_UNIT"));
				curr.setPM10_24HR(rs.getFloat("PM10_24HR"));
				curr.setPM10_24HR_UNIT(rs.getString("PM10_24HR_UNIT"));
				curr.setCO_8HR_MAX(rs.getFloat("CO_8HR_MAX"));
				curr.setCO_8HR_MAX_UNIT(rs.getString("CO_8HR_MAX_UNIT"));

				result.add(curr);
			}
		} catch (Exception e) {
			errorLog(e, "Query Road Opening records error");
			Vector vector = null;
			return vector;
		} finally {
			if (rs != null) {
				try {
					rs.close();
					rs = null;
				} catch (SQLException e) {
					errorLog(e, "ResultSet closing error.");
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					errorLog(e, "Statement closing error.");
				}
			}
		}

		return result;
	}

	public List<NEAAmbientPSI> retrieveNEAAmbientPSIByDays(int daysToFirstDate,
			int numberOfDay) {
		List<NEAAmbientPSI> result = new ArrayList<NEAAmbientPSI>();

		Statement stmt = null;
		ResultSet rs = null;

		int daysToLastDate = daysToFirstDate - numberOfDay;

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			rs = stmt.executeQuery(" SELECT"
					+ " 	RECORD_DATETIME,"
					+ " 	ID,"
					+ " 	NAME,"
					+ " 	STATUS,"
					+ " 	LATITUDE,"
					+ " 	LONGITUDE,"
					+ " 	NPSI,"
					+ " 	NPSI_CO,"
					+ " 	NPSI_SO2,"
					+ " 	NPSI_NO2,"
					+ " 	NPSI_O3,"
					+ " 	NPSI_PM10,"
					+ " 	NPSI_PM25,"
					+ " 	NPSI_PM25_3HR,"
					+ " 	NO2_1HR_MAX,"
					+ " 	NO2_1HR_MAX_UNIT,"
					+ " 	O3_8HR_MAX,"
					+ " 	O3_8HR_MAX_UNIT,"
					+ " 	SO2_24HR,"
					+ " 	SO2_24HR_UNIT,"
					+ " 	PM25_24HR,"
					+ " 	PM25_24HR_UNIT,"
					+ " 	PM10_24HR,"
					+ " 	PM10_24HR_UNIT,"
					+ " 	CO_8HR_MAX,"
					+ " 	CO_8HR_MAX_UNIT"
					+ " FROM"
					+ " 	NEA_AMBIENT_PSI_ARCHIVE"
					+ " WHERE 1=1"
					+ " 	AND DATE(RECORD_DATETIME) >= CURDATE() "
					+ ((daysToFirstDate >= 0) ? " - INTERVAL "
							+ daysToFirstDate : " + INTERVAL "
							+ daysToFirstDate)
					+ " DAY	AND DATE(RECORD_DATETIME) < CURDATE() "
					+ ((daysToLastDate >= 0) ? " - INTERVAL " + daysToLastDate
							: " + INTERVAL " + daysToLastDate)
					+ " DAY ORDER BY RECORD_DATETIME, ID ASC");

			while (rs.next()) {
				NEAAmbientPSI curr = new NEAAmbientPSI();

				curr.setRECORD_DATETIME(rs.getTimestamp("RECORD_DATETIME"));
				curr.setID(rs.getString("ID"));
				curr.setNAME(rs.getString("NAME"));
				curr.setSTATUS(rs.getString("STATUS"));
				curr.setLATITUDE(rs.getFloat("LATITUDE"));
				curr.setLONGITUDE(rs.getFloat("LONGITUDE"));
				curr.setNPSI(rs.getFloat("NPSI"));
				curr.setNPSI_CO(rs.getFloat("NPSI_CO"));
				curr.setNPSI_SO2(rs.getFloat("NPSI_SO2"));
				curr.setNPSI_NO2(rs.getFloat("NPSI_NO2"));
				curr.setNPSI_O3(rs.getFloat("NPSI_O3"));
				curr.setNPSI_PM10(rs.getFloat("NPSI_PM10"));
				curr.setNPSI_PM25(rs.getFloat("NPSI_PM25"));
				curr.setNPSI_PM25_3HR(rs.getFloat("NPSI_PM25_3HR"));
				curr.setNO2_1HR_MAX(rs.getFloat("NO2_1HR_MAX"));
				curr.setNO2_1HR_MAX_UNIT(rs.getString("NO2_1HR_MAX_UNIT"));
				curr.setO3_8HR_MAX(rs.getFloat("O3_8HR_MAX"));
				curr.setO3_8HR_MAX_UNIT(rs.getString("O3_8HR_MAX_UNIT"));
				curr.setSO2_24HR(rs.getFloat("SO2_24HR"));
				curr.setSO2_24HR_UNIT(rs.getString("SO2_24HR_UNIT"));
				curr.setPM25_24HR(rs.getFloat("PM25_24HR"));
				curr.setPM25_24HR_UNIT(rs.getString("PM25_24HR_UNIT"));
				curr.setPM10_24HR(rs.getFloat("PM10_24HR"));
				curr.setPM10_24HR_UNIT(rs.getString("PM10_24HR_UNIT"));
				curr.setCO_8HR_MAX(rs.getFloat("CO_8HR_MAX"));
				curr.setCO_8HR_MAX_UNIT(rs.getString("CO_8HR_MAX_UNIT"));

				result.add(curr);
			}
		} catch (Exception e) {
			errorLog(e, "Query Road Opening records error");
			Vector vector = null;
			return vector;
		} finally {
			if (rs != null) {
				try {
					rs.close();
					rs = null;
				} catch (SQLException e) {
					errorLog(e, "ResultSet closing error.");
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					errorLog(e, "Statement closing error.");
				}
			}
		}

		return result;
	}

	public List<NEAWeatherData> retrieveLatestNEAWeatherData() {
		List<NEAWeatherData> result = new ArrayList<NEAWeatherData>();

		Statement stmt = null;
		ResultSet rs = null;
		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			rs = stmt
					.executeQuery(" SELECT"
							+ " 	RECORD_DATETIME,"
							+ " 	ID,"
							+ " 	NAME,"
							+ " 	STATUS,"
							+ " 	LATITUDE,"
							+ " 	LONGITUDE,"
							+ " 	DBT_1M_F,"
							+ " 	DBT_1M_F_UNIT,"
							+ " 	TB1_RAINFALL_5MIN_TOTAL_F,"
							+ " 	TB1_RAINFALL_5MIN_TOTAL_F_UNIT,"
							+ " 	TB1_RAINFALL_30MIN_TOTAL_F,"
							+ " 	TB1_RAINFALL_30MIN_TOTAL_F_UNIT,"
							+ " 	TB1_RAINFALL_1HR_TOTAL_F,"
							+ " 	TB1_RAINFALL_1HR_TOTAL_F_UNIT"
							+ " FROM"
							+ " 	NEA_WEATHER_DATA_ARCHIVE"
							+ " WHERE 1 = 1"
							+ " 	AND RECORD_DATETIME =( SELECT MAX( RECORD_DATETIME ) FROM NEA_WEATHER_DATA_ARCHIVE )"
							+ " ORDER BY RECORD_DATETIME, ID ASC");

			while (rs.next()) {
				NEAWeatherData curr = new NEAWeatherData();

				curr.setRECORD_DATETIME(rs.getTimestamp("RECORD_DATETIME"));
				curr.setID(rs.getString("ID"));
				curr.setNAME(rs.getString("NAME"));
				curr.setSTATUS(rs.getString("STATUS"));
				curr.setLATITUDE(rs.getFloat("LATITUDE"));
				curr.setLONGITUDE(rs.getFloat("LONGITUDE"));
				curr.setDBT_1M_F(rs.getFloat("DBT_1M_F"));
				curr.setDBT_1M_F_UNIT(rs.getString("DBT_1M_F_UNIT"));
				curr.setTB1_RAINFALL_5MIN_TOTAL_F(rs
						.getFloat("TB1_RAINFALL_5MIN_TOTAL_F"));
				curr.setTB1_RAINFALL_5MIN_TOTAL_F_UNIT(rs
						.getString("TB1_RAINFALL_5MIN_TOTAL_F_UNIT"));
				curr.setTB1_RAINFALL_30MIN_TOTAL_F(rs
						.getFloat("TB1_RAINFALL_30MIN_TOTAL_F"));
				curr.setTB1_RAINFALL_30MIN_TOTAL_F_UNIT(rs
						.getString("TB1_RAINFALL_30MIN_TOTAL_F_UNIT"));
				curr.setTB1_RAINFALL_1HR_TOTAL_F(rs
						.getFloat("TB1_RAINFALL_1HR_TOTAL_F"));
				curr.setTB1_RAINFALL_1HR_TOTAL_F_UNIT(rs
						.getString("TB1_RAINFALL_1HR_TOTAL_F_UNIT"));

				result.add(curr);
			}
		} catch (Exception e) {
			errorLog(e, "Query Road Opening records error");
			Vector vector = null;
			return vector;
		} finally {
			if (rs != null) {
				try {
					rs.close();
					rs = null;
				} catch (SQLException e) {
					errorLog(e, "ResultSet closing error.");
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					errorLog(e, "Statement closing error.");
				}
			}
		}

		return result;
	}

	public List<NEAWeatherData> retrieveNEAWeatherDataByDays(
			int daysToFirstDate, int numberOfDay) {
		List<NEAWeatherData> result = new ArrayList<NEAWeatherData>();

		Statement stmt = null;
		ResultSet rs = null;

		int daysToLastDate = daysToFirstDate - numberOfDay;

		try {
			if (mMySqlCon_ != null && mMySqlCon_.isClosed()
					|| mMySqlCon_ == null)
				connect();
			stmt = mMySqlCon_.createStatement();
			stmt.setQueryTimeout(300);

			rs = stmt.executeQuery(" SELECT"
					+ " 	RECORD_DATETIME,"
					+ " 	ID,"
					+ " 	NAME,"
					+ " 	STATUS,"
					+ " 	LATITUDE,"
					+ " 	LONGITUDE,"
					+ " 	DBT_1M_F,"
					+ " 	DBT_1M_F_UNIT,"
					+ " 	TB1_RAINFALL_5MIN_TOTAL_F,"
					+ " 	TB1_RAINFALL_5MIN_TOTAL_F_UNIT,"
					+ " 	TB1_RAINFALL_30MIN_TOTAL_F,"
					+ " 	TB1_RAINFALL_30MIN_TOTAL_F_UNIT,"
					+ " 	TB1_RAINFALL_1HR_TOTAL_F,"
					+ " 	TB1_RAINFALL_1HR_TOTAL_F_UNIT"
					+ " FROM"
					+ " 	NEA_WEATHER_DATA_ARCHIVE"
					+ " WHERE 1 = 1"
					+ " 	AND DATE(RECORD_DATETIME) >= CURDATE() "
					+ ((daysToFirstDate >= 0) ? " - INTERVAL "
							+ daysToFirstDate : " + INTERVAL "
							+ daysToFirstDate)
					+ " DAY	AND DATE(RECORD_DATETIME) < CURDATE() "
					+ ((daysToLastDate >= 0) ? " - INTERVAL " + daysToLastDate
							: " + INTERVAL " + daysToLastDate)
					+ " DAY ORDER BY RECORD_DATETIME, ID ASC");

			while (rs.next()) {
				NEAWeatherData curr = new NEAWeatherData();

				curr.setRECORD_DATETIME(rs.getTimestamp("RECORD_DATETIME"));
				curr.setID(rs.getString("ID"));
				curr.setNAME(rs.getString("NAME"));
				curr.setSTATUS(rs.getString("STATUS"));
				curr.setLATITUDE(rs.getFloat("LATITUDE"));
				curr.setLONGITUDE(rs.getFloat("LONGITUDE"));
				curr.setDBT_1M_F(rs.getFloat("DBT_1M_F"));
				curr.setDBT_1M_F_UNIT(rs.getString("DBT_1M_F_UNIT"));
				curr.setTB1_RAINFALL_5MIN_TOTAL_F(rs
						.getFloat("TB1_RAINFALL_5MIN_TOTAL_F"));
				curr.setTB1_RAINFALL_5MIN_TOTAL_F_UNIT(rs
						.getString("TB1_RAINFALL_5MIN_TOTAL_F_UNIT"));
				curr.setTB1_RAINFALL_30MIN_TOTAL_F(rs
						.getFloat("TB1_RAINFALL_30MIN_TOTAL_F"));
				curr.setTB1_RAINFALL_30MIN_TOTAL_F_UNIT(rs
						.getString("TB1_RAINFALL_30MIN_TOTAL_F_UNIT"));
				curr.setTB1_RAINFALL_1HR_TOTAL_F(rs
						.getFloat("TB1_RAINFALL_1HR_TOTAL_F"));
				curr.setTB1_RAINFALL_1HR_TOTAL_F_UNIT(rs
						.getString("TB1_RAINFALL_1HR_TOTAL_F_UNIT"));

				result.add(curr);
			}
		} catch (Exception e) {
			errorLog(e, "Query Road Opening records error");
			Vector vector = null;
			return vector;
		} finally {
			if (rs != null) {
				try {
					rs.close();
					rs = null;
				} catch (SQLException e) {
					errorLog(e, "ResultSet closing error.");
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					errorLog(e, "Statement closing error.");
				}
			}
		}

		return result;
	}
}