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

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Enumeration;

import org.apache.log4j.Logger;

import itransport.structalert;
import itransport.structincident;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.misc.IncidentObject;
import itransport.tim.utils.TiHubConstant;

public class TiHubWEBIncidentSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWEBIncidentSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getIncidentPeriod());
		new TiHubWEBIncidentSupplier(delay).start();
	}

	/** constructor */
	public TiHubWEBIncidentSupplier(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// wait for the time interval
		try {
			Thread.sleep(this._delay);
		} catch (final Exception se) {
			// se.printStackTrace();
			log.error(se);
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.run "+se.toString());
		}
		// send traffic information to dissemination channel
		while (true) {
			updateIncident();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getIncidentPeriod());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.run "+te.toString());
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this._currTime = System.currentTimeMillis();
			if ((this._endTime - this._currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this._endTime - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			} else if ((this._currTime - this._endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this._endTime + TiHubConstant.getIncidentPeriod() * 60000) - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			}
		}
	}

	/** send traffic data to Map Servlet and dissemination application */
	private void updateIncident() {
		// log.info("TiHubIncidentSupplier thread started at " + Calendar.getInstance().getTime().toString());
		log.info(
				"TiHubWEBIncidentSupplier thread started at " + Calendar.getInstance().getTime().toString());
		if (TiHubCommon.isSendWebFlag()) {
			sendWebData();
		}
	}

	/** send traffic information to Map Servlet */
	private void sendWebData() {
		if (TiHubCurrTrafficInfo._Web_IncidentList.size() != 0) {
			sendWebIncident();
		}
		if (TiHubCurrTrafficInfo.getWebAlarmList().size() != 0) {
			sendWebAlarm();
		}
	}

	/** send incident information to Map Servlet */
	private void sendWebIncident() {
		IncidentObject obj = null;
		boolean send_flag = false;
		ArrayList inc_list = new ArrayList();
		ArrayList msg_list = new ArrayList();
		Enumeration enu = TiHubCurrTrafficInfo._Web_IncidentList.keys();

		try {
			while (enu.hasMoreElements()) {
				obj = (IncidentObject) TiHubCurrTrafficInfo._Web_IncidentList.remove(enu.nextElement());
				inc_list.add(obj.getIncident());
				msg_list.add(obj.getMsg());
			}
			if (inc_list.size() != 0) {
				for (int i = 0; i < TiHubCommonCorba.getWebServerTrafInfoCons().length; i++) {
					if (TiHubCommonCorba.getWebServerTrafInfoCons()[i] != null) {
						try {
							log.info("before send incident to web");
							TiHubCommonCorba.getWebServerTrafInfoCons()[i].updateIncidentList(
									(structincident[]) inc_list.toArray(new structincident[0]), (String[]) msg_list
											.toArray(new String[0]));
							log.info("after send incident to web");
							send_flag = true;
						} catch (final Exception cf) {
							log.error(cf);
							TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
						}
					}
				}
				if (send_flag) {
					// update GUI
					TiHubUserInterface.setInfoConIncTime(TiHubUserInterface.WEBINC, System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendWebIncident "+e.toString());
		} finally {
			obj = null;
			inc_list = null;
			msg_list = null;
			enu = null;
		}
	}

	/** send technical alarm to Map Servlet */
	private void sendWebAlarm() {
		IncidentObject obj = null;
		boolean send_flag = false;
		ArrayList alert_list = new ArrayList();
		ArrayList msg_list = new ArrayList();
		Enumeration enu = TiHubCurrTrafficInfo.getWebAlarmList().keys();

		try {
			while (enu.hasMoreElements()) {
				obj = (IncidentObject) TiHubCurrTrafficInfo.getWebAlarmList().remove(enu.nextElement());
				alert_list.add(obj.getAlert());
				// log.info(obj.getMsg());
				msg_list.add(obj.getMsg());
			}
			if (alert_list.size() != 0) {
				for (int i = 0; i < TiHubCommonCorba.getWebServerTrafInfoCons().length; i++) {
					if (TiHubCommonCorba.getWebServerTrafInfoCons()[i] != null) {
						try {
							log.info("before send alert to web");
							TiHubCommonCorba.getWebServerTrafInfoCons()[i].updateAlertList((structalert[]) alert_list
									.toArray(new structalert[0]), (String[]) msg_list.toArray(new String[0]));
							log.info("after send alert to web");
							send_flag = true;
						} catch (final Exception cf) {
							log.error(cf);
							TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
						}
					}
				}
				if (send_flag) {
					// update GUI
					TiHubUserInterface.setInfoConAlmTime(TiHubUserInterface.WEBALM, System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendWebAlarm "+e.toString());
		} finally {
			obj = null;
			alert_list = null;
			msg_list = null;
			enu = null;
		}
	}

	// private void sendTelecomData()
	// {
	// if (TiHubCurrTrafficInfo._Telecom_IncidentList.size()!=0)
	// {
	// sendTelecomIncident();
	// }
	// if (TiHubCurrTrafficInfo._Telecom_AlarmList.size()!=0)
	// {
	// sendTelecomAlarm();
	// }
	// if (TiHubCurrTrafficInfo._Telecom_VMSList.size()!=0)
	// {
	// sendTelecomVMS();
	// }
	// }

	// private void sendTelecomIncident()
	// {
	// IncidentObject obj = null;
	// boolean send_flag = false;
	// ArrayList inc_list = new ArrayList();
	// ArrayList msg_list = new ArrayList();
	// Enumeration enu = TiHubCurrTrafficInfo._Telecom_IncidentList.keys();
	//
	// try
	// {
	// while(enu.hasMoreElements())
	// {
	// obj = (IncidentObject) TiHubCurrTrafficInfo._Telecom_IncidentList.remove((String)enu.nextElement());
	// inc_list.add(obj.getIncident());
	// msg_list.add(obj.getMsg());
	// }
	// if (inc_list.size()!=0)
	// {
	// if (TiHubApp._TELECOM_server == null)
	// {
	// TiHubVBJUtility.getTelecomCorbaServer();
	// }
	// if (TiHubApp._TELECOM_server == null)
	// {
	// log.info("get Telecom CORBA Server not success");
	// }
	// else
	// {
	// try
	// {
	// TiHubApp._TELECOM_server.updateIncidentList((structincident[])inc_list.toArray(new structincident[0]),
	// (String[])msg_list.toArray(new String[0]));
	// send_flag = true;
	// }
	// catch(Exception cf)
	// {
	// cf.printStackTrace();
	// TiHubApp._TELECOM_server = null;
	// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendTelecomIncident (send to telecom) "+cf.toString());
	// }
	// }
	// if (send_flag)
	// {
	// //update GUI
	// TiHubUserInterface.setInfoConIncTime(TiHubUserInterface.TELECOMINC, System.currentTimeMillis());
	// }
	// }
	// }
	// catch(Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendTelecomIncident "+e.toString());
	// }
	// finally
	// {
	// obj = null;
	// inc_list = null;
	// msg_list = null;
	// enu = null;
	// }
	// }

	// private void sendTelecomAlarm()
	// {
	// IncidentObject obj = null;
	// boolean send_flag = false;
	// ArrayList alert_list = new ArrayList();
	// ArrayList msg_list = new ArrayList();
	// Enumeration enu = TiHubCurrTrafficInfo._Telecom_AlarmList.keys();
	//    
	// try
	// {
	// while(enu.hasMoreElements())
	// {
	// obj = (IncidentObject) TiHubCurrTrafficInfo._Telecom_AlarmList.remove((String)enu.nextElement());
	// alert_list.add(obj.getAlert());
	// msg_list.add(obj.getMsg());
	// }
	// if (alert_list.size()!=0)
	// {
	// if (TiHubApp._TELECOM_server == null)
	// {
	// TiHubVBJUtility.getTelecomCorbaServer();
	// }
	// if (TiHubApp._TELECOM_server == null)
	// {
	// log.info("get Telecom CORBA Server not success");
	// }
	// else
	// {
	// try
	// {
	// TiHubApp._TELECOM_server.updateAlertList((structalert[])alert_list.toArray(new structalert[0]),
	// (String[]) msg_list.toArray(new String[0]));
	// send_flag = true;
	// }
	// catch (Exception cf)
	// {
	// cf.printStackTrace();
	// TiHubApp._TELECOM_server = null;
	// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendTelecomAlarm (send to telecom) "+cf.toString());
	// }
	// if (send_flag)
	// {
	// //update GUI
	// TiHubUserInterface.setInfoConAlmTime(TiHubUserInterface.TELECOMALM, System.currentTimeMillis());
	// }
	// }
	// }
	// }
	// catch(Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendTelecomAlarm "+e.toString());
	// }
	// finally
	// {
	// obj = null;
	// alert_list = null;
	// msg_list = null;
	// enu = null;
	// }
	// }

	// private void sendTelecomVMS()
	// {
	// TiHubVMSMsg msg = null;
	// long[] m_time = null;
	// boolean send_flag = false;
	// ArrayList m_time_list = new ArrayList();
	// ArrayList m_id_list = new ArrayList();
	// ArrayList m_attr_list = new ArrayList();
	// ArrayList m_msg_list = new ArrayList();
	// Enumeration enu = TiHubCurrTrafficInfo._Telecom_VMSList.keys();
	//
	// try
	// {
	// while(enu.hasMoreElements())
	// {
	// msg = (TiHubVMSMsg)TiHubCurrTrafficInfo._Telecom_VMSList.remove((String)enu.nextElement());
	// m_time_list.add(new Long(msg.getTime()));
	// m_id_list.add(msg.getId());
	// m_attr_list.add(msg.getAttr());
	// m_msg_list.add(msg.getMsg());
	// }
	// if (m_time_list.size()!=0)
	// {
	// m_time = new long[m_time_list.size()];
	// for (int i = 0; i < m_time_list.size(); i++)
	// {
	// m_time[i] = ((Long) m_time_list.get(i)).longValue();
	// }
	// if (TiHubApp._TELECOM_server == null)
	// {
	// TiHubVBJUtility.getTelecomCorbaServer();
	// }
	// if (TiHubApp._TELECOM_server == null)
	// {
	// log.info("get Telecom CORBA Server not success");
	// }
	// else
	// {
	// try
	// {
	// TiHubApp._TELECOM_server.updateVmsMsg(m_time,(String[]) m_id_list.toArray(new String[0]),
	// (String[]) m_attr_list.toArray(new String[0]),(String[]) m_msg_list.toArray(new String[0]));
	// send_flag = true;
	// }
	// catch (Exception cf)
	// {
	// cf.printStackTrace();
	// TiHubApp._TELECOM_server = null;
	// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendTelecomVMS (send to telecom) "+cf.toString());
	// }
	// if (send_flag)
	// {
	// //update GUI
	// TiHubUserInterface.setInfoConVMSTime(TiHubUserInterface.TELECOMVMS, System.currentTimeMillis());
	// }
	// }
	// }
	// }
	// catch(Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubIncidentSupplier.sendTelecomVMS "+e.toString());
	// }
	// finally
	// {
	// msg = null;
	// m_time = null;
	// m_time_list = null;
	// m_id_list = null;
	// m_attr_list = null;
	// m_msg_list = null;
	// enu = null;
	// }
	// }
}