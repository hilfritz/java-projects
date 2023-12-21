package itransportEA.oim.intf.ea.corba.server;

import java.util.Date;

import org.apache.log4j.Logger;

import itransport.oim.eaintf.corba.OI_EA_InterfacePOA;
import itransportEA.VMSMsgDataSeqHolder;
import itransportEA.oim.intf.ea.EAInterface;
import itransportEA.oim.intf.ea.buffer.TravelTimeManager;
import itransportEA.oim.intf.ea.corba.client.EAClient;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.EAUtil;

/**
 * <p>
 * Title: ITOIEServer
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class OIEServer extends OI_EA_InterfacePOA {

	private final EAClient _client = BeanFactory.getEAITClient();
	private final TravelTimeManager manager = BeanFactory.getTravelTimeManager();

	private static Logger logger = Logger.getLogger(OIEServer.class);

	/**
	 * <pre>
	 *   long OI_EA_VMSDisplayAll_Poll (in string systemID,
	 * 	        out itransportEA.VMSMsgDataSeq msgList);
	 *        raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSDisplayAll_Poll(java.lang.String systemID, itransportEA.VMSMsgDataSeqHolder msgList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_IT_VMSDisplayAll_Poll() skipped, EA link is down.");
				return Constant.FAILURE;
			}

			logger.info("OI_IT_VMSDisplayAll_Poll() starting... systemID=" + systemID + ", msgList.length="
					+ msgList.value.length);
			int result = _client.send_VMSDisplayAll_Poll(systemID, msgList);
			logger.info("OI_IT_VMSDisplayAll_Poll() finished! <" + result + ">");
			return result;

		} catch (Exception e) {
			logger.error("OI_IT_VMSDisplayAll_Poll() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_Shutdown_Signal (in long long shutdowndateTime, in short status)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_Shutdown_Signal(long shutdowndateTime, short status) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_Shutdown_Signal() skipped, EA link is down.");
				return Constant.FAILURE;
			}

			logger.info("OI_IT_Shutdown_Signal() starting... shutdowndateTime=" + new Date(shutdowndateTime)
					+ ", status=" + status);
			int result = _client.send_Shutdown_Signal();
			logger.info("OI_IT_Shutdown_Signal() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_Shutdown_Signal() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_DefaultVMSMessage (in string equipmentID,
	 * 	     in itransportEA.VMSMsgData msg)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_DefaultVMSMessage(java.lang.String equipmentID, itransportEA.VMSMsgData msg) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_DefaultVMSMessage() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_DefaultVMSMessage() starting... equipmentID=" + equipmentID + ", msg="
					+ msg.toString().replace("\n", ""));
			int result = _client.send_DefaultVMSMessage(equipmentID, msg);
			logger.info("OI_IT_DefaultVMSMessage() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_DefaultVMSMessage() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_PastTrafficAlert_Get (in long long startTime,
	 * 	        in long long endTime,
	 * 	        out itransportEA.TrafficAlertDataSeq alertList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PastTrafficAlert_Get(long startTime, long endTime,
			itransportEA.TrafficAlertDataSeqHolder alertList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PastTrafficAlert_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PastTrafficAlert_Get() starting... startTime=" + new Date(startTime) + ", endTime="
					+ new Date(endTime));
			int result = _client.send_PastTrafficAlert_Get(startTime, endTime, alertList);
			logger.info("OI_IT_PastTrafficAlert_Get() finished! <" + result + "> alertList.length="
					+ alertList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PastTrafficAlert_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_PastTechAlarm_Get (in string systemID, in long long startTime,
	 * 	     in long long endTime,
	 * 	     out itransportEA.TechAlarmDataSeq alarmList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PastTechAlarm_Get(java.lang.String systemID, long startTime, long endTime,
			itransportEA.TechAlarmDataSeqHolder alarmList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PastTechAlarm_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PastTechAlarm_Get() starting... systemID=" + systemID + ", startTime="
					+ new Date(startTime) + ", endTime=" + new Date(endTime));
			int result = _client.send_PastTechAlarm_Get(systemID, startTime, endTime, alarmList);
			logger.info(
					"OI_IT_PastTechAlarm_Get() finished! <" + result + "> alarmList.length=" + alarmList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PastTechAlarm_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_GLIDEDet_Volume_Set (in itransportEA.GLIDEDetVolumeDataSeq glideDetVolumeDataList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_GLIDEDet_Volume_Set(itransportEA.GLIDEDetVolumeData[] glideDetVolumeDataList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_GLIDEDet_Volume_Set() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_GLIDEArm_Volume_Set() starting... glideDetVolumeDataList.length="
					+ glideDetVolumeDataList.length);
			if (glideDetVolumeDataList == null || glideDetVolumeDataList.length == 0) {
				logger.warn("No GLIDEDet_Volume to send to EA");
			} else {
				int result = _client.send_GLIDEDet_Volume_Set(glideDetVolumeDataList);
				logger.info("OI_IT_GLIDEDet_Volume_Set() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_GLIDEDet_Volume_Set() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_CycleTime_Set (in itransportEA.SMStructSeq smStructList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_CycleTime_Set(itransportEA.SMStruct[] smStructList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_CycleTime_Set() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_CycleTime_Set() starting... smStructList.length=" + smStructList.length);
			if (smStructList == null || smStructList.length == 0) {
				logger.warn("No CycleTime to set in EA");
			} else {
				int result = _client.send_CycleTime_Set(smStructList);
				logger.info("OI_IT_CycleTime_Set() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_CycleTime_Set() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_PhaseTime_Changes (in itransportEA.SitePhaseStatusStructSeq sitePhaseStatusStructList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PhaseTime_Changes(itransportEA.SitePhaseStatusStruct[] sitePhaseStatusStructList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PhaseTime_Changes() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PhaseTime_Changes() starting... sitePhaseStatusStructList.length="
					+ sitePhaseStatusStructList.length);
			if (sitePhaseStatusStructList == null || sitePhaseStatusStructList.length == 0) {
				logger.warn("No PhaseTime to change in EA");
			} else {
				if (logger.isDebugEnabled()) {
					for (int i = 0; i < sitePhaseStatusStructList.length; i++) {
						logger.debug("OI_IT_PhaseTime_Changes() item_no = " + i + "["
								+ sitePhaseStatusStructList[i].toString() + "]");
					}
				}
				int result = _client.send_PhaseTime_Changes(sitePhaseStatusStructList);
				logger.info("OI_IT_PhaseTime_Changes() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_PhaseTime_Changes() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_SitePlan_Change (in itransportEA.SitePlanStatusStructSeq sitePlanStatusStructList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_SitePlan_Change(itransportEA.SitePlanStatusStruct[] sitePlanStatusStructList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_SitePlan_Change() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_SitePlan_Change() starting... sitePlanStatusStructList.length="
					+ sitePlanStatusStructList.length);
			if (sitePlanStatusStructList == null || sitePlanStatusStructList.length == 0) {
				logger.warn("No SitePlan to change in EA");
			} else {
				int result = _client.send_SitePlan_Change(sitePlanStatusStructList);
				logger.info("OI_IT_SitePlan_Change() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_SitePlan_Change() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_SitePlan_Set (in itransportEA.SplitPlanStructSeq splitPlanStructList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_SitePlan_Set(itransportEA.SplitPlanStruct[] splitPlanStructList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_SitePlan_Set() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_SitePlan_Set() starting... splitPlanStructList.length=" + splitPlanStructList.length);
			if (splitPlanStructList == null || splitPlanStructList.length == 0) {
				logger.warn("No SitePlan to set in EA");
			} else {
				int result = _client.send_SitePlan_Set(splitPlanStructList);
				logger.info("OI_IT_SitePlan_Set() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_SitePlan_Set() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_TravelTime_Update (in itransportEA.TravelTimeDataSeq ttList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_TravelTime_Update(itransportEA.TravelTimeData[] ttList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_TravelTime_Update() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_TravelTime_Update() starting... ttList.length=" + ttList.length);
			if (ttList == null || ttList.length == 0) {
				logger.warn("No TravelTime to update in EA");
			} else {
				manager.add(ttList);
				logger.info("OI_IT_TravelTime_Update() added to buffer! buffer size=" + manager.getBuffer().size());
				return Constant.SUCCESS;
			}
		} catch (Exception e) {
			logger.error("OI_IT_TravelTime_Update() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_IR_SetList (in itransportEA.IncidentDataSeq irList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_IR_SetList(itransportEA.IncidentData[] irList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_IR_SetList() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_IR_SetList() starting... irList.length=" + irList.length);
			if (irList == null || irList.length == 0) {
				logger.warn("No IR to set in EA");
			} else {
				int result = _client.send_IR_SetList(irList);
				logger.info("OI_IT_IR_SetList() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_IR_SetList() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_FusedLinkSpeed_Set (in itransportEA.FusedLinkSpeedDataSeq fusedLinkSpeedDataList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_FusedLinkSpeed_Set(itransportEA.FusedLinkSpeedData[] fusedLinkSpeedDataList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_FusedLinkSpeed_Set() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_FusedLinkSpeed_Set() starting... fusedLinkSpeedDataList.length="
					+ fusedLinkSpeedDataList.length);
			if (fusedLinkSpeedDataList == null || fusedLinkSpeedDataList.length == 0) {
				logger.warn("no FusedLinkSpeed to set!!!");
			} else {
				int result = _client.send_FusedLinkSpeed_Set(fusedLinkSpeedDataList);
				logger.info("OI_IT_FusedLinkSpeed_Set() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_FusedLinkSpeed_Set() Exception!", e);
		}
		return Constant.FAILURE;

	}

	/**
	 * <pre>
	 *   long OI_EA_AlertSnapshot_Get (in string alertID)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_AlertSnapshot_Get(java.lang.String alertID) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_AlertSnapshot_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_AlertSnapshot_Get() starting... alertID=" + alertID);
			int result = _client.send_AlertSnapshot_Get(alertID);
			logger.info("OI_IT_AlertSnapshot_Get() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_AlertSnapshot_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_PGSPastCarparkData_Get (in long long startTime,
	 * 	          in long long endTime)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PGSPastCarparkData_Get(long startTime, long endTime) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PGSPastCarparkData_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PGSPastCarparkData_Get() starting... startTime=" + new Date(startTime) + ", endTime="
					+ new Date(endTime));
			int result = _client.send_PGSPastCarparkData_Get(startTime, endTime);
			logger.info("OI_IT_PGSPastCarparkData_Get() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PGSPastCarparkData_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_PGSCarparkData_Get (in string carparkID,
	 * 	      out itransportEA.CMSInfoData carparkInfo)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PGSCarparkData_Get(java.lang.String carparkID, itransportEA.CMSInfoDataHolder carparkInfo) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PGSCarparkData_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PGSCarparkData_Get() starting... carparkID=" + carparkID);
			int result = _client.send_PGSCarparkData_Get(carparkID, carparkInfo);
			logger.info("OI_IT_PGSCarparkData_Get() finished! <" + result + "> carparkInfo="
					+ carparkInfo.value.toString().replace("\n", ""));
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PGSCarparkData_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_SystemSettings_Get (in string configParamName,
	 * 	      out string configParamValue)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_SystemSettings_Get(java.lang.String configParamName, org.omg.CORBA.StringHolder configParamValue) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_SystemSettings_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_SystemSettings_Get() starting... configParamName=" + configParamName);
			int result = _client.send_System_Setting_Get(configParamName, configParamValue);
			logger.info(
					"OI_IT_SystemSettings_Get() finished! <" + result + "> configParamValue=" + configParamValue.value);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_SystemSettings_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_SystemSettings_Set (in string configParamName,
	 * 	      in string configParamValue)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_SystemSettings_Set(java.lang.String configParamName, java.lang.String configParamValue) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_SystemSettings_Set() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_SystemSettings_Set() starting... configParamName=" + configParamName
					+ ", configParamValue=" + configParamValue);
			int result = _client.send_System_Setting_Set(configParamName, configParamValue);
			logger.info("OI_IT_SystemSettings_Set() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_SystemSettings_Set() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_PastTravelTime_Get (in long long startTime, in long long endTime,
	 * 	      out itransportEA.TravelTimeDataSeq ttList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PastTravelTime_Get(long startTime, long endTime, itransportEA.TravelTimeDataSeqHolder ttList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PastTravelTime_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PastTravelTime_Get() starting... startTime=" + new Date(startTime) + ", endTime="
					+ new Date(endTime));
			int result = _client.send_PastTravelTime_Get(startTime, endTime, ttList);
			logger.info("OI_IT_PastTravelTime_Get() finished! <" + result + "> ttList.length=" + ttList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PastTravelTime_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_TravelTime_Get (out itransportEA.TravelTimeDataSeq ttList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_TravelTime_Get(itransportEA.TravelTimeDataSeqHolder ttList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_TravelTime_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_TravelTime_Get() starting...");
			int result = _client.send_TravelTime_Get(ttList);
			logger.info("OI_IT_TravelTime_Get() finished! <" + result + "> ttList.length=" + ttList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_TravelTime_Get() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_PastTrafficMeasure_Get (in long long startTime,
	 * 	          in long long endTime)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PastTrafficMeasure_Get(long startTime, long endTime) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PastTrafficMeasure_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PastTrafficMeasure_Get() starting... startTime=" + new Date(startTime) + ", endTime="
					+ new Date(endTime));
			int result = _client.send_PastTrafficMeasure_Get(startTime, endTime);
			logger.info("OI_IT_PastTrafficMeasure_Get() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PastTrafficMeasure_Get() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_IR_Label_Update (in short labelCategory,
	 * 	   in itransportEA.LabelDataSeq labelDataList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_IR_Label_Update(short labelCategory, itransportEA.LabelData[] labelDataList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_IR_Label_Update() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_IR_Label_Update() starting... labelCategory=" + labelCategory + ", labelDataList.length="
					+ labelDataList.length);
			if (labelDataList == null || labelDataList.length == 0) {
				logger.warn("No IR Label to update in EA");
			} else {
				int result = _client.send_IR_Label_Update(labelCategory, labelDataList);
				logger.info("OI_IT_IR_Label_Update() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_IR_Label_Update() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_Tech_Alarm_Ack (in string systemID, in string alarmID)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_Tech_Alarm_Ack(java.lang.String systemID, java.lang.String alarmID) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_Tech_Alarm_Ack() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_Tech_Alarm_Ack()  starting... systemID=" + systemID + ", alarmID=" + alarmID);
			int result = _client.send_Technical_Alarm_Ack(systemID, alarmID);
			logger.info("OI_IT_Tech_Alarm_Ack() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_Tech_Alarm_Ack() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_Traffic_Alert_Ack (in string alertID, in short status)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_Traffic_Alert_Ack(java.lang.String alertID, short status) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_Traffic_Alert_Ack() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_Traffic_Alert_Ack()  starting... alertID=" + alertID + ", status=" + status);
			int result = _client.send_Traffic_Alert_Ack(alertID, status);
			logger.info("OI_IT_Traffic_Alert_Ack() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_Traffic_Alert_Ack() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_Tagging (in string equipmentID, in short mode)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_Tagging(java.lang.String equipmentID, short mode) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_Tagging() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_Tagging()  starting... equipmentID=" + equipmentID + ", mode=" + mode);
			int result = _client.send_Tagging_Control(equipmentID, mode);
			logger.info("OI_IT_Tagging() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_Tagging() Exception!", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * <pre>
	 *   long OI_EA_VMSMessage_Get (in string equipType, in string equipmentID,
	 * 	  out itransportEA.VMSMsgData msg)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSMessage_Get(java.lang.String equipType, java.lang.String equipmentID,
			itransportEA.VMSMsgDataHolder msg) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSMessage_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_VMSMessage_Get() starting... equipType=" + equipType + ", equipmentID=" + equipmentID);
			int result = _client.send_VMSMessage_Get(equipType, equipmentID, msg);
			logger.info(
					"OI_IT_VMSMessage_Get() finished! <" + result + "> msg=" + msg.value.toString().replace("\n", ""));
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_VMSMessage_Get() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_VMSLibrary_Set (in short categoryID, in string equipType,
	 * 	  in string corridorCode,
	 * 	  in itransportEA.VMSMsgDataSeq msgList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSLibrary_Set(short categoryID, java.lang.String equipType, java.lang.String corridorCode,
			itransportEA.VMSMsgData[] msgList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSLibrary_Set() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_VMSLibrary_Set() starting... categoryID=" + categoryID + ", equipType=" + equipType
					+ ", corridorCode=" + corridorCode + ", msgList.length=" + msgList.length);
			if (msgList == null || msgList.length == 0) {
				logger.warn("No VMSLibrary to set in EA");
			} else {
				int result = _client.send_VMSLibrary_Set(categoryID, equipType, corridorCode, msgList);
				logger.info("OI_IT_VMSLibrary_Set() finished! <" + result + ">");
				return result;
			}
		} catch (Exception e) {
			logger.error("OI_IT_VMSLibrary_Set() Exception!", e);
		}
		return Constant.FAILURE;
	}

	/**
	 * <pre>
	 *   long OI_EA_VMSLibrary_Get (in short categoryID, in string equipType,
	 * 	  in string corridorCode,
	 * 	  out itransportEA.VMSMsgDataSeq msgList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSLibrary_Get(short categoryID, java.lang.String equipType, java.lang.String corridorCode,
			itransportEA.VMSMsgDataSeqHolder msgList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSLibrary_Get() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_VMSLibrary_Get() starting... categoryID=" + categoryID + ", equipType=" + equipType
					+ ", corridorCode=" + corridorCode);
			int result = _client.send_VMSLibrary_Get(categoryID, equipType, corridorCode, msgList);
			logger.info("OI_IT_VMSLibrary_Get() finished! <" + result + "> msgList.length=" + msgList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_VMSLibrary_Get() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_VMSCate_Delete (in short categoryID)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSCate_Delete(short categoryID) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSCate_Delete() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_VMSCate_Delete() starting... categoryID=" + categoryID);
			int result = _client.send_VMSCate_Delete(categoryID);
			logger.info("OI_IT_VMSCate_Delete() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_VMSCate_Delete() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_VMSCate_Update (in short categoryID, in string categoryName)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSCate_Update(short categoryID, java.lang.String categoryName) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSCate_Update() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info(
					"OI_IT_VMSCate_Update() starting... categoryID=" + categoryID + ", categoryName=" + categoryName);
			int result = _client.send_VMSCate_Update(categoryID, categoryName);
			logger.info("OI_IT_VMSCate_Update() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.debug("OI_IT_VMSCate_Update() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_VMSCate_Insert (in short categoryID, in string categoryName)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_VMSCate_Insert(short categoryID, java.lang.String categoryName) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSCate_Insert() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info(
					"OI_IT_VMSCate_Insert() starting... categoryID=" + categoryID + ", categoryName=" + categoryName);
			int result = _client.send_VMSCate_Insert(categoryID, categoryName);
			logger.info("OI_IT_VMSCate_Insert() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_VMSCate_Insert() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_PP_GetList (out itransportEA.PredefPlanDataSeq ppList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PP_GetList(itransportEA.PredefPlanDataSeqHolder ppList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PP_GetList() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PP_GetList() starting...");
			int result = _client.send_PP_GetList(ppList);
			logger.info("OI_IT_PP_GetList() finished! <" + result + "> ppList.length=" + ppList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PP_GetList() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_PP_Delete (in long eaPlanID)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PP_Delete(int eaPlanID) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PP_Delete() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PP_Delete() starting... eaPlanID=" + eaPlanID);
			int result = _client.send_PP_Delete(eaPlanID);
			logger.info("OI_IT_PP_Delete() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PP_Delete() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_PP_Update (in itransportEA.PredefPlanData pp)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PP_Update(itransportEA.PredefPlanData pp) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PP_Update() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PP_Update() starting... pp=" + pp.toString().replace("\n", ""));
			int result = _client.send_PP_Update(pp);
			logger.info("OI_IT_PP_Update() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PP_Update() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_PP_Insert (in itransportEA.PredefPlanData pp, out long eaPlanID)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_PP_Insert(itransportEA.PredefPlanData pp, org.omg.CORBA.IntHolder eaPlanID) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_PP_Insert() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_PP_Insert() starting... pp=" + pp.toString().replace("\n", ""));
			int result = _client.send_PP_Insert(pp, eaPlanID);
			logger.info("OI_IT_PP_Insert() finished! <" + result + ">, eaPlanID=" + eaPlanID.value);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_PP_Insert() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_RemoteControl (in string systemID, in string execID,
	 * 	 in string cmdID,
	 * 	 in itransportEA.RemoteCtrlData ctrlDetail)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_RemoteControl(java.lang.String systemID, java.lang.String execID, java.lang.String cmdID,
			itransportEA.RemoteCtrlData ctrlDetail) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_RemoteControl() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_RemoteControl() starting... systemID=" + systemID + ", execID=" + execID + ", cmdID="
					+ cmdID + ", ctrlDetail=" + ctrlDetail.toString().replace("\n", ""));
			int result = _client.send_Remote_Control(systemID, execID, cmdID, ctrlDetail);
			logger.info("OI_IT_RemoteControl() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_RemoteControl() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_Equip_StatusAll_Poll (in string systemID,
	 * 	        out itransportEA.EquipStatusDataSeq statusList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_Equip_StatusAll_Poll(java.lang.String systemID, itransportEA.EquipStatusDataSeqHolder statusList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_Equip_StatusAll_Poll() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_Equip_StatusAll_Poll() starting... systemID=" + systemID);
			int result = _client.send_Equipment_StatusAll_Poll(systemID, statusList);
			logger.info("OI_IT_Equip_StatusAll_Poll() finished! <" + result + ">");
			if (statusList.value != null) {
				for (itransportEA.EquipStatusData data : statusList.value) {
					logger.info("OI_IT_Equip_StatusAll_Poll() Data [" + data.toString().replace("\n", "") + "]");
				}
			}

			return result;
		} catch (Exception e) {
			logger.error("OI_IT_Equip_StatusAll_Poll() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_IR_GetList (out itransportEA.IncidentDataSeq irList)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_IR_GetList(itransportEA.IncidentDataSeqHolder irList) {
		try {
			logger.info("OI_IT_IR_GetList() starting...");
			int result = _client.send_IR_Get_List(irList);
			logger.info("OI_IT_IR_GetList() finished! <" + result + "> irList.length=" + irList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_IR_GetList() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_IR_Finished (in long eaIncidentID)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_IR_Finished(int eaIncidentID) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_IR_Finished() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_IR_Finished() starting..., eaIncidentID=" + eaIncidentID);
			int result = _client.send_IR_Finished(eaIncidentID);
			logger.info("OI_IT_IR_Finished() finished! <" + result + ">");
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_IR_Finished() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_IR (inout itransportEA.IncidentData incidentRecord)
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_IR(itransportEA.IncidentDataHolder incidentRecord) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_IR() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_IT_IR() starting... incidentRecord=" + incidentRecord.value.toString().replace("\n", ""));
			int result = _client.send_Incident_Record(incidentRecord);
			logger.info("OI_IT_IR() finished! <" + result + "> incidentRecord="
					+ incidentRecord.value.toString().replace("\n", ""));
			return result;
		} catch (Exception e) {
			logger.error("OI_IT_IR() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * <pre>
	 *   long OI_EA_Ping ()
	 * 	raises (itransportEA.InvalidSessionIdException);
	 * </pre>
	 */
	@Override
	public int OI_EA_Ping() {
		if (EAUtil.isEALinkUp()) {
			return 100; // EA link up
		} else {
			return 99; // EA link down
		}
	}

	@Override
	public int OI_EA_Shutdown() {
		EAInterface.shutdown();
		return Constant.SUCCESS;
	}

	@Override
	public int OI_EA_VMSLibrary_GetUpdate(String equipType, long startTime, long endTime, VMSMsgDataSeqHolder msgList) {
		try {
			if (!_client.isConnected()) {
				logger.warn("OI_EA_VMSLibrary_GetUpdate() skipped, EA link is down.");
				return Constant.FAILURE;
			}
			logger.info("OI_EA_VMSLibrary_GetUpdate() starting... equipType=" + equipType + ", startTime="
					+ new Date(startTime) + ", endTime=" + new Date(endTime));
			int result = _client.send_VMSLibrary_GetUpdate(equipType, new Date(startTime), new Date(endTime), msgList);
			logger.info(
					"OI_EA_VMSLibrary_GetUpdate() finished! <" + result + ">, msgList.length=" + msgList.value.length);
			return result;
		} catch (Exception e) {
			logger.error("OI_EA_VMSLibrary_GetUpdate() Exception!", e);
			return Constant.FAILURE;
		}
	}

}