// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   StoredInDB.java

package itransport.tim.diss;

import itransport.tim.diss.mysqlbean.FullGraphicVMSMsg;
import itransport.tim.diss.mysqlbean.Incident;
import itransport.tim.diss.mysqlbean.MySqlSvc;
import itransport.tim.diss.mysqlbean.PGS;
import itransport.tim.diss.mysqlbean.RoadOpening;
import itransport.tim.diss.mysqlbean.RoadWorksRealTime;
import itransport.tim.diss.mysqlbean.RoadWorksRealTimeCoord;
import itransport.tim.diss.mysqlbean.TechnicalAlarm;
import itransport.tim.diss.mysqlbean.TrafficData;
import itransport.tim.diss.mysqlbean.VMSMsg;
import itransport.tim.diss.mysqlbean.traveltime.EATravelTime;
import itransport.tim.diss.mysqlbean.traveltime.TravelTimeGenerator;
import itransport.tim.diss.push.TriggerPush;
import itransport.tim.diss.push.TriggerTmcPush;
import itransport.tim.diss.push.TriggerTpegPush;
import itransport.tim.diss.push.TriggerTwitterPush;
import itransport.tim.diss.sysaw.DissemDbConnection;
import itransport.tim.diss.sysaw.DissemFiles;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package itransport.tim.diss:
//            DEM_DISSImpl, DissemGUI

public class StoredInDB implements Runnable {

	private MySqlSvc mSqlSvc_;
	private int mNoStmtPrint_;
	private int mSleepTime_;
	private int mLogDayNo_;
	private String mLogDate_;
	private String mErrorLog_;
	private String mEventDir_;
	private TravelTimeGenerator mTravelTime_;
	private DEM_DISSImpl mDissImpl_;

	// To detect whether TIM is sending Traffic Data/EA Traffic Data/EA Travel
	// Time
	private boolean isRecievingTrafficData = false;
	private boolean isRecievingEATrafficData = false;
	private boolean isRecievingEATravelTime = false;

	public StoredInDB(DEM_DISSImpl diss) {
		mNoStmtPrint_ = 10;
		mSleepTime_ = 1800;
		mLogDayNo_ = 0;
		mLogDate_ = "";
		mErrorLog_ = "Error.log";
		mEventDir_ = "";
		System.out
				.println("*******************************************************");
		System.out
				.println("* Constructing StoredInDB Thread object.....          *");
		System.out
				.println("*******************************************************");
		mDissImpl_ = diss;
		if (DissemFiles.getProperties().getProperty("STOREDDB_SLEEPTIME") != null)
			mSleepTime_ = Integer.parseInt(DissemFiles.getProperties()
					.getProperty("STOREDDB_SLEEPTIME"));
		if (DissemFiles.getProperties().getProperty("ERROR_LOG_DIR") != null)
			mErrorLog_ = String.valueOf(
					String.valueOf(DissemFiles.getProperties().getProperty(
							"ERROR_LOG_DIR"))).concat("/Error.log");
		if (DissemFiles.getProperties().getProperty("LOG_DIR") != null)
			mEventDir_ = DissemFiles.getProperties().getProperty("LOG_DIR");
		Calendar currentTime = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
		mLogDate_ = df.format(currentTime.getTime());
		if (DissemFiles.getProperties().getProperty("PRINT_SQLSTATMENT") != null)
			mNoStmtPrint_ = Integer.parseInt(DissemFiles.getProperties()
					.getProperty("PRINT_SQLSTATMENT"));
		if (DissemFiles.getProperties().getProperty("ERROR_LOG_DIR") != null)
			mSqlSvc_ = new MySqlSvc(DissemFiles.getProperties().getProperty(
					"ERROR_LOG_DIR"));
		else
			mSqlSvc_ = new MySqlSvc();
		mSqlSvc_.setHostname(DissemFiles.getProperties().getProperty(
				"MYSQL_HOSTNAME"));
		mSqlSvc_.setPort(DissemFiles.getProperties().getProperty("MYSQL_PORT"));
		mSqlSvc_.setDBname(DissemFiles.getProperties().getProperty(
				"MYSQL_DBNAME"));
		mSqlSvc_.setUsername(DissemFiles.getProperties().getProperty(
				"MYSQL_USRENAME"));
		mSqlSvc_.setPassword(DissemFiles.getProperties().getProperty(
				"MYSQL_PASSWORD"));
		mTravelTime_ = new TravelTimeGenerator(mSqlSvc_, DissemFiles
				.getProperties().getProperty("DATA_DIR"));

		TriggerPush.configure(DissemFiles.getProperties());
		TriggerTmcPush.configure(DissemFiles.getProperties());
		TriggerTpegPush.configure(DissemFiles.getProperties());
		TriggerTwitterPush.configure(DissemFiles.getProperties());

		DissemDbConnection.configure(DissemFiles.getProperties());

		System.out
				.println("*******************************************************");
		System.out
				.println("* Constructing StoredInDB Thread object completed     *");
		System.out
				.println("*******************************************************");
	}

	public void run() {
		String dateTime = "";
		System.out
				.println("***************StoredInDB Thread started***************");
		do {
			try {
				do {
					Thread.sleep(mSleepTime_ * 1000);
					Calendar currentTime = Calendar.getInstance();
					Timestamp tempTimeStamp = new Timestamp(currentTime
							.getTime().getTime());
					dateTime = tempTimeStamp.toString();
					dateTime = dateTime.substring(0, 19);
					System.out
							.println(String.valueOf(String
									.valueOf((new StringBuffer(
											"*****Start Storing data into Mysql DB process. Time: "))
											.append(dateTime).append(
													"**********"))));
					if (mDissImpl_.getnActiveConn()) {
						System.out
								.println("!!!!!CORBA servant thread active. Wait for next cycle to store data!!!!!");
					} else {
						mDissImpl_.setStoredProcF();
						try {
							if (mDissImpl_.getDispatchICVect() != null
									&& storedDispatchIC_New(mDissImpl_
											.getDispatchICVect()))
								mDissImpl_.ResetDispatchICVect();
							if (mDissImpl_.getICVect() != null
									&& storedIC_New(mDissImpl_.getICVect(),
											false)
									&& storedIC_New(mDissImpl_.getICVect(),
											true))
								mDissImpl_.ResetICVect();
							if (mDissImpl_.getICVectSync() != null
									&& storedIC_New_Sync(
											mDissImpl_.getICVectSync(), true))
								mDissImpl_.ResetICVectSync();
							if (mDissImpl_.getSimulatedICVect() != null
									&& storedSimulatedIC_New(mDissImpl_
											.getSimulatedICVect()))
								mDissImpl_.ResetSimulatedICVect();
							if (mDissImpl_.getROVect() != null
									&& storedRO(mDissImpl_.getROVect()))
								mDissImpl_.ResetROVect();
							if (mDissImpl_.getPRVect() != null
									&& storedPR(mDissImpl_.getPRVect()))
								mDissImpl_.ResetPRVect();
							if (mDissImpl_.getTAVect() != null)
								storedTA(mDissImpl_.getTAVect());
							// mDissImpl_.ResetTAVect();
							// if (mDissImpl_.getTDVect() != null &&
							// storedTD(mDissImpl_.getTDVect()))
							// mDissImpl_.ResetTDVect();
							if (mDissImpl_.getTDMap() != null
									&& storedTD(mDissImpl_.getTDMap()))
								mDissImpl_.ResetTDMap();
							if (mDissImpl_.getTTEaVect() != null
									&& storedTTEa(mDissImpl_.getTTEaVect()))
								mDissImpl_.ResetTTEaVect();
							if (mDissImpl_.getRWRTVect_() != null
									&& storedRWRT(mDissImpl_.getRWRTVect_()))
								mDissImpl_.ResetRWRTVect();

							fireTrafficDataPushEvents();

							if (mDissImpl_.getVMVect() != null
									&& storedVM(mDissImpl_.getVMVect()))
								mDissImpl_.ResetVMVect();
							/**
							 * WangDa added for full graphic push
							 */
							if (mDissImpl_.getFGVMVect() != null
									&& storedFGVM(mDissImpl_.getFGVMVect()))
								mDissImpl_.ResetFGVMVect();
							if (mDissImpl_.getPGVect() != null
									&& storedPG(mDissImpl_.getPGVect()))
								mDissImpl_.ResetPGVect();
							if (mDissImpl_.getIRIDVect() != null
									&& deleteIR(mDissImpl_.getIRIDVect()))
								mDissImpl_.ResetIRIDVect();
						} catch (Exception e) {
							System.out
									.println("Exception while functioning StoredInDB");
							System.out.println(e);
						}
						mDissImpl_.notStoredProcF();
						currentTime = Calendar.getInstance();
						currentTime.set(13, currentTime.get(13) + mSleepTime_);
						tempTimeStamp = new Timestamp(currentTime.getTime()
								.getTime());
						dateTime = tempTimeStamp.toString();
						dateTime = dateTime.substring(0, 19);
						System.out
								.println(String.valueOf(String
										.valueOf((new StringBuffer(
												"*****End of Storing data process. Process restart in "))
												.append(dateTime).append(
														"**********"))));
						currentTime = null;
						tempTimeStamp = null;
					}
				} while (true);
			} catch (InterruptedException e) {
				Calendar currentTime = Calendar.getInstance();
				Timestamp ts = new Timestamp(currentTime.getTime().getTime());
				System.out
						.println(String.valueOf(String
								.valueOf((new StringBuffer(
										"StoredInDB: InterruptedException for StoredInDB action. Time: "))
										.append(ts).append(" -"))));
				System.out.println("InterruptedException-");
				System.out.println(e);
				e.printStackTrace();
				try {
					PrintWriter pw = new PrintWriter(new FileOutputStream(
							mErrorLog_, true));
					pw.print(String.valueOf(String
							.valueOf((new StringBuffer(
									"\nStoredInDB: InterruptedException for StoredInDB action. Time: "))
									.append(ts).append(" -\n"))));
					pw.print(e);
					pw.close();
				} catch (FileNotFoundException error) {
					System.out
							.println("StoredInDB: Error log parameter error -");
					error.printStackTrace();
				} catch (IOException error) {
					System.out
							.println("StoredInDB: IOException writing error log -");
					error.printStackTrace();
				} catch (Exception error) {
					System.out
							.println("StoredInDB: Exception writing error log -");
					error.printStackTrace();
				}
			} catch (Exception e) {
				Calendar currentTime = Calendar.getInstance();
				Timestamp ts = new Timestamp(currentTime.getTime().getTime());
				System.out
						.println(String.valueOf(String
								.valueOf((new StringBuffer(
										"StoredInDB: Exception for StoredInDB action. Time: "))
										.append(ts).append(" -"))));
				System.out.println("Exception-");
				System.out.println(e);
				e.printStackTrace();
				try {
					PrintWriter pw = new PrintWriter(new FileOutputStream(
							mErrorLog_, true));
					pw.print(String.valueOf(String
							.valueOf((new StringBuffer(
									"\nStoredInDB: Exception for StoredInDB action. Time: "))
									.append(ts).append(" -\n"))));
					pw.print(e);
					pw.close();
				} catch (FileNotFoundException error) {
					System.out
							.println("StoredInDB: Error log file not found error -");
					error.printStackTrace();
				} catch (IOException error) {
					System.out
							.println("StoredInDB: IOException writing error log -");
					error.printStackTrace();
				} catch (Exception error) {
					System.out
							.println("StoredInDB: Exception writing error log -");
					error.printStackTrace();
				}
			}
		} while (true);
	}

	private void eventLog(String msg) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp ts = new Timestamp(currentTime.getTime().getTime());
			if (mLogDayNo_ != currentTime.get(5)) {
				mLogDayNo_ = currentTime.get(5);
				SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
				mLogDate_ = df.format(currentTime.getTime());
			}
			PrintWriter pw = new PrintWriter(
					new FileOutputStream(String.valueOf(String
							.valueOf((new StringBuffer(String.valueOf(String
									.valueOf(mEventDir_)))).append("/Event")
									.append(mLogDate_).append(".log"))), true));
			pw.print(String.valueOf(String
					.valueOf((new StringBuffer("\nTime: ")).append(ts)
							.append("\t").append(msg))));
			pw.close();
		} catch (FileNotFoundException error) {
			System.out.println("StoredInDB: event log file not found error -");
			error.printStackTrace();
		} catch (IOException error) {
			System.out.println("StoredInDB: IOException writing event log -");
			error.printStackTrace();
		} catch (Exception error) {
			System.out.println("StoredInDB: Exception writing event log -");
			error.printStackTrace();
		}
	}

	// This method is to reset the flags after finish processing the flags
	private void resetRecievingTrafficDataFlags() {
		isRecievingEATrafficData = false;
		isRecievingTrafficData = false;
		isRecievingEATravelTime = false;
	}

	// This method is to fire off the Push Events for Traffic Data
	private void fireTrafficDataPushEvents() {
		// If we are receiving both EA and Non EA Traffic Data, is 5min interval
		if (isRecievingEATrafficData && isRecievingTrafficData) {
			triggerPush("XML_TD");
			triggerPush("XML_TD_Time");
			triggerPush("XML_TD_Spd");
			triggerPush("XML_TD_Vol");
			triggerPush("XML_TT");
			triggerPush("XML_TD_Spd_Band");

			triggerTmcPush("TMC_TRAFFIC_SPEED");

			triggerTpegPush("TPEG_TRAFFIC_SPEED");
		} else if (isRecievingEATrafficData) {
			// Only EA Traffic Data, is 1min interval
			triggerPush("XML_TD_1");
			triggerPush("XML_TD_Time_1");
			triggerPush("XML_TD_Spd_1");
			triggerPush("XML_TD_Vol_1");
		} else if (isRecievingTrafficData) {
			// Only Traffic Data, is 5min interval
			triggerPush("XML_TD");
			triggerPush("XML_TD_Time");
			triggerPush("XML_TD_Spd");
			triggerPush("XML_TD_Vol");
			triggerPush("XML_TT");
			triggerPush("XML_TD_Spd_Band");

			triggerTmcPush("TMC_TRAFFIC_SPEED");

			triggerTpegPush("TPEG_TRAFFIC_SPEED");
		}

		// WangDa modified to separate folder for travel time
		if (isRecievingTrafficData) {
			triggerTmcPush("TMC_TRAVEL_TIME");
			triggerTpegPush("TPEG_TRAVEL_TIME");
		}

		if (isRecievingEATravelTime) {
			triggerTmcPush("TMC_TRAVEL_TIME_EA");
			triggerTpegPush("TPEG_TRAVEL_TIME_EA");
		}

		resetRecievingTrafficDataFlags();
	}

	private boolean storedIC_New(Vector<Incident> incidents,
			boolean isStoredToHis) {
		String tableName = isStoredToHis ? "INCIDENT_HIS" : "INCIDENT";
		ArrayList<HashMap<String, Object>> incidentToTweets = new ArrayList<HashMap<String, Object>>();
		int resultInsert[] = null;
		int resultUpdate[] = null;
		Vector<Incident> insertIRList = new Vector<Incident>();
		Vector<Incident> updateIRList = new Vector<Incident>();

		System.out.println("Number of IR to process" + "(" + tableName + ")"
				+ " is: " + incidents.size());

		mSqlSvc_.connect();

		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			Vector record = mSqlSvc_.retrieveVectRecord(String.valueOf(String
					.valueOf((new StringBuffer("SELECT MSG FROM " + tableName
							+ " WHERE IR_ID='")).append(tempIC.getIRID())
							.append("'"))));

			if (record.size() == 0) {
				// New IR, need to insert
				insertIRList.add(tempIC);

				if (!isStoredToHis) {
					// Store to sent as Tweets, no oldMsg for new Incident
					incidentToTweets
							.add(generateHashMapForTwitter(tempIC, null));
				}
			} else {
				// Not new, need to update
				updateIRList.add(tempIC);

				if (!isStoredToHis) {
					// Store to sent as Tweets, oldMsg from DB for existing
					// Incident
					incidentToTweets.add(generateHashMapForTwitter(tempIC,
							((Object[]) record.get(0))[0].toString()));
				}
			}
		}

		System.out.println("Number of IR to insert" + "(" + tableName + ")"
				+ " is: " + insertIRList.size());
		System.out.println("Number of IR to update" + "(" + tableName + ")"
				+ " is: " + updateIRList.size());

		if (insertIRList.size() > 0) {
			resultInsert = mSqlSvc_.executeInsertBatch(insertIRList, tableName,
					false);
		}

		if (updateIRList.size() > 0) {
			resultUpdate = mSqlSvc_.executeUpdateBatch(updateIRList, tableName,
					false);
		}

		mSqlSvc_.disconnect();
		if (!isStoredToHis) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringICDate(datetime);
			DissemGUI.setStoringnIC((new Integer(incidents.size())).toString());

			System.out
					.println("Trigger Incidents Push Event to Push/Twitter Service - start");
			// Trigger Incidents Push Event to Push Service
			triggerPush("XML_IC");

			// Trigger Incidents Push Event to TMC Push Service
			triggerTmcPush("TMC_INCIDENT");

			// Trigger Incidents Push Event to TPEG Push Service
			triggerTpegPush("TPEG_INCIDENT");

			// Trigger Incidents Push Event to Twitter Service
			for (HashMap<String, Object> data : incidentToTweets) {
				triggerTwitterPush(data);
			}

			System.out
					.println("Trigger Incidents Push Event to Push/Twitter Service - end");
		}

		int noOfInsert = resultInsert == null ? 0 : resultInsert.length;
		int noOfUpdate = resultUpdate == null ? 0 : resultUpdate.length;

		if ((noOfInsert == insertIRList.size())
				&& (noOfUpdate == updateIRList.size())) {
			return true;
		} else {
			System.out.println("noOfInsert: " + noOfInsert);
			System.out.println("noOfUpdate: " + noOfUpdate);
			return false;
		}
	}

	private boolean storedIC(Vector incidents, boolean isStoredToHis) {
		// String logStr = "storedIC Start";
		// String logStrAppendST = isStoredToHis ? (logStr + " | to his table")
		// : (logStr + " | to live table");
		// System.out.println(logStrAppendST);

		String tableName = isStoredToHis ? "INCIDENT_HIS" : "INCIDENT";

		int result[] = null;
		int congtStatus = 0;
		String queryStmt[] = new String[incidents.size()];
		mSqlSvc_.connect();

		ArrayList<HashMap<String, Object>> incidentToTweets = new ArrayList<HashMap<String, Object>>();

		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			if (tempIC.getCongStatus())
				congtStatus = 1;
			else
				congtStatus = 0;
			Vector record = mSqlSvc_.retrieveVectRecord(String.valueOf(String
					.valueOf((new StringBuffer("SELECT MSG FROM " + tableName
							+ " WHERE IR_ID='")).append(tempIC.getIRID())
							.append("'"))));

			// System.out.println("Storing IR: " + tempIC.getIRID());

			String tmpStmt;
			if (record.size() == 0) {
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO " + tableName + " VALUES('"))
						.append(tempIC.getIRID()).append("', '")
						.append(tempIC.getZoneID()).append("', '")
						.append(tempIC.getType()).append("', '")
						.append(tempIC.getStartDate()).append("',")));
				if (!tempIC.getEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getEndDate()).append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getRoadname())
										.append("', '").append(tempIC.getDir())
										.append("', '")
										.append(tempIC.getUpPt())
										.append("', '")
										.append(tempIC.getDnPt())
										.append("', '")
										.append(tempIC.getUplink())
										.append("', '")
										.append(tempIC.getDnlink())
										.append("', '")
										.append(tempIC.getStartXCoor())
										.append("', '")
										.append(tempIC.getStartYCoor())
										.append("', '")
										.append(tempIC.getEndXCoor())
										.append("', '")
										.append(tempIC.getEndYCoor())
										.append("', '")
										.append(tempIC.getUpNodeID())
										.append("', '")
										.append(tempIC.getDnNodeID())
										.append("', '")
										.append(tempIC.getUpNodeDesc())
										.append("', '")
										.append(tempIC.getDnNodeDesc())
										.append("', '")
										.append(tempIC.getDistToUpNode())
										.append("', '")
										.append(tempIC.getLocType())
										.append("', '")
										.append(tempIC.getLocCode())
										.append("', '")
										.append(tempIC.getLocDetail())
										.append("', '")
										.append(tempIC.getLaneBlk())
										.append("', '")
										.append(tempIC.getSource())
										.append("', '").append(congtStatus)
										.append("', "))));
				if (!tempIC.getCongtStartDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getCongtStartDate()).append(
											"', "))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				if (!tempIC.getCongtEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getCongtEndDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getQEndPt())
										.append("', '")
										.append(tempIC.getQEndXCoor())
										.append("', '")
										.append(tempIC.getQEndYCoor())
										.append("', "))));
				if (!tempIC.getTimeOfRemoval().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getTimeOfRemoval()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getTypeDetail())
										.append("', '")
										.append(tempIC.getNoOfFatal())
										.append("', '")
										.append(tempIC.getNoOfSerious())
										.append("', '")
										.append(tempIC.getNoOfSlight())
										.append("', '").append(tempIC.getMsg())
										.append("','")
										.append(tempIC.getComments())
										.append("','")
										.append(tempIC.getVeriState())
										.append("',"))));
				if (!tempIC.getDispatchVRS().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getDispatchVRS()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				if (!tempIC.getDispatchLTM().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getDispatchLTM()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");

				// NB_OF_VEH, TMC_END, TPEG_VERSION, DISPLAYABLE
				// tmpStmt = tmpStmt + "'" + tempIC.getNbOfVeh() + "','" + 0 +
				// "','" + 1 + "','" + 1 + "')";
				tmpStmt = tmpStmt + "'" + tempIC.getNbOfVeh() + "','" + 0
						+ "','" + 1 + "','" + 1 + "',";

				// LTOC C3 CR
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getDisplayID())
										.append("', '")
										.append(tempIC.getCauseID())
										.append("', '")
										.append(tempIC.getImportant())
										.append("', '")
										.append(tempIC.getOtherSource())
										.append("', '")
										.append(tempIC.getCamID())
										.append("','")
										.append(tempIC.getLinkUpNodeDist())
										.append("','")
										.append(tempIC.getUpNodeSiteID())
										.append("','")
										.append(tempIC.getDnNodeSiteID())
										.append("','")
										.append(tempIC.getMaxQLength())
										.append("','")
										.append(tempIC.getTunnelX())
										.append("','")
										.append(tempIC.getTunnelY())
										.append("','")
										.append(tempIC.getFaxComments())
										.append("')"))));

				// System.out.println("Insert SQL: " + tmpStmt);

				// Store to sent as Tweets, no oldMsg for new Incident
				incidentToTweets.add(generateHashMapForTwitter(tempIC, null));
			} else {
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"UPDATE " + tableName + " SET ZONE_ID='"))
						.append(tempIC.getZoneID()).append("',TYPE='")
						.append(tempIC.getType()).append("',START_DATE='")
						.append(tempIC.getStartDate()).append("',")));
				if (!tempIC.getEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("END_DATE='"))
											.append(tempIC.getEndDate())
											.append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"END_DATE=NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("ROADNAME='"))
										.append(tempIC.getRoadname())
										.append("',DIR='")
										.append(tempIC.getDir())
										.append("',UP_POINT='")
										.append(tempIC.getUpPt())
										.append("',DN_POINT='")
										.append(tempIC.getDnPt())
										.append("',UP_LINK_ID='")
										.append(tempIC.getUplink())
										.append("',DN_LINK_ID='")
										.append(tempIC.getDnlink())
										.append("',START_X_COOR='")
										.append(tempIC.getStartXCoor())
										.append("',START_Y_COOR='")
										.append(tempIC.getStartYCoor())
										.append("',END_X_COOR='")
										.append(tempIC.getEndXCoor())
										.append("',END_Y_COOR='")
										.append(tempIC.getEndYCoor())
										.append("',UP_NODE_ID='")
										.append(tempIC.getUpNodeID())
										.append("',DN_NODE_ID='")
										.append(tempIC.getDnNodeID())
										.append("',UP_NODE_DESC='")
										.append(tempIC.getUpNodeDesc())
										.append("',DN_NODE_DESC='")
										.append(tempIC.getDnNodeDesc())
										.append("',DIST_TO_UPNODE='")
										.append(tempIC.getDistToUpNode())
										.append("',LOC_TYPE='")
										.append(tempIC.getLocType())
										.append("',LOC_CODE='")
										.append(tempIC.getLocCode())
										.append("',LOC_DETAIL='")
										.append(tempIC.getLocDetail())
										.append("',LANE_BLOCKAGE='")
										.append(tempIC.getLaneBlk())
										.append("',CONGT_STATUS='")
										.append(congtStatus).append("', "))));
				if (!tempIC.getCongtStartDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"CONGT_START_DATE='")).append(
											tempIC.getCongtStartDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"CONGT_START_DATE=NULL,");
				if (!tempIC.getCongtEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"CONGT_END_DATE='")).append(
											tempIC.getCongtEndDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"CONGT_END_DATE=NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("Q_END_POINT='"))
										.append(tempIC.getQEndPt())
										.append("',Q_END_X_COOR='")
										.append(tempIC.getQEndXCoor())
										.append("',Q_END_Y_COOR='")
										.append(tempIC.getQEndYCoor())
										.append("',"))));
				if (!tempIC.getTimeOfRemoval().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"TIME_OF_REMOVAL='")).append(
											tempIC.getTimeOfRemoval()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"TIME_OF_REMOVAL=NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("TYPE_DETAIL='"))
										.append(tempIC.getTypeDetail())
										.append("',FATAL_NO='")
										.append(tempIC.getNoOfFatal())
										.append("',SERIOUS_NO='")
										.append(tempIC.getNoOfSerious())
										.append("',SLIGHT_NO='")
										.append(tempIC.getNoOfSlight())
										.append("',SOURCE='")
										.append(tempIC.getSource())
										.append("',MSG='")
										.append(tempIC.getMsg())
										.append("', COMMENTS='")
										.append(tempIC.getComments())
										.append("',VERI_STATE='")
										.append(tempIC.getVeriState())
										.append("',"))));
				if (!tempIC.getDispatchVRS().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("DISPATCH_VRS='"))
											.append(tempIC.getDispatchVRS())
											.append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"DISPATCH_VRS=NULL,");
				if (!tempIC.getDispatchLTM().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("DISPATCH_LTM='"))
											.append(tempIC.getDispatchLTM())
											.append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"DISPATCH_LTM=NULL,");

				tmpStmt = tmpStmt + "NB_OF_VEH='" + tempIC.getNbOfVeh() + "',";
				tmpStmt = tmpStmt + "TPEG_VERSION=TPEG_VERSION+1, ";

				// LTOC C3 CR
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("DISPLAY_ID='"))
										.append(tempIC.getDisplayID())
										.append("', CAUSE='")
										.append(tempIC.getCauseID())
										.append("', IMPORTANT='")
										.append(tempIC.getImportant())
										.append("', OTHER_SOURCE='")
										.append(tempIC.getOtherSource())
										.append("', CAM_ID='")
										.append(tempIC.getCamID())
										.append("',DIST_TO_LINK_UPNODE='")
										.append(tempIC.getLinkUpNodeDist())
										.append("',UP_NODE_SITE_ID='")
										.append(tempIC.getUpNodeSiteID())
										.append("',DN_NODE_SITE_ID='")
										.append(tempIC.getDnNodeSiteID())
										.append("',MAX_Q_LENGTH='")
										.append(tempIC.getMaxQLength())
										.append("',TUNNEL_X='")
										.append(tempIC.getTunnelX())
										.append("',TUNNEL_Y='")
										.append(tempIC.getTunnelY())
										.append("',FAX_COMMENTS='")
										.append(tempIC.getFaxComments())
										.append("'"))));

				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer(" WHERE IR_ID='"))
										.append(tempIC.getIRID()).append("'"))));

				// System.out.println("Update SQL: " + tmpStmt);

				if (!isStoredToHis) {
					// Store to sent as Tweets, oldMsg from DB for existing
					// Incident
					incidentToTweets.add(generateHashMapForTwitter(tempIC,
							((Object[]) record.get(0))[0].toString()));
				}
			}
			queryStmt[i] = tmpStmt;
			// eventLog(tmpStmt);
		}

		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null && !isStoredToHis) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringICDate(datetime);
			DissemGUI.setStoringnIC((new Integer(incidents.size())).toString());

			// Trigger Incidents Push Event to Push Service
			triggerPush("XML_IC");

			// Trigger Incidents Push Event to TMC Push Service
			triggerTmcPush("TMC_INCIDENT");

			// Trigger Incidents Push Event to TPEG Push Service
			triggerTpegPush("TPEG_INCIDENT");

			// Trigger Incidents Push Event to Twitter Service
			for (HashMap<String, Object> data : incidentToTweets) {
				triggerTwitterPush(data);
			}

			// System.out.println("storedIC End");
		}

		if (result != null) {
			return true;
		} else {
			return false;
		}
	}

	private boolean storedIC_New_Sync(Vector<Incident> incidents,
			boolean isStoredToHis) {
		String tableName = "INCIDENT_HIS";
		ArrayList<HashMap<String, Object>> incidentToTweets = new ArrayList<HashMap<String, Object>>();
		int resultUpdate[] = null;
		Vector<Incident> updateIRList = new Vector<Incident>();

		System.out.println("Number of IR to process to storedIC_New_Sync" + "("
				+ tableName + ")" + " is: " + incidents.size());

		mSqlSvc_.connect();

		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			Vector record = mSqlSvc_.retrieveVectRecord(String.valueOf(String
					.valueOf((new StringBuffer("SELECT MSG FROM " + tableName
							+ " WHERE IR_ID='")).append(tempIC.getIRID())
							.append("'"))));

			// Not new, need to update
			updateIRList.add(tempIC);

		}
		System.out.println("Number of IR to update" + "(" + tableName + ")"
				+ " is: " + updateIRList.size());

		if (updateIRList.size() > 0) {
			resultUpdate = mSqlSvc_.executeUpdateBatchSync(updateIRList,
					tableName);
		}

		mSqlSvc_.disconnect();

		int noOfUpdate = resultUpdate == null ? 0 : resultUpdate.length;

		if ((noOfUpdate == updateIRList.size())) {
			return true;
		} else {
			System.out.println("noOfUpdate: " + noOfUpdate);
			return false;
		}
	}

	private boolean storedSimulatedIC_New(Vector<Incident> incidents) {
		String tableName = "SIM_INCIDENT";

		int resultInsert[] = null;
		int resultUpdate[] = null;
		Vector<Incident> insertIRList = new Vector<Incident>();
		Vector<Incident> updateIRList = new Vector<Incident>();

		System.out.println("Number of IR to process" + "(" + tableName + ")"
				+ " is: " + incidents.size());

		mSqlSvc_.connect();

		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			Vector record = mSqlSvc_.retrieveVectRecord(String.valueOf(String
					.valueOf((new StringBuffer("SELECT ZONE_ID FROM "
							+ tableName + " WHERE IR_ID='")).append(
							tempIC.getIRID()).append("'"))));

			if (record.size() == 0) {
				// New IR, need to insert
				insertIRList.add(tempIC);
			} else {
				// Not new, need to update
				updateIRList.add(tempIC);

			}
		}

		System.out.println("Number of IR to insert" + "(" + tableName + ")"
				+ " is: " + insertIRList.size());
		System.out.println("Number of IR to update" + "(" + tableName + ")"
				+ " is: " + updateIRList.size());

		if (insertIRList.size() > 0) {
			resultInsert = mSqlSvc_.executeInsertBatch(insertIRList, tableName,
					true);
		}

		if (updateIRList.size() > 0) {
			resultUpdate = mSqlSvc_.executeUpdateBatch(updateIRList, tableName,
					true);
		}

		mSqlSvc_.disconnect();

		int noOfInsert = resultInsert == null ? 0 : resultInsert.length;
		int noOfUpdate = resultUpdate == null ? 0 : resultUpdate.length;

		if ((noOfInsert == insertIRList.size())
				&& (noOfUpdate == updateIRList.size())) {
			return true;
		} else {
			System.out.println("noOfInsert: " + noOfInsert);
			System.out.println("noOfUpdate: " + noOfUpdate);
			return false;
		}
	}

	private boolean storedSimulatedIC(Vector incidents) {
		int result[] = null;
		int congtStatus = 0;
		String queryStmt[] = new String[incidents.size()];
		mSqlSvc_.connect();
		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			if (tempIC.getCongStatus())
				congtStatus = 1;
			else
				congtStatus = 0;
			Vector record = mSqlSvc_.retrieveVectRecord(new StringBuffer(
					"SELECT ZONE_ID FROM SIM_INCIDENT WHERE IR_ID='")
					.append(tempIC.getIRID()).append("'").toString());
			String tmpStmt;
			if (record.size() == 0) {
				tmpStmt = new StringBuffer("INSERT INTO SIM_INCIDENT VALUES('")
						.append(tempIC.getIRID()).append("', '")
						.append(tempIC.getZoneID()).append("', '")
						.append(tempIC.getType()).append("', '")
						.append(tempIC.getStartDate()).append("',").toString();
				if (!tempIC.getEndDate().equals(""))
					tmpStmt = tmpStmt
							+ new StringBuffer("'").append(tempIC.getEndDate())
									.append("',").toString();
				else
					tmpStmt = tmpStmt + "NULL,";
				tmpStmt = tmpStmt
						+ new StringBuffer("'").append(tempIC.getRoadname())
								.append("', '").append(tempIC.getDir())
								.append("', '").append(tempIC.getUpPt())
								.append("', '").append(tempIC.getDnPt())
								.append("', '").append(tempIC.getUplink())
								.append("', '").append(tempIC.getDnlink())
								.append("', '").append(tempIC.getStartXCoor())
								.append("', '").append(tempIC.getStartYCoor())
								.append("', '").append(tempIC.getEndXCoor())
								.append("', '").append(tempIC.getEndYCoor())
								.append("', '").append(tempIC.getUpNodeID())
								.append("', '").append(tempIC.getDnNodeID())
								.append("', '").append(tempIC.getUpNodeDesc())
								.append("', '").append(tempIC.getDnNodeDesc())
								.append("', '")
								.append(tempIC.getDistToUpNode())
								.append("', '").append(tempIC.getLocType())
								.append("', '").append(tempIC.getLocCode())
								.append("', '").append(tempIC.getLocDetail())
								.append("', '").append(tempIC.getLaneBlk())
								.append("', '").append(tempIC.getSource())
								.append("', '").append(congtStatus)
								.append("', ").toString();
				if (!tempIC.getCongtStartDate().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getCongtStartDate()).append(
											"', "))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat("NULL,");
				if (!tempIC.getCongtEndDate().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getCongtEndDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat("NULL,");
				tmpStmt = tmpStmt
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getQEndPt())
										.append("', '")
										.append(tempIC.getQEndXCoor())
										.append("', '")
										.append(tempIC.getQEndYCoor())
										.append("', "))));
				if (!tempIC.getTimeOfRemoval().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getTimeOfRemoval()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat("NULL,");
				tmpStmt = tmpStmt
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getTypeDetail())
										.append("', '")
										.append(tempIC.getNoOfFatal())
										.append("', '")
										.append(tempIC.getNoOfSerious())
										.append("', '")
										.append(tempIC.getNoOfSlight())
										.append("', '").append(tempIC.getMsg())
										.append("','")
										.append(tempIC.getComments())
										.append("','")
										.append(tempIC.getVeriState())
										.append("',"))));
				if (!tempIC.getDispatchVRS().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getDispatchVRS()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat("NULL,");
				if (!tempIC.getDispatchLTM().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getDispatchLTM()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat("NULL,");

				// NB_OF_VEH, TMC_END, TPEG_VERSION
				tmpStmt = tmpStmt + "'" + tempIC.getNbOfVeh() + "','" + 0
						+ "','" + 1 + "',";

				// LTOC C3 CR
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getDisplayID())
										.append("', '")
										.append(tempIC.getCauseID())
										.append("', '")
										.append(tempIC.getImportant())
										.append("', '")
										.append(tempIC.getOtherSource())
										.append("', '")
										.append(tempIC.getCamID())
										.append("','")
										.append(tempIC.getLinkUpNodeDist())
										.append("','")
										.append(tempIC.getUpNodeSiteID())
										.append("','")
										.append(tempIC.getDnNodeSiteID())
										.append("','")
										.append(tempIC.getMaxQLength())
										.append("','")
										.append(tempIC.getTunnelX())
										.append("','")
										.append(tempIC.getTunnelY())
										.append("','")
										.append(tempIC.getFaxComments())
										.append("')"))));

				// System.out.println("Insert SQL: " + tmpStmt);
			} else {
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"UPDATE SIM_INCIDENT SET ZONE_ID='"))
						.append(tempIC.getZoneID()).append("',TYPE='")
						.append(tempIC.getType()).append("',START_DATE='")
						.append(tempIC.getStartDate()).append("',")));
				if (!tempIC.getEndDate().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("END_DATE='"))
											.append(tempIC.getEndDate())
											.append("',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat("END_DATE=NULL,");
				tmpStmt = tmpStmt
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("ROADNAME='"))
										.append(tempIC.getRoadname())
										.append("',DIR='")
										.append(tempIC.getDir())
										.append("',UP_POINT='")
										.append(tempIC.getUpPt())
										.append("',DN_POINT='")
										.append(tempIC.getDnPt())
										.append("',UP_LINK_ID='")
										.append(tempIC.getUplink())
										.append("',DN_LINK_ID='")
										.append(tempIC.getDnlink())
										.append("',START_X_COOR='")
										.append(tempIC.getStartXCoor())
										.append("',START_Y_COOR='")
										.append(tempIC.getStartYCoor())
										.append("',END_X_COOR='")
										.append(tempIC.getEndXCoor())
										.append("',END_Y_COOR='")
										.append(tempIC.getEndYCoor())
										.append("',UP_NODE_ID='")
										.append(tempIC.getUpNodeID())
										.append("',DN_NODE_ID='")
										.append(tempIC.getDnNodeID())
										.append("',UP_NODE_DESC='")
										.append(tempIC.getUpNodeDesc())
										.append("',DN_NODE_DESC='")
										.append(tempIC.getDnNodeDesc())
										.append("',DIST_TO_UPNODE='")
										.append(tempIC.getDistToUpNode())
										.append("',LOC_TYPE='")
										.append(tempIC.getLocType())
										.append("',LOC_CODE='")
										.append(tempIC.getLocCode())
										.append("',LOC_DETAIL='")
										.append(tempIC.getLocDetail())
										.append("',LANE_BLOCKAGE='")
										.append(tempIC.getLaneBlk())
										.append("',CONGT_STATUS='")
										.append(congtStatus).append("', "))));
				if (!tempIC.getCongtStartDate().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"CONGT_START_DATE='")).append(
											tempIC.getCongtStartDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat(
							"CONGT_START_DATE=NULL,");
				if (!tempIC.getCongtEndDate().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"CONGT_END_DATE='")).append(
											tempIC.getCongtEndDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat(
							"CONGT_END_DATE=NULL,");
				tmpStmt = tmpStmt
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("Q_END_POINT='"))
										.append(tempIC.getQEndPt())
										.append("',Q_END_X_COOR='")
										.append(tempIC.getQEndXCoor())
										.append("',Q_END_Y_COOR='")
										.append(tempIC.getQEndYCoor())
										.append("',"))));
				if (!tempIC.getTimeOfRemoval().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"TIME_OF_REMOVAL='")).append(
											tempIC.getTimeOfRemoval()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat(
							"TIME_OF_REMOVAL=NULL,");
				tmpStmt = tmpStmt
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("TYPE_DETAIL='"))
										.append(tempIC.getTypeDetail())
										.append("',FATAL_NO='")
										.append(tempIC.getNoOfFatal())
										.append("',SERIOUS_NO='")
										.append(tempIC.getNoOfSerious())
										.append("',SLIGHT_NO='")
										.append(tempIC.getNoOfSlight())
										.append("',SOURCE='")
										.append(tempIC.getSource())
										.append("',MSG='")
										.append(tempIC.getMsg())
										.append("', COMMENTS='")
										.append(tempIC.getComments())
										.append("',VERI_STATE='")
										.append(tempIC.getVeriState())
										.append("',"))));
				if (!tempIC.getDispatchVRS().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("DISPATCH_VRS='"))
											.append(tempIC.getDispatchVRS())
											.append("',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat(
							"DISPATCH_VRS=NULL,");
				if (!tempIC.getDispatchLTM().equals(""))
					tmpStmt = tmpStmt
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("DISPATCH_LTM='"))
											.append(tempIC.getDispatchLTM())
											.append("',"))));
				else
					tmpStmt = String.valueOf(tmpStmt).concat(
							"DISPATCH_LTM=NULL,");

				tmpStmt = tmpStmt + "NB_OF_VEH='" + tempIC.getNbOfVeh() + "',";
				tmpStmt = tmpStmt + "TPEG_VERSION=TPEG_VERSION+1, ";

				// LTOC C3 CR
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("DISPLAY_ID='"))
										.append(tempIC.getDisplayID())
										.append("', CAUSE='")
										.append(tempIC.getCauseID())
										.append("', IMPORTANT='")
										.append(tempIC.getImportant())
										.append("', OTHER_SOURCE='")
										.append(tempIC.getOtherSource())
										.append("', CAM_ID='")
										.append(tempIC.getCamID())
										.append("',DIST_TO_LINK_UPNODE='")
										.append(tempIC.getLinkUpNodeDist())
										.append("',UP_NODE_SITE_ID='")
										.append(tempIC.getUpNodeSiteID())
										.append("',DN_NODE_SITE_ID='")
										.append(tempIC.getDnNodeSiteID())
										.append("',MAX_Q_LENGTH='")
										.append(tempIC.getMaxQLength())
										.append("',TUNNEL_X='")
										.append(tempIC.getTunnelX())
										.append("',TUNNEL_Y='")
										.append(tempIC.getTunnelY())
										.append("',FAX_COMMENTS='")
										.append(tempIC.getFaxComments())
										.append("'"))));

				tmpStmt = tmpStmt
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer(" WHERE IR_ID='"))
										.append(tempIC.getIRID()).append("'"))));
				// System.out.println("Update SQL: " + tmpStmt);
			}
			queryStmt[i] = tmpStmt;
			// eventLog(tmpStmt);
			// System.out.println("Insert Simulated IR[" + i + "]: " + tmpStmt);
		}

		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			return true;
		} else {
			return false;
		}
	}

	private boolean storedDispatchIC_New(Vector<Incident> incidents) {
		String tableName = "DISPATCH_INCIDENT";

		int resultInsert[] = null;
		int resultUpdate[] = null;
		Vector<Incident> insertIRList = new Vector<Incident>();
		Vector<Incident> updateIRList = new Vector<Incident>();

		System.out.println("Number of IR to process" + "(" + tableName + ")"
				+ " is: " + incidents.size());

		mSqlSvc_.connect();

		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			Vector record = mSqlSvc_.retrieveVectRecord(String.valueOf(String
					.valueOf((new StringBuffer("SELECT ZONE_ID FROM "
							+ tableName + " WHERE IR_ID='")).append(
							tempIC.getIRID()).append("'"))));

			if (record.size() == 0) {
				// New IR, need to insert
				insertIRList.add(tempIC);
			} else {
				// Not new, need to update
				updateIRList.add(tempIC);

			}
		}

		System.out.println("Number of IR to insert" + "(" + tableName + ")"
				+ " is: " + insertIRList.size());
		System.out.println("Number of IR to update" + "(" + tableName + ")"
				+ " is: " + updateIRList.size());

		if (insertIRList.size() > 0) {
			resultInsert = mSqlSvc_.executeInsertBatch(insertIRList, tableName,
					true);
		}

		if (updateIRList.size() > 0) {
			resultUpdate = mSqlSvc_.executeUpdateBatch(updateIRList, tableName,
					true);
		}

		mSqlSvc_.disconnect();

		int noOfInsert = resultInsert == null ? 0 : resultInsert.length;
		int noOfUpdate = resultUpdate == null ? 0 : resultUpdate.length;

		if ((noOfInsert == insertIRList.size())
				&& (noOfUpdate == updateIRList.size())) {
			return true;
		} else {
			System.out.println("noOfInsert: " + noOfInsert);
			System.out.println("noOfUpdate: " + noOfUpdate);
			return false;
		}
	}

	private boolean storedDispatchIC(Vector incidents) {
		int result[] = null;
		int congtStatus = 0;
		String queryStmt[] = new String[incidents.size()];
		mSqlSvc_.connect();
		for (int i = 0; i < incidents.size(); i++) {
			Incident tempIC = (Incident) incidents.elementAt(i);
			if (tempIC.getCongStatus())
				congtStatus = 1;
			else
				congtStatus = 0;
			Vector record = mSqlSvc_
					.retrieveVectRecord(String.valueOf(String
							.valueOf((new StringBuffer(
									"SELECT ZONE_ID FROM DISPATCH_INCIDENT WHERE IR_ID='"))
									.append(tempIC.getIRID()).append("'"))));
			String tmpStmt;
			if (record.size() == 0) {
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO DISPATCH_INCIDENT VALUES('"))
						.append(tempIC.getIRID()).append("', '")
						.append(tempIC.getZoneID()).append("', '")
						.append(tempIC.getType()).append("', '")
						.append(tempIC.getStartDate()).append("',")));
				if (!tempIC.getEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getEndDate()).append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getRoadname())
										.append("', '").append(tempIC.getDir())
										.append("', '")
										.append(tempIC.getUpPt())
										.append("', '")
										.append(tempIC.getDnPt())
										.append("', '")
										.append(tempIC.getUplink())
										.append("', '")
										.append(tempIC.getDnlink())
										.append("', '")
										.append(tempIC.getStartXCoor())
										.append("', '")
										.append(tempIC.getStartYCoor())
										.append("', '")
										.append(tempIC.getEndXCoor())
										.append("', '")
										.append(tempIC.getEndYCoor())
										.append("', '")
										.append(tempIC.getUpNodeID())
										.append("', '")
										.append(tempIC.getDnNodeID())
										.append("', '")
										.append(tempIC.getUpNodeDesc())
										.append("', '")
										.append(tempIC.getDnNodeDesc())
										.append("', '")
										.append(tempIC.getDistToUpNode())
										.append("', '")
										.append(tempIC.getLocType())
										.append("', '")
										.append(tempIC.getLocCode())
										.append("', '")
										.append(tempIC.getLocDetail())
										.append("', '")
										.append(tempIC.getLaneBlk())
										.append("', '")
										.append(tempIC.getSource())
										.append("', '").append(congtStatus)
										.append("', "))));
				if (!tempIC.getCongtStartDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getCongtStartDate()).append(
											"', "))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				if (!tempIC.getCongtEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getCongtEndDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getQEndPt())
										.append("', '")
										.append(tempIC.getQEndXCoor())
										.append("', '")
										.append(tempIC.getQEndYCoor())
										.append("', "))));
				if (!tempIC.getTimeOfRemoval().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getTimeOfRemoval()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getTypeDetail())
										.append("', '")
										.append(tempIC.getNoOfFatal())
										.append("', '")
										.append(tempIC.getNoOfSerious())
										.append("', '")
										.append(tempIC.getNoOfSlight())
										.append("', '").append(tempIC.getMsg())
										.append("','")
										.append(tempIC.getComments())
										.append("','")
										.append(tempIC.getVeriState())
										.append("',"))));
				if (!tempIC.getDispatchVRS().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getDispatchVRS()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");
				if (!tempIC.getDispatchLTM().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("'")).append(
											tempIC.getDispatchLTM()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"NULL,");

				// NB_OF_VEH, TMC_END, TPEG_VERSION
				tmpStmt = tmpStmt + "'" + tempIC.getNbOfVeh() + "','" + 0
						+ "','" + 1 + "',";

				// LTOC C3 CR
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("'"))
										.append(tempIC.getDisplayID())
										.append("', '")
										.append(tempIC.getCauseID())
										.append("', '")
										.append(tempIC.getImportant())
										.append("', '")
										.append(tempIC.getOtherSource())
										.append("', '")
										.append(tempIC.getCamID())
										.append("','")
										.append(tempIC.getLinkUpNodeDist())
										.append("','")
										.append(tempIC.getUpNodeSiteID())
										.append("','")
										.append(tempIC.getDnNodeSiteID())
										.append("','")
										.append(tempIC.getMaxQLength())
										.append("','")
										.append(tempIC.getTunnelX())
										.append("','")
										.append(tempIC.getTunnelY())
										.append("','")
										.append(tempIC.getFaxComments())
										.append("')"))));

				// System.out.println("Insert SQL: " + tmpStmt);
			} else {
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"UPDATE DISPATCH_INCIDENT SET ZONE_ID='"))
						.append(tempIC.getZoneID()).append("',TYPE='")
						.append(tempIC.getType()).append("',START_DATE='")
						.append(tempIC.getStartDate()).append("',")));
				if (!tempIC.getEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("END_DATE='"))
											.append(tempIC.getEndDate())
											.append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"END_DATE=NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("ROADNAME='"))
										.append(tempIC.getRoadname())
										.append("',DIR='")
										.append(tempIC.getDir())
										.append("',UP_POINT='")
										.append(tempIC.getUpPt())
										.append("',DN_POINT='")
										.append(tempIC.getDnPt())
										.append("',UP_LINK_ID='")
										.append(tempIC.getUplink())
										.append("',DN_LINK_ID='")
										.append(tempIC.getDnlink())
										.append("',START_X_COOR='")
										.append(tempIC.getStartXCoor())
										.append("',START_Y_COOR='")
										.append(tempIC.getStartYCoor())
										.append("',END_X_COOR='")
										.append(tempIC.getEndXCoor())
										.append("',END_Y_COOR='")
										.append(tempIC.getEndYCoor())
										.append("',UP_NODE_ID='")
										.append(tempIC.getUpNodeID())
										.append("',DN_NODE_ID='")
										.append(tempIC.getDnNodeID())
										.append("',UP_NODE_DESC='")
										.append(tempIC.getUpNodeDesc())
										.append("',DN_NODE_DESC='")
										.append(tempIC.getDnNodeDesc())
										.append("',DIST_TO_UPNODE='")
										.append(tempIC.getDistToUpNode())
										.append("',LOC_TYPE='")
										.append(tempIC.getLocType())
										.append("',LOC_CODE='")
										.append(tempIC.getLocCode())
										.append("',LOC_DETAIL='")
										.append(tempIC.getLocDetail())
										.append("',LANE_BLOCKAGE='")
										.append(tempIC.getLaneBlk())
										.append("',CONGT_STATUS='")
										.append(congtStatus).append("', "))));
				if (!tempIC.getCongtStartDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"CONGT_START_DATE='")).append(
											tempIC.getCongtStartDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"CONGT_START_DATE=NULL,");
				if (!tempIC.getCongtEndDate().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"CONGT_END_DATE='")).append(
											tempIC.getCongtEndDate()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"CONGT_END_DATE=NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("Q_END_POINT='"))
										.append(tempIC.getQEndPt())
										.append("',Q_END_X_COOR='")
										.append(tempIC.getQEndXCoor())
										.append("',Q_END_Y_COOR='")
										.append(tempIC.getQEndYCoor())
										.append("',"))));
				if (!tempIC.getTimeOfRemoval().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer(
											"TIME_OF_REMOVAL='")).append(
											tempIC.getTimeOfRemoval()).append(
											"',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"TIME_OF_REMOVAL=NULL,");
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("TYPE_DETAIL='"))
										.append(tempIC.getTypeDetail())
										.append("',FATAL_NO='")
										.append(tempIC.getNoOfFatal())
										.append("',SERIOUS_NO='")
										.append(tempIC.getNoOfSerious())
										.append("',SLIGHT_NO='")
										.append(tempIC.getNoOfSlight())
										.append("',SOURCE='")
										.append(tempIC.getSource())
										.append("',MSG='")
										.append(tempIC.getMsg())
										.append("', COMMENTS='")
										.append(tempIC.getComments())
										.append("',VERI_STATE='")
										.append(tempIC.getVeriState())
										.append("',"))));
				if (!tempIC.getDispatchVRS().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("DISPATCH_VRS='"))
											.append(tempIC.getDispatchVRS())
											.append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"DISPATCH_VRS=NULL,");
				if (!tempIC.getDispatchLTM().equals(""))
					tmpStmt = String.valueOf(tmpStmt)
							+ String.valueOf(String.valueOf(String
									.valueOf((new StringBuffer("DISPATCH_LTM='"))
											.append(tempIC.getDispatchLTM())
											.append("',"))));
				else
					tmpStmt = String.valueOf(String.valueOf(tmpStmt)).concat(
							"DISPATCH_LTM=NULL,");

				tmpStmt = tmpStmt + "NB_OF_VEH='" + tempIC.getNbOfVeh() + "',";
				tmpStmt = tmpStmt + "TPEG_VERSION=TPEG_VERSION+1, ";

				// LTOC C3 CR
				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer("DISPLAY_ID='"))
										.append(tempIC.getDisplayID())
										.append("', CAUSE='")
										.append(tempIC.getCauseID())
										.append("', IMPORTANT='")
										.append(tempIC.getImportant())
										.append("', OTHER_SOURCE='")
										.append(tempIC.getOtherSource())
										.append("', CAM_ID='")
										.append(tempIC.getCamID())
										.append("',DIST_TO_LINK_UPNODE='")
										.append(tempIC.getLinkUpNodeDist())
										.append("',UP_NODE_SITE_ID='")
										.append(tempIC.getUpNodeSiteID())
										.append("',DN_NODE_SITE_ID='")
										.append(tempIC.getDnNodeSiteID())
										.append("',MAX_Q_LENGTH='")
										.append(tempIC.getMaxQLength())
										.append("',TUNNEL_X='")
										.append(tempIC.getTunnelX())
										.append("',TUNNEL_Y='")
										.append(tempIC.getTunnelY())
										.append("',FAX_COMMENTS='")
										.append(tempIC.getFaxComments())
										.append("'"))));

				tmpStmt = String.valueOf(tmpStmt)
						+ String.valueOf(String.valueOf(String
								.valueOf((new StringBuffer(" WHERE IR_ID='"))
										.append(tempIC.getIRID()).append("'"))));

				// System.out.println("Update SQL: " + tmpStmt);
			}
			queryStmt[i] = tmpStmt;
			// eventLog(tmpStmt);
		}

		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		return true;
	}

	private boolean storedPR(Vector plannedRoadOpening) {
		int result[] = null;
		String queryStmt[] = new String[plannedRoadOpening.size()];
		for (int i = 0; i < plannedRoadOpening.size(); i++) {
			RoadOpening tempPR = (RoadOpening) plannedRoadOpening.elementAt(i);
			if (!tempPR.getEndDate().equals(""))
				queryStmt[i] = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO PLANNED_ROAD_OPENING VALUES('"))
						.append(tempPR.getRoadID()).append("', '")
						.append(tempPR.getType()).append("', '")
						.append(tempPR.getStartDate()).append("', '")
						.append(tempPR.getEndDate()).append("', '")
						.append(tempPR.getSvcDeptName()).append("', '")
						.append(tempPR.getRoadname()).append("', '")
						.append(tempPR.getLaneClosure()).append("', '")
						.append(tempPR.getOther()).append("', '")
						.append(tempPR.getMsg()).append("', CURRENT_DATE)")));
			else
				queryStmt[i] = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO PLANNED_ROAD_OPENING VALUES('"))
						.append(tempPR.getRoadID()).append("', '")
						.append(tempPR.getType()).append("', '")
						.append(tempPR.getStartDate()).append("', NULL, '")
						.append(tempPR.getSvcDeptName()).append("', '")
						.append(tempPR.getRoadname()).append("', '")
						.append(tempPR.getLaneClosure()).append("', '")
						.append(tempPR.getOther()).append("', '")
						.append(tempPR.getMsg()).append("', CURRENT_DATE)")));
			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		mSqlSvc_.connect();
		Calendar currentCal = Calendar.getInstance();
		mSqlSvc_.executeUpdate("TRUNCATE PLANNED_ROAD_OPENING");
		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringPRDate(datetime);
			DissemGUI.setStoringnPR((new Integer(plannedRoadOpening.size()))
					.toString());

			// Trigger Planned Road Opening Push Event to Push Service
			triggerPush("XML_PR");

			// Trigger Planned Road Opening Push Event to TPEG Push Service
			triggerTpegPush("TPEG_PLANNED_ROADWORK");

			return true;
		} else {
			return false;
		}
	}

	private boolean storedRO(Vector roadOpening) {
		int result[] = null;
		String queryStmt[] = new String[roadOpening.size()];
		for (int i = 0; i < roadOpening.size(); i++) {
			RoadOpening tempRO = (RoadOpening) roadOpening.elementAt(i);
			if (!tempRO.getEndDate().equals(""))
				queryStmt[i] = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO ROAD_OPENING VALUES('"))
						.append(tempRO.getRoadID()).append("', '")
						.append(tempRO.getType()).append("', '")
						.append(tempRO.getStartDate()).append("', '")
						.append(tempRO.getEndDate()).append("', '")
						.append(tempRO.getSvcDeptName()).append("', '")
						.append(tempRO.getRoadname()).append("', '")
						.append(tempRO.getLaneClosure()).append("', '")
						.append(tempRO.getOther()).append("', '")
						.append(tempRO.getMsg()).append("', CURRENT_DATE)")));
			else
				queryStmt[i] = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO ROAD_OPENING VALUES('"))
						.append(tempRO.getRoadID()).append("', '")
						.append(tempRO.getType()).append("', '")
						.append(tempRO.getStartDate()).append("', NULL, '")
						.append(tempRO.getSvcDeptName()).append("', '")
						.append(tempRO.getRoadname()).append("', '")
						.append(tempRO.getOther()).append("', '")
						.append(tempRO.getMsg()).append("', CURRENT_DATE)")));
			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		mSqlSvc_.connect();
		Calendar currentCal = Calendar.getInstance();
		mSqlSvc_.executeUpdate("TRUNCATE ROAD_OPENING");
		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringRODate(datetime);
			DissemGUI.setStoringnRO((new Integer(roadOpening.size()))
					.toString());

			// Trigger Road Opening Push Event to Push Service
			triggerPush("XML_RO");

			// Trigger Road Opening Push Event to TPEG Push Service
			triggerTpegPush("TPEG_ROADWORK");

			return true;
		} else {
			return false;
		}
	}

	private boolean storedTD(ConcurrentHashMap trafficData) {
		// Reset the flags first before processing the Traffic Data
		resetRecievingTrafficDataFlags();

		int result[] = null;
		Hashtable SpeedHash = null;
		String queryStmt[] = new String[trafficData.size()];
		Calendar currentTime = Calendar.getInstance();
		Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
		SpeedHash = new Hashtable(4000, 4000F);

		int i = 0;
		for (Object value : trafficData.values()) {
			TrafficData tempTD = (TrafficData) value;
			queryStmt[i] = String.valueOf(String.valueOf((new StringBuffer(
					"INSERT INTO TRAFFIC_DATA VALUES('")).append(tStamp)
					.append("', '").append(tempTD.getLinkID()).append("', '")
					.append(tempTD.getSpeed()).append("', '")
					.append(tempTD.getVolume()).append("', '")
					.append(tempTD.getLinkType()).append("')")));
			Integer intID = new Integer(tempTD.getLinkID());
			Integer intSpd = new Integer(tempTD.getSpeed());

			// LinkType 3 = EA Traffic Data, do not generate Travel Time for EA
			// Traffic Data
			if (tempTD.getLinkType() != 3) {
				SpeedHash.put(intID, intSpd);
				isRecievingTrafficData = true;
			} else {
				isRecievingEATrafficData = true;
			}

			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);

			i++;
		}

		mSqlSvc_.connect();
		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringTDDate(datetime);
			DissemGUI.setStoringnTD((new Integer(trafficData.size()))
					.toString());
			/**
			 * Bug fix by WangDa
			 */
			if (isRecievingTrafficData == true) {
				mTravelTime_.UpdateTravelTime(SpeedHash);
			}
			SpeedHash = null;

			return true;
		} else {
			return false;
		}
	}

	private boolean storedTD(Vector trafficData) {
		// Reset the flags first before processing the Traffic Data
		resetRecievingTrafficDataFlags();

		int result[] = null;
		Hashtable SpeedHash = null;
		String queryStmt[] = new String[trafficData.size()];
		Calendar currentTime = Calendar.getInstance();
		Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
		SpeedHash = new Hashtable(4000, 4000F);
		for (int i = 0; i < trafficData.size(); i++) {
			TrafficData tempTD = (TrafficData) trafficData.elementAt(i);
			queryStmt[i] = String.valueOf(String.valueOf((new StringBuffer(
					"INSERT INTO TRAFFIC_DATA VALUES('")).append(tStamp)
					.append("', '").append(tempTD.getLinkID()).append("', '")
					.append(tempTD.getSpeed()).append("', '")
					.append(tempTD.getVolume()).append("', '")
					.append(tempTD.getLinkType()).append("')")));
			Integer intID = new Integer(tempTD.getLinkID());
			Integer intSpd = new Integer(tempTD.getSpeed());

			// LinkType 3 = EA Traffic Data, do not generate Travel Time for EA
			// Traffic Data
			if (tempTD.getLinkType() != 3) {
				SpeedHash.put(intID, intSpd);
				isRecievingTrafficData = true;
			} else {
				isRecievingEATrafficData = true;
			}

			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		mSqlSvc_.connect();
		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringTDDate(datetime);
			DissemGUI.setStoringnTD((new Integer(trafficData.size()))
					.toString());
			/**
			 * Bug fix by WangDa
			 */
			if (isRecievingTrafficData == true) {
				mTravelTime_.UpdateTravelTime(SpeedHash);
			}
			SpeedHash = null;

			return true;
		} else {
			return false;
		}
	}

	private boolean storedTA(Vector alarm) {
		int result[] = null;
		String queryStmt[] = new String[alarm.size()];
		mSqlSvc_.connect();
		for (int i = 0; i < alarm.size(); i++) {
			TechnicalAlarm tempTA = (TechnicalAlarm) alarm.elementAt(i);
			Vector record = mSqlSvc_
					.retrieveVectRecord(String.valueOf(String
							.valueOf((new StringBuffer(
									"SELECT NODE_ID FROM TECHNICAL_ALARM WHERE ALARM_ID='"))
									.append(tempTA.getAlarmID()).append("'"))));
			String tmpStmt;
			if (record.size() == 0) {
				if (!tempTA.getEndDate().equals(""))
					tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
							"INSERT INTO TECHNICAL_ALARM VALUES('"))
							.append(tempTA.getAlarmID()).append("', '")
							.append(tempTA.getNodeID()).append("', '")
							.append(tempTA.getJunctionName()).append("', '")
							.append(tempTA.getxCoor()).append("', '")
							.append(tempTA.getyCoor()).append("', '")
							.append(tempTA.getStartDate()).append("', '")
							.append(tempTA.getEndDate()).append("', '")
							.append(tempTA.getType()).append("', '")
							.append(tempTA.getMsg())
							.append("', '0', '1', '0', '1')")));
				else
					tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
							"INSERT INTO TECHNICAL_ALARM VALUES('"))
							.append(tempTA.getAlarmID()).append("', '")
							.append(tempTA.getNodeID()).append("', '")
							.append(tempTA.getJunctionName()).append("', '")
							.append(tempTA.getxCoor()).append("', '")
							.append(tempTA.getyCoor()).append("', '")
							.append(tempTA.getStartDate()).append("', NULL, '")
							.append(tempTA.getType()).append("', '")
							.append(tempTA.getMsg())
							.append("', '0', '1', '0', '1')")));
			} else if (!tempTA.getEndDate().equals(""))
				tmpStmt = String
						.valueOf(String.valueOf((new StringBuffer(
								"UPDATE TECHNICAL_ALARM SET NODE_ID='"))
								.append(tempTA.getNodeID())
								.append("', JUNCTION_NAME='")
								.append(tempTA.getJunctionName())
								.append("', X_COOR='")
								.append(tempTA.getxCoor())
								.append("', Y_COOR='")
								.append(tempTA.getyCoor())
								.append("', START_TIME='")
								.append(tempTA.getStartDate())
								.append("', END_TIME='")
								.append(tempTA.getEndDate())
								.append("', TYPE='")
								.append(tempTA.getType())
								.append("', MSG='")
								.append(tempTA.getMsg())
								.append("', TPEG_VERSION=TPEG_VERSION+1  WHERE ALARM_ID='")
								.append(tempTA.getAlarmID()).append("'")));
			else
				tmpStmt = String
						.valueOf(String.valueOf((new StringBuffer(
								"UPDATE TECHNICAL_ALARM SET NODE_ID='"))
								.append(tempTA.getNodeID())
								.append("', JUNCTION_NAME='")
								.append(tempTA.getJunctionName())
								.append("', X_COOR='")
								.append(tempTA.getxCoor())
								.append("', Y_COOR='")
								.append(tempTA.getyCoor())
								.append("', START_TIME='")
								.append(tempTA.getStartDate())
								.append("', END_TIME=NULL, TYPE='")
								.append(tempTA.getType())
								.append("', MSG='")
								.append(tempTA.getMsg())
								.append("', TPEG_VERSION=TPEG_VERSION+1  WHERE ALARM_ID='")
								.append(tempTA.getAlarmID()).append("'")));
			queryStmt[i] = tmpStmt;
			eventLog(tmpStmt);
			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringTADate(datetime);
			DissemGUI.setStoringnTA((new Integer(alarm.size())).toString());

			// Trigger Technical Alarm Push Event to Push Service
			triggerPush("XML_TA");

			// Trigger Technical Alarm Push Event to TMC Push Service
			triggerTmcPush("TMC_TECH_ALARM");

			// Trigger Technical Alarm Push Event to TPEG Push Service
			triggerTpegPush("TPEG_TECH_ALARM");

			return true;
		} else {
			return false;
		}
	}

	private boolean storedVM(Vector vms) {
		int result[] = null;
		String queryStmt[] = new String[vms.size()];
		String processedMsg = "";
		mSqlSvc_.connect();
		for (int i = 0; i < vms.size(); i++) {
			VMSMsg tempVMS = (VMSMsg) vms.elementAt(i);
			Vector record = mSqlSvc_.retrieveVectRecord(String.valueOf(String
					.valueOf((new StringBuffer(
							"SELECT ATTR FROM VMS_MSG WHERE EQUIP_ID='"))
							.append(tempVMS.getEquipID()).append("'"))));
			String tmpStmt;

			String linkIdSqlQuery = null;
			if (tempVMS.getLinkId() == 0) {
				linkIdSqlQuery = "null";
			} else {
				linkIdSqlQuery = "'" + tempVMS.getLinkId() + "'";
			}

			if (record.size() == 0)
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"INSERT INTO VMS_MSG VALUES('"))
						.append(tempVMS.getDate()).append("', '")
						.append(tempVMS.getEquipID()).append("', '")
						.append(tempVMS.getAttribute()).append("', '")
						.append(tempVMS.getMsg()).append("', ")
						.append(linkIdSqlQuery).append(")")));
			else
				tmpStmt = String.valueOf(String.valueOf((new StringBuffer(
						"UPDATE VMS_MSG SET DATE_TIME='"))
						.append(tempVMS.getDate()).append("', ATTR='")
						.append(tempVMS.getAttribute()).append("', MSG='")
						.append(tempVMS.getMsg()).append("', LINK_ID=")
						.append(linkIdSqlQuery).append(" WHERE EQUIP_ID='")
						.append(tempVMS.getEquipID()).append("'")));
			queryStmt[i] = tmpStmt;
			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringVMDate(datetime);
			DissemGUI.setStoringnVM((new Integer(vms.size())).toString());

			// Trigger VMS Push Event to Push Service
			triggerPush("XML_VM");

			return true;
		} else {
			return false;
		}
	}

	private boolean storedPG(Vector pgs) {
		int result[] = null;
		String queryStmt[] = new String[pgs.size()];
		mSqlSvc_.connect();
		for (int i = 0; i < pgs.size(); i++) {
			PGS tempPGS = (PGS) pgs.elementAt(i);
			Vector record = mSqlSvc_
					.retrieveVectRecord("SELECT CMS_ID FROM PGS WHERE CMS_ID='"
							+ tempPGS.getCmsId() + "'");
			String tmpStmt;
			if (record.size() == 0)
				tmpStmt = new StringBuffer("INSERT INTO PGS VALUES('")
						.append(tempPGS.getCmsId()).append("', '")
						.append(tempPGS.getAreaName()).append("', '")
						.append(tempPGS.getCpName()).append("', '")
						.append(tempPGS.getCapacity()).append("', '")
						.append(tempPGS.getAvailability()).append("', '")
						.append(tempPGS.getLastUpdate()).append("', '0')")
						.toString();
			else
				tmpStmt = new StringBuffer("UPDATE PGS SET AREA_NAME='")
						.append(tempPGS.getAreaName()).append("', CP_NAME='")
						.append(tempPGS.getCpName()).append("', CAPACITY='")
						.append(tempPGS.getCapacity())
						.append("', AVAILABILITY='")
						.append(tempPGS.getAvailability())
						.append("', LAST_UPDATE='")
						.append(tempPGS.getLastUpdate()).append("', TMC_END='")
						.append(0).append("' WHERE CMS_ID='")
						.append(tempPGS.getCmsId()).append("'").toString();
			queryStmt[i] = tmpStmt;
			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringPGDate(datetime);
			DissemGUI.setStoringnPG(Integer.toString(pgs.size()));

			// Trigger PGS Push Event to Push Service
			triggerPush("XML_PG");

			// Trigger PGS Push Event to TMC Push Service
			triggerTmcPush("TMC_PGS");

			return true;
		} else {
			return false;
		}
	}

	private boolean storedTTEa(Vector eaTravelTime) {
		int result[] = null;
		String queryStmt[] = new String[eaTravelTime.size()];
		Calendar currentTime = Calendar.getInstance();
		Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
		for (int i = 0; i < eaTravelTime.size(); i++) {
			EATravelTime tempTDEa = (EATravelTime) eaTravelTime.elementAt(i);
			queryStmt[i] = new StringBuffer(
					"INSERT INTO TRAVEL_TIME_EA VALUES('").append(i)
					.append("', '").append(tempTDEa.getOrigin()).append("', '")
					.append(tempTDEa.getDestination()).append("', '")
					.append(tempTDEa.getTravelTime()).append("', '")
					.append(tempTDEa.getStartLinkId()).append("', '")
					.append(tempTDEa.getEndLinkId()).append("')").toString();
			if (i < mNoStmtPrint_)
				System.out.println(queryStmt[i]);
		}

		mSqlSvc_.connect();
		mSqlSvc_.executeUpdate("TRUNCATE TRAVEL_TIME_EA");
		result = mSqlSvc_.executeBatch(queryStmt);
		mSqlSvc_.disconnect();
		if (result != null) {
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringTTEaDate(datetime);
			DissemGUI.setStoringnTTEa((new Integer(eaTravelTime.size()))
					.toString());

			// Trigger EA Travel Time Push Event to Push Service
			triggerPush("XML_TT_EA");

			isRecievingEATravelTime = true;

			return true;
		} else {
			return false;
		}
	}

	/**
	 * Store full graphic VMS messages in database
	 * 
	 * @author WangDa
	 * @param vms
	 * @return
	 */
	private boolean storedFGVM(Vector fgvms) {

		try {
			PreparedStatement insertPsmt = mSqlSvc_
					.getConnection()
					.prepareStatement(
							"INSERT INTO FG_VMS_MSG(DATE_TIME, EQUIP_ID, SYSTEM_ID, EQUIP_TYPE, MSG, EWAY_NAME) VALUES (?,?,?,?,?,?)");
			PreparedStatement updatePsmt = mSqlSvc_
					.getConnection()
					.prepareStatement(
							"UPDATE FG_VMS_MSG SET DATE_TIME = ?, SYSTEM_ID = ?, EQUIP_TYPE = ?, MSG = ?, EWAY_NAME = ? WHERE EQUIP_ID = ?");

			for (int i = 0; i < fgvms.size(); i++) {
				FullGraphicVMSMsg tempVMS = (FullGraphicVMSMsg) fgvms
						.elementAt(i);
				Vector record = mSqlSvc_.retrieveVectRecord(String
						.valueOf(String.valueOf((new StringBuffer(
								"SELECT * FROM FG_VMS_MSG WHERE EQUIP_ID='"))
								.append(tempVMS.getEquipID()).append("'"))));
				if (record.size() == 0) {
					insertPsmt.setTimestamp(1, tempVMS.getDate());
					insertPsmt.setString(2, tempVMS.getEquipID());
					insertPsmt.setString(3, tempVMS.getSystemID());
					insertPsmt.setString(4, tempVMS.getEquipType());
					insertPsmt.setBytes(5, tempVMS.getMsg());
					insertPsmt.setString(6, tempVMS.getEwayName());
					insertPsmt.addBatch();
				} else {
					updatePsmt.setTimestamp(1, tempVMS.getDate());
					updatePsmt.setString(2, tempVMS.getSystemID());
					updatePsmt.setString(3, tempVMS.getEquipType());
					updatePsmt.setBytes(4, tempVMS.getMsg());
					updatePsmt.setString(5, tempVMS.getEwayName());
					updatePsmt.setString(6, tempVMS.getEquipID());
					updatePsmt.addBatch();
				}
			}

			insertPsmt.executeBatch();
			updatePsmt.executeBatch();

			mSqlSvc_.disconnect();

			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringVMDate(datetime);
			DissemGUI.setStoringnVM((new Integer(fgvms.size())).toString());

			// Trigger full graphic VMS Push Event to Push Service
			for (int i = 0; i < fgvms.size(); i++) {
				triggerPush("FG_VM_"
						+ ((FullGraphicVMSMsg) fgvms.elementAt(i)).getEquipID());
			}
			return true;
		} catch (Exception ex) {
			ex.printStackTrace();
			return false;
		}
	}

	private boolean storedRWRT(Vector rwrtVect_) {
		int result[] = null;
		List<String> queryStmt = new LinkedList<String>();
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				"yyyy/MM/dd HH:mm:ss");

		Iterator<RoadWorksRealTime> RWRTiter = rwrtVect_.iterator();
		while (RWRTiter.hasNext()) {
			RoadWorksRealTime tempRO = RWRTiter.next();

			List<RoadWorksRealTimeCoord> allCoords = tempRO.getCoords();
			Iterator<RoadWorksRealTimeCoord> iter = allCoords.iterator();
			// Insert Coordinates
			while (iter.hasNext()) {
				RoadWorksRealTimeCoord currCoord = iter.next();
				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder
						.append("INSERT INTO ROAD_WORK_REAL_TIME_COORD VALUES(");
				queryBuilder.append(processForMySQLQueryString(currCoord
						.getId()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(currCoord
						.getEvent_log_sheet()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(currCoord
						.getXcoord()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(currCoord
						.getYcoord()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(currCoord
						.getSeq()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(currCoord
						.getLength()));
				queryBuilder.append(")");

				queryStmt.add(queryBuilder.toString());

			}

			// Insert Road Works Real Time information
			if (tempRO.getEdt_time() != 0) {
				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder.append("INSERT INTO ROAD_WORK_REAL_TIME VALUES(");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getNum()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getTyp()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(new Timestamp(
						tempRO.getSdt_time()).toString()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(new Timestamp(
						tempRO.getEdt_time()).toString()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSrvcdept()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getRoad_name()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getDir()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getState()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSubtyp()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSubtyp_desc()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getLd1()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSprvsrname()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSprvsrno()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getWpno()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getCoord_id()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getComm()));
				queryBuilder.append(")");

				queryStmt.add(queryBuilder.toString());
			} else {
				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder.append("INSERT INTO ROAD_WORK_REAL_TIME VALUES(");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getNum()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getTyp()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(new Timestamp(
						tempRO.getSdt_time()).toString()));
				queryBuilder.append(", ");
				queryBuilder.append("NULL");
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSrvcdept()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getRoad_name()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getDir()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getState()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSubtyp()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSubtyp_desc()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getLd1()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSprvsrname()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getSprvsrno()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getWpno()));
				queryBuilder.append(", ");
				queryBuilder.append(processForMySQLQueryString(tempRO
						.getCoord_id()));
				queryBuilder.append(", ");
				queryBuilder
						.append(processForMySQLQueryString(tempRO.getComm()));
				queryBuilder.append(")");

				queryStmt.add(queryBuilder.toString());
			}
		}

		String[] queries = new String[queryStmt.size()];
		queries = queryStmt.toArray(queries);

		mSqlSvc_.connect();
		Calendar currentCal = Calendar.getInstance();
		System.out.println("Deleting ROAD_WORK_REAL_TIME existing entries...");
		mSqlSvc_.executeUpdate("DELETE FROM ROAD_WORK_REAL_TIME");
		System.out
				.println("Deleting ROAD_WORK_REAL_TIME_COORD existing entries...");
		mSqlSvc_.executeUpdate("DELETE FROM ROAD_WORK_REAL_TIME_COORD");
		System.out
				.println("Inserting new data into ROAD_WORK_REAL_TIME and ROAD_WORK_REAL_TIME_COORD...");
		result = mSqlSvc_.executeBatch(queries);
		System.out
				.println("Inserted "
						+ queries.length
						+ " entries into (ROAD_WORK_REAL_TIME + ROAD_WORK_REAL_TIME_COORD)");
		mSqlSvc_.disconnect();
		if (result != null) {
			// Trigger Real Time Road Works Push Event to Push Service
			triggerPush("XML_RT");

			Calendar currentTime = Calendar.getInstance();
			String datetime = (new Timestamp(currentTime.getTime().getTime()))
					.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setStoringRODate(datetime);
			DissemGUI.setStoringnRO((new Integer(rwrtVect_.size())).toString());

			// Trigger Road Opening Push Event to Push Service
			triggerPush("XML_RO");

			return true;
		} else {
			return false;
		}
	}

	private boolean deleteIR(Vector id) {
		mSqlSvc_.connect();
		for (int i = 0; i < id.size(); i++) {
			int mid = ((Integer) id.elementAt(i)).intValue();
			String deleteStr = "DELETE FROM INCIDENT WHERE IR_ID="
					.concat(String.valueOf(String.valueOf(mid)));
			System.out.println(deleteStr);
			mSqlSvc_.executeDelete(deleteStr);
		}

		mSqlSvc_.disconnect();
		return true;
	}

	private void triggerPush(String trafficData) {
		Thread thread = new Thread(new TriggerPush(trafficData));
		thread.setDaemon(true);
		thread.start();
	}

	private void triggerTmcPush(String tmcType) {
		Thread thread = new Thread(new TriggerTmcPush(tmcType));
		thread.setDaemon(true);
		thread.start();
	}

	private void triggerTpegPush(String tpegType) {
		Thread thread = new Thread(new TriggerTpegPush(tpegType));
		thread.setDaemon(true);
		thread.start();
	}

	private HashMap<String, Object> generateHashMapForTwitter(
			Incident incident, String oldMsg) {
		HashMap<String, Object> data = new HashMap<String, Object>();
		data.put("IR_ID", incident.getIRID());
		data.put("IR_TYPE", incident.getType());
		data.put("IR_SUB_TYPE", incident.getTypeDetail());
		data.put("START_DATE", Timestamp.valueOf(incident.getStartDate()));

		if (incident.getEndDate().length() == 0) {
			data.put("END_DATE", null);
		} else {
			data.put("END_DATE", Timestamp.valueOf(incident.getEndDate()));
		}

		data.put("NEW_MSG", incident.getMsg());
		data.put("OLD_MSG", oldMsg);

		return data;
	}

	private void triggerTwitterPush(HashMap<String, Object> data) {
		Thread thread = new Thread(new TriggerTwitterPush(data));
		thread.setDaemon(true);
		thread.start();
	}

	private String processForMySQLQueryString(String originalString) {
		if (originalString == null) {
			return "''";
		}

		return "'" + originalString.replaceAll("'", "''") + "'";
	}

}
