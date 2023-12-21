package itransport.oim.intf.st.corba.client;

import itransport.ST_VMS_Type;
import itransport.oim.intf.st.schedule.LinkRecoveryTask;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.Recorder;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.intf.st.util.STUtil;
import itransport.oim.intf.st.util.ServiceLocator;
import itransport.oim.intf.st.util.helper.EquipControlHelper;
import itransport.utils.exception.ServiceLocatorException;
import itransport.utils.run.Runn;
import itransportITPMS.ActionPlanDataHolder;
import itransportITPMS.EquipStatusDataSeqHolder;
import itransportITPMS.IncidentData;
import itransportITPMS.IncidentDataHolder;
import itransportITPMS.IncidentDataSeqHolder;
import itransportITPMS.LabelData;
import itransportITPMS.PlantReadingDataSeqHolder;
import itransportITPMS.PredefPlanData;
import itransportITPMS.PredefPlanDataSeqHolder;
import itransportITPMS.RemoteCtrlData;
import itransportITPMS.RemoteCtrlDataSeqHolder;
import itransportITPMS.TrafficMeasureDataSeqHolder;
import itransportITPMS.VMSMsgData;
import itransportITPMS.VMSMsgDataSeqHolder;
import itransportITPMS.cvRBBI_RecMsg;
import itransportITPMS.cvRBBI_RecMsgSeqHelper;
import itransportITPMS.itransport_ITPMS_Interface;
import itransportITPMS.longSeqHolder;

import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;
import org.omg.CORBA.StringHolder;

/**
 * <p>
 * Title: STITClient
 * </p>
 * <p>
 * Description: Interface client, communicate with the server on the Stub
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class STClient {
	/**
	 * Interface client session id which is assigned by Stub
	 */
	public static int sessionID = -1;
	private static Logger log = Logger.getLogger(STClient.class);

	public boolean isConnected() {
		return (sessionID != -1);
	}

	/**
	 * Interface client try to login server which is on the Stub
	 * 
	 * @return 0: Success 1: Fail
	 */
	public synchronized int login() {
		if (STUtil.isST_NameServer_Status()) {
			long start = System.currentTimeMillis();
			try {
				final String userName = STProperties.getSTInterfaceUserName();
				final String password = STProperties.getSTInterfacePassword();
				ServiceLocator.getInstance().clear();

				log.info("login() starting... " + Recorder.getRecord(userName, password));
				final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();

				sessionID = object.ITPT_ST_Login(userName, password);

				// Link recovery
				Runn.run(new LinkRecoveryTask());
				log.info("login() finished!(sessionID:" + sessionID + ") - executed in "
						+ (System.currentTimeMillis() - start) + "ms");

				return Constant.SUCCESS;
			} catch (OBJECT_NOT_EXIST ex) {
				log.error("login() Failed :" + ex.getMessage() + " - executed in "
						+ (System.currentTimeMillis() - start) + "ms");
				return Constant.FAILURE;

			} catch (final Exception ex) {
				log.error("login() Failed" + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start)
						+ "ms", ex);
				return Constant.FAILURE;
			}
		} else {
			log.info("Connection to ST Nameservice not ready. Login failed");
			return Constant.FAILURE;
		}
	}

	/**
	 * Interface client try to logout from ST server
	 */
	public synchronized void logout() {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_Logout() starting...");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			if (sessionID == -1) {
				log.info("ITPT_ST_Logout() failed, Invalid Session ID!");
			} else {
				object.ITPT_ST_Logout(sessionID);
				log.info("ITPT_ST_Logout() done!(sessionID:" + sessionID + ") - executed in "
						+ (System.currentTimeMillis() - start) + "ms");
			}
		} catch (final Exception ex) {
			log.error("ITPT_ST_Logout() failed : " + ex.getMessage() + " - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
		}
		resetSessionID();
	}

	/**
	 * reset the client session ID. After logout successfully, the previous session ID should be destroyed
	 */
	public synchronized void resetSessionID() {
		sessionID = -1;
	}

	/**
	 * 
	 * @return
	 */
	public int ping() {
		int result = Constant.FAILURE;
		long start = System.currentTimeMillis();
		try {
			if (sessionID == -1) {
				if (login() == Constant.FAILURE) {
					return Constant.FAILURE;
				}

			}
			log.info("ITPT_ST_Ping() starting...! Session ID: " + sessionID);
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			result = object.ITPT_ST_Ping(sessionID);
			log.info("ITPT_ST_Ping(" + sessionID + ") finished! <" + result + ">" + " - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
		} catch (final ServiceLocatorException ex) {
			log.error("ITPT_ST_Ping() failed, IT-ST Link Down" + ex.getMessage() + " - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
		} catch (final OBJECT_NOT_EXIST ex) {
			log.error("ITPT_ST_Ping() failed, IT-ST Link Down" + ex.getMessage() + " - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
		} catch (final Exception ex) {
			log.error(
					"ITPT_ST_Ping() failed, IT-ST Link Down" + ex.getMessage() + " - executed in "
							+ (System.currentTimeMillis() - start) + "ms", ex);
		}
		if (result != Constant.SUCCESS) {
			if (isConnected())
				logout();
		}
		return result;
	}

	/**
	 * Send current i-Transport runing mode to Stub
	 * 
	 * @param sessionID
	 *            Interface client session id
	 * @param mode
	 *            current running mode
	 * @return 0:Platform, 1:Fallback
	 */
	public long sendCtrlMode(final short mode) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_Ctrl_Mode() starting... (sessionID: " + sessionID + ", Mode: " + mode + ")");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_Ctrl_Mode(sessionID, mode);
			log.info("ITPT_ST_Ctrl_Mode() finished! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			log.error(
					"ITPT_ST_Ctrl_Mode() failed : " + ex.getMessage() + " - executed in "
							+ (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	private long process_Latest_Date(final int action, Tunnel tunnel, Date date) {

		final Calendar cal = Calendar.getInstance();
		final long currentDate = cal.getTime().getTime();
		cal.add(Calendar.DATE, -7);
		final long startDate = cal.getTime().getTime();
		try {
			final long latestDate = BeanFactory.getDBProcesser().getLatestDate(action, tunnel, date);
			if (currentDate > latestDate) {
				if (startDate > latestDate) { // date in the DB > 7 days, get 7 days data only
					return startDate;
				} else { //
					return latestDate;
				}
			}
		} catch (final SQLException e) {
			log.info("[ExternalProcessor] process_Latest_Date() error!", e);
		}
		return currentDate;
	}

	/**
	 * Request all past traffic measure data from ST Historical database will be updatad only
	 * 
	 * @return 0: success
	 */
	public int get_Past_TrafficMeasure(Date date) {
		long start = System.currentTimeMillis();
		try {

			final TrafficMeasureDataSeqHolder tmlist = new TrafficMeasureDataSeqHolder();
			final long startDT = process_Latest_Date(Constant.PAST_TRAFFIC_MEASURE, null, date);

			final long endDT = System.currentTimeMillis();
			log.info("ITPT_ST_PastTrafficMeasure_Get() starting...,  period from " + STUtil.formatTime(startDT) + "to "
					+ STUtil.formatTime(endDT));
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();

			long startITPMS = System.currentTimeMillis();
			final int result = object.ITPT_ST_PastTrafficMeasure_Get(sessionID, startDT, endDT, tmlist);
			log.info("ITPT_ST_PastTrafficMeasure_Get() ITPMS call finished! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - startITPMS) + "ms");

			if (tmlist.value.length > 0) {
				BeanFactory.getDBProcesser().saveHIST(tmlist.value, Constant.INTERVAL_ONE_MIN);
			}

			log.info("ITPT_ST_PastTrafficMeasure_Get() finished! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PastTrafficMeasure_Get() Failed :";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Request all past equipment status from ST Historical database will be updatad only
	 * 
	 * @return 0: success
	 */
	public int get_Past_Equipment_Status(final Tunnel tunnel, Date date) {
		long start = System.currentTimeMillis();
		try {
			final EquipStatusDataSeqHolder statusList = new EquipStatusDataSeqHolder();
			final long startTime = process_Latest_Date(Constant.PAST_EQUIP_STATUS, tunnel, date);
			final long endTime = System.currentTimeMillis();

			log.info("ITPT_ST_PastStatusChange_Get() starting...,  period from " + STUtil.formatTime(startTime) + "to "
					+ STUtil.formatTime(endTime));

			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			long startITPMS = System.currentTimeMillis();
			final int result = object.ITPT_ST_PastStatusChange_Get(sessionID, startTime, endTime, tunnel.getID(),
					statusList);
			log.info("ITPT_ST_PastStatusChange_Get() ITPMS call finished!(" + result + ")- executed in "
					+ (System.currentTimeMillis() - startITPMS) + "ms");

			if (statusList.value.length > 0) {
				BeanFactory.getDBProcesser().saveHIST(statusList.value);
			}
			log.info("ITPT_ST_PastStatusChange_Get() finished!(" + result + ")- executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PastStatusChange_Get() Failed !";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Request all past plant reading data from ST Historical database will be updatad only
	 * 
	 * @return 0: success
	 */
	public int get_Past_PlantReading(final Tunnel tunnel, Date date) {
		long start = System.currentTimeMillis();
		try {
			final PlantReadingDataSeqHolder readingList = new PlantReadingDataSeqHolder();
			final long startTime = process_Latest_Date(Constant.PAST_PLANT_READING, tunnel, date);
			final long endTime = System.currentTimeMillis();
			log.info("ITPT_ST_PastPlantReading_Get() starting...,  period from " + STUtil.formatTime(startTime) + "to "
					+ STUtil.formatTime(endTime));

			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();

			long startITPMS = System.currentTimeMillis();
			final int result = object.ITPT_ST_PastPlantReading_Get(sessionID, startTime, endTime, tunnel.getID(),
					readingList);
			log.info("ITPT_ST_PastPlantReading_Get() ITPMS call done! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - startITPMS) + "ms");

			if (readingList.value.length > 0) {
				BeanFactory.getDBProcesser().saveHIST(readingList.value);
			}
			log.info("ITPT_ST_PastPlantReading_Get() done! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PastPlantReading_Get() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Send an IR data to Stub
	 * 
	 * @param _ir
	 *            IncidentData
	 * @return incidentID
	 */
	public int send_Incident_Record(final IncidentData _ir) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_IR() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final IncidentDataHolder holder = new IncidentDataHolder(_ir);
			final int result = object.ITPT_ST_IR(sessionID, holder);

			log.info("ITPT_ST_IR() done! (" + result + ") - " + Recorder.getIRecord(sessionID, _ir) + " - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return holder.value.stIncidentID;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_IR() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * to get IR list only used in fallback control mode
	 * 
	 * @return Hashtable
	 */
	public int send_IR_Get_List(IncidentDataSeqHolder holder) {
		long start = System.currentTimeMillis();
		int result = Constant.FAILURE;
		try {
			log.info("ITPT_ST_IR_GetList() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			result = object.ITPT_ST_IR_GetList(sessionID, holder);
			log.info("ITPT_ST_IR_GetList() Session ID: " + sessionID + "," + Recorder.getIncidentList(holder.value)
					+ " - executed in " + (System.currentTimeMillis() - start) + "ms");

		} catch (final Exception ex) {
			String errMsg = "[ITPT_ST_IR_GetList() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
		}
		return result;
	}

	/**
	 * Send an IR finished information to Stub
	 * 
	 * @param stIncidentID
	 *            int
	 * @return 0: success
	 */
	public int send_IR_Finished(final int stIncidentID) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_IR_Finished() starting... <stIncidentID: " + stIncidentID + ", Session ID: " + sessionID
					+ ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_IR_Finished(sessionID, stIncidentID);
			log.info("ITPT_ST_IR_Finished() finished! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "send_IR_Finished() failed!";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * 
	 * @param classID
	 * @param ctrlDetail
	 * @param sequenceID
	 * @return
	 */
	public int send_Remote_Control(final String execID, final String[] classIDList, final RemoteCtrlData[] rcDataList,
			final longSeqHolder retList) {
		long start = System.currentTimeMillis();
		try {
			int result;
			log.info("ITPT_ST_RemoteControl() starting...  len = " + rcDataList.length
					+ Recorder.getRemoteControlRecord(execID, rcDataList));
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final RemoteCtrlDataSeqHolder holder = new RemoteCtrlDataSeqHolder(rcDataList);
			//====================================================================================================
			result = object.ITPT_ST_RemoteControl(sessionID, execID, classIDList, holder, retList);
			//result = Constant.FAILURE;
			//retList.value = new int[0];
			//====================================================================================================
			if (result == Constant.SUCCESS) {
				if (rcDataList[0].cmdCode.equalsIgnoreCase(Constant.CC_GET_REC_MSG)) {
					final RemoteCtrlData[] rcList = holder.value;
					for (int i = 0; i < rcList.length; i++) {
						final RemoteCtrlData rc = rcList[i];
						
						final cvRBBI_RecMsg[] ibms = cvRBBI_RecMsgSeqHelper.extract(rc.cmdValue);
						BeanFactory.getDBProcesser().updateRBBI_RecMsgGIS(ibms, rc.equipID);
					}
				}
			}
			log.info("ITPT_ST_RemoteControl() done! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_RemoteControl() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Remote_Control(final String execID, final String[] equipIDList, final String[] cmdCodeList,
			final String[] ctrlValueList, final longSeqHolder retList) {

		try {
			final String[] classIDList = new String[equipIDList.length];
			final RemoteCtrlData[] rcDataList = new RemoteCtrlData[equipIDList.length];

			for (int index = 0; index < equipIDList.length; index++) {
				final String cmdCode = cmdCodeList[index];
				final String equipID = equipIDList[index];
				final String ctrlValue = ctrlValueList[index];
				final String classid = EquipControlHelper.getClassID(equipID);
				final RemoteCtrlData rcData = EquipControlHelper.createRemoteCtrlData(classid, equipID, cmdCode,
						ctrlValue);
				classIDList[index] = classid;
				rcDataList[index] = rcData;
			}

			return send_Remote_Control(execID, classIDList, rcDataList, retList);
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_RemoteControl() failed!";
			log.error(errMsg, ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Upadte all labels of a particaular configurable IR label category
	 * 
	 * @param labelCategory
	 *            Category of IR label
	 * @param labelData
	 *            the whole sequence og label under category
	 * @return 0: success
	 */
	public int send_IR_Label_Update(final short labelCategory, final LabelData[] labelData) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_IR_Label_Update() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_IR_Label_Update(sessionID, labelCategory, labelData);
			log.info("ITPT_ST_IR_Label_Update() finished!<" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_IR_Label_Update() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * acknowlege a traffic alert
	 * 
	 * @param alertID
	 *            String
	 * @return 0: success
	 */
	public int send_Traffic_Alert_Ack(final String alertID) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_Alert_Ack() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_Alert_Ack(sessionID, alertID);
			log.info("ITPT_ST_Alert_Ack() finished!<" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_Alert_Ack() failed!";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * acknowlege a Technical alarm
	 * 
	 * @param equipmentID
	 *            String, ID equipment which the alarm refer
	 * @param failureClass
	 *            String
	 * @param alarmCode
	 *            the alarm code to identify the type of alarm
	 * @return 0: success
	 */
	public int send_Technical_Alarm_Ack(final String equipmentID, final String failureClass, final String alarmCode) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_Tech_Alarm_Ack() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_Tech_Alarm_Ack(sessionID, equipmentID, failureClass, alarmCode);
			log.info("ITPT_ST_Tech_Alarm_Ack() finished! (" + result + ")- executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_Tech_Alarm_Ack() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * acknowlege a reading alarm
	 * 
	 * @param equipmentID
	 *            String, ID equipment which the alarm refer
	 * @param failureClass
	 *            String
	 * @param alarmCode
	 *            the alarm code to identify the type of alarm
	 * @return 0: success
	 */
	public int send_Reading_Alarm_Ack(final String equipmentID, final String failureClass, final String alarmCode) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_Reading_Alarm_Ack() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_Reading_Alarm_Ack(sessionID, equipmentID, failureClass, alarmCode);
			log.info("ITPT_ST_Reading_Alarm_Ack() finished!(" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_Reading_Alarm_Ack() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * send to set tagging mode of equipment
	 * 
	 * @param equipmentID
	 *            String
	 * @param mode
	 *            new tagging mode
	 * @return 0: success
	 */
	public int send_Tagging_Control(final String equipmentID, final String mode) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_Tagging() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_Tagging(sessionID, equipmentID, mode);
			log.info("ITPT_ST_Tagging() finished (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_Tagging() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * request an action plan from stub
	 * 
	 * @param stincidentID
	 *            int
	 * @param apData
	 *            action plan generated by Stub
	 * @return result and new action plan
	 */
	public int send_AP_Request(final int stincidentID, final ActionPlanDataHolder apData) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_AP_Request() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_AP_Request(sessionID, stincidentID, apData);
			log.info("ITPT_ST_AP_Request() done! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_AP_Request() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * insert a predefined plan
	 * 
	 * @param pp
	 *            the predefined plan
	 * @return result and predefined value
	 */
	public int send_PP_Insert(final PredefPlanData pp) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_PP_Insert() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final org.omg.CORBA.IntHolder holder = new org.omg.CORBA.IntHolder();

			final int result = object.ITPT_ST_PP_Insert(sessionID, pp, holder);
			final int ppID = holder.value;
			pp.ppID = ppID;
			log.info("ITPT_ST_PP_Insert() finished! " + "(Plan ID: " + ppID + ")  <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PP_Insert() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * 
	 * @param planID
	 * @param pp
	 * @return
	 */
	public int send_PP_Update(final PredefPlanData pp) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_PP_Update() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_PP_Update(sessionID, pp);
			log.info("ITPT_ST_PP_Update() done! <" + result + "> - executed in " + (System.currentTimeMillis() - start)
					+ "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PP_Update() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * delete a predefined plan
	 * 
	 * @param stPlanID
	 *            int
	 * @return 0 : Success
	 */
	public int send_PP_Delete(final int stPlanID) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_PP_Delete() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_PP_Delete(sessionID, stPlanID);
			log.info("ITPT_ST_PP_Delete() done! <" + result + "> - executed in " + (System.currentTimeMillis() - start)
					+ "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PP_Delete() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_PP_GetList(final PredefPlanDataSeqHolder ppList) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_PP_GetList() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_PP_GetList(sessionID, ppList);

			log.info("ITPT_ST_PP_GetList() done! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_PP_GetList() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSCate_Insert(final short categoryID, final String categoryName) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_VMSCate_Insert() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_VMSCate_Insert(sessionID, categoryID, categoryName);
			log.info("ITPT_ST_VMSCate_Insert() done! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_VMSCate_Insert() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSCate_Update(final short categoryID, final String categoryName) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_VMSCate_Update() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_VMSCate_Update(sessionID, categoryID, categoryName);
			log.info("ITPT_ST_VMSCate_Update() done! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_VMSCate_Update() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSCate_Delete(final short categoryID) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_VMSCate_Delete() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_VMSCate_Delete(sessionID, categoryID);
			log.info("ITPT_ST_VMSCate_Delete() done! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_VMSCate_Delete() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSLibrary_Update(final ST_VMS_Type vmsType, final short categoryID, final short ewayCode,
			final VMSMsgData[] msgList) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_VMSLibrary_Update() starting! [" + msgList.length + "] "
					+ Recorder.getVMSLibraryF2P(msgList));
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_VMSLibrary_Update(sessionID, categoryID, Constant.getVMSPreffix(vmsType),
					"" + ewayCode, msgList);
			log.info("ITPT_ST_VMSLibrary_Update() done!<" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;
		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_VMSLibrary_Update() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSLibrary_Get(final ST_VMS_Type vmsType, final short categoryID, final short ewayCode,
			VMSMsgDataSeqHolder holder) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_VMSLibrary_Get() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_VMSLibrary_Get(sessionID, categoryID, Constant.getVMSPreffix(vmsType), ""
					+ ewayCode, holder);
			log.info("ITPT_ST_VMSLibrary_Get() done! <" + result + "> - executed in "
					+ (System.currentTimeMillis() - start) + "ms " + Recorder.getVMSLibraryF2P(holder.value));
			return result;

		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_VMSLibrary_Get() Failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
		}
		return Constant.FAILURE;
	}

	public int send_VMSLibrary_GetUpdate(VMSMsgDataSeqHolder holder) {
		long start = System.currentTimeMillis();
		try {
			log.info("ITPT_ST_VMSLibrary_GetUpdate() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_VMSLibrary_GetUpdate(sessionID, holder);
			log.info("ITPT_ST_VMSLibrary_GetUpdate() finished! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;

		} catch (final Exception ex) {
			String errMsg = "ITPT_ST_VMSLibrary_GetUpdate() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

	public int send_SystemSettings_Get(String configParamName, StringHolder configParamValue) {
		long start = System.currentTimeMillis();
		try {
			log.info("send_SystemSettings_Get() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_SystemSettings_Get(sessionID, configParamName, configParamValue);
			log.info("send_SystemSettings_Get() finished! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;

		} catch (final Exception ex) {
			String errMsg = "send_SystemSettings_Get() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			configParamValue.value = "";
			return Constant.FAILURE;
		}
	}

	public int send_SystemSettings_Set(String configParamName, String configParamValue) {
		long start = System.currentTimeMillis();
		try {
			log.info("send_SystemSettings_Set() starting...  <Session ID: " + sessionID + ">");
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int result = object.ITPT_ST_SystemSettings_Set(sessionID, configParamName, configParamValue);
			log.info("send_SystemSettings_Set() finished! (" + result + ") - executed in "
					+ (System.currentTimeMillis() - start) + "ms");
			return result;

		} catch (final Exception ex) {
			String errMsg = "send_SystemSettings_Set() failed: ";
			log.error(errMsg + ex.getMessage() + " - executed in " + (System.currentTimeMillis() - start) + "ms", ex);
			return Constant.FAILURE;
		}
	}

}
