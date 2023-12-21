package itransport.oim.oie.intf.emas;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.ope.DB_EA_Equip_Tagging;
import itransport.oim.oie.db.ope.DB_EMAS_Equip_Tagging;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.equipment.EquipmentClassifier;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Implements the work flow of EMAS remote control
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

public class EMASEquipCtrlHandling {
	private static Logger log = Logger.getLogger(EMASEquipCtrlHandling.class);
	private static EMAS_RC_Buffer _buffer = EMAS_RC_Buffer.getInstance();

	public static boolean isEMASRemoteControl(String cmd_id) {
		return _buffer.exists(cmd_id);
	}

	public static int handleEquipCtrlTagging(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlTypeCode, short NewValue, String Comments) {
		// 8.7.4.1 OI engine receives a remote control from CCM
		EMAS_RC_Tagging_Item item = new EMAS_RC_Tagging_Item(user_profile, Command_Id, EquipmentId, ControlTypeCode,
				NewValue, Comments);
		log.debug("EAMSEquipCtrolHandling.handleEquipCtrlTagging\n" + item.toString());
		// set T3 status
		T3Handling.controlled(EquipmentId, ControlTypeCode);
		item.log();
		return handleEquipCtrlNew(item);
	}

	public static int handleEquipCtrlEATagging(UserProfile user_profile, String EquipmentId, short NewValue,
			String Comments) {
		// 8.7.4.1 OI engine receives a remote control from CCM
		EMAS_RC_Tagging_Item item = new EMAS_RC_Tagging_Item(user_profile, EquipmentId, NewValue, Comments);
		log.debug("EMASEquipCtrolHandling.handleEquipCtrlTagging\n" + item.toString());
		// set T3 status
		// T3Handling.controlled(EquipmentId, ControlTypeCode);
		item.logEA();
		int ret = handleEquipTaggingNewEA(item);
		if (ret == GlobalVars.RETURN_SUCCESS) {
			try {
				TaggingHandling.updateTagging(item.getEquipID(), String.valueOf(NewValue), Comments,
						user_profile.getUserID());

				if (EquipmentClassifier.isCVMSEquipment(EquipmentId))
					EA_Equip_Status_Buffer.updateCVMS_Tagging(EquipmentId);
				else if (EquipmentClassifier.isRVMSEquipment(EquipmentId))
					EA_Equip_Status_Buffer.updateRVMS_Tagging(EquipmentId);

				DB_EA_Equip_Tagging.save(user_profile.getUserID(), EquipmentId, String.valueOf(NewValue), Comments);
				return GlobalVars.RETURN_SUCCESS;
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}

		return ret;

	}

	public static int handleEquipCtrlNew(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlTypeCode, String NewValue) {
		// 8.7.4.1 OI engine receives a remote control from CCM
		EMAS_RC_Control_Item item = new EMAS_RC_Control_Item(user_profile, Command_Id, EquipmentId, ControlTypeCode,
				NewValue);
		log.debug("EAMSEquipCtrolHandling.handleEquipCtrolNew\n" + item.toString());
		// set T3 status
		T3Handling.controlled(EquipmentId, ControlTypeCode);
		item.log();
		return handleEquipCtrlNew(item);
	}

	public static int handleEquipCtrlNewST(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlTypeCode, String NewValue) {
		// OI engine receives a remote control from CCM for ST
		EMAS_RC_Control_Item item = new EMAS_RC_Control_Item(user_profile, Command_Id, EquipmentId, ControlTypeCode,
				NewValue);
		log.debug("EAMSEquipCtrolHandling.handleEquipCtrolNew\n" + item.toString());

		// T3Handling.controlled(EquipmentId, ControlTypeCode);
		item.logST();
		return handleEquipCtrlNewST(item);
	}

	public static int handleEquipCtrlNewEA(UserProfile user_profile, String command_id,
			itransport.EARemoteCtrlData remoteCtrlData) {
		// OI engine receives a remote control from CCM for EA
		EMAS_RC_Control_Item item = new EMAS_RC_Control_Item(user_profile, command_id, remoteCtrlData);
		log.debug("EMASEquipCtrolHandling.handleEquipCtrolNew\n" + item.toString());

		// T3Handling.controlled(EquipmentId, ControlTypeCode);
		item.logEA();
		return handleEquipCtrlNewEA(item);
	}

	public static int handleEquipCtrlNewEMAS(UserProfile user_profile, String command_id,
			itransport.RemoteControl remoteCtrlData) {
		// OI engine receives a remote control from CCM for EMAS
		EMAS_RC_Control_Item item = new EMAS_RC_Control_Item(user_profile, command_id, remoteCtrlData);
		log.debug("EMASEquipCtrolHandling.handleEquipCtrolNew\n" + item.toString());

		T3Handling.controlled(remoteCtrlData.equipID, remoteCtrlData.cmdCode);
		item.log();
		return handleEquipCtrlNewEMAS(item);
	}

	public static int handleDefaultEquipCtrlNew(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlTypeCode) {
		// OI engine receives a default equipment command message from CCM
		EMAS_RC_DefRCCtrl_Item item = new EMAS_RC_DefRCCtrl_Item(user_profile, Command_Id, EquipmentId,
				ControlTypeCode);
		log.debug("EAMSEquipCtrolHandling.handleDefaultEquipCtrlNew\n" + item.toString());
		// set T3 status
		T3Handling.controlled(EquipmentId, ControlTypeCode);
		item.log();
		return handleEquipCtrlNew(item);
	}

	public static int handleCLAIDCtrlNew(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlValue) {
		// OI engine receives a CLAID control from CCM
		EMAS_RC_CLAIDControl_Item item = new EMAS_RC_CLAIDControl_Item(user_profile, Command_Id, EquipmentId,
				ControlValue);
		log.debug("EAMSEquipCtrolHandling.handleCLAIDCtrlNew\n" + item.toString());
		item.log();
		return handleEquipCtrlNew(item);
	}

	private static int handleEquipCtrlNew(EMAS_RC_Base item) {
		// oi engine received a new remote control command from iw
		_buffer.add(item);
		item.sendToEMAS();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleEquipCtrlNewST(EMAS_RC_Base item) {
		// oi engine received a new remote control command from iw
		_buffer.add(item);
		return ((EMAS_RC_Control_Item) item).sendToST();
	}

	private static int handleEquipCtrlNewEA(EMAS_RC_Base item) {
		// oi engine received a new remote control command from iw

		String _id = item.getID();
		_buffer.add(item);
		// if( !((EMAS_RC_Control_Item)item).isEASetDimLevel())
		// _buffer.add(item);
		log.debug("EMASEquipCtrlHandling.handleEquipCtrlNewEA,getItem=" + _buffer.getItem(_id).toString());
		return ((EMAS_RC_Control_Item) item).sendToEA();

	}

	private static int handleEquipTaggingNewEA(EMAS_RC_Base item) {
		return ((EMAS_RC_Tagging_Item) item).sendToEA();
	}

	private static int handleEquipCtrlNewEMAS(EMAS_RC_Base item) {
		// oi engine received a new remote control command from iw

		String _id = item.getID();
		_buffer.add(item);
		// if( !((EMAS_RC_Control_Item)item).isEASetDimLevel())
		// _buffer.add(item);
		log.debug("EMASEquipCtrlHandling.handleEquipCtrlNewEMAS,getItem=" + _buffer.getItem(_id).toString());
		return ((EMAS_RC_Control_Item) item).sendToEMASFG();

	}

	public static int handleCCSAck(String ID, int ackCode) {
		log.debug("EMASEquipCtrlHandling.handleCCSAck,ID=" + ID + ",ackCode=" + ackCode);
		// receives an ACK from EMAS CCS, this should be an EMAS Control, EMAS
		// Default Control
		// or tagging
		EMAS_RC_Base item = _buffer.getItem(ID);
		if (item != null) {
			log.debug("EAMSEquipCtrolHandling.handleCCSAck,item value:\n" + item.toString());
			if (item._controlType == EMAS_RC_Base.TYPE_Default_Remote_Control) {
				return handleCCSAck((EMAS_RC_DefRCCtrl_Item) item, ackCode);
			} else if (item._controlType == EMAS_RC_Base.TYPE_Remote_Control) {
				return handleCCSAck((EMAS_RC_Control_Item) item, ackCode);
			} else if (item._controlType == EMAS_RC_Base.TYPE_TAGGING_Control) {
				return handleCCSAck((EMAS_RC_Tagging_Item) item, ackCode);
			}
		}
		Exception e = new Exception(
				"EMASEquipCtrlHandling.handleCCSAck(), id not found in buffer. id=" + ID + ",ackCode=" + ackCode);
		ErrorHandling.MiscError(e);
		return GlobalVars.RETURN_FAILED;
	}

	private static int handleCCSAck(EMAS_RC_DefRCCtrl_Item item, int ackCode) {
		item.setCCSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_buffer.delete(item.getID());
			item.informCCM();
			// item.log();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleCCSAck(EMAS_RC_Control_Item item, int ackCode) {
		item.setCCSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_buffer.delete(item.getID());
			item.informCCM();
			// item.log();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleCCSAck(EMAS_RC_Tagging_Item item, int ackCode) {
		item.setCCSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_buffer.delete(item.getID());
			item.informCCM();
			TaggingHandling.taggingAcked(item);
			// item.log();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int handleFELSAck(String ID, int ackCode) {
		log.debug("EMASEquipCtrlHandling.handleFELSAck,ID=" + ID + ",ackCode=" + ackCode);
		// receives an ACK from EMAS FELS, this should be an EMAS Control
		// or EMAS Default Control
		EMAS_RC_Base item = _buffer.getItem(ID);
		if (item != null) {
			log.debug("EAMSEquipCtrolHandling.handleFELSAck,item value:\n" + item.toString());

			if (item._controlType == EMAS_RC_Base.TYPE_Default_Remote_Control) {
				return handleFELSAck((EMAS_RC_DefRCCtrl_Item) item, ackCode);
			} else if (item._controlType == EMAS_RC_Base.TYPE_Remote_Control) {
				return handleFELSAck((EMAS_RC_Control_Item) item, ackCode);
			} else if (item._controlType == EMAS_RC_Base.TYPE_TAGGING_Control) {
				return handleFELSSAck((EMAS_RC_Tagging_Item) item, ackCode);
			}
		}
		// this shouldn't happen
		Exception e = new Exception(
				"EMASEquipCtrlHandling.handleFELSAck(), id not found in buffer. id=" + ID + ",ackCode=" + ackCode);
		ErrorHandling.MiscError(e);
		return GlobalVars.RETURN_FAILED;
	}

	public static int handleSTAck(String ID, int ackCode) {
		log.debug("EMASEquipCtrlHandling.handleSTAck,ID=" + ID + ",ackCode=" + ackCode);
		// receives an ACK from ST, this should be an ST Control
		// or ST Default Control
		EMAS_RC_Base item = _buffer.getItem(ID);
		if (item != null) {
			log.debug("EAMSEquipCtrolHandling.handleSTAck,item value:\n" + item.toString());
			// if (item._controlType ==
			// EMAS_RC_Base.TYPE_Default_Remote_Control) {
			// return handleSTAck((EMAS_RC_DefRCCtrl_Item) item, ackCode);
			// }
			// else
			if (item._controlType == EMAS_RC_Base.TYPE_Remote_Control) {
				return handleSTAck((EMAS_RC_Control_Item) item, ackCode);
			}
			// else if (item._controlType == EMAS_RC_Base.TYPE_TAGGING_Control)
			// {
			// return handleSTSAck((EMAS_RC_Tagging_Item) item, ackCode);
			// }
		}
		// this shouldn't happen
		Exception e = new Exception(
				"EMASEquipCtrlHandling.handleSTAck(), id not found in buffer. id=" + ID + ",ackCode=" + ackCode);
		ErrorHandling.MiscError(e);
		return GlobalVars.RETURN_FAILED;
	}

	public static int handleEAAck(String execID, String cmdID, int ackCode) {
		log.debug("EMASEquipCtrlHandling.handleEAAck,ID=" + execID + ", cmdID = " + cmdID + ",ackCode=" + ackCode);
		// receives an ACK from EA
		String _id = execID;
		EMAS_RC_Base item = _buffer.getItem(_id);
		if (item != null) {
			log.debug("EAMSEquipCtrolHandling.handleEAAck,item value:\n" + item.toString());
			if (item._controlType == EMAS_RC_Base.TYPE_Remote_Control) {
				log.debug("EAMSEquipCtrolHandling.handleEAAck. Remote Control Case");
				return handleEAAck((EMAS_RC_Control_Item) item, ackCode);
			}

		}
		// this shouldn't happen
		Exception e = new Exception(
				"EMASEquipCtrlHandling.handleEAAck(), id not found in buffer. id=" + _id + ",ackCode=" + ackCode);
		ErrorHandling.MiscError(e);
		return GlobalVars.RETURN_FAILED;
	}

	private static int handleFELSAck(EMAS_RC_DefRCCtrl_Item item, int ackCode) {
		item.setFELSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_buffer.delete(item.getID());
			item.informCCM();
			// item.log();

		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleFELSAck(EMAS_RC_Control_Item item, int ackCode) {
		item.setFELSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_buffer.delete(item.getID());
			item.informCCM();
			// item.log();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleSTAck(EMAS_RC_Control_Item item, int ackCode) {
		item.setSTAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatusST();
			_buffer.delete(item.getID());
			item.informCCM_ST();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleEAAck(EMAS_RC_Control_Item item, long ackCode) {
		log.debug("EMASEquipCtrlHandling.handleEAAck 1");
		item.setEAAckCode(ackCode);
		if (item.isEAAcknowledged()) {

			item.saveAckStatusEA();
			_buffer.delete(item.getID());
			item.informCCM_EA();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleFELSSAck(EMAS_RC_Tagging_Item item, int ackCode) {
		item.setFELSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_buffer.delete(item.getID());
			item.informCCM();
			TaggingHandling.taggingAcked(item);
			// item.log();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int handleCLAIDAck(String ID, int ackCode) {
		EMAS_RC_Base item = _buffer.getItem(ID);
		if (item != null) {
			log.debug("EAMSEquipCtrolHandling.handleCLAIDAck,item value:\n" + item.toString());
			if (item._controlType == EMAS_RC_Base.TYPE_CLAID_Control) {
				return handleCLAIDAck((EMAS_RC_CLAIDControl_Item) item, ackCode);
			}
		}
		// id not found in buffer or this cmd is not a claid control
		Exception e = new Exception("Command ID not found in buffer, or this command is not a CLAID control. id=" + ID
				+ ",ackCode=" + ackCode);
		ErrorHandling.MiscError(e);
		return GlobalVars.RETURN_FAILED;
	}

	private static int handleCLAIDAck(EMAS_RC_CLAIDControl_Item item, int ackCode) {
		item.setAckCode(ackCode);
		item.saveAckStatus();
		_buffer.delete(item.getID());
		item.informCCM();
		// item.log();
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int handleEquipCtrlTagging_ST(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlTypeCode, short NewValue, String Comments) {

		// EMAS_RC_Tagging_Item item = new EMAS_RC_Tagging_Item(user_profile,
		// Command_Id, EquipmentId, ControlTypeCode, NewValue, Comments);
		// log.debug("EAMSEquipCtrolHandling.handleEquipCtrlTagging\n" +
		// item.toString());

		// T3Handling.controlled(EquipmentId, ControlTypeCode);
		// item.log();

		String mode;
		if (NewValue == 1)
			mode = "ON";
		else
			mode = "OFF";

		int ret = CorbaClientST.OS_Tagging(EquipmentId, mode);

		if (ret == GlobalVars.RETURN_SUCCESS) {
			try {
				TaggingHandling.updateTagging(EquipmentId, String.valueOf(NewValue), Comments,
						user_profile.getUserID());
				DB_EMAS_Equip_Tagging.save(user_profile.getUserID(), EquipmentId, String.valueOf(NewValue), Comments);
				return GlobalVars.RETURN_SUCCESS;
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}

		}
		return GlobalVars.RETURN_FAILED;
	}

}
