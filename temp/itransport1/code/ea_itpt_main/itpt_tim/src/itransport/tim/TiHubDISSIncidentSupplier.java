package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to disseminate incident, alarms and VMS message
 * to related modules such as Web Server and Dissemination Server.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.FgVmsBitmap;
import itransport.structDisseIncident;
import itransport.structGlideAlarm;
import itransport.structGlideAlarmDissem;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.misc.IncidentObject;
import itransport.tim.misc.IncidentSyncObject;
import itransport.tim.misc.TiHubEaVMSMsg;
import itransport.tim.misc.TiHubVMSMsg;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

import org.apache.log4j.Logger;

public class TiHubDISSIncidentSupplier implements Runnable {
	private static final Logger log = Logger
			.getLogger(TiHubDISSIncidentSupplier.class);

	private final int _delay;
	private long _endTime, _currTime;
	// for testing
	private int printCnt = 0;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant
				.getIncidentPeriod());
		new TiHubDISSIncidentSupplier(delay).start();
	}

	/** constructor */
	public TiHubDISSIncidentSupplier(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		log.info("TiHubDISSIncidentSupplier thread started at "
				+ Calendar.getInstance().getTime().toString());
		TiHubDISSIncidentSupplier.vmsLinkMappingInit();
		TiHubDISSIncidentSupplier.glideSiteInit();

		// ST october 2010: commented for RP147 requirements.
		// incident, alert and VMS messages must be sent to Dissem in real time

		// ---- Beginning of commented part for RP147-EA -----------//

		// wait for the time interval
		// try {
		// Thread.sleep(this._delay);
		// } catch (final Exception se) {
		// // se.printStackTrace();
		// TiHubCommon.getErrorLog().write(se);
		// //
		// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.run "+se.toString());
		// }
		// ---- End of commented part for RP147-EA -----------//

		// send traffic information to dissemination channel
		while (true) {
			updateIncident();

			// ST october 2010: added for RP147 requirements.
			try {
				// make the thread sleeps for 50ms so the process won't take up
				// all the CPU (almost 100%)
				Thread.sleep(50);
			} catch (final Exception te) {
				log.error(te);
			}
			// ST october 2010: commented for RP147 requirements.
			// incident, alert and VMS messages must be sent to Dissem in real
			// time

			// ---- Beginning of commented part for RP147-EA -----------//

			// this._endTime =
			// TiHubConstant.getRelativeDelay(TiHubConstant.getIncidentPeriod());
			// this._currTime = Calendar.getInstance().getTime().getTime();
			// try {
			// Thread.sleep(this._endTime - this._currTime);
			// } catch (final Exception te) {
			// // te.printStackTrace();
			// log.error(e);
			// //
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.run "+te.toString());
			// }
			// // // need to check sleep time again as it will wake up earlier
			// according to the monitoring
			// this._currTime = System.currentTimeMillis();
			// if ((this._endTime - this._currTime) >= 1000) // wake up earlier
			// more than/equal to 1 second
			// {
			// try {
			// Thread.sleep(this._endTime - this._currTime);
			// } catch (final Exception te) {
			// // te.printStackTrace();
			// log.error(e);
			// //
			// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
			// }
			// } else if ((this._currTime - this._endTime) >= 1000) // wake up
			// late more than/equal to 1 second
			// {
			// try {
			// Thread.sleep((this._endTime + TiHubConstant.getIncidentPeriod() *
			// 60000) - this._currTime);
			// } catch (final Exception te) {
			// // te.printStackTrace();
			// log.error(e);
			// //
			// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
			// }
			// }

			// ---- End of commented part for RP147-EA -----------//
		}
	}

	/** send traffic data to Map Servlet and dissemination application */
	private void updateIncident() {
		// log.info("TiHubIncidentSupplier thread started at " +
		// Calendar.getInstance().getTime().toString());

		if (TiHubCommon.isSendDisseminationFlag()) {
			sendDissData();
		}
	}

	/** send traffic information to Dissemination Application */
	private void sendDissData() {

		if (TiHubCurrTrafficInfo._Diss_IncidentList.size() != 0) {
			sendDissIncident();
		}

		if (TiHubCurrTrafficInfo._Diss_IncidentListSync.size() != 0) {
			sendDissIncidentSync();
		}
		if (TiHubCurrTrafficInfo.getDissAlarmList().size() != 0
				&& TiHubConstant.getGlideBlocked().equals("N")
				&& TiHubConstant.getSendAlarmToDissem().equals("Y")) {
			sendDissAlert();
		} else {
			if (printCnt == 0
					&& TiHubCurrTrafficInfo.getDissAlarmList().size() != 0) {
				if (TiHubConstant.getGlideBlocked().equals("Y")) {
					log.debug("GLIDE alarm: GLIDE blocked, not sending to Dissem");
				}

				if (TiHubConstant.getSendAlarmToDissem().equals("N")) {
					log.debug("GLIDE alarm: SEND_ALARM_TO_DISSEM is disabled, not sending to Dissem");
				}

				printCnt = 1;
			}
		}

		if (TiHubCurrTrafficInfo.getDissFgVmsList().size() > 0
				&& TiHubConstant.getSendVMSMsgToDissem().equals("Y")) {
			sendDissFgVms();
		}

		if (TiHubCurrTrafficInfo.getDissVMSList().size() != 0
				&& TiHubConstant.getEmasBlocked().equals("N")
				&& TiHubConstant.getSendVMSMsgToDissem().equals("Y")) {
			sendDissVMS();
		} else {
			if (printCnt == 0
					&& TiHubCurrTrafficInfo.getDissVMSList().size() != 0) {
				if (TiHubConstant.getEmasBlocked().equals("Y")) {
					log.debug("VMS message: EMAS blocked, not sending to Dissem");
				}

				if (TiHubConstant.getSendVMSMsgToDissem().equals("N")) {
					log.debug("VMS message: SEND_VMS_TO_DISSEM is disabled, not sending to Dissem");
				}

				printCnt = 1;
			}
		}

		// ST 11/08/2010: added for RP147 - EA
		// send EA VMS to Dissem
		if (TiHubCurrTrafficInfo.getDissEaVMSList().size() != 0
				&& TiHubConstant.getEaBlocked().equals("N")
				&& TiHubConstant.getSendVMSMsgToDissem().equals("Y")) {
			sendDissEaVMS();
		} else {
			if (printCnt == 0
					&& TiHubCurrTrafficInfo.getDissEaVMSList().size() != 0) {
				if (TiHubConstant.getEaBlocked().equals("Y")) {
					log.debug("VMS message: EA blocked, not sending to Dissem");
				}

				if (TiHubConstant.getSendVMSMsgToDissem().equals("N")) {
					log.debug("VMS message: SEND_VMS_TO_DISSEM is disabled, not sending to Dissem");
				}

				printCnt = 1;
			}
		}

		// added for RP147
		// send simulation IR
		if (TiHubCurrTrafficInfo.getDissSimIncidentList().size() != 0) {
			sendDissSimIncident();
		}
	}

	private void sendDissFgVms() {
		boolean send_flag = false;

		try {
			ArrayList<FgVmsBitmap> sendingList = new ArrayList<FgVmsBitmap>();

			synchronized (TiHubCurrTrafficInfo.getDissFgVmsList()) {

				HashMap<String, FgVmsBitmap> vmsMapping = TiHubCurrTrafficInfo
						.getDissFgVmsList();
				Collection<FgVmsBitmap> images = vmsMapping.values();
				Iterator<FgVmsBitmap> it = images.iterator();

				while (it.hasNext()) {
					sendingList.add(it.next());
					it.remove();
				}
			}

			if (TiHubCommonCorba.getDISSServer() != null) {
				try {
					log.info("start DD_FG_VMS_BITMAP:" + sendingList.size());

					TiHubCommonCorba.getDISSServer().DD_FG_VMS_BITMAP(
							sendingList.toArray(new FgVmsBitmap[0]));
					log.info("end DD_FG_VMS_BITMAP:" + sendingList.size());
					send_flag = true;
				} catch (Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setDISSServer(null);
				}
			}
			if (send_flag) {
				// update GUI
				TiHubUserInterface.setInfoConVMSTime(
						TiHubUserInterface.DISSVMS, System.currentTimeMillis());
			}
		} catch (final Exception e) {
			log.error(e);
		}
	}

	/** send incident information to dissemination application */
	private void sendDissIncident() {
		IncidentObject obj = null;
		boolean send_flag = false;
		ArrayList<structDisseIncident> inc_list = new ArrayList<structDisseIncident>();
		ArrayList<String> msg_list = new ArrayList<String>();
		Enumeration enu = TiHubCurrTrafficInfo._Diss_IncidentList.keys();

		try {
			while (enu.hasMoreElements()) {
				obj = (IncidentObject) TiHubCurrTrafficInfo._Diss_IncidentList
						.remove(enu.nextElement());

				// Overwrite the nb_of_veh in IR with the count from database
				obj.getDissIncident().nb_of_veh = getNumberOfVehiclesInvolved(obj
						.getDissIncident().id);
				log.debug("IR: " + obj.getDissIncident().id + ", NB_OF_VEH: "
						+ obj.getDissIncident().nb_of_veh);

				inc_list.add(obj.getDissIncident());
				msg_list.add(obj.getMsg());
			}

			if (inc_list.size() != 0) {
				log.debug("Received " + inc_list.size()
						+ " incident(s). Sending to Dissem...");
				if (TiHubCommonCorba.getDISSServer() != null) {
					try {

						if (inc_list.size() != msg_list.size()) {
							log.warn("The ir list size and msg list size are different!");

							return;
						}

						String[] msgArray = msg_list.toArray(new String[0]);
						structDisseIncident[] irArray = inc_list
								.toArray(new structDisseIncident[0]);

						log.info("start DD_IncidentList:" + irArray.length
								+ "|" + msgArray.length);

						// TiHubCommonCorba.getDISSServer().DD_IncidentList(
						// (structDisseIncident[]) inc_list.toArray(new
						// structDisseIncident[0]),
						// (String[]) msg_list.toArray(new String[0]));

						TiHubCommonCorba.getDISSServer().DD_IncidentList(
								irArray, msgArray);

						log.info("end DD_IncidentList:" + inc_list.size());
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}
				if (send_flag) {
					// update GUI
					TiHubUserInterface.setInfoConIncTime(
							TiHubUserInterface.DISSINC,
							System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendDissIncident "+e.toString());
		} finally {
			obj = null;
			inc_list = null;
			msg_list = null;
			enu = null;
		}
	}

	private void sendDissIncidentSync() {
		IncidentSyncObject obj = null;
		boolean send_flag = false;
		ArrayList<structDisseIncident> inc_list = new ArrayList<structDisseIncident>();
		Enumeration enu = TiHubCurrTrafficInfo._Diss_IncidentListSync.keys();

		try {
			while (enu.hasMoreElements()) {
				obj = (IncidentSyncObject) TiHubCurrTrafficInfo._Diss_IncidentListSync
						.remove(enu.nextElement());

				// Overwrite the nb_of_veh in IR with the count from database
				obj.getIncident().nb_of_veh = getNumberOfVehiclesInvolved(obj
						.getIncident().id);
				log.debug("IR: " + obj.getIncident().id + ", NB_OF_VEH: "
						+ obj.getIncident().nb_of_veh);

				inc_list.add(obj.getIncident());
			}

			if (inc_list.size() != 0) {
				log.debug("Received " + inc_list.size()
						+ " incident(s). Sending to Dissem...");
				if (TiHubCommonCorba.getDISSServer() != null) {
					try {

						structDisseIncident[] irArray = inc_list
								.toArray(new structDisseIncident[0]);

						log.info("start DD_IncidentList_Sync:" + irArray.length
								+ "|");

						// TiHubCommonCorba.getDISSServer().DD_IncidentList(
						// (structDisseIncident[]) inc_list.toArray(new
						// structDisseIncident[0]),
						// (String[]) msg_list.toArray(new String[0]));

						TiHubCommonCorba.getDISSServer().DD_IncidentList_Sync(
								irArray);

						log.info("end DD_IncidentList_Sync:" + inc_list.size());
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}
				if (send_flag) {
					// update GUI
					TiHubUserInterface.setInfoConIncTime(
							TiHubUserInterface.DISSINC,
							System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendDissIncident "+e.toString());
		} finally {
			obj = null;
			inc_list = null;
			enu = null;
		}
	}

	/** send Simulated incident information to dissemination application */
	private void sendDissSimIncident() {
		IncidentObject obj = null;
		ArrayList incList = new ArrayList();
		ArrayList msgList = new ArrayList();
		Enumeration enu = TiHubCurrTrafficInfo.getDissSimIncidentList().keys();

		try {
			while (enu.hasMoreElements()) {
				obj = (IncidentObject) TiHubCurrTrafficInfo
						.getDissSimIncidentList().remove(enu.nextElement());
				incList.add(obj.getDissIncident());
				msgList.add(obj.getMsg());
			}
			if (incList.size() != 0) {
				if (TiHubCommonCorba.getDISSServer() != null) {
					try {
						log.info("start DD_SimIncidentList:" + incList.size());
						TiHubCommonCorba
								.getDISSServer()
								.DD_SimIncidentList(
										(structDisseIncident[]) incList
												.toArray(new structDisseIncident[0]),
										(String[]) msgList
												.toArray(new String[0]));
						log.info("end DD_SimIncidentList:" + incList.size());
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}

			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			obj = null;
			incList = null;
			msgList = null;
			enu = null;
		}
	}

	/** send technical alarm to dissemination application */
	private void sendDissAlert() {
		IncidentObject obj = null;
		boolean send_flag = false;
		ArrayList alert_list = new ArrayList();
		ArrayList msg_list = new ArrayList();
		Enumeration enu = TiHubCurrTrafficInfo.getDissAlarmList().keys();
		log.info("Send Glide Technical Alarm to Dissem. Dissem Alarm List size= "
				+ TiHubCurrTrafficInfo.getDissAlarmList().size());
		try {
			structGlideAlarmDissem glideAlarmDissem = null;
			structGlideAlarm origGlideAlarm = null;
			while (enu.hasMoreElements()) {

				obj = (IncidentObject) TiHubCurrTrafficInfo.getDissAlarmList()
						.remove(enu.nextElement());
				origGlideAlarm = obj.getGlideAlarm();
				TiHubGlideSiteObject tiHubGlide = (TiHubGlideSiteObject) TiHubCurrTrafficInfo.glideSiteXYRoadName
						.get(new Integer(origGlideAlarm.node_id));

				glideAlarmDissem = new structGlideAlarmDissem(
						origGlideAlarm.alarm_id, origGlideAlarm.node_id,
						origGlideAlarm.start_date, origGlideAlarm.end_date,
						origGlideAlarm.status, tiHubGlide.getXCoord(),
						tiHubGlide.getYCoord(),
						removeDuplicatedRoadName(tiHubGlide.getRoadName()));
				alert_list.add(glideAlarmDissem);
				msg_list.add(obj.getMsg());
			}
			log.info("Alert List size= "
					+ alert_list.size());
			log.info("Canning message List size= "
					+ msg_list.size());
			if (alert_list.size() != 0) {
				log.info("Received " + alert_list.size()
						+ " alert(s). Sending to Dissem...");
				if (TiHubCommonCorba.getDISSServer() != null) {
					try {
						log.info("start DD_GlideAlarmList:" + alert_list.size());
						TiHubCommonCorba
								.getDISSServer()
								.DD_GlideAlarmList(
										(structGlideAlarmDissem[]) alert_list
												.toArray(new structGlideAlarmDissem[0]),
										(String[]) msg_list
												.toArray(new String[0]));
						log.info("end DD_GlideAlarmList:" + alert_list.size());
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}
				if (send_flag) {
					// update GUI
					TiHubUserInterface.setInfoConAlmTime(
							TiHubUserInterface.DISSALM,
							System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendDissAlert "+e.toString());
		} finally {
			alert_list = null;
			msg_list = null;
			obj = null;
			enu = null;
		}
	}

	/** send VMS message to Dissemination application */
	private void sendDissVMS() {
		TiHubVMSMsg msg = null;
		long[] m_time = null;
		boolean send_flag = false;
		ArrayList m_time_list = new ArrayList();
		ArrayList m_id_list = new ArrayList();
		ArrayList m_attr_list = new ArrayList();
		ArrayList m_msg_list = new ArrayList();
		Enumeration enu = TiHubCurrTrafficInfo.getDissVMSList().keys();
		// ST 16/08/2010: added for rp147
		ArrayList vmsLinkMap = new ArrayList();
		try {
			while (enu.hasMoreElements()) {
				msg = (TiHubVMSMsg) TiHubCurrTrafficInfo.getDissVMSList()
						.remove(enu.nextElement());
				m_time_list.add(new Long(msg.getTime()));
				m_id_list.add(msg.getId());
				m_attr_list.add(msg.getAttr());
				m_msg_list.add(msg.getMsg());
				// ST 16/08/2010: added for rp147 - need to send together the
				// link id to dissem
				Integer linkId = (Integer) TiHubCurrTrafficInfo.vmsLinkIdMapping
						.get(msg.getId());
				if (linkId == null) {
					log.warn("WARNING: sending VMS message to Dissem, equipment "
							+ msg.getId() + " is not defined in the database.");
					vmsLinkMap.add("");
				} else {
					vmsLinkMap.add(linkId.toString());
				}
			}
			if (m_time_list.size() != 0) {
				m_time = new long[m_time_list.size()];
				for (int i = 0; i < m_time_list.size(); i++) {
					m_time[i] = ((Long) m_time_list.get(i)).longValue();
				}

				log.info("Received " + m_id_list.size()
						+ " VMS message(s). Sending to Dissem...");

				if (TiHubCommonCorba.getDISSServer() != null) {
					try {
						log.info("start DD_EMAS_VMS_MSG:" + m_id_list.size());

						// ST 16/08/2010: added vmsLinkMap for rp147
						TiHubCommonCorba.getDISSServer().DD_VMS_MSG(m_time,
								(String[]) m_id_list.toArray(new String[0]),
								(String[]) m_attr_list.toArray(new String[0]),
								(String[]) m_msg_list.toArray(new String[0]),
								(String[]) vmsLinkMap.toArray(new String[0]));
						log.info("end DD_EMAS_VMS_MSG:" + m_id_list.size());
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}
				if (send_flag) {
					// update GUI
					TiHubUserInterface.setInfoConVMSTime(
							TiHubUserInterface.DISSVMS,
							System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write(e.toString());
		} finally {
			msg = null;
			m_time = null;
			m_time_list = null;
			m_id_list = null;
			m_attr_list = null;
			m_msg_list = null;
			enu = null;
		}
	}

	/** send EA VMS message to Dissemination application */
	// ST 11/08/2010: added for RP147 - EA
	private void sendDissEaVMS() {
		TiHubEaVMSMsg eaMsg = null;
		long[] m_time = null;
		boolean send_flag = false;
		ArrayList m_time_list = new ArrayList();
		ArrayList m_id_list = new ArrayList();
		ArrayList m_msg_list = new ArrayList();

		// AVMS don't have any attribute type. Send empty strings
		ArrayList m_empty_attr_type = new ArrayList();
		String emptyString = "";

		Enumeration enu = TiHubCurrTrafficInfo.getDissEaVMSList().keys();

		// ST 16/08/2010: added for rp147
		ArrayList vmsLinkMap = new ArrayList();

		try {
			while (enu.hasMoreElements()) {
				eaMsg = (TiHubEaVMSMsg) TiHubCurrTrafficInfo.getDissEaVMSList()
						.remove(enu.nextElement());
				m_time_list.add(new Long(eaMsg.getTime()));
				m_id_list.add(eaMsg.getId());
				m_msg_list.add(eaMsg.getMsg());
				m_empty_attr_type.add(emptyString);

				// ST 16/08/2010: added for rp147 - need to send the link id
				// together to Dissem
				try {
					vmsLinkMap.add(TiHubCurrTrafficInfo.vmsLinkIdMapping.get(
							eaMsg.getId()).toString());
				} catch (NullPointerException npe) {
					log.error("No link found for AVMS " + eaMsg.getId(), npe);
					throw new Exception();
				}
			}
			if (m_time_list.size() != 0) {
				m_time = new long[m_time_list.size()];
				for (int i = 0; i < m_time_list.size(); i++) {
					m_time[i] = ((Long) m_time_list.get(i)).longValue();
				}

				log.info("Received " + m_id_list.size()
						+ " AVMS message(s). Sending to Dissem...");

				if (TiHubCommonCorba.getDISSServer() != null) {
					try {
						log.info("start DD_EA_VMS_MSG:" + m_id_list.size());
						// for EA VMS, no attribute type
						TiHubCommonCorba.getDISSServer().DD_VMS_MSG(
								m_time,
								(String[]) m_id_list.toArray(new String[0]),
								(String[]) m_empty_attr_type
										.toArray(new String[0]),
								(String[]) m_msg_list.toArray(new String[0]),
								(String[]) vmsLinkMap.toArray(new String[0]));
						log.info("end DD_EA_VMS_MSG:" + m_id_list.size());
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}
				if (send_flag) {
					// update GUI
					// ST 11/08/2010: for EA VMS, use the same section as
					// current EMAS/KPE VMS
					TiHubUserInterface.setInfoConVMSTime(
							TiHubUserInterface.DISSVMS,
							System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			eaMsg = null;
			m_time = null;
			m_time_list = null;
			m_id_list = null;
			m_msg_list = null;
			m_empty_attr_type = null;
			enu = null;
		}
	}

	/** get the mapping between vms id and link id */
	public static void vmsLinkMappingInit() {
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			ps = conn
					.prepareStatement("SELECT EQUIP_ID, LINK_ID FROM dbo.VMS_LINK_MAPPING");
			rs = ps.executeQuery();
			synchronized (TiHubCurrTrafficInfo.vmsLinkIdMapping) {
				TiHubCurrTrafficInfo.vmsLinkIdMapping.clear();
				while (rs.next()) { // retrieve all
					TiHubCurrTrafficInfo.vmsLinkIdMapping.put(
							rs.getString("EQUIP_ID"),
							new Integer(rs.getInt("LINK_ID")));
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/** get the XY and road name of glide site ID */
	public static void glideSiteInit() {
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			ps = conn
					.prepareStatement("SELECT a.node_id, b.x, b.y, b.loc_desc  FROM gisdbo.GIS_GLIDE_SITE a, gisdbo.GIS_INTERSECTION b WHERE a.node_id=b.node_id");
			rs = ps.executeQuery();
			synchronized (TiHubCurrTrafficInfo.glideSiteXYRoadName) {
				TiHubCurrTrafficInfo.glideSiteXYRoadName.clear();
				while (rs.next()) { // retrieve all
					TiHubCurrTrafficInfo.glideSiteXYRoadName.put(
							new Integer(rs.getInt(1)),
							new TiHubGlideSiteObject(rs.getInt(1), rs
									.getDouble(2), rs.getDouble(3), rs
									.getString(4)));
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/**
	 * Remove Duplicated Road Name for Junction Name<br>
	 * Example: Woodlands Road/Bukit Timah Road/Woodlands Road -> Woodlands
	 * Road/Bukit Timah Road
	 * 
	 * @param junctionName
	 * @return
	 */
	private static String removeDuplicatedRoadName(String junctionName) {

		// If roadname is junction name
		if (junctionName != null && junctionName.contains("/")) {
			String[] roadNames = junctionName.split("/");

			LinkedHashMap roadnameHashMap = new LinkedHashMap();

			for (int i = 0; i < roadNames.length; i++) {
				String roadName = roadNames[i];

				// Current road is not duplicated
				if (!roadnameHashMap.containsKey(roadName)) {
					roadnameHashMap.put(roadName, roadName);
				}
			}

			// Construct back the Junction Name with the unique Road Name
			junctionName = "";
			Iterator roadNameKeys = roadnameHashMap.keySet().iterator();
			while (roadNameKeys.hasNext()) {
				junctionName += roadNameKeys.next() + "/";
			}

			// Remove the tailing "/"
			junctionName = junctionName.substring(0, junctionName.length() - 1);
		}
		return junctionName;
	}

	/**
	 * Return the number of vehicles involved for IR from IR_TOW table
	 * 
	 * @param irId
	 * @return
	 */
	private static int getNumberOfVehiclesInvolved(int irId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		int numOfVehiclesInvolved = 0;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			psmt = conn
					.prepareStatement("SELECT COUNT(IR_ID) AS NB_OF_VEH FROM IR_TOW WHERE IR_ID = ?");
			psmt.setInt(1, irId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				numOfVehiclesInvolved = rs.getInt("NB_OF_VEH");
			}
		} catch (Exception ex) {
			log.error("Error in getNumberOfVehiclesInvolved irId: " + irId, ex);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeOPE(conn);
		}

		return numOfVehiclesInvolved;
	}
}
