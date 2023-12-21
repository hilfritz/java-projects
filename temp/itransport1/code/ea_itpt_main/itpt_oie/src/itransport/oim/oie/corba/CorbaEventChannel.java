// Server.java
package itransport.oim.oie.corba;

import java.util.Iterator;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.*;
import itransport.ea.EAAdjustedSpeedDataSeqHelper;
import itransport.ea.EATrafficMeasureSeqHelper;
import itransport.oim.corba.OIE_IW_EventOperations;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransportEA.TravelTimeData;
import itransportEA.TravelTimeDataSeqHelper;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of event channel, now it uses a visinotify
 * implementation to send events to IW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 * @see CorbaPushSupplier_VN, CorbaEventQueue
 */

public class CorbaEventChannel {
	private static Logger log = Logger.getLogger(CorbaEventChannel.class);

	private static CorbaEventQueue _q = new CorbaEventQueue();
	private static CorbaEventQueue _q_rt = new CorbaEventQueue();
	private static CorbaEventQueue _q_pmcs = new CorbaEventQueue();

	/**
	 * Call this function before use event channel
	 * 
	 * @throws Exception
	 */
	public static void init() throws Exception {
		log.info("CorbaEventChannel.init() Start");
		try {
			Set<Integer> ids = CorbaPushSupplier_VN.createChannels(3);
			Iterator<Integer> it = ids.iterator();

			Integer channelId = it.next();
			String fullName = Configs.getProjectContextName() + "/" + Configs.getEventChannelContextName() + "/"
					+ Configs.getOI_IWEventChannelName();
			log.info("CorbaEventChannel.init(), fullname=" + fullName);
			log.info("CorbaEventChannel.init(), Init CorbaPushSupplier for _q using channel " + channelId);
			CorbaPushSupplier_VN supplier = new CorbaPushSupplier_VN(fullName, channelId);
			supplier.init();
			_q.setSupplier(supplier);

			channelId = it.next();
			String fullName_rt = Configs.getProjectContextName() + "/" + Configs.getEventChannelContextName() + "/"
					+ Configs.getRT_EventChannelName();
			log.info("CorbaEventChannel.init(), Init CorbaPushSupplier for _q_rt using channel " + channelId);
			CorbaPushSupplier_VN supplier_rt = new CorbaPushSupplier_VN(fullName_rt, channelId);
			supplier_rt.init();
			_q_rt.setSupplier(supplier_rt);

			channelId = it.next();
			String fullName_pmcs = Configs.getProjectContextName() + "/" + Configs.getEventChannelContextName() + "/"
					+ Configs.getPMCS_EventChannelName();
			log.info("CorbaEventChannel.init(), Init CorbaPushSupplier for _q_pmcs using channel " + channelId);
			CorbaPushSupplier_VN supplier_pmcs = new CorbaPushSupplier_VN(fullName_pmcs, channelId);
			supplier_pmcs.init();
			_q_pmcs.setSupplier(supplier_pmcs);

		} catch (Exception e) {
			throw e;
		}
		log.info("CorbaEventChannel.init() Done");
	}

	public static boolean isReady() {
		return _q.isReady() && _q_rt.isReady() && _q_pmcs.isReady();
	}

	public static boolean disconn() {
		boolean result = false;
		try {
			_q.disconn();
			_q_rt.disconn();
			_q_pmcs.disconn();
			result = true;
		} catch (Exception e) {
			log.error("Error encountered while disconnecting CorbaEventChannel...", e);
			result = false;
		}
		return result;
	}

	// use pushEvent() to send OIEventObject to corba event channel
	private static void pushEvent_RT(OIEventObject msg) {
		try {
			_q_rt.put(msg);
		} catch (Exception e) {
			try {
				log.warn("CorbaEventChannel Exception Caught For Event=" + msg.toString());
				ErrorHandling.CorbaEventError(e);
			} catch (Exception ex) {
				ErrorHandling.MiscError(ex);
			}
		}
	}

	private static void pushEvent_PMCS(OIEventObject msg) {
		try {
			_q_pmcs.put(msg);
		} catch (Exception e) {
			try {
				log.warn("CorbaEventChannel Exception Caught For Event=" + msg.toString());
				ErrorHandling.CorbaEventError(e);
			} catch (Exception ex) {
				ErrorHandling.MiscError(ex);
			}
		}
	}

	private static void pushEvent(OIEventObject msg) {
		if (_q != null) {
			try {
				_q.put(msg);
			} catch (Exception e) {
				try {
					log.warn("CorbaEventChannel Exception Caught For Event=" + msg.toString());
					ErrorHandling.CorbaEventError(e);
				} catch (Exception ex) {
					ErrorHandling.MiscError(ex);
				}
			}
		}
	}

	public static void sendToAllCCM(itransport.EMJetFanList Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_JET_FAN_THRESHOLD;
		// insert specific data here
		itransport.EMJetFanListHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);

	}

	public static void sendToAllCCM(Tech_Alarm_EMAS Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_EMAS;
		// insert specific data here
		Tech_Alarm_EMASHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(Tech_Alarm_GLIDE Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_GLIDE;
		// insert specific data here
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(Tech_Alarm_JEYE Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_JEYE;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM_JEyeCallin(Tech_Alarm_JEYE Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_JEYECALLIN_NEW;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(Traffic_Alert_EMAS Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_NEW_EMAS;
		// insert specific data here
		Traffic_Alert_EMASHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(Traffic_Alert_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_NEW_ST;
		// insert specific data here
		Traffic_Alert_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(Traffic_Alert_GLIDE Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_NEW_GLIDE;
		// insert specific data here
		Traffic_Alert_GLIDEHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(itransport.Traffic_Alert_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_NEW_EA;
		// insert specific data here
		itransport.Traffic_Alert_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM(Traffic_Alert_Inference Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_NEW_AID;
		// insert specific data here
		Traffic_Alert_InferenceHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendIRKeyToAllCCM(IRKeyStruct irkey) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_KEY;
		// insert specific data here
		IRKeyStructHelper.insert(msg.Detail, irkey);
		pushEvent(msg);
	}

	// ------------------------ added by CSK
	public static void sendToAllCCM_userAdd(IWUserConfigStruct Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IW_USER_ADD;
		IWUserConfigStructHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	} // sendToAllCCM_userAdd

	public static void sendToAllCCM_userModify(IWUserConfigStruct Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IW_USER_MODIFY;
		IWUserConfigStructHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	} // sendToAllCCM_userModify

	public static void sendToAllCCM_userDelete(String userID) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IW_USER_DELETE;
		msg.Detail.insert_string(userID);
		pushEvent(msg);
	} // end sendToAllCCM_userDelete()

	// public static void sendToAllCCM_IWFuncModify(IWFuncConfigStruct[]
	// iwFuncList){
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_FUNC_LIST_UPDATE;
	// IWFuncConfigStructSeqHelper.insert(msg.Detail, iwFuncList);
	// pushEvent(msg);
	// }// end sendToAllCCM_IWFuncModify
	//
	public static void sendToAllCCM_TTDThresholdUpdate(TTDThresholdStruct ttdThreshold) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TTD_THRESHOLD_UPDATE;
		TTDThresholdStructHelper.insert(msg.Detail, ttdThreshold);
		pushEvent(msg);
	} // end sendToAllCCM_TTDThresholdUpdate

	// public static void sendToAllCCM_VMSMsgUpdate(VMSLibGeneralStruct struct){
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.VMS_LIB_MSG_CHANGE;
	// VMSLibGeneralStructHelper.insert(msg.Detail, struct);
	// pushEvent(msg);
	// }// end sendToAllCCM_VMSMsgUpdate

	public static void sendToAllCCM_RecipientInsert(RecipientStruct recipient) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.RECIPIENT_ADD;
		RecipientStructHelper.insert(msg.Detail, recipient);
		pushEvent(msg);
	} // end sendToAllCCM_RecipientInsert

	public static void sendToAllCCM_RecipientUpdate(RecipientStruct recipient) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.RECIPIENT_MODIFY;
		RecipientStructHelper.insert(msg.Detail, recipient);
		pushEvent(msg);
	} // end sendToAllCCM_RecipientUpdate

	public static void sendToAllCCM_RecipientDelete(String name) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.RECIPIENT_DELETE;
		msg.Detail.insert_string(name);
		pushEvent(msg);
	} // end sendToAllCCM_RecipientDelete

	public static void sendToAllCCM_RecipientGroupInsert(RecipientGroupStruct recipientGrp) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.RECIPIENT_ADD_GROUP;
		RecipientGroupStructHelper.insert(msg.Detail, recipientGrp);
		pushEvent(msg);
	} // end sendToAllCCM_RecipientGroupInsert

	public static void sendToAllCCM_RecipientGroupDelete(String groupID) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.RECIPIENT_DELETE_GROUP;
		msg.Detail.insert_string(groupID);
		pushEvent(msg);
	} // end sendToAllCCM_RecipientGroupDelete

	public static void sendToAllCCM_RecipientGroupMappingUpdate(RGMappingStruct[] mappingList) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UPDATE_RGMAPPING;
		RGMappingStructSeqHelper.insert(msg.Detail, mappingList);
		pushEvent(msg);
	} // end sendToAllCCM_RecipientGroupMappingUpdate

	public static void sendToAllCCM_PicCodeInsert(PicCodeStruct picCode) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PIC_CODE_ADD;
		PicCodeStructHelper.insert(msg.Detail, picCode);
		pushEvent(msg);
	} // end sendToAllCCM_PicCodeInsert

	public static void sendToAllCCM_PicCodeUpdate(PicCodeStruct picCode) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PIC_CODE_MODIFY;
		PicCodeStructHelper.insert(msg.Detail, picCode);
		pushEvent(msg);
	} // end sendToAllCCM_PicCodeUpdate

	public static void sendToAllCCM_PicCodeDelete(short codeID) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PIC_CODE_DELETE;
		msg.Detail.insert_short(codeID);
		pushEvent(msg);
	} // end sendToAllCCM_PicCodeDelete

	// ///////////////for ST introduce new pic structure/////////////////
	public static void sendToAllCCM_PicCodeInsert(ITSPicCodeStruct picCode) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.ITS_PIC_CODE_ADD;
		ITSPicCodeStructHelper.insert(msg.Detail, picCode);
		pushEvent(msg);
	} // end sendToAllCCM_PicCodeInsert

	public static void sendToAllCCM_PicCodeUpdate(ITSPicCodeStruct picCode) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.ITS_PIC_CODE_MODIFY;
		ITSPicCodeStructHelper.insert(msg.Detail, picCode);
		pushEvent(msg);
	} // end sendToAllCCM_PicCodeUpdate

	public static void sendToAllCCM_PicCodeDelete(ITSPicCodeStruct picCode) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.ITS_PIC_CODE_DELETE;
		ITSPicCodeStructHelper.insert(msg.Detail, picCode);
		pushEvent(msg);
	} // end sendToAllCCM_PicCodeDelete

	// ///////////////for ST introduce new pic structure/////////////////

	public static void sendToAllCCM_FaxTemplateUpdate(FaxIrItemStruct[] structList) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UPDATE_FAX_TEMPLATE;
		FaxIrItemStructSeqHelper.insert(msg.Detail, structList);
		pushEvent(msg);
	} // end sendToAllCCM_FaxTemplateUpdate

	public static void sendToAllCCM_IWUserProfileInsert(IWUserProfileConfigStruct userProf) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IW_USER_PROFILE_ADD;
		IWUserProfileConfigStructHelper.insert(msg.Detail, userProf);
		pushEvent(msg);
	} // end sendToAllCCM_IWUserProfileInsert

	public static void sendToAllCCM_IWUserProfileUpdate(IWUserProfileConfigStruct userProf) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IW_USER_PROFILE_MODIFY;
		IWUserProfileConfigStructHelper.insert(msg.Detail, userProf);
		pushEvent(msg);
	} // end sendToAllCCM_IWUserProfileUpdate

	public static void sendToAllCCM_IWUserProfileDelete(String profileID) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IW_USER_PROFILE_DELETE;
		msg.Detail.insert_string(profileID);
		pushEvent(msg);
	} // end sendToAllCCM_IWUserProfileDelete

	public static void sendToAllCCM_IRLabelUpdate(IrLabelGeneralStruct struct) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UPDATE_IR_LABELS;
		IrLabelGeneralStructHelper.insert(msg.Detail, struct);
		pushEvent(msg);
	} // end sendToAllCCM_IRLabelUpdate

	public static void sendToAllCCM_VMSMessageUpdate(VMSLibGeneralStruct[] structList) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.VMS_LIB_MSG_CHANGE;
		VMSLibGeneralStructSeqHelper.insert(msg.Detail, structList);
		pushEvent(msg);
	} // end sendToAllCCM_VMSMessageUpdate

	public static void sendToAllCCM_VMSCategoryUpdate(VMSMsgCateStruct[] cat) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.VMS_LIB_CATE_CHANGE;
		VMSMsgCateStructSeqHelper.insert(msg.Detail, cat);
		pushEvent(msg);
	} // end sendToAllCCM_VMSCategoryUpdate

	public static void sendToAllCCM_setPTZLockStatus(PTZLockStruct struct) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PTZ_LOCK;
		PTZLockStructHelper.insert(msg.Detail, struct);
		pushEvent(msg);
	} // end sendToAllCCM_setPTZLockStatus

	public static void sendToAllCCM_switchTEM(short on) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.SWITCH_TEM;
		msg.Detail.insert_short(on);
		pushEvent(msg);
	} // end sendToAllCCM_switchTEM

	public static void sendToAllCCM_switchIWGIS(boolean flag) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.SWITCH_IW_GIS;
		short status = flag ? (short) 1 : (short) 0;
		msg.Detail.insert_short(status);
		pushEvent(msg);
	} // end sendToAllCCM_switchIWGIS

	public static void sendToAllCCM_switchIWGIS_DEM(boolean flag) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.SWITCH_IW_GIS_DEM;
		short status = flag ? (short) 1 : (short) 0;
		msg.Detail.insert_short(status);
		pushEvent(msg);
	} // end sendToAllCCM_switchIWGIS

	public static void sendToAllCCM_switchToPCM() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.SWITCH_TO_PCM;
		// msg.Detail.insert_boolean(flag);
		pushEvent(msg);
	} // end sendToAllCCM_switchToPCM

	// ----------------------------------end added by CSK

	// when VMS category be added, deleted or imported
	// public static void VMSCategoryConfig(){
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.VMS_LIB_CATE_CHANGE;
	// //insert specific data here
	// msg.Detail.insert_string("");
	// pushEvent(msg);
	// }

	// when VMS msg of a category modifed
	// public static void VMSMsgConfig(VMSLibGeneralStruct data){
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.VMS_LIB_MSG_CHANGE;
	// VMSLibGeneralStructHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// public static void TTDThresholdConfig(String user_id) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TTD_THRESHOLD_UPDATE;
	// //insert specific data here
	// msg.Detail.insert_string(user_id);
	// pushEvent(msg);
	// }

	// public static void IRLabelConfig(String user_id) {
	// //be called when IW call function CO_UpdateList_IrLabelData
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.UPDATE_IR_LABELS;
	// //insert specific data here
	// msg.Detail.insert_string(user_id);
	// pushEvent(msg);
	// }

	// public static void IWUserModify(IWUserConfigStruct data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_USER_MODIFY;
	// //insert specific data here
	// IWUserConfigStructHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// public static void IWUserDelete(IWUserConfigStruct data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_USER_DELETE;
	// //insert specific data here
	// IWUserConfigStructHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// public static void IWUserFunctListUpdate(IWFuncConfigStruct[] data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_FUNC_LIST_UPDATE;
	// //insert specific data here
	// IWFuncConfigStructSeqHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// public static void IWUserProfile_Add(IWUserProfileConfigStruct data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_USER_PROFILE_ADD;
	// //insert specific data here
	// IWUserProfileConfigStructHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// public static void IWUserProfile_Delete(IWUserProfileConfigStruct data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_USER_PROFILE_DELETE;
	// //insert specific data here
	// IWUserProfileConfigStructHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// public static void IWUserProfile_Modify(IWUserProfileConfigStruct data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.IW_USER_PROFILE_MODIFY;
	// //insert specific data here
	// IWUserProfileConfigStructHelper.insert(msg.Detail,data);
	// pushEvent(msg);
	// }

	// ///////////////for EA Update new VMS Message /////////////////
	public static void sendEA_RVMS_MsgUpdate(itransport.RVMS_Detail[] list) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.VMS_MESSAGE_UPDATE_RVMS;
		RVMS_Detail_SeqHelper.insert(msg.Detail, list);
		pushEvent(msg);
	}

	public static void sendEA_CVMS_MsgUpdate(itransport.CVMS_Detail[] list) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.VMS_MESSAGE_UPDATE_CVMS;
		CVMS_Detail_SeqHelper.insert(msg.Detail, list);
		pushEvent(msg);
	}

	public static void sendEA_VMS1_MsgUpdate(itransport.VMS1_Detail[] list) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.VMS_MESSAGE_UPDATE_VMS1;
		VMS1_Detail_SeqHelper.insert(msg.Detail, list);
		pushEvent(msg);
	}

	public static void sendEA_VMS2_MsgUpdate(itransport.VMS2_Detail[] list) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.VMS_MESSAGE_UPDATE_VMS2;
		VMS2_Detail_SeqHelper.insert(msg.Detail, list);
		pushEvent(msg);
	}

	// ///////////////END for EA Update new VMS Message /////////////////

	public static void sendIRClosureMsgToAllCCM(IRKeyStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_CLOSURE;
		// insert specific data here
		IRKeyStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void sendIRUpdateMsgToAllCCM(IRKeyStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_KEY;
		// insert specific data here
		IRKeyStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void sendIRFinishMsgToAllCCM(IRKeyStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_FINISH;
		// insert specific data here
		IRKeyStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void sendIRAnticipateTimerMsgToAllCCM(IRKeyStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_ANTICIPATED_TIMER;
		// insert specific data here
		IRKeyStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void sendReadingAlarmCloseToAllCCMs(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRE_CLOSE;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendFireCallinAlarmCloseToAllCCMs(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRE_CLOSE;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCMs(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_TTDTHRESHOLD;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmCloseToAllCCMs(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCS_CLOSE;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmCloseToAllCCMs(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_ST_CLOSE;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmAckToAllCCMs(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRE_ACK;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmAckToAllCCMs(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_ST_ACK;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmAckToAllCCMs(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCS_ACK;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendAckToAllCCMs(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_TTDTHRESHOLD;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendAckToAllCCMs_Callin(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_TTDTHRESHOLD;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmNewToAllIW(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRE_NEW;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmNewToAllIW(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCS_NEW;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmNewToAllIW(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_ST_NEW;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendFireCallinAlarmNewToAllIW(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRECALLIN_NEW;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendPMCSCallinAlarmNewToAllIW(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCSCALLIN_NEW;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendSTCallinAlarmNewToAllIW(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_STCALLIN_NEW;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendPMCSCallinAlarmCloseToAllIW(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCS_CLOSE;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendSTCallinAlarmCloseToAllIW(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_ST_CLOSE;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmCloseWithoutAckToAllIW(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRE_CLOSE_WITHOUT_ACK;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmCloseWithoutAckToAllIW(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCS_CLOSE_WITHOUT_ACK;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmCloseWithoutAckToAllIW(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_ST_CLOSE_WITHOUT_ACK;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmReplaceToAllIW(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRE_REPLACE;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmReplaceToAllIW(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCS_REPLACE;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReadingAlarmReplaceToAllIW(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_ST_REPLACE;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendFireCallinAlarmReplaceToAllIW(Reading_Alarm_Fire alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_FIRECALLIN_UPDATE;
		// insert specific data here
		Reading_Alarm_FireHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendPMCSCallinAlarmReplaceToAllIW(Reading_Alarm_PMCS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_PMCSCALLIN_UPDATE;
		// insert specific data here
		Reading_Alarm_PMCSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendSTCallinAlarmReplaceToAllIW(Reading_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.READING_ALARM_STCALLIN_UPDATE;
		// insert specific data here
		Reading_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendAlarmNewToAllIW(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_TTDTHRESHOLD;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendAlarmNewToAllIW_Callin(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_THRESHOLDCALLIN_NEW;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	// public static void sendToAllCCM(TSMFault alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TSM_FAULT_NEW;
	// //insert specific data here
	// TSMFaultHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	// }
	//
	// public static void sendTLMTToAllCCM(TSMFault alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TSM_FAULT_NEW_TLMT;
	// //insert specific data here
	// TSMFaultHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	// }

	/**
	 * RP147 29/11/2010 MTAN Adjusted speed from EA
	 */
	public static void sendToAllCCM(TravelTimeData[] ttList) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		/**
		 * waiting Seohhui implementation msg.EventNo =
		 * OIE_IW_EventOperations.EMAS_TRAFFIC_MEASURE;
		 **/
		// insert specific data here
		TravelTimeDataSeqHelper.insert(msg.Detail, ttList);
		pushEvent(msg);
	}

	/**
	 * RP147 29/11/2010 MTAN Adjusted speed from EA
	 */
	public static void sendToAllCCM(itransport.ea.EAAdjustedSpeedData[] tm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		/**
		 * waiting Seohhui implementation msg.EventNo =
		 * OIE_IW_EventOperations.EMAS_TRAFFIC_MEASURE;
		 **/
		// insert specific data here
		EAAdjustedSpeedDataSeqHelper.insert(msg.Detail, tm);
		pushEvent(msg);
	}

	/**
	 * RP147 29/11/2010 MTAN New traffic measure from EA
	 */
	public static void sendToAllCCM(itransport.ea.EATrafficMeasure[] tmList) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		/**
		 * waiting Seohhui implementation msg.EventNo =
		 * OIE_IW_EventOperations.EMAS_TRAFFIC_MEASURE;
		 **/
		// insert specific data here
		EATrafficMeasureSeqHelper.insert(msg.Detail, tmList);
		pushEvent(msg);
	}

	public static void sendToAllCCM(EMASTrafficMeasure[] tm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.EMAS_TRAFFIC_MEASURE;
		// insert specific data here
		EMASTrafficMeasureSeqHelper.insert(msg.Detail, tm);
		pushEvent(msg);
	}

	// public static void sendCloseToAllCCM(Tech_Alarm_EMAS_Equip alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EMAS;
	// //insert specific data here
	// Tech_Alarm_EMAS_EquipHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	// }

	public static void sendCloseToAllCCM(itransport.Tech_Alarm_EA alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM(Tech_Alarm_EMAS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EMAS;
		// insert specific data here
		Tech_Alarm_EMASHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_TTDTHRESHOLD;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(itransport.Tech_Alarm_EA alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EA_WITHOUT_ACK;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(Tech_Alarm_EMAS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EMAS_WITHOUT_ACK;
		// insert specific data here
		Tech_Alarm_EMASHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(Tech_Alarm_TTDThreshold alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_TTDTHRESHOLD_WITHOUT_ACK;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_GLIDE;
		// insert specific data here
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_GLIDE_WITHOUT_ACK;
		// insert specific data here
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM(Tech_Alarm_JEYE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_JEYE;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(Tech_Alarm_JEYE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_JEYE_WITHOUT_ACK;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(Tech_Alarm_ST alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_ST_WITHOUT_ACK;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendDeleteToAllCCM(String alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_FALSE;
		// insert specific data here
		msg.Detail.insert_string(alarm_id);
		pushEvent(msg);
	}

	// public static void sendCloseToAllCCM(TSMFault alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TSM_FAULT_CLOSE;
	// //insert specific data here
	// TSMFaultHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	//
	// }

	public static void sendAckToAllCCM(itransport.Tech_Alarm_EA alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, alarm);
		pushEvent(msg);

	}

	public static void sendAckToAllCCM(Tech_Alarm_EMAS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_EMAS;
		// insert specific data here
		Tech_Alarm_EMASHelper.insert(msg.Detail, alarm);
		pushEvent(msg);

	}

	public static void sendAckToAllCCM(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_GLIDE;
		// insert specific data here
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);

	}

	public static void sendAckToAllCCM(Tech_Alarm_JEYE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_JEYE;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);

	}

	public static void sendReplaceToAllCCM(itransport.Tech_Alarm_EA alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_REPLACE_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, alarm);
		pushEvent(msg);

	}

	public static void sendReplaceToAllCCM(Tech_Alarm_EMAS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_REPLACE_EMAS;
		// insert specific data here
		Tech_Alarm_EMASHelper.insert(msg.Detail, alarm);
		pushEvent(msg);

	}

	public static void sendReplaceToAllCCM(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_REPLACE_GLIDE;
		// insert specific data here
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM(Tech_Alarm_JEYE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_REPLACE_JEYE;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM_JEyeCallin(Tech_Alarm_JEYE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_JEYECALLIN_UPDATE;
		// insert specific data here
		Tech_Alarm_JEYEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendAckToAllCCM(Traffic_Alert_EMAS alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_ACK_EMAS;
		// insert specific data here
		Traffic_Alert_EMASHelper.insert(msg.Detail, alert);
		pushEvent(msg);

	}

	public static void sendAckToAllCCM(Traffic_Alert_ST alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_ACK_ST;
		// insert specific data here
		Traffic_Alert_STHelper.insert(msg.Detail, alert);
		pushEvent(msg);

	}

	public static void sendAckToAllCCM(Traffic_Alert_GLIDE alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_ACK_GLIDE;
		// insert specific data here
		Traffic_Alert_GLIDEHelper.insert(msg.Detail, alert);
		pushEvent(msg);

	}

	public static void sendAckToAllCCM(Traffic_Alert_Inference alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_ACK_AID;
		// insert specific data here
		Traffic_Alert_InferenceHelper.insert(msg.Detail, alert);
		pushEvent(msg);
	}

	public static void sendAckToAllCCM(itransport.Traffic_Alert_EA alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_ACK_EA;
		// insert specific data here
		itransport.Traffic_Alert_EAHelper.insert(msg.Detail, alert);
		pushEvent(msg);
	}

	// NOTE there is no ack for TMSFault
	// public static void sendAckToAllCCM(TSMFault alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_EMAS;
	// //insert specific data here
	// TSMFaultHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	//
	// }

	// public static void sendRectificationToAllCCM(TSMFault alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TSM_FAULT_RECTIFY;
	// //insert specific data here
	// TSMFaultHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	// }

	// public static void sendUpdateToAllCCM(TSMFault alarm) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TSM_FAULT_UPDATE;
	// //insert specific data here
	// TSMFaultHelper.insert(msg.Detail, alarm);
	// pushEvent(msg);
	// }

	public static void sendUpdateToAllCCM(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_UPDATE_GLIDE;
		// insert specific data here
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM(Traffic_Alert_EMAS alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_UPDATE_EMAS;
		// insert specific data here
		Traffic_Alert_EMASHelper.insert(msg.Detail, alert);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM(Traffic_Alert_ST alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_UPDATE_ST;
		// insert specific data here
		Traffic_Alert_STHelper.insert(msg.Detail, alert);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM(Traffic_Alert_GLIDE alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_UPDATE_GLIDE;
		// insert specific data here
		Traffic_Alert_GLIDEHelper.insert(msg.Detail, alert);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM(Traffic_Alert_Inference alert) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFIC_ALERT_UPDATE_AID;
		// insert specific data here
		Traffic_Alert_InferenceHelper.insert(msg.Detail, alert);
		pushEvent(msg);
	}

	public static void sendReplaceToAllCCM(Tech_Alarm_TTDThreshold data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_REPLACE_TTDTHRESHOLD;
		// insert specific data here
		Tech_Alarm_TTDThresholdHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void informAnticipatedIRToAllCCM(IRKeyStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_ANTICIPATED_TIMER;
		// insert specific data here
		IRKeyStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void informAllCCM(itransport.SystemProblemStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.SYSTEM_PROBLEM;
		// insert specific data here
		SystemProblemStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void scheduled_Plan_Timer(SchedulePrdPlanStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PP_SCHEDULE_TIMER;
		// insert specific data here
		SchedulePrdPlanStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void response_Plan_Trigger(ResponsePrdPlanStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PP_RESPONSE_TRIGGERED;
		// insert specific data here
		ResponsePrdPlanStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	/*
	 * public static void glideLockListUpdate(LockListStruct data) { OIEventObject
	 * msg = new OIEventObject(); msg.Detail = GlobalVars.createCorbaAny();
	 * msg.EventNo = OIE_IW_EventOperations.UPDATE_SITE_LOCKLIST; //insert specific
	 * data here LockListStructHelper.insert(msg.Detail, data); pushEvent(msg); }
	 */

	/**
	 * Re-use this function to inform iw Lock changed Yang xiaobo 01/06/2006
	 * 
	 * @param data
	 */

	public static void glideLockListUpdate(LockChangeStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UPDATE_SITE_LOCKLIST;
		// insert specific data here
		LockChangeStructHelper.insert(msg.Detail, data);
		pushEvent(msg);

	}

	public static void glideLockListUpdate(LockListStruct[] data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UPDATE_ALL_LOCKLIST;
		// insert specific data here
		LockListStructSeqHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void taggingUpdate(short number) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TAGGED_EQT_EXISTENCE;
		// insert specific data here
		msg.Detail.insert_short(number);
		pushEvent(msg);
	}

	public static void traffic_Measure_Fused() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TRAFFICE_MEASURE_FUSED_NOTIFY;
		// insert specific data here
		msg.Detail.insert_boolean(true); // insert a dummy value
		pushEvent(msg);
	}

	// public static void RTAttribute_Notify(RTAttributeInfoStruct data) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.RTATTRIBUTE_INFO;
	// //insert specific data here
	// RTAttributeInfoStructHelper.insert(msg.Detail, data);
	// pushEvent(msg);
	// }

	// public static void TSMFault_StaticData_Change(String table_name) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.TSM_STATIC_DATA_CHANGE;
	// //insert specific data here
	// msg.Detail.insert_string(table_name);
	// pushEvent(msg);
	// }

	public static void EmasLinkMappingUpdated(EmasEqtLinkMappingStruct[] data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.MAPPING_UPDATE_WCS_LINK;
		// insert specific data here
		EmasEqtLinkMappingStructSeqHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	// ST oct 2010: added for EA
	public static void EaLinkMappingUpdated(EaEqtLinkMappingStruct[] data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.MAPPING_UPDATE_WCS_LINK;
		// insert specific data here
		EaEqtLinkMappingStructSeqHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void RTAttibuteArrived(String data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.RTATTRIBUTE_INFO_PCM;
		// insert specific data here
		msg.Detail.insert_string(data);
		pushEvent_RT(msg);
	}

	public static void EMASSystemProblem(EmasSystemProblemStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.EMAS_SYSTEM_PROBLEM;
		// insert specific data here
		EmasSystemProblemStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void sendIRELSIDs(IRELSIDStruct data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IRELSID;
		// insert specific data here
		IRELSIDStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void alarmListRefresh() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_ALARM_LIST;
		// insert specific data here
		msg.Detail.insert_boolean(true); // no specific data
		pushEvent(msg);
	}

	public static void alertListRefresh() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_ALERT_LIST;
		// insert specific data here
		msg.Detail.insert_boolean(true); // no specific data
		pushEvent(msg);
	}

	public static void IRListRefresh() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_IR_LIST;
		// insert specific data here
		msg.Detail.insert_boolean(true); // no specific data
		pushEvent(msg);
	}

	public static void sendPMCS(String[] eqt_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.PMCS_MEASURE_INFO;
		// insert specific data here
		StringListHelper.insert(msg.Detail, eqt_id);
		pushEvent_PMCS(msg);
	}

	public static void fireProcessBegin(int zone_id, int pp_id, String pp, String exec_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.FIRE_PROCESS_BEGIN;
		// insert specific data here
		FireProcessStruct data = new FireProcessStruct(1, zone_id, pp_id, pp, exec_id);
		FireProcessStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void fireProcessEnd(int zone_id, int pp_id, String pp, String exec_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.FIRE_PROCESS_END;
		// insert specific data here
		FireProcessStruct data = new FireProcessStruct(1, zone_id, pp_id, pp, exec_id);
		FireProcessStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void sendRefreshGIS() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.REFRESH_GIS;
		// insert specific data here
		msg.Detail.insert_boolean(true); // no data for this event
		pushEvent(msg);
	}

	public static void notifyHistIRUpdate(int ir_id, String comments) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.HIS_IR_COMMENTS_UPDATE;
		// insert specific data here
		HistIRCommentsStruct data = new HistIRCommentsStruct(ir_id, comments);
		HistIRCommentsStructHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyT3ToStart() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_T3_TO_BEGIN;
		// insert specific data here
		msg.Detail.insert_boolean(true); // no special data
		pushEvent(msg);
	}

	// if T3 executed, pass in true, or false (a DO cancel it)
	public static void notifyT3Ended(boolean executed) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_T3_ENDED;
		// insert specific data here
		msg.Detail.insert_boolean(executed); // no special data
		pushEvent(msg);
	}

	public static void notifyAIDStatusChanged(boolean ewayFlag, int status) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_AID_STATUS_CHANGED;
		AIDStatusStructHelper.insert(msg.Detail, new AIDStatusStruct(ewayFlag, (short) status));
		pushEvent(msg);
	}

	public static void notifyIPManualSwitch(int ir_id, boolean manual) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_IP_MANUAL;
		IP_Manul_SwitchHelper.insert(msg.Detail, new IP_Manul_Switch(manual, ir_id));
		pushEvent(msg);
	}

	public static void notifyAPManualSwitch(short status) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_AP_MANUAL;
		msg.Detail.insert_short(status);
		pushEvent(msg);
	}

	public static void notifyIPWithGlideCmd(IP_WithGlideCmd data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.NOTIFY_IP_WithGlideCmd;
		IP_WithGlideCmdHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	// Dec. 1, 2004, Chen Gang, Added for UMH
	public static void notifyUMHWorkOder_New(UMH_ITPT_WO data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_WORK_ORDER_NEW;
		UMH_ITPT_WOHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyUMHWorkOder_Remove(UMH_ITPT_WO data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_WORK_ORDER_REMOVE;
		UMH_ITPT_WOHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyUMHWorkOder_Update(UMH_ITPT_WO data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_WORK_ORDER_UPDATE;
		UMH_ITPT_WOHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyUMHOPEStatus(OPE_Status data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_OPE_STATUS;
		OPE_StatusHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_EMAS(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_EMAS;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_EA(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_EA;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_GLIDE(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_GLIDE;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_JEye(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_JEYE;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_PMCS(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_PMCS;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_Fire(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_FIRE;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_ST(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_ST;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	public static void notifyUMHAlarmSendSuccess_Threshold(String[] alarm_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_SUCCESS_THRESHOLD;
		StringListHelper.insert(msg.Detail, alarm_id);
		pushEvent(msg);
	}

	// public static void notifyUMHAlarmSendFailed_EMAS(String[] alarm_id) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_FAILED_EMAS;
	// StringListHelper.insert(msg.Detail, alarm_id);
	// pushEvent(msg);
	// }
	//
	// public static void notifyUMHAlarmSendFailed_GLIDE(String[] alarm_id) {
	// OIEventObject msg = new OIEventObject();
	// msg.Detail = GlobalVars.createCorbaAny();
	// msg.EventNo = OIE_IW_EventOperations.UMH_ALARM_SEND_FAILED_GLIDE;
	// StringListHelper.insert(msg.Detail, alarm_id);
	// pushEvent(msg);
	// }

	public static void notifyCallinAlarm_New(Tech_Alarm_EMAS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_EMASCALLIN_NEW;
		Tech_Alarm_EMASHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void notifyCallinAlarm_Update(Tech_Alarm_EMAS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_EMASCALLIN_UPDATE;
		Tech_Alarm_EMASHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void notifyCallinAlarm_New(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_GLIDECALLIN_NEW;
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void notifyCallinAlarm_Update(Tech_Alarm_GLIDE alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_GLIDECALLIN_UPDATE;
		Tech_Alarm_GLIDEHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	/**
	 * review. Yang xiaobo April 2006
	 */

	public static void notifyUMHStaticDataChanged() {
		try {
			OIEventObject msg = new OIEventObject();
			msg.Detail = GlobalVars.createCorbaAny();
			msg.EventNo = OIE_IW_EventOperations.UMH_STATIC_DATA_CHANGED;
			msg.Detail.insert_string("");
			pushEvent(msg);
		} catch (Exception e) {
			ErrorHandling.CorbaEventError(e);
		}
	}

	public static void notifyUMHWorkOder72hr_New(UMH_ITPT_WO data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_WORK_ORDER_72hr_NEW;
		UMH_ITPT_WOHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyUMHWorkOder72hr_Remove(UMH_ITPT_WO data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_WORK_ORDER_72hr_REMOVE;
		UMH_ITPT_WOHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	public static void notifyUMHWorkOder72hr_Update(UMH_ITPT_WO data) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UMH_WORK_ORDER_72hr_UPDATE;
		UMH_ITPT_WOHelper.insert(msg.Detail, data);
		pushEvent(msg);
	}

	// Dec. 1, 2004, Chen Gang, Added for UMH--end

	// Sep. 05, 2005, added for KPEKPE_Equipment_Refresh
	public static void notifyKPEIR_Open(int ir_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.KPE_IR_OPEN;
		msg.Detail.insert_long(ir_id);
		pushEvent(msg);
	}

	public static void notifyKPEEquip_Refresh(String eqt_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.KPE_Equipment_Refresh;
		msg.Detail.insert_string(eqt_id);
		pushEvent(msg);
	}

	public static void notifySTEquip_Refresh(String[] eqt_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.ST_Equipment_Refresh;
		StringListHelper.insert(msg.Detail, eqt_id);

		pushEvent(msg);
	}

	// /////////////////////ver ERS/////////////////////////////
	public static void notifyERSEquip_Refresh(String eqt_id) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.ERS_Equipment_Refresh;
		msg.Detail.insert_string(eqt_id);
		pushEvent(msg);
	}

	// ///////////////////////////////////////////////////////////

	public static void updateSendExtLink(Interface_Status info) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.UPDATE_SEND_EXT_LINK;
		Interface_StatusHelper.insert(msg.Detail, info);
		pushEvent(msg);
	}

	public static void sendToAllCCM_EA(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM_EA(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendUpdateToAllCCM_EA(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_UPDATE_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendAckToAllCCM_EA(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM_EACallin(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_EACALLIN_NEW;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendUpdateToAllCCM_EACallin(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_EACALLIN_UPDATE;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM_EACallin(itransport.Tech_Alarm_EA Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_EA;
		// insert specific data here
		itransport.Tech_Alarm_EAHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	// ///// EA

	// ITPT

	public static void sendAckToAllCCM_ItptCallin(itransport.Tech_Alarm_Itpt Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ITPTCALLIN_ACK;
		// insert specific data here
		itransport.Tech_Alarm_ItptHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM_ItptCallin(itransport.Tech_Alarm_Itpt Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ITPTCALLIN_CLOSE;
		// insert specific data here
		itransport.Tech_Alarm_ItptHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM_ItptCallin(itransport.Tech_Alarm_Itpt Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ITPTCALLIN_NEW;
		// insert specific data here
		itransport.Tech_Alarm_ItptHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendUpdateToAllCCM_ItptCallin(itransport.Tech_Alarm_Itpt Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ITPTCALLIN_UPDATE;
		// insert specific data here
		itransport.Tech_Alarm_ItptHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	// /ITPT

	public static void sendToAllCCM_ST(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_ST;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM_ST(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_ST;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendUpdateToAllCCM_ST(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_UPDATE_ST;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendAckToAllCCM_ST(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_ST;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendToAllCCM_STCallin(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_STCALLIN_NEW;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendUpdateToAllCCM_STCallin(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_STCALLIN_UPDATE;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM_STCallin(Tech_Alarm_ST Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_ST;
		// insert specific data here
		Tech_Alarm_STHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	// //////////////////////ver ERS////////////////////////
	public static void sendToAllCCM_ERS(Tech_Alarm_ERS Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_NEW_ERS;
		// insert specific data here
		Tech_Alarm_ERSHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendUpdateToAllCCM_ERS(Tech_Alarm_ERS Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_UPDATE_ERS;
		// insert specific data here
		Tech_Alarm_ERSHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendAckToAllCCM_ERS(Tech_Alarm_ERS Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_ACK_ERS;
		// insert specific data here
		Tech_Alarm_ERSHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	public static void sendCloseWithoutAckToAllCCM(Tech_Alarm_ERS alarm) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_ERS_WITHOUT_ACK;
		// insert specific data here
		Tech_Alarm_ERSHelper.insert(msg.Detail, alarm);
		pushEvent(msg);
	}

	public static void sendCloseToAllCCM_ERS(Tech_Alarm_ERS Event) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.TECH_ALARM_CLOSE_ERS;
		// insert specific data here
		Tech_Alarm_ERSHelper.insert(msg.Detail, Event);
		pushEvent(msg);
	}

	/* ver 6.30 - RT Monitoring */
	public static void sendNoRTAttrToAllCCM() {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.EMAS_NO_RT_NEW;
		// insert specific data here
		msg.Detail.insert_boolean(true); // no specific data
		pushEvent(msg);
	}

	public static void notifyMCESignboardImage(String equipmentID, byte[] image) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.MCE_SIGNBOARD_IMAGE;
		MceSignboardImageHelper.insert(msg.Detail, new MceSignboardImage(equipmentID, image));
		pushEvent(msg);
	}

	public static void sendEmasVmsUpdate(itransport.EMAS_VMS_Detail detail) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.EMAS_VMS_UPDATE;
		EMAS_VMS_DetailHelper.insert(msg.Detail, detail);
		pushEvent(msg);
	}

	public static void sendSTColorVmsUpdate(itransport.VMS_Status_ST detail) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.ST_COLOR_VMS_UPDATE;
		VMS_Status_STHelper.insert(msg.Detail, detail);
		pushEvent(msg);
	}

	public static void sendIRSpeedToAllCCM(itransport.IRSpeed[] detail) {
		OIEventObject msg = new OIEventObject();
		msg.Detail = GlobalVars.createCorbaAny();
		msg.EventNo = OIE_IW_EventOperations.IR_SPEED;
		// insert specific data here
		IRSpeedSeqHelper.insert(msg.Detail, detail);
		pushEvent(msg);
	}
}
