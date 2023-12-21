package itransport.oim.intf.st.corba.client;

import java.util.Arrays;

import itransport.Reading_Alarm_ST;
import itransport.STTrafficMeasure;
import itransport.Tech_Alarm_ST;
import itransport.Traffic_Alert_ST;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.ServiceLocator;
import itransport.oim.oie.corba.ST_OI_Interface;

import org.apache.log4j.Logger;

public class OIEClient {
	private static Logger log = Logger.getLogger(OIEClient.class);

	boolean connected = false;

	public boolean isConnected() {
		return connected;
	}

	public int ping() {
		try {
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			log.info("SO_Ping() starting...");
			final int result = object.SO_Ping();
			log.info("SO_Ping() done! (" + result + ")");
			connected = true;
			return result;
		} catch (final Exception ex) {
			connected = false;
			String errMsg = "failed! OIE-IT link down!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE that a link went down
	 * 
	 * @return 0 : success
	 */
	public int send_LinkDown() {
		try {
			log.info("SO_LinkDown() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			// Send link down
			object.SO_LinkDown();

			// Send tech alarm open
			Tech_Alarm_ST alarm = BeanFactory.getLinkDownTechAlarm();

			if (alarm == null) {
				alarm = new Tech_Alarm_ST();
				alarm.equipmentId = "ST_IT_CLNK";
				alarm.alarmCode = "ST_LNK";
				alarm.detectDate = System.currentTimeMillis();
				alarm.desc = "Link failure";
				alarm.failure_class = "ST_LNK";
				alarm.status = "1";
				BeanFactory.setLinkDownTechAlarm(alarm);
			}
			int result = object.SO_Tech_Alarm(BeanFactory.getLinkDownTechAlarm());
			log.info("SO_LinkDown() done! <" + result + ">");

			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_LinkDown() Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE that a link is up
	 * 
	 * @return 0 : success
	 */
	public int send_LinkUp() {
		try {
			log.info("SO_LinkUp() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			// Send link up
			object.SO_LinkUp();

			Tech_Alarm_ST alarm = BeanFactory.getLinkDownTechAlarm();
			// Send tech alarm close
			if (alarm == null) {
				alarm = new Tech_Alarm_ST();
				alarm.equipmentId = "ST_IT_CLNK";
				alarm.alarmCode = "ST_LNK";
				alarm.desc = "Link failure";
				alarm.failure_class = "ST_LNK";
			}

			alarm.clearDate = System.currentTimeMillis();
			alarm.status = "2";
			int result = object.SO_Tech_Alarm(alarm);

			if (result == Constant.SUCCESS) {
				BeanFactory.setLinkDownTechAlarm(null);
			}

			log.info("SO_LinkUp() done! <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_LinkUp() Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE that a tunnel went down
	 * 
	 * @return 0 : success
	 */
	public int send_TunnelDown(Tunnel tunnel) {
		try {
			log.info("SO_TunnelDown(" + tunnel.name() + ") starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_TunnelDown(tunnel.name());
			log.info("SO_TunnelDown(" + tunnel.name() + ") done! <" + result + ">");

			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_TunnelDown(" + tunnel.name() + ") Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE that a tunnel is up
	 * 
	 * @return 0 : success
	 */
	public int send_TunnelUp(Tunnel tunnel) {
		try {
			log.info("SO_TunnelUp(" + tunnel.name() + ") starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_TunnelUp(tunnel.name());
			log.info("SO_TunnelUp(" + tunnel.name() + ") done! <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_TunnelUp(" + tunnel.name() + ") Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE all the links are up and initial data passed. interface is ready to transmit data
	 * 
	 * @return 0 : success
	 */
	public int Data_Ready() {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_Data_Ready() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Data_Ready();
			log.info("SO_Data_Ready() done! <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_Data_Ready() Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * pass a technical alarm to OIE
	 * 
	 * @param alarm
	 *            Tech_Alarm_ST, a technical alarm
	 * @return 0 : success
	 */
	public int send_Technical_Alarm(final Tech_Alarm_ST alarm) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_Tech_Alarm() Starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Tech_Alarm(alarm);
			log.info("SO_Tech_Alarm() done! <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_Tech_Alarm() failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * send a reading alarm to OIE
	 * 
	 * @param alarm
	 *            Reading_Alarm_ST, a reading alarm
	 * @return 0 : success
	 */
	public int send_Reading_Alarm(final Reading_Alarm_ST alarm) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_Reading_Alarm() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Reading_Alarm(alarm);
			log.info("SO_Reading_Alarm() done! (" + result + ")");
			return result;
		} catch (final Exception ex) {
			String errMsg = "send_Reading_Alarm() Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Send a traffic alert to OIE
	 * 
	 * @param alert
	 *            Traffic_Alert_ST, a traffic alert
	 * @return 0 : success
	 */
	public int send_Traffic_Alert(final Traffic_Alert_ST alert) {
		try {
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Traffic_Alert(alert);
			log.info("SO_Traffic_Alert() done! (" + result + ")");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_Traffic_Alert() Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE the fowllowing equipment status has been updated. refresh and handle new status of this particular
	 * equipment
	 * 
	 * @param equipIds
	 *            Equipment IDs
	 * @return 0 : success
	 */
	public int refresh_GIS(final String[] equipIds) {
		try {
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Equipment_Refresh(equipIds);

			log.info("SO_Equipment_Refresh() " + Arrays.toString(equipIds) + " refreshed on GIS! (" + result + ")");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_Equipment_Refresh() failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Send traffic measurement to OIE
	 * 
	 * @param tmlist
	 *            the list of traffic measure
	 * @return 0 : success
	 */
	public int send_Traffic_Measure(final STTrafficMeasure[] tmlist) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_Traffic_Measure() Starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Traffic_Measure(tmlist);
			log.info("SO_Traffic_Measure() done! (" + result + ")");
			return result;
		} catch (final Exception ex) {
			String errMsg = "sendTrafficMeasure() Failed";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMS_Message_Status(final String equipID, final String msg) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_VMS_Message() Starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_VMS_Message(equipID, msg);
			log.info("SO_VMS_Message() done (" + result + ")");
			return result;
		} catch (final Exception ex) {
			String errMsg = "send_VMS_Message_Status() failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	public int sendRemoteCtrlRes(final String execID, final int stepNum, final int res) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_RemoteCtrl_Resp() Starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_RemoteCtrl_Resp(execID, stepNum, res);
			log.info("SO_RemoteCtrl_Resp() end <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_RemoteCtrl_Resp() Failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}
	
	public int send_Update_System_Setting(final String name, final String value) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_RemoteCtrl_Resp() Starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_Update_System_Setting(name, value);
			log.info("send_Update_System_Setting() end <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "send_Update_System_Setting() Failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	public int send_Tech_Alarm_Pending(final Tech_Alarm_ST[] alarmList) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_TechAlarm_Pending() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_TechAlarm_Pending(alarmList);
			log.info("SO_TechAlarm_Pending() done <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_TechAlarm_Pending() Failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}

	}

	public int send_Reading_Alarm_Pending(final Reading_Alarm_ST[] alarmList) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_ReadingAlarm_Pending() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_ReadingAlarm_Pending(alarmList);
			log.info("SO_ReadingAlarm_Pending() done <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_ReadingAlarm_Pending() Failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}

	}

	public int send_Traffic_Alert_Pending(final Traffic_Alert_ST[] alertList) {
		try {
			// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("SO_TrafficAlert_Pending() starting...");
			final ST_OI_Interface object = ServiceLocator.getInstance().getST_OI_Interface();
			final int result = object.SO_TrafficAlert_Pending(alertList);
			log.info("SO_TrafficAlert_Pending() done <" + result + ">");
			return result;
		} catch (final Exception ex) {
			String errMsg = "SO_TrafficAlert_Pending() Failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}

	}

}