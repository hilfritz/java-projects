package itransport.oim.oie.intf.glide;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import itransport.GreenWindowReqStruct;
import itransport.PPCmdStruct;
import itransport.structIPCmd;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Translate IP command or PP command into corresponding GLIDE
 * function call if the command is for GLIDE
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
 */

public class GlideRemoteControl {
	private static Logger log = Logger.getLogger(GlideRemoteControl.class);
	public static final int CMD_SetCycleTime = 0;
	public static final int CMD_ClearCycleTimeLock = 1;
	public static final int CMD_SetSplitPlan = 2;
	public static final int CMD_ClearSplitPlanLock = 3;
	public static final int CMD_SetLinkPlan = 4;
	public static final int CMD_ClearLinkPlanLock = 5;
	public static final int CMD_SetMD = 6;
	public static final int CMD_ClearMDLock = 7;
	public static final int CMD_SetActivePhaseSplit = 8;
	public static final int CMD_ClearActivePhaseSplitLock = 9;
	public static final int CMD_SetOffsetPlan = 10;
	public static final int CMD_ClearOffsetPlanLock = 11;

	public static final int CMD_SetImplementActionList = 12;
	public static final int CMD_GreenWindow = 13;

	private static Map<String, Integer> _glide_types = new HashMap<String, Integer>();

	static {
		// init control type hashtable for GLIDE. match between cmd type from IP
		// (as string)
		// and cmd type defined in this class (as int) for faster function call.
		_glide_types.put(GlideLockListHandling.CMD_SetCycleTime, new Integer(CMD_SetCycleTime));
		_glide_types.put(GlideLockListHandling.CMD_ClearCycleTimeLock, new Integer(CMD_ClearCycleTimeLock));
		_glide_types.put(GlideLockListHandling.CMD_SetSplitPlan, new Integer(CMD_SetSplitPlan));
		_glide_types.put(GlideLockListHandling.CMD_ClearSplitPlanLock, new Integer(CMD_ClearSplitPlanLock));

		_glide_types.put(GlideLockListHandling.CMD_SetLinkPlan, new Integer(CMD_SetLinkPlan));
		_glide_types.put(GlideLockListHandling.CMD_ClearLinkPlanLock, new Integer(CMD_ClearLinkPlanLock));
		_glide_types.put(GlideLockListHandling.CMD_SetMD, new Integer(CMD_SetMD));

		_glide_types.put(GlideLockListHandling.CMD_ClearMDLock, new Integer(CMD_ClearMDLock));
		_glide_types.put(GlideLockListHandling.CMD_SetActivePhaseSplit, new Integer(CMD_SetActivePhaseSplit));
		_glide_types.put(GlideLockListHandling.CMD_ClearActivePhaseSplitLock,
				new Integer(CMD_ClearActivePhaseSplitLock));
		_glide_types.put(GlideLockListHandling.CMD_SetOffsetPlan, new Integer(CMD_SetOffsetPlan));
		_glide_types.put(GlideLockListHandling.CMD_ClearOffsetPlanLock, new Integer(CMD_ClearOffsetPlanLock));

		_glide_types.put(GlideLockListHandling.CMD_SetImplementActionList, new Integer(CMD_SetImplementActionList));
		_glide_types.put(GlideLockListHandling.CMD_GreenWindow, new Integer(CMD_GreenWindow));

	}

	public static int getGLIDECmdType(String ctrl_type) throws Exception {
		// change a cmd type from IP to int
		Integer type = _glide_types.get(ctrl_type);
		if (type != null) {
			return type.intValue();
		}
		Exception e = new Exception("Invalid control type:" + ctrl_type);
		throw e;
	}

	private static String[] toArray(String parameter_list) {
		// change a parameter list to string[]
		StringTokenizer st = new StringTokenizer(parameter_list, ",");
		String[] params = new String[st.countTokens()];
		int i = 0;
		while (st.hasMoreTokens()) {
			params[i++] = st.nextToken();
		}
		return params;
	}

	private static char parseChar(String param) throws Exception {
		if (param.length() > 1) {
			Exception e = new Exception(param + " is too long to be changed to one char");
			throw e;
		}
		return param.charAt(0);
	}

	private static short parseShort(String param) {
		try {
			return Short.parseShort(param);
		} catch (java.lang.NumberFormatException e) {
			throw e;
		}
	}

	private static GreenWindowReqStruct parseGreenWindowRequestStruct(String param) throws Exception {
		log.debug("GlideRemoteControl.parseGreenWindowRequestStruct(),param=" + param);
		// each field of the struct seperated by ','
		StringTokenizer tokens = new StringTokenizer(param, ",");
		int count_struct = tokens.countTokens();
		if (count_struct != 4) {
			Exception e = new Exception("Wrong Format for GreenWindowReqStruct, parameter=" + param);
			throw e;
		} else {
			GreenWindowReqStruct ret = new GreenWindowReqStruct();
			ret.siteId = Short.parseShort(tokens.nextToken());
			ret.startTime = Short.parseShort(tokens.nextToken());
			ret.duration = Short.parseShort(tokens.nextToken());
			ret.phaseMask = Short.parseShort(tokens.nextToken());
			return ret;
		}
	}

	private static GreenWindowReqStruct[] parseGreenWindowRequestArray(String param) throws Exception {
		// each struct seperated by '|'
		StringTokenizer tokens = new StringTokenizer(param, "|");
		int count_struct = tokens.countTokens();
		GreenWindowReqStruct[] ret = new GreenWindowReqStruct[count_struct];
		int i = 0;
		while (tokens.hasMoreTokens()) {
			ret[i++] = parseGreenWindowRequestStruct(tokens.nextToken());
		}
		return ret;
	}

	// translate and excute a PP cmd
	public static int sendToGLIDE(PPCmdStruct cmd) {
		try {
			// for faster translation, match eqt_ctrl_type (string) to int
			int cmd_type = GlideRemoteControl.getGLIDECmdType(cmd.CTRL_TYPE);

			int site_id = Integer.parseInt(cmd.EQT_SITE_ID);
			return callGlideFunction(cmd_type, site_id, cmd.CMD_PARA);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// translate and execute an IP cmd
	public static int sendToGLIDE(structIPCmd cmd) {
		try {
			// for faster translation, match eqt_ctrl_type (string) to int
			int cmd_type = GlideRemoteControl.getGLIDECmdType(cmd.eqt_ctrl_type);
			int site_id = Integer.parseInt(cmd.eqt_site_id); // first get site
																// id as int
			return callGlideFunction(cmd_type, site_id, cmd.cmd_parameter_list);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int callGlideFunction(int cmd_type, int site_id, String param_list) {
		// change parameter list into array of String
		String[] params = toArray(param_list);

		try {
			switch (cmd_type) {
			case CMD_SetCycleTime: { // 0;
				short cycleTime = parseShort(params[0]);
				short lockTime = parseShort(params[1]);
				return CorbaClientGLIDE.OG_setCycleTimeLock(site_id, cycleTime, lockTime);
			}

			case CMD_ClearCycleTimeLock: { // 1;
				return CorbaClientGLIDE.OG_clearCycleTimeLock(site_id);
			}

			case CMD_SetSplitPlan: { // 2;
				short splitPlan = parseShort(params[0]);
				short lockTime = parseShort(params[1]);
				return CorbaClientGLIDE.OG_setSplitPlanLock(site_id, splitPlan, lockTime);
			}

			case CMD_ClearSplitPlanLock: { // 3;
				return CorbaClientGLIDE.OG_clearSplitPlanLock(site_id);
			}

			case CMD_SetLinkPlan: { // 4;
				short linkPlan = parseShort(params[0]);
				short offset = parseShort(params[1]);
				short lockTime = parseShort(params[2]);
				return CorbaClientGLIDE.OG_setLinkPlanLock(site_id, linkPlan, offset, lockTime);
			}

			case CMD_ClearLinkPlanLock: { // 5;
				return CorbaClientGLIDE.OG_clearLinkPlanLock(site_id);
			}

			case CMD_SetMD: { // 6;
				short select = parseShort(params[0]);
				short lockTime = parseShort(params[1]);
				return CorbaClientGLIDE.OG_setMarriageDivorceLock(site_id, select, lockTime);
			}

			case CMD_ClearMDLock: { // 7;
				return CorbaClientGLIDE.OG_clearMarriageDivorceLock(site_id);
			}

			case CMD_SetActivePhaseSplit: { // 8;
				char phaseId = parseChar(params[0]);
				short splitChange = parseShort(params[1]);
				short changeType = parseShort(params[2]);
				short lockTime = parseShort(params[3]);
				return CorbaClientGLIDE.OG_setActivePhaseSplitLock(site_id, phaseId, splitChange, changeType, lockTime);
			}

			case CMD_ClearActivePhaseSplitLock: { // 9;
				return CorbaClientGLIDE.OG_clearActivePhaseSplitLock(site_id);
			}

			case CMD_SetOffsetPlan: { // 10;
				short offsetPlan = parseShort(params[0]);
				short lockTime = parseShort(params[1]);
				return CorbaClientGLIDE.OG_setOffsetPlanLock(site_id, offsetPlan, lockTime);
			}

			case CMD_ClearOffsetPlanLock: { // 11;
				return CorbaClientGLIDE.OG_clearOffsetPlanLock(site_id);
			}

			case CMD_SetImplementActionList: { // 12;
				String regionName = params[0];
				short actionListNo = parseShort(params[1]);
				return CorbaClientGLIDE.OG_implementActionList(regionName, actionListNo);
			}

			case CMD_GreenWindow: { // 13;
				GreenWindowReqStruct[] requests = parseGreenWindowRequestArray(param_list);
				return CorbaClientGLIDE.OG_requestGreenWindow(requests);
			}
			default:
				Exception e = new Exception("Wrong GLIDE control type, eqt_ctrl_type=" + cmd_type);
				throw e;
			} // switch
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private GlideRemoteControl() {
	}

}
