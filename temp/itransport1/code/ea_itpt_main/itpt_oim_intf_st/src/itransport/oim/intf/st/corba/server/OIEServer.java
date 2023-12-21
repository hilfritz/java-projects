package itransport.oim.intf.st.corba.server;

import itransport.ST_VMS_Type;
import itransport.T_CMD;
import itransport.T_ELS;
import itransport.T_ELS_SeqHolder;
import itransport.T_SCN;
import itransport.T_SCN_SeqHolder;
import itransport.T_ST_VMS;
import itransport.T_ST_VMS_SeqHolder;
import itransport.Tech_Alarm_ST;
import itransport.oim.intf.st.STInterface;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Recorder;
import itransport.oim.intf.st.util.STUtil;
import itransport.oim.intf.st.util.helper.EquipControlHelper;
import itransport.oim.intf.st.util.helper.PredefinedPlanHelper;
import itransport.oim.intf.st.util.helper.VMSLibraryHelper;
import itransport.oim.stintf.corba.OI_ST_InterfacePOA;
import itransportITPMS.ActionPlanDataHolder;
import itransportITPMS.IncidentData;
import itransportITPMS.IncidentDataSeqHolder;
import itransportITPMS.LabelData;
import itransportITPMS.PredefPlanData;
import itransportITPMS.PredefPlanDataSeqHolder;
import itransportITPMS.RemoteCtrlData;
import itransportITPMS.VMSMsgData;
import itransportITPMS.VMSMsgDataSeqHolder;
import itransportITPMS.longSeqHolder;

import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CORBA.StringHolder;

public class OIEServer extends OI_ST_InterfacePOA {

	private static Logger log = Logger.getLogger(OIEServer.class);

	/**
	 * To receieve a ping from OIE server, and check ST link status.
	 * 
	 * @return 0: Success 1: Fail
	 */
	@Override
	public int OS_Ping() {
		try {
			if (STUtil.isSTLinkUp()) {
				log.info("OS_Ping() end, ST_IT_Link is up");
				return Constant.SUCCESS;
			} else {
				log.info("OS_Ping() end, ST_IT_Link is down!");
				return 99;
			}
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * To shut down the interface
	 */
	@Override
	public void OS_ShutDown() {
		try {
			log.info("OS_ShutDown() ");
			STInterface.exit();
		} catch (final Exception e) {
			log.error("Error:", e);
		}
	}

	/**
	 * To receieve an IR from i-transport, convert and send to ST
	 * 
	 * @param ir
	 * @return
	 */
	@Override
	public int OS_IR(final T_ELS ir) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_IR() starting...");
			final IncidentData incident = itransport.oim.intf.st.util.helper.IRHelper.convert2I(ir);
			int ir_id = BeanFactory.getSTITClient().send_Incident_Record(incident);
			log.info("OS_IR() finished! (incidentID:" + ir_id + ")");
			return ir_id;

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * To finish a IR
	 * 
	 * @param stincidentID
	 *            The ID of IR
	 * @return 0: Success 1: Fail
	 */
	@Override
	public int OS_IR_Finished(final int stincidentID) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_IR_Finished() starting..." + "stincidentID: " + stincidentID);
			final int result = BeanFactory.getSTITClient().send_IR_Finished(stincidentID);
			log.info("OS_IR_Finished() finished! (" + result + ")");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * to get all open IRs
	 * 
	 * @param T_ELS_Sequence
	 * @return 0: Success 1: Fail
	 */
	@Override
	public int OS_IR_GetList(final T_ELS_SeqHolder elsSeq) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_IR_GetList() starting...");

			IncidentDataSeqHolder idSeq = new IncidentDataSeqHolder();
			int result = BeanFactory.getSTITClient().send_IR_Get_List(idSeq);
			if (result != Constant.SUCCESS) {
				return Constant.FAILURE;
			}

			elsSeq.value = new T_ELS[idSeq.value.length];
			for (int i = 0; i < idSeq.value.length; i++) {
				elsSeq.value[i] = itransport.oim.intf.st.util.helper.IRHelper.convert2T(idSeq.value[i]);
			}

			log.info("OS_IR_GetList() finished! " + elsSeq.value.length + "/" + elsSeq.value.length + " IRs replied!");
			return result;

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * send a remote control command to ST
	 * 
	 * @param execID
	 * @param equipIDList
	 * @param cmdCodeList
	 * @param ctrlValueList
	 * @param retList
	 * @return
	 */
	@Override
	public int OS_Remote_Control(final String execID, final String[] equipIDList, final String[] cmdCodeList,
			final String[] ctrlValueList, final longSeqHolder retList) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_Remote_Control() starting... "
					+ Recorder.getRemoteControlRecord(execID, equipIDList, cmdCodeList, ctrlValueList));

			int result = BeanFactory.getSTITClient().send_Remote_Control(execID, equipIDList, cmdCodeList,
					ctrlValueList, retList);

			log.info("OS_Remote_Control() finished!... " + Recorder.getRemoteControlResRecord(retList.value));
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * 
	 * @param equipmentID
	 * @param mode
	 * @return
	 */
	@Override
	public int OS_Tagging(final String equipmentID, String mode) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_Tagging() starting... Equip: " + equipmentID + ", mode: " + mode);

			if (mode.equalsIgnoreCase("on")) {
				mode = "online";
			} else {
				mode = "offline";
			}
			final int result = BeanFactory.getSTITClient().send_Tagging_Control(equipmentID, mode);

			log.info("OS_Tagging() finished! (" + result + ")");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * To Acknowledge a ST Traffic alert
	 * 
	 * @param alertID
	 * @return 0: Success 1: Fail
	 */
	@Override
	public int OS_Traffic_Alert_Ack(final String alertID) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_Traffic_Alert_Ack() starting... AlertID:" + alertID);
			final int result = BeanFactory.getSTITClient().send_Traffic_Alert_Ack(alertID);
			log.info("OS_Traffic_Alert_Ack() Ended!<" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * To Acknowledge a ST technical alarm
	 * 
	 * @param equipmentID
	 * @param failureClass
	 * @param alarmCode
	 * @return 0: Success 1: Fail
	 */
	@Override
	public int OS_Tech_Alarm_Ack(final String equipmentID, final String failureClass, final String alarmCode) {
		try {
			log.info("OS_Tech_Alarm_Ack() starting..."
					+ Recorder.getAlarmAckRecord(equipmentID, failureClass, alarmCode));

			// If the technical alarm was generated by the ST interface, the ack is not sent to ST.
			// See DataHelper.TunnelLink_Alarm()
			if ("ST_LNK".equals(failureClass)) {
				Tech_Alarm_ST alarm = BeanFactory.getLinkDownTechAlarm();
				if (alarm != null) {
					alarm.ackDate = System.currentTimeMillis();
				}
				return Constant.SUCCESS;
			}

			STUtil.OIAccessDenied();
			final int result = BeanFactory.getSTITClient().send_Technical_Alarm_Ack(equipmentID, failureClass,
					alarmCode);

			log.info("OS_Tech_Alarm_Ack() finished! <" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * 
	 * @param equipmentID
	 * @param failureClass
	 * @param alarmCode
	 * @return
	 */
	@Override
	public int OS_Reading_Alarm_Ack(final String equipmentID, final String failureClass, final String alarmCode) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_Reading_Alarm_Ack() Starting..."
					+ Recorder.getAlarmAckRecord(equipmentID, failureClass, alarmCode));

			final int result = BeanFactory.getSTITClient().send_Reading_Alarm_Ack(equipmentID, failureClass, alarmCode);

			log.info("OS_Reading_Alarm_Ack() Ended!<" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_IR_Label_Update(final short labelCategory, final LabelData[] labelData) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_IR_Label_Update() Starting..." + Recorder.getIR_Label_Record(labelCategory, labelData));

			final int result = BeanFactory.getSTITClient().send_IR_Label_Update(labelCategory, labelData);

			log.info("OS_IR_Label_Update() Ended! (" + result + ")");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.debug("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * to request an action plan
	 * 
	 * @param stincidentID
	 * @param ap
	 * @return
	 */
	@Override
	public int OS_AP_Request(final int stincidentID, final itransport.ActionPlan_STHolder ap) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_AP_Request() starting...");

			final ActionPlanDataHolder apHolder = new ActionPlanDataHolder();
			final int result = BeanFactory.getSTITClient().send_AP_Request(stincidentID, apHolder);
			if (result != Constant.SUCCESS) {
				return Constant.FAILURE;
			}

			ap.value = PredefinedPlanHelper.convert(apHolder.value);

			if (log.isDebugEnabled()) {
				log.debug("AP Returned : " + ap.value);
			}

			log.info("OS_AP_Request() finished!" + Recorder.getActionPlanRecord(ap.value));
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * to create a ST Predefined Plan
	 * 
	 * @param FireMode
	 * @param DeactivationFlag
	 * @param InhibitionState
	 * @param ppName
	 * @param cmdseq
	 * @param stPPID
	 *            Plan ID which is assigned by ST
	 * @return
	 */
	@Override
	public int OS_PP_Insert(final int FireMode, final int DeactivationFlag, final int InhibitionState,
			final String ppName, final T_CMD[] cmdseq, final org.omg.CORBA.IntHolder stPPID) {
		try {
			log.info("OS_PP_Insert() Starting..."
					+ Recorder.getPredefinedPlanInsert(FireMode, DeactivationFlag, InhibitionState, ppName, cmdseq));
			STUtil.OIAccessDenied();

			final PredefPlanData ppData = PredefinedPlanHelper.convertT_CMD2PredefPlanData(FireMode, DeactivationFlag,
					InhibitionState, ppName, cmdseq);
			final int result = BeanFactory.getSTITClient().send_PP_Insert(ppData);

			if (Constant.SUCCESS == result) {
				stPPID.value = ppData.ppID;
				log.info("OS_PP_Insert() finished! (PP ID:" + ppData.ppID + ")");
				return Constant.SUCCESS;
			} else {
				log.info("OS_PP_Insert() Failed! <" + result + ">");
				return Constant.FAILURE;
			}
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * to update a predefined plan
	 * 
	 * @param ppID
	 * @param FireMode
	 * @param DeactivationFlag
	 * @param InhibitionState
	 * @param ppName
	 * @param cmdseq
	 * @return
	 */
	@Override
	public int OS_PP_Update(final int ppID, final int FireMode, final int DeactivationFlag, final int InhibitionState,
			final String ppName, final T_CMD[] cmdseq) {
		try {
			log.info("OS_PP_Update() Starting..."
					+ Recorder.getPredefinedPlanUpdate(ppID, FireMode, DeactivationFlag, InhibitionState, ppName,
							cmdseq));
			STUtil.OIAccessDenied();

			final PredefPlanData ppData = PredefinedPlanHelper.convert2PredefPlanData(ppID, FireMode, DeactivationFlag,
					InhibitionState, ppName, cmdseq);

			final int result = BeanFactory.getSTITClient().send_PP_Update(ppData);

			log.info("OS_PP_Update() Ended! <" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.debug("OS_PP_Update() Exception!", e);
			return Constant.FAILURE;
		}
	}

	/**
	 * To delete a predefined plan
	 * 
	 * @param stPlanID
	 * @return
	 */
	@Override
	public int OS_PP_Delete(final int stPlanID) {
		try {
			log.info("OS_PP_Delete() Starting... Plan ID:" + stPlanID);
			STUtil.OIAccessDenied();

			final int result = BeanFactory.getSTITClient().send_PP_Delete(stPlanID);

			log.info("OS_PP_Delete() Ended! <" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.debug("OS_PP_Delete() Exception!", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_PP_GetList(final T_SCN_SeqHolder ppList) {
		try {
			log.info("OS_PP_GetList() Starting...");
			STUtil.OIAccessDenied();

			final PredefPlanDataSeqHolder holder = new PredefPlanDataSeqHolder();

			final int result = BeanFactory.getSTITClient().send_PP_GetList(holder);

			if (result != Constant.SUCCESS) {
				return Constant.FAILURE;
			}

			final PredefPlanData[] ppDataList = holder.value;
			ppList.value = new T_SCN[ppDataList.length];

			for (int i = 0; i < ppDataList.length; i++) {
				ppList.value[i] = PredefinedPlanHelper.convertPredefPlanData2T_SCN(ppDataList[i]);
			}
			log.info("OS_PP_GetList() done! <" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_LoadBitMap(final ST_VMS_Type vmsType, final short slotID, final byte[] bitMap) {
		try {
			log.info("OS_LoadBitMap(" + vmsType.toString() + ") Starting...");
			STUtil.OIAccessDenied();

			int result = Constant.FAILURE;

			String type = Constant.getVMSPreffix(vmsType);
			List<String> equipIds = BeanFactory.getDAOGIS().getVMS_EquipmentIdByType(type);

			final String exeID = type + "_" + slotID + "_" + System.currentTimeMillis();
			final RemoteCtrlData[] rcDataList = new RemoteCtrlData[equipIds.size()];

			for (int i = 0; i < equipIds.size(); i++) {
				rcDataList[i] = EquipControlHelper.createRemoteCtrlData(type, equipIds.get(i), slotID, bitMap);
			}

			final String[] classID = equipIds.toArray(new String[0]);
			final longSeqHolder holder = new longSeqHolder();

			result = BeanFactory.getSTITClient().send_Remote_Control(exeID, classID, rcDataList, holder);

			log.info("OS_LoadBitMap(" + vmsType.toString() + ") Ended! <" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_VMSCate_Insert(final short categoryID, final String categoryName) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_VMSCate_Insert() Starting... " + "categoryID: " + categoryID + ", categoryName:"
					+ categoryName);
			final int result = BeanFactory.getSTITClient().send_VMSCate_Insert(categoryID, categoryName);
			log.info("OS_VMSCate_Insert() Ended! <" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_VMSCate_Update(final short categoryID, final String categoryName) {
		try {
			log.info("OS_VMSCate_Update() Starting... " + "categoryID: " + categoryID + ", categoryName:"
					+ categoryName);
			STUtil.OIAccessDenied();
			final int result = BeanFactory.getSTITClient().send_VMSCate_Update(categoryID, categoryName);
			log.info("OS_VMSCate_Update() Ended! <" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_VMSCate_Delete(final short categoryID) {
		try {
			log.info("OS_VMSCate_Delete() Starting... " + "categoryID: " + categoryID);
			STUtil.OIAccessDenied();
			final int result = BeanFactory.getSTITClient().send_VMSCate_Delete(categoryID);
			log.info("OS_VMSCate_Delete() Ended! <" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}

	}

	/**
	 * To insert, modify and delete a TMD message
	 * 
	 * @param categoryID
	 * @param ewayCode
	 * @param vmsSeq
	 * @return
	 */
	@Override
	public int OS_VMSLibrary_Update(final ST_VMS_Type vmsType, final short categoryID, final short ewayCode,
			final T_ST_VMS[] vmsSeq) {
		try {
			log.info("OS_VMSLibrary_Update(" + vmsType.toString() + ") Starting...\n" + Recorder.getVMSLibrary(vmsSeq));
			STUtil.OIAccessDenied();

			final VMSMsgData[] msglist = VMSLibraryHelper.convertToVMSMsgData(vmsType, categoryID, ewayCode, vmsSeq);
			if (msglist == null) {
				log.error("[InternalProcessor] process_VMSLibrary_Update(" + vmsType.toString() + ") Error!"
						+ "VMSLibraryHelper.convert() error!");
				return Constant.FAILURE;
			}
			final int result = BeanFactory.getSTITClient().send_VMSLibrary_Update(vmsType, categoryID, ewayCode,
					msglist);

			log.info("OS_VMSLibrary_Update(" + vmsType.toString() + ") Done! <" + result + ">");
			return STUtil.convertReply2OIE(result);
		} catch (final Exception e) {
			log.debug("OS_VMSLibrary_Update(" + vmsType.toString() + ") Exception!", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_VMSLibrary_Get(final ST_VMS_Type vmsType, final short categoryID, final short ewayCode,
			final T_ST_VMS_SeqHolder vmsSeq) {
		try {
			STUtil.OIAccessDenied();
			log.info(" OS_VMSLibrary_Get(" + vmsType.toString() + ") Starting...");

			final VMSMsgDataSeqHolder vmsMsgseq = new VMSMsgDataSeqHolder();
			int result = BeanFactory.getSTITClient().send_VMSLibrary_Get(vmsType, categoryID, ewayCode, vmsMsgseq);

			if (Constant.SUCCESS != result) {
				return Constant.FAILURE;
			}
			vmsSeq.value = VMSLibraryHelper.convertFromVMSMsgData(vmsType, vmsMsgseq.value);

			if (log.isDebugEnabled()) {
				log.debug("VMSLib returned :");
				for (T_ST_VMS vms : vmsSeq.value) {
					log.debug(vms.toString());
				}
			}
			log.info("OS_VMSLibrary_Get(" + vmsType.toString() + ") Done! <" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.error("Error:", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_VMSlibrary_GetUpdate_F2P() {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_VMSlibrary_GetUpdate_F2P() starting...");

			VMSMsgDataSeqHolder holder = new VMSMsgDataSeqHolder();
			int result = BeanFactory.getSTITClient().send_VMSLibrary_GetUpdate(holder);

			if (Constant.SUCCESS != result) {
				return Constant.FAILURE;
			}

			log.info("OS_VMSlibrary_GetUpdate_F2P() " + Recorder.getVMSLibraryF2P(holder.value));
			result = BeanFactory.getDBProcesser().updateVMSLibrary(holder.value);
			log.info("OS_VMSlibrary_GetUpdate_F2P() finished! <" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.debug("OS_VMSlibrary_GetUpdate_F2P() Exception!", e);
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_SystemSettings_Get(String configParamName, StringHolder configParamValue) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_SystemSettings_Get(" + configParamName + ") starting...");

			int result = BeanFactory.getSTITClient().send_SystemSettings_Get(configParamName, configParamValue);

			if (Constant.SUCCESS != result) {
				return Constant.FAILURE;
			}

			log.info("OS_SystemSettings_Get(" + configParamName + ") " + configParamValue);
			log.info("OS_SystemSettings_Get(" + configParamName + ") finished! <" + result + ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.debug("OS_SystemSettings_Get(" + configParamName + ") Exception!", e);
			configParamValue.value = "";
			return Constant.FAILURE;
		}
	}

	@Override
	public int OS_SystemSettings_Set(String configParamName, String configParamValue) {
		try {
			STUtil.OIAccessDenied();
			log.info("OS_SystemSettings_Get(" + configParamName + "=" + configParamValue + ") starting...");

			int result = BeanFactory.getSTITClient().send_SystemSettings_Set(configParamName, configParamValue);

			if (Constant.SUCCESS != result) {
				return Constant.FAILURE;
			}

			log.info("OS_SystemSettings_Get(" + configParamName + "=" + configParamValue + ") finished! <" + result
					+ ">");
			return STUtil.convertReply2OIE(result);

		} catch (final Exception e) {
			log.debug("OS_SystemSettings_Get(" + configParamName + "=" + configParamValue + ") Exception!", e);
			return Constant.FAILURE;
		}
	}

}