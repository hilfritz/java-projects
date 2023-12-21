// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   DEM_DISSImpl.java

package itransport.tim.diss;

import itransport.DisseIncidentListHolder;
import itransport.FgVmsBitmap;
import itransport.NEA24HrForeCastListHolder;
import itransport.NEA2HrNowCastListHolder;
import itransport.NEA4DaysOutlookListHolder;
import itransport.NEAAmbientPSIListHolder;
import itransport.NEAWeatherDataListHolder;
import itransport.OctetListHolder;
import itransport.PubCCTVInfoListHolder;
import itransport.StringListHolder;
import itransport.UMHSMSInDataListHolder;
import itransport.structDisseIncident;
import itransport.structGlideAlarmDissem;
import itransport.structincident;
import itransport.structroadworkreal;
import itransport.ea.EATravelTimeData;
import itransport.ea.PGSInfoData;
import itransport.sysaw.corba.DissemAlarmSeqHolder;
import itransport.sysaw.corba.DissemIRSeqHolder;
import itransport.sysaw.corba.DissemUser;
import itransport.sysaw.corba.DissemUserHolder;
import itransport.tim.diss.corba.DEM_DISSPOA;
import itransport.tim.diss.daoInternal.InternalDao;
import itransport.tim.diss.mysqlbean.FullGraphicVMSMsg;
import itransport.tim.diss.mysqlbean.Incident;
import itransport.tim.diss.mysqlbean.PGS;
import itransport.tim.diss.mysqlbean.RoadOpening;
import itransport.tim.diss.mysqlbean.RoadWorksRealTime;
import itransport.tim.diss.mysqlbean.TechnicalAlarm;
import itransport.tim.diss.mysqlbean.TrafficData;
import itransport.tim.diss.mysqlbean.VMSMsg;
import itransport.tim.diss.mysqlbean.traveltime.EATravelTime;
import itransport.tim.diss.sysaw.DissemFiles;
import itransport.tim.diss.sysaw.DissemIrTechAlarm;
import itransport.tim.diss.sysaw.DissemServices;
import itransport.tim.diss.sysaw.DissemUsers;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.StringTokenizer;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package itransport.tim.diss:
//            RedAlert, MonitorKPEThread, DissemGUI

public class DEM_DISSImpl extends DEM_DISSPOA {

	private RedAlert mRedAlert_;
	private static boolean mStoredProcF_;
	private static int mnActiveConn_;
	private Vector mICVect_;
	private Vector mICVectSync_;
	private Vector mSimulatedICVect_;
	private Vector mROVect_;
	private Vector mPRVect_;
	private Vector mTAVect_;
	private Vector mTDVect_;
	private ConcurrentHashMap mTDMap_;
	private Vector mVMVect_;
	private Vector mFGVect_; // WangDa added for full graphic version
	private Vector mRWRTVect_; // Tian He added for Real Time Road Opening
								// Information.
	private Vector mIRIDVect_;
	private Vector mPGVect_;
	private Vector mTTEaVect_;
	private Vector mDispatchICVect_;
	private MonitorKPEThread mMonitorKPEThread_;
	private String mErrorLog_;

	public DEM_DISSImpl() {
		try {
			mStoredProcF_ = false;
			mnActiveConn_ = 0;
			ResetICVect();
			ResetSimulatedICVect();
			ResetROVect();
			ResetPRVect();
			ResetTAVect();
			ResetTDVect();
			ResetVMVect();
			ResetDispatchICVect();
			ResetPGVect();
			ResetTTEaVect();
			ResetFGVMVect();
			ResetRWRTVect();
			mRedAlert_ = new RedAlert();
			mRedAlert_.updateLastCheckTime();

			Thread redAlertThread = (new Thread(mRedAlert_));
			redAlertThread.setDaemon(true);
			redAlertThread.start();

			mMonitorKPEThread_ = new MonitorKPEThread();
			mMonitorKPEThread_.start();

			if (DissemFiles.getProperties().getProperty("ERROR_LOG_DIR") != null)
				mErrorLog_ = String.valueOf(
						String.valueOf(DissemFiles.getProperties().getProperty(
								"ERROR_LOG_DIR"))).concat("/Error.log");
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public Vector getICVect() {
		return mICVect_;
	}

	public Vector getICVectSync() {
		return mICVectSync_;
	}

	public Vector getSimulatedICVect() {
		return mSimulatedICVect_;
	}

	public Vector getROVect() {
		return mROVect_;
	}

	public Vector getPRVect() {
		return mPRVect_;
	}

	public Vector getTAVect() {
		return mTAVect_;
	}

	public Vector getTDVect() {
		return mTDVect_;
	}

	public ConcurrentHashMap getTDMap() {
		return mTDMap_;
	}

	public Vector getVMVect() {
		return mVMVect_;
	}

	/**
	 * @author WangDa
	 * @return
	 */
	public Vector getFGVMVect() {
		return mFGVect_;
	}

	public Vector getRWRTVect_() {
		return mRWRTVect_;
	}

	public Vector getIRIDVect() {
		return mIRIDVect_;
	}

	public Vector getDispatchICVect() {
		return mDispatchICVect_;
	}

	public Vector getPGVect() {
		return mPGVect_;
	}

	public Vector getTTEaVect() {
		return mTTEaVect_;
	}

	public void ResetICVect() {
		mICVect_ = null;
	}

	public void ResetICVectSync() {
		mICVectSync_ = null;
	}

	public void ResetSimulatedICVect() {
		mSimulatedICVect_ = null;
	}

	public void ResetROVect() {
		mROVect_ = null;
	}

	public void ResetPRVect() {
		mPRVect_ = null;
	}

	public void ResetTAVect() {
		mTAVect_ = null;
	}

	public void ResetTDVect() {
		mTDVect_ = null;
	}

	public void ResetTDMap() {
		mTDMap_.clear();
	}

	public void ResetVMVect() {
		mVMVect_ = null;
	}

	/**
	 * @author WangDa
	 */
	public void ResetFGVMVect() {
		mFGVect_ = null;
	}

	public void ResetRWRTVect() {
		if (mRWRTVect_ != null) {
			mRWRTVect_.clear();
		}
		mRWRTVect_ = null;
	}

	public void ResetIRIDVect() {
		mIRIDVect_ = null;
	}

	public void ResetDispatchICVect() {
		mDispatchICVect_ = null;
	}

	public void ResetTTEaVect() {
		mTTEaVect_ = null;
	}

	public void ResetPGVect() {
		mPGVect_ = null;
	}

	public synchronized boolean getnActiveConn() {
		return mnActiveConn_ > 0;
	}

	public synchronized void upnActiveConn() {
		mnActiveConn_++;
	}

	public synchronized void dnnActiveConn() {
		mnActiveConn_--;
		if (mnActiveConn_ < 0)
			mnActiveConn_ = 0;
	}

	public synchronized boolean getStoredProcF() {
		return mStoredProcF_;
	}

	public synchronized void setStoredProcF() {
		mStoredProcF_ = true;
	}

	public synchronized void notStoredProcF() {
		mStoredProcF_ = false;
	}

	public boolean waitFunction(String msg) {
		if (mnActiveConn_ >= 5) {
			System.out.println("!!!!!More than 5 threads waiting. Ignore!!!!!");
			return true;
		}
		while (mStoredProcF_)
			try {
				Calendar currentTime = Calendar.getInstance();
				Timestamp tStamp = new Timestamp(currentTime.getTime()
						.getTime());
				System.out.println(String.valueOf(String
						.valueOf((new StringBuffer("!!!!!")).append(msg)
								.append(" Time: ").append(tStamp)
								.append("!!!!!"))));
				Thread.sleep(3000L);
			} catch (InterruptedException e) {
				System.out.println("InterruptedException in Wait Function");
				e.printStackTrace();
			}
		return false;
	}

	private Date convertDate(int Intdate) {
		Calendar currentTime = Calendar.getInstance();
		int year = Intdate / 10000;
		int mnth = (Intdate - year * 10000) / 100;
		int date = Intdate - year * 10000 - mnth * 100;
		currentTime.clear();
		currentTime.set(1, year);
		currentTime.set(2, mnth - 1);
		currentTime.set(5, date);
		Date tmp = new Date(currentTime.getTime().getTime());
		return tmp;
	}

	private String ProcessMsg(String msg) {
		String tmp = "";
		if (msg == null || msg.equals(""))
			return new String("");
		for (StringTokenizer stoken = new StringTokenizer(msg, "'"); stoken
				.hasMoreTokens();)
			tmp = String.valueOf(tmp)
					+ String.valueOf(String.valueOf(
							String.valueOf(stoken.nextToken())).concat("`"));

		msg = tmp.substring(0, tmp.length() - 1);
		tmp = "";
		for (StringTokenizer stoken = new StringTokenizer(msg, "&"); stoken
				.hasMoreTokens();)
			tmp = String.valueOf(tmp)
					+ String.valueOf(String.valueOf(
							String.valueOf(stoken.nextToken())).concat(" and "));

		tmp = tmp.substring(0, tmp.length() - 5);
		return tmp.trim();
	}

	private String PrepareSQLString(String msg) {
		// remove all tailing backslash
		while (msg.endsWith("\\")) {
			msg = msg.substring(0, msg.length() - 1);
		}

		return msg.replaceAll("\n", " ").replaceAll("\r", " ")
				.replace("'", "\\'");
	}

	private String ProcessFaxComments(String msg) {
		String tmp = "";
		if (msg == null || msg.equals(""))
			return new String("");
		for (int i = 0; i < msg.length(); i++) {
			char tmpchar = msg.charAt(i);
			switch (tmpchar) {
			case 62: // '>'
				tmp = String.valueOf(String.valueOf(tmp)).concat("&gt;");
				break;

			case 60: // '<'
				tmp = String.valueOf(String.valueOf(tmp)).concat("&lt;");
				break;

			case 39: // '\''
				tmp = String.valueOf(String.valueOf(tmp)).concat("&apos;");
				break;

			case 34: // '"'
				tmp = String.valueOf(String.valueOf(tmp)).concat("&quot;");
				break;

			case 38: // '&'
				tmp = String.valueOf(String.valueOf(tmp)).concat("&amp;");
				break;

			default:
				tmp = String.valueOf(tmp)
						+ String.valueOf(msg.substring(i, i + 1));
				break;
			}
		}

		return PrepareSQLString(tmp).trim();
	}

	// This method will try to convert Link ID in text form to int, if cannot
	// convert, return 0
	private int convertLinkIdToInt(String linkID) {
		int convertedLinkId = 0;

		// If the text is not empty
		if (linkID != null && linkID.length() > 0) {
			convertedLinkId = Integer.parseInt(linkID);
		}

		return convertedLinkId;
	}

	// Attempt to extract cms id from text
	// Example: CMS_001 -> 1
	private int extractCmsId(String cmsIdText) {
		int extractCmsId = 0;
		try {
			extractCmsId = Integer.parseInt(cmsIdText.split("_")[1]);
		} catch (Exception ex) {
			System.out.println("Error in trying to extract CMS_ID: "
					+ cmsIdText);
			ex.printStackTrace();
		}

		return extractCmsId;
	}

	public void DD_CurrentTrafficInfo(int link_id[], int speed[], int volume[],
			int linkType[]) {
		try {

			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Traffic Data information ("))
					.append(link_id.length).append(") from DEM. Time: ")
					.append(tStamp).append("*****"))));
			mRedAlert_.updateLastCheckTime();
			if (waitFunction("Wait for processing received Traffic Data"))
				return;
			upnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			// if (mTDVect_ == null)
			// mTDVect_ = new Vector();
			if (mTDMap_ == null) {
				mTDMap_ = new ConcurrentHashMap();
			}

			for (int i = 0; i < link_id.length; i++) {
				TrafficData tempTD = new TrafficData(tStamp, link_id[i],
						speed[i], volume[i], linkType[i]);
				mTDMap_.put(link_id[i], tempTD);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingTDDate(datetime);
			DissemGUI.setIncomingnTD((new Integer(link_id.length)).toString());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Traffic Data from DEM completed. Time: "))
					.append(tStamp).append("*************")
					.append(mTDMap_.size()))));

		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-CurrentTrafficInfo")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-CurrentTrafficInfo: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-CurrentTrafficInfo: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_IncidentList(structDisseIncident ir_list[], String msg[]) {
		try {
			String processedMsg = "";
			String processedComments = "";
			String processedFaxComments = "";
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Incident Information ("))
					.append(ir_list.length).append(") from DEM. Time: ")
					.append(tStamp).append("***********"))));
			if (waitFunction("Wait for processing received Incident Data"))
				return;
			upnActiveConn();
			if (mICVect_ == null)
				mICVect_ = new Vector();
			for (int i = 0; i < ir_list.length; i++) {
				if (ir_list[i].sdt_date == (long) 0)
					continue;
				Incident tempIC;
				for (int j = 0; j < mICVect_.size(); j++) {
					tempIC = (Incident) mICVect_.elementAt(j);
					if (tempIC.getIRID() == ir_list[i].id) {
						System.out.println("Remove duplicate IR ID: "
								.concat(String.valueOf(String
										.valueOf(ir_list[i].id))));
						mICVect_.removeElementAt(j);
					}
				}

				processedMsg = ProcessMsg(msg[i]);
				processedComments = PrepareSQLString(ir_list[i].comments);
				processedFaxComments = ProcessFaxComments(ir_list[i].fax_comments);

				// System.out.println("processedComments: " +
				// processedComments);
				// System.out.println("processedFaxComments: " +
				// processedFaxComments);
				int zoneID = ir_list[i].zone_id;
				int type = ir_list[i].type;
				int dir = ir_list[i].dir;
				tempIC = new Incident(ir_list[i].id, zoneID, type,
						new Timestamp(ir_list[i].sdt_date), new Timestamp(
								ir_list[i].edt_date),
						ProcessMsg(ir_list[i].road_name), dir,
						ir_list[i].up_point, ir_list[i].dn_point,
						ir_list[i].up_link_id, ir_list[i].dn_link_id,
						ir_list[i].start_x_coor, ir_list[i].start_y_coor,
						ir_list[i].end_x_coor, ir_list[i].end_y_coor,
						ir_list[i].up_node_id, ir_list[i].dn_node_id,
						ProcessMsg(ir_list[i].up_node_desc),
						ProcessMsg(ir_list[i].dn_node_desc),
						ir_list[i].dist_to_upnode, ir_list[i].loc_type,
						ir_list[i].loc_code, ir_list[i].loc_detail,
						ir_list[i].lane_blockage, ir_list[i].source,
						ir_list[i].congt_status, new Timestamp(
								ir_list[i].congt_sdt_date), new Timestamp(
								ir_list[i].congt_edt_date),
						ir_list[i].q_end_point, ir_list[i].q_end_x_coor,
						ir_list[i].q_end_y_coor, new Timestamp(
								ir_list[i].time_of_removal),
						ir_list[i].type_detail, ir_list[i].fatal_no,
						ir_list[i].serious_no, ir_list[i].slight_no,
						processedMsg, processedComments, ir_list[i].veri_state,
						new Timestamp(ir_list[i].dispatch_vrs), new Timestamp(
								ir_list[i].dispatch_ltm), ir_list[i].nb_of_veh,
						ir_list[i].display_link_id, ir_list[i].cause,
						ir_list[i].important, ir_list[i].other_source,
						ir_list[i].cam_id, ir_list[i].dist_to_link_upnode,
						ir_list[i].up_site_id, ir_list[i].dn_site_id,
						ir_list[i].max_q_length, ir_list[i].tunnel_x,
						ir_list[i].tunnel_y, processedFaxComments);
				mICVect_.addElement(tempIC);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingICDate(datetime);
			DissemGUI.setIncomingnIC((new Integer(ir_list.length)).toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Incident Information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));

		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-IncidentList")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-IncidentList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-IncidentList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_DispatchIncident(structDisseIncident ir, String msg) {
		try {

			String processedMsg = "";
			String processedFaxComments = "";
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Dispatch Incident Information from DEM. Time: "))
									.append(tStamp).append("***********"))));
			if (waitFunction("Wait for processing received Incident Data"))
				return;
			upnActiveConn();
			if (mDispatchICVect_ == null)
				mDispatchICVect_ = new Vector();
			if (ir.sdt_date == (long) 0) {
				return;
			} else {
				Incident tempDispatchIC;
				for (int j = 0; j < mDispatchICVect_.size(); j++) {
					tempDispatchIC = (Incident) mDispatchICVect_.elementAt(j);
					if (tempDispatchIC.getIRID() == ir.id) {
						System.out.println("Remove duplicate dispatch IR ID: "
								.concat(String.valueOf(String.valueOf(ir.id))));
						mDispatchICVect_.removeElementAt(j);
					}
				}

				processedMsg = ProcessMsg(msg);
				processedFaxComments = ProcessFaxComments(ir.comments);
				int zoneID = ir.zone_id;
				int type = ir.type;
				int dir = ir.dir;
				Incident tempIC = new Incident(ir.id, zoneID, type,
						new Timestamp(ir.sdt_date), new Timestamp(ir.edt_date),
						ProcessMsg(ir.road_name), dir, ir.up_point,
						ir.dn_point, ir.up_link_id, ir.dn_link_id,
						ir.start_x_coor, ir.start_y_coor, ir.end_x_coor,
						ir.end_y_coor, ir.up_node_id, ir.dn_node_id,
						ProcessMsg(ir.up_node_desc),
						ProcessMsg(ir.dn_node_desc), ir.dist_to_upnode,
						ir.loc_type, ir.loc_code, ir.loc_detail,
						ir.lane_blockage, ir.source, ir.congt_status,
						new Timestamp(ir.congt_sdt_date), new Timestamp(
								ir.congt_edt_date), ir.q_end_point,
						ir.q_end_x_coor, ir.q_end_y_coor, new Timestamp(
								ir.time_of_removal), ir.type_detail,
						ir.fatal_no, ir.serious_no, ir.slight_no, processedMsg,
						processedFaxComments, ir.veri_state, new Timestamp(
								ir.dispatch_vrs),
						new Timestamp(ir.dispatch_ltm), ir.nb_of_veh,
						ir.display_link_id, ir.cause, ir.important,
						ir.other_source, ir.cam_id, ir.dist_to_link_upnode,
						ir.up_site_id, ir.dn_site_id, ir.max_q_length,
						ir.tunnel_x, ir.tunnel_y, ir.fax_comments);
				mDispatchICVect_.addElement(tempIC);
				dnnActiveConn();
				System.out
						.println(String.valueOf(String
								.valueOf((new StringBuffer(
										"*****Receiving Dispatch Incident Information from DEM completed. Time: "))
										.append(tStamp).append("*****"))));
				return;
			}

		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-DispatchIncident")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-DispatchIncident: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-DispatchIncident: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_Delete_IR(int ir_id) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String
					.valueOf((new StringBuffer("*****Receiving Delete IR "))
							.append(ir_id).append(" from DEM. Time: ")
							.append(tStamp).append("*****"))));
			if (waitFunction("Wait for processing received Delete IR Data"))
				return;
			upnActiveConn();
			if (mIRIDVect_ == null)
				mIRIDVect_ = new Vector();
			mIRIDVect_.addElement(new Integer(ir_id));
			dnnActiveConn();
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Delete IR ")).append(ir_id)
					.append(" from DEM completed. Time: ").append(tStamp)
					.append("***********"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-Delete_IR")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-Delete_IR: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-Delete_IR: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_RIMSRoadOpeningList(structincident si[], String msg[]) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Road opening information ("))
					.append(si.length).append(")from DEM. Time: ")
					.append(tStamp).append("**********"))));
			if (waitFunction("Wait for processing received Road Opening Data"))
				return;
			upnActiveConn();
			if (mROVect_ == null)
				mROVect_ = new Vector();
			for (int i = 0; i < si.length; i++) {
				RoadOpening tempRO = new RoadOpening(si[i].num, si[i].typ,
						convertDate(si[i].sdt_date),
						convertDate(si[i].edt_date), ProcessMsg(si[i].ori),
						ProcessMsg(si[i].road_name), si[i].ld1,
						ProcessMsg(si[i].others), ProcessMsg(msg[i]), null);
				mROVect_.addElement(tempRO);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingRODate(datetime);
			DissemGUI.setIncomingnRO((new Integer(si.length)).toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Road opening information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-RIMSRoadOpeningList")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-RIMSRoadOpeningList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-RIMSRoadOpeningList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_RIMSRoadOpeningPlannedList(structincident si[], String msg[]) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Planned Road opening information ("))
					.append(si.length).append(")from DEM. Time: ")
					.append(tStamp).append("**********"))));
			if (waitFunction("Wait for processing received Planned Road Opening Data"))
				return;
			upnActiveConn();
			if (mPRVect_ == null)
				mPRVect_ = new Vector();
			for (int i = 0; i < si.length; i++) {
				RoadOpening tempPR = new RoadOpening(si[i].num, si[i].typ,
						convertDate(si[i].sdt_date),
						convertDate(si[i].edt_date), ProcessMsg(si[i].ori),
						ProcessMsg(si[i].road_name), si[i].ld1,
						ProcessMsg(si[i].others), ProcessMsg(msg[i]), null);
				mPRVect_.addElement(tempPR);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingPRDate(datetime);
			DissemGUI.setIncomingnPR((new Integer(si.length)).toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Planned Road opening information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-RIMSRoadOpeningPlannedList"))
						.append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-RIMSRoadOpeningPlannedList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-RIMSRoadOpeningPlannedList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_GlideAlarmList(structGlideAlarmDissem alarm_list[],
			String msg[]) {
		try {
			String processedMsg = "";
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Technical Alarm information ("))
					.append(alarm_list.length).append(") from DEM. Time: ")
					.append(tStamp).append("*************"))));
			if (waitFunction("Wait for processing received Technical Alarm Data"))
				return;
			upnActiveConn();
			if (mTAVect_ == null)
				mTAVect_ = new Vector();
			for (int i = 0; i < alarm_list.length; i++) {
				if (alarm_list[i].start_date == (long) 0)
					continue;
				TechnicalAlarm tempTA;
				for (int j = 0; j < mTAVect_.size(); j++) {
					tempTA = (TechnicalAlarm) mTAVect_.elementAt(j);
					if (tempTA.getAlarmID().equals(alarm_list[i].alarm_id)) {
						System.out.println("Remove duplicate Alarm ID: "
								.concat(String.valueOf(String
										.valueOf(alarm_list[i].alarm_id))));
						mTAVect_.removeElementAt(j);
					}
				}

				processedMsg = ProcessMsg(msg[i]);
				tempTA = new TechnicalAlarm(alarm_list[i].alarm_id,
						alarm_list[i].node_id, new Timestamp(
								alarm_list[i].start_date), new Timestamp(
								alarm_list[i].end_date), alarm_list[i].status,
						processedMsg, alarm_list[i].x_coor,
						alarm_list[i].y_coor,
						ProcessMsg(alarm_list[i].road_name));
				mTAVect_.addElement(tempTA);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingTADate(datetime);
			DissemGUI.setIncomingnTA((new Integer(alarm_list.length))
					.toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Technical Alarm information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-GlideAlarmList")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-GlideAlarmList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-GlideAlarmList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_VMS_MSG(long time[], String eqt_id[], String attr[],
			String msg[], String[] linkId) {
		try {
			String processedMsg = "";
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving VMS message information ("))
					.append(eqt_id.length).append(") from DEM. Time: ")
					.append(tStamp).append("*****"))));
			if (waitFunction("Wait for processing received VMS Data"))
				return;
			upnActiveConn();
			if (mVMVect_ == null)
				mVMVect_ = new Vector();
			for (int i = 0; i < eqt_id.length; i++) {
				if (time[i] == (long) 0)
					continue;
				VMSMsg tempVM;
				for (int j = 0; j < mVMVect_.size(); j++) {
					tempVM = (VMSMsg) mVMVect_.elementAt(j);
					if (tempVM.getEquipID().equals(eqt_id[i])) {
						System.out.println("Remove duplicate Equipment ID: "
								.concat(String.valueOf(String
										.valueOf(eqt_id[i]))));
						mVMVect_.removeElementAt(j);
					}
				}

				tStamp = new Timestamp(time[i]);
				processedMsg = ProcessMsg(msg[i]);
				tempVM = new VMSMsg(tStamp, eqt_id[i], attr[i], processedMsg,
						convertLinkIdToInt(linkId[i]));
				mVMVect_.addElement(tempVM);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingVMDate(datetime);
			DissemGUI.setIncomingnVM((new Integer(eqt_id.length)).toString());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving VMS message from DEM completed. Time: "))
					.append(tStamp).append("***********"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-VMS_MSG")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-VMS_MSG: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-VMS_MSG: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_System_Status(String system_id, boolean status) {
		System.out.println(String.valueOf(String.valueOf((new StringBuffer(
				"******* DD_System_Status, System:")).append(system_id)
				.append(", status:").append(status))));
		if (system_id.equalsIgnoreCase("KPE/MCE")
				|| system_id.equalsIgnoreCase("KPEI/MCEI"))
			if (status)
				mMonitorKPEThread_.KPEUp();
			else
				mMonitorKPEThread_.KPEDown();
	}

	public void DD_Ping() {
	}

	public void DD_PGS_Info(PGSInfoData[] list) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving PGS information (")).append(list.length)
					.append(") from DEM. Time: ").append(tStamp)
					.append("*****"))));
			if (waitFunction("Wait for processing received PGS Data"))
				return;
			upnActiveConn();
			if (mPGVect_ == null)
				mPGVect_ = new Vector();

			for (int i = 0; i < list.length; i++) {
				PGS tempPG;
				for (int j = 0; j < mPGVect_.size(); j++) {
					tempPG = (PGS) mPGVect_.elementAt(j);
					if (tempPG.getCmsId() == extractCmsId(list[i].cmsID)) {
						System.out.println("Remove duplicate PGS CMS ID: "
								+ extractCmsId(list[i].cmsID));
						mPGVect_.removeElementAt(j);
					}
				}

				tempPG = new PGS(extractCmsId(list[i].cmsID), list[i].area,
						list[i].locationDesc, list[i].capacity,
						list[i].avaiLots, new Timestamp(list[i].detTime));
				mPGVect_.addElement(tempPG);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingPGDate(datetime);
			DissemGUI.setIncomingnPG(Integer.toString(list.length));
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving PGS information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-PGS_Info")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-PGS_Info: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-PGS_Info: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_EA_Travel_Time(EATravelTimeData[] list) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving EA Travel Time information ("))
					.append(list.length).append(") from DEM. Time: ")
					.append(tStamp).append("*****"))));
			mRedAlert_.updateLastCheckTime();
			if (waitFunction("Wait for processing received EA Travel Time"))
				return;
			upnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			if (mTTEaVect_ == null)
				mTTEaVect_ = new Vector();
			for (int i = 0; i < list.length; i++) {
				EATravelTime tempTT = new EATravelTime(
						ProcessMsg(list[i].origin),
						ProcessMsg(list[i].destination), list[i].travelTime,
						list[i].originLinkId, list[i].destLinkId);
				mTTEaVect_.addElement(tempTT);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingTTEaDate(datetime);
			DissemGUI.setIncomingnTTEa((new Integer(list.length)).toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving EA Travel Time from DEM completed. Time: "))
									.append(tStamp).append("*************"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-EA_Travel_Time")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-EA_Travel_Time: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-EA_Travel_Time: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public void DD_SimIncidentList(structDisseIncident[] ir_list, String[] msg) {
		try {
			String processedMsg = "";
			String processedFaxComments = "";
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTimeInMillis());
			System.out.println(new StringBuffer(
					"*****Receiving Simulated Incident Information (")
					.append(ir_list.length).append(") from DEM. Time: ")
					.append(tStamp).append("***********").toString());
			if (waitFunction("Wait for processing received Simulated Incident Data"))
				return;
			upnActiveConn();
			if (mSimulatedICVect_ == null)
				mSimulatedICVect_ = new Vector();
			for (int i = 0; i < ir_list.length; i++) {
				if (ir_list[i].sdt_date == (long) 0)
					continue;
				Incident tempSimulatedIC;
				for (int j = 0; j < mSimulatedICVect_.size(); j++) {
					tempSimulatedIC = (Incident) mSimulatedICVect_.elementAt(j);
					if (tempSimulatedIC.getIRID() == ir_list[i].id) {
						System.out.println("Remove duplicate Simulated IR ID: "
								+ ir_list[i].id);
						mSimulatedICVect_.removeElementAt(j);
					}
				}

				processedMsg = ProcessMsg(msg[i]);
				processedFaxComments = ProcessFaxComments(ir_list[i].comments);
				int zoneID = ir_list[i].zone_id;
				int type = ir_list[i].type;
				int dir = ir_list[i].dir;
				tempSimulatedIC = new Incident(ir_list[i].id, zoneID, type,
						new Timestamp(ir_list[i].sdt_date), new Timestamp(
								ir_list[i].edt_date),
						ProcessMsg(ir_list[i].road_name), dir,
						ir_list[i].up_point, ir_list[i].dn_point,
						ir_list[i].up_link_id, ir_list[i].dn_link_id,
						ir_list[i].start_x_coor, ir_list[i].start_y_coor,
						ir_list[i].end_x_coor, ir_list[i].end_y_coor,
						ir_list[i].up_node_id, ir_list[i].dn_node_id,
						ProcessMsg(ir_list[i].up_node_desc),
						ProcessMsg(ir_list[i].dn_node_desc),
						ir_list[i].dist_to_upnode, ir_list[i].loc_type,
						ir_list[i].loc_code, ir_list[i].loc_detail,
						ir_list[i].lane_blockage, ir_list[i].source,
						ir_list[i].congt_status, new Timestamp(
								ir_list[i].congt_sdt_date), new Timestamp(
								ir_list[i].congt_edt_date),
						ir_list[i].q_end_point, ir_list[i].q_end_x_coor,
						ir_list[i].q_end_y_coor, new Timestamp(
								ir_list[i].time_of_removal),
						ir_list[i].type_detail, ir_list[i].fatal_no,
						ir_list[i].serious_no, ir_list[i].slight_no,
						processedMsg, processedFaxComments,
						ir_list[i].veri_state, new Timestamp(
								ir_list[i].dispatch_vrs), new Timestamp(
								ir_list[i].dispatch_ltm), ir_list[i].nb_of_veh,
						ir_list[i].display_link_id, ir_list[i].cause,
						ir_list[i].important, ir_list[i].other_source,
						ir_list[i].cam_id, ir_list[i].dist_to_link_upnode,
						ir_list[i].up_site_id, ir_list[i].dn_site_id,
						ir_list[i].max_q_length, ir_list[i].tunnel_x,
						ir_list[i].tunnel_y, ir_list[i].fax_comments);
				mSimulatedICVect_.addElement(tempSimulatedIC);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTimeInMillis());
			System.out
					.println(new StringBuffer(
							"*****Receiving Simulated Incident Information from DEM completed. Time: ")
							.append(tStamp).append("*****").toString());
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-SimIncidentList")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-SimIncidentList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-SimIncidentList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	public boolean DD_ChangeDissemIRStatus(int irID, boolean newStatus) {
		return DissemIrTechAlarm.updateDissemIRStatus(irID, newStatus);
	}

	public boolean DD_GetAllDissemIRs(DissemIRSeqHolder dissemIRList) {
		return DissemIrTechAlarm.getAllDissemIR(dissemIRList);
	}

	public boolean DD_ChangeDissemTechAlarmsStatus(String alrmID,
			boolean newStatus) {
		return DissemIrTechAlarm.updateDissemTechAlarmStatus(alrmID, newStatus);
	}

	public boolean DD_GetAllDissemAlarm(DissemAlarmSeqHolder dissemAlarmList) {
		return DissemIrTechAlarm.getAllDissemAlarm(dissemAlarmList);
	}

	public boolean DD_Get_PptyFile(String fileName, OctetListHolder pptyFile) {
		try {
			pptyFile.value = DissemFiles.getPropertiesFile(fileName);
			return true;
		} catch (Exception e) {
			System.out.println("Error in DD_Get_PptyFile");
			e.printStackTrace();
			return false;
		}
	}

	public boolean DD_Reload_Property_File(String fileName, byte[] pptyFile) {
		try {
			DissemFiles.saveFileToDisc(DissemFiles.getPropertiesFileLocation(),
					pptyFile);
			DissemFiles.reloadProperties();
			return true;
		} catch (Exception e) {
			System.out.println("Error in DD_Reload_Property_File");
			e.printStackTrace();
			return false;
		}
	}

	public boolean DD_AppUpgrade(String destination, byte[] appFile) {
		try {
			DissemFiles.saveFileToDisc(destination, appFile);
			return true;
		} catch (Exception e) {
			System.out.println("Error in DD_AppUpgrade");
			e.printStackTrace();
			return false;
		}
	}

	public boolean DD_GetDissemPullUserConfigs(StringListHolder dataType,
			StringListHolder cameraIds, StringListHolder staticFiles) {
		ArrayList<String> dataTypeList = new ArrayList<String>();
		ArrayList<String> cameraIdList = new ArrayList<String>();
		ArrayList<String> staticFileList = new ArrayList<String>();

		boolean result = DissemServices.retrievePullServicesConfiguration(
				dataTypeList, cameraIdList, staticFileList);

		dataType.value = dataTypeList.toArray(new String[0]);
		cameraIds.value = cameraIdList.toArray(new String[0]);
		staticFiles.value = staticFileList.toArray(new String[0]);

		return result;
	}

	public boolean DD_GetDissemPushUserConfigs(StringListHolder dataType,
			StringListHolder cameraIds, StringListHolder staticFiles) {
		ArrayList<String> dataTypeList = new ArrayList<String>();
		ArrayList<String> cameraIdList = new ArrayList<String>();
		ArrayList<String> staticFileList = new ArrayList<String>();

		boolean result = DissemServices.retrievePushServicesConfiguration(
				dataTypeList, cameraIdList, staticFileList);

		dataType.value = dataTypeList.toArray(new String[0]);
		cameraIds.value = cameraIdList.toArray(new String[0]);
		staticFiles.value = staticFileList.toArray(new String[0]);

		return result;
	}

	public boolean DD_GetDissemTmcUserConfigs(StringListHolder dataType) {
		ArrayList<String> dataTypeList = new ArrayList<String>();

		boolean result = DissemServices
				.retrieveTmcServicesConfiguration(dataTypeList);

		dataType.value = dataTypeList.toArray(new String[0]);

		return result;
	}

	public boolean DD_GetDissemTpegUserConfigs(StringListHolder dataType) {
		ArrayList<String> dataTypeList = new ArrayList<String>();

		boolean result = DissemServices
				.retrieveTpegServicesConfiguration(dataTypeList);

		dataType.value = dataTypeList.toArray(new String[0]);

		return result;
	}

	public int DD_CreateDissemUser(String service, DissemUser newUser) {
		return DissemUsers.createDissemUser(service, newUser);
	}

	public int DD_UpdateDissemUser(String service, DissemUser updatedUser) {
		return DissemUsers.updateDissemUser(service, updatedUser);
	}

	public int DD_GetDissemUserAccountInfo(String userName, String service,
			DissemUserHolder user) {
		return DissemUsers.loadDissemUser(userName, service, user);
	}

	/**
	 * Store incoming full graphic VMS messages into local buffer Remove
	 * duplicate entries by checking equipment ID
	 * 
	 * @author WangDa
	 */
	public void DD_FG_VMS_BITMAP(FgVmsBitmap[] images) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Full Graphic VMS message information ("))
					.append(images.length).append(") from DEM. Time: ")
					.append(tStamp).append("*****"))));
			if (waitFunction("Wait for processing received Full Grahpic VMS Data"))
				return;
			upnActiveConn();
			if (mFGVect_ == null)
				mFGVect_ = new Vector();

			for (int i = 0; i < images.length; i++) {
				if (images[i].dateTime == (long) 0)
					continue;
				FullGraphicVMSMsg tempVM;
				for (int j = 0; j < mFGVect_.size(); j++) {
					tempVM = (FullGraphicVMSMsg) mFGVect_.elementAt(j);
					if (tempVM.getEquipID().equals(images[i].equipId)) {
						System.out.println("Remove duplicate Equipment ID: "
								.concat(String.valueOf(String
										.valueOf(images[i].equipId))));
						mFGVect_.removeElementAt(j);
					}
				}

				tStamp = new Timestamp(images[i].dateTime);
				tempVM = new FullGraphicVMSMsg(tStamp, images[i].equipId,
						images[i].systemId, getFGVMSEquipmentType(
								images[i].systemId, images[i].equipId),
						images[i].roadName, images[i].image);
				mFGVect_.addElement(tempVM);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingVMDate(datetime);
			DissemGUI.setIncomingnVM((new Integer(images.length)).toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Full Grahpic VMS message from DEM completed. Time: "))
									.append(tStamp).append("***********"))));
		} catch (Exception e) {
			try {
				e.printStackTrace();
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-FG_VMS_BITMAP")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-FG_VMS_BITMAP: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-FG_VMS_BITMAP: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	/**
	 * Get VMS equipment type based on system ID and equipment ID
	 * 
	 * @author WangDa
	 * @param systemId
	 * @param equipId
	 * @return
	 */
	private String getFGVMSEquipmentType(String systemId, String equipId) {
		int startingIndex = 0;
		if (systemId.equals("EMAS")) {
			startingIndex = 2;
		}
		return equipId.substring(startingIndex, equipId.indexOf("_"));
	}

	@Override
	public void DD_RoadWorkRealTimeList(structroadworkreal[] si, String[] msg) {
		try {
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Real Time Road Works information ("))
					.append(si.length).append(")from DEM. Time: ")
					.append(tStamp).append("**********"))));
			if (waitFunction("Wait for processing received Real Time Road Works Data"))
				return;
			upnActiveConn();
			if (mRWRTVect_ == null) {
				// create new Vector if no object
				mRWRTVect_ = new Vector();
			}
			// Everytime received a new call, it should not mixed with old data
			// from previous cycle.
			mRWRTVect_.clear();

			for (int i = 0; i < si.length; i++) {
				RoadWorksRealTime realTimeRoadWorkRecord = new RoadWorksRealTime(
						si[i]);
				mRWRTVect_.addElement(realTimeRoadWorkRecord);
			}

			dnnActiveConn();

			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Real Time Road Works information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));
		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-RoadWorkRealTimeList")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-RoadWorkRealTimeList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-RoadWorkRealTimeList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

	@Override
	public boolean DD_DeleteNEAAmbientPSI(long maxDate) {
		return InternalDao.deleteNEAMqDataFromDB(InternalDao.AMBIENT_PSI,
				new Date(maxDate));
	}

	@Override
	public boolean DD_DeleteNEAWeatherData(long maxDate) {
		return InternalDao.deleteNEAMqDataFromDB(InternalDao.WEATHER_DATA,
				new Date(maxDate));
	}

	@Override
	public boolean DD_GetNEAAmbientPSI(NEAAmbientPSIListHolder records,
			long maxDate) {
		return InternalDao.loadNEAMqDataFromDB(InternalDao.AMBIENT_PSI,
				new Date(maxDate), records, null);
	}

	@Override
	public boolean DD_GetNEAWeatherData(NEAWeatherDataListHolder records,
			long maxDate) {
		return InternalDao.loadNEAMqDataFromDB(InternalDao.WEATHER_DATA,
				new Date(maxDate), null, records);
	}

	@Override
	public boolean DD_DeleteNEA4DaysOutlook(long maxDate) {
		return InternalDao.deleteNEA4DaysOutlookFromDB(new Date(maxDate));
	}

	@Override
	public boolean DD_DeleteNEA24HrForeCast(long maxDate) {
		return InternalDao.deleteNEA24HrForeCastFromDB(new Date(maxDate));
	}

	@Override
	public boolean DD_DeleteNEA2HrNowCast(long maxDate) {
		return InternalDao.deleteNEA2HrNowCastFromDB(new Date(maxDate));
	}

	@Override
	public boolean DD_GetNEA4DaysOutlook(NEA4DaysOutlookListHolder records,
			long maxDate) {
		return InternalDao.loadNEA4DaysOutlook(new Date(maxDate), records);
	}

	@Override
	public boolean DD_GetNEA24HrForeCast(NEA24HrForeCastListHolder records,
			long maxDate) {
		return InternalDao.loadNEA24HrForeCast(new Date(maxDate), records);
	}

	@Override
	public boolean DD_GetNEA2HrNowCast(NEA2HrNowCastListHolder records,
			long maxDate) {
		return InternalDao.loadNEA2HrNowCast(new Date(maxDate), records);
	}

	@Override
	public boolean DD_GetPubCCTVInfo(PubCCTVInfoListHolder records) {
		return InternalDao.loadPubCCTVInformation(records);
	}

	@Override
	public boolean DD_DeleteUMHInSMSData(long maxDate) {
		return InternalDao.deleteUMHInSMSData(new Date(maxDate));
	}

	@Override
	public boolean DD_GetUMHInSMSData(UMHSMSInDataListHolder records,
			long maxDate) {
		return InternalDao.loadUMHInSMSFromDB(new Date(maxDate), records);
	}

	@Override
	public boolean DD_GetDissemFullIRList(StringListHolder IRIDList) {
		// TODO Auto-generated method stub
		boolean result = false;
		ArrayList<String> irIDList = new ArrayList<String>();
		try {
			irIDList.addAll(InternalDao.loadIncidentUnclose());
			IRIDList.value = irIDList.toArray(new String[0]);
			result = true;
		} catch (Exception ex) {
			System.out.println("Error in retrievePullServicesConfiguration");
			ex.printStackTrace();

			result = false;
			irIDList.clear();
		}
		return result;
	}

	@Override
	public void DD_IncidentList_Sync(structDisseIncident[] ir_list) {
		// TODO Auto-generated method stub
		try {
			String processedComments = "";
			String processedFaxComments = "";
			Calendar currentTime = Calendar.getInstance();
			Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"*****Receiving Incident Information ("))
					.append(ir_list.length).append(") from DEM. Time: ")
					.append(tStamp).append("***********"))));
			if (waitFunction("Wait for processing received Incident Data"))
				return;
			upnActiveConn();
			if (mICVectSync_ == null)
				mICVectSync_ = new Vector();
			for (int i = 0; i < ir_list.length; i++) {
				if (ir_list[i].sdt_date == (long) 0)
					continue;
				Incident tempIC;
				for (int j = 0; j < mICVectSync_.size(); j++) {
					tempIC = (Incident) mICVectSync_.elementAt(j);
					if (tempIC.getIRID() == ir_list[i].id) {
						System.out.println("Remove duplicate IR ID: "
								.concat(String.valueOf(String
										.valueOf(ir_list[i].id))));
						mICVectSync_.removeElementAt(j);
					}
				}

				processedComments = PrepareSQLString(ir_list[i].comments);
				processedFaxComments = ProcessFaxComments(ir_list[i].fax_comments);

				// System.out.println("processedComments: " +
				// processedComments);
				// System.out.println("processedFaxComments: " +
				// processedFaxComments);
				int zoneID = ir_list[i].zone_id;
				int type = ir_list[i].type;
				int dir = ir_list[i].dir;
				tempIC = new Incident(ir_list[i].id, zoneID, type,
						new Timestamp(ir_list[i].sdt_date), new Timestamp(
								ir_list[i].edt_date),
						ProcessMsg(ir_list[i].road_name), dir,
						ir_list[i].up_point, ir_list[i].dn_point,
						ir_list[i].up_link_id, ir_list[i].dn_link_id,
						ir_list[i].start_x_coor, ir_list[i].start_y_coor,
						ir_list[i].end_x_coor, ir_list[i].end_y_coor,
						ir_list[i].up_node_id, ir_list[i].dn_node_id,
						ProcessMsg(ir_list[i].up_node_desc),
						ProcessMsg(ir_list[i].dn_node_desc),
						ir_list[i].dist_to_upnode, ir_list[i].loc_type,
						ir_list[i].loc_code, ir_list[i].loc_detail,
						ir_list[i].lane_blockage, ir_list[i].source,
						ir_list[i].congt_status, new Timestamp(
								ir_list[i].congt_sdt_date), new Timestamp(
								ir_list[i].congt_edt_date),
						ir_list[i].q_end_point, ir_list[i].q_end_x_coor,
						ir_list[i].q_end_y_coor, new Timestamp(
								ir_list[i].time_of_removal),
						ir_list[i].type_detail, ir_list[i].fatal_no,
						ir_list[i].serious_no, ir_list[i].slight_no, null,
						processedComments, ir_list[i].veri_state,
						new Timestamp(ir_list[i].dispatch_vrs), new Timestamp(
								ir_list[i].dispatch_ltm), ir_list[i].nb_of_veh,
						ir_list[i].display_link_id, ir_list[i].cause,
						ir_list[i].important, ir_list[i].other_source,
						ir_list[i].cam_id, ir_list[i].dist_to_link_upnode,
						ir_list[i].up_site_id, ir_list[i].dn_site_id,
						ir_list[i].max_q_length, ir_list[i].tunnel_x,
						ir_list[i].tunnel_y, processedFaxComments);
				mICVectSync_.addElement(tempIC);
			}

			dnnActiveConn();
			currentTime = Calendar.getInstance();
			tStamp = new Timestamp(currentTime.getTime().getTime());
			String datetime = tStamp.toString();
			datetime = datetime.substring(0, 19);
			DissemGUI.setIncomingICDate(datetime);
			DissemGUI.setIncomingnIC((new Integer(ir_list.length)).toString());
			System.out
					.println(String.valueOf(String
							.valueOf((new StringBuffer(
									"*****Receiving Incident Information from DEM completed. Time: "))
									.append(tStamp).append("*****"))));

		} catch (Exception e) {
			try {
				PrintWriter pw = new PrintWriter(new FileOutputStream(
						mErrorLog_, true));
				pw.print(String.valueOf(String.valueOf((new StringBuffer(
						"\nDEM_DISSImpl-IncidentList")).append(" -\n"))));
				pw.print(e);
				pw.close();
			} catch (FileNotFoundException error) {
				System.out
						.println("DEM_DISSImpl-IncidentList: Error log file not found error -");
				error.printStackTrace();
			} catch (Exception error) {
				System.out
						.println("DEM_DISSImpl-IncidentList: Exception writing error log -");
				error.printStackTrace();
			}
			e.printStackTrace();
			System.exit(1);
		}
	}

}
