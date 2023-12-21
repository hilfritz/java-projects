package itransport.oim.oie.pp;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.PPCmdStruct;
import itransport.PrdPlanHeaderStruct;
import itransport.PrdPlanStruct;
import itransport.ResponsePrdPlanStruct;
import itransport.SchedulePrdPlanStruct;
import itransport.T_CMD;
import itransport.T_SCN;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_FireArea_Config;
import itransport.oim.oie.db.ope.DB_Predefined_Plan;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.intf.emas.EMAS_RC_Base;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.fireplan.FireProcess_Buffer;
import itransportEA.PredefPlanData;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The implementation of logic flow of PP handling.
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

public class PPHandling {
	private static Logger log = Logger.getLogger(PPHandling.class);
	// schedule buffer holds all scheduled pp added by IW users. It has its own
	// thread
	// to check when to notify IWs that a pp should begin
	private static PP_Scheduled_Buffer _schedule_buffer = PP_Scheduled_Buffer.getInstance();

	// pp cmd buffer, holds all cmds in every PP activated by IW users. It has its
	// own thread
	// to check time out
	private static PP_CMD_Buffer _pp_cmd_buffer = PP_CMD_Buffer.getInstance();

	private static FB_PrdPlan_Store _FB_PrdPlan_buffer = new FB_PrdPlan_Store();

	public static final int PP_TYPE_EMAS = 0;
	// public static final int PP_TYPE_GLIDE = 1;
	public static final int PP_TYPE_MIXED = 2;
	// public static final int PP_TYPE_ST = 3;
	public static final int PP_TYPE_EA = 4;
	public static final int PP_TYPE_PGS = 5;

	// if a cmd_id is part of a predefined plan, this fucntion return true
	public static boolean isPPCommand(String cmd_id) {
		log.debug("Is PP Cmd: " + cmd_id + " ? " + _pp_cmd_buffer.exists(cmd_id));
		return _pp_cmd_buffer.exists(cmd_id);
	}

	public static void addIntoPPCmdBuffer(String cmd_id, PP_CMD_Info info) {
		log.debug("Adding into Buffer : " + cmd_id);
		_pp_cmd_buffer.add(cmd_id, info);
	}

	public static int handleCCSAck(String cmd_id, int ack_code) {
		log.debug("Handle CCS Ack : " + cmd_id);
		PP_CMD_Info info = _pp_cmd_buffer.get(cmd_id);
		if (info != null) {
			info.setCCSAck(ack_code);
			if (info.isAcknowleged()) {
				_pp_cmd_buffer.delete(cmd_id);
				info.replyAckToIW();

				info.saveAckMonitor();
			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.warn("handleCCSAck, CMD ID Nt Found, CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int handleFELSAck(String cmd_id, int ack_code) {
		log.debug("Handle FELS Ack : " + cmd_id);
		PP_CMD_Info info = _pp_cmd_buffer.get(cmd_id);
		if (info != null) {
			info.setFELSAck(ack_code);
			if (info.isAcknowleged()) {
				_pp_cmd_buffer.delete(cmd_id);
				info.replyAckToIW();

				info.saveAckMonitor();
			}

			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.warn("handleFELSAck, CMD ID Not Found, CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void initScheduled_Plan_Buffer() {
		// 8.9.3.1 Initialisation of Scheduled Plan Buffer
		SchedulePrdPlanStruct[] items = null;
		try {
			if (GlobalVars.isPlatformMode()) {
				items = DB_Predefined_Plan.getSchedulePlanList();
			} else {
				return;
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (items != null) {
			PP_Scheduled_Item[] sp = new PP_Scheduled_Item[items.length];
			for (int i = 0; i < sp.length; i++) {
				try {
					// because this is no user for the plan just read from db, we create
					// an empty user profile
					UserProfile nouse = UserProfile.getNullUserProfile();
					sp[i] = new PP_Scheduled_Item(nouse, items[i]);
					_schedule_buffer.add(sp[i]);
				} catch (Exception e) {
					ErrorHandling.MiscError("PrefefinedPlan: Corresponding plan not found", e);
				}
			}
		}
	}

	// version 6.19
	public static PrdPlanStruct createPrdPlan(java.lang.String userid, itransport.PrdPlanStruct pp) {
		// 8.9.3.2 Operator creates a predefined plan
		log.debug("PPHandling.createPrdPlan(), User ID=" + userid + ", plan=" + pp.toString());
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);

		PrdPlanStruct returnStruct = null;

		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);

			return returnStruct;

		}
		returnStruct = new PrdPlanStruct(pp.PP_HEADER, pp.PP_CMD_LIST);
		// Feb. 02, 2005--Chen Gang, reset all ack values to -1 for the new plan
		for (int i = 0; i < pp.PP_CMD_LIST.length; i++) {
			pp.PP_CMD_LIST[i].ack = EMAS_RC_Base.ACK_NOVALUE;
		}
		// Feb. 02, 2005

		PP_Item item = new PP_Item(user_profile, pp);

		returnStruct.PP_HEADER.PP_ID = 0;
		returnStruct.PP_HEADER.EXTERNAL_ID = -1;
		pp.PP_HEADER.EXTERNAL_ID = -1;

		try {
			returnStruct.PP_HEADER.PP_ID = item.saveToDB();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (returnStruct.PP_HEADER.PP_ID > 0) {
			if (item.isEMASOnlyPlan()) {

				// if unable to connect to EMAS database, return fail.
				if (!CorbaClientEMAS2.isConnectionOK()) {
					log.debug("PPHandling.createPrdPlan - Problem connecting to EMAS database. Aborting operation.");
					return pp; // to indicate an error for the planID generated
				}
				returnStruct.PP_HEADER.EXTERNAL_ID = item.savePlanToEMAS(user_profile);
			}

			if (item.isSTOnlyPlan()) {
				returnStruct.PP_HEADER.EXTERNAL_ID = item.savePlanToST(user_profile);
			}

			if (item.isEAOnlyPlan()) {
				if (!CorbaClientEA.isConnectionOK()) {
					log.debug("PPHandling.createPrdPlan() - Problem connecting to EA. Aborting operation.");
					return pp; // to indicate an error for the planID generated
				}
				returnStruct.PP_HEADER.EXTERNAL_ID = item.savePlanToEA(user_profile);
			}

			if (item.isPGSOnlyPlan()) {
				if (!CorbaClientEA.isConnectionOK()) {
					log.debug("PPHandling.createPrdPlan() - Problem connecting to EA. Aborting operation.");
					return pp; // to indicate an error for the planID generated
				}
				returnStruct.PP_HEADER.EXTERNAL_ID = item.savePlanToPGS(user_profile);
			}

			item.log(PP_Item.LOG_PREDEFINED_PLAN_ADD);

		} // if count > 0
		log.debug("PPHandling.createPrdPlan() END, User ID=" + userid);

		return returnStruct;
	} // end createPrdPlan()

	/**
	 * Modifies a predefined plan. If the description is different (from that in
	 * Db), finds the corresponding entry in the firearea_plan_config and update it
	 * when the plan's fire mode is 1.
	 * 
	 * @param userid User making the modification
	 * @param pp     The updated predefined plan
	 * @return Number of rows affected
	 */
	public static int updatePlan(String userid, itransport.PrdPlanStruct pp) {
		String oldPPDesc = null;
		log.debug("PPHandling.updatePlan() START");

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED; // -1; // to indicate error in number of
			// items updated
		}

		// Nov. 26, 2004--Chen Gang, reset all ack values to -1 when it is
		// configured
		for (int i = 0; i < pp.PP_CMD_LIST.length; i++) {
			pp.PP_CMD_LIST[i].ack = EMAS_RC_Base.ACK_NOVALUE;
		}
		// Nov. 26, 2004--End

		PP_Item item = new PP_Item(user_profile, pp);
		int count = 0;
		try {
			// if firemode = 1 update firearea plan config
			if (pp.PP_HEADER.FIRE_MODE == PP_Item.FIRE_MODE_YES) {
				// obtain the old PP description for updating firearea plan config
				oldPPDesc = DB_Predefined_Plan.getPrdPlanDesc(pp.PP_HEADER.PP_ID);

				// update the fire area plan if the descriptions are different
				if (!oldPPDesc.equals(pp.PP_HEADER.PP)) {
					// update fireArea plan config
					boolean active = pp.PP_HEADER.DEACTIVATION == 0 ? true : false;
					DB_FireArea_Config.updateFireAreaPlan(oldPPDesc, pp.PP_HEADER.PP, active);
				} // end if descriptions not equal.
			} // end if firemode

			// Update the plan
			count = item.updateDB();
			_schedule_buffer.updatePlan(pp);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			if (item.isEMASOnlyPlan()) {

				// if unable to connect to EMAS database, return fail.
				if (!CorbaClientEMAS2.isConnectionOK()) {
					log.debug("Problem connecting to EMAS database. Aborting operation.");
					return GlobalVars.RETURN_FAILED; // -1; // to indicate error in number
					// of items updated
				}

				item.updatePlanEMAS(user_profile);
			}

			if (item.isSTOnlyPlan()) {
				item.updatePlanST(user_profile);
			}

			if (item.isEAOnlyPlan()) {
				if (!CorbaClientEA.isConnectionOK()) {
					log.debug("Problem connecting to EA. Aborting operation.");
					return GlobalVars.RETURN_FAILED; // -1; // to indicate error in number
					// of items updated
				}

				item.updatePlanEA(user_profile);
			}

			if (item.isPGSOnlyPlan()) {
				if (!CorbaClientEA.isConnectionOK()) {
					log.debug("Problem connecting to EA. Aborting operation.");
					return GlobalVars.RETURN_FAILED; // -1; // to indicate error in number
					// of items updated
				}

				item.updatePlanPGS(user_profile);
			}

			item.log(PP_Item.LOG_PREDEFINED_PLAN_UPDATE);
		} // if count > 0
		log.debug("PPHandling.updatePlan() END");

		return count;
	} // end updatePlan()

	/**
	 * Deletes the Predefined Plan
	 * 
	 * @param userid User making the action
	 * @param PP_ID  the PPID of the plan to be deleted
	 * @return Number of rows deleted
	 */
	public static int deletePrdPlan(String userid, int PP_ID) {
		log.debug("PPHandling.deletePrdPlan() START, User ID=" + userid + ", PP ID=" + PP_ID);

		int count = 0;

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return count;
		}

		try {
			PrdPlanStruct data = DB_Predefined_Plan.getPrdPlan(PP_ID);
			PP_Item item = new PP_Item(user_profile, data);
			count = item.deleteFromDB();

			if (count > 0) {
				if (item.isEMASOnlyPlan()) {

					// if unable to connect to EMAS database, return fail.
					if (!CorbaClientEMAS2.isConnectionOK()) {
						log.debug("Problem connecting to EMAS database. Aborting operation.");
						return -1; // to indicate error in number of items deleted
					}

					item.deletePlanFromEMAS(user_profile);
				}

				if (item.isSTOnlyPlan()) {
					item.deletePlanFromST(user_profile);
				}

				if (item.isEAOnlyPlan()) {
					if (!CorbaClientEA.isConnectionOK()) {
						log.debug("Problem connecting to EA. Aborting operation.");
						return -1; // to indicate error in number of items deleted
					}

					item.deletePlanFromEA(user_profile);
				}

				item.log(PP_Item.LOG_PREDEFINED_PLAN_DELETE);
			} // if count > 0
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PPHandling.deletePrdPlan() END, User ID=" + userid + ", PP ID=" + PP_ID);
		return count;
	} // end deletePrdPlan

	/**
	 * Obtains a Predefined plan
	 * 
	 * @param PP_ID PPID of the plan
	 * @return Predefined Plan
	 */
	public static PrdPlanStruct getPrdPlan(int PP_ID) {
		log.debug("PPHandling.getPrdPlan() START, PP ID=" + PP_ID);
		PrdPlanStruct returnStruct = null;
		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				returnStruct = DB_Predefined_Plan.getPrdPlan(PP_ID);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			// get from buffer - filled during getPrdPlanList()
//			returnStruct = _FB_PrdPlan_buffer.get(PP_ID);
//		}
		log.debug("PPHandling.getPrdPlan() END");
		return returnStruct;
	} // end getPrdPlan()

	/* ver 6.28 - new pp_zone */
	public static PrdPlanHeaderStruct[] getPrdPlanList(short pp_type, short pp_zone, short fireMode,
			short activationFlag) {
		log.debug("PPHandling.getPrdPlanList() START, PP Type=" + pp_type + ", zone=" + pp_zone + ", Fire Mode="
				+ fireMode + ", Act Flag=" + activationFlag);
		PrdPlanHeaderStruct[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				returnStruct = DB_Predefined_Plan.getPrdPlanList(pp_type, pp_zone, fireMode, activationFlag);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			List<PrdPlanHeaderStruct> returnStructList = new ArrayList<PrdPlanHeaderStruct>();
//
//			T_SCN_SeqHolder holder = new T_SCN_SeqHolder();
//			T_SCN_SeqHolder holder_st = new T_SCN_SeqHolder();
//			int scnType, ret;
//
//			if (fireMode == 1) {
//				scnType = 1;
//			} else {
//				scnType = 0;
//			}
//			// //////////////////PLAN_TYPE_EMAS
//			if (pp_type == PP_TYPE_EMAS) {
//				ret = CorbaClientEMAS2.OE_GetSenario(scnType, activationFlag, holder);
//				if (ret == GlobalVars.RETURN_SUCCESS) {
//					T_SCN[] list = holder.value;
//					for (int i = 0; i < list.length; i++) {
//						PrdPlanStruct item = createPrdPlan(list[i]);
//						// add to buffer
//						addToPPBuffer_FB(item); // insert the PrdPlan
//						returnStructList.add(item.PP_HEADER); // only header is needed for the
//						// return
//						log.debug("PPHandling.getPrdPlanList() PP Header[" + i + "]=" + item.PP_HEADER.toString());
//					}
//					returnStruct = returnStructList.toArray(new PrdPlanHeaderStruct[0]);
//				} else {
//					ErrorHandling.MiscError(new Exception("Unable to obtain Scneario from EMAS"));
//				}
//			}
//
//			if (pp_type == PP_TYPE_EA) {
//
//				try {
//					PredefPlanDataSeqHolder eaHolder = new PredefPlanDataSeqHolder();
//					ret = CorbaClientEA.OI_EA_PP_GetList(eaHolder);
//					if (ret == GlobalVars.RETURN_SUCCESS) {
//						PredefPlanData[] planList = eaHolder.value;
//						for (int i = 0; i < planList.length; ++i) {
//							if (planList[i].ppType == PP_TYPE_EA || planList[i].ppType == PP_TYPE_PGS
//									|| planList[i].ppType == PP_TYPE_MIXED) {
//								PrdPlanStruct item = createPrdPlanEA(planList[i]);
//
//								if ((item.PP_HEADER.DEACTIVATION == activationFlag)
//										&& (item.PP_HEADER.FIRE_MODE == fireMode)
//										&& (item.PP_HEADER.ZONE_ID == pp_zone)) {
//									// add to buffer
//									addToPPBuffer_FB(item); // insert the PrdPlan
//									returnStructList.add(item.PP_HEADER); // only header is needed
//									log.debug("PPHandling.getPrdPlanList() PP Header[" + i + "]="
//											+ item.PP_HEADER.toString());
//								}
//							}
//						}
//						returnStruct = returnStructList.toArray(new PrdPlanHeaderStruct[0]);
//					} else {
//						ErrorHandling.MiscError(new Exception("Unable to obtain Predefined Plan from EA"));
//					}
//
//				} catch (Exception e) {
//					ErrorHandling.DBError(e);
//				}
//			}
//
//			if (pp_type == PP_TYPE_PGS) {
//				try {
//					PredefPlanDataSeqHolder pgsHolder = new PredefPlanDataSeqHolder();
//					ret = CorbaClientEA.OI_EA_PP_GetList(pgsHolder);
//					if (ret == GlobalVars.RETURN_SUCCESS) {
//						PredefPlanData[] planList = pgsHolder.value;
//						for (int i = 0; i < planList.length; ++i) {
//							if (planList[i].ppType == pp_type) {
//								PrdPlanStruct item = createPrdPlanPGS(planList[i]);
//
//								if ((item.PP_HEADER.DEACTIVATION == activationFlag)
//										&& (item.PP_HEADER.FIRE_MODE == fireMode)
//										&& (item.PP_HEADER.ZONE_ID == pp_zone)) {
//									// add to buffer
//									addToPPBuffer_FB(item); // insert the PrdPlan
//									returnStructList.add(item.PP_HEADER); // only header is needed
//									log.debug("PPHandling.getPrdPlanList() PP Header[" + i + "]="
//											+ item.PP_HEADER.toString());
//								}
//							}
//						}
//						returnStruct = returnStructList.toArray(new PrdPlanHeaderStruct[0]);
//					} else {
//						ErrorHandling.MiscError(new Exception("Unable to obtain Predefined Plan from PGS"));
//					}
//				} catch (Exception e) {
//					ErrorHandling.DBError(e);
//				}
//			}
//
//			// /////////// PLAN_TYPE_ST
//			if (pp_type == 2) {
//				ret = CorbaClientST.OS_PP_GetList(holder_st);
//				if (ret == GlobalVars.RETURN_SUCCESS) {
//					T_SCN[] list = holder_st.value;
//					for (int i = 0; i < list.length; i++) {
//						PrdPlanStruct item = createPrdPlanST(list[i]);
//						if ((item.PP_HEADER.DEACTIVATION == activationFlag) && (item.PP_HEADER.FIRE_MODE == fireMode)
//								&& (item.PP_HEADER.ZONE_ID == pp_zone)) {
//							// add to buffer
//							addToPPBuffer_FB(item); // insert the PrdPlan
//							returnStructList.add(item.PP_HEADER); // only header is needed for the
//							// return
//							log.debug("PPHandling.getPrdPlanList() PP Header[" + i + "]=" + item.PP_HEADER.toString());
//						}
//					}
//					returnStruct = returnStructList.toArray(new PrdPlanHeaderStruct[0]);
//				} else {
//					ErrorHandling.MiscError(new Exception("Unable to obtain pp from ST"));
//				}
//			}
//
//		}
		log.debug("PPHandling.getPrdPlanList() END");
		return returnStruct;
	} // end getPrdPlanList()

	public static void addToPPBuffer_FB(PrdPlanStruct item) {
		_FB_PrdPlan_buffer.add(item);
	}

	public static PrdPlanStruct createPrdPlan(T_SCN data) {
		PrdPlanStruct item;
		PrdPlanHeaderStruct header;
		PPCmdStruct[] cmdList;

		header = newPPHeader(data);

		T_CMD[] tCmdList = data.CmdList;
		List<PPCmdStruct> list = new LinkedList<PPCmdStruct>();
		int counter = 0; // to generate the running sequence number for
		// PPCmdStruct's cmd_id

		for (int i = 0; i < tCmdList.length; i++) {
			// if delay != 0, insert a new PPCmdStruct for delay
			if (tCmdList[i].Delay != 0 && tCmdList[i].equipmentid.equals("")) {
				list.add(newPPDelayCmd(counter++, tCmdList[i].Delay));
			} else {

				// insert the cmd item
				list.add(newPPCmd(counter++, tCmdList[i]));
			}
		}
		if (list.size() > 0) {
			cmdList = list.toArray(new PPCmdStruct[0]);
		} else {
			cmdList = new PPCmdStruct[0];
		}
		item = new PrdPlanStruct(header, cmdList);
		return item;
	} // end createPrdPlan()

	// For EA
	public static PrdPlanStruct createPrdPlanEA(PredefPlanData predefPlanData) {
		PrdPlanHeaderStruct header = new PrdPlanHeaderStruct(predefPlanData.ppID, predefPlanData.ppDesc,
				(short) PP_TYPE_EA, // force to type EA for CCM Display
				predefPlanData.externalID, predefPlanData.inhibition, predefPlanData.fireMode,
				predefPlanData.deactivation, (short) -1);

		PPCmdStruct[] cmdList = new PPCmdStruct[predefPlanData.cmdList.length];
		for (int i = 0; i < cmdList.length; ++i) {
			log.debug("PPHandling.createPrdPlanEA.CommandList=" + predefPlanData.cmdList[i].toString());
			cmdList[i] = new PPCmdStruct();
			cmdList[i].CMD_ID = predefPlanData.cmdList[i].cmdID;
			cmdList[i].EQT_SITE_ID = predefPlanData.cmdList[i].ctrl.equipID;
			cmdList[i].CTRL_TYPE = predefPlanData.cmdList[i].ctrl.cmdCode;

			String systemId = predefPlanData.cmdList[i].sysID;
			if (systemId.equals("PGS"))
			// it is PGS Page data. Convert to PGS Page data format
			{
				cmdList[i].SYS_ID = "PG";
				cmdList[i].CMD_PARA = EAVMSMsgHandling.changeFromPGSFormat(predefPlanData.cmdList[i].ctrl);
			} else // it is EA Page data. Convert from EA Page data format
			{
				cmdList[i].SYS_ID = systemId;
				cmdList[i].CMD_PARA = EAVMSMsgHandling.changeFromEAFormat(predefPlanData.cmdList[i].ctrl);
			}
		}

		PrdPlanStruct plan = new PrdPlanStruct(header, cmdList);
		return plan;
	}

	public static PrdPlanStruct createPrdPlanPGS(PredefPlanData predefPlanData) {
		PrdPlanHeaderStruct header = new PrdPlanHeaderStruct(predefPlanData.ppID, predefPlanData.ppDesc,
				predefPlanData.ppType, predefPlanData.externalID, predefPlanData.inhibition, predefPlanData.fireMode,
				predefPlanData.deactivation, (short) -1);

		PPCmdStruct[] cmdList = new PPCmdStruct[predefPlanData.cmdList.length];
		for (int i = 0; i < cmdList.length; ++i) {
			cmdList[i] = new PPCmdStruct();
			cmdList[i].SYS_ID = predefPlanData.cmdList[i].sysID;
			cmdList[i].CMD_ID = predefPlanData.cmdList[i].cmdID;
			cmdList[i].EQT_SITE_ID = predefPlanData.cmdList[i].ctrl.equipID;
			cmdList[i].CTRL_TYPE = predefPlanData.cmdList[i].ctrl.cmdCode;
			cmdList[i].CMD_PARA = EAVMSMsgHandling.changeFromPGSFormat(predefPlanData.cmdList[i].ctrl);
		}

		PrdPlanStruct plan = new PrdPlanStruct(header, cmdList);
		return plan;
	}

	public static PrdPlanStruct createPrdPlanST(T_SCN data) {
		PrdPlanStruct item;
		PrdPlanHeaderStruct header;
		PPCmdStruct[] cmdList;
		header = newPPHeaderST(data);
		T_CMD[] tCmdList = data.CmdList;
		List<PPCmdStruct> list = new LinkedList<PPCmdStruct>();
		int counter = 1; // to generate the running sequence number for
		// PPCmdStruct's cmd_id

		for (int i = 0; i < tCmdList.length; i++) {
			// if delay != 0, insert a new PPCmdStruct for delay
			if (tCmdList[i].Delay != 0 && tCmdList[i].equipmentid.equals("")) {
				list.add(newPPDelayCmd(counter++, tCmdList[i].Delay));
			} else {

				// insert the cmd item
				list.add(newPPCmdST(counter++, tCmdList[i]));
			}
		}
		if (list.size() > 0) {
			cmdList = list.toArray(new PPCmdStruct[0]);
		} else {
			cmdList = new PPCmdStruct[0];
		}
		item = new PrdPlanStruct(header, cmdList);
		return item;
	} // end createPrdPlanST()

	private static PrdPlanHeaderStruct newPPHeader(T_SCN data) {
		return new PrdPlanHeaderStruct(data.SCNID, data.Description, (short) PP_Item.PLAN_TYPE_EMAS, data.SCNID,
				(short) data.Inhibition, // same as PP_ID for fallback
				(short) data.Fire, (short) data.Deactivation, (short) -1 /* ver 6.28 */);
	}

	private static PrdPlanHeaderStruct newPPHeaderST(T_SCN data) {
		return new PrdPlanHeaderStruct(data.SCNID, data.Description, (short) PP_Item.PLAN_TYPE_ST, data.SCNID,
				(short) data.Inhibition, // same as PP_ID for fallback
				(short) data.Fire, (short) data.Deactivation, (short) -1 /* ver 6.28 */);
	}

	private static PPCmdStruct newPPDelayCmd(int ID, int delay) {
		return new PPCmdStruct(ID, PP_Item.CMD_TYPE_DELAY, PP_Item.CMD_TYPE_DELAY, PP_Item.CMD_TYPE_DELAY, "" + delay,
				(short) 0, -1); // ack
	}

	private static PPCmdStruct newPPCmd(int ID, T_CMD tCmd) {
		return new PPCmdStruct(ID, PP_Item.CMD_TYPE_EMAS, tCmd.AttrCode, tCmd.equipmentid, tCmd.AttrValue, tCmd.Confirm,
				-1);
	}

	private static PPCmdStruct newPPCmdST(int ID, T_CMD tCmd) {
		return new PPCmdStruct(ID, PP_Item.CMD_TYPE_ST, tCmd.AttrCode, tCmd.equipmentid, tCmd.AttrValue, tCmd.Confirm,
				-1);
	}

	public static int createSchedule(String userid, itransport.SchedulePrdPlanStruct sch_pp) {
		// 8.9.3.6 Operator creates a schedule for a predefined plan
		log.debug("PPHandling.createSchedule() START, User ID=userid, Sch PP=" + sch_pp.toString());

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED; // -1; // to indicate error in generating
			// thee ID
		}

		int newID = 0;
		PP_Scheduled_Item item = null;
		try {
			item = new PP_Scheduled_Item(user_profile, sch_pp);
			if (item.isEMASOnlyPlan()) {
				if (!CorbaClientEMAS2.isConnectionOK()) {
					log.debug("Problem connecting to EMAS database. Aborting operation.");
					return -1; // to indicate error in generating thee ID
				}
			}
		} catch (Exception e) {
			ErrorHandling.DBError("CreateSchedule Faild, Corresponding PP not Found", e);
			return 0;
		}

		try {
			newID = item.saveToDB();
			if (newID > 0) {
				_schedule_buffer.add(item); // add into buffer so some time later it
				// will inform IWs
				if (item.isEMASOnlyPlan()) {
					item.sendToEMAS(user_profile);
				}
				item.log(PP_Scheduled_Item.LOG_SCHEDULED_PLAN_ADD);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		} // if count > 0
		log.debug("PPHandling.createSchedule() END");
		return newID;
	} // end createSchedule()

	public static int deleteSchedule(String userid, int sp_id) {
		// 8.9.3.7 Operator deletes the schedule for a predefined plan
		log.debug("PPHandling.deleteSchedule() START, User ID=" + userid + ", Schedule ID=" + sp_id);

		int count = 0;

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return count;
		}

		try {
			SchedulePrdPlanStruct data = DB_Predefined_Plan.getScheduledPlan(sp_id);
			PP_Scheduled_Item item = new PP_Scheduled_Item(user_profile, data);
			if (item.isEMASOnlyPlan()) {
				if (!CorbaClientEMAS2.isConnectionOK()) {
					log.debug("Problem connecting to EMAS database. Aborting operation.");
					return -1; // to indicate error in number of rows deleted
				}
			}
			count = item.deleteFromDB();

			if (count > 0) {
				_schedule_buffer.delete(item);
				if (item.isEMASOnlyPlan()) {
					item.deleteFromEMAS(user_profile);
				}
				item.log(PP_Scheduled_Item.LOG_SCHEDULED_PLAN_DELETE);
			} // if count > 0
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PPHandling.deleteSchedule() END, User ID=" + userid + ", Schedule ID=" + sp_id);
		return count;
	} // end deleteSchedule

	public static SchedulePrdPlanStruct[] getSchedule(int PPID) {
		log.debug("PredefinedPlanHandling.getSchedule() START");
		SchedulePrdPlanStruct[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) {
			// PLATFORM MODE
			try {
				returnStruct = DB_Predefined_Plan.getScheduledPlanList(PPID);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) {
//
//			// FALLBACK MODE get from buffer - filled during getSchdulePlanList()
//			if (!_FB_SchPrdPlan_buffer.isFilled()) { // if the buffer is not filled
//				// yet, call
//				// getSchdulePlanList() to fill
//				// it
//				getSchdulePlanList();
//
//			}
//			returnStruct = _FB_SchPrdPlan_buffer.get(PPID);
//		}
		log.debug("PPHandling.getSchedule() END");

		return returnStruct;
	} // end getSchedule

	public static SchedulePrdPlanStruct[] getSchdulePlanList() {
		log.debug("PPHandling.getSchdulePlanList() START");
		SchedulePrdPlanStruct[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				returnStruct = DB_Predefined_Plan.getSchedulePlanList();
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			T_SCN_PROG_SeqHolder holder = new T_SCN_PROG_SeqHolder();
//			int ret = CorbaClientEMAS2.OE_GetScheduledScenario(holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				T_SCN_PROG[] list = holder.value;
//				returnStruct = new SchedulePrdPlanStruct[list.length];
//				for (int i = 0; i < list.length; i++) {
//					SchedulePrdPlanStruct item = createScheduledPP(list[i]);
//					// add to buffer
//					_FB_SchPrdPlan_buffer.add(item);
//					returnStruct[i] = item;
//				}
//				// now the schedule buffer is filled
//				_FB_SchPrdPlan_buffer.setFilled(true);
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain Scheduled Scenario from EMAS"));
//			}
//		}
		log.debug("PPHandling.getSchdulePlanList() END");
		return returnStruct;
	} // end getPlanList()

	public static int modifySchedule(java.lang.String user_id, itransport.SchedulePrdPlanStruct sch_pp) {
		log.debug("PPHandling.modifySchedule() START, User ID=" + user_id + ", Sch PP=" + sch_pp.toString());

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(user_id);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + user_id);
			ErrorHandling.MiscError(e);
			return -1; // to indicate error in number of items modified
		}

		PP_Scheduled_Item item = null;
		try {
			item = new PP_Scheduled_Item(user_profile, sch_pp);
			if (item.isEMASOnlyPlan()) {
				if (!CorbaClientEMAS2.isConnectionOK()) {
					log.debug("Problem connecting to EMAS database. Aborting operation.");
					return -1; // to indicate error in number of items modified
				}
			}
		} catch (Exception e) {
			ErrorHandling.MiscError("modify schedule failed. corresponding plan not found", e);
			return 0;
		}
		int count = 0;
		try {
			count = item.updateDB();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			_schedule_buffer.add(item);
			if (item.isEMASOnlyPlan()) {
				item.updateEMAS(user_profile);
			}
			item.log("SPP_M");
		} // if count > 0
		log.debug("PPHandling.modifySchedule() END");

		return count;
	} // end modifySchedule

	public static int activatePredefinedPlan(java.lang.String userid, itransport.PrdPlanHeaderStruct planHeader,
			java.lang.String execID, int fireAreaID) {
		log.debug("PPHandling.activatePredefinedPlan() Start, User ID=" + userid + "PP ID=" + planHeader.PP_ID
				+ ", Exec ID=" + execID + ", Fire Area ID=" + fireAreaID);

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int ret;
		if (GlobalVars.isPlatformMode()) {
			ret = activatePredefinedPlan_Platform(user_profile, planHeader, execID, fireAreaID);
		} else {
			ret = activatePredefinedPlan_Fallback(user_profile, planHeader, execID, fireAreaID);
		}

		log.debug("PPHandling.activatePredefinedPlan() End, User ID=" + userid + "PP ID=" + planHeader.PP_ID
				+ ", Exec ID=" + execID + ", Fire Area ID=" + fireAreaID);
		return ret;
	}

	private static int activatePredefinedPlan_Platform(UserProfile user_profile,
			itransport.PrdPlanHeaderStruct planHeader, java.lang.String execID, // int
			// PP_ID,java.lang.String
			// scn_name,
			int fireAreaID) {
		log.debug("PPHandling.activatePredefinedPlan_Platform(), Exec ID=" + execID + ", Fire Area ID=" + fireAreaID);

		PrdPlanStruct plan = null;
		// get the predefined plan from db first
		try {
			plan = DB_Predefined_Plan.getPrdPlan(planHeader.PP_ID);

			// if this is a fire plan, begin fire process
			if (plan.PP_HEADER.FIRE_MODE == PP_Item.FIRE_MODE_YES && fireAreaID != -1) {
				FireProcess_Buffer.activate(plan.PP_HEADER.PP_ID, plan.PP_HEADER.PP, execID, fireAreaID);
			}

			// in platform mode, we translate the cmds in this plan one item by one
			// item
			// and send them to emas via remote control function, because there may be
			// delay
			// command in plan, so we launch a separate thread to execute it so the
			// consecutive
			// plan comes from IW won't be blocked
			PP_Item item = new PP_Item(user_profile, plan);
			// this is not a release plan
			item.setRelease(false);

			// put into executing buffer for ack persistance--Chen Gang, Nov. 24, 2004
			PP_Executing_Buffer.add(user_profile.getIwID(), execID, item);
			item.exec(execID);

			// logging
			DB_His_Log.logPPCmd(user_profile, plan, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			return GlobalVars.RETURN_SUCCESS;

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int activatePredefinedPlan_Fallback(UserProfile user_profile,
			itransport.PrdPlanHeaderStruct planHeader, java.lang.String execID, int fireAreaID) {
		// in fallback mode, we use launch scenario (only for EMAS, there is no such
		// things
		// as scenario in fallback mode for GLIDE) to execute the PP by calling EMAS
		// interface

		log.debug("PPHandling.activatePredefinedPlan_Fallback(), Exec ID=" + execID + ", Fire Area ID=" + fireAreaID);
		if (PP_Item.isEMASOnlyPlan(planHeader)) {
			log.debug("PPHandling.activatePredefinedPlan_Fallback EMAS(), Exec ID=" + execID + ", Fire Area ID="
					+ fireAreaID);
			// if this is a fire plan, begin fire process
			if (planHeader.FIRE_MODE == PP_Item.FIRE_MODE_YES && fireAreaID != -1) {
				FireProcess_Buffer.activate(planHeader.EXTERNAL_ID, planHeader.PP, execID, fireAreaID);
			}

			int ret = CorbaClientEMAS.OE_Launch_Scenario(planHeader.EXTERNAL_ID, planHeader.PP);
			// logging
			PrdPlanStruct plan = new PrdPlanStruct();
			plan.PP_HEADER = planHeader;
			plan.PP_CMD_LIST = new PPCmdStruct[0];
			DB_His_Log.logPPCmd(user_profile, plan, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			return ret;
		} else if (PP_Item.isSTOnlyPlan(planHeader)) {
			log.debug("PPHandling.activatePredefinedPlan_Fallback() ST, Exec ID=" + execID + ", Fire Area ID="
					+ fireAreaID);
			PrdPlanStruct plan = null;
			plan = _FB_PrdPlan_buffer.get(planHeader.PP_ID);

			// if this is a fire plan, begin fire process
			if (plan.PP_HEADER.FIRE_MODE == PP_Item.FIRE_MODE_YES && fireAreaID != -1) {
				FireProcess_Buffer.activate(plan.PP_HEADER.PP_ID, plan.PP_HEADER.PP, execID, fireAreaID);
			}
			PP_Item item = new PP_Item(user_profile, plan);
			// this is not a release plan
			item.setRelease(false);
			// put into executing buffer for ack persistance--Chen Gang, Nov. 24, 2004
			PP_Executing_Buffer.add(user_profile.getIwID(), execID, item);
			item.exec(execID);
			// logging
			DB_His_Log.logPPCmd(user_profile, plan, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			return GlobalVars.RETURN_SUCCESS;

		} else if (PP_Item.isEAOnlyPlan(planHeader)) {
			log.debug("PPHandling.activatePredefinedPlan_Fallback() EA, Exec ID=" + execID + ", Fire Area ID="
					+ fireAreaID);
			PrdPlanStruct plan = null;
			plan = _FB_PrdPlan_buffer.get(planHeader.PP_ID);

			// if this is a fire plan, begin fire process
			if (plan.PP_HEADER.FIRE_MODE == PP_Item.FIRE_MODE_YES && fireAreaID != -1) {
				FireProcess_Buffer.activate(plan.PP_HEADER.PP_ID, plan.PP_HEADER.PP, execID, fireAreaID);
			}
			PP_Item item = new PP_Item(user_profile, plan);
			// this is not a release plan
			item.setRelease(false);
			// put into executing buffer for ack persistance--Chen Gang, Nov. 24, 2004
			PP_Executing_Buffer.add(user_profile.getIwID(), execID, item);
			item.exec(execID);
			// logging
			DB_His_Log.logPPCmd(user_profile, plan, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			return GlobalVars.RETURN_SUCCESS;

		} else { // error, only EMAS PP allowed in fallback mode
			Exception e = new Exception(
					"Only EMAS/ST/EA Predefined Plan Allowed in Fallback Mode, plan header=" + planHeader.toString());
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int releasePredefinedPlan(java.lang.String userid, itransport.PrdPlanHeaderStruct planHeader,
			java.lang.String execID) {
		log.debug("PPHandling.releasePredefinedPlan() Start, User ID=" + userid + ", PP ID=" + planHeader.PP_ID
				+ ", Exec ID=" + execID);

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		int ret;
		if (GlobalVars.isPlatformMode()) {
			ret = releasePredefinedPlan_Platform(user_profile, planHeader, execID);
		} else {
			ret = releasePredefinedPlan_Fallback(user_profile, planHeader, execID);
		}

		log.debug("PPHandling.releasePredefinedPlan() End, User ID=" + userid + ", PP ID=" + planHeader.PP_ID
				+ ", Exec ID=" + execID);
		return ret;
	}

	public static int releasePredefinedPlan_Fallback(UserProfile user_profile,
			itransport.PrdPlanHeaderStruct planHeader, java.lang.String execID) {
		log.debug("PPHandling.releasePredefinedPlan_Fallback()");
		PrdPlanStruct plan = _FB_PrdPlan_buffer.get(planHeader.PP_ID);
		if (plan == null) {
			Exception e = new Exception("No Predefined Plan Found in Buffer for PP ID=" + planHeader.PP_ID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (PP_Item.isEMASOnlyPlan(planHeader)) {
			PP_Item item = new PP_Item(user_profile, plan);
			item.setRelease(true);
			item.exec(execID);
			return GlobalVars.RETURN_SUCCESS;
		} else if (PP_Item.isSTOnlyPlan(planHeader)) {
			PP_Item item = new PP_Item(user_profile, plan);
			item.setRelease(true);
			item.exec(execID);
			return GlobalVars.RETURN_SUCCESS;
		} else { // error, only EMAS PP allowed in fallback mode
			Exception e = new Exception(
					"Only EMAS and ST Predefined Plan Allowed in Fallback Mode, plan header=" + planHeader.toString());
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int releasePredefinedPlan_Platform(UserProfile user_profile,
			itransport.PrdPlanHeaderStruct planHeader, java.lang.String execID) {
		// new added Sep. 13, 2003

		PrdPlanStruct plan = null;
		// get the predefined plan from db first
		try {
			plan = DB_Predefined_Plan.getPrdPlan(planHeader.PP_ID);
			// in platform mode, we translate the cmds in this plan one item by one
			// item
			// and send them to emas via remote control function, because there may be
			// delay
			// command in plan, so we launch a seperate thread to execute it so the
			// consecutive
			// plan comes from IW won't be blocked
			PP_Item item = new PP_Item(user_profile, plan);
			// indicate that this is a release plan
			item.setRelease(true);

			// put into executing buffer for ack persistance--Chen Gang, Nov. 24, 2004
			PP_Executing_Buffer.add(user_profile.getIwID(), execID, item);
			item.exec(execID);

			// logging
			DB_His_Log.logPPCmd(user_profile, plan, PP_Item.LOG_PREDEFINED_PLAN_RELEASE);
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int createResponse(UserProfile user_profile, ResponsePrdPlanStruct rsp_pp) {
		log.debug("PPHandling.createResponse() START, User ID=" + user_profile.getUserID());
		PP_Response_Item item = new PP_Response_Item(user_profile, rsp_pp);
		int newID = 0;
		try {
			newID = item.saveToDB();
			// update PP response buffer--added by chen gang
			PP_Response_Buffer.put(rsp_pp);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (newID > 0) {
			item.log("RPP_A");
		} // if count > 0
		log.debug("PredefinedPlanHandling.createResponse() END, User ID=" + user_profile.getUserID());

		return newID;
	} // end createResponse

	public static int modifyResponse(UserProfile user_profile, ResponsePrdPlanStruct rsp_pp) {
		log.debug("PPHandling.modifyResponse() START, User ID=" + user_profile.getUserID() + ", Response ID="
				+ rsp_pp.RES_ID);
		PP_Response_Item item = new PP_Response_Item(user_profile, rsp_pp);
		int count = 0;
		try {
			count = item.updateDB();
			// update PP response buffer--added by chen gang
			PP_Response_Buffer.put(rsp_pp);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			item.log("RPP_M");
		} // if count > 0
		log.debug("PPHandling.modifyResponse() END, User ID=" + user_profile.getUserID() + ", Response ID="
				+ rsp_pp.RES_ID);

		return count;
	} // end modifyResponse

	public static int deleteResponse(UserProfile user_profile, int responseID) {
		log.debug("PPHandling.deleteResponse() START, User ID=" + user_profile.getUserID() + ", Response ID="
				+ responseID);
		int count = 0;
		try {
			ResponsePrdPlanStruct data = DB_Predefined_Plan.getResponsePlan(responseID);
			PP_Response_Item item = new PP_Response_Item(user_profile, data);
			count = item.deleteFromDB();
			// update PP response buffer--added by chen gang
			PP_Response_Buffer.delete(data);
			if (count > 0) {
				item.log("RPP_D");
			} // if count > 0
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug(
				"PPHandling.deleteResponse() END, User ID=" + user_profile.getUserID() + ", Response ID=" + responseID);
		return count;
	} // end deleteResponse

	public static ResponsePrdPlanStruct[] getResponse(int PPID) {
		log.debug("PPHandling.getResponse() START");
		ResponsePrdPlanStruct[] returnStruct = null;
		try {
			returnStruct = DB_Predefined_Plan.getResponsePlanList(PPID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PPHandling.getResponse() END");

		return returnStruct;
	} // end getResponse

	public static int handleSTAck(String cmd_id, int ack_code) {
		log.debug("Handle ST Ack : " + cmd_id);
		PP_CMD_Info info = _pp_cmd_buffer.get(cmd_id);
		if (info != null) {
			info.setSTAck(ack_code);
			if (info.isAcknowleged()) {
				_pp_cmd_buffer.delete(cmd_id);
				info.replyAckToIW_ST();
			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.warn("handleSTAck, CMD ID Not Found, CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// added by yaoli on 30/12/2010 for PP handling of EA
	public static int handleEAAck(String cmd_id, int ack_code) {
		log.debug("Handle EA Ack : " + cmd_id);
		PP_CMD_Info info = _pp_cmd_buffer.get(cmd_id);
		if (info != null) {
			info.setEAAck(ack_code);
			if (info.isAcknowleged()) {
				_pp_cmd_buffer.delete(cmd_id);
				info.replyAckToIW_EA();
			}
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happen
			log.warn("handleEAAck, CMD ID Not Found, CMD ID=" + cmd_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// end of adding

	/*************************** ver 6.25 - GAL ******************************/
	/*-----------------to add a new Glide PP type, action list--------------*/
	public static String[] getActionList(String regID) {
		log.debug("PPHandling.getActionList() START, Region ID=" + regID);
		String[] list = new String[0];

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				list = DB_Predefined_Plan.getActionList(regID);
				log.debug("PPHandling.getActionList() END, len=" + list.length);
				return list;
			} catch (Exception e) {

				ErrorHandling.DBError(e);

			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			list = new String[0];
//			log.debug("PPHandling.getActionList() END");
//			return list;
//		}
		return list;

	} // end

	/*************************** ver 6.25 - GAL ******************************/
	/*-----------------to add a new Glide PP type, commnad list--------------*/
	public static String[] getCommandList(String actionID) {
		log.debug("PPHandling.getCommandList() START, actionID ID=" + actionID);
		String[] list = new String[0];
		String cmdList;

		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				cmdList = DB_Predefined_Plan.getCommandList(actionID);
				if (cmdList != null) {
					StringTokenizer str = new StringTokenizer(cmdList, "\n");
					int size = str.countTokens();
					int i = 0;
					list = new String[size];
					while (str.hasMoreTokens()) {
						list[i] = str.nextToken();
						i++;
					}
				}
				log.debug("PPHandling.getCommandList() END, len=" + list.length);
				return list;
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			list = new String[0];
//			log.debug("PPHandling.getCommandList() END");
//			return list;
//		}
		return list;

	} // end

//	public static void main(String[] args) {
//		Configs.loadProperties(args[0]);
//		PPHandling.initScheduled_Plan_Buffer();
//	}

}

/**
 * <p>
 * Title: FB_SchPrdPlan_Store
 * </p>
 * <p>
 * Description: Buffer used during fallback for storage of Scheduled Predefined
 * Plans
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */
class FB_SchPrdPlan_Store {
	private final Hashtable<Integer, SchedulePrdPlanStruct> ht;
	private boolean _filled = false;

	public boolean isFilled() {
		return _filled;
	}

	public void setFilled(boolean filled) {
		_filled = filled;
	}

	public FB_SchPrdPlan_Store() {
		ht = new Hashtable<Integer, SchedulePrdPlanStruct>();
	}

	/**
	 * Adds a Schedule plan into the buffer. Will replace the existing schedule plan
	 * if a similar Schedule PPID is there.
	 * 
	 * @param item The Schedule Plan to add
	 */
	synchronized public void add(SchedulePrdPlanStruct item) {
		// overwrite item if is already exists.
		Integer sKey = new Integer(item.SCHEDULE_ID);
		ht.put(sKey, item);
	}

	/**
	 * Searchs PPID of the buffer and returns all ScheduledPlans with that PPID Note
	 * that this search is not on the key (Schedule ID) but on PPID
	 * 
	 * @param ppID PPID to match
	 * @return An array of Schedule Plans
	 */
	synchronized public SchedulePrdPlanStruct[] get(int ppID) {
		Vector<SchedulePrdPlanStruct> vtr = new Vector<SchedulePrdPlanStruct>();

		Enumeration<SchedulePrdPlanStruct> enums = ht.elements();
		while (enums.hasMoreElements()) {
			SchedulePrdPlanStruct item = enums.nextElement();
			if (item.PP_ID == ppID) {
				vtr.add(item);
			}
		}
		return vtr.toArray(new SchedulePrdPlanStruct[0]);
	} // end get()

}

/**
 * 
 * <p>
 * Title: FB_PrdPlan_Store
 * </p>
 * <p>
 * Description: Buffer used during fallback for storage of Predefined Plans
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */
class FB_PrdPlan_Store {
	private final HashMap<Integer, PrdPlanStruct> _map;

	public FB_PrdPlan_Store() {
		_map = new HashMap<Integer, PrdPlanStruct>();
	}

	/**
	 * Adds a Predefined Plan to the buffer. Will replace the item in the buffer if
	 * a similar PPID exists.
	 * 
	 * @param item The Predefined Plan to be added
	 */
	synchronized public void add(PrdPlanStruct item) {
		// overwrite item if is already exists.
		Integer sKey = new Integer(item.PP_HEADER.PP_ID);
		_map.put(sKey, item);
	}

	/**
	 * Returns the Predefined plan based on PPID
	 * 
	 * @param key The PPID
	 * @return The Predefined plan
	 */
	synchronized public PrdPlanStruct get(int pp_id) {
		Integer sKey = new Integer(pp_id);
		return _map.get(sKey);
	}

}
