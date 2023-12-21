package itransport.oim.oie.intf.emas;

import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.DimLvl;
import itransport.DimLvlHelper;
import itransport.EAMsgPageData;
import itransport.EAMsgPageDataHelper;
import itransport.EAPageData;
import itransport.EARemoteCtrlData;
import itransport.EMAS_VMS_Page;
import itransport.PGSMsgPageData;
import itransport.PGSMsgPageDataHelper;
import itransport.PGSPageData;
import itransport.RemoteControl;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Ctrl_RT_Mapping;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransportEA.LineTextData;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Represents a control item for normal equipment Control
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

public class EMAS_RC_Control_Item extends EMAS_RC_Base {
	private static Logger log = Logger.getLogger(EMAS_RC_Control_Item.class);

	private String _equip_id;
	private String _control_type_code;
	private String _ctrl_value;
	private String systemId;

	private boolean _ccs_acked;
	private boolean _fels_acked;
	private boolean _ea_acked;

	private int _ccs_ackcode;
	private int _fels_ackcode;

	private int _st_ackcode;

	private long _ea_ackcode;

	private EARemoteCtrlData remoteCtrlData;
	private RemoteControl emasRemoteCtrlData;

	@Override
	public void saveAckStatus() {
		EMAS_AckStatus_Buffer.add(_equip_id, _control_type_code, _ctrl_value, _user_profile.getIwID(), getAckCode());
		saveAckMonitor();
	}

	public void saveAckStatusST() {
		EMAS_AckStatus_Buffer.add(_equip_id, _control_type_code, _ctrl_value, _user_profile.getIwID(), getAckCodeST());
	}

	public void saveAckStatusEA() {
		int i_ackCode = (int) getAckCodeEA();
		EMAS_AckStatus_Buffer.add(_equip_id, _control_type_code, _ctrl_value, _user_profile.getIwID(), i_ackCode);
	}

	public void setCCSAckCode(int ackcode) {
		_ccs_ackcode = ackcode;
		_ccs_acked = true;
	}

	public void setFELSAckCode(int ackcode) {
		_fels_ackcode = ackcode;
		_fels_acked = true;
	}

	public void setSTAckCode(int ackcode) {
		_ccs_acked = true;
		_fels_acked = true;
		_st_ackcode = ackcode;
	}

	public void setEAAckCode(long execStatus) {
		_ea_ackcode = execStatus;
		_ea_acked = true;
	}

	@Override
	public int getAckCode() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ccs_ackcode * 10 + _fels_ackcode;
		}
	}

	@Override
	public int getAckCodeST() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _st_ackcode;
		}
	}

	@Override
	public boolean isAcknowledged() {
		return _ccs_acked && _fels_acked;
	}

	@Override
	public boolean isEAAcknowledged() {
		return _ea_acked;
	}

	@Override
	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut) {
		// these parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if ((!_ccs_acked) && (term > ccsTimeOut)) {
			return true;
		}
		if ((!_fels_acked) && (term > felsTimeOut)) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean checkEATimeOut(int eaTimeOut) {
		// these parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;

		if ((!_ea_acked) && (term > eaTimeOut)) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public void log() {
		DB_His_Log.logEMAS_Eqp_Cmd(_user_profile, _equip_id, _control_type_code, _ctrl_value);
	}

	public void logST() {
		DB_His_Log.logST_Eqp_Cmd(_user_profile, _equip_id, _control_type_code, _ctrl_value);
	}

	public void logEA() {
		DB_His_Log.logEA_Eqp_Cmd(_user_profile, _equip_id, _control_type_code, _ctrl_value);
	}

	@Override
	public int sendToEMAS() {
		return CorbaClientEMAS.OE_Remote_Control(getID(), _equip_id, _control_type_code, _ctrl_value);
	}

	public int sendToST() {

		String[] equipIDList = new String[1];
		String[] cmdCodeList = new String[1];
		String[] ctrlValueList = new String[1];
		itransportITPMS.longSeqHolder retList = new itransportITPMS.longSeqHolder();

		equipIDList[0] = _equip_id;
		cmdCodeList[0] = _control_type_code;
		ctrlValueList[0] = _ctrl_value;
		int ret = CorbaClientST.OS_Remote_Control(getID(), equipIDList, cmdCodeList, ctrlValueList, retList);
		return ret;
	}

	public int sendToEMASFG() {
		return CorbaClientEMAS.OE_Full_Graphic_Remote_Control(getID(), emasRemoteCtrlData);
	}

	public int sendToEA() {

		// If Equipment status is Error (0), do not send to EA
		if (!EA_Equip_Status_Buffer.isOperational(remoteCtrlData.equipID)
				|| EA_Equip_Status_Buffer.isTagged(remoteCtrlData.equipID)) {
			log.error("Remote contorl not sent. Equipment not operational or tagged." + " EquipID="
					+ remoteCtrlData.equipID + ", isTagged=" + EA_Equip_Status_Buffer.isTagged(remoteCtrlData.equipID)
					+ ", isOperational=" + EA_Equip_Status_Buffer.isOperational(remoteCtrlData.equipID));
			return GlobalVars.RETURN_FAILED;
		}

		log.debug("RC_Control_Item.sendToEA START");
		itransportEA.RemoteCtrlData rcData = new itransportEA.RemoteCtrlData();
		rcData.equipType = remoteCtrlData.equipType;
		rcData.equipID = remoteCtrlData.equipID;
		rcData.cmdCode = remoteCtrlData.cmdCode;
		rcData.cmdvalue = GlobalVars.createCorbaAny();

		try {
			if (rcData.cmdCode.equals("SET_DIM_LVL")) {
				itransport.DimLvl data = itransport.DimLvlHelper.extract(remoteCtrlData.cmdvalue);
				log.debug("RC_Control_Item.sendToEA SET_DIM_LVL. Command = " + data.toString());

				itransportEA.DimLvl i_data = new itransportEA.DimLvl();
				i_data.dimLevel = data.dimLevel;
				i_data.dimMode = data.dimMode;

				itransportEA.DimLvlHelper.insert(rcData.cmdvalue, i_data);
				log.debug("RC_Control_Item.sendToEA SET_DIM_LVL 3");

			} else if (rcData.cmdCode.equals("DISP_TXT_MSG")) {

				if (remoteCtrlData.equipType.equals("CVMS") || remoteCtrlData.equipType.equals("RVMS")) {
					log.debug("RC_Control_Item.sendToEA ea: " + remoteCtrlData.equipType);
					itransport.EAMsgPageData data = itransport.EAMsgPageDataHelper.extract(remoteCtrlData.cmdvalue);
					log.debug("RC_Control_Item.sendToEA DISP_TXT_MSG. Command = " + data.toString());
					java.util.Vector<itransportEA.EAPageData> vtr_page = new Vector<itransportEA.EAPageData>();

					for (itransport.EAPageData page : data.eaPageDatSeq) {
						itransportEA.EAPageData i_page = new itransportEA.EAPageData();
						i_page.graphicContents = page.graphicContents;
						i_page.pageMode = page.pageMode;
						i_page.pictoID = page.pictoID;
						i_page.templateID = page.templateID;

						java.util.Vector<LineTextData> vtr = new Vector<LineTextData>();
						itransportEA.LineTextData[] lineStruct = null;

						for (itransport.LineTextData line : page.lineSeq) {
							itransportEA.LineTextData i_line = new itransportEA.LineTextData();

							log.debug("RC_Control_Item.sendToEA DISP_TXT_MSG." + i_line.toString());
							i_line.colorMsg = line.colorMsg;
							i_line.textMsg = line.textMsg;

							vtr.add(i_line);
						}

						for (int i = 0; i < i_page.pictoID.length; i++) {
							log.debug("RC_Control_Item.sendToEA DISP_TXT_MSG.pictoId,i=" + i_page.pictoID[i]);
						}

						lineStruct = vtr.toArray(new itransportEA.LineTextData[0]);
						i_page.lineSeq = lineStruct;

						vtr_page.add(i_page);
					}

					itransportEA.EAPageData[] eaPageStruct = null;
					eaPageStruct = vtr_page.toArray(new itransportEA.EAPageData[0]);

					itransportEA.EAMsgPageData i_data = new itransportEA.EAMsgPageData();

					i_data.displayMode = data.displayMode;
					i_data.toggleMode = data.toggleMode;
					i_data.eaPageDatSeq = eaPageStruct;

					itransportEA.EAMsgPageDataHelper.insert(rcData.cmdvalue, i_data);
					log.debug("RC_Control_Item.sendToEA ea: sendToEA - System ID=" + systemId);

				} else if (remoteCtrlData.equipType.equals("VMS1") || remoteCtrlData.equipType.equals("VMS2")) {
					itransport.PGSMsgPageData data = itransport.PGSMsgPageDataHelper.extract(remoteCtrlData.cmdvalue);
					log.debug("RC_Control_Item.sendToEA DISP_TXT_MSG. Command = " + data.toString());
					java.util.Vector<itransportEA.PGSPageData> vtr_page = new Vector<itransportEA.PGSPageData>();
					for (itransport.PGSPageData page : data.pgsPageSeq) {

						java.util.Vector<LineTextData> vtr = new Vector<LineTextData>();
						itransportEA.LineTextData[] lineStruct = null;

						for (itransport.LineTextData line : page.lineTextSeq) {
							itransportEA.LineTextData i_line = new itransportEA.LineTextData();

							log.debug("RC_Control_Item.sendToEA DISP_TXT_MSG." + i_line.toString());
							i_line.colorMsg = line.colorMsg;
							i_line.textMsg = line.textMsg;

							if (i_line.textMsg.length() == 0) {
								i_line.colorMsg = "";
							}
							if (i_line.colorMsg.equals("0")) {
								i_line.colorMsg = "3";
							}

							vtr.add(i_line);

						}

						lineStruct = vtr.toArray(new itransportEA.LineTextData[0]);

						itransportEA.PGSPageData i_page = new itransportEA.PGSPageData();
						i_page.lineSeq = lineStruct;
						vtr_page.add(i_page);

					}
					itransportEA.PGSPageData[] pgsPageStruct = null;
					pgsPageStruct = vtr_page.toArray(new itransportEA.PGSPageData[0]);

					itransportEA.PGSMsgPageData i_data = new itransportEA.PGSMsgPageData();

					i_data.displayMode = data.displayMode;
					i_data.endDateTime = data.endDateTime * 1000;
					i_data.messageMode = data.messageMode;
					i_data.schedule = data.schedule;
					i_data.scrollingTime = data.scrollingTime;
					i_data.startDateTime = data.startDateTime * 1000;
					i_data.toggleTime = data.toggleTime;
					i_data.pgsPageSeq = pgsPageStruct;
					itransportEA.PGSMsgPageDataHelper.insert(rcData.cmdvalue, i_data);
					log.debug("RC_Control_Item.sendToEA ea: sendToPGS - System ID=" + systemId);
				}
			}

		} catch (Exception e) {
			log.error(e);
		}

		// For PP, execution ID and command ID are different;
		return CorbaClientEA.OI_EA_RemoteControl(systemId, getID(), _cmd_id, rcData);
	}

	@Override
	public String toString() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("EMAS_RC_Control_Item\n");

		if (getID() != null) {
			buffer.append("_ID=" + getID());

		} else {
			buffer.append("_ID is null");
		}

		if (_user_profile != null) {
			buffer.append("UserProfile=");
			buffer.append(_user_profile.toString());
		} else {
			buffer.append("UserProfile=null");

		}
		buffer.append("\nequipment id=");
		buffer.append(_equip_id);
		buffer.append("\ncontrol type code=");
		buffer.append(_control_type_code);

		buffer.append("\ncmd id=");
		buffer.append(_cmd_id);
		buffer.append("\ncommand id (unique id)=");
		buffer.append(_ID);
		buffer.append("\nControl Value=");
		buffer.append(_ctrl_value);
		return buffer.toString();
	}

	public EMAS_RC_Control_Item(UserProfile user_profile, String Command_Id, String EquipmentId, String ControlTypeCode,
			String NewValue) {
		_user_profile = user_profile;
		_cmd_id = Command_Id;
		_equip_id = EquipmentId;
		_control_type_code = ControlTypeCode;
		_ctrl_value = NewValue;

		createID();
		_issuedTime = System.currentTimeMillis();
		_controlType = EMAS_RC_Base.TYPE_Remote_Control;
	}

	@Override
	protected void createID() {
		_ID = _user_profile.getIwID() + "_" + _cmd_id;
	}

	public EMAS_RC_Control_Item(UserProfile user_profile, String command_id, itransport.RemoteControl remoteCtrlData) {
		try {
			this.emasRemoteCtrlData = remoteCtrlData;
			_cmd_id = command_id;
			_user_profile = user_profile;
			_equip_id = remoteCtrlData.equipID;
			_control_type_code = remoteCtrlData.cmdCode;
			_issuedTime = System.currentTimeMillis();
			_controlType = EMAS_RC_Base.TYPE_Remote_Control;

			createID();

			StringBuffer value = new StringBuffer();

			for (int i = 0; i < remoteCtrlData.cmdvalue.pages.length; i++) {
				EMAS_VMS_Page page = remoteCtrlData.cmdvalue.pages[i];
				value.append(page.templateId);
				value.append(page.PicCode1);
				value.append(page.PicCode2);
				value.append(page.PicCode3);
				value.append(page.PicCode4);
				value.append(page.PicCode5);
				value.append(page.Line1);
				value.append(page.Line2);
				value.append(page.Line3);
				value.append(page.Line4);
				value.append(page.Line5);
				value.append(page.Line6);
			}

			if (value.toString().length() > 100) {
				_ctrl_value = value.toString().substring(0, 100);
			} else {
				_ctrl_value = value.toString();
			}

		} catch (Exception e) {
			log.error(e);
		}
	}

	public String getEACmdStr(EAPageData page) {
		String strCmd = "";
		String strPictoID = "";
		String strColor = "";
		String strText = "";
		int i;

		strCmd += page.templateID;
		strCmd += "^";

		// get string of pictoID
		for (i = 0; i < page.pictoID.length - 1; i++) {
			strPictoID += page.pictoID[i];
			strPictoID += "`";
		}

		if (page.pictoID.length != 0)
			strPictoID += page.pictoID[page.pictoID.length - 1];

		// get string of content color
		for (i = 0; i < page.lineSeq.length - 1; i++) {
			strColor += page.lineSeq[i].colorMsg;
			strColor += "`";
		}

		if (page.lineSeq.length != 0)
			strColor += page.lineSeq[page.lineSeq.length - 1].colorMsg;

		// get string of content text
		for (i = 0; i < page.lineSeq.length - 1; i++) {
			strText += page.lineSeq[i].textMsg;
			strText += "`";
		}

		if (page.lineSeq.length != 0)
			strText += page.lineSeq[page.lineSeq.length - 1].textMsg;

		strCmd += strPictoID;
		strCmd += "^";
		strCmd += strColor;
		strCmd += "^";
		strCmd += strText;

		return strCmd;
	}

	public String getPGSCmdStr(PGSPageData page) {
		String strCmd = "";
		String strColor = "";
		String strText = "";
		int i;

		// get string of content color
		for (i = 0; i < page.lineTextSeq.length - 1; i++) {
			strColor += page.lineTextSeq[i].colorMsg;
			strColor += "`";
		}

		if (page.lineTextSeq.length != 0)
			strColor += page.lineTextSeq[page.lineTextSeq.length - 1].colorMsg;

		// get string of content text
		for (i = 0; i < page.lineTextSeq.length - 1; i++) {
			strText += page.lineTextSeq[i].textMsg;
			strText += "`";
		}

		if (page.lineTextSeq.length != 0)
			strText += page.lineTextSeq[page.lineTextSeq.length - 1].textMsg;

		strCmd += strColor;
		strCmd += "^";
		strCmd += strText;

		return strCmd;
	}

	public EMAS_RC_Control_Item(UserProfile user_profile, String command_id,
			itransport.EARemoteCtrlData remoteCtrlData) {
		try {
			this.remoteCtrlData = remoteCtrlData;
			_cmd_id = command_id;
			_user_profile = user_profile;
			_equip_id = remoteCtrlData.equipID;
			_control_type_code = remoteCtrlData.cmdCode;
			_issuedTime = System.currentTimeMillis();
			_controlType = EMAS_RC_Base.TYPE_Remote_Control;

			// Not CCS nor FELS
			_ccs_acked = true;
			_fels_acked = true;

			createID();

			StringBuffer value = new StringBuffer();

			if (remoteCtrlData.equipType.equals("CVMS") || remoteCtrlData.equipType.equals("RVMS")) {
				systemId = "EA";
			} else if (remoteCtrlData.equipType.equals("VMS1") || remoteCtrlData.equipType.equals("VMS2")) {
				systemId = "PGS";
			}

			if (_control_type_code.equals("DISP_TXT_MSG")) {
				if (remoteCtrlData.equipType.equals("CVMS") || remoteCtrlData.equipType.equals("RVMS")) {
					EAMsgPageData data = EAMsgPageDataHelper.extract(remoteCtrlData.cmdvalue);
					for (EAPageData page : data.eaPageDatSeq) {
						// value.append(page.templateID + page.pictoID.toString() +
						// page.lineSeq.toString());
						value.append(getEACmdStr(page));
						value.append(" ");
					}

				} else if (remoteCtrlData.equipType.equals("VMS1") || remoteCtrlData.equipType.equals("VMS2")) {
					PGSMsgPageData data = PGSMsgPageDataHelper.extract(remoteCtrlData.cmdvalue);
					for (PGSPageData page : data.pgsPageSeq) {
						// value.append(page.lineTextSeq.toString());
						value.append(getPGSCmdStr(page));
						value.append(" ");
					}
				}

			} else if (_control_type_code.equals("SET_DIM_LVL")) {
				DimLvl dimLvl = DimLvlHelper.extract(remoteCtrlData.cmdvalue);
				value.append(dimLvl.dimLevel + dimLvl.dimMode);
			}

			if (value.toString().length() > 100) {
				_ctrl_value = value.toString().substring(0, 100).trim();
			} else {
				_ctrl_value = value.toString().trim();
			}

		} catch (Exception e) {
			log.error(e);
		}

	}

	/* ver 6.30 - RT monitoring */
	@Override
	public String getCtrlType() {
		return _control_type_code;
	}

	@Override
	public String getEquipID() {
		return _equip_id;
	}

	@Override
	public void saveAckMonitor() {
		try {
			String _class_id = GlobalVars.getClassID(_equip_id);

			if (!GlobalVars.isVMS(_class_id))
				return;

			byte zone_id = DB_ZoneEquip.getZoneID(_equip_id);
			long _ack_time = System.currentTimeMillis();

			// version 6.32
			if (DB_Ctrl_RT_Mapping.isValid(_class_id, _control_type_code))
				GlobalVars.rt_mon.add(_equip_id, _user_profile.getIwID(), _control_type_code, _ctrl_value, zone_id,
						_ack_time);

			/*
			 * String _attr_code[] = DB_Ctrl_RT_Mapping.getAttr_Code(_class_id,
			 * _control_type_code);
			 * 
			 * if (_attr_code == null) { return; } if(_attr_code.length == 0){ return; }
			 * byte zone_id = DB_ZoneEquip.getZoneID(_equip_id); long _ack_time =
			 * System.currentTimeMillis(); //RTAttributeMonitoring.add(_eqt_id, _attr_code,
			 * _iw_id, _ctrl_code, _ack_time); for (int i = 0; i < _attr_code.length; i++) {
			 * GlobalVars.rt_mon.add(_equip_id, _attr_code[i], _user_profile.getIwID(),
			 * _control_type_code, _ctrl_value, zone_id, _ack_time); }
			 */

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("Exception at saveAckMonitor:" + e.toString());
			return;
		}

	}

	@Override
	public long getAckCodeEA() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ea_ackcode;
		}
	}

	// //////////////////////////////////////

}
