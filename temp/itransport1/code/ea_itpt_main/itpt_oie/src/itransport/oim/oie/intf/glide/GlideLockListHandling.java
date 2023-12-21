package itransport.oim.oie.intf.glide;

import org.apache.log4j.Logger;

import itransport.LockChangeStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When IW calls OIE and use this class to lock/unlock GLIDE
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
 * 
 *          Yang xiaobo 01/06/2006
 * 
 * 
 */

public class GlideLockListHandling {
	private static Logger log = Logger.getLogger(GlideLockListHandling.class);
	// GLIDE lock list update, should save to table HIS_EQP_CMD_LOG
	public static final String CMD_SetCycleTime = "CL";
	public static final String CMD_ClearCycleTimeLock = "CCL";
	public static final String CMD_SetSplitPlan = "SP";
	public static final String CMD_ClearSplitPlanLock = "CSP";

	public static final String CMD_SetLinkPlan = "LP";
	public static final String CMD_ClearLinkPlanLock = "CLP";
	public static final String CMD_SetMD = "MD";
	public static final String CMD_ClearMDLock = "CMD";

	public static final String CMD_SetActivePhaseSplit = "APS";
	public static final String CMD_ClearActivePhaseSplitLock = "CAPS";
	public static final String CMD_SetOffsetPlan = "OP";
	public static final String CMD_ClearOffsetPlanLock = "COP";

	public static final String CMD_SetImplementActionList = "AL";
	public static final String CMD_GreenWindow = "GWR";

	private static Glide_LockList_Buffer _buffer = new Glide_LockList_Buffer();

	/*
	 * private static void informAllCCM(int site_id) { LockListStruct lls =
	 * _buffer.get(site_id); //lls must not be null, because we put any new lock
	 * list in buffer CorbaEventChannel.glideLockListUpdate(lls); }
	 */

	/**
	 * re-use this function to informa iw that which site lock chnged by someone
	 * 01/06/2006 yang xiaobo
	 * 
	 * @param site_id
	 */
	private static void informAllCCM(int site_id, String user_id, String iw_id, String cmd) {

		LockChangeStruct lock = new LockChangeStruct();

		lock.SITE_ID = site_id;
		lock.USER_ID = user_id;
		lock.IW_ID = iw_id;

		lock.ACTIVE_PHASE_SPLIT_LOCKED = 0;
		lock.CYCLE_TIME_LOCKED = 0;
		lock.LINK_PLAN_LOCKED = 0;
		lock.MD_LOCKED = 0;
		lock.OFFSET_PLAN_LOCKED = 0;
		lock.SPLIT_PLAN_LOCKED = 0;

		if (cmd.equalsIgnoreCase(CMD_SetCycleTime))
			lock.CYCLE_TIME_LOCKED = 2;
		if (cmd.equalsIgnoreCase(CMD_ClearCycleTimeLock))
			lock.CYCLE_TIME_LOCKED = 1;

		if (cmd.equalsIgnoreCase(CMD_SetSplitPlan))
			lock.SPLIT_PLAN_LOCKED = 2;
		if (cmd.equalsIgnoreCase(CMD_ClearSplitPlanLock))
			lock.SPLIT_PLAN_LOCKED = 1;

		if (cmd.equalsIgnoreCase(CMD_SetLinkPlan))
			lock.LINK_PLAN_LOCKED = 2;
		if (cmd.equalsIgnoreCase(CMD_ClearLinkPlanLock))
			lock.LINK_PLAN_LOCKED = 1;

		if (cmd.equalsIgnoreCase(CMD_SetMD))
			lock.MD_LOCKED = 2;
		if (cmd.equalsIgnoreCase(CMD_ClearMDLock))
			lock.MD_LOCKED = 1;

		if (cmd.equalsIgnoreCase(CMD_SetActivePhaseSplit))
			lock.ACTIVE_PHASE_SPLIT_LOCKED = 2;
		if (cmd.equalsIgnoreCase(CMD_ClearActivePhaseSplitLock))
			lock.ACTIVE_PHASE_SPLIT_LOCKED = 1;

		if (cmd.equalsIgnoreCase(CMD_SetOffsetPlan))
			lock.OFFSET_PLAN_LOCKED = 2;
		if (cmd.equalsIgnoreCase(CMD_ClearOffsetPlanLock))
			lock.OFFSET_PLAN_LOCKED = 1;

		CorbaEventChannel.glideLockListUpdate(lock);

	}

	public static short SetCycleTime(java.lang.String userid, int site_id, short cycleTime, short lockTime) {
		log.debug("GlideLockListHandling.SetCycleTime,site_id=" + site_id + ",cycleTime=" + cycleTime + ",lockTime="
				+ lockTime);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_setCycleTimeLock(site_id, cycleTime, lockTime);
		if (ret != GlobalVars.RETURN_FAILED) {
			// set satus in buffer
			_buffer.SetCycleTime(site_id);

			// notify all IW that lock has been changed
			informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_SetCycleTime);

			// log the cmd
			String cmd_para = "SetCycleTime,cycleTime=" + cycleTime + ",lockTime=" + lockTime;
			DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_SetCycleTime, cmd_para);
		}
		return ret;
	}

	public static short ClearCycleTimeLock(java.lang.String userid, int site_id) {
		log.debug("GlideLockListHandling.ClearCycleTime,site_id=" + site_id);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_clearCycleTimeLock(site_id);
		if (ret != GlobalVars.RETURN_FAILED) {
			// set satus in buffer
			_buffer.ClearCycleTimeLock(site_id);

			// notify all IW that lock list has been changed
			informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_ClearCycleTimeLock);

			// log the cmd
			String cmd_para = "ClearCycleTime";
			DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_ClearCycleTimeLock, cmd_para);
		}
		return ret;
	}

	public static short SetSplitPlan(java.lang.String userid, int site_id, short splitPlan, short lockTime) {
		log.debug("GlideLockListHandling.SetSplitPlan,site_id=" + site_id + ",splitPlan=" + splitPlan + ",lockTime="
				+ lockTime);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_setSplitPlanLock(site_id, splitPlan, lockTime);

		// set satus in buffer
		_buffer.SetSplitPlan(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_SetSplitPlan);

		// log the cmd
		String cmd_para = "SetSplitPlan,splitPlan=" + splitPlan + ",lockTime=" + lockTime;
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_SetSplitPlan, cmd_para);
		return ret;
	}

	public static short ClearSplitPlanLock(java.lang.String userid, int site_id) {
		log.debug("GlideLockListHandling.ClearSplitPlanLock,site_id=" + site_id);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_clearSplitPlanLock(site_id);

		// set satus in buffer
		_buffer.ClearSplitPlanLock(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_ClearSplitPlanLock);

		// log the cmd
		String cmd_para = "ClearSplitPlanLock";
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_ClearSplitPlanLock, cmd_para);
		return ret;
	}

	public static short SetLinkPlan(java.lang.String userid, int site_id, short linkPlan, short offset,
			short lockTime) {
		log.debug("GlideLockListHandling.SetLinkPlan,site_id=" + site_id + ",linkPlan=" + linkPlan + ",offset=" + offset
				+ ",lockTime=" + lockTime);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_setLinkPlanLock(site_id, linkPlan, offset, lockTime);

		// set satus in buffer
		_buffer.SetLinkPlan(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_SetLinkPlan);

		// log the cmd
		String cmd_para = "SetLinkPlan,linkPlan=" + linkPlan + ",offset=" + offset + ",lockTime=" + lockTime;
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_SetLinkPlan, cmd_para);
		return ret;
	}

	public static short ClearLinkPlanLock(java.lang.String userid, int site_id) {
		log.debug("GlideLockListHandling.ClearLinkPlanLock,site_id=" + site_id);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_clearLinkPlanLock(site_id);

		// set satus in buffer
		_buffer.ClearLinkPlanLock(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_ClearLinkPlanLock);

		// log the cmd
		String cmd_para = "ClearLinkPlanLock";
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_ClearLinkPlanLock, cmd_para);
		return ret;
	}

	public static short SetMD(java.lang.String userid, int site_id, short select, short lockTime) {
		log.debug("GlideLockListHandling.SetMD,site_id=" + site_id + ",select=" + select + ",lockTime=" + lockTime);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_setMarriageDivorceLock(site_id, select, lockTime);

		// set satus in buffer
		_buffer.SetMD(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_SetMD);

		// log the cmd
		String cmd_para = "SetMD,select=" + select + ",lockTime=" + lockTime;
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_SetMD, cmd_para);
		return ret;
	}

	public static short ClearMDLock(java.lang.String userid, int site_id) {
		log.debug("GlideLockListHandling.ClearMDLock,site_id=" + site_id);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_clearMarriageDivorceLock(site_id);

		// set satus in buffer
		_buffer.ClearMDLock(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_ClearMDLock);

		// log the cmd
		String cmd_para = "ClearMDLock";
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_ClearMDLock, cmd_para);
		return ret;
	}

	public static short SetActivePhaseSplit(java.lang.String userid, int site_id, char phaseId, short splitChange,
			short changeType, short lockTime) {
		log.debug("GlideLockListHandling.SetActivePhaseSplit,site_id=" + site_id + ",phaseId=" + phaseId
				+ ",splitChange=" + splitChange + ",changeType=" + changeType + ",lockTime=" + lockTime);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_setActivePhaseSplitLock(site_id, phaseId, splitChange, changeType, lockTime);

		// set satus in buffer
		// _buffer.SetActivePhaseSplit(site_id);//--commented Jan. 24, 2005 Chen
		// Gang. (no more need by Shao Jun)

		// notify all IW that lock list has been changed
		// informAllCCM(site_id);//--commented Jan. 24, 2005 Chen Gang. (no more
		// need by Shao Jun)

		// log the cmd

		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_SetActivePhaseSplit);

		String cmd_para = "SetActivePhaseSplit,phaseId=" + phaseId + "splitChange=" + splitChange + ",changeType="
				+ changeType + ",lockTime=" + lockTime;
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_SetActivePhaseSplit, cmd_para);
		return ret;
	}

	public static short ClearActivePhaseSplitLock(java.lang.String userid, int site_id) {
		log.debug("GlideLockListHandling.ClearActivePhaseSplitLock,site_id=" + site_id);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_clearActivePhaseSplitLock(site_id);

		// set satus in buffer
		_buffer.ClearActivePhaseSplitLock(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_ClearActivePhaseSplitLock);

		// log the cmd
		String cmd_para = "ClearActivePhaseSplit";
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_ClearActivePhaseSplitLock, cmd_para);
		return ret;
	}

	public static short SetOffsetPlan(java.lang.String userid, int site_id, short offsetPlan, short lockTime) {
		log.debug("GlideLockListHandling.SetOffsetPlan,site_id=" + site_id + ",offsetPlan" + offsetPlan + ",lockTime="
				+ lockTime);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_setOffsetPlanLock(site_id, offsetPlan, lockTime);

		// set satus in buffer
		_buffer.SetOffsetPlan(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_SetOffsetPlan);

		// log the cmd
		String cmd_para = "SetOffsetPlan,offsetPlan=" + offsetPlan + ",lockTime=" + lockTime;
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_SetOffsetPlan, cmd_para);
		return ret;
	}

	public static short ClearOffsetPlanLock(java.lang.String userid, int site_id) {
		log.debug("GlideLockListHandling.ClearOffsetPlanLock,site_id=" + site_id);
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		short ret = CorbaClientGLIDE.OG_clearOffsetPlanLock(site_id);

		// set satus in buffer
		_buffer.ClearOffsetPlanLock(site_id);

		// notify all IW that lock list has been changed
		informAllCCM(site_id, user_profile.getUserID(), user_profile.getIwID(), CMD_ClearOffsetPlanLock);

		// log the cmd
		String cmd_para = "ClearOffsetPlan";
		DB_His_Log.logGLIDE_Eqp_Cmd(user_profile, site_id, CMD_ClearOffsetPlanLock, cmd_para);
		return ret;
	}

	public static int Put_LockList(java.lang.String iwID, itransport.LockListStruct[] lock_list) {
		log.debug("GlideLockListHandling.Put_LockList");

		// IW will give all its locklist to OI when it starts up. OI then update
		// its buffer
		// with this lock list to newest ones by comparing timestamp
		_buffer.Put_LockList(iwID, lock_list);

		// then OI send the updated list to all IW
		itransport.LockListStruct[] new_list = _buffer.getCurrentLockList();
		CorbaEventChannel.glideLockListUpdate(new_list);
		return GlobalVars.RETURN_SUCCESS;
	}

	private GlideLockListHandling() {
	}

}
