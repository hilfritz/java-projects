package itransport.oim.oie.corba.server;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CORBA.AnyHolder;
import org.omg.CORBA.BooleanHolder;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.ShortHolder;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.*;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_TTDThreshold_Item;
import itransport.oim.oie.alert.TrafficAlertCamInfo;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.IW_OIE_Interface;
import itransport.oim.oie.corba.IW_OIE_InterfaceHelper;
import itransport.oim.oie.corba.IW_OIE_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.gis.DB_GIS_JEyePtzAttr;
import itransport.oim.oie.db.gis.DB_GIS_VMS_Attr;
import itransport.oim.oie.db.his.DB_His_Attribute;
import itransport.oim.oie.db.his.DB_His_Emas_Pmcs_Rt_Attr;
import itransport.oim.oie.db.his.DB_His_IR_Delete;
import itransport.oim.oie.db.his.Hist_IR_Max_Q_LENGTH_Buffer;
import itransport.oim.oie.db.ope.DB_Emas_Toggle_Duration;
import itransport.oim.oie.db.ope.DB_Eway_Config_VMS_Lib;
import itransport.oim.oie.db.ope.DB_Eway_Ent_Ext_Desc;
import itransport.oim.oie.db.ope.DB_Eway_LandMark;
import itransport.oim.oie.db.ope.DB_FaxTemplate;
import itransport.oim.oie.db.ope.DB_Glide_Tech_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Health_Status;
import itransport.oim.oie.db.ope.DB_IWPwdPolicy;
import itransport.oim.oie.db.ope.DB_JEyes_Equipment;
import itransport.oim.oie.db.ope.DB_Messenger;
import itransport.oim.oie.db.ope.DB_SystemSettings;
import itransport.oim.oie.db.ope.DB_TEM_Status;
import itransport.oim.oie.db.ope.DB_Tech_Alarm_Desc_EMAS;
import itransport.oim.oie.db.ope.DB_Tech_Alarm_Desc_GLIDE;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.db.ope.DB_Zone_Coverage;
import itransport.oim.oie.intf.ea.EAC_ROAD_CONFIG;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.intf.emas.EMASEquipCtrlHandling;
import itransport.oim.oie.intf.emas.EMASStrategyCtrlHandling;
import itransport.oim.oie.intf.emas.EMAS_AckStatus_Buffer;
import itransport.oim.oie.intf.emas.EMAS_AvalancheHandling;
import itransport.oim.oie.intf.emas.EMAS_Avalanche_Item;
import itransport.oim.oie.intf.emas.T3Handling;
import itransport.oim.oie.intf.emas.VideoHandling;
import itransport.oim.oie.intf.glide.GlideConfigHandling;
import itransport.oim.oie.intf.glide.GlideLockListHandling;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.intf.umh.UMHAutomicAlarmHandling;
import itransport.oim.oie.intf.umh.UMHDupAlarmHandling;
import itransport.oim.oie.intf.umh.UMHStaticDataHandling;
import itransport.oim.oie.intf.umh.UMHWorkOrderHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.ir.IRLabelHandling;
import itransport.oim.oie.ir.IRSpeedChecker;
import itransport.oim.oie.ir.IR_Item;
import itransport.oim.oie.ir.IR_Lock_Buffer;
import itransport.oim.oie.ir.JunctionIRHandling;
import itransport.oim.oie.iw.FaxTemplateHandling;
import itransport.oim.oie.iw.MessengerHandling;
import itransport.oim.oie.iw.RecipientLibHandling;
import itransport.oim.oie.iw.SwitchHandling;
import itransport.oim.oie.iw.UserLibHandling;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.iw.VisiNotifyWatcher;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.MapLibHandling;
import itransport.oim.oie.util.PTZHandling;
import itransport.oim.oie.util.PicCodeHandling;
import itransport.oim.oie.util.TTDThresholdHandling;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.oim.oie.util.equipment.EquipmentHandling;
import itransport.oim.oie.util.fireplan.FirePlanHandling;
import itransport.oim.oie.util.fireplan.FireProcess_Buffer;
import itransport.oim.oie.util.logging.LogHandling;
import itransport.oim.oie.util.site.SiteHandling;
import itransport.oim.oie.util.site.SitePhaseTime_Item;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.oie.vms.VMSLibHandling;
import itransport.oim.oie.vms.VMSMsg;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of iw_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003 Update: Add release control, 13,Sep. 2003
 */

public class CorbaServerIW extends IW_OIE_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerIW.class);

	/**
	 * Call this function to initialize CORBA server for IW
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		// init corba server, return true if success, else false;
		final POA my_poa = GlobalVars.getRootPOA();
		final CorbaServerIW servant = new CorbaServerIW();

		// let poa to create a id for the servant--when use system id policy
		final byte[] ap_id = my_poa.activate_object(servant);
		final IW_OIE_Interface ap = IW_OIE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		final NamingContextExt rootContext = GlobalVars.getNamingContext();

		// start----for faster speed, we bind object in one step
		final String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getIW_OIInterfaceName();

		final NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);
		// end -----for faster speed, we bind object in one step

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int CO_User_Login(java.lang.String iw_id, java.lang.String user_id, final byte[] zone_id,
			java.lang.String profile_id, final java.lang.String profile_desc, final short training_flag) {
		log.info("CO_User_Login() Start, IW ID=" + iw_id + ", User ID=" + user_id + ", Profile ID=" + profile_id);

		iw_id = iw_id.trim();
		user_id = user_id.trim();
		profile_id = profile_id.trim();

		if ((user_id.length() < 1) || (iw_id.length() < 1)) {
			log.warn("CO_User_Login(), Error, User ID Cannot Be Empty");
			return GlobalVars.RETURN_FAILED;
		}

		boolean success = false;
		final UserProfile userinfo = new UserProfile(user_id, iw_id, profile_desc, profile_id, zone_id, training_flag);

		// inform IW of tagging number
		TaggingHandling.informIW();

		// inform IW of emas and glide status
		SystemStatusHandling.informIWSystemStatus();

		// begin to start counting time out for this IW
		success = UserLogHandling.user_Login(userinfo);
		if (!success) {
			log.warn("CO_User_Login() Failed");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_User_Login() End");
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_User_Logout(java.lang.String iw_id, java.lang.String user_id) {
		log.info("CO_User_Logout() Start, IW ID=" + iw_id + ", User ID=" + user_id);

		iw_id = iw_id.trim();
		user_id = user_id.trim();

		final boolean success = UserLogHandling.user_Logout(user_id);
		if (success) {
			log.info("CO_User_Logout() End");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.info("CO_User_Logout() Failed");
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_EMAS_Remote_Ctrl(final String user_id, final String Command_Id, final String EquipmentId,
			final String ControlTypeCode, final String NewValue) {
		log.info("CO_EMAS_Remote_Ctrl() Start, User ID=" + user_id + ", Command_Id=" + Command_Id + ", EquipmentId="
				+ EquipmentId + ", ControlTypeCode=" + ControlTypeCode + ", NewValue=" + NewValue);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("CO_EMAS_Remote_Ctrl(). User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlNew(user_profile, Command_Id, EquipmentId,
					ControlTypeCode, NewValue);
			log.info("CO_EMAS_Remote_Ctrl() End");
			return ret;
		}
	}

	@Override
	public int CO_EMAS_Remote_Ctrl_Tagging(final String user_id, final String Command_Id, final String EquipmentId,
			final String ControlTypeCode, final short NewValue, final String Comments) {
		// this function is no longer used by OIE
		log.info("CO_EMAS_Remote_Ctrl_Tagging() Start, User ID=" + user_id + ", Command_Id=" + Command_Id
				+ ", EquipmentId=" + EquipmentId + ", ControlTypeCode=" + ControlTypeCode + ", NewValue=" + NewValue
				+ ", Comments=" + Comments);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_EMAS_Remote_Ctrl_Tagging(). User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlTagging(user_profile, Command_Id, EquipmentId,
					ControlTypeCode, NewValue, Comments);
			log.info("CO_EMAS_Remote_Ctrl_Tagging() End");
			return ret;
		}
	}

	@Override
	public int CO_EMAS_Strategy_Ctrl(final String user_id, final String EquipmentId, final String ControlTypeCode,
			final String NewValue) {
		log.info("CO_EMAS_Strategy_Ctrl() Start, User ID=" + user_id + ", EquipmentId=" + EquipmentId
				+ ", ControlTypeCode=" + ControlTypeCode + ", NewValue=" + NewValue);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("CO_EMAS_Strategy_Ctrl(), User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASStrategyCtrlHandling.handleNew(user_profile, EquipmentId, ControlTypeCode, NewValue);
			log.info("CO_EMAS_Strategy_Ctrl() End");
			return ret;
		}
	}

	@Override
	public int CO_EMAS_Default_Remote_Ctrl(final String user_id, final String Command_Id, final String EquipmentId,
			final String ControlTypeCode) {
		log.info("CO_EMAS_Default_Remote_Ctrl() Start, User ID=" + user_id + ", Command_Id=" + Command_Id
				+ ", EquipmentId=" + EquipmentId + ", ControlTypeCode=" + ControlTypeCode);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_EMAS_Default_Remote_Ctrl(). User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleDefaultEquipCtrlNew(user_profile, Command_Id, EquipmentId,
					ControlTypeCode);
			log.info("CO_EMAS_Default_Remote_Ctrl() End");
			return ret;
		}
	}

	@Override
	public int CO_EMAS_Avalanche_Filter(final String user_id, final String cmd_id, final AvalanchFilterStruct filter) {
		log.info("CO_EMAS_Avalanche_Filter() Start, User ID=" + user_id + ", cmd_id=" + cmd_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final EMAS_Avalanche_Item item = new EMAS_Avalanche_Item(user_profile, cmd_id, filter);
		final int ret = EMAS_AvalancheHandling.handleEMASAvalancheFilter(item);
		log.info("CO_EMAS_Avalanche_Filter() End");
		return ret;
	}

	@Override
	public int CO_Reading_Alarm_Ack(final java.lang.String user_id, final java.lang.String AlarmId) {
		log.info("CO_Reading_Alarm_Ack() Start, user id=" + user_id + ", AlarmId=" + AlarmId);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = ReadingAlarmHandling.handleAck(user_profile, AlarmId);
			log.info("CO_Reading_Alarm_Ack() End");
			return ret;
		}
	}

	@Override
	public int CO_GetConfig_IWUser(final itransport.IWUserConfigStructSeqHolder iw_user_lst) {
		log.info("CO_GetConfig_IWUser() Start");
		iw_user_lst.value = UserLibHandling.getIWUserConfig();
		log.info("CO_GetConfig_IWUser() End, iw_user_lst.value.length=" + iw_user_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_GetConfig_IWUser()

	@Override
	public int CO_GetConfig_IWFunc(final itransport.IWFuncConfigStructSeqHolder iw_func_lst) {
		log.info("CO_GetConfig_IWFunc() Start");
		iw_func_lst.value = UserLibHandling.getIWFuncConfig();
		log.info("CO_GetConfig_IWFunc() End, iw_func_lst.value.length=" + iw_func_lst.value.length);
		if (iw_func_lst.value == null) {
			iw_func_lst.value = new IWFuncConfigStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_IWFunc()

	@Override
	public int CO_GetConfig_IWUserProfile(final itransport.IWUserProfileConfigStructSeqHolder profile_lst) {
		log.info("CO_GetConfig_IWUserProfile() Start");
		profile_lst.value = UserLibHandling.getIWUserProfileConfig();
		log.info("CO_GetConfig_IWUserProfile() End, profile_lst.value.length=" + profile_lst.value.length);
		if (profile_lst.value == null) {
			profile_lst.value = new IWUserProfileConfigStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_IWUserProfile()

	@Override
	public int CO_Add_IWUser(final java.lang.String user_id, final itransport.IWUserConfigStruct iw_user_info) {
		log.info("CO_Add_IWUser() START, User ID=" + user_id);
		final int count = UserLibHandling.insertIWUser(user_id, iw_user_info);
		log.info("CO_Add_IWUser() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_IWUser()

	@Override
	public int CO_Modify_IWUser(final java.lang.String user_id, final itransport.IWUserConfigStruct iw_user_info) {
		log.info("CO_Modify_IWUser() START, User ID=" + user_id);
		final int count = UserLibHandling.updateIWUser(user_id, iw_user_info);
		log.info("CO_Modify_IWUser() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_IWUser()

	@Override
	public int CO_Delete_IWUser(final java.lang.String user_id, final java.lang.String iw_user_id) {
		log.info("CO_Delete_IWUser() START, User ID=" + user_id);
		final int count = UserLibHandling.deleteIWUser(user_id, iw_user_id);
		log.info("CO_Delete_IWUser() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_IWUser()

	@Override
	public int CO_Add_IWUserProfile(final java.lang.String user_id,
			final itransport.IWUserProfileConfigStruct profile_info) {
		log.info("CO_Add_IWUserProfile() START, User ID=" + user_id);
		final int count = UserLibHandling.insertIWUserProfile(user_id, profile_info);
		log.info("CO_Add_IWUserProfile() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_IWUserProfile

	@Override
	public int CO_Modify_IWUserProfile(final java.lang.String user_id,
			final itransport.IWUserProfileConfigStruct profile_info) {
		log.info("CO_Modify_IWUserProfile() START, User ID=" + user_id);
		final int count = UserLibHandling.updateIWUserProfile(user_id, profile_info);
		log.info("CO_Modify_IWUserProfile() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_IWUserProfile()

	@Override
	public int CO_Delete_IWUserProfile(final java.lang.String user_id, final java.lang.String profile_id) {
		log.info("CO_Delete_IWUserProfile() START, User ID=" + user_id + ", profile_id=" + profile_id);
		final int count = UserLibHandling.deleteIWUserProfile(user_id, profile_id);
		log.info("CO_Delete_IWUserProfile() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_IWUserProfile()

	@Override
	public int CO_GetConfig_TTDThreshold(final itransport.TTDThresholdStructSeqHolder thrd_lst) {
		log.info("CO_GetConfig_TTDThreshold() START");
		thrd_lst.value = TTDThresholdHandling.getTTDThresholds();
		log.info("CO_GetConfig_TTDThreshold() END, thrd_lst.length=" + thrd_lst.value.length);
		if (thrd_lst.value == null) {
			thrd_lst.value = new TTDThresholdStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_TTDThreshold()

	@Override
	public int CO_Get_TTDThreshold(final java.lang.String eqt_id, final itransport.TTDThresholdStructHolder thrd_lst) {
		log.info("CO_Get_TTDThreshold() START, eqt_id=" + eqt_id);
		thrd_lst.value = TTDThresholdHandling.getTTDEquipThreshold(eqt_id);
		log.info("CO_Get_TTDThreshold() END, thrd_lst.TTT_LIST.length=" + thrd_lst.value.TTT_LIST.length);
		if (thrd_lst.value == null) {
			thrd_lst.value = new TTDThresholdStruct("", "", new TTThresholdStruct[0]);
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_TTDThreshold

	@Override
	public int CO_Modify_TTDThreshold(final java.lang.String user_id, final java.lang.String eqt_id,
			final itransport.TTDThresholdStruct thrd) {
		log.info("CO_Modify_TTDThreshold() START, User ID=" + user_id + ", eqt_id=" + eqt_id + ", thrd.TTT_LIST.length="
				+ thrd.TTT_LIST.length);
		final int count = TTDThresholdHandling.updateTTDThreshold(user_id, eqt_id, thrd);
		log.info("CO_Modify_TTDThreshold() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_TTDThreshold

	@Override
	public int CO_GetFactor_TTDThreshold(final org.omg.CORBA.FloatHolder max_factor,
			final org.omg.CORBA.FloatHolder min_factor) {
		log.info("CO_GetFactor_TTDThreshold() START");
		max_factor.value = Configs.getTTDThresholdMaxFactor();
		min_factor.value = Configs.getTTDThresholdMinFactor();
		log.info(
				"CO_GetFactor_TTDThreshold() END, max_factor=" + max_factor.value + ", min_factor=" + min_factor.value);

		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_Get_VMSDefMsg(final java.lang.String eqt_id, final org.omg.CORBA.StringHolder def_msg) {
		log.info("CO_Get_VMSDefMsg() START, eqt_id=" + eqt_id);
		def_msg.value = VMSLibHandling.getVMSDefaultMsg(eqt_id);
		log.info("CO_Get_VMSDefMsg() END, def_msg=" + def_msg.value);
		if (def_msg.value == null) {
			def_msg.value = "";
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_VMSDefMsg

	@Override
	public int CO_Modify_VMSDefMsg(final java.lang.String user_id, final java.lang.String eqt_id,
			final java.lang.String def_msg) {
		log.info("CO_Modify_VMSDefMsg() START, User ID=" + user_id + ", eqt_id=" + eqt_id + ", def_msg=" + def_msg);
		final int ret = VMSLibHandling.updateVMSDefaultMsg(user_id, eqt_id, def_msg);

		CO_EA_Default_VMSMSG_Set(eqt_id, def_msg);

		log.info("CO_Modify_VMSDefMsg() End");
		return ret;
	} // end CO_Modify_VMSDefMsg()

	@Override
	public int CO_GetConfig_Recipients(final itransport.RecipientStructSeqHolder recp_lst) {
		log.info("CO_GetConfig_Recipients() START");
		recp_lst.value = RecipientLibHandling.getConfigRecipients();
		log.info("CO_GetConfig_Recipients() END, recp_lst.length=" + recp_lst.value.length);
		if (recp_lst.value == null) {
			recp_lst.value = new RecipientStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // CO_GetConfig_Recipients()

	@Override
	public int CO_GetConfig_RecipientGroups(final itransport.RecipientGroupStructSeqHolder grp_lst) {
		log.info("CO_GetConfig_RecipientGroups() START");
		grp_lst.value = RecipientLibHandling.getConfigRecipientGroups();
		log.info("CO_GetConfig_RecipientGroups() END, grp_lst.length=" + grp_lst.value.length);
		if (grp_lst.value == null) {
			grp_lst.value = new RecipientGroupStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_RecipientGroups

	@Override
	public int CO_GetConfig_RGMappings(final itransport.RGMappingStructSeqHolder rg_lst) {
		log.info("CO_GetConfig_RGMappings() START");
		rg_lst.value = RecipientLibHandling.getConfigRGMappings();
		log.info("CO_GetConfig_RGMappings() END, rg_lst.length=" + rg_lst.value.length);
		if (rg_lst.value == null) {
			rg_lst.value = new RGMappingStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_RGMappings()

	@Override
	public int CO_Add_Recipient(final java.lang.String user_id, final itransport.RecipientStruct recp) {
		log.info("CO_Add_Recipient() START, User ID=" + user_id + ", Recp Name=" + recp.NAME);
		final int count = RecipientLibHandling.insertRecipient(user_id, recp);
		log.info("CO_Add_Recipient() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_Recipient()

	@Override
	public int CO_Modify_Recipient(final java.lang.String user_id, final itransport.RecipientStruct recp) {
		log.info("CO_Modify_Recipient() START, User ID=" + user_id + ", Recp Name=" + recp.NAME);
		final int count = RecipientLibHandling.updateRecipient(user_id, recp);
		log.info("CO_Modify_Recipient() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_Recipient()

	@Override
	public int CO_Delete_Recipient(final java.lang.String user_id, final java.lang.String recp_name) {
		log.info("CO_Delete_Recipient() START, User ID=" + user_id + ", Recp Name=" + recp_name);
		final int count = RecipientLibHandling.deleteRecipient(user_id, recp_name);
		log.info("CO_Delete_Recipient() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_Recipient()

	@Override
	public int CO_Add_RecipientGroup(final java.lang.String user_id, final itransport.RecipientGroupStruct rg) {
		log.info("CO_Add_RecipientGroup() START, User ID=" + user_id + ", Group=" + rg.GROUP_ID);
		final int count = RecipientLibHandling.insertRecipientGroup(user_id, rg);
		log.info("CO_Add_RecipientGroup() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_RecipientGroup()

	@Override
	public int CO_Delete_RecipientGroup(final java.lang.String user_id, final java.lang.String grp_id) {
		log.info("CO_Delete_RecipientGroup() START, User ID=" + user_id + ", Group ID=" + grp_id);
		final int count = RecipientLibHandling.deleteRecipientGroup(user_id, grp_id);
		log.info("CO_Delete_RecipientGroup() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_RecipientGroup()

	@Override
	public int CO_UpdateList_RGMapping(final java.lang.String user_id, final itransport.RGMappingStruct[] rg_lst) {
		log.info("CO_UpdateList_RGMapping() START, User ID=" + user_id + ", rg_lst.length=" + rg_lst.length);
		final int count = RecipientLibHandling.updateRecipientGroupMapping(user_id, rg_lst);
		log.info("CO_UpdateList_RGMapping() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_UpdateList_RGMapping()

	@Override
	public int CO_GetConfig_PicCode(final itransport.PicCodeStructSeqHolder picc_lst) {
		log.info("CO_GetConfig_PicCode() START, picc_lst.length=" + picc_lst.value.length);
		picc_lst.value = PicCodeHandling.getConfig();
		log.info("CO_GetConfig_PicCode() END");
		if (picc_lst.value == null) {
			picc_lst.value = new PicCodeStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_PicCode()

	@Override
	public int CO_Add_PicCode(final java.lang.String user_id, final itransport.PicCodeStruct picc) {
		log.info("CO_Add_PicCode() START, User ID=" + user_id + ", picc.CODE_ID=" + picc.CODE_ID);
		final int count = PicCodeHandling.insertPicCode(user_id, picc);
		log.info("CO_Add_PicCode() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_PicCode

	@Override
	public int CO_Modify_PicCode(final java.lang.String user_id, final itransport.PicCodeStruct picc) {
		log.info("CO_Modify_PicCode() START, User ID=" + user_id + ", picc.CODE_ID=" + picc.CODE_ID);
		final int count = PicCodeHandling.modifyPicCode(user_id, picc);
		log.info("CO_Modify_PicCode() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_PicCode()

	@Override
	public int CO_Delete_PicCode(final java.lang.String user_id, final short code_id) {
		log.info("CO_Delete_PicCode() START, User ID=" + user_id + ", code_id=" + code_id);
		final int count = PicCodeHandling.deletePicCode(user_id, code_id);
		log.info("CO_Delete_PicCode() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_PicCode()

	@Override
	public int CO_GetConfig_ITSPicCode(final java.lang.String its_id, final java.lang.String pic_type,
			final itransport.ITSPicCodeStructSeqHolder picc_lst) {
		log.info("CO_GetConfig_ITSPicCode() START, its_id=" + its_id + ", pic_type=" + pic_type);
		picc_lst.value = PicCodeHandling.getConfigITS(its_id, pic_type);
		log.info("CO_GetConfig_ITSPicCode() END, picc_lst.length=" + picc_lst.value.length);
		if (picc_lst.value == null) {
			picc_lst.value = new ITSPicCodeStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_ITSPicCode()

	@Override
	public int CO_Add_ITSPicCode(final java.lang.String user_id, final itransport.ITSPicCodeStruct picc) {
		log.info("CO_Add_PicCodeITS() START, User ID=" + user_id + ", picc.CODE_ID=" + picc.CODE_ID);
		final int count = PicCodeHandling.insertPicCodeITS(user_id, picc);
		log.info("CO_Add_PicCodeITS() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_ITSPicCode

	@Override
	public int CO_Modify_ITSPicCode(final java.lang.String user_id, final itransport.ITSPicCodeStruct picc) {
		log.info("CO_Modify_ITSPicCode() START, User ID=" + user_id + ", picc.CODE_ID=" + picc.CODE_ID);
		final int count = PicCodeHandling.modifyPicCodeITS(user_id, picc);
		log.info("CO_Modify_ITSPicCode() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_ITSPicCode()

	@Override
	public int CO_Delete_ITSPicCode(final java.lang.String user_id, final itransport.ITSPicCodeStruct picc) {
		log.info("CO_Delete_ITSPicCode() START, User ID=" + user_id + ", picc.CODE_ID=" + picc.CODE_ID);
		final int count = PicCodeHandling.deletePicCodeITS(user_id, picc);
		log.info("CO_Delete_ITSPicCode() END");
		if (count == 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_ITSPicCode()
		// //////////////////////////////////////////////////////////////

	@Override
	public int CO_GetConfig_VmsMsgCate(final itransport.VMSMsgCateStructSeqHolder cate_lst) {
		log.info("CO_GetConfig_VmsMsgCate() START");
		cate_lst.value = VMSLibHandling.getVMSCategory();
		log.info("CO_GetConfig_VmsMsgCate() END, cate_lst.length=" + cate_lst.value.length);
		if (cate_lst.value == null) {
			cate_lst.value = new VMSMsgCateStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_VmsMsgCate()

	@Override
	public int CO_Get_TIDLibrary(final short eway_code, final int cate, final itransport.T_TID_SeqHolder tidmsg_lst) {
		log.info("CO_Get_TIDLibrary() START, eway_code=" + eway_code + ", cate=" + cate);
		tidmsg_lst.value = VMSLibHandling.getTIDLibrary(eway_code, cate);
		log.info("CO_Get_TIDLibrary() END, tidmsg_lst.length=" + tidmsg_lst.value.length);
		if (tidmsg_lst.value == null) {
			tidmsg_lst.value = new T_TID[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_TIDLibrary()

	@Override
	public int CO_Get_TMDLibrary(final short eway_code, final int cate, final itransport.T_TMD_SeqHolder tmdmsg_lst) {
		log.info("CO_Get_TMDLibrary() START, eway_code=" + eway_code + ", cate=" + cate);
		tmdmsg_lst.value = VMSLibHandling.getTMDLibrary(eway_code, cate);
		log.info("CO_Get_TMDLibrary() END, tmdmsg_lst.length=" + tmdmsg_lst.value.length);
		if (tmdmsg_lst.value == null) {
			tmdmsg_lst.value = new T_TMD[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_TMDLibrary()

	@Override
	public int CO_Get_TEDLibrary(final short eway_code, final int cate, final itransport.T_TED_SeqHolder tedmsg_lst) {
		log.info("CO_Get_TEDLibrary() START, eway_code=" + eway_code + ", cate=" + cate);
		tedmsg_lst.value = VMSLibHandling.getTEDLibrary(eway_code, cate);
		log.info("CO_Get_TEDLibrary() END, tedmsg_lst.length=" + tedmsg_lst.value.length);
		if (tedmsg_lst.value == null) {
			tedmsg_lst.value = new T_TED[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_TEDLibrary

	@Override
	public int CO_Get_TTDLibrary(final short eway_code, final int cate, final itransport.T_TTD_SeqHolder ttdmsg_lst) {
		log.info("CO_Get_TTDLibrary() START, eway_code=" + eway_code + ", cate=" + cate);
		ttdmsg_lst.value = VMSLibHandling.getTTDLibrary(eway_code, cate);
		log.info("CO_Get_TTDLibrary() END, ttdmsg_lst.length=" + ttdmsg_lst.value.length);
		if (ttdmsg_lst.value == null) {
			ttdmsg_lst.value = new T_TTD[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_TTDLibrary()

	@Override
	public int CO_Add_VMSCategory(final java.lang.String user_id, final java.lang.String cate_name,
			final org.omg.CORBA.IntHolder cate_lbl) {
		log.info("CO_Add_VMSCategory() START, User ID=" + user_id + ", Cate Name=" + cate_name);
		// create new category
		final int newLabel = VMSLibHandling.createVMSLibCat(user_id, cate_name);
		cate_lbl.value = newLabel;
		log.info("CO_Add_VMSCategory() END, cate_lbl=" + cate_lbl.value);
		if (newLabel <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_VMSCategory()

	@Override
	public int CO_Rename_VMSCategory(final java.lang.String user_id, final int cate_lbl,
			final java.lang.String cate_name) {
		log.info("CO_Rename_VMSCategory() START, User ID=" + user_id + ", Cate LBL=" + cate_lbl + ", Cate Name="
				+ cate_name);
		// create new category
		final int count = VMSLibHandling.updateVMSLibCat(user_id, cate_lbl, cate_name);
		log.info("CO_Rename_VMSCategory() END");
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Rename_VMSCategory

	@Override
	public int CO_Delete_VMSCategory(final java.lang.String user_id, final int cate_lbl) {
		log.info("CO_Delete_VMSCategory() START, User ID=" + user_id + ", Cate LBL=" + cate_lbl);
		// remove category
		final int count = VMSLibHandling.deleteVMSLibCat(user_id, cate_lbl);
		log.info("CO_Delete_VMSCategory() END");
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_VMSCategory()

	@Override
	public int CO_UpdateList_TIDLibrary(final java.lang.String user_id, final short eway_code, final int cate,
			final itransport.T_TID[] tidmsg_lst) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateList_TIDLibrary() START, User ID=" + user_id + ", eway_code=" + eway_code + ", cate" + cate
				+ ", tidmsg_lst.length=" + tidmsg_lst.length);
		final int ret = VMSLibHandling.handleUpdateTID(user_id, eway_code, cate, tidmsg_lst);
		log.info("CO_UpdateList_TIDLibrary() END, ret=" + ret);
		return ret;
	} // end CO_UpdateList_TIDLibrary()

	@Override
	public int CO_UpdateList_TMDLibrary(final java.lang.String user_id, final short eway_code, final int cate,
			final itransport.T_TMD[] tmdmsg_lst) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateList_TMDLibrary() START, User ID=" + user_id + ", eway_code=" + eway_code + ", cate" + cate
				+ ", tmdmsg_lst.length=" + tmdmsg_lst.length);
		final int ret = VMSLibHandling.handleUpdateTMD(user_id, eway_code, cate, tmdmsg_lst);
		log.info("CO_UpdateList_TMDLibrary() END, ret=" + ret);
		return ret;
	} // end CO_UpdateList_TMDLibrary()

	@Override
	public int CO_UpdateList_TEDLibrary(final java.lang.String user_id, final short eway_code, final int cate,
			final itransport.T_TED[] tedmsg_lst) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateList_TEDLibrary() START, User ID=" + user_id + ", eway_code=" + eway_code + ", cate" + cate
				+ ", tedmsg_lst.length=" + tedmsg_lst.length);
		final int ret = VMSLibHandling.handleUpdateTED(user_id, eway_code, cate, tedmsg_lst);
		log.info("CO_UpdateList_TEDLibrary() END, ret=" + ret);
		return ret;
	} // end CO_UpdateList_TEDLibrary()

	@Override
	public int CO_UpdateList_TTDLibrary(final java.lang.String user_id, final short eway_code, final int cate,
			final itransport.T_TTD[] ttdmsg_lst) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateList_TTDLibrary() START, User ID=" + user_id + ", eway_code=" + eway_code + ", cate" + cate
				+ ", ttdmsg_lst.length=" + ttdmsg_lst.length);
		final int ret = VMSLibHandling.handleUpdateTTD(user_id, eway_code, cate, ttdmsg_lst);
		log.info("CO_UpdateList_TTDLibrary() END, ret=" + ret);
		return ret;
	} // end CO_UpdateList_TTDLibrary()

	@Override
	public int CO_Import_VMSLibrary(final java.lang.String user_id, final java.lang.String[] msg_lst) {
		log.info("CO_Import_VMSLibrary() START, User ID=" + user_id + ", msg_lst.length=" + msg_lst.length);
		final boolean ret = VMSLibHandling.libraryImport(user_id, msg_lst);
		log.info("CO_Import_VMSLibrary() END, ret=" + ret);
		if (!ret) {
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Import_VMSLibrary()

	@Override
	public int CO_Export_VMSLibrary(final java.lang.String user_id, final itransport.StringSeqHolder msg_lst) {
		log.info("CO_Export_VMSLibrary() START, User ID=" + user_id);
		msg_lst.value = VMSLibHandling.libraryExport(user_id);
		log.debug("CO_Export_VMSLibrary(), Total items exported = [" + msg_lst.value.length + "]");
		log.info("CO_Export_VMSLibrary() END, msg_lst.length=" + msg_lst.value.length);
		if (msg_lst.value == null) {
			msg_lst.value = new String[0];
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Export_VMSLibrary()

	@Override
	public int CO_GetConfig_Eway(final itransport.EWayConfigStructSeqHolder eway_lst) {
		log.info("CO_GetConfig_Eway() START");
		eway_lst.value = MapLibHandling.getConfigEway();
		log.info("CO_GetConfig_Eway() END, eway_lst=" + eway_lst.value.length);
		if (eway_lst.value == null) {
			eway_lst.value = new EWayConfigStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_Eway

	@Override
	public int CO_GetConfig_GlideRegion(final itransport.RegionStructSeqHolder reg_lst) {
		log.info("CO_GetConfig_GlideRegion() START");
		reg_lst.value = MapLibHandling.getConfigGlideRegion();
		log.info("CO_GetConfig_GlideRegion() END, reg_lst.length=" + reg_lst.value.length);
		if (reg_lst.value == null) {
			reg_lst.value = new RegionStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_GlideRegion()

	@Override
	public int CO_GetConfig_GlideSite(final itransport.GlideSiteStructSeqHolder site_lst) {
		log.info("CO_GetConfig_GlideSite() START");
		site_lst.value = MapLibHandling.getConfigGlideSite();
		log.info("CO_GetConfig_GlideSite() END, site_lst.length=" + site_lst.value.length);
		if (site_lst.value == null) {
			site_lst.value = new GlideSiteStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_GlideSite()

	@Override
	public int CO_GetConfig_EmasEquipMapping(final itransport.EmasEqtLinkMappingStructSeqHolder wcs_link_lst) {
		log.info("CO_GetConfig_EmasEquipMapping() START");
		wcs_link_lst.value = MapLibHandling.getConfigEMASEqtMapping();
		log.info("CO_GetConfig_EmasEquipMapping() END, wcs_link_lst.length=" + wcs_link_lst.value.length);
		if (wcs_link_lst.value == null) {
			wcs_link_lst.value = new EmasEqtLinkMappingStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_EmasEquipMapping()

	@Override
	public int CO_Get_GlideDetLinkMapping(final int site_id, final short det_id,
			final org.omg.CORBA.IntHolder link_id) {
		log.info("CO_Get_GlideDetLinkMapping() START, site_id=" + site_id + ", det_id=" + det_id);
		link_id.value = MapLibHandling.getConfigGlideDetLinkMapping(site_id, det_id);
		log.info("CO_Get_GlideDetLinkMapping() END, link_id=" + link_id);
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Get_GlideDetLinkMapping()

	@Override
	public int CO_GetConfig_SaDetMapping(final itransport.GlideSaDetMappingStructSeqHolder sa_det_lst) {
		log.info("CO_GetConfig_SaDetMapping() START");
		sa_det_lst.value = MapLibHandling.getConfigSaDetmapping();
		log.info("CO_GetConfig_SaDetMapping() END, sa_det_lst.length=" + sa_det_lst.value.length);
		if (sa_det_lst.value == null) {
			sa_det_lst.value = new GlideSaDetMappingStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_SaDetMapping

	@Override
	public int CO_GetConfig_Zone(final itransport.ZoneStructSeqHolder zone_lst) {
		log.info("CO_GetConfig_Zone() START");
		zone_lst.value = MapLibHandling.getConfigZone();
		log.info("CO_GetConfig_Zone() END, zone_lst.length=" + zone_lst.value.length);
		if (zone_lst.value == null) {
			zone_lst.value = new ZoneStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_Zone

	@Override
	public int CO_Get_EqtZone(final java.lang.String eqt_id, final org.omg.CORBA.ByteHolder zone_id) {
		log.info("CO_Get_EqtZone() START, Zone ID" + zone_id + ", eqt_id=" + eqt_id);
		final int zoneID = MapLibHandling.getZoneFromEquip(eqt_id);
		zone_id.value = (byte) zoneID;
		log.info("CO_Get_EqtZone() END, zone_id=" + zone_id.value);
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Get_EqtZone

	@Override
	public int CO_Get_NodeZone(final int node_id, final org.omg.CORBA.ByteHolder zone_id) {
		log.info("CO_Get_NodeZone() START, Zone ID" + zone_id + ", node_id=" + node_id);
		final int zoneID = MapLibHandling.getZoneFromNode(node_id);
		zone_id.value = (byte) zoneID;
		log.info("CO_Get_NodeZone() END, zone_id=" + zone_id.value);
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Get_NodeZone

	@Override
	public int CO_Get_AvalancheFilter(final AvalanchFilterStructHolder filter) {
		log.info("CorbaServerIW.AvalanchFilterStructHolder() START");
		final EMAS_Avalanche_Item item = EMAS_AvalancheHandling.getCurrentAvalancheFiltering();
		filter.value = item.getFilterData();
		log.info("CorbaServerIW.AvalanchFilterStructHolder() End, filter=" + filter.value.toString().replace("\n", ""));
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short CO_GLIDE_SetCycleTime(final java.lang.String user_id, final int siteId, final short cycleTime,
			final short lockTime) {
		log.info("CO_GLIDE_SetCycleTime() START, User ID=" + user_id + ", siteId=" + siteId + ", cycleTime="
				+ cycleTime);
		final short ret = GlideLockListHandling.SetCycleTime(user_id, siteId, cycleTime, lockTime);
		log.info("CO_GLIDE_SetCycleTime() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_ClearCycleTimeLock(final java.lang.String user_id, final int siteId) {
		log.info("CO_GLIDE_ClearCycleTimeLock() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = GlideLockListHandling.ClearCycleTimeLock(user_id, siteId);
		log.info("CO_GLIDE_ClearCycleTimeLock() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_SetSplitPlan(final java.lang.String user_id, final int siteId, final short splitPlan,
			final short lockTime) {
		log.info("CO_GLIDE_SetSplitPlan() START, User ID=" + user_id + ", siteId=" + siteId + ", splitPlan=" + splitPlan
				+ ", lockTime" + lockTime);
		final short ret = GlideLockListHandling.SetSplitPlan(user_id, siteId, splitPlan, lockTime);
		log.info("CO_GLIDE_SetSplitPlan() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_ClearSplitPlanLock(final java.lang.String user_id, final int siteId) {
		log.info("CO_GLIDE_ClearSplitPlanLock() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = GlideLockListHandling.ClearSplitPlanLock(user_id, siteId);
		log.info("CO_GLIDE_ClearSplitPlanLock() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_SetLinkPlan(final java.lang.String user_id, final int siteId, final short linkPlan,
			final short offset, final short lockTime) {
		log.info("CO_GLIDE_SetLinkPlan() START, User ID=" + user_id + ", siteId=" + siteId + ", linkPlan=" + linkPlan
				+ ", offset" + offset + ", lockTime" + lockTime);
		final short ret = GlideLockListHandling.SetLinkPlan(user_id, siteId, linkPlan, offset, lockTime);
		log.info("CO_GLIDE_SetLinkPlan() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_ClearLinkPlanLock(final java.lang.String user_id, final int siteId) {
		log.info("CO_GLIDE_ClearLinkPlanLock() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = GlideLockListHandling.ClearLinkPlanLock(user_id, siteId);
		log.info("CO_GLIDE_ClearLinkPlanLock() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_SetMD(final java.lang.String user_id, final int siteId, final short select,
			final short lockTime) {
		log.info("CO_GLIDE_SetMD() START, User ID=" + user_id + ", siteId=" + siteId + ", select=" + select
				+ ", lockTime" + lockTime);
		final short ret = GlideLockListHandling.SetMD(user_id, siteId, select, lockTime);
		log.info("CO_GLIDE_SetMD() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_ClearMDLock(final java.lang.String user_id, final int siteId) {
		log.info("CO_GLIDE_ClearMDLock() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = GlideLockListHandling.ClearMDLock(user_id, siteId);
		log.info("CO_GLIDE_ClearMDLock() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_SetActivePhaseSplit(final java.lang.String user_id, final int siteId, final char phaseId,
			final short splitChange, final short changeType, final short lockTime) {
		log.info("CO_GLIDE_SetActivePhaseSplit() START, User ID=" + user_id + ", siteId=" + siteId + ", phaseId="
				+ phaseId + ", splitChange" + splitChange + ", changeType=" + changeType + ", lockTime=" + lockTime);
		final short ret = GlideLockListHandling.SetActivePhaseSplit(user_id, siteId, phaseId, splitChange, changeType,
				lockTime);
		log.info("CO_GLIDE_SetActivePhaseSplit() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_ClearActivePhaseSplitLock(final java.lang.String user_id, final int siteId) {
		log.info("CO_GLIDE_ClearActivePhaseSplitLock() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = GlideLockListHandling.ClearActivePhaseSplitLock(user_id, siteId);
		log.info("CO_GLIDE_ClearActivePhaseSplitLock() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_SetOffsetPlan(final java.lang.String user_id, final int siteId, final short offsetPlan,
			final short lockTime) {
		log.info("CO_GLIDE_SetOffsetPlan() START, User ID=" + user_id + ", siteId=" + siteId + ", offsetPlan="
				+ offsetPlan + ", lockTime" + lockTime);
		final short ret = GlideLockListHandling.SetOffsetPlan(user_id, siteId, offsetPlan, lockTime);
		log.info("CO_GLIDE_SetOffsetPlan() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_ClearOffsetPlanLock(final java.lang.String user_id, final int siteId) {
		log.info("CO_GLIDE_ClearOffsetPlanLock() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = GlideLockListHandling.ClearOffsetPlanLock(user_id, siteId);
		log.info("CO_GLIDE_ClearOffsetPlanLock() End, ret=" + ret);
		return ret;
	}

	@Override
	public short CO_GLIDE_GetSiteFullStatus(final java.lang.String user_id, final int siteId,
			final itransport.SiteFullStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSiteFullStatus() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = CorbaClientGLIDE.OG_getSiteFullStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSiteFullStatus() End, ret=" + ret + ", siteStatus="
				+ siteStatus.value.toString().replaceAll("\n", ""));
		return ret;
	}

	@Override
	public short CO_GLIDE_GetSiteSummaryStatus(final java.lang.String user_id, final int siteId,
			final itransport.SiteSummaryStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSiteSummaryStatus() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = CorbaClientGLIDE.OG_getSiteSummaryStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSiteSummaryStatus() End, ret=" + ret + ", siteStatus="
				+ siteStatus.value.toString().replaceAll("\n", ""));
		return ret;
	}

	@Override
	public short CO_GLIDE_GetSitePhaseStatus(final java.lang.String user_id, final int siteId,
			final itransport.SitePhaseStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSitePhaseStatus() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = CorbaClientGLIDE.OG_getSitePhaseStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSitePhaseStatus() End, ret=" + ret + ", siteStatus="
				+ siteStatus.value.toString().replaceAll("\n", ""));
		return ret;
	}

	@Override
	public short CO_GLIDE_GetSitePlanStatus(final java.lang.String user_id, final int siteId,
			final itransport.SitePlanStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSitePlanStatus() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = CorbaClientGLIDE.OG_getSitePlanStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSitePlanStatus() End, ret=" + ret + ", siteStatus="
				+ siteStatus.value.toString().replaceAll("\n", ""));
		return ret;
	}

	@Override
	public short CO_GLIDE_GetSiteCycleTimeStatus(final java.lang.String user_id, final int siteId,
			final org.omg.CORBA.ShortHolder nomCl, final org.omg.CORBA.ShortHolder reqCl) {
		log.info("CO_GLIDE_GetSiteCycleTimeStatus() START, User ID=" + user_id + ", siteId=" + siteId);
		final short ret = CorbaClientGLIDE.OG_getSiteCycleTimeStatus(siteId, nomCl, reqCl);
		log.info("CO_GLIDE_GetSiteCycleTimeStatus() End, ret=" + ret + ", nomCl=" + nomCl.value + ", reqCl="
				+ reqCl.value);
		return ret;
	}

	@Override
	public int CO_Get_Action_List(final java.lang.String user_id, final java.lang.String regionID,
			final itransport.StringSeqHolder act_list) {
		log.info("CO_Get_Action_List() START, usrID = " + user_id + ", regionID = " + regionID);
		act_list.value = PPHandling.getActionList(regionID);
		log.info("CO_Get_Action_List() End, act_list.length=" + act_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_Get_Command_List(final java.lang.String user_id, final java.lang.String actionID,
			final itransport.StringSeqHolder cmd_list) {
		log.info("CO_Get_Commnad_List() START, usrID = " + user_id + ", regionID = " + actionID);
		cmd_list.value = PPHandling.getCommandList(actionID);
		log.info("CO_Get_Commnad_List() End, cmd_list.length=" + cmd_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetCurrentTechAlarms(final itransport.Tech_Alarm_SeqHolder alarm_lst) {
		log.info("CO_GetCurrentTechAlarms() Start");
		alarm_lst.value = TechAlarmHandling.getCurrentAlarms();
		log.info("CO_GetCurrentTechAlarms() End, len=" + alarm_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_TechAlarm_Ack(final java.lang.String user_id, final java.lang.String alarmID) {
		log.info("CO_TechAlarm_Ack() Start, User Id=" + user_id + ", Alarm ID=" + alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.handleAckFromIW(user_profile, alarmID);
		log.info("CO_TechAlarm_Ack() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_TechAlarm_Clear(final java.lang.String user_id, final java.lang.String alarmID) {
		log.info("CO_TechAlarm_Clear() Start, User Id=" + user_id + ", Alarm ID=" + alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.handleClearanceFromIW(user_profile, alarmID);
		log.info("CO_TechAlarm_Clear() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_ReadingAlarm_Clear(final java.lang.String user_id, final java.lang.String alarmID) {
		log.info("CO_ReadingAlarm_Clear() Start, User Id=" + user_id + ", Alarm ID=" + alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = ReadingAlarmHandling.handleClearanceFromIW(user_profile, alarmID);
		log.info("CO_ReadingAlarm_Clear() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_TechAlarm_False(final java.lang.String user_id, final java.lang.String alarmID) {
		// when operator find an alarm false, he/she will delete this alarm
		// see 8.3.6.31 Operator deletes a technical alarm
		log.info("CO_TechAlarm_False() Start, User Id=" + user_id + ", Alarm ID=" + alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = TechAlarmHandling.handleFalseFromIW(user_profile, alarmID);
			log.info("CO_TechAlarm_False() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_GetCurrentReadingAlarms(final itransport.Reading_Alarm_SeqHolder alarm_lst) {
		log.info("CO_GetCurrentReadingAlarms() Start");
		alarm_lst.value = ReadingAlarmHandling.getRreadingAlarmList();
		log.info("CO_GetCurrentReadingAlarms() End length=" + alarm_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetHistTechAlarms(final String AlarmSource, final long StartDate, final long EndDate,
			final itransport.Tech_Alarm_SeqHolder alarm_lst) {
		try {
			log.info("CO_GetHistTechAlarms() START, Source=" + AlarmSource + ", StartDate=" + new Date(StartDate)
					+ ", EndDate=" + new Date(EndDate));
			final Tech_Alarm[] ret = TechAlarmHandling.getHisTechAlarms(AlarmSource, StartDate, EndDate);

			if (ret != null) {
				alarm_lst.value = ret;
				log.info("CO_GetHistTechAlarms() END, alarm_lst.length=" + alarm_lst.value.length);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				alarm_lst.value = new Tech_Alarm[0];
				log.warn("CO_GetHistTechAlarms() END, alarm_lst=null");
				return GlobalVars.RETURN_FAILED;
			}
		} catch (final Exception e) {
			log.error("CO_GetHistTechAlarms", e);
		}

		return GlobalVars.RETURN_FAILED;
	} // end CO_GetHistTechAlarms()

	@Override
	public int CO_GetCurrentTrafficAlerts(final itransport.Traffic_Alert_SeqHolder alert_lst) {
		log.info("CO_GetCurrentTrafficAlerts() Start");
		alert_lst.value = TrafficAlertHandling.getCurrentAlerts();
		log.info("CO_GetCurrentTrafficAlerts() End. alert_lst size =" + alert_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_TrafficAlert_Ack(final java.lang.String user_id, final java.lang.String alertID, final char qualif) {
		log.info("CO_TrafficAlert_Ack() Start, User ID=" + user_id + ", alertID=" + alertID + ", qualif=" + qualif);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		TrafficAlertHandling.handleAck(user_profile, alertID, qualif);
		log.info("CO_TrafficAlert_Ack() End");
		return 0;
	}

	@Override
	public int CO_GetHistTrafficAlerts(final String AlertSource, final long StartDate, final long EndDate,
			final itransport.Traffic_Alert_SeqHolder alert_lst) {
		try {

			log.info("CO_GetHistTechAlerts() START, Source=" + AlertSource + ", StartDate=" + new Date(StartDate)
					+ ", EndDate=" + new Date(EndDate));
			alert_lst.value = TrafficAlertHandling.getHistTrafficAlerts(AlertSource, StartDate, EndDate);
			if (alert_lst.value == null) {
				log.warn("CO_GetHistTechAlerts() END, alert_lst=null");
				alert_lst.value = new Traffic_Alert[0];
				return GlobalVars.RETURN_FAILED;
			} else {
				log.info("CO_GetHistTechAlerts() END, alert_lst.length=" + alert_lst.value.length);
				return GlobalVars.RETURN_SUCCESS;
			}

		} catch (final Exception e) {
			log.error("CO_GetHistTechAlarms", e);
		}

		return GlobalVars.RETURN_FAILED;
	} // end CO_GetHistTrafficAlerts

	@Override
	public int CO_ViewTrafficAlert(final java.lang.String user_id, final java.lang.String alertID,
			final java.lang.String monID) {
		log.info("CO_ViewTrafficAlert() START, User ID=" + user_id + ", alertID=" + alertID + ", monID=" + monID);

		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// check if alert exists in buffer
		if (!TrafficAlertHandling.isAlertInBuffer(alertID)) {
			log.warn("CO_ViewTrafficAlert(), Alert [" + alertID + "] does not exist in buffer.");
			return GlobalVars.RETURN_FAILED;
		}

		final TrafficAlertCamInfo cameraInfo = TrafficAlertHandling.getCameraInfo(alertID);
		if (cameraInfo == null) {
			log.warn("CO_ViewTrafficAlert(), Unable to obtain a camera from Alert [" + alertID + "]");
			return GlobalVars.RETURN_CAMERA_NOT_FOUND;
		}

		final boolean success = VideoHandling.setCameraToMonitor(user_profile, cameraInfo, monID);

		if (success) {
			log.debug("Camera [" + cameraInfo.getCameraID() + "] set to monitor[" + monID + "] command sent to EMAS");
			log.info("CO_ViewTrafficAlert() End");
			return GlobalVars.RETURN_SUCCESS;
		}
		log.info("CO_ViewTrafficAlert() Failed");
		return GlobalVars.RETURN_FAILED;
	} // end CO_ViewTrafficAlert

	@Override
	public int CO_ViewIR(final String user_id, final int ir_id, final String monID) {
		log.info("CO_ViewIR() Start, User ID=" + user_id + ", IR ID=" + ir_id + ", monID=" + monID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final TrafficAlertCamInfo cameraInfo = IRHandling.getCameraInfo(ir_id);
		if (cameraInfo == null) {
			log.warn("CO_ViewIR(), Unable To Find a Camera For IR ID=" + ir_id);
			return GlobalVars.RETURN_CAMERA_NOT_FOUND;
		}
		int ret;
		if (VideoHandling.setCameraToMonitor(user_profile, cameraInfo, monID)) {
			ret = GlobalVars.RETURN_SUCCESS;
		} else {
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_ViewIR() End, ret=" + ret);
		return ret;
	}

	/* be called when an ir to be closed */
	@Override
	public int CO_IR_Finish(final java.lang.String user_id, final int ir_id) {
		log.info("CO_IR_Finish() Start, User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = IRHandling.handleFinish(user_profile, ir_id);
			log.info("CO_IR_Finish() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_IP_Activate(final java.lang.String user_id, final int irID, final int apID,
			final java.lang.String execID, final itransport.structIPCmd[] cmd_list) {
		// 8.5.2.12 OI engine receives an activated inference plan from CCM
		log.info("CO_IP_Activate() Start, User ID=" + user_id + ", IR ID=" + irID + ", AP ID=" + apID + ", execID="
				+ execID + ", cmd_list.length=" + cmd_list.length);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		int ret;
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			ret = IPHandling.handleIPActivate(user_profile, irID, apID, execID, cmd_list);
			log.info("CO_IP_Activate() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_GetIRIDByELSID(final String user_id, final int els_id) {
		log.info("CO_GetIRIDByELSID() Start, User ID=" + user_id + ", ELS ID=" + els_id);
		int ret;
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			ret = IRHandling.getIRIDByELSID(els_id);
		}
		log.info("CO_GetIRIDByELSID() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_ReleaseIR(final java.lang.String user_id, final int ir_id) {
		log.info("CO_ReleaseIR() Start, User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		int ret;
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// to unlock IR
		if (IR_Lock_Buffer.unlock(user_id, ir_id)) {
			ret = GlobalVars.RETURN_SUCCESS;
		} else {
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_ReleaseIR() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetCurrentIRUser(final String current_userid, final int irID,
			final org.omg.CORBA.StringHolder old_userid, final org.omg.CORBA.StringHolder iwID) {
		log.info("CO_GetCurrentIRUser() Start, requested by " + current_userid + " for IR:" + irID);

		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(current_userid);
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_GetCurrentIRUser() User Profile Not Found for User ID=" + current_userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final UserProfile current_user = IR_Lock_Buffer.getIRCurrentUser(user_profile, irID);
		String uid, iw_id;
		if (current_user != null) {
			uid = current_user.getUserID();
			iw_id = current_user.getIwID();
		} else {
			uid = "NoRight2ManageIR";
			iw_id = "";
		}

		old_userid.value = uid;
		iwID.value = iw_id;

		log.info("CO_GetCurrentIRUser() End, IR is blocked by " + uid + "@" + iw_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetConfig_PrdPlanList(final short pp_type, final short pp_zone, final short fire_mode,
			final short activation_flag, final itransport.PrdPlanHeaderStructSeqHolder pp_lst) {
		// pp_type: 0--emas, 1--glide, 2--mixed, 3 ST
		// pp_zone: -1--all
		log.info("CO_GetConfig_PrdPlanList() START, PP Type=" + pp_type + ", Zone=" + pp_zone + ", Fire Mode="
				+ fire_mode + ", Act Flag=" + activation_flag);
		int ret;
		final itransport.PrdPlanHeaderStruct[] data = PPHandling.getPrdPlanList(pp_type, pp_zone, fire_mode,
				activation_flag);
		if (data == null) {
			pp_lst.value = new PrdPlanHeaderStruct[0];
			log.info("CO_GetConfig_PrdPlanList() No PP Found For PP Type=" + pp_type + ", Fire Mode=" + fire_mode
					+ ", Act Flag=" + activation_flag);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			pp_lst.value = data;
			ret = GlobalVars.RETURN_SUCCESS;
		}

		for (final PrdPlanHeaderStruct p : pp_lst.value) {
			log.debug("PredPlan :" + p.toString());
		}

		log.info("CO_GetConfig_PrdPlanList() END, pp_lst.length=" + pp_lst.value.length);
		return ret;
	} // end CO_GetConfig_PrdPlanList()

	@Override
	public int CO_Get_PrdPlan(final int PPId, final itransport.PrdPlanStructHolder pp) {
		log.info("CO_Get_PrdPlan() START, PP ID=" + PPId);
		int ret;
		final PrdPlanStruct data = PPHandling.getPrdPlan(PPId);
		if (data == null) {
			/******** ver 6.28 *********/
			// PrdPlanHeaderStruct header = new PrdPlanHeaderStruct(0, "",
			// (short) 0, 0, (short) 0, (short) 0, (short) 0);
			final PrdPlanHeaderStruct header = new PrdPlanHeaderStruct(0, "", (short) 0, 0, (short) 0, (short) 0,
					(short) 0, (short) -1);
			// ////////////////////////////

			final PPCmdStruct[] cmdList = new PPCmdStruct[0];
			pp.value = new PrdPlanStruct(header, cmdList);
			log.info("CO_Get_PrdPlan(), PP Not Found for PP ID=" + PPId);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			pp.value = data;
			ret = GlobalVars.RETURN_SUCCESS;
		}
		log.info("CO_Get_PrdPlan() END, pp=" + pp.value.PP_HEADER.PP);
		return ret;
	} // end CO_Get_PrdPlan()

	@Override
	public int CO_GetConfig_SchPrdPlanList(final itransport.SchedulePrdPlanStructSeqHolder sch_pp_lst) {
		log.info("CO_GetConfig_SchPrdPlanList() START");
		final SchedulePrdPlanStruct[] ret = PPHandling.getSchdulePlanList();
		if (ret == null) {
			sch_pp_lst.value = new SchedulePrdPlanStruct[0];
			log.warn("CO_GetConfig_SchPrdPlanList() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			sch_pp_lst.value = ret;
			log.info("CO_GetConfig_SchPrdPlanList() END, ret.length=" + sch_pp_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_SchPrdPlanList()

	@Override
	public int CO_Get_SchPrdPlan(final int PPId, final itransport.SchedulePrdPlanStructSeqHolder sch_pp_lst) {

		log.info("CO_Get_SchPrdPlan() START, PP ID=" + PPId);
		final itransport.SchedulePrdPlanStruct[] ret = PPHandling.getSchedule(PPId);

		if (ret == null) {
			log.info("CO_Get_SchPrdPlan(), Schedule Not Found For Predefined Plan=" + PPId);
			sch_pp_lst.value = new SchedulePrdPlanStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			sch_pp_lst.value = ret;
			log.info("CO_Get_SchPrdPlan() END, ret.length=" + sch_pp_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_SchPrdPlan()

	@Override
	public int CO_Get_ResPrdPlan(final int PPId, final itransport.ResponsePrdPlanStructSeqHolder res_pp_lst) {
		log.info("CO_Get_ResPrdPlan() START, PP ID=" + PPId);
		res_pp_lst.value = PPHandling.getResponse(PPId);
		if (res_pp_lst.value == null) {
			res_pp_lst.value = new ResponsePrdPlanStruct[0];
			log.warn("CO_Get_ResPrdPlan() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_ResPrdPlan() END, res_pp_lst.length=" + res_pp_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_ResPrdPlan()

	@Override
	public int CO_Add_PrdPlan(final java.lang.String user_id, final itransport.PrdPlanStruct pp,
			final org.omg.CORBA.IntHolder ppID, final org.omg.CORBA.IntHolder extID) {
		log.info("CO_Add_PrdPlan() START" + ", User ID=" + user_id + ", pp=" + pp.PP_HEADER.PP);

		final PrdPlanStruct data = PPHandling.createPrdPlan(user_id, pp);

		if (data != null) {
			ppID.value = data.PP_HEADER.PP_ID;
			extID.value = data.PP_HEADER.EXTERNAL_ID;
			log.info("CO_Add_PrdPlan() END, ppID=" + ppID.value + ", extID=" + extID.value);
			if (ppID.value != GlobalVars.RETURN_FAILED) {
				return GlobalVars.RETURN_SUCCESS;
			}
		} else {
			log.warn("CO_Add_PrdPlan() END, data=null");
			return GlobalVars.RETURN_FAILED;
		}

		return GlobalVars.RETURN_FAILED;
	} // end CO_Add_PrdPlan()

	@Override
	public int CO_Modify_PrdPlan(final java.lang.String user_id, final itransport.PrdPlanStruct pp) {
		int count = 0;
		log.info("CO_Modify_PrdPlan() START" + ", User ID=" + user_id + ", pp=" + pp.PP_HEADER.PP);
		count = PPHandling.updatePlan(user_id, pp);
		log.info("CO_Modify_PrdPlan() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_PrdPlan()

	@Override
	public int CO_Delete_PrdPlan(final java.lang.String user_id, final int PP_ID) {
		int count = 0;
		log.info("CO_Delete_PrdPlan() START" + ", User ID=" + user_id + " PP ID=" + PP_ID);
		count = PPHandling.deletePrdPlan(user_id, PP_ID);
		log.info("CO_Delete_PrdPlan() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_Add_SchedulePrdPlan(final java.lang.String user_id, final itransport.SchedulePrdPlanStruct sch_pp,
			final org.omg.CORBA.IntHolder sch_id) {
		int newID = 0;
		log.info("CO_Add_SchedulePrdPlan() START, User ID=" + user_id + ", sch_pp.SCHEDULE_ID=" + sch_pp.SCHEDULE_ID
				+ ", sch_pp.SCHEDULE_DATE=" + new Date(sch_pp.SCHEDULE_DATE));
		newID = PPHandling.createSchedule(user_id, sch_pp);
		sch_id.value = newID;
		log.info("CO_Add_SchedulePrdPlan() END, sch_id=" + sch_id.value);
		if (newID <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_SchedulePrdPlan

	@Override
	public int CO_Modify_SchedulePrdPlan(final java.lang.String user_id,
			final itransport.SchedulePrdPlanStruct sch_pp) {
		int count = 0;
		log.info("CO_Modify_SchedulePrdPlan() START, User ID=" + user_id + ", sch_pp.SCHEDULE_ID=" + sch_pp.SCHEDULE_ID
				+ ", sch_pp.SCHEDULE_DATE=" + new Date(sch_pp.SCHEDULE_DATE));
		count = PPHandling.modifySchedule(user_id, sch_pp);
		log.info("CO_Modify_SchedulePrdPlan() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_SchedulePrdPlan()

	@Override
	public int CO_Delete_SchedulePrdPlan(final java.lang.String user_id, final int ScheduleID) {
		int count = 0;
		log.info("CO_Delete_SchedulePrdPlan() START, User ID=" + user_id + " ScheduleID=" + ScheduleID);
		count = PPHandling.deleteSchedule(user_id, ScheduleID);
		log.info("CO_Delete_SchedulePrdPlan() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_SchedulePrdPlan()

	@Override
	public int CO_Add_ResponsePrdPlan(final java.lang.String user_id, final itransport.ResponsePrdPlanStruct res_pp,
			final org.omg.CORBA.IntHolder res_id) {
		log.info("CO_Add_ResponsePrdPlan() Start, User ID=" + user_id + ", res_pp.PP_ID=" + res_pp.PP_ID
				+ ", res_pp.RES_ID=" + res_pp.RES_ID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int newID = 0;
		newID = PPHandling.createResponse(user_profile, res_pp);
		res_id.value = newID;
		log.info("CO_Add_ResponsePrdPlan() END, newID=" + newID);
		if (newID <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Add_ResponsePrdPlan()

	@Override
	public int CO_Modify_ResponsePrdPlan(final java.lang.String user_id,
			final itransport.ResponsePrdPlanStruct res_pp) {
		log.info("CO_Modify_ResponsePrdPlan() Start, User ID=" + user_id + ", res_pp.PP_ID=" + res_pp.PP_ID
				+ ", res_pp.RES_ID=" + res_pp.RES_ID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int count = 0;
		count = PPHandling.modifyResponse(user_profile, res_pp);
		log.info("CO_Modify_ResponsePrdPlan() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Modify_ResponsePrdPlan()

	@Override
	public int CO_Delete_ResponsePrdPlan(final java.lang.String user_id, final int ResponseID) {
		log.info("CO_Delete_ResponsePrdPlan() Start, User ID=" + user_id + ", Response ID=" + ResponseID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int count = 0;
		count = PPHandling.deleteResponse(user_profile, ResponseID);
		log.info("CO_Delete_ResponsePrdPlan() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Delete_ResponsePrdPlan()

	@Override
	public int CO_PrdPlan_Activate(final java.lang.String user_id, final itransport.PrdPlanHeaderStruct planHeader,
			final java.lang.String execID, final int fireAreaID) {
		log.info("CO_PrdPlan_Activate() Start, User ID=" + user_id + ", Exec ID=" + execID + ", Fire Area ID="
				+ fireAreaID + ", PP=" + planHeader.PP);
		final int ret = PPHandling.activatePredefinedPlan(user_id, planHeader, execID, fireAreaID);
		log.info("CO_PrdPlan_Activate() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_PrdPlan_Release(final java.lang.String user_id, final itransport.PrdPlanHeaderStruct planHeader,
			final java.lang.String execID) {
		log.info("CO_PrdPlan_Release() Start, User ID=" + user_id + ", Exec ID=" + execID + ", PP=" + planHeader.PP);
		final int ret = PPHandling.releasePredefinedPlan(user_id, planHeader, execID);
		log.info("CO_PrdPlan_Release() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Put_LockList(final java.lang.String iwID, final itransport.LockListStruct[] lock_list) {
		log.info("CO_Put_LockList() Start, IW ID=" + iwID + ", lock_list.length=" + lock_list.length);
		// when IW connected with OI, it call this function to updata OI's
		// locklist buffer
		final int ret = GlideLockListHandling.Put_LockList(iwID, lock_list);
		log.info("CO_Put_LockList() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Switch_IW_GIS(final String user_id, final short onoff) {
		boolean ret, flag;
		log.info("CO_Switch_IW_GIS() START, User ID=" + user_id + ", onoff=" + onoff);

		if (onoff == 1) {
			flag = true;
		} else if (onoff == 0) {
			flag = false;
		} else { // unhandled parameter
			return GlobalVars.RETURN_FAILED;
		}

		ret = SwitchHandling.switchIWGIS(user_id, flag);
		if (ret == false) {
			return GlobalVars.RETURN_FAILED;
		}

		log.info("CO_Switch_IW_GIS() END");
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Switch_IW_GIS()

	@Override
	public int CO_Shutdown_OIM(final java.lang.String user_id) {
		log.info("CO_Shutdown_OIM() START, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("Unable to Get User Profile for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final boolean ret = GlobalVars.shutdownOIE(user_profile);
		log.info("CO_Shutdown_OIM() END, ret=" + ret);
		if (ret == true) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Shutdown_OIM()

	@Override
	public int CO_Cmd_Log(final java.lang.String user_id, final java.lang.String cmd_type,
			final java.lang.String cmd_detail) {
		log.info("CO_Cmd_Log() START, User ID=" + user_id + ", cmd_type=" + cmd_type + ", cmd_detail=" + cmd_detail);
		final boolean success = LogHandling.logOprCmd(user_id, cmd_type, cmd_detail);
		log.info("CO_Cmd_Log() End, ret=" + success);
		if (success) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Cmd_Log()

	@Override
	public int CO_Reload_OIE_Prop(final java.lang.String user_id) {
		log.info("CO_Reload_OIE_Prop() START, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final boolean ret = GlobalVars.reloadProperties(user_profile);
		log.info("CO_Reload_OIE_Prop() END, ret=" + ret);
		if (ret) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Reload_OIE_Prop()

	@Override
	public int CO_Get_EqtStatus(final String eqt_id, final AnyHolder status, final Equip_AckStatus_SeqHolder ackSeq) {
		log.info("CO_Get_EqtStatus() START, eqt_id=" + eqt_id);
		int result;
		try {
			status.value = EquipmentHandling.getEqtStatus(eqt_id);
			ackSeq.value = EMAS_AckStatus_Buffer.get(eqt_id);

			if (status.value == null) {
				throw new Exception("CO_Get_EqtStatus() status.value=null");
			} else {
				log.info("CO_Get_EqtStatus() END, ackSeq.length=" + ackSeq.value.length);
				result = GlobalVars.RETURN_SUCCESS;
			}
		} catch (Exception ex) {
			final org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
			status.value = any;
			log.error("CO_Get_EqtStatus() Failed", ex);
			result = GlobalVars.RETURN_FAILED;
		}

		return result;
	}

	@Override
	public int CO_Get_EqtStatus_ST(final String eqt_id, final AnyHolder status) {
		log.info("CO_Get_EqtStatus_ST() START, eqt_id=" + eqt_id);

		status.value = EquipmentHandling.getEqtStatus_ST(eqt_id);

		if (log.isDebugEnabled()) {
			log.debug(eqt_id + " - Status: " + status.value);
		}
		if (status.value == null) {
			final org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
			status.value = any;
			log.warn("CO_Get_EqtStatus_ST() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_EqtStatus_ST() END");
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_Update_FaxTempl(final java.lang.String user_id, final String templ_type,
			itransport.FaxIrItemStruct[] fax_itm_lst) {
		log.info("CO_Update_FaxTempl() START, User ID=" + user_id + ", templ_type=" + templ_type);
		final int count = FaxTemplateHandling.updateTemplate(user_id, templ_type, fax_itm_lst);
		log.info("CO_Update_FaxTempl() END, count=" + count);
		if (count == 0) {
			fax_itm_lst = new FaxIrItemStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Update_FaxTempl()

	@Override
	public int CO_Get_FaxTempl(final String templ_type, final itransport.FaxIrItemStructSeqHolder fax_itm_lst) {
		log.info("CO_Get_FaxTempl() START, templ_type=" + templ_type);
		fax_itm_lst.value = FaxTemplateHandling.getTemplate(templ_type);
		if (fax_itm_lst.value == null) {
			fax_itm_lst.value = new FaxIrItemStruct[0];
			log.warn("CO_Get_FaxTempl() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_FaxTempl() END, fax_itm_lst.length=" + fax_itm_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_FaxTempl

	@Override
	public int CO_Switch_to_PCM(final String user_id) {
		boolean ret;
		log.info("CO_Switch_to_PCM() START, User ID=" + user_id);

		ret = SwitchHandling.switchToPCM(user_id);
		if (!ret) {
			log.error("Problem with CO_Switch_to_PCM()");
			return GlobalVars.RETURN_FAILED;
		}

		log.info("CO_Switch_to_PCM() END");
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Switch_to_PCM()

	@Override
	public int CO_GetConfig_IrLabelData(final itransport.IR_Label lbl_type, final org.omg.CORBA.AnyHolder lbl_lst) {
		log.info("CO_GetConfig_IrLabelData() START, lbl_type=" + lbl_type.value());
		lbl_lst.value = IRLabelHandling.getConfigIRLabelData(lbl_type);
		if (lbl_lst.value == null) {
			final org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
			lbl_lst.value = any;
			log.warn("CO_GetConfig_IrLabelData() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_IrLabelData() END");
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_IrLabelData()

	@Override
	public int CO_UpdateList_IrLabelData(final java.lang.String user_id, final itransport.IR_Label lbl_type,
			final org.omg.CORBA.Any lbl_lst) {
		log.info("CO_UpdateList_IrLabelData() START, User ID=" + user_id + ", lbl_type=" + lbl_type.value());
		final int count = IRLabelHandling.setConfigIRLabelData(user_id, lbl_type, lbl_lst);
		log.info("CO_UpdateList_IrLabelData() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_UpdateList_IrLabelData

	@Override
	public int CO_Upload_Ope_Cmd_Log(final itransport.HistOpeCmdLogStruct[] cmd_log) {
		log.info("CO_Upload_Ope_Cmd_Log() START, cmd_log.length=" + cmd_log.length);
		final boolean success = LogHandling.logOprCmd(cmd_log);
		log.info("CO_Upload_Ope_Cmd_Log() END, ret=" + success);
		if (success) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Upload_Ope_Cmd_Log

	@Override
	public int CO_Upload_Eqp_Cmd_Log(final itransport.HistEqpCmdLogStruct[] cmd_log) {
		log.info("CO_Upload_Eqp_Cmd_Log() START, cmd_log.length=" + cmd_log.length);
		final boolean success = LogHandling.logEqtCmd(cmd_log);
		log.info("CO_Upload_Eqp_Cmd_Log() END, ret=" + success);
		if (success) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Upload_Eqp_Cmd_Log

	@Override
	public int CO_Upload_Ir_Cmd_Log(final itransport.HistIrCmdLogStruct[] cmd_log) {
		log.info("CO_Upload_Ir_Cmd_Log() START, cmd_log.length=" + cmd_log.length);
		final boolean success = LogHandling.logIRCmd(cmd_log);
		log.info("CO_Upload_Ir_Cmd_Log() END, ret=" + success);
		if (success) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Upload_Ir_Cmd_Log

	@Override
	public int CO_Upload_PP_Cmd_Log(final itransport.HistPPCmdLogStruct[] cmd_log) {
		log.info("CO_Upload_PP_Cmd_Log() START, cmd_log.length=" + cmd_log.length);
		final boolean success = LogHandling.logPPCmd(cmd_log);
		log.info("CO_Upload_PP_Cmd_Log() END, ret=" + success);
		if (success) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Upload_PP_Cmd_Log

	@Override
	public int CO_View_Cmd_Log(final long start_date, final long end_date, final java.lang.String user_id,
			final java.lang.String type, final itransport.HistCmdLogForViewingSeqHolder cmd_log) {
		log.info("CO_View_Cmd_Log(), type=" + type + ", User ID=" + user_id + ", start_date=" + new Date(start_date)
				+ ", end_date=" + new Date(end_date));
		cmd_log.value = LogHandling.getLogs(start_date, end_date, user_id, type);
		if (cmd_log.value == null) {
			cmd_log.value = new HistCmdLogForViewing[0];
			log.warn("CO_View_Cmd_Log() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_View_Cmd_Log() END, cmd_log.length=" + cmd_log.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_View_Cmd_Log()

	@Override
	public int CO_Get_TaggedEqtList(final EMASEqtInfoStructSeqHolder eqt_lst) {
		// Added by Chen Gang, Mar 03, 2004
		try {
			log.info("CO_Get_TaggedEqtList() Start");
			eqt_lst.value = EquipmentHandling.getTaggedEqtList();
			if (eqt_lst.value == null) {
				eqt_lst.value = new EMASEqtInfoStruct[0];
				log.warn("CO_Get_TaggedEqtList() End, ret=null");
				return GlobalVars.RETURN_FAILED;
			} else {
				log.info("CO_Get_TaggedEqtList() End, eqt_lst.length=" + eqt_lst.value.length);
				return GlobalVars.RETURN_SUCCESS;
			}
		} catch (Exception ex) {
			log.error("Error in CO_Get_TaggedEqtList!", ex);
			eqt_lst.value = new EMASEqtInfoStruct[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetConfig_PTZLockStatus(final itransport.StringSeqHolder lock_lst) {
		log.info("CO_GetConfig_PTZLockStatus() START");
		lock_lst.value = PTZHandling.getLockStatus();
		if (lock_lst.value == null) {
			lock_lst.value = new String[0];
			log.warn("CO_GetConfig_PTZLockStatus() END, ret=null" + lock_lst.value.length);
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_PTZLockStatus() END, lock_lst.length=" + lock_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_PTZLockStatus()

	@Override
	public int CO_Set_PTZLockStatus(final String user_id, final String eqt_id, final short lock_stat) {
		log.info(
				"CO_Set_PTZLockStatus() START, User ID=" + user_id + ", Eqt ID=" + eqt_id + ", lock_stat=" + lock_stat);
		final int count = PTZHandling.setLockStatus(user_id, eqt_id, lock_stat);
		log.info("CO_Set_PTZLockStatus() END, count=" + count);
		if (count <= 0) {
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Set_PTZLockStatus()

	@Override
	public int CO_Get_SitePlanStatus(final int siteId, final SitePlan_StatusHolder planStatus) {
		log.info("CO_Get_SitePlanStatus() START, Site ID=" + siteId);
		planStatus.value = SiteHandling.getSitePlanStatus(siteId);
		if (planStatus.value == null) {
			planStatus.value = new SitePlan_Status();
			log.warn("CO_Get_SitePlanStatus() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_SitePlanStatus() END, planStatus.length="
					+ planStatus.value.toString().replaceAll("\n", ""));
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_SitePlanStatus()

	@Override
	public int CO_Get_SitePhaseTime(final int siteId, final itransport.StringListHolder phaseId_lst,
			final itransport.LongListHolder phase_time) {
		log.info("CO_Get_SitePhaseTime() START, Site ID=" + siteId);
		SitePhaseTime_Item[] phaseTimeList = SiteHandling.getSitePhaseTime(siteId);
		if (phaseTimeList != null) {
			final String[] phaseList = new String[phaseTimeList.length];
			final long[] timeList = new long[phaseTimeList.length];
			for (int i = 0; i < phaseTimeList.length; i++) {
				phaseList[i] = phaseTimeList[i].phaseID + "";
				timeList[i] = phaseTimeList[i].phaseTime;
			}
			phaseId_lst.value = phaseList;
			phase_time.value = timeList;
		} else {
			phaseTimeList = new SitePhaseTime_Item[0]; // set the length to 0.
			phaseId_lst.value = new String[0];
			phase_time.value = new long[0];
		}
		log.info("CO_Get_SitePhaseTime() END, ret=" + phaseTimeList.length);
		if (phaseTimeList.length > 0) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	} // end CO_Get_SitePhaseTime()

	@Override
	public int CO_Get_SiteInventory(final int siteId, final org.omg.CORBA.StringHolder tel_line_ref) {
		log.info("CO_Get_SiteInventory() START, Site ID=" + siteId);
		final String str = SiteHandling.getSiteInventory(siteId);
		if (str == null) {
			tel_line_ref.value = "";
			log.warn("CO_Get_SiteInventory() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			tel_line_ref.value = str;
			log.info("CO_Get_SiteInventory() END, tel_line_ref=" + tel_line_ref.value);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_SiteInventory()

	@Override
	public short CO_GLIDE_GetSiteAlarmStatus(final java.lang.String user_id, final int siteId,
			final itransport.SiteAlarmStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSiteAlarmStatus() START, User ID=" + user_id + ", Site ID=" + siteId);
		final short returnVal = CorbaClientGLIDE.OG_getSiteAlarmStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSiteAlarmStatus() END, ret=" + returnVal + ", siteStatus.almFlags="
				+ siteStatus.value.almFlags + ", siteStatus.detAlmFlags=" + siteStatus.value.detAlmFlags);
		return returnVal;
	} // end CO_GLIDE_GetSiteAlarmStatus

	@Override
	public short CO_GLIDE_GetSiteFlagsStatus(final java.lang.String user_id, final int siteId,
			final itransport.SiteFlagsStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSiteFlagsStatus() START, User ID=" + user_id + ", Site ID=" + siteId);
		final short returnVal = CorbaClientGLIDE.OG_getSiteFlagsStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSiteFlagsStatus() END, ret=" + returnVal + ", siteStatus.mssFlags="
				+ siteStatus.value.mssFlags + ", siteStatus.rsfFlags=" + siteStatus.value.rsfFlags
				+ ", siteStatus.xsfFlags=" + siteStatus.value.xsfFlags + ", siteStatus.zFlags="
				+ siteStatus.value.zFlags);
		return returnVal;
	} // end CO_GLIDE_GetSiteFlagsStatus

	@Override
	public short CO_GLIDE_GetSiteSignalGroupStatus(final java.lang.String user_id, final int siteId,
			final itransport.SiteSignalGroupStatusStructHolder siteStatus) {
		log.info("CO_GLIDE_GetSiteSignalGroupStatus() START, User ID=" + user_id + ", Site ID=" + siteId);
		final short returnVal = CorbaClientGLIDE.OG_getSiteSignalGroupStatus(siteId, siteStatus);
		log.info("CO_GLIDE_GetSiteSignalGroupStatus() End, ret=" + returnVal + ", siteStatus.signalGroupData="
				+ siteStatus.value.signalGroupData + ", siteStatus.phaseDemands=" + siteStatus.value.phaseDemands);
		return returnVal;
	} // end CO_GLIDE_GetSiteSignalGroupStatus

	@Override
	public int CO_GetConfig_CyclePlans(final java.lang.String region, final short ss_no,
			final itransport.CyclePlanStructSeqHolder cp_lst) {
		log.info("CO_GetConfig_CyclePlans() START, region=" + region + ", ss_no=" + ss_no);
		final CyclePlanStruct[] structList = GlideConfigHandling.getCyclePlans(region, ss_no);
		cp_lst.value = structList;
		if (structList == null) {
			cp_lst.value = new CyclePlanStruct[0];
			log.warn("CO_GetConfig_CyclePlans() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_CyclePlans() END, cp_lst.length=" + cp_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_CyclePlans()

	@Override
	public int CO_GetConfig_SplitPlans(final short site_id, final itransport.SiteSplitPlanStructHolder sp_lst) {
		log.info("CO_GetConfig_SplitPlans(), site_id=" + site_id);
		final SiteSplitPlanStruct struct = GlideConfigHandling.getSiteSplitPlans(site_id);
		if (struct == null) {
			sp_lst.value = new SiteSplitPlanStruct((short) 0, (short) 0, (short) 0, (short) 0, new SplitPlanStruct[0]);
			log.warn("CO_GetConfig_SplitPlans() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			sp_lst.value = struct;
			log.info("CO_GetConfig_SplitPlans() END, sp_lst=" + sp_lst.value.toString().replace("\n", ""));
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_SplitPlans()

	@Override
	public int CO_GetConfig_LinkPlans(final java.lang.String region, final short ss_no,
			final itransport.LinkPlanStructSeqHolder lp_lst) {
		log.info("CO_GetConfig_LinkPlans() START, region=" + region + ", ss_no=" + ss_no);
		final LinkPlanStruct[] structList = GlideConfigHandling.getLinkPlans(region, ss_no);
		if (structList == null) {
			lp_lst.value = new LinkPlanStruct[0];
			log.warn("CO_GetConfig_LinkPlans() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			lp_lst.value = structList;
			log.info("CO_GetConfig_LinkPlans() END, lp_lst.length=" + lp_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_LinkPlans()

	@Override
	public int CO_GetConfig_SiteOffsetPlans(final short site_id,
			final itransport.SiteOffsetPlanStructSeqHolder site_op_lst) {
		log.info("CO_GetConfig_SiteOffsetPlans() START, site_id=" + site_id);
		final SiteOffsetPlanStruct[] structList = GlideConfigHandling.getSiteOffsetPlans(site_id);
		site_op_lst.value = structList;
		if (structList == null) {
			site_op_lst.value = new SiteOffsetPlanStruct[0];
			log.info("CO_GetConfig_SiteOffsetPlans() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_SiteOffsetPlans() END, site_op_lst.length=" + site_op_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_SiteOffsetPlans()

	@Override
	public int CO_GetConfig_SSOffsetPlans(final java.lang.String region, final short ss_no,
			final itransport.SSOffsetPlanStructSeqHolder ss_op_lst) {
		log.info("CO_GetConfig_SSOffsetPlans() START, region=" + region + ", ss_no=" + ss_no);
		final SSOffsetPlanStruct[] structList = GlideConfigHandling.getSSOffsetPlans(region, ss_no);
		ss_op_lst.value = structList;
		if (structList == null) {
			ss_op_lst.value = new SSOffsetPlanStruct[0];
			log.warn("CO_GetConfig_SSOffsetPlans() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_SSOffsetPlans() END, ss_op_lst.length=" + ss_op_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_SSOffsetPlans()

	// get tagging status of an equipment
	@Override
	public int CO_Get_EqtTaggingStatus(final java.lang.String eqt_id,
			final itransport.Equip_TaggingHolder tagging_status) {
		log.info("CO_Get_EqtTaggingStatus() START, Eqt ID=" + eqt_id);
		tagging_status.value = TaggingHandling.getTag(eqt_id);
		log.info("CO_Get_EqtTaggingStatus() End, tagging_status=" + tagging_status.value.toString().replace("\n", ""));
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * User select configuration->Default msg screen
	 */
	@Override
	public int CO_Get_VMSDefMsg_By_Eway(final java.lang.String vms_type, final short eway_code,
			final itransport.StringListHolder eqt_id_lst, final itransport.StringListHolder def_msg_lst) {
		log.info("CO_Get_VMSDefMsg_By_Eway() START, VMS Type=" + vms_type + ", Eway Code=" + eway_code);
		final List<VMSMsg> vtr = VMSLibHandling.getVMSDefaultMsg(vms_type, eway_code);
		int count = 0;

		if (vtr == null) {
			return GlobalVars.RETURN_FAILED;
		}

		final String[] eqtIDList = new String[vtr.size()];
		final String[] defMsgList = new String[vtr.size()];
		for (VMSMsg vmsMsg : vtr) {
			eqtIDList[count] = vmsMsg.getEqtID();
			defMsgList[count] = vmsMsg.getMessage();
			count++;
		}
		eqt_id_lst.value = eqtIDList;
		def_msg_lst.value = defMsgList;
		log.info("CO_Get_VMSDefMsg_By_Eway() END, eqt_id_lst.length=" + eqt_id_lst.value.length
				+ ", def_msg_lst.length=" + def_msg_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	} // end CO_Get_VMSDefMsg_By_Eway

	@Override
	public int CO_Get_FirePlans(final short fire_area_id, final short activation_flag,
			final itransport.PrdPlanStructSeqHolder pp_lst) {
		log.info("CO_Get_FirePlans() START, Fire Area=" + fire_area_id + ", Act Flag=" + activation_flag);
		int ret;
		try {
			final PrdPlanStruct[] pp = FirePlanHandling.getFirePlan(fire_area_id, activation_flag);
			if (pp == null) {
				log.warn("CO_Get_FirePlans(), PP Not Found for Fire Area=" + fire_area_id);
				pp_lst.value = new PrdPlanStruct[0];
				ret = GlobalVars.RETURN_FAILED;
			} else {
				pp_lst.value = pp;
				log.info("CO_Get_FirePlans() End, pp_lst.length=" + pp_lst.value.length);
				ret = GlobalVars.RETURN_SUCCESS;
			}
		} catch (final Exception e) {
			ErrorHandling.MiscError(e);
			pp_lst.value = new PrdPlanStruct[0];
			ret = GlobalVars.RETURN_FAILED;
		}
		return ret;
	} // end CO_Get_FirePlans

	@Override
	public int CO_Get_FirePlans_ST(final short fire_area_id, final short activation_flag,
			final itransport.PrdPlanStructSeqHolder pp_lst) {
		log.info("CO_Get_FirePlans_ST() START, Fire Area=" + fire_area_id + ", Act Flag=" + activation_flag);
		int ret;
		try {
			final PrdPlanStruct[] pp = FirePlanHandling.getFirePlan_ST(fire_area_id, activation_flag);
			if (pp == null) {
				log.warn("CO_Get_FirePlans_ST(), PP Not Found for Fire Area=" + fire_area_id);
				pp_lst.value = new PrdPlanStruct[0];
				ret = GlobalVars.RETURN_FAILED;
			} else {
				pp_lst.value = pp;
				log.info("CO_Get_FirePlans_ST() End, pp_lst.length=" + pp_lst.value.length);
				ret = GlobalVars.RETURN_SUCCESS;
			}
		} catch (final Exception e) {
			ErrorHandling.MiscError(e);
			pp_lst.value = new PrdPlanStruct[0];
			ret = GlobalVars.RETURN_FAILED;
		}
		return ret;
	} // end CO_Get_FirePlans

	@Override
	public int CO_Get_APS_Change_Limit(final org.omg.CORBA.ShortHolder limit) {
		log.info("CO_Get_FirePlans() START");
		limit.value = (short) Configs.getAPS_Change_Limit();
		log.info("CO_Get_FirePlans() END, limit=" + limit.value);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetConfig_FireAreaList(final itransport.StringListHolder fire_area_lst) {
		log.info("CO_GetConfig_FireAreaList() START");
		final String[] structList = FirePlanHandling.getFireAreaList();
		fire_area_lst.value = structList;
		if (structList == null) {
			fire_area_lst.value = new String[0];
			log.warn("CO_GetConfig_FireAreaList() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_FireAreaList() END, fire_area_list.length=" + fire_area_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_GetConfig_FireAreaList()

	@Override
	public int CO_GetConfig_FireAreaPlanMapping(final itransport.FireAreaPlanMappingSeqHolder fire_area_plan_lst) {
		log.info("CO_GetConfig_FireAreaPlanMapping() START");
		final FireAreaPlanMapping[] structList = FirePlanHandling.getFireAreaPlanMapping();
		fire_area_plan_lst.value = structList;
		if (structList == null) {
			fire_area_plan_lst.value = new FireAreaPlanMapping[0];
			log.warn("CO_GetConfig_FireAreaPlanMapping() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_FireAreaPlanMapping() END, fire_area_plan_lst.length="
					+ fire_area_plan_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // ed CO_GetConfig_FireAreaPlanMapping()

	@Override
	public int CO_Get_CurrentZoneIwUserInfo(final itransport.ZoneIwUserInfoStructSeqHolder cur_ziu_lst) {
		log.info("CO_Get_CurrentZoneIwUserInfo() START");
		final int ret = UserLogHandling.getCurrentZoneIwUserInfo(cur_ziu_lst);
		log.info("CO_Get_CurrentZoneIwUserInfo() End, cur_ziu_lst.length=" + cur_ziu_lst.value.length);
		return ret;
	}

	@Override
	public int CO_Force_User_Logout(final java.lang.String superuser_id, final java.lang.String user_id) {
		log.info("CO_Force_User_Logout() START, Super User=" + superuser_id + ", User ID=" + user_id);
		final int ret = UserLogHandling.forceUserLogout(superuser_id, user_id);
		log.info("CO_Force_User_Logout() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Get_VideoMonitorList(final itransport.VideoMonitorInfoStructSeqHolder eqt_lst) {
		log.info("CO_Get_VideoMonitorList() START");
		final VideoMonitorInfoStruct[] structList = VideoHandling.getVideoMonitorList();
		eqt_lst.value = structList;
		if (structList == null) {
			eqt_lst.value = new VideoMonitorInfoStruct[0];
			log.warn("CO_Get_VideoMonitorList() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_VideoMonitorList() END, eqt_lst.length=" + eqt_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_VideoMonitorList()

	@Override
	public int CO_DEM_Status(final String user_id) {
		log.info("CO_DEM_Status() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = SystemStatusHandling.isDEMStatusGood() ? GlobalVars.RETURN_SUCCESS
					: GlobalVars.RETURN_FAILED;
			log.info("CO_DEM_Status() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_Get_Lock_Duration(final org.omg.CORBA.ShortHolder minutes) {
		log.info("CO_Get_Lock_Duration() Start");
		minutes.value = Configs.getGLIDE_MAX_Lock_Time();
		log.info("CO_Get_Lock_Duration() End, minutes=" + minutes.value);
		return GlobalVars.RETURN_FAILED;
	}

	@Override
	public int CO_Get_JEyeCamList(final itransport.JEyeCamInfoStructSeqHolder eqt_lst) {
		log.info("CO_Get_JEyeCamList() Start");
		try {
			final JEyeCamInfoStruct[] data = DB_GIS_JEyePtzAttr.getAll();
			eqt_lst.value = data;
			log.info("CO_Get_JEyeCamList() End, eqt_lst.length=" + eqt_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetConfig_ZoneCoverage(final itransport.ZoneCoverageSeqHolder zone_coverage_lst) {
		log.info("CO_GetConfig_ZoneCoverage() Start");
		try {
			zone_coverage_lst.value = DB_Zone_Coverage.getAll();
			log.info("CO_GetConfig_ZoneCoverage() End, zone_coverage_lst.length=" + zone_coverage_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			zone_coverage_lst.value = new itransport.ZoneCoverage[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetConfig_EmasTechAlarmDesc(final itransport.EmasTechAlarmDescStructSeqHolder eta_desc_lst) {
		log.info("CO_GetConfig_EmasTechAlarmDesc() Start");
		try {
			eta_desc_lst.value = DB_Tech_Alarm_Desc_EMAS.getAll();
			log.info("CO_GetConfig_EmasTechAlarmDesc() End, eta_desc_lst.length=" + eta_desc_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			eta_desc_lst.value = new EmasTechAlarmDescStruct[0];
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetConfig_GlideTechAlarmDesc(final itransport.GlideTechAlarmDescStructSeqHolder eta_desc_lst) {
		log.info("CO_GetConfig_GlideTechAlarmDesc() Start");
		try {
			eta_desc_lst.value = DB_Tech_Alarm_Desc_GLIDE.getAll();
			log.info("CO_GetConfig_GlideTechAlarmDesc() End, eta_desc_lst.length=" + eta_desc_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			eta_desc_lst.value = new GlideTechAlarmDescStruct[0];
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_Generate_FaxNo(final String user_id) {
		log.info("CO_Generate_FaxNo() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		int ret;
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			ret = DB_FaxTemplate.generateFaxNo();
		}
		log.info("CO_Generate_FaxNo() End, ret=" + ret);
		return ret;
	}

	// start==true, to start t3, else do not start
	@Override
	public int CO_StartT3(final String user_id, final boolean start) {
		log.info("CO_StartT3() Start, User ID=" + user_id + ", Start=" + start);
		int ret;
		if (start) { // to start T3
			ret = T3Handling.start();
		} else {
			ret = T3Handling.cancel();
		}
		log.info("CO_StartT3() End, ret=" + ret);
		return ret;
	}

	/**
	 * @param ewayFlag boolean: true, expressway; false, arterial road
	 * @return int: 0, AID on; 1, AID off; 2, AID false (property file set to
	 *         false); 3, TEM down
	 */
	@Override
	public int CO_Get_AID_Status(final String user_id, final boolean ewayFlag) {
		log.info("CO_Get_AID_Status() Start, User ID=" + user_id + ", Eway Flag=" + ewayFlag);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int ret;
		if (GlobalVars.isPlatformMode()) {
			// ret = CorbaClientDEM.OD_Get_AID_Status(ewayFlag);
			if (!SystemStatusHandling.isDEMStatusGood() || !SystemStatusHandling.isTEMStatusGood()) {
				ret = 3;
			} else {
				DB_TEM_Status.refresh();
				if (ewayFlag) {
					ret = DB_TEM_Status.getEAID();
				} else {
					ret = DB_TEM_Status.getAAID();
				}
			}
		} else {
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_Get_AID_Status() End, ret=" + ret);
		return ret;
	}

	/**
	 * @param ewayFlag boolean: true, expressway; false, arterial road
	 * @param status   boolean: true, on; false, off
	 * @return int: 0, success; 1, status equal; 2, cannot change; 3, TEM down
	 */
	@Override
	public int CO_Set_AID_Status(final String user_id, final boolean ewayFlag, final boolean status) {
		log.info("CO_Set_AID_Status() Start, Status=" + status + ", Eway=" + ewayFlag + ", User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		int ret;
		if (GlobalVars.isPlatformMode()) {
			ret = SwitchHandling.setAIDStatus(user_profile, ewayFlag, status);
		} else {
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_Set_AID_Status() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Get_Hist_EquipmentStatus(final String user_id, final long startTime, final long endTime,
			final His_Equip_Status_SeqHolder status) {
		log.info("CO_Get_Hist_EquipmentStatus() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		status.value = DB_His_Attribute.getHIST_ATTR(startTime, endTime);
		log.info("CO_Get_Hist_EquipmentStatus() End, status.length=" + status.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_AP_Activate(final String user_id, final int ir_id, final String exec_id, final int ap_id1,
			final structAPCmd[] cmd_list1, final int ap_id2, final structAPCmd[] cmd_list2) {
		log.info("CO_AP_Activate() Start, User ID=" + user_id + ", IR ID=" + ir_id + ", exec_id=" + exec_id
				+ ", ap_id1=" + ap_id1 + ", cmd_list1.length=" + cmd_list1.length + ", ap_id2=" + ap_id2
				+ ", cmd_list2.length=" + cmd_list2.length);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = APHandling.handleAPActivate(user_profile, ir_id, exec_id, ap_id1, cmd_list1, ap_id2, cmd_list2);
		log.info("CO_AP_Activate() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Get_APList(final String user_id, final int ir_id, final AP_Struct_ListHolder ap_list1,
			final AP_Struct_ListHolder ap_list2) {
		log.info("CO_Get_APList() Start, User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = APHandling.getAPList(user_profile, ir_id, ap_list1, ap_list2);
		log.info("CO_Get_APList() End, ret=" + ret + ", ap_list1.length=" + ap_list1.value.length + ", ap_list2.length="
				+ ap_list2.value.length);
		return ret;
	}

	@Override
	public int CO_Get_APCmdList(final String user_id, final int ir_id, final int ap_id1,
			final APCmdListHolder cmd_list1, final int ap_id2, final APCmdListHolder cmd_list2) {
		log.info("CO_Get_APCmdList() Start, User ID=" + user_id + ", IR ID=" + ir_id + ", ap_id1=" + ap_id1
				+ ", ap_id2=" + ap_id2);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = APHandling.getAPList(ir_id, ap_id1, cmd_list1, ap_id2, cmd_list2);
		log.info("CO_Get_APCmdList() End, ret=" + ret + ", cmd_list1.length=" + cmd_list1.value.length
				+ ", cmd_list2.length=" + cmd_list2.value.length);
		return ret;
	}

	@Override
	public int CO_Get_IPList(final String user_id, final int ir_id, final IP_Struct_ListHolder ip_list) {
		log.info("CO_Get_IPList() Start, User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		ip_list.value = IPHandling.getIPList(ir_id);
		log.info("CO_Get_IPList() End, ip_list=" + ip_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_Get_IPCmdList(final String user_id, final int ir_id, final int ip_id,
			final IPCmdListHolder cmd_list) {
		log.info("CO_Get_IPCmdList() Start, User ID=" + user_id + ", IR ID=" + ir_id + ", IP ID=" + ip_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = IPHandling.getIPList(ir_id, ip_id, cmd_list);
		log.info("CO_Get_IPCmdList() End, cmd_list.length=" + cmd_list.value.length);
		return ret;
	}

	@Override
	public int CO_IP_Manual(final String user_id, final int ir_id, final boolean manual) {
		log.info("CO_IP_Manual() Start, manual=" + manual + ", User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = IRHandling.setManual(ir_id, manual);
		log.info("CO_IP_Manual() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetHistReadingAlarms(final long startTime, final long endTime,
			final Reading_Alarm_SeqHolder alarm_lst) {
		log.info("CO_GetHistReadingAlarms() Start, startTime" + new Date(startTime) + ", endTime=" + new Date(endTime));
		alarm_lst.value = ReadingAlarmHandling.getHisRreadingAlarmList(startTime, endTime);
		log.info("CO_GetHistReadingAlarms() End, alarm_lst.length=" + alarm_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_IPCmdStatusRefresh(final String user_id, final int ir_id, final int ip_id,
			final IPCmdListHolder cmd_list) {
		log.info("CO_IPCmdStatusRefresh() Start, User ID=" + user_id + ", IR ID=" + ir_id + ", IP ID=" + ip_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = IPHandling.IPCmdStatusRefresh(ir_id, ip_id, cmd_list);
		log.info("CO_IPCmdStatusRefresh() End, ret=" + ret + ", cmd_list.length=" + cmd_list.value.length);
		return ret;
	}

	@Override
	public int CO_APCmdStatusRefresh(final String user_id, final int ir_id, final int ap_id1,
			final APCmdListHolder cmd_list1, final int ap_id2, final APCmdListHolder cmd_list2) {
		log.info("CO_APCmdStatusRefresh() Start, User ID=" + user_id + ", IR ID=" + ir_id + ", ap_id1=" + ap_id1
				+ ", ap_id2=" + ap_id2);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = APHandling.APCmdStatusRefresh(ir_id, cmd_list1, cmd_list2);
		log.info("CO_APCmdStatusRefresh() End, ret=" + ret + ", cmd_list1.length=" + cmd_list1.value.length
				+ ", cmd_list2.length=" + cmd_list2.value.length);
		return ret;
	}

	@Override
	public int CO_Get_HistIPList(final String user_id, final int ir_id, final IP_Struct_ListHolder ip_list) {
		log.info("CO_Get_HistIPList() Start, User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		ip_list.value = IPHandling.getHistIPList(ir_id);
		log.info("CO_Get_HistIPList() End, ip_list.length=" + ip_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetIWPwdPolicy(final IntHolder expiry_period, final IntHolder grace_period,
			final IntHolder retry_count) {
		log.info("CO_GetIWPwdPolicy() Start");
		try {
			DB_IWPwdPolicy.read(expiry_period, grace_period, retry_count);
			log.info("CO_GetIWPwdPolicy() End, expiry_period=" + expiry_period.value + ", grace_period="
					+ grace_period.value + ", retry_count=" + retry_count.value);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * CO_WriteIWPwdPolicy
	 * 
	 * @param userid        String
	 * @param expiry_period int
	 * @param grace_period  int
	 * @param retry_count   int
	 * @return int
	 */
	@Override
	public int CO_WriteIWPwdPolicy(final String user_id, final int expiry_period, final int grace_period,
			final int retry_count) {
		log.info("CO_WriteIWPwdPolicy() Start, User ID=" + user_id + ", expiry_period=" + expiry_period
				+ ", grace_period=" + grace_period + ", retry_count=" + retry_count);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		try {
			DB_IWPwdPolicy.write(expiry_period, grace_period, retry_count);
			log.info("CO_WriteIWPwdPolicy() End");
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetEway_Config_VMS_Lib(final String user_id, final Eway_Config_VMS_Lib_SeqHolder config_list) {
		log.info("CO_GetEway_Config_VMS_Lib() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		try {
			config_list.value = DB_Eway_Config_VMS_Lib.readAll();

			log.info("CO_GetEway_Config_VMS_Lib() End, config_list.length=" + config_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			config_list.value = new Eway_Config_VMS_Lib[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_IW_MSG(final String iwid, final String msg) {
		log.info("CO_IW_MSG(), IW=" + iwid + ", MSG=" + msg);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetLandmark(final String user_id, final Itpt_IR ir, final StringListHolder landMarks) {
		log.info("CO_GetLandmark() Start, User ID=" + user_id + ", IR ID" + ir.irmain.IR_ID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		landMarks.value = DB_Eway_LandMark.readLankMark(ir.irmain);
		log.info("CO_GetLandmark() End, landMarks.length=" + landMarks.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * CO_UMH_CallinAlarm_Close IW to close a call in alarm
	 * 
	 * @param user_id  String
	 * @param alarm_id String
	 * @return int
	 */
	@Override
	public int CO_UMH_CallinAlarm_Close(final String user_id, final String alarm_id) {
		log.info("CO_UMH_CallinAlarm_Close() Start, User ID=" + user_id + ", Alarm ID=" + alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.CallinAlarm_Close(user_profile, alarm_id);
		log.info("CO_UMH_CallinAlarm_Close() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_CallinAlarm_False IW thinks one call in alarm false
	 * 
	 * @param user_id  String
	 * @param alarm_id String
	 * @return int
	 */
	@Override
	public int CO_UMH_CallinAlarm_False(final String user_id, final String alarm_id) {
		log.info("CO_UMH_CallinAlarm_False() Start, User ID=" + user_id + ", Alarm ID=" + alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.CallinAlarm_False(user_profile, alarm_id);
		log.info("CO_UMH_CallinAlarm_False() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_CancelSending
	 * 
	 * @param user_id  String
	 * @param alarm_id String
	 * @return int
	 */
	@Override
	public int CO_UMH_CancelSending(final String user_id, final String alarm_id) {
		log.info("CO_UMH_CancelSending() Start, User ID=" + user_id + ", Alarm ID=" + alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int ret = GlobalVars.RETURN_FAILED;
		final Tech_Alarm_Base tech_alarm = TechAlarmHandling.getAlarmItem(alarm_id);
		if (tech_alarm != null) {
			ret = TechAlarmHandling.cancelSending(user_profile, tech_alarm);
			log.info("CO_UMH_CancelSending() End, Tech Alarm, Alarm ID=" + alarm_id + ", ret=" + ret);
			return ret;
		}

		final Reading_Alarm_Base reading_alarm = ReadingAlarmHandling.getAlarmItem(alarm_id);
		if (reading_alarm != null) {
			ret = ReadingAlarmHandling.cancelSending(user_profile, reading_alarm);
			log.info("CO_UMH_CancelSending() End, Reading Alarm, Alarm ID=" + alarm_id + ", ret=" + ret);
			return ret;
		}

		log.warn("CO_UMH_CancelSending() End, Alarm Not Found, Alarm ID=" + alarm_id + ", ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_CurrentOPEStatus To get all OPE status list to IW, IW wilL show an OPE
	 * status list and may choose one to create an OPE alarm to send to UMH
	 * 
	 * @param user_id  String
	 * @param ope_list OPE_Status_ListHolder * @return int
	 */
	@Override
	public int CO_UMH_CurrentOPEStatus(final String user_id, final OPE_Status_ListHolder ope_list) {
		log.info("CO_UMH_CurrentOPEStatus() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			ope_list.value = new OPE_Status[0];
			return GlobalVars.RETURN_FAILED;
		}

		int ret;
		if (user_profile.canViewOPE()) {
			ret = UMHAutomicAlarmHandling.getCurrentOPEStatus(ope_list);
			return ret;
		} else {
			final Exception e = new Exception("User Has No Right To View OPE Status, User ID=" + user_id);
			ErrorHandling.MiscError(e);
			ope_list.value = new OPE_Status[0];
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_UMH_CurrentOPEStatus() End, ret=" + ret + ", ope_list.length=" + ope_list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_SendEMASAlarm
	 * 
	 * @param user_id String
	 * @param alarm   ITPT_UMH_ITSAlarmOpen
	 * @return int
	 */
	@Override
	public int CO_UMH_SendEMASAlarm(final String user_id, final Tech_Alarm_EMAS alarm) {
		log.info("CO_UMH_SendEMASAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.sendEMASAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendEMASAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_SendGLIDEAlarm
	 * 
	 * @param user_id String
	 * @param alarm   ITPT_UMH_ITSAlarmOpen
	 * @return int
	 */
	@Override
	public int CO_UMH_SendGLIDEAlarm(final String user_id, final Tech_Alarm_GLIDE alarm) {
		log.info("CO_UMH_SendGLIDEAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.sendGLIDEAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendGLIDEAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_SendOPEAlarm A IW user choose one EMAS alarm to send to UMH
	 * 
	 * @param user_id String
	 * @param alarm   ITPT_UMH_ITSAlarmOpen
	 * @return int
	 */
	@Override
	public int CO_UMH_SendOPEAlarm(final String user_id, final ITPT_UMH_ITSAlarmOpen alarm) {
		log.info("CO_UMH_SendOPEAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.Alarm_ID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.sendEMASOpeAlarmToUMH(user_profile, alarm); // String
		// user_id,
		// ITPT_UMH_ITSAlarmOpen
		// alarm
		log.info("CO_UMH_SendOPEAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_CurrentWorkOrder To get all current work order list to IW
	 * 
	 * @param user_id String
	 * @param wo_list UMH_ITPT_WO_ListHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_CurrentWorkOrder(final String user_id, final UMH_ITPT_WO_ListHolder wo_list) {
		log.info("CO_UMH_CurrentWorkOrder() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			wo_list.value = new UMH_ITPT_WO[0];
			return GlobalVars.RETURN_FAILED;
		}

		if (user_profile.canViewWO()) {
			wo_list.value = UMHWorkOrderHandling.getCurrentData();
			log.info("CO_UMH_CurrentWorkOrder() End, wo_list.length=" + wo_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			final Exception e = new Exception("User Has No Right To View Work Order, User ID=" + user_id);
			ErrorHandling.MiscError(e);
			wo_list.value = new UMH_ITPT_WO[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * CO_UMH_WorkOrder
	 * 
	 * @param user_id  String
	 * @param wo_id    String
	 * @param children UMH_ITPT_WO_ListHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_WorkOrderChildren(final String user_id, final String wo_id,
			final UMH_ITPT_WO_ListHolder children) {
		log.info("CO_UMH_WorkOrder() Start, User ID=" + user_id + ", wo_id=" + wo_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			children.value = new UMH_ITPT_WO[0];
			return GlobalVars.RETURN_FAILED;
		}

		if (user_profile.canViewWO()) {
			children.value = UMHWorkOrderHandling.getChildrenOf(wo_id);
			log.info("CO_UMH_WorkOrder() End, children.length=" + children.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			final Exception e = new Exception("User Has No Right To View Work Order, User ID=" + user_id);
			ErrorHandling.MiscError(e);
			children.value = new UMH_ITPT_WO[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * CO_UMH_HistWorkOrder IW use wants to view history work order list in any time
	 * period
	 * 
	 * @param user_id   String
	 * @param startTime long
	 * @param endTime   long
	 * @param wo_list   UMH_ITPT_WO_ListHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_HistWorkOrder(final String user_id, final long startTime, final long endTime,
			final UMH_ITPT_WO_ListHolder wo_list) {
		log.info("CO_UMH_HistWorkOrder() Start, User ID=" + user_id + ", startTime=" + new Date(startTime)
				+ ", endTime=" + new Date(endTime));
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		if (user_profile.canViewHistWO()) {
			wo_list.value = UMHWorkOrderHandling.getHistWorkOrder(startTime, endTime);
			log.info("CO_UMH_HistWorkOrder() End, wo_list.length=" + wo_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			final Exception e = new Exception("User Has No Right To View History Work Order, User ID=" + user_id);
			ErrorHandling.MiscError(e);
			wo_list.value = new UMH_ITPT_WO[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * CO_UMH_HistWorkOrder72hr IW use wants to view 72hr history work order list
	 * 
	 * @param user_id String
	 * @param wo_list UMH_ITPT_WO_ListHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_HistWorkOrder72hr(final String user_id, final UMH_ITPT_WO_ListHolder wo_list) {
		log.info("CO_UMH_HistWorkOrder72hr() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		if (user_profile.canViewWO72hr()) {
			wo_list.value = UMHWorkOrderHandling.getHistWorkOrder72hr();
			log.info("CO_UMH_HistWorkOrder72hr() End, wo_list.length=" + wo_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			final Exception e = new Exception("User Has No Right To View 72hr Work Order, User ID=" + user_id);
			ErrorHandling.MiscError(e);
			wo_list.value = new UMH_ITPT_WO[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * CO_UMH_CallinAlarm_New_EMAS
	 * 
	 * @param user_id String
	 * @param alarm   ITPT_UMH_ITSAlarmOpen
	 * @return int
	 */
	@Override
	public int CO_UMH_CallinAlarm_New_EMAS(final String user_id, final Tech_Alarm_EMAS alarm, final boolean send) {
		log.info("CO_UMH_CallinAlarm_New_EMAS() Start, User ID=" + user_id + ", Send=" + send + ", Alarm ID="
				+ alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		final String class_id = GlobalVars.getClassID(alarm.equipmentId);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int ret;
		if (Reading_Alarm_Base.isPMCSReadingAlarm(class_id, alarm.alarmCode)) {
			final Reading_Alarm_PMCS pmcs = new Reading_Alarm_PMCS(alarm.alarm_id, alarm.detectDate, alarm.ackDate,
					alarm.clearDate, alarm.userId, alarm.equipmentId, alarm.alarmCode, alarm.freeText, alarm.status,
					alarm.desc, alarm.zoneId, alarm.UMH_send_flag, // UMH_send_flag,
					alarm.report_time, // report_time,
					alarm.work_order_priority, // work_order_priority,
					alarm.reported_failure_class, // reported_failure_class,
					alarm.remarks, // remarks,
					alarm.reported_by, // reported_by,
					alarm.caller_name, // caller_name,
					alarm.caller_contact_no, // caller_contact_no,
					alarm.caller_time, // long caller_time,
					alarm.cso_name, // cso_name,
					false, alarm.caller_Origin);/*
												 * ver 6.26 - MJR94 - new "Caller_Origin" field
												 */

			ret = ReadingAlarmHandling.CallinAlarm_New_PMCS(user_profile, pmcs, send);
		} else if (Reading_Alarm_Base.isFireReadingAlarm(class_id, alarm.alarmCode)) {
			final Reading_Alarm_Fire fire = new Reading_Alarm_Fire(alarm.alarm_id, alarm.detectDate, alarm.ackDate,
					alarm.clearDate, alarm.userId, alarm.equipmentId, alarm.alarmCode, alarm.freeText, alarm.status,
					alarm.desc, alarm.zoneId, alarm.UMH_send_flag, // UMH_send_flag,
					alarm.report_time, // report_time,
					alarm.work_order_priority, // work_order_priority,
					alarm.reported_failure_class, // reported_failure_class,
					alarm.remarks, // remarks,
					alarm.reported_by, // reported_by,
					alarm.caller_name, // caller_name,
					alarm.caller_contact_no, // caller_contact_no,
					alarm.caller_time, // long caller_time,
					alarm.cso_name, // cso_name,
					false, // dup
					alarm.caller_Origin);/*
											 * ver 6.26 - MJR94 - new "Caller_Origin" field
											 */
			ret = ReadingAlarmHandling.CallinAlarm_New_Fire(user_profile, fire, send);
		} else if (Tech_Alarm_TTDThreshold_Item.isTTDThresholdAlarm(alarm.equipmentId, alarm.alarmCode)) {
			final Tech_Alarm_TTDThreshold alarm_data = new Tech_Alarm_TTDThreshold(alarm.alarm_id,
					user_profile.getUserID(), (byte) 0, alarm.detectDate, 0, 0, "", alarm.equipmentId, alarm.desc, 0, // travel
																														// tim==?,
					0, // timeDelay==?
					alarm.UMH_send_flag, // UMH_send_flag,
					alarm.report_time, // report_time,
					alarm.work_order_priority, // work_order_priority,
					alarm.reported_failure_class,
					// TTDThresholdHandling.THRESHOLD_PROBLEM_CODE,//reported_failure_class,
					// Yang xiaobo 01/04/2006
					alarm.remarks, // remarks,
					alarm.reported_by, // reported_by,
					alarm.caller_name, // caller_name,
					alarm.caller_contact_no, // caller_contact_no,
					alarm.caller_time, // long caller_time,
					alarm.cso_name, // cso_name,
					false, alarm.caller_Origin); /*
													 * ver 6.26 - MJR94 - new "Caller_Origin" field
													 */
			ret = TechAlarmHandling.CallinAlarm_New_TTDThreshold(user_profile, alarm_data, send);
		} else {
			ret = TechAlarmHandling.CallinAlarm_New_EMAS(user_profile, alarm, send);
		}
		log.info("CO_UMH_CallinAlarm_New_EMAS() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_CallinAlarm_New_GLIDE
	 * 
	 * @param user_id String
	 * @param alarm   ITPT_UMH_ITSAlarmOpen
	 * @return int
	 */
	@Override
	public int CO_UMH_CallinAlarm_New_GLIDE(final String user_id, final Tech_Alarm_GLIDE alarm, final boolean send) {
		log.info("CO_UMH_CallinAlarm_New_GLIDE() Start, User ID=" + user_id + ", Send=" + send + ", Alarm ID="
				+ alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.CallinAlarm_New_GLIDE(user_profile, alarm, send);
		log.info("CO_UMH_CallinAlarm_New_GLIDE() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_Get_Contractor
	 * 
	 * @param user_id String
	 * @param list    UMH_Contractor_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_Get_Contractor(final String iw_id, final UMH_Contractor_SeqHolder list) {
		log.info("CO_UMH_Get_Contractor() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getContractor(list);
		log.info("CO_UMH_Get_Contractor() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_Get_FailureClass
	 * 
	 * @param user_id String
	 * @param list    UMH_FailureClass_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_Get_FailureClass(final String iw_id, final UMH_FailureClass_SeqHolder list) {
		log.info("CO_UMH_Get_FailureClass() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getFailureClass(list);
		log.info("CO_UMH_Get_FailureClass() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_Get_LaborCode
	 * 
	 * @param user_id String
	 * @param list    UMH_LaborCode_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_Get_LaborCode(final String iw_id, final UMH_LaborCode_SeqHolder list) {
		log.info("CO_UMH_Get_LaborCode() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getGet_LaborCode(list);
		log.info("CO_UMH_Get_LaborCode() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_Get_ProblemCode
	 * 
	 * @param user_id String
	 * @param list    UMH_ProblemCode_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_Get_ProblemCode(final String iw_id, final UMH_ProblemCode_SeqHolder list) {
		log.info("CO_UMH_Get_ProblemCode() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getProblemCode(list);
		log.info("CO_UMH_Get_ProblemCode() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_Get_SignalInv
	 * 
	 * @param user_id String
	 * @param list    UMH_SignalInv_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_Get_SignalInv(final String iw_id, final UMH_SignalInv_SeqHolder list) {
		log.info("CO_UMH_Get_SignalInv() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getSignalInv(list);
		log.info("CO_UMH_Get_SignalInv() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_Get_WO_Status
	 * 
	 * @param user_id String
	 * @param list    UMH_WO_Status_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_Get_WO_Status(final String iw_id, final UMH_WO_Status_SeqHolder list) {
		log.info("CO_UMH_Get_WO_Status() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getWO_Status(list);
		log.info("CO_UMH_Get_WO_Status() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_Get_Eway_Ent_Ext_Desc Added Jan. 17, 2005, Chen Gang. For IWs to get
	 * description of an IR
	 * 
	 * @param user_id String
	 * @param list    Eway_Ent_Ext_Desc_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_Get_Eway_Ent_Ext_Desc(final String iw_id, final Eway_Ent_Ext_Desc_SeqHolder list) {
		log.info("CO_Get_Eway_Ent_Ext_Desc() Start, IW ID=" + iw_id);
		int ret;
		try {
			list.value = DB_Eway_Ent_Ext_Desc.getAll();
			ret = GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new Eway_Ent_Ext_Desc[0];
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_Get_Eway_Ent_Ext_Desc() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_WO_Hierarchy
	 * 
	 * @param iw_id String
	 * @param list  UMH_WO_Hierarchy_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_WO_Hierarchy(final String iw_id, final UMH_WO_Hierarchy_SeqHolder list) {
		log.info("CO_UMH_WO_Hierarchy() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getWO_Hierarchy(list);
		log.info("CO_UMH_WO_Hierarchy() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_WO_Priority
	 * 
	 * @param iw_id String
	 * @param list  UMH_WO_Priority_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_WO_Priority(final String iw_id, final UMH_WO_Priority_SeqHolder list) {
		log.info("CO_UMH_WO_Priority() Start, IW ID=" + iw_id);
		final int ret = UMHStaticDataHandling.getWO_Priority(list);
		log.info("CO_UMH_WO_Priority() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_Get_GLIDE_Tech_Alarm_Desc
	 * 
	 * @param iw_id String
	 * @param list  GLIDE_Tech_Alarm_Desc_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_Get_GLIDE_Tech_Alarm_Desc(final String iw_id, final GLIDE_Tech_Alarm_Desc_SeqHolder list) {
		log.info("CO_Get_GLIDE_Tech_Alarm_Desc() Start, IW ID=" + iw_id);
		int ret;
		try {
			list.value = DB_Glide_Tech_Alarm_Desc.getAll();
			ret = GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new GLIDE_Tech_Alarm_Desc[0];
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("CO_Get_GLIDE_Tech_Alarm_Desc() End, list.length=" + list.value.length);
		return ret;
	}

	/**
	 * CO_ConfirmDuplicate_Alarm
	 * 
	 * @param user_id  String
	 * @param Alarm_ID String
	 * @param confirm  boolean
	 * @return int
	 */
	@Override
	public int CO_ConfirmDuplicate_Alarm(final String user_id, final int unique_id, final boolean confirm) {
		log.info("CO_ConfirmDuplicate_Alarm() Start, User ID=" + user_id + ", Unique ID=" + unique_id + ", Confirm="
				+ confirm);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = UMHDupAlarmHandling.confirmDupAlarm(user_profile, unique_id, confirm);
		log.info("CO_ConfirmDuplicate_Alarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_GetDuplicate_Alarms
	 * 
	 * @param user_id        String
	 * @param dup_alarm_list UMH_Dup_Alarm_ListHolder
	 * @return int
	 */
	@Override
	public int CO_GetDuplicate_Alarms(final String user_id, final UMH_Dup_Alarm_ListHolder dup_alarm_list) {
		log.info("CO_GetDuplicate_Alarms() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			dup_alarm_list.value = new UMH_Dup_Alarm[0];
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = UMHDupAlarmHandling.getDupAlarmOfIW(user_profile.getIwID(), dup_alarm_list); // String user_id,
		// UMH_Dup_Alarm_ListHolder
		// dup_alarm_list
		log.info("CO_GetDuplicate_Alarms() End, ret=" + ret + ", dup_alarm_list.length=" + dup_alarm_list.value.length);
		return ret;
	}

	/**
	 * CO_UMH_AnyWorkOrder
	 * 
	 * @param user_id String
	 * @param wo_id   String
	 * @param wo      UMH_ITPT_WOHolder
	 * @return int
	 */
	@Override
	public int CO_UMH_AnyWorkOrder(final String user_id, final String wo_id, final UMH_ITPT_WOHolder wo) {
		log.info("CO_UMH_AnyWorkOrder() Start, User ID=" + user_id + "WO ID=" + wo_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = UMHWorkOrderHandling.getAnyWorkOrder(wo_id, wo); // String
		log.info("CO_UMH_AnyWorkOrder() End, ret=" + ret + ", wo=" + wo.value.WO_Description);
		return ret;
	}

	/**
	 * Mar. 21, 2005 CO_EMAS_Status(), CO_GLIDE_Status(), CO_Ping(), CO_UMH_Status()
	 * and CO_FireProgress_Status() combined with CO_System_Status() to reduce the
	 * number of function calls between IW and OIE
	 * 
	 * @param iw_id         String
	 * @param system_status System_StatusHolder
	 * @return int
	 */
	@Override
	public int CO_System_Status(final String iw_id, final System_StatusHolder system_status) {
		log.info("CO_System_Status() Start, IW ID=" + iw_id);

		SystemTimeoutHandling.pingReceived(iw_id);

		final String[] id = System_ID.getAllSystemIDs();
		final Interface_Status[] interface_status = new Interface_Status[id.length];
		for (int i = 0; i < id.length; i++) {
			interface_status[i] = new Interface_Status();
			interface_status[i].system_id = id[i];
			interface_status[i].status = SystemStatusHandling.getStatus(id[i]);
			// log.info("CO_System_Status() Start, IW ID. sys_id
			// ="+interface_status[i].system_id
			// );
			// log.info("CO_System_Status() Start, IW ID. status
			// ="+interface_status[i].status
			// );
		}

		final int down_node = DB_Health_Status.getDownNodesCount();
		final int down_comm = DB_Health_Status.getDownCommCount();

		system_status.value = new System_Status();
		system_status.value.bad_sys_cnt = (short) (down_node + down_comm);
		system_status.value.status = interface_status;

		final FireProcessStruct data = FireProcess_Buffer.firePlanInProgress();
		if (data != null) { // yes, one fire plan in progress
			system_status.value.fire_progress = data;
		} else { // no fire plan in progress
			system_status.value.fire_progress = new FireProcessStruct(0, // not
																			// exits,
					-1, // fire_zone,
					-1, // pp_id,
					"", // pp,
					"" // exec_id
			);
		}
		log.info("CO_System_Status() End, system_status.bad_sys_cnt=" + system_status.value.bad_sys_cnt);
		return GlobalVars.RETURN_FAILED;
	}

	/**
	 * CO_GetKPEEqtStatus, IW user to open equipment status list to view all KPE eqt
	 * status
	 * 
	 * @param statusList KPEEqtStatusSeqHolder
	 * @return int
	 */
	@Override
	public int CO_GetKPEEqtStatus(final KPEEqtStatusSeqHolder statusList) {
		log.info("CO_GetKPEEqtStatus() Start");
		final int ret = KPEEqtHandling.GetEqtStatus(statusList);
		log.info("CO_GetKPEEqtStatus() End, ret=" + ret + ", statusList.length=" + statusList.value.length);
		return ret;
	}

	// //////////////////////////////////////////////////////////////////////

	/**
	 * CO_CallinAlarm_New_JEye
	 * 
	 * @param user_id String
	 * @param alarm   Tech_Alarm_JEYE
	 * @param send    boolean
	 * @return int
	 */
	@Override
	public int CO_CallinAlarm_New_JEye(final String user_id, final Tech_Alarm_JEYE alarm, final boolean send) {
		log.info("CO_CallinAlarm_New_JEye() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id + ", Send="
				+ send);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.CallinAlarm_New_JEye(user_profile, alarm, send);
		log.info("CO_CallinAlarm_New_JEye() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_Get_KPECamList
	 * 
	 * @param seq KPECamInfoStructSeqHolder
	 * @return int
	 */
	@Override
	public int CO_Get_KPECamList(final KPECamInfoStructSeqHolder seq) {
		log.info("CO_Get_KPECamList() Start");
		seq.value = KPEEqtHandling.getKPEEqtList();
		log.info("CO_Get_KPECamList() End, seq.length=" + seq.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * CO_CallinAlarm_Update_Fire
	 * 
	 * @param user_id String
	 * @param alarm   Reading_Alarm_Fire
	 * @param send    boolean
	 * @return int
	 */
	@Override
	public int CO_CallinAlarm_Update_Fire(final String user_id, final Reading_Alarm_Fire alarm, final boolean send) {
		log.info("CO_CallinAlarm_Update_Fire() Start, User=" + user_id + ", Alarm ID=" + alarm.alarm_id + ", Send="
				+ send);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = ReadingAlarmHandling.CallinAlarm_New_Fire(user_profile, alarm, send);
		log.info("CO_CallinAlarm_Update_Fire() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_CallinAlarm_New_PMCS
	 * 
	 * @param user_id String
	 * @param alarm   Reading_Alarm_PMCS
	 * @param send    boolean
	 * @return int
	 */
	@Override
	public int CO_CallinAlarm_Update_PMCS(final String user_id, final Reading_Alarm_PMCS alarm, final boolean send) {
		log.info("CO_CallinAlarm_Update_PMCS() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id + ", Send="
				+ send);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = ReadingAlarmHandling.CallinAlarm_New_PMCS(user_profile, alarm, send);
		log.info("CO_CallinAlarm_Update_PMCS() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_Config_SendExtLink
	 * 
	 * @param user_id String
	 * @param info    Interface_Status
	 * @return int
	 */
	@Override
	public int CO_Config_SendExtLink(final String user_id, final Interface_Status info) {
		log.info("CO_Config_SendExtLink() Start, User=" + user_id + ", Data=" + info.toString().replace("\n", ""));
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = SystemStatusHandling.setSendExtLink(info);
		log.info("CO_Config_SendExtLink() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_Get_SendExtLink
	 * 
	 * @param user_id String
	 * @param infos   Interface_Status_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_Get_SendExtLink(final String user_id, final Interface_Status_SeqHolder infos) {
		log.info("CO_Get_SendExtLink() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		infos.value = SystemStatusHandling.getSendExtLinks();
		log.info("CO_Get_SendExtLink() End, infos.length=" + infos.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * CO_UMH_SendFireAlarm
	 * 
	 * @param user_id String
	 * @param alarm   Reading_Alarm_Fire
	 * @return int
	 */
	@Override
	public int CO_UMH_SendFireAlarm(final String user_id, final Reading_Alarm_Fire alarm) {
		log.info("CO_UMH_SendFireAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = ReadingAlarmHandling.sendFireAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendFireAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_SendJEyeAlarm
	 * 
	 * @param user_id String
	 * @param alarm   Tech_Alarm_JEYE
	 * @return int
	 */
	@Override
	public int CO_UMH_SendJEyeAlarm(final String user_id, final Tech_Alarm_JEYE alarm) {
		log.info("CO_UMH_SendJEyeAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.sendJEyeAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendJEyeAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_SendPMCSAlarm
	 * 
	 * @param user_id String
	 * @param alarm   Reading_Alarm_PMCS
	 * @return int
	 */
	@Override
	public int CO_UMH_SendPMCSAlarm(final String user_id, final Reading_Alarm_PMCS alarm) {
		log.info("CO_UMH_SendPMCSAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = ReadingAlarmHandling.sendPMCSAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendPMCSAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_SendSTReadingAlarm
	 * 
	 * @param user_id String
	 * @param alarm   Reading_Alarm_ST
	 * @return int
	 */
	@Override
	public int CO_UMH_SendSTReadingAlarm(final String user_id, final Reading_Alarm_ST alarm) {
		log.info("CO_UMH_SendSTAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = ReadingAlarmHandling.sendSTAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendSTReadingAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_UMH_SendThresholdAlarm
	 * 
	 * @param user_id String
	 * @param alarm   Tech_Alarm_TTDThreshold
	 * @return int
	 */
	@Override
	public int CO_UMH_SendThresholdAlarm(final String user_id, final Tech_Alarm_TTDThreshold alarm) {
		log.info("CO_UMH_SendThresholdAlarm() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.sendThresholdAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendThresholdAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_GetJEyeEquipmentList
	 * 
	 * @param user_id String
	 * @param eqts    JEyeEquipment_SeqHolder
	 * @return int
	 */
	@Override
	public int CO_GetJEyeEquipmentList(final String user_id, final JEyeEquipment_SeqHolder eqts) {
		log.info("CO_GetJEyeEquipmentList() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		try {
			eqts.value = DB_JEyes_Equipment.getAll();
			log.info("CO_GetJEyeEquipmentList() End, eqts.length=" + eqts.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final SQLException e) {
			ErrorHandling.DBError(e);
			eqts.value = new JEyeEquipment[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * CO_CallinAlarm_Update_Threshold
	 * 
	 * @param user_id String
	 * @param alarm   Tech_Alarm_TTDThreshold
	 * @param send    boolean
	 * @return int
	 */
	@Override
	public int CO_CallinAlarm_Update_Threshold(final String user_id, final Tech_Alarm_TTDThreshold alarm,
			final boolean send) {
		log.info("CO_CallinAlarm_Update_Threshold() Start, User ID=" + user_id + ", Alarm ID=" + alarm.alarm_id
				+ ", Send=" + send);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.CallinAlarm_New_TTDThreshold(user_profile, alarm, send);
		log.info("CO_CallinAlarm_Update_Threshold() End, ret=" + ret);
		return ret;
	}

	/**
	 * CO_GetIRIDByELSID_KPE
	 * 
	 * @param userid String
	 * @param els_id int
	 * @return int
	 */
	@Override
	public int CO_GetIRIDByELSID_KPE(final String user_id, final int els_id) {
		log.info("CO_GetIRIDByELSID_KPE() Start, User ID=" + user_id + ", els_id=" + els_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = IRHandling.GetIRIDByELSID_KPE_MCE(user_profile, els_id);
		log.info("CO_GetIRIDByELSID_KPE() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_CallinAlarm_New_ST(final String user_id, final Tech_Alarm_ST alarm, final boolean send) {
		log.info("CO_CallinAlarm_New_ST() Start, User=" + user_id + ", Alarm ID=" + alarm.alarm_id + ", Send=" + send);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.CallinAlarm_New_ST(user_profile, alarm, send);
		log.info("CO_CallinAlarm_New_ST() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UMH_SendSTAlarm(final String user_id, final Tech_Alarm_ST alarm) {
		log.info("CO_UMH_SendSTAlarm() Start, User=" + user_id + ", Alarm ID=" + alarm.alarm_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);

		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.sendSTAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendSTAlarm() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetEMASTunnelVMSEqtList(final itransport.StringSeqHolder eqts) {
		log.info("CO_GetEMASTunnelVMSEquipmentList() Start");
		eqts.value = DB_GIS_VMS_Attr.getTunnelEquipID();

		if (eqts.value == null) {
			eqts.value = new String[0];
			log.warn("CO_GetEMASTunnelVMSEquipmentList() End, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetEMASTunnelVMSEquipmentList() End, eqts.length=" + eqts.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	/**
	 * 
	 * @param user_id
	 * @param ir_id
	 * @return Version 6.13
	 */

	@Override
	public int CO_IR_RemoveFromWeb(final java.lang.String user_id, final int ir_id) {
		int ret = -1;
		log.info("CO_IR_RemoveFromWeb() Start, User ID=" + user_id + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			if (GlobalVars.isPlatformMode()) {
				if (SystemStatusHandling.isDEMStatusGood()) {
					ret = CorbaClientDEM.OD_IR_RemoveFromWeb(ir_id);
				}
			}
			log.info("CO_IR_RemoveFromWeb() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_Get_EquipmentList(final String eqt_type, final String its_id,
			final EMASEqtInfoStructSeqHolder eqt_lst) {
		log.info("CO_Get_EquipmentList() Start, EQT_TYPE=" + eqt_type + ", ITS_ID=" + its_id);

		if (its_id.equalsIgnoreCase(GlobalVars.ITS_ST)) {
			eqt_lst.value = EquipmentHandling.getEqtList_ST(eqt_type);
		} else if (its_id.equalsIgnoreCase(GlobalVars.ITS_EMAS)) {
			eqt_lst.value = EquipmentHandling.getEqtList(eqt_type);
		}

		if (eqt_lst.value == null) {
			log.warn("CO_Get_EquipmentList() FAILED");
			eqt_lst.value = new EMASEqtInfoStruct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_EquipmentList() END, " + eqt_lst.value.length + " equipments found");
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_EquipmentList()

	@Override
	public int CO_ST_Remote_Ctrl(final String user_id, final String Command_Id, final String EquipmentId,
			final String ControlTypeCode, final String NewValue) {
		log.info("CO_ST_Remote_Ctrl() Start, User ID=" + user_id + ", Command_Id=" + Command_Id + ", EquipmentId="
				+ EquipmentId + ", ControlTypeCode=" + ControlTypeCode + ", NewValue=" + NewValue);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("CO_ST_Remote_Ctrl(). User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlNewST(user_profile, Command_Id, EquipmentId,
					ControlTypeCode, NewValue);
			log.info("CO_ST_Remote_Ctrl() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_ST_Remote_Ctrl_Tagging(final String user_id, final String Command_Id, final String EquipmentId,
			final String ControlTypeCode, final short NewValue, final String Comments) {
		// this function is no longer used by OIE
		log.info("CO_ST_Remote_Ctrl_Tagging(" + user_id + "," + Command_Id + "," + EquipmentId + "," + ControlTypeCode
				+ "," + NewValue + "," + Comments + ") Start...");
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_ST_Remote_Ctrl_Tagging(). User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlTagging_ST(user_profile, Command_Id, EquipmentId,
					ControlTypeCode, NewValue, Comments);
			log.info("CO_ST_Remote_Ctrl_Tagging() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_ST_Default_Remote_Ctrl(final String user_id, final String Command_Id, final String EquipmentId,
			final String ControlTypeCode) {
		log.info("CO_ST_Default_Remote_Ctrl() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_ST_Default_Remote_Ctrl(). User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleDefaultEquipCtrlNew(user_profile, Command_Id, EquipmentId,
					ControlTypeCode);
			log.info("CO_ST_Default_Remote_Ctrl() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_Get_VMSLibrary_ST(ST_VMS_Type vmsType, short eway_code, int cate, T_ST_VMS_SeqHolder vmsSeq) {
		log.info("CO_Get_VMSLibrary_ST() START");
		vmsSeq.value = VMSLibHandling.getST_VMSLibrary(vmsType, eway_code, cate);
		log.info("CO_Get_VMSLibrary_ST() END");
		if (vmsSeq.value == null) {
			vmsSeq.value = new T_ST_VMS[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_Get_ST_Default_VMS_Color(ST_VMS_Type vmsType, final org.omg.CORBA.StringHolder value) {

		log.info("CO_Get_ST_Default_VMS_Color() START, vmsType=" + vmsType.toString());

		String SYTEM_ID_ST = "ST";
		String paramName = "";

		if (vmsType.toString().compareToIgnoreCase("ST_AVMS") == 0) {
			paramName = "DefaultTextColourAVMS";
		} else if (vmsType.toString().compareToIgnoreCase("ST_EVMS") == 0) {
			paramName = "DefaultTextColourEVMS";
		}

		value.value = DB_SystemSettings.getSystemSetting(SYTEM_ID_ST, paramName);

		if (value.value == null) {
			value.value = "";
			log.warn("CO_Get_ST_Default_VMS_Color() END, value=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_ST_Default_VMS_Color() END, value=" + value.value);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_UpdateList_VMSLibrary_ST(ST_VMS_Type vmsType, String userid, short eway_code, int cate,
			T_ST_VMS[] vmsSeq) {

		log.info("CO_UpdateList_VMSLibrary_ST() START, vmsType=" + vmsType.value() + ", User ID=" + userid
				+ ", eway_code" + eway_code + ", cate=" + cate + ", " + vmsSeq.length + " messages");
		final int ret = VMSLibHandling.handleUpdateST_VMS(userid, vmsType, eway_code, cate, vmsSeq);
		log.info("CO_UpdateList_VMSLibrary_ST() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Get_TaggedEqtList_ST(final EMASEqtInfoStructSeqHolder eqt_lst) {
		log.info("CO_Get_TaggedEqtList_ST() Start");
		eqt_lst.value = EquipmentHandling.getTaggedEqtList();
		if (eqt_lst.value == null) {
			eqt_lst.value = new EMASEqtInfoStruct[0];
			log.warn("CO_Get_TaggedEqtList_ST() End, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_TaggedEqtList_ST() End, eqt_lst.length=" + eqt_lst.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_Get_RBBIMessageList_ST(short zone_id, final RBBI_Message_StructSeqHolder rbbi_lst) {
		log.info("CO_Get_RBBIMessageList(" + zone_id + ")  START");
		rbbi_lst.value = EquipmentHandling.getRBBIMessageList(zone_id);
		if (rbbi_lst.value == null) {
			log.info("CO_Get_RBBIMessageList(" + zone_id + ") FAILED");
			rbbi_lst.value = new RBBI_Message_Struct[0];
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_Get_RBBIMessageList(" + zone_id + ") END - " + rbbi_lst.value.length + " records found");
			return GlobalVars.RETURN_SUCCESS;
		}
	} // end CO_Get_RBBIMessageList()

	/**
	 * CO_CallinAlarm_Update_ST
	 * 
	 * @param user_id String
	 * @param alarm   Reading_Alarm_ST
	 * @param send    boolean
	 * @return int
	 */
	@Override
	public int CO_CallinAlarm_Update_ST(final String user_id, final Reading_Alarm_ST alarm, final boolean send) {
		log.info("CO_CallinAlarm_Update_ST() Start, User=" + user_id + ", Alarm ID=" + alarm.alarm_id + ", Send="
				+ send);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = ReadingAlarmHandling.CallinAlarm_New_ST(user_profile, alarm, send);
		log.info("CO_CallinAlarm_Update_ST() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_IR_ClearFirePlan(final java.lang.String user_id) {
		int ret = -1;
		log.info("CO_IR_ClearFirePlan() Start, User ID=" + user_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			ret = FireProcess_Buffer.clearCurrentFireProcess();
			log.info("CO_IR_ClearFirePlan() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_GetConfig_EwayVmsCate(final short eway_code,
			final itransport.VMSLibGeneralStructSeqHolder cate_list) {
		log.info("CO_GetConfig_EwayVmsCate() START, eway_code=" + eway_code);
		cate_list.value = VMSLibHandling.getEwayVMSCategory(eway_code);
		if (cate_list.value == null) {
			cate_list.value = new VMSLibGeneralStruct[0];
			log.warn("CO_GetConfig_EwayVmsCate() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetConfig_EwayVmsCate() END, cate_list.length=" + cate_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	@Override
	public int CO_CallinAlarm_Get_CallerOrigin(final java.lang.String user_id,
			final itransport.StringSeqHolder origin_lst) {
		log.info("CO_CallinAlarm_Get_CallerOrigin() START, User ID=" + user_id);
		origin_lst.value = TechAlarmHandling.getCallerOrigin();
		if (origin_lst.value == null) {
			origin_lst.value = new String[0];
			log.info("CO_CallinAlarm_Get_CallerOrigin() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		}
		log.info("CO_CallinAlarm_Get_CallerOrigin() END, origin_lst.length=" + origin_lst.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	/* ver 6.30 - RT monitoring */
	/**
	 * IW to get all no RT status
	 * 
	 * @param noRTList EMAS_NoRT_StructSeqHolder
	 * @return int
	 */
	@Override
	public int CO_GetEMASNoRTStatus(final EMAS_NoRT_StructSeqHolder noRTList) {
		log.info("CO_GetEMASNoRTStatus() Start");
		final int ret = EquipmentHandling.GetNoRTStatus(noRTList);
		log.info("CO_GetEMASNoRTStatus() End, ret=" + ret + ", noRTList.length=" + noRTList.value.length);
		return ret;
	}

	/* ver 6.30 - RT monitoring */
	// ver 6.31 attrCode change to ctrl_code
	@Override
	public int CO_EMASNoRTAck(final String EquipmentId, final String attrCode) {
		log.info("CO_EMASNoRTAck() START, EquipmentId=" + EquipmentId + ", ctrl_cde=" + attrCode);
		final int ret = EquipmentHandling.HandleNoRTAck(EquipmentId, attrCode);
		log.info("CO_EMASNoRTAck() End, ret=" + ret);
		return ret;
	}

	@Override
	@Deprecated
	public int CO_EA_Remote_Ctrl_Tagging(final String userId, final String equipmentId, final short mode) {
		// this function is no longer used by OIE
		log.info("CO_EA_Remote_Ctrl_Tagging() Start, User ID=" + userId + ", equipmentId=" + equipmentId + ", mode="
				+ mode);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userId);
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_EA_Remote_Ctrl_Tagging(). User Profile Not Found for User ID=" + userId);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlEATagging(user_profile, equipmentId, mode, "");
			log.info("CO_EA_Remote_Ctrl_Tagging() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_GetAlertSnapshot(final String userID, final String alertID) {
		log.info("CO_GetAlertSnapshot() Start, userID=" + userID + ", alertID=" + alertID);
		TrafficAlertHandling.handleSnapShotRequest(userID, alertID);
		int ret = CorbaClientEA.OI_EA_AlertSnapshot_Get(alertID);
		log.info("CO_GetAlertSnapshot() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetCVMSLibrary(final short eac_code, final int cate, final T_CVMS_SeqHolder cvmsseq) {
		log.info("CO_GetCVMSLibrary() START, eac_code" + eac_code + ", cate" + cate);
		cvmsseq.value = VMSLibHandling.getCVMSLibrary(eac_code, cate);
		if (cvmsseq.value == null) {
			cvmsseq.value = new T_CVMS[0];
			log.warn("CO_GetCVMSLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetCVMSLibrary() END, cvmsseq.length=" + cvmsseq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	@Deprecated
	public int CO_GetConfigEAEquipMapping(final EaEqtLinkMappingStructSeqHolder arg0) {
		// TODO Auto-generated method stub
		return 0;
	}

	/**
	 * From IW GUI Equipment List-> Technical Alarm - Call in alarms
	 */

	@Override
	public int CO_GetEAEquipmentList(final String equipType, final EAEqtInfoStructSeqHolder eaEqtList) {
		log.info("CO_GetEAEquipmentList(" + equipType + ") START");
		eaEqtList.value = EquipmentHandling.getEAEqtList(equipType);
		if (eaEqtList.value == null) {
			eaEqtList.value = new EAEqtInfoStruct[0];
			log.warn("CO_GetEAEquipmentList(" + equipType + ") END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetEAEquipmentList(" + equipType + ") END, eaEqtList.length=" + eaEqtList.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetPGSEquipmentList(final String equipType, final PGSEqtInfoStructSeqHolder pgsEqtList) {
		log.info("CO_GetPGSEquipmentList(" + equipType + ") START");
		pgsEqtList.value = EquipmentHandling.getPGSEqtList(equipType);
		if (pgsEqtList.value == null) {
			pgsEqtList.value = new PGSEqtInfoStruct[0];
			log.warn("CO_GetPGSEquipmentList(" + equipType + ") END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetPGSEquipmentList(" + equipType + ") END, pgsEqtList.length=" + pgsEqtList.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetRVMSLibrary(final short eac_code, final int cate, final T_RVMS_SeqHolder rvmsSeq) {
		log.info("CO_GetRVMSLibrary() START, eac_code" + eac_code + ", cate" + cate);
		rvmsSeq.value = VMSLibHandling.getRVMSLibrary(eac_code, cate);
		if (rvmsSeq.value == null) {
			rvmsSeq.value = new T_RVMS[0];
			log.warn("CO_GetRVMSLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetRVMSLibrary() END, rvmsSeq.length=" + rvmsSeq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetVMS1Library(final short eac_code, final int cate, final T_VMS1_SeqHolder vms1Seq) {
		log.info("CO_GetVMS1Library() START, eac_code" + eac_code + ", cate" + cate);
		vms1Seq.value = VMSLibHandling.getVMS1Library(eac_code, cate);
		if (vms1Seq.value == null) {
			vms1Seq.value = new T_VMS1[0];
			log.warn("CO_GetVMS1Library() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetVMS1Library() END, vms1Seq.length=" + vms1Seq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetVMS2Library(final short eac_code, final int cate, final T_VMS2_SeqHolder vms2Seq) {
		log.info("CO_GetVMS2Library() START, eac_code" + eac_code + ", cate" + cate);
		vms2Seq.value = VMSLibHandling.getVMS2Library(eac_code, cate);
		if (vms2Seq.value == null) {
			vms2Seq.value = new T_VMS2[0];
			log.warn("CO_GetVMS1Library() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetVMS1Library() END, vms2Seq.length=" + vms2Seq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	@Deprecated
	public int CO_GetVMSTemplateList(final String arg0, final String arg1, final StringSeqHolder arg2,
			final StringSeqHolder arg3) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	@Deprecated
	public int CO_Get_VMSDefMsg_By_RoadCode(final String arg0, final short arg1, final StringListHolder arg2,
			final StringListHolder arg3) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int CO_Switch_TEM(final String user_id, final short onoff) {
		boolean ret, flag;
		log.info("CO_Switch_TEM() START, User ID=" + user_id + ", OnOff=" + onoff);

		if (onoff == 1) {
			flag = true;
		} else if (onoff == 0) {
			flag = false;
		} else { // unhandled parameter
			log.warn("CO_Switch_TEM() Failed, unhandled parameter");
			return GlobalVars.RETURN_FAILED;
		}

		ret = SwitchHandling.switchTEM(user_id, flag);
		if (ret == false) {
			log.warn("CO_Switch_TEM() Failed");
			return GlobalVars.RETURN_FAILED;
		}

		log.info("CO_Switch_TEM() END");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_UpdateListCVMSLibrary(final String userId, final short eway_code, final int cate,
			final T_CVMS[] cvmsSeq) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateListCVMSLibrary() START, User ID=" + userId + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + cvmsSeq.length + " messages");
		final int ret = VMSLibHandling.handleUpdateCVMS(userId, eway_code, cate, cvmsSeq);
		log.info("CO_UpdateListCVMSLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListRVMSLibrary(final String userId, final short eway_code, final int cate,
			final T_RVMS[] rvmsSeq) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateListRVMSLibrary() START, User ID=" + userId + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + rvmsSeq.length + " messages");
		final int ret = VMSLibHandling.handleUpdateRVMS(userId, eway_code, cate, rvmsSeq);
		log.info("CO_UpdateListRVMSLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListVMS1Library(final String userId, final short eway_code, final int cate,
			final T_VMS1[] vms1Seq) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateListVMS1Library() START, User ID=" + userId + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + vms1Seq.length + " messages");
		final int ret = VMSLibHandling.handleUpdateVMS1(userId, eway_code, cate, vms1Seq);
		log.info("CO_UpdateListVMS1Library() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListVMS2Library(final String userId, final short eway_code, final int cate,
			final T_VMS2[] vms2Seq) {
		// ver 6.25 to log number of records updated
		log.info("CO_UpdateListVMS2Library() START, User ID=" + userId + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + vms2Seq.length + " messages");
		final int ret = VMSLibHandling.handleUpdateVMS2(userId, eway_code, cate, vms2Seq);
		log.info("CO_UpdateListVMS2Library() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetEac_Config_VMS_Lib(final String userid, final Eac_Config_VMS_Lib_SeqHolder config_list) {
		log.info("CO_GetEac_Config_VMS_Lib() START, userid=" + userid);
		config_list.value = VMSLibHandling.getEAConfig();
		if (config_list.value == null) {
			config_list.value = new Eac_Config_VMS_Lib[0];
			log.warn("CO_GetEac_Config_VMS_Lib() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetEac_Config_VMS_Lib() END, config_list.length=" + config_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetPgs_Config_VMS_Lib(final String userid, final Pgs_Config_VMS_Lib_SeqHolder config_list) {
		log.info("CO_GetPGSEquipmentList() START, userid=" + userid);
		config_list.value = VMSLibHandling.getPGSConfig();
		if (config_list.value == null) {
			config_list.value = new Pgs_Config_VMS_Lib[0];
			log.warn("CO_GetPGSEquipmentList() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetPGSEquipmentList() END, config_list.length=" + config_list.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	// Returns a list of EAEqt_Status list
	@Override
	public int CO_GetEAEqtStatus(final EAEqt_Status_SeqHolder opeStatusSeq) {
		log.info("CO_GetEAEqtStatus() Start");
		// opeStatusSeq.value = EA_Equip_Status_Buffer.getStatusList();
		opeStatusSeq.value = EquipmentHandling.getStatusList();
		log.info("CO_GetEAEqtStatus() END, opeStatusSeq.value=" + opeStatusSeq.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_EA_Remote_Ctrl(final String User_ID, final String Command_ID, final EARemoteCtrlData remoteCtrl) {
		log.info("CO_EA_Remote_Ctrl() Start, User ID=" + User_ID + ", Command_ID=" + Command_ID
				+ ", remoteCtrl.equipID=" + remoteCtrl.equipID + ", remoteCtrl.cmdCode" + remoteCtrl.cmdCode);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(User_ID);
		log.debug("CO_EA_Remote_Ctrl() Start, retrieve User Profile");
		if (user_profile == null) {
			final Exception e = new Exception("CO_EA_Remote_Ctrl(). User Profile Not Found for User ID=" + User_ID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			log.debug("CO_EA_Remote_Ctrl() Start,  User Profile is not null");
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlNewEA(user_profile, Command_ID, remoteCtrl);
			log.info("CO_EA_Remote_Ctrl() End, ret = " + ret);
			return ret;
		}
	}

	@Override
	public int CO_GetCurrentIRList(final Itpt_IR_SeqHolder ir_list) {
		log.info("CO_GetCurrentIRList() Start");
		try {
			final Itpt_IR[] irs = IRHandling.getItptIRFromBuffer();

//			if (GlobalVars.isFallbackMode()) {
//				// fallback, iw need to see cause els not cause ir. so we change
//				// it to casue els id
//				final Itpt_IR[] temp = new Itpt_IR[irs.length];
//				for (int i = 0; i < irs.length; i++) {
//					temp[i] = new Itpt_IR(); // to use a temp ir as return value
//												// so the origianl values will
//												// keep unchanged
//					temp[i].irmain = IR_Item.cloneIRMain(irs[i].irmain);
//					temp[i].irtype = irs[i].irtype;
//					IRHandling.changeCauseIRIDToELSID(temp[i]);
//					temp[i].displayIrId = irs[i].displayIrId;
//				}
//				ir_list.value = temp;
//			} else {
			ir_list.value = irs;
//			}
		} catch (final Exception e) {
			ErrorHandling.MiscError(e);
		}
		log.info("CO_GetCurrentIRList() End, ir_list.length=" + ir_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetHistIR(final String userid, final int irID, final Itpt_IRHolder ir) {
		log.info("CO_GetHistIR() Start, User ID=" + userid + ", IR ID=" + irID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final Itpt_IR ret = IRHandling.getHisIR(irID);
			log.info("CO_GetHistIR() End");
			if (ret != null) {
				Hist_IR_Max_Q_LENGTH_Buffer.setMaxQLength(ret.irmain.IR_ID, ret.max_q_end_point);

				ir.value = ret;
				return GlobalVars.RETURN_SUCCESS;
			} else {
				ir.value = IRHandling.getNullIR();
				return GlobalVars.RETURN_FAILED;
			}
		}
	}

	@Override
	public int CO_GetHistJunctionIR(final String userid, final int irID, final Itpt_IR_SeqHolder ir) {
		log.info("CO_GetHistJunctionIR() Start, User ID=" + userid + ", IR ID=" + irID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			final Itpt_IR[] ret = JunctionIRHandling.getHisJunctionIR(irID);
			log.info("CO_GetHistJunctionIR() End");
			if (ret != null) {
				if (log.isDebugEnabled()) {
					for (Itpt_IR tolog : ret) {
						log.debug(tolog);
					}
				}

				for (Itpt_IR t : ret) {
					Hist_IR_Max_Q_LENGTH_Buffer.setMaxQLength(t.irmain.IR_ID, t.max_q_end_point);
				}

				ir.value = ret;
				return GlobalVars.RETURN_SUCCESS;
			} else {
				ir.value = JunctionIRHandling.getNullJunctionIR();
				return GlobalVars.RETURN_FAILED;
			}
		}
	}

	@Override
	public int CO_GetHistIRList(final long start_date, final long end_date, final Itpt_IR_SeqHolder ir_list) {
		log.info("CO_GetHistIRList() Start, start_date=" + new Date(start_date) + ", end_date=" + new Date(end_date));
		final Itpt_IR[] ir = IRHandling.getHisItptIR(start_date, end_date);

		// fallback, iw need to see cause els not cause ir. so we change it to
		// casue els id
//		if (GlobalVars.isFallbackMode()) {
//			for (int i = 0; i < ir.length; i++) {
//				IRHandling.changeHisCauseIRIDToELSID(ir[i]);
//			}
//		}

		for (Itpt_IR t : ir) {
			Hist_IR_Max_Q_LENGTH_Buffer.setMaxQLength(t.irmain.IR_ID, t.max_q_end_point);
		}

		ir_list.value = ir;
		log.info("CO_GetHistIRList() End, ir_list.length=" + ir_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetHistIRListByPlatNum(final String plat_num, final long start_date, final long end_date,
			final Itpt_IR_SeqHolder ir_list) {
		log.info("CO_GetHistIRListByPlatNum() Start, Plat Num=" + plat_num + ", start_date=" + new Date(start_date)
				+ ", end_date=" + new Date(end_date));

		final Itpt_IR[] ir = IRHandling.GetHistIRListByPlatNum(plat_num, start_date, end_date);

		// fallback, iw need to see cause els not cause ir. so we change it to
		// casue els id
//		if (GlobalVars.isFallbackMode()) {
//			for (int i = 0; i < ir.length; i++) {
//				IRHandling.changeHisCauseIRIDToELSID(ir[i]);
//			}
//		}

		for (Itpt_IR t : ir) {
			Hist_IR_Max_Q_LENGTH_Buffer.setMaxQLength(t.irmain.IR_ID, t.max_q_end_point);
		}

		ir_list.value = ir;

		log.info("CO_GetHistIRListByPlatNum() End, ir_list.length=" + ir_list.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetIR(final String userid, final int irID, final Itpt_IRHolder irHolder,
			final BooleanHolder edit_flag) {
		log.info("CO_GetIR() Start, User ID=" + userid + ", IR ID=" + irID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final IR_Item item = IRHandling.getIR_Item(irID);
		if (item != null) {
			final Itpt_IR ir = item.getItptIR();

			// fallback, iw need to see cause els not cause ir. so we change it
			// to casue els id
//			if (GlobalVars.isFallbackMode()) {
//				final Itpt_IR temp = new Itpt_IR();
//				temp.irmain = IR_Item.cloneIRMain(ir.irmain);
//				temp.irtype = ir.irtype;
//				temp.displayIrId = ir.displayIrId;
//				temp.important = ir.important;
//				temp.nbOfVeh = ir.nbOfVeh;
//				temp.max_q_end_point = ir.max_q_end_point;
//				IRHandling.changeCauseIRIDToELSID(temp);
//				irHolder.value = temp;
//			} else {
			irHolder.value = ir;
//			}

			// try to lock this ir
			// if we can lock this ir, then this IR is editable, else non
			// editable
			final boolean temp = IR_Lock_Buffer.lock(user_profile, item);
			edit_flag.value = temp;

			// added for KPE, Sep. 09, 2005, Chen Gang
			// if this is a KPE IR and have been opend by anyone before (ELS
			// ID2==KPE_IR_BRAND_NEW),
			// broadcast to all IWs that this IR is already opended by someone
			if ((item.isKPEIR() || item.isMCEIR()) && (item.getELSID2() == IR_Item.KPE_IR_BRAND_NEW)) {
				log.info("CO_GetIR(), KEP IR Set ELS ID2");
				ir.irmain.ELS_ID2 = IR_Item.INVALID_ELS_ID;
				item.setELSID2(IR_Item.INVALID_ELS_ID);
				item.updateELSIDsToDB();
				irHolder.value.irmain.ELS_ID2 = IR_Item.INVALID_ELS_ID;
				CorbaEventChannel.notifyKPEIR_Open(irID);
			}
			// added for KPE, Sep. 09, 2005, End

			log.info("CO_GetIR() End, edit_flag=" + edit_flag.value);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			final Exception e = new Exception("IR Not Found For IR ID=" + irID + ", A Null IR Will Be Returned.");
			ErrorHandling.MiscError(e);
			irHolder.value = IRHandling.getNullIR();
			log.warn("CO_GetIR() Failed");
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_IR_Closure(final String userid, final Itpt_IR ir, final short changed_part) {
		log.info("CO_IR_Closure() Start, User ID=" + userid + ", IR ID=" + ir.irmain.IR_ID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			// fallback, iw uses cause els not cause ir. so we change it to
			// casue ir id
//			if (GlobalVars.isFallbackMode()) {
//				IRHandling.changeCauseELSIDToIRID(ir);
//			}
			final int ret = IRHandling.handleClosure(user_profile, ir);
			log.info("CO_IR_Closure() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_IR_Delete(final String userid, final int ir_id) {
		log.info("CO_IR_Delete() Start, User ID=" + userid + ", IR ID=" + ir_id);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			// fallback, iw uses cause els not cause ir. so we change it to
			// casue ir id
//			if (GlobalVars.isFallbackMode()) {
//				return GlobalVars.RETURN_FAILED;
//			}
			final int ret = DB_His_IR_Delete.deletedIr(ir_id);
			log.info("CO_IR_Delete() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_IR_Hist_Update(final String userid, final Itpt_IR ir) {
		// for history IR, only comments, IR_Tow and IR_Partner can be updated
		log.info("CO_IR_Hist_Update() Start, User ID=" + userid + ", IR ID=" + ir.irmain.IR_ID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			ir.max_q_end_point = Hist_IR_Max_Q_LENGTH_Buffer.getMaxQLength(ir.irmain.IR_ID);
			final int ret = IRHandling.handleHistUpdate(user_profile, ir);
			log.info("CO_IR_Hist_Update() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_IR_New(final String userid, final Itpt_IR ir) {
		try {
			log.info("CO_IR_New() Start, User ID=" + userid);
			final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
			if (user_profile == null) {
				final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
				ErrorHandling.MiscError(e);
				return GlobalVars.RETURN_FAILED;
			} else {
				// fallback, iw uses cause els not cause ir. so we change it to
				// casue ir id
//				if (GlobalVars.isFallbackMode()) {
//					IRHandling.changeCauseELSIDToIRID(ir);
//				}
				final int ret = IRHandling.handleNew(user_profile, ir);
				IRSpeedChecker.getInstance().recordNewIR(ir.irmain.IR_ID);
				log.info("CO_IR_New() End, ret=" + ret);
				return ret;
			}
		} catch (final Exception e) {
			if (e instanceof org.omg.CORBA.SystemException) {
				log.debug("System Exception occurred: " + e.getMessage());
			} else {
				log.debug("Not a system exception" + e.getMessage());
			}

			log.error(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_IR_Update(final String userid, final Itpt_IR ir, final short changed_part) {
		try {
			log.info("CO_IR_Update() Start, User ID=" + userid + ", IR ID=" + ir.irmain.IR_ID);

			final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
			if (user_profile == null) {
				final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
				ErrorHandling.MiscError(e);
				return GlobalVars.RETURN_FAILED;
			} else {
				// fallback, iw uses cause els not cause ir. so we change it to
				// casue ir id
				try {
//					if (GlobalVars.isFallbackMode()) {
//						IRHandling.changeCauseELSIDToIRID(ir);
//					}
					final int ret = IRHandling.handleUpdate(user_profile, ir);
					IRSpeedChecker.getInstance().recordUpdatedIR(ir.irmain.IR_ID);
					log.info("CO_IR_Update() End, ret=" + ret);
					return ret;
				} catch (final Exception e) {
					ErrorHandling.MiscError(e);
					return GlobalVars.RETURN_FAILED;
				}
			}
		} catch (final Exception e) {
			log.error(e);
		}

		return GlobalVars.RETURN_FAILED;
	}

	@Override
	public int CO_JunctionIR_Closure(final String userid, final Itpt_IR[] junction_ir) {
		if (junction_ir.length < 1) {
			log.warn("CO_JunctionIR_Closure() Start, User ID=" + userid + ", Junction IR list is empty");
			final Exception e = new Exception("Junction IR list is empty");
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		log.info("CO_JunctionIR_Closure() Start, User ID=" + userid + ", IR ID=" + junction_ir[0].irmain.IR_ID);

		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);

		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			// fallback, iw uses cause els not cause ir. so we change it to
			// casue ir id
			try {
//				if (GlobalVars.isFallbackMode()) {
//					IRHandling.changeCauseELSIDToIRID(junction_ir[0]);
//				}
				final int ret = JunctionIRHandling.handleClosure(user_profile, junction_ir);
				log.info("CO_IR_Update() End, ret=" + ret);
				return ret;

			} catch (final Exception e) {
				log.error(e);
			}
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_JunctionIR_Hist_Update(final String userid, final Itpt_IR[] junction_ir) {
		// for history IR, only comments, IR_Tow and IR_Partner can be updated
		log.info("CO_IR_Hist_Update() Start, User ID=" + userid);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			for (final Itpt_IR ir : junction_ir) {
				log.info("CO_IR_Hist_Update() Loop, IR ID=" + ir.irmain.IR_ID);
				ir.max_q_end_point = Hist_IR_Max_Q_LENGTH_Buffer.getMaxQLength(ir.irmain.IR_ID);
				final int ret = IRHandling.handleHistUpdate(user_profile, ir);
				log.info("CO_IR_Hist_Update() End, ret=" + ret);
				return ret;
			}
		}
		log.info("CO_IR_Hist_Update() Failed, for history IR, only comments, IR_Tow and IR_Partner can be updated");
		return GlobalVars.RETURN_FAILED; // for history IR, only comments,
											// IR_Tow and IR_Partner can be
											// updated
	}

	@Override
	public int CO_JunctionIR_New(final String userid, final Itpt_IR[] junction_ir) {
		log.info("CO_JunctionIR_New() Start, User ID=" + userid);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			if (junction_ir.length < 1) {
				final Exception e = new Exception("Junction IR list is empty");
				ErrorHandling.MiscError(e);
				return GlobalVars.RETURN_FAILED;
			}
			// fallback, iw uses cause els not cause ir. so we change it to
			// casue ir id
//			if (GlobalVars.isFallbackMode()) {
//				IRHandling.changeCauseELSIDToIRID(junction_ir[0]);
//			}

			final int ret = JunctionIRHandling.handleNew(user_profile, junction_ir);
			for (int i = 0; i < junction_ir.length; i++) {
				IRSpeedChecker.getInstance().recordNewIR(junction_ir[i].irmain.IR_ID);
			}
			log.info("CO_JunctionIR_New() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_JunctionIR_Update(final String userid, final Itpt_IR[] junction_ir) {
		if (junction_ir.length < 1) {
			log.warn("CO_JunctionIR_Update() Start, User ID=" + userid + ", Junction IR list is empty");
			final Exception e = new Exception("Junction IR list is empty");
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		log.info("CO_JunctionIR_Update() Start, User ID=" + userid + ", IR ID=" + junction_ir[0].irmain.IR_ID);

		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);

		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			// fallback, iw uses cause els not cause ir. so we change it to
			// casue ir id
			try {
//				if (GlobalVars.isFallbackMode()) {
//					IRHandling.changeCauseELSIDToIRID(junction_ir[0]);
//				}
				final int ret = JunctionIRHandling.handleUpdate(user_profile, junction_ir);
				for (int i = 0; i < junction_ir.length; i++) {
					IRSpeedChecker.getInstance().recordUpdatedIR(junction_ir[i].irmain.IR_ID);
				}
				log.info("CO_IR_Update() End, ret=" + ret);
				return ret;

			} catch (final Exception e) {
				log.error(e);
			}
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_JunctionIR_Get(final String userid, final int irID, final Itpt_IR_SeqHolder junction_ir,
			final BooleanHolder edit_flag) {
		log.info("CO_JunctionIR_Get() Start, User ID=" + userid + ", IR ID=" + irID + ", edit_flag=" + edit_flag);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final IR_Item item = IRHandling.getIR_Item(irID);
		if (item != null) {
			final Itpt_IR ir = item.getItptIR();
			final Itpt_IR[] subIrs = IRHandling.getJunctionSubIR(ir.irmain.IR_ID);
			junction_ir.value = new Itpt_IR[subIrs.length + 1];

			// fallback, iw need to see cause els not cause ir. so we change it
			// to casue els id
//			if (GlobalVars.isFallbackMode()) {
//				final Itpt_IR temp = new Itpt_IR();
//				temp.irmain = IR_Item.cloneIRMain(ir.irmain);
//				temp.irtype = ir.irtype;
//				temp.displayIrId = ir.displayIrId;
//				temp.important = ir.important;
//				temp.nbOfVeh = ir.nbOfVeh;
//				temp.max_q_end_point = ir.max_q_end_point;
//				IRHandling.changeCauseIRIDToELSID(temp);
//				junction_ir.value[0] = temp;
//				for (int i = 1; i <= subIrs.length; ++i) {
//					junction_ir.value[i] = subIrs[i - 1];
//				}
//			} else {
			junction_ir.value[0] = ir;
			for (int i = 1; i <= subIrs.length; ++i) {
				junction_ir.value[i] = subIrs[i - 1];
			}
//			}

			// try to lock this ir
			// if we can lock this ir, then this IR is editable, else non
			// editable
			final boolean temp = IR_Lock_Buffer.lock(user_profile, item);
			edit_flag.value = temp;

			log.info("CO_GetIR() End, junction_ir.length=" + junction_ir.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			final Exception e = new Exception("IR Not Found For IR ID=" + irID + ", A Null IR Will Be Returned.");
			ErrorHandling.MiscError(e);
			junction_ir.value = new Itpt_IR[1];
			junction_ir.value[0] = IRHandling.getNullIR();
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_UMH_CallinAlarm_New_EA(final String user_id, final itransport.Tech_Alarm_EA alarm,
			final boolean send) {
		log.info("CO_UMH_CallinAlarm_New_EA() Start, User ID=" + user_id + ", Send=" + send + ", Alarm ID="
				+ alarm.alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.CallinAlarm_New_EA(user_profile, alarm, send);
		log.info("CO_UMH_CallinAlarm_New_GLIDE() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UMH_SendEAAlarm(final String user_id, final itransport.Tech_Alarm_EA alarm) {
		log.info("CO_UMH_SendEAAlarm() Start, User=" + user_id + ", Alarm ID=" + alarm.alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		final int ret = TechAlarmHandling.sendEAAlarmToUMH(user_profile, alarm);
		log.info("CO_UMH_SendEAAlarm() End, ret=" + ret);
		return ret;
	}

	/**
	 * Get Corridor ID by road name and km mark
	 */
	@Override
	public int CO_GetEndPointCorridorID(final String road_name, final float km_mark, final short dir,
			final IntHolder eac_id) {
		try {
			eac_id.value = EAC_ROAD_CONFIG.getCorridorId(road_name, dir, km_mark);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final Exception e) {
			log.warn("CO_GetEndPointCorridorID error", e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	@Override
	public int CO_EA_Default_VMSMSG_Set(final String equipId, final String cmd) {
		try {
			final itransportEA.VMSMsgData data = new itransportEA.VMSMsgData();
			data.categoryID = -999;
			data.corridorCode = "-999";
			data.equipType = GlobalVars.getClassID_EA(equipId);
			data.inhibition = 9;
			data.equipID = equipId;
			data.lastUpdateTime = System.currentTimeMillis();
			data.page = GlobalVars.createCorbaAny();

			if (EquipmentClassifier.isCVMSEquipment(equipId) || EquipmentClassifier.isRVMSEquipment(equipId)) {

				final itransportEA.EAMsgPageData pagedata = EAVMSMsgHandling.convertCmdToEAMsgForDefaultMsg(cmd);
				itransportEA.EAMsgPageDataHelper.insert(data.page, pagedata);

			} else if (EquipmentClassifier.isVMS1Equipment(equipId) || EquipmentClassifier.isVMS2Equipment(equipId)) {

				final itransportEA.PGSMsgPageData pagedata = EAVMSMsgHandling.convertCmdToPGSMsgForDefaultMsg(cmd);
				itransportEA.PGSMsgPageDataHelper.insert(data.page, pagedata);

			} else {
				log.debug("CO_EA_Default_VMSMSG_Set - Not a EA Equipment.");
				return GlobalVars.RETURN_SUCCESS;
			}

			final int ret = CorbaClientEA.OI_EA_DefaultVMSMessage(equipId, data);
			log.debug("CorbaServerIW.CO_EA_Default_VMSMSG_Set() ret=" + ret);
			return GlobalVars.RETURN_SUCCESS;

		} catch (final Exception e) {
			log.warn("CO_EA_Default_VMSMSG_Set error", e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	@Override
	public int CO_UMH_CallinAlarm_New_Itpt(final String user_id, final Tech_Alarm_Itpt alarm, final boolean send) {
		log.info("CO_UMH_CallinAlarm_New_Itpt() Start, User ID=" + user_id + ", Send=" + send + ", Alarm ID="
				+ alarm.alarmID);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = TechAlarmHandling.CallinAlarm_New_Itpt(user_profile, alarm, send);
		log.info("CO_UMH_CallinAlarm_New_Itpt() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetItptEquipmentList(final String equipmentType, final ItptEqtInfoStructSeqHolder itptEquipList) {
		log.info("CO_GetItptEquipmentList(" + equipmentType + ") START");
		itptEquipList.value = EquipmentHandling.getItptEqtList(equipmentType);
		if (itptEquipList.value == null) {
			itptEquipList.value = new ItptEqtInfoStruct[0];
			log.info("CO_GetItptEquipmentList(" + equipmentType + ") END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetItptEquipmentList(" + equipmentType + ") END, itptEquipList.length="
					+ itptEquipList.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_Messenger_SendMessage(final String userId, final String[] userList, final String message) {
		log.info("CO_Messenger_SendMessage() Start, userList.length=" + userList.length + ", message=" + message);

		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userId);
		if (user_profile == null) {
			final Exception e = new Exception("User Profile Not Found for User ID=" + userId);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		final int ret = MessengerHandling.sendMessage(user_profile, userList, message);
		log.info("CO_Messenger_SendMessage() End, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_Messenger_GetOnlineUserList(final StringSeqHolder userList) {
		try {
			userList.value = UserLogHandling.getAllOnlineUsers();
			return GlobalVars.RETURN_SUCCESS;
		} catch (final Exception e) {
			log.warn("CO_Messenger_GetOnlineUserList error", e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_Messenger_GetLog(final java.lang.String userId, final long startTime, final long endTime,
			final itransport.MessengerLogItemSeqHolder logList) {
		try {
			logList.value = DB_Messenger.getLog(startTime, endTime);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final Exception e) {
			log.warn("CO_Messenger_GetLog error", e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetVmsTemplateConfig(final itransport.VmsTemplateSeqHolder holder) {
		log.info("CO_GetVmsTemplateConfig() Start");
		try {
			holder.value = DB_VMS_Lib.retrieveVmsTemplateConfig();
			log.info("CO_GetVmsTemplateConfig() End, holder.length=" + holder.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (final Exception e) {
			log.warn("CO_GetVmsTemplateConfig() Failed", e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_Restart_Visinotify(String userid) {
		int ret = restartVisiNotifyLogic(userid);
		try {
			Thread.sleep(5 * 1000);
		} catch (InterruptedException e) {
			log.error(e);
		}
		log.info("Informing all IW to reset VisiNotify...");
		CorbaClientIWs.informVisiNofifyRestarted();
		return ret;
	}

	public static int restartVisiNotifyLogic(String userid) {
		try {
			log.info("CO_Restart_Visinotify() Start, User ID=" + userid);
			boolean triggerByOIE = userid.equals(VisiNotifyWatcher.CONST_VALUE_OIM_USER_ID);
			final UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
			if (!triggerByOIE && user_profile == null) {
				final Exception e = new Exception("User Profile Not Found for User ID=" + userid);
				ErrorHandling.MiscError(e);
				return GlobalVars.RETURN_FAILED;
			} else {
				log.info("CO_Restart_Visinotify() Restarted Event Channel Start");
				int eventChannelRet = CorbaEventChannel.disconn() ? GlobalVars.RETURN_SUCCESS
						: GlobalVars.RETURN_FAILED;
				log.info("CO_Restart_Visinotify() Restarted Event Channel End");
				log.info("CO_Restart_Visinotify() Restarted Visinotify Start");
				int ret = CorbaClientDEM.OD_Restart_Visinotify();
				log.info("CO_Restart_Visinotify() Restarted Visinotify End");
				boolean allValid = ret == GlobalVars.RETURN_SUCCESS && eventChannelRet == GlobalVars.RETURN_SUCCESS;
				log.info("CO_Restart_Visinotify() End, Visinotify_Result=" + ret + ", Event_Channel_Result="
						+ eventChannelRet);
				return allValid ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
			}
		} catch (final Exception e) {
			if (e instanceof org.omg.CORBA.SystemException) {
				log.debug("System Exception occurred: " + e.getMessage());
			} else {
				log.debug("Not a system exception" + e.getMessage());
			}

			log.error(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int CO_GetEmasImageSnapshot(String userid, String alertId, byteSeqHolder snapshotFile) {
		log.info("CO_GetEmasImageSnapshot() Start, User ID=" + userid + ", alertId=" + alertId);
		int ret = TrafficAlertHandling.getEmasImageSnapshot(alertId, snapshotFile);
		log.info("CO_GetEmasImageSnapshot() End, ret=" + ret + ", snapshotFile.length=" + snapshotFile.value.length);

		return ret;
	}

	@Override
	public int CO_SetEmasToggleDuration(String userid, String equipmentType, short duration) {
		log.info("CO_SetEmasToggleDuration() Start, User ID=" + userid + ", equipmentType=" + equipmentType
				+ ", duration=" + duration);
		int ret = DB_Emas_Toggle_Duration.SetEmasToggleDuration(equipmentType, duration);
		log.info("CO_SetEmasToggleDuration() End, ret=" + ret);

		return ret;
	}

	@Override
	public int CO_GetEmasToggleDuration(String equipmentType, ShortHolder duration) {
		log.info("CO_GetEmasToggleDuration() Start, equipmentType=" + equipmentType + ", duration=" + duration.value);
		int ret = DB_Emas_Toggle_Duration.GetEmasToggleDuration(equipmentType, duration);
		log.info("CO_GetEmasToggleDuration() End, ret=" + ret + ", duration=" + duration.value);

		return ret;
	}

	@Override
	public int CO_UpdateListTSPLibrary(String userid, short eway_code, int cate, T_TSP[] tspSeq) {
		log.info("CO_UpdateListTSPLibrary() START, User ID=" + userid + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + tspSeq.length + " libraries"); // ver

		final int ret = VMSLibHandling.handleUpdateTSP(userid, eway_code, cate, tspSeq);
		log.info("CO_UpdateListTSPLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListTTPLibrary(String userid, short eway_code, int cate, T_TTP[] ttpSeq) {
		log.info("CO_UpdateListTTPLibrary() START, User ID=" + userid + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + ttpSeq.length + " libraries"); // ver

		final int ret = VMSLibHandling.handleUpdateTTP(userid, eway_code, cate, ttpSeq);
		log.info("CO_UpdateListTTPLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListTEPLibrary(String userid, short eway_code, int cate, T_TEP[] tepSeq) {
		log.info("CO_UpdateListTEPLibrary() START, User ID=" + userid + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + tepSeq.length + " libraries"); // ver

		final int ret = VMSLibHandling.handleUpdateTEP(userid, eway_code, cate, tepSeq);
		log.info("CO_UpdateListTEPLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListTIPLibrary(String userid, short eway_code, int cate, T_TIP[] tipSeq) {
		log.info("CO_UpdateListTIPLibrary() START, User ID=" + userid + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + tipSeq.length + " libraries"); // ver

		final int ret = VMSLibHandling.handleUpdateTIP(userid, eway_code, cate, tipSeq);
		log.info("CO_UpdateListTIPLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_UpdateListTICLibrary(String userid, short eway_code, int cate, T_TIC[] ticSeq) {
		log.info("CO_UpdateListTICLibrary() START, User ID=" + userid + ", eway_code=" + eway_code + ", cate=" + cate
				+ ", " + ticSeq.length + " libraries"); // ver

		final int ret = VMSLibHandling.handleUpdateTIC(userid, eway_code, cate, ticSeq);
		log.info("CO_UpdateListTICLibrary() END, ret=" + ret);
		return ret;
	}

	@Override
	public int CO_GetTSPLibrary(short eway_code, int cate, T_TSP_SeqHolder tspSeq) {
		log.info("CO_GetTSPLibrary() START, eway_code=" + eway_code + ", cate=" + cate);

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			tspSeq.value = VMSLibHandling.getTSPLibrary(eway_code, cate);
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			int ret = CorbaClientEMAS2.OE_GetVMS_TSP(eway_code, cate, tspSeq);
//			
//			if (ret != GlobalVars.RETURN_SUCCESS) {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TSP library from EMAS"));
//			}
//		}

		if (tspSeq.value == null) {
			tspSeq.value = new T_TSP[0];
			log.warn("CO_GetTSPLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetTSPLibrary() END, tspSeq.length=" + tspSeq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetTTPLibrary(short eway_code, int cate, T_TTP_SeqHolder ttpSeq) {
		log.info("CO_GetTTPLibrary() START, eway_code=" + eway_code + ", cate=" + cate);

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			ttpSeq.value = VMSLibHandling.getTTPLibrary(eway_code, cate);
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			int ret = CorbaClientEMAS2.OE_GetVMS_TTP(eway_code, cate, ttpSeq);
//			
//			if (ret != GlobalVars.RETURN_SUCCESS) {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TTP library from EMAS"));
//			}
//		}

		if (ttpSeq.value == null) {
			ttpSeq.value = new T_TTP[0];
			log.warn("CO_GetTTPLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetTTPLibrary() END, ttpSeq.length=" + ttpSeq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetTEPLibrary(short eway_code, int cate, T_TEP_SeqHolder tepSeq) {
		log.info("CO_GetTEPLibrary() START, eway_code=" + eway_code + ", cate=" + cate);

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			tepSeq.value = VMSLibHandling.getTEPLibrary(eway_code, cate);
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			int ret = CorbaClientEMAS2.OE_GetVMS_TEP(eway_code, cate, tepSeq);
//			
//			if (ret != GlobalVars.RETURN_SUCCESS) {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TEP library from EMAS"));
//			}
//		}

		if (tepSeq.value == null) {
			tepSeq.value = new T_TEP[0];
			log.warn("CO_GetTEPLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetTEPLibrary() END, tepSeq.length=" + tepSeq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetTIPLibrary(short eway_code, int cate, T_TIP_SeqHolder tipSeq) {
		log.info("CO_GetTIPLibrary() START, eway_code=" + eway_code + ", cate=" + cate);

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			tipSeq.value = VMSLibHandling.getTIPLibrary(eway_code, cate);
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			int ret = CorbaClientEMAS2.OE_GetVMS_TIP(eway_code, cate, tipSeq);
//			
//			if (ret != GlobalVars.RETURN_SUCCESS) {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TIP library from EMAS"));
//			}
//		}

		if (tipSeq.value == null) {
			tipSeq.value = new T_TIP[0];
			log.warn("CO_GetTIPLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetTIPLibrary() END, tipSeq.length=" + tipSeq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_GetTICLibrary(short eway_code, int cate, T_TIC_SeqHolder ticSeq) {
		log.info("CO_GetTICLibrary() START, eway_code=" + eway_code + ", cate=" + cate);

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			ticSeq.value = VMSLibHandling.getTICLibrary(eway_code, cate);
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			int ret = CorbaClientEMAS2.OE_GetVMS_TIC(eway_code, cate, ticSeq);
//			
//			if (ret != GlobalVars.RETURN_SUCCESS) {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TIC library from EMAS"));
//			}
//		}

		if (ticSeq.value == null) {
			ticSeq.value = new T_TIC[0];
			log.warn("CO_GetTICPLibrary() END, ret=null");
			return GlobalVars.RETURN_FAILED;
		} else {
			log.info("CO_GetTICPLibrary() END, ticSeq.length=" + ticSeq.value.length);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int CO_EMAS_Full_Graphic_Remote_Ctrl(String User_ID, String Command_ID, RemoteControl remoteCtrl) {
		log.info("CO_EMAS_Full_Graphic_Remote_Ctrl() Start, User ID=" + User_ID + ", remoteCtrl.equipID="
				+ remoteCtrl.equipID + ", remoteCtrl.cmdCode=" + remoteCtrl.cmdCode);
		final UserProfile user_profile = UserLogHandling.retrieveUserProfile(User_ID);
		log.debug("CO_EMAS_Full_Graphic_Remote_Ctrl() Start, retrieve User Profile");
		if (user_profile == null) {
			final Exception e = new Exception(
					"CO_EMAS_Full_Graphic_Remote_Ctrl(). User Profile Not Found for User ID=" + User_ID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else {
			log.debug("CO_EMAS_Full_Graphic_Remote_Ctrl() Start,  User Profile is not null");
			final int ret = EMASEquipCtrlHandling.handleEquipCtrlNewEMAS(user_profile, Command_ID, remoteCtrl);
			log.info("CO_EMAS_Full_Graphic_Remote_Ctrl() End, ret=" + ret);
			return ret;
		}
	}

	@Override
	public int CO_Get_JetFanList(EMJetFanListSeqHolder jflist) {
		try {
			log.info("CO_Get_JetFanList() Start");
			jflist.value = DB_His_Emas_Pmcs_Rt_Attr.getJetFanList();
			log.info("CO_Get_JetFanList() End, jflist.length=" + jflist.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			log.info("CO_Get_JetFanList(). No Jet Fan on the List");
			return GlobalVars.RETURN_FAILED;
		}

	}

	@Override
	public int CO_Update_Event_Count(String iw_id, int num_event) {
		log.info("CO_Update_Event_Count(), iw_id=" + iw_id + ", num_event=" + num_event);
		VisiNotifyWatcher.getInstance().IWCheckInVisiNotifyEvents(iw_id, num_event);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_Inform_Issue_Login(String iw_id) {
		log.info("CO_Inform_Issue_Login(), iw_id=" + iw_id);
		VisiNotifyWatcher.getInstance().reportIWLoginIssue(iw_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_Get_AllIRSpeed(IRSpeedSeqHolder all_ir_speed) {
		try {
			log.info("CO_Get_AllIRSpeed() Start");
			all_ir_speed.value = IRSpeedChecker.getInstance().getAllIRSpeed().toArray(new IRSpeed[0]);
			log.info("CO_Get_AllIRSpeed() End, all_ir_speed.length=" + all_ir_speed.value.length);
		} catch (Exception e) {
			log.error("Error encountered for CO_Get_AllIRSpeed().", e);
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_Get_IRSpeed(int ir_id, IRSpeedHolder ir_speed) {
		try {
			log.info("CO_Get_IRSpeed() Start, ir_id=" + ir_id);
			ir_speed.value = IRSpeedChecker.getInstance().getIRSpeed(ir_id);
			log.info("CO_Get_IRSpeed() End, ir_speed.speed=" + ir_speed.value.speed + ", ir_speed.colorType="
					+ ir_speed.value.colorType);
		} catch (Exception e) {
			log.error("Error encountered for CO_Get_IRSpeed().", e);
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetConfig_IRSpeedPicCode(IRSpeedPicCodeListSeqHolder ir_speed_pic_lst) {
		try {
			log.info("CO_GetConfig_IRSpeedPicCode() Start");
			ir_speed_pic_lst.value = IRSpeedChecker.getInstance().getIRSpeedIWPicCodeConfig()
					.toArray(new IRSpeedPicCodeList[0]);
			log.info("CO_GetConfig_IRSpeedPicCode() End, ir_speed_pic_lst.length=" + ir_speed_pic_lst.value.length);
		} catch (Exception e) {
			log.error("Error encountered for CO_GetConfig_IRSpeedPicCode().", e);
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int CO_GetConfig_IRSpeedBand(IRSpeedBandListSeqHolder speed_band_lst) {
		try {
			log.info("CO_GetConfig_IRSpeedBand() Start");
			speed_band_lst.value = IRSpeedChecker.getInstance().getIRSpeedBandConfig().toArray(new IRSpeedBandList[0]);
			log.info("CO_GetConfig_IRSpeedBand() End, speed_band_lst.length=" + speed_band_lst.value.length);
		} catch (Exception e) {
			log.error("Error encountered for CO_GetConfig_IRSpeedBand().", e);
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;
	}

}
