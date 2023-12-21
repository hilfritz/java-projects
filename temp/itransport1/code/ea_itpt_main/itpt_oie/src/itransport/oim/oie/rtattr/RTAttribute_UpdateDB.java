package itransport.oim.oie.rtattr;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

/**
 * <p>Title: OIEngine Framework</p>

 * <p>Description: RT attributes come from EMAS interface. OIE will update&save them into
 * different database table according to diffent attribute type .
 * </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Wang DongYun
 * @version 1.0, 10 Jun 2003
 * 
 * History
 * 
 * 	Defect/Request ID			Date			Remarks
 * 	  18378	  				14 April 2015	   Added status marking for fullgraphic equipment
 * 	  20150507				7 May 2015		   Additional "stm" status for JFA process
 * 
 */
import itransport.EmasSystemProblemStruct;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.db.ope.DB_Health_Status;
import itransport.oim.oie.intf.emas.EMAS_ITM;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.ip.IP_VMSMsg_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TTDThresholdHandling;
import itransport.oim.oie.vms.VmsHandling;
import itransport.utils.DB_Connection;

public class RTAttribute_UpdateDB {
	private static Logger log = Logger.getLogger(RTAttribute_UpdateDB.class);

	/** process RT Attribute functionalities */
	public static short processOne(String equipId, String attrType,
			String attrValue, long detDate, int match_no) {
		Connection OPECon = null;
		Connection HISCon = null;
		try {
			HashMap<String, String> vmsMessageChangedEqtId = new HashMap<String, String>();

			OPECon = DB_Connection.getOperationConnection(false);
			HISCon = DB_Connection.getHistoryConnection(false);
			RTAttribute_UpdateDB.processBatch(equipId, attrType, attrValue,
					detDate, match_no, OPECon, HISCon, false,
					vmsMessageChangedEqtId);
			DB_Connection.commit(OPECon);
			DB_Connection.commit(HISCon);

			VmsHandling.handleEmasUpdate(vmsMessageChangedEqtId);

			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			DB_Connection.rollback(OPECon);
			DB_Connection.rollback(HISCon);
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.setAutoCommit(OPECon, true);
			DB_Connection.setAutoCommit(HISCon, true);
			DB_Connection.close(OPECon);
			DB_Connection.close(HISCon);
		}
	}

	public static short processBatch(String equipId, String attrType,
			String attrValue, long detDate, int match_no, Connection OPECon,
			Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) {
		boolean ret = false;

		switch (match_no) {
		case 0: // send health status event to iw in both mode
			// log.debug("processCOM");
			ret = processCOM(attrType, attrValue, equipId, detDate, OPECon,
					HISCon);
			break;
		case 1: // send health status event to iw in both mode

			// log.debug("DB_Health_Status.saveTo_GIS_SYS_HEALTH_CONN");
			ret = processFLS_MAT(attrType, attrValue, equipId, detDate, OPECon,
					HISCon);
			break;
		case 2: // send health status event to iw in both mode

			// log.debug("DB_Health_Status.saveTo_GIS_SYS_HEALTH_NODE");
			ret = processMAC_TAC_HOR(attrType, attrValue, equipId, detDate,
					OPECon, HISCon);
			break;
		case 3:
			// log.debug("processVTR");
			ret = processVTR(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_FELS_TRAFFIC_ATTR
			break;
		case 4:
			// log.debug("processDET");
			ret = processDET(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_FELS_TRAFFIC_ATTR
			break;
		case 5:

			// log.debug("processWCS");
			ret = processWCS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_FELS_TRAFFIC_ATTR
			break;
		case 6:

			// log.debug("processMON");
			ret = processMON(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_MON_ATTR
			break;
		case 7:

			// log.debug("processAIR");
			ret = processAIR(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_AIRCON_FAN
			break;
		case 8:

			// log.debug("processRTP");
			ret = processRTP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_AIRCON_TEMP
			break;
		case 9:

			// log.debug("processTMP");
			ret = processTMP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
			break;
		case 10:

			// log.debug("processDWP");
			ret = processDWP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
			break;
		case 11:

			// log.debug("processCLP");
			ret = processCLP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
			break;
		case 12:

			// log.debug("processTMS");
			ret = processTMS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
			break;
		case 13:

			// log.debug("processDWS");
			ret = processDWS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
			break;
		case 14:

			// log.debug("processCLS");
			ret = processCLS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
			break;
		case 15:

			// log.debug("processFIR");
			ret = processFIR(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_AREA
			break;
		case 16:

			// log.debug("processVDO");
			ret = processVDO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
			break;
		case 17:

			// log.debug("processPDO");
			ret = processPDO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
			break;
		case 18:

			// log.debug("processBRE");
			ret = processBRE(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
			break;
		case 19:

			// log.debug("processSTA");
			ret = processSTA(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
			break;
		case 20:

			// log.debug("processPFA_NFA");
			ret = processPFA(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN
			break;
		case 21:

			// log.debug("processNFA");
			ret = processNFA(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN
			break;
		case 22:

			// log.debug("processPHO");
			ret = processPHO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_CONTROL
			break;
		case 23:

			// log.debug("processLLN");
			ret = processLLN(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_LINEBAR
			break;
		case 24:

			// log.debug("processLLS");
			ret = processLLS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_LINEBAR
			break;
		case 25:

			// log.debug("processLSW");
			ret = processLSW(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_LINEDIMLVL
			break;
		case 26:

			// log.debug("processLPA");
			ret = processLPA(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_PANEL
			break;
		case 27:

			// log.debug("processBSW");
			ret = processBSW(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_SWITCHING
			break;
		case 28:

			// log.debug("processBLG");
			ret = processBLG(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_LIGHTING_SWITCHUNIT
			break;
		case 29:

			// log.debug("processHIV");
			ret = processHIV(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 30:

			// log.debug("processHIC");
			ret = processHIC(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 31:

			// log.debug("processANN");
			ret = processANN(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 32:

			// log.debug("processHIP");
			ret = processHIP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 33:

			// log.debug("processHVO");
			ret = processHVO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 34:

			// log.debug("processHIO");
			ret = processHIO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 35:

			// log.debug("processHVF");
			ret = processHVF(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 36:

			// log.debug("processLMI");
			ret = processLMI(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 37:

			// log.debug("processHVB");
			ret = processHVB(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 38:

			// log.debug("processBCP");
			ret = processBCP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 39:

			// log.debug("processHVM");
			ret = processHVM(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 40:

			// log.debug("processHVP");
			ret = processHVP(attrType, attrValue, equipId, OPECon, HISCon); // GIS_PMCS_POWER_EQUIP
			break;
		case 41:

			// log.debug("processLMO");
			ret = processLMO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 42:

			// log.debug("processUVR");
			ret = processUVR(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 43:

			// log.debug("processDCP");
			ret = processDCP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 44:

			// log.debug("processUPV");
			ret = processUPV(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 45:

			// log.debug("processEPU");
			ret = processEPU(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 46:

			// log.debug("processGEN");
			ret = processGEN(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 47:

			// log.debug("processATS");
			ret = processATS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 48:

			// log.debug("processMTS");
			ret = processMTS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 49:

			// log.debug("processUNB");
			ret = processUNB(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 50:

			// log.debug("processUMB");
			ret = processUMB(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 51:

			// log.debug("processEPO");
			ret = processEPO(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 52:

			// log.debug("processUPS");
			ret = processUPS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;
		case 53:

			// log.debug("processANE");
			ret = processANE(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
			break;
		case 54:

			// log.debug("processCOT");
			ret = processCOT(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
			break;
		case 55:

			// log.debug("processCOE");
			ret = processCOE(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
			break;
		case 56:

			// log.debug("processVIS");
			ret = processVIS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
			break;
		case 57:

			// log.debug("processJFA");
			ret = processJFA(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_FAN
			break;
		case 58:

			// log.debug("processFPE");
			ret = processFPE(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_FANPANELEMGCY
			break;
		case 59:

			// log.debug("processFPP");
			ret = processFPP(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_FANPANELPOWER
			break;
		case 60:

			// log.debug("processTSF");
			ret = processTSF(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_LEVEL
			break;
		case 61:

			// log.debug("processTBF");
			ret = processTBF(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_VENT_LEVEL
			break;

		case 62:
		case 72:
			// version 6.14 add web camera
			// log.debug("processPTZ");
			ret = processPTZ(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PTZ_ATTR
			break;

		case 63:

			// log.debug("processSOS");
			ret = processSOS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_SOS_ATTR
			break;
		case 64:

			// log.debug("processLUS");
			ret = processLUS(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_TUN_LUS_ATTR
			break;
		case 65:

			// log.debug("processVMS");
			try {
				ret = processVMS(attrType, attrValue, equipId, OPECon, HISCon,
						init, vmsMessageChangedEqtId); // gisdbo.GIS_VMS_ATTR
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			break;
		case 66:

			// log.debug("processASI");
			ret = processASI(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_VMS_ATTR
			break;
		case 67:

			// log.debug("processTED");
			try {
				ret = processTED(attrType, attrValue, equipId, OPECon, HISCon,
						init, vmsMessageChangedEqtId); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			break;
		case 68:

			// log.debug("processTMD");
			try {
				ret = processTMD(attrType, attrValue, equipId, OPECon, HISCon,
						init, vmsMessageChangedEqtId); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			break;
		case 69:

			// log.debug("processTTD");
			try {
				ret = processTTD(attrType, attrValue, equipId, OPECon, HISCon,
						init, vmsMessageChangedEqtId); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			break;
		case 70:

			// log.debug("processSTG");
			ret = processSTG(attrType, attrValue, equipId, OPECon, HISCon); // update
																			// dbo.strategy_class_attr
			break;

		case 71:

			// log.debug("processAPP");
			ret = processAPP(attrType, attrValue, equipId, detDate, OPECon,
					HISCon); // update dbo.strategy_class_attr
			break;

		case 73:
			ret = processCUP(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 74:
			ret = processLSC(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 75:
			ret = processPAV(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 76:
			ret = processPET(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 77:
			ret = processLA2(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 78:
			ret = processLA3(attrType, attrValue, equipId, detDate, OPECon,
					HISCon);
			break;

		case 79:
			ret = processNAV(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 80:
			ret = processNES(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 81:
			ret = processNEW(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 82:
			ret = processNWS(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 83:
			ret = processGSM(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 84:
			ret = processFCT(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 85:
			ret = processPCC(attrType, attrValue, equipId, detDate, OPECon,
					HISCon);
			break;

		case 86:
			ret = processMAP(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 87:
			ret = processSAP(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 88:
			ret = processEPI(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 89:
			ret = processILF(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 90:
			ret = processTIO(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 91:
			ret = processESP(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 92:
			ret = processPEW(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 93:
			ret = processPNW(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 94:
			ret = processBIO(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 95:
			ret = processNIO(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 96:
			ret = processCAS(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 97:
			ret = processNMA(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 98:
			ret = processNMN(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 99:
			ret = processLTC(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 100:
			ret = processLLK(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 101:
			ret = processHBB(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 102:
			ret = processITM(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 103:
			ret = processDTT(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 104:
			ret = processPSC(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 105:
			ret = processWEC(attrType, attrValue, equipId, OPECon, HISCon);
			break;

		case 106:
		case 107:
		case 108:
		case 109:
		case 110:
			try {
				ret = processFullGraphicEquipment(attrType, attrValue, equipId,
						OPECon, HISCon);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			break;

		case 111:
		case 112:
		case 113:
		case 114:
		case 115:
		case 116:
		case 117:
		case 118:
		case 119:
		case 120:
			ret = processFels185Equipment(attrType, attrValue, equipId, OPECon,
					HISCon);
			break;

		case 121:
		case 122:
		case 123:
		case 124:
		case 125:
		case 126:
		case 127:
		case 128:
			ret = processScssWcssEquipment(attrType, attrValue, equipId,
					OPECon, HISCon);
			break;

		case 129:
		case 130:
		case 131:
		case 132:
			ret = processCteTunFoEquipment(attrType, attrValue, equipId,
					OPECon, HISCon);
			break;

		case 133:
			ret = processMTT(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;

		case 134:
			ret = processATT(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;

		case 135:
			ret = processHBC(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;

		case 136:
			ret = processHBD(attrType, attrValue, equipId, OPECon, HISCon); // gisdbo.GIS_PMCS_POWER_EQUIP
			break;

		default:
			Exception e = new Exception(
					"No Table Found for RT Attribute. Equipment ID=" + equipId
							+ ", Attribute Type=" + attrType
							+ ", Attibute Value=" + attrValue);
			ErrorHandling.MiscError(e);
		}

		if (!init) {
			// if it is health status change, notify IW (in both mode)
			if (match_no == 0) {
				processClass0(equipId, attrType, attrValue, OPECon, HISCon);
			} else if (match_no == 1) {
				processClass1(equipId, attrType, attrValue, OPECon, HISCon);
			} else if (match_no == 2) {
				// if(!(class_id.equals("mac") && attrType.equals("stc")))//Dec.
				// 04, why this condition? nobody know, so comment it
				processClass2(equipId, attrType, attrValue, OPECon, HISCon);
			}
		}

		if (ret) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static boolean processCUP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc") || attrType.equals("dso")
				|| attrType.equals("dss") || attrType.equals("dsu")) {
			if (attrType.equals("dsc")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSC=? where EQT_ID_P=?";
			} else if (attrType.equals("dso")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSO=? where EQT_ID_P=?";
			} else if (attrType.equals("dss")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSS=? where EQT_ID_P=?";
			} else if (attrType.equals("dsu")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSU=? where EQT_ID_P=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLSC(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSP=? where EQT_ID_P=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPAV(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSP=? where EQT_ID_P=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPET(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSP=? where EQT_ID_P=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLA2(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsr") || attrType.equals("dss")) {
			if (attrType.equals("dsr")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSR=? where EQT_ID_N=?";
			} else if (attrType.equals("dss")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSS=? where EQT_ID_N=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLA3(String attrType, String attrValue,
			String equipId, long detDate, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsr") || attrType.equals("dss")) {
			if (attrType.equals("dsr")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSR=? where EQT_ID_N=?";
			} else if (attrType.equals("dss")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSS=? where EQT_ID_N=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);

			if (attrType.equals("dsr")) {
				updateSysHealthConnByLa3(OPECon, detDate);
			}

			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processNAV(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("das")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DAS=? where EQT_ID_N=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processNES(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("das")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DAS=? where EQT_ID_N=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processNEW(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dss")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSS=? where EQT_ID_N=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processNWS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dss")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSS=? where EQT_ID_N=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processGSM(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_GSM set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("st1") || attrType.equals("ds2")) {
			if (attrType.equals("st1")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_GSM set ST1=? where EQT_ID=?";
			} else if (attrType.equals("ds2")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_GSM set DS2=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processFCT(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FCT set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsf") || attrType.equals("dsh")) {
			if (attrType.equals("dsf")) {
				uquery = "update gisdbo.GIS_PMCS_FCT set DSF=? where EQT_ID=?";
			} else if (attrType.equals("dsh")) {
				uquery = "update gisdbo.GIS_PMCS_FCT set DSH=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPCC(String attrType, String attrValue,
			String equipId, long detDate, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {

			String value = null;
			if ("2".equals(attrValue)) {
				value = "0";
			} else {
				value = "1";
			}

			// Convert axpcc_xxx to pccxxx_ope
			String sysHealthId = null;
			String[] temp = equipId.substring(2, equipId.length()).split("_");
			sysHealthId = temp[0] + temp[1] + "_ope";

			flag = saveTo_GIS_SYS_HEALTH_CONN(detDate, value, sysHealthId,
					OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsa") || attrType.equals("dsb")
				|| attrType.equals("dsc") || attrType.equals("dsd")
				|| attrType.equals("dse") || attrType.equals("dsf")
				|| attrType.equals("dsg") || attrType.equals("dsh")
				|| attrType.equals("sta") || attrType.equals("stb")) {
			if (attrType.equals("dsa")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSA=? where EQT_ID=?";
			} else if (attrType.equals("dsb")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSB=? where EQT_ID=?";
			} else if (attrType.equals("dsc")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSC=? where EQT_ID=?";
			} else if (attrType.equals("dsd")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSD=? where EQT_ID=?";
			} else if (attrType.equals("dse")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSE=? where EQT_ID=?";
			} else if (attrType.equals("dsf")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSF=? where EQT_ID=?";
			} else if (attrType.equals("dsg")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSG=? where EQT_ID=?";
			} else if (attrType.equals("dsh")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set DSH=? where EQT_ID=?";
			} else if (attrType.equals("sta")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set STA=? where EQT_ID=?";
			} else if (attrType.equals("stb")) {
				uquery = "update gisdbo.GIS_PMCS_PCC set STB=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processMAP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc") || attrType.equals("dsf")
				|| attrType.equals("dsm") || attrType.equals("dsz")) {
			if (attrType.equals("dsc")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set DSC=? where EQT_ID=?";
			} else if (attrType.equals("dsf")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set FIRE_ALARM=? where EQT_ID=?";
			} else if (attrType.equals("dsm")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set DSM=? where EQT_ID=?";
			} else if (attrType.equals("dsz")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set DSZ=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processSAP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsa") || attrType.equals("dsf")) {
			if (attrType.equals("dsa")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set DSA=? where EQT_ID=?";
			} else if (attrType.equals("dsf")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_PANEL set FIRE_ALARM=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processEPI(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("stc")) {
			if (attrType.equals("dst")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set DST=? where EQT_ID=?";
			} else if (attrType.equals("stc")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set CIR_BRK=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processILF(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp") || attrType.equals("dst")
				|| attrType.equals("stc") || attrType.equals("std")
				|| attrType.equals("ste") || attrType.equals("stk")) {
			if (attrType.equals("dsp")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set DSP=? where EQT_ID=?";
			} else if (attrType.equals("dst")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set DST=? where EQT_ID=?";
			} else if (attrType.equals("stc")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set CIR_BRK=? where EQT_ID=?";

				if ("axilf_if33".equals(equipId)
						|| "axilf_of21".equals(equipId)) {
					if ("1".equals(attrValue)) {
						updatePmcsPowerLine(OPECon, "con_of21_if33", null);
					} else {
						updatePmcsPowerLine(OPECon, "con_of21_if33", "0");
					}
				} else if ("axilf_if34".equals(equipId)
						|| "axilf_of22".equals(equipId)) {
					if ("1".equals(attrValue)) {
						updatePmcsPowerLine(OPECon, "con_of22_if34", null);
					} else {
						updatePmcsPowerLine(OPECon, "con_of22_if34", "0");
					}
				}
			} else if (attrType.equals("std")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set DISCONNECTOR=? where EQT_ID=?";
			} else if (attrType.equals("ste")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set EARTH_SWITCH=? where EQT_ID=?";
			} else if (attrType.equals("stk")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set KEY_SWITCH=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processTIO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_TIO set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsa") || attrType.equals("dsb")
				|| attrType.equals("dsf")) {
			if (attrType.equals("dsa")) {
				uquery = "update gisdbo.GIS_PMCS_TIO set DSA=? where EQT_ID=?";
			} else if (attrType.equals("dsb")) {
				uquery = "update gisdbo.GIS_PMCS_TIO set DSB=? where EQT_ID=?";
			} else if (attrType.equals("dsf")) {
				uquery = "update gisdbo.GIS_PMCS_TIO set DSF=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processESP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope") || attrType.equals("dsa")
				|| attrType.equals("dsc") || attrType.equals("dsl")
				|| attrType.equals("stt")) {
			if (attrType.equals("ope")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set STATUS=? where EQT_ID=?";
			} else if (attrType.equals("dsa")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set DSA=? where EQT_ID=?";
			} else if (attrType.equals("dsc")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set DSC=? where EQT_ID=?";
			} else if (attrType.equals("dsl")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set DSL=? where EQT_ID=?";
			} else if (attrType.equals("stt")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set OFFHOOK=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPEW(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSP=? where EQT_ID_P=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSC=? where EQT_ID_P=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPNW(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSP=? where EQT_ID_P=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processBIO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsf") || attrType.equals("dsp")) {
			if (attrType.equals("dsf")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSF=? where EQT_ID_P=?";
			} else if (attrType.equals("dsp")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSP=? where EQT_ID_P=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processNIO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_P=? where EQT_ID_P=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsm") || attrType.equals("dst")) {
			if (attrType.equals("dsm")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DSM=? where EQT_ID_P=?";
			} else if (attrType.equals("dst")) {
				uquery = "update gisdbo.GIS_NMS_EQUIP set DST=? where EQT_ID_P=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processCAS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {

		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;

	}

	private static boolean processNMA(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {

		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dss")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set DSS=? where EQT_ID_N=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;

	}

	private static boolean processNMN(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {

		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_NMS_EQUIP set STATUS_N=? where EQT_ID_N=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLTC(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_LUS_CTRL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("ds1") || attrType.equals("ds2")) {
			if (attrType.equals("ds1")) {
				uquery = "update gisdbo.GIS_LUS_CTRL set DS1=? where EQT_ID=?";
			} else if (attrType.equals("ds2")) {
				uquery = "update gisdbo.GIS_LUS_CTRL set DS2=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLLK(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = false;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_LUS_LINK set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			flag = invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHBB(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dst") || attrType.equals("dss")
				|| attrType.equals("ds1") || attrType.equals("ds2")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processITM(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3")) {
			flag = EMAS_ITM.processItm(equipId, attrType, attrValue);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processDTT(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3") || attrType.equals("ds4")
				|| attrType.equals("ds5")) {
			if (attrType.equals("ds1")) {
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set DS1=? where EQT_ID=?";
			} else if (attrType.equals("ds2")) {
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set DS2=? where EQT_ID=?";
			} else if (attrType.equals("ds3")) {
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set DS3=? where EQT_ID=?";
			} else if (attrType.equals("ds4")) {
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set DS4=? where EQT_ID=?";
			} else if (attrType.equals("ds5")) {
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set DS5=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPSC(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PTZ_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

			KPEEqtHandling.EMAS_Camera_OPE_Status(equipId, attrValue);
		} else if (attrType.equals("ds1")) {
			uquery = "update gisdbo.GIS_PTZ_ATTR set DS1=? where EQT_ID=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;

		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processWEC(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PTZ_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

			KPEEqtHandling.EMAS_Camera_OPE_Status(equipId, attrValue);
		} else if (attrType.equals("ds1")) {
			uquery = "update gisdbo.GIS_PTZ_ATTR set DS1=? where EQT_ID=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;

		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processFullGraphicEquipment(String attrType,
			String attrValue, String equipId, Connection OPECon,
			Connection HISCon) throws SQLException {
		boolean flag = true;
		if (attrType.equals("ope")) {

			// 18378: Check if the equipment has message or not
			if (attrValue.equals("2")) {
				final String query = "select LINE1||LINE2||LINE3||LINE4||LINE5||LINE6 from dbo.EMAS_VMS_MESSAGE where EQT_ID=?";
				if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
					flag = processBothVMS_OPE("4", equipId, OPECon, HISCon);
				} else {
					flag = processBothVMS_OPE(attrValue, equipId, OPECon,
							HISCon);
				}
			} else {
				flag = processBothVMS_OPE(attrValue, equipId, OPECon, HISCon);
			}

			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

		} else if (attrType.equals("stm") || attrType.equals("stl")
				|| attrType.equals("sts")) {
			String columnName = null;
			if (attrType.equals("stm")) {
				columnName = "DIMMING_MODE";
			} else if (attrType.equals("stl")) {
				columnName = "DIMMING_LEVEL";
			} else if (attrType.equals("sts")) {
				columnName = "PGRS_SPEED";
			}

			flag = processBothVMS_ATTR(attrValue, columnName, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("ds0") || attrType.equals("ds1")
				|| attrType.equals("ds2") || attrType.equals("ds3")
				|| attrType.equals("ds5") || attrType.equals("ds6")
				|| attrType.equals("ds9") || attrType.equals("dsa")
				|| attrType.equals("dsb") || attrType.equals("dsc")) {
			flag = processBothVMS_DS(attrValue, attrType, equipId, OPECon,
					HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processFels185Equipment(String attrType,
			String attrValue, String equipId, Connection OPECon,
			Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_FELS_185_EQT set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("ds1")) {
			uquery = "update gisdbo.GIS_FELS_185_EQT set DS1=? where EQT_ID=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsa") || attrType.equals("dsb")
				|| attrType.equals("dsc") || attrType.equals("dsd")) {
			String columnName = null;
			if (attrType.equals("dsa")) {
				columnName = "DSA";
			} else if (attrType.equals("dsb")) {
				columnName = "DSB";
			} else if (attrType.equals("dsc")) {
				columnName = "DSC";
			} else if (attrType.equals("dsd")) {
				columnName = "DSD";
			}
			uquery = "update gisdbo.GIS_FELS_185_EQT set " + columnName
					+ "=? where EQT_ID=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processScssWcssEquipment(String attrType,
			String attrValue, String equipId, Connection OPECon,
			Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_SCSS_WCSS_EQT set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("ds1")) {
			uquery = "update gisdbo.GIS_SCSS_WCSS_EQT set DS1=? where EQT_ID=?";

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processCteTunFoEquipment(String attrType,
			String attrValue, String equipId, Connection OPECon,
			Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_CTE_TUN_FO_EQT set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processMTT(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc") || attrType.equals("dst")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processATT(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc") || attrType.equals("dst")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHBC(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("std")
				|| attrType.equals("stk") || attrType.equals("ste")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("ste")) {
				flag = processGIS_PMCS_POWER_EQUIP_STE(attrValue, equipId,
						OPECon, HISCon);
			}

			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp") || attrType.equals("dst")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHBD(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("std")
				|| attrType.equals("stk")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			}

			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp") || attrType.equals("dst")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static void processClass0(String equipId, String attrType,
			String attrValue, Connection OPECon, Connection HISCon) {

		int down_node = DB_Health_Status.getDownNodesCount();
		int down_comm = DB_Health_Status.getDownCommCount();
		short status = 0;
		int temp = 0;
		try {
			status = Short.parseShort(attrValue);
		} catch (NumberFormatException e) {
			ErrorHandling.MiscError(e);
		}
		try {
			temp = Integer.parseInt("" + attrType.charAt(2));
			if (temp < 5) {
				equipId = "pc" + (temp + 1) + "_pmcsm";
			} else {
				equipId = "pc" + (temp - 4) + "_pmcsb";
			}
			EmasSystemProblemStruct data = new EmasSystemProblemStruct(equipId,
					status, "RT Atrribute Class No.=0",
					(short) (down_node + down_comm), (short) 1); // 1-conn,0--node
			CorbaEventChannel.EMASSystemProblem(data);
		} catch (NumberFormatException e) {
			ErrorHandling.MiscError(e);
		}
	}

	private static void processClass1(String equipId, String attrType,
			String attrValue, Connection OPECon, Connection HISCon) {
		int down_node = DB_Health_Status.getDownNodesCount();
		int down_comm = DB_Health_Status.getDownCommCount();
		short status = 0;
		try {
			status = Short.parseShort(attrValue);
			EmasSystemProblemStruct data = new EmasSystemProblemStruct(equipId,
					status, "RT Atrribute Class No.=1",
					(short) (down_node + down_comm), (short) 1); // 1-conn,0--node
			CorbaEventChannel.EMASSystemProblem(data);
		} catch (NumberFormatException e) {
			ErrorHandling.MiscError(e);
		}
	}

	private static void processClass2(String equipId, String attrType,
			String attrValue, Connection OPECon, Connection HISCon) {
		int down_node = DB_Health_Status.getDownNodesCount();
		int down_comm = DB_Health_Status.getDownCommCount();
		short status = 0;
		try {
			status = Short.parseShort(attrValue);
			EmasSystemProblemStruct data = new EmasSystemProblemStruct(equipId,
					status, "RT Atrribute Class No.=2",
					(short) (down_node + down_comm), (short) 0); // 1-conn,0--node
			CorbaEventChannel.EMASSystemProblem(data);
		} catch (NumberFormatException e) {
			ErrorHandling.MiscError(e);
		}
	}

	private static boolean processCOM(String attrType, String attrValue,
			String equipId, long detDate, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("st0") || attrType.equals("st1")
				|| attrType.equals("st2") || attrType.equals("st3")
				|| attrType.equals("st4") || attrType.equals("st5")
				|| attrType.equals("st6") || attrType.equals("st7")
				|| attrType.equals("st8") || attrType.equals("st9")) {
			String mequipId = null;
			int type = Integer.parseInt(attrType.substring(2));
			if (type <= 4) {
				type++;
				mequipId = "pc" + type + "_pmcsm";
			} else {
				type = type - 4;
				mequipId = "pc" + type + "_pmcsb";
			}
			if (attrValue.equalsIgnoreCase("1")) {
				flag = saveTo_GIS_SYS_HEALTH_CONN(detDate, "0", mequipId,
						OPECon, HISCon);
			} else {
				flag = saveTo_GIS_SYS_HEALTH_CONN(detDate, "1", mequipId,
						OPECon, HISCon);
			}
		} else if (attrType.equals("ope")) {
			flag = updateString_RT_ATTR(
					"update gisdbo.GIS_PMCS_COMM_ATTR set STATUS=? where EQT_ID=?",
					attrValue, equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processDET(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sti") || attrType.equals("stq")) {
			if (attrType.equals("sti")) {
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set INCIDENT=? where EQT_ID=?";
			} else if (attrType.equals("stq")) { // STQ
				uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set QLEN_EXCEED=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processWCS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (!attrType.equals("mep") && !attrType.equals("std")) {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processVTR(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_FELS_TRAFFIC_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processMON(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			String uquery = "update gisdbo.GIS_MON_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processAIR(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_AIRCON_FAN set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts") || attrType.equals("str")) {
			if (attrType.equals("sts")) {
				uquery = "update gisdbo.GIS_PMCS_AIRCON_FAN set EQT_ON=? where EQT_ID=?";
			} else if (attrType.equals("str")) {
				uquery = "update gisdbo.GIS_PMCS_AIRCON_FAN set RUNNING=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsf") || attrType.equals("dst")) {
			uquery = "update gisdbo.GIS_PMCS_AIRCON_FAN set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsh")) { // DSF or DST,
												// dsh----------------------------tri
												// ok
			uquery = "update gisdbo.GIS_PMCS_AIRCON_FAN set DAH=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processRTP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			String uquery = "update gisdbo.GIS_PMCS_AIRCON_TEMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsl") || attrType.equals("dsh")
				|| attrType.equals("dsn")) { // dsl,dsh,dsn---------------------Oct.
												// 27,2003
			attrType = "da" + attrType.charAt(2);
			String uquery = "update gisdbo.GIS_PMCS_AIRCON_TEMP set "
					+ attrType + "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return true;
	}

	private static boolean processTMP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set EQT_ON=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsb") | attrType.equals("dsm")) {
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsf") || attrType.equals("dst")) { // dab,dam,DSF
																		// or
																		// DST---------------------------tri
																		// ok
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processDWP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set EQT_ON=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsm")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set DAM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsf") || attrType.equals("dst")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processCLP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set EQT_ON=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsm")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set DAM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsf") || attrType.equals("dst")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_PUMP set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processTMS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsw") || attrType.equals("dsl")) {
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsp") | attrType.equals("dss")
				|| attrType.equals("dsc")) { // DSP, DSS and
												// DSC---------------tri
												// ok
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("sts") || attrType.equals("stw")
				|| attrType.equals("dsb") || attrType.equals("stc")) {
			if (attrType.equals("sts")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set EQT_ON=? where EQT_ID=?";
			} else if (attrType.equals("stw")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set WLEVEL=? where EQT_ID=?";
			} else if (attrType.equals("dsb")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set CLEVEL=? where EQT_ID=?";
			} else if (attrType.equals("stc")) { // STC
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set RUNNING_MODE=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processDWS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts") || attrType.equals("stc")) {
			if (attrType.equals("sts")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set WLEVEL=? where EQT_ID=?";
			} else if (attrType.equals("stc")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set RUNNING_MODE=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processCLS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stw") || attrType.equals("stc")) {
			if (attrType.equals("stw")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set WLEVEL=? where EQT_ID=?";
			} else if (attrType.equals("stc")) {
				uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set RUNNING_MODE=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsw") || attrType.equals("dsl")) {
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_DRAINAGE_SUMP set " + attrType
					+ " =? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	/**
	 * 
	 * @param attrType
	 * @param attrValue
	 * @param equipId
	 * @param OPECon
	 * @param HISCon
	 * @return Yang xiaobo April 2006
	 */

	private static boolean processFIR(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		int newValue = 0;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_AREA set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stf")) { // STF
			uquery = "update gisdbo.GIS_PMCS_FIRE_AREA set FIRE_ZONE_STATUS=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;

			int FireAlarmValue = getFireAlarmValue(OPECon, equipId);

			if (attrValue.equals("0")) {
				newValue = FireAlarmValue & 1;
				uquery = "update gisdbo.GIS_PMCS_FIRE_AREA set Fire_Alarm=? where EQT_ID=?";
				updateInt_RT_ATTR(uquery, newValue, equipId, OPECon, HISCon);
			}

			if (attrValue.equals("1")) {
				newValue = FireAlarmValue | 2;
				uquery = "update gisdbo.GIS_PMCS_FIRE_AREA set Fire_Alarm=? where EQT_ID=?";
				updateInt_RT_ATTR(uquery, newValue, equipId, OPECon, HISCon);
			}
			// ////////////////////////////////////////////////////

		} else if (attrType.equals("dsf")) {
			// uquery =
			// "update gisdbo.GIS_PMCS_FIRE_AREA set Fire_Alarm=? where EQT_ID=?";
			// flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
			// equipId, OPECon, HISCon);

			// ////////////////////////////
			// sdf:0 dsf:0 -> Fire Alarm value:0
			// sdf:0 dsf:1 -> Fire Alarm value:1
			// sdf:1 dsf:0 -> Fire Alarm value:2
			// sdf:1 dsf:1 -> Fire Alarm value:3

			int FireAlarmValue = getFireAlarmValue(OPECon, equipId);

			if (attrValue.equals("0")) {
				newValue = FireAlarmValue & 2;
				uquery = "update gisdbo.GIS_PMCS_FIRE_AREA set Fire_Alarm=? where EQT_ID=?";
				flag = updateInt_RT_ATTR(uquery, newValue, equipId, OPECon,
						HISCon);
			}

			if (attrValue.equals("1")) {
				newValue = FireAlarmValue | 1;
				uquery = "update gisdbo.GIS_PMCS_FIRE_AREA set Fire_Alarm=? where EQT_ID=?";
				flag = updateInt_RT_ATTR(uquery, newValue, equipId, OPECon,
						HISCon);
			}
			// ////////////////////////////////////////////////////

		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processVDO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("std")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set TUN_DOOR_OPEN=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsc")) { // dsX mapping to daX column
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set DAC=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPDO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("std") || attrType.equals("ste")
				|| attrType.equals("stw")) {
			if (attrType.equals("std")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set TUN_DOOR_OPEN=? where EQT_ID=?";
			} else if (attrType.equals("ste")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set EAST_EXIT_LIGHT=? where EQT_ID=?";
			} else if (attrType.equals("stw")) { // STW
				uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set WEST_EXIT_LIGHT=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc")) { // dsX mapping to daX column
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set DAC=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processBRE(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("std")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set TUN_DOOR_OPEN=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processSTA(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stt") || attrType.equals("sts")) {
			if (attrType.equals("stt")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set TUN_DOOR_OPEN=? where EQT_ID=?";
			} else if (attrType.equals("sts")) {
				uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set ST_DOOR_OPEN=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dss")) { // dsX
																		// mapping
																		// to
																		// daX
																		// column
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE set "
					+ attrType + " =? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPFA(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set RUNNING=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsm")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set DAM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsc") || attrType.equals("dsp")) { // DSC,
																		// and
																		// DSP---------------tri
																		// ok
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set "
					+ attrType + "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processNFA(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set RUNNING=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsm")) {
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set DAM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dst")) { // DST,---------------tri ok
			uquery = "update gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN set DST=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processPHO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_CONTROL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("stw") || attrType.equals("sts")) {
			if (attrType.equals("stw")) {
				uquery = "update gisdbo.GIS_PMCS_LIGHTING_CONTROL set WW_INDICATOR=? where EQT_ID=?";
				flag = updateString_RT_ATTR(uquery,
						attrValue.equals("0") ? "ON" : "OFF", equipId, OPECon,
						HISCon);
			} else if (attrType.equals("sts")) {
				uquery = "update gisdbo.GIS_PMCS_LIGHTING_CONTROL set LIGHTING_STATUS=? where EQT_ID=?";
				flag = updateString_RT_ATTR(uquery,
						getLightingStatus(attrValue), equipId, OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsg") || attrType.equals("dsl")) { // DSG
																		// and
																		// DSL------------------------tri
																		// ok
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_CONTROL set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("ds1") || attrType.equals("ds2")) {
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_CONTROL set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLLN(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEBAR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stl")) { // STL
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEBAR set DIM_ENABLE=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLLS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEBAR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stl")) { // STL
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEBAR set DIM_ENABLE=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLSW(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEDIMLVL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("std")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEDIMLVL set DIM_ENABLE=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("stl")) { // STL, attrvalue*=20
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_LINEDIMLVL set DIM_LEVEL=? where EQT_ID=?";
			int temp = 20 * Integer.parseInt(attrValue);
			flag = updateInt_RT_ATTR(uquery, temp, equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType,
					String.valueOf(temp), OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLPA(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_PANEL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) { // STS
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_PANEL set EQT_ON=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processBSW(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_SWITCHING set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stl")) {
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_SWITCHING set LIGHTING_STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, getLightingStatus(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc") || attrType.equals("dsp")) { // DSC or
																		// DSP-------------------------tri
																		// ok
			uquery = "update gisdbo.GIS_PMCS_LIGHTING_SWITCHING set "
					+ attrType + "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processBLG(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			String uquery = "update gisdbo.GIS_PMCS_LIGHTING_SWITCHUNIT set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsb")) { // dsb
			// dsb corresponding to column "dab";
			String uquery = "update gisdbo.GIS_PMCS_LIGHTING_SWITCHUNIT set dab=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return true;
	}

	private static boolean processHIV(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsu") || attrType.equals("dsv")) {
			attrType = "da" + attrType.charAt(2);
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHIC(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsu") || attrType.equals("dsv")) {
			attrType = "da" + attrType.charAt(2);
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processANN(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsf")) {
			attrType = "daf";
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHIP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")
				|| attrType.equals("std")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsu") || attrType.equals("dso")) {
			attrType = "da" + attrType.charAt(2);
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dst") || attrType.equals("dsb")
				|| attrType.equals("dsc") || attrType.equals("dsa")
				|| attrType.equals("dsi") || attrType.equals("dsp")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHVF(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")
				|| attrType.equals("std") || attrType.equals("ste")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("ste")) {
				flag = processGIS_PMCS_POWER_EQUIP_STE(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsu") || attrType.equals("dso")) {
			attrType = "da" + attrType.charAt(2);
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dst") || attrType.equals("dsb")
				|| attrType.equals("dsc") || attrType.equals("dsp")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHVO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")
				|| attrType.equals("std") || attrType.equals("ste")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("ste")) {
				flag = processGIS_PMCS_POWER_EQUIP_STE(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dsb")
				|| attrType.equals("dsc") || attrType.equals("dsp")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHIO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")
				|| attrType.equals("std") || attrType.equals("ste")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("ste")) {
				flag = processGIS_PMCS_POWER_EQUIP_STE(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dsb")
				|| attrType.equals("dsc") || attrType.equals("dsp")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLMI(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dsb")
				|| attrType.equals("dsc")) { // DST, DSB or
												// DSC--------------------------------tri
												// ok
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHVM(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsh") || attrType.equals("dsv")) { // DSH or
																		// DSV---------------------------tri
																		// ok
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processHVP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsb")) {
			attrType = "dab";
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dsc") || attrType.equals("dsv")) { // DSC or
																		// DSV---------------------------tri
																		// ok
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLMO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dsc")
				|| attrType.equals("dsb") || attrType.equals("dsf")) { // DST,
																		// DSC,DSB,DSF----------------------------tri
																		// ok
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processUVR(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsu")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processDCP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsc")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dsb")) {
			attrType = "dab";
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processUPV(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsv")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processEPU(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsv")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processGEN(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stg")
				|| attrType.equals("str")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stg")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set GEN_MODE=? where EQT_ID=?";
				flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
						equipId, OPECon, HISCon);
			} else if (attrType.equals("str")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set GEN_RUNNING=? where EQT_ID=?";
				flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
						equipId, OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsr") || attrType.equals("dsh")
				|| attrType.equals("dsb") || attrType.equals("ds1")
				|| attrType.equals("ds2")) { // dsr,dsh,dsb,ds1,ds2,------------------------tri
												// ok
			attrType = "da" + attrType.charAt(2);
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dst") || attrType.equals("dsu")
				|| attrType.equals("dsg") || attrType.equals("dsc")) {
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processATS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc")) { // dsc
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processMTS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc")) { // dsc
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processUNB(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc")) { // dsc
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processUMB(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsc")) { // dsc
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processEPO(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc")) {
			flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dsc")
				|| attrType.equals("dsb")) { // DST, DSC or
												// DSB------------------------------tri
												// ok
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processUPS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sto") || attrType.endsWith("stm")) {
			if (attrType.equals("sto")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set UPS_OP=? where EQT_ID=?";
			} else if (attrType.equals("stm")) {
				uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set UPS_MAIN_OP=? where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsb")) {
			attrType = "dab";
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dst") || attrType.equals("dsc")
				|| attrType.equals("dss")) { // DST, DSC,
												// DSS------------------------------tri
												// ok
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processANE(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("std")) { // STD
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set START_DIR=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsl") || attrType.equals("dsh")
				|| attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3")) { // dsl,dsh,ds1,ds2,ds3---------------newly
												// added, Oct. 27, 2003
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set " + attrType
					+ " =? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processCOT(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsm")) { // DSM
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set DSM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsl") || attrType.equals("dsh")
				|| attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3")) { // dsl,dsh,ds1,ds2,ds3
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processVIS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsm")) { // DSM
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set DSM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsl") || attrType.equals("dsh")
				|| attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3")) { // dsl,dsh,ds1,ds2,ds3
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set " + attrType
					+ " =? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processCOE(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsm")) { // DSM
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set DSM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsl") || attrType.equals("dsh")
				|| attrType.equals("ds1") || attrType.equals("ds2")) { // dsl,dsh,ds1,ds2
			attrType = "da" + attrType.charAt(2);
			uquery = "update gisdbo.GIS_PMCS_VENT_AIRQUALITY set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processJFA(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_FAN set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_FAN set EQT_ON=bitand(EQT_ON,16)+? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("stn")) {
			// if (attrValue.equals("0")) { //0 means running
			// attrValue = "0"; //0 represents "stop" in GIS
			// }
			// else if (attrValue.equals("1")) { //1 means stopped for maint
			// attrValue = "5"; //5 represents "stopped for maint" in GIS
			// }
			int attrValueInt = Integer.parseInt(attrValue);
			// MTAN to ensure that 1 digit is saved to DB. Input value is always
			// 1 or 0 from
			// EMAS log file
			// uquery = "update gisdbo.GIS_PMCS_VENT_FAN set
			// EQT_ON=bitand(EQT_ON,15)+?
			// where EQT_ID=?";
			// flag = updateInt_RT_ATTR(uquery, attrValueInt * 16, equipId,
			// OPECon, HISCon);

			uquery = "update gisdbo.GIS_PMCS_VENT_FAN set EQT_ON=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, attrValueInt, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("stm")) {
			// 20150507: Added for the AI026
			int attrValueInt = Integer.parseInt(attrValue);
			uquery = "update gisdbo.GIS_PMCS_VENT_FAN set STM=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, attrValueInt, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dst") || attrType.equals("dso")
				|| attrType.equals("dsr") || attrType.equals("dsc")
				|| attrType.equals("dsb") || attrType.equals("dsz")) { // DST,
																		// DSO,
																		// DSR,
																		// DSC,
																		// DSB
																		// or
			// DSH---------------------tri
			// ok
			uquery = "update gisdbo.GIS_PMCS_VENT_FAN set " + attrType
					+ "=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else if (attrType.equals("dsh")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_FAN set DAH=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processFPE(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_FANPANELEMGCY set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("dsp")) { // DSP
			uquery = "update gisdbo.GIS_PMCS_VENT_FANPANELEMGCY set DSP=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processFPP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_FANPANELPOWER set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("sts")) { // STS
			uquery = "update gisdbo.GIS_PMCS_VENT_FANPANELPOWER set EQT_ON=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processTSF(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_SECTION set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stv")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_SECTION set VLEVEL=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
			// added May 13, 2004, Chen Gang, for the ventilation section listed
			// below,
			// set the ventilcation box it belongs to as the same value
			if (equipId.equals("axtsf_ts02")) {
				processTBF(attrType, attrValue, "axtbf_tb01", OPECon, HISCon);
			} else if (equipId.equals("axtsf_ts05")) {
				processTBF(attrType, attrValue, "axtbf_tb02", OPECon, HISCon);
			} else if (equipId.equals("axtsf_ts09")) {
				processTBF(attrType, attrValue, "axtbf_tb03", OPECon, HISCon);
			} else if (equipId.equals("axtsf_ts13")) {
				processTBF(attrType, attrValue, "axtbf_tb04", OPECon, HISCon);
			}
			// End of added May 13, 2004, Chen Gang
		} else if (attrType.equals("dss")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_SECTION set DSS=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processTBF(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_LEVEL set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
		} else if (attrType.equals("stv")) {
			uquery = "update gisdbo.GIS_PMCS_VENT_LEVEL set VLEVEL=? where EQT_ID=?";
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dss")) { // DSS
			if (attrValue.equals("0")) {
				uquery = "update gisdbo.GIS_PMCS_VENT_LEVEL set DSS=?,ALARM=0 where EQT_ID=?";
			} else {
				uquery = "update gisdbo.GIS_PMCS_VENT_LEVEL set DSS=?,ALARM=1 where EQT_ID=?";
			}
			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
		}
		return flag;
	}

	private static boolean processPTZ(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			String uquery = "update gisdbo.GIS_PTZ_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

			KPEEqtHandling.EMAS_Camera_OPE_Status(equipId, attrValue);

		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processSOS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope") || attrType.equals("dsa")
				|| attrType.equals("dsc") || attrType.equals("dsl")
				|| attrType.equals("stt")) {
			if (attrType.equals("ope")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set STATUS=? where EQT_ID=?";
			} else if (attrType.equals("dsa")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set DSA=? where EQT_ID=?";
			} else if (attrType.equals("dsc")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set DSC=? where EQT_ID=?";
			} else if (attrType.equals("dsl")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set DSL=? where EQT_ID=?";
			} else if (attrType.equals("stt")) {
				uquery = "update gisdbo.GIS_SOS_ATTR set OFFHOOK=? where EQT_ID=?";
			}

			flag = updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue),
					equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processLUS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = null;
		boolean flag = true;
		if (attrType.equals("ope")) {
			uquery = "update gisdbo.GIS_TUN_LUS_ATTR set STATUS=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stg")) { // STG
			// update operational database
			uquery = "update gisdbo.GIS_TUN_LUS_ATTR set GRAPHIC_CODE=? where EQT_ID=?";
			flag = updateString_RT_ATTR(uquery, attrValue, equipId, OPECon,
					HISCon);

			if (flag) { // add to equip status buffer
				IP_VMSMsg_Buffer.addLUSPicCode(equipId, attrValue);

			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processVMS(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) throws SQLException {
		boolean flag = true;
		String uquery = null;
		if (attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				final String query = "select LINE1||LINE1A||LINE2||LINE2A from gisdbo.GIS_VMS_ATTR where EQT_ID=?";
				if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
					flag = processVMS_OPE("4", equipId, OPECon, HISCon);
				} else {
					flag = processVMS_OPE(attrValue, equipId, OPECon, HISCon);
				}
			} // !=2
			else {
				flag = processVMS_OPE(attrValue, equipId, OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

			KPEEqtHandling.EMAS_VMS_OPE_Status(equipId, attrValue);

		} else if (attrType.equals("stl") || attrType.equals("stg")
				|| attrType.equals("sst") || attrType.equals("stf")) {
			if (attrType.equals("stl")) {
				flag = processVMS_STL(attrValue, equipId, OPECon, HISCon);
			} else if (attrType.equals("stg")) {
				IP_VMSMsg_Buffer.addTIDPicCode(equipId, attrValue);
				flag = processVMS_STG(attrValue, equipId, OPECon, HISCon);

				KPEEqtHandling.EMAS_TID_Graphics(equipId, attrValue);
				vmsMessageChangedEqtId.put(equipId, "VMS");
			} else if (attrType.equals("sst")) {
				// update operational database
				String[] lines = processTwoPages_TwoLines(attrValue);

				if (!attrValue.equals(",")) {
					// get stauts field from table gisdbo.GIS_VMS_ATTR
					String status = getStatus(
							"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
							equipId, OPECon, HISCon);
					if (status.equals("2")) {
						// update table gisdbo.GIS_VMS_ATTR, set status=4
						flag = processVMS_OPE("4", equipId, OPECon, HISCon);
					}
				} else {
					// get stauts field from table gisdbo.GIS_VMS_ATTR
					String status = getStatus(
							"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
							equipId, OPECon, HISCon);
					if (status.equals("4")) {
						// update table gisdbo.GIS_VMS_ATTR, set status=4
						flag = processVMS_OPE("2", equipId, OPECon, HISCon);
					}
				}
				uquery = "update gisdbo.GIS_VMS_ATTR set LINE1=?,LINE1A=?,LINE2=?,LINE2A=? where EQT_ID=?";
				flag = update_GIS_VMS_ATTR_LINE(uquery, lines, equipId, OPECon,
						HISCon);

				if (flag) { // added to equip status buffer
					IP_VMSMsg_Buffer.addTIDText(equipId, attrValue);

				}
				if (!init && GlobalVars.isPlatformMode()) {
					boolean flag1 = CorbaClientDEM.OD_EMAS_VMS_Message(equipId,
							attrType, attrValue);
					flag = flag && flag1;
				}
				lines = null;

				KPEEqtHandling.EMAS_TID_Text(equipId, attrValue);
				vmsMessageChangedEqtId.put(equipId, "VMS");
			} else if (attrType.equals("stf")) {
				flag = processVMS_STF(attrValue, equipId, OPECon, HISCon);
				if (flag) {
					IP_VMSMsg_Buffer.addTIDFlashingMode(equipId, attrValue);
				}
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp") || attrType.equals("ds1")
				|| attrType.equals("ds2")) { // DSP, DS1 or
												// DS2------------------------tri
												// ok
			flag = processVMS_DS(attrValue, attrType, equipId, OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processASI(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				int graphicCode = readGraphicGode(OPECon, equipId);
				if (graphicCode != 0) {
					attrValue = "4";
				}
			}
			flag = processVMS_OPE(attrValue, equipId, OPECon, HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

			KPEEqtHandling.EMAS_VMS_OPE_Status(equipId, attrValue);

		} else if (attrType.equals("dsp")) {
			flag = processVMS_DS(attrValue, attrType, equipId, OPECon, HISCon);
		} else if (attrType.equals("stg") || attrType.equals("stf")
				|| attrType.equals("stl")) {
			if (attrType.equals("stg")) {
				if (attrValue.equals("0")) {
					String ope = getOpeStatus(OPECon, equipId);
					if (ope.equals("4")) {
						setOpeStatus(OPECon, "2", equipId);
					}
				} else {
					String ope = getOpeStatus(OPECon, equipId);
					if (ope.equals("2")) {
						setOpeStatus(OPECon, "4", equipId);
					}
				}
				IP_VMSMsg_Buffer.addTSDPicCode(equipId, attrValue);
				flag = processVMS_STG(attrValue, equipId, OPECon, HISCon);

				KPEEqtHandling.EMAS_ASI_Graphics(equipId, attrValue);

			} else if (attrType.equals("stf")) {
				flag = processVMS_STF(attrValue, equipId, OPECon, HISCon);
				if (flag) {
					IP_VMSMsg_Buffer.addTSDFlashingMode(equipId, attrValue);
				}
			} else if (attrType.equals("stl")) { // STL
				flag = processVMS_STL(attrValue, equipId, OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processTED(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) throws SQLException {
		boolean flag = true;
		String uquery = null;
		if (attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				final String query = "select LINE1||LINE1A||LINE2||LINE2A||LINE3||LINE3A from gisdbo.GIS_VMS_ATTR where EQT_ID=?";
				if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
					flag = processBothVMS_OPE("4", equipId, OPECon, HISCon);
				} else {
					flag = processBothVMS_OPE(attrValue, equipId, OPECon,
							HISCon);
				}
			} else {
				flag = processBothVMS_OPE(attrValue, equipId, OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stl") || attrType.equals("sst")) {
			if (attrType.equals("stl")) {
				flag = processBothVMS_STL(attrValue, equipId, OPECon, HISCon);
			} else if (attrType.equals("sst")) {
				// update operational database
				String[] lines = processTwoPages_ThreeLines(attrValue);

				if (!attrValue.equals(",,")) {
					// get stauts field from table gisdbo.GIS_VMS_ATTR
					String status = getStatus(
							"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
							equipId, OPECon, HISCon);
					if (status.equals("2")) {
						// update table gisdbo.GIS_VMS_ATTR and
						// gisdbo.GIS_TUN_VMS_ATTR, set status=4
						flag = processBothVMS_OPE("4", equipId, OPECon, HISCon);
					}
				} else {
					// get stauts field from table gisdbo.GIS_VMS_ATTR
					String status = getStatus(
							"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
							equipId, OPECon, HISCon);
					if (status.equals("4")) {
						// update table gisdbo.GIS_VMS_ATTR and
						// gisdbo.GIS_TUN_VMS_ATTR, set status=4
						flag = processBothVMS_OPE("2", equipId, OPECon, HISCon);
					}
				}
				uquery = "set LINE1=?,LINE1A=?,LINE2=?,LINE2A=?,LINE3=?,LINE3A=? where EQT_ID=?";
				flag = updateBoth_GIS_VMS_ATTR_LINE(uquery, lines, equipId,
						OPECon, HISCon);

				if (flag) { // add to equip status buffer
					IP_VMSMsg_Buffer.addTEDText(equipId, attrValue);

				}
				if (!init && GlobalVars.isPlatformMode()) {
					boolean flag1 = CorbaClientDEM.OD_EMAS_VMS_Message(equipId,
							attrType, attrValue);
					flag = flag && flag1;
				}

				vmsMessageChangedEqtId.put(equipId, "TED");
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3")) { // DS1, DS2, or DS3
			flag = processBothVMS_DS(attrValue, attrType, equipId, OPECon,
					HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processTMD(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) throws SQLException {
		boolean flag = true;
		String temp = null;
		if (attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				final String query = "select LINE1||LINE1A||LINE2||LINE2A from gisdbo.GIS_VMS_ATTR where EQT_ID=?";
				if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
					flag = processBothVMS_OPE("4", equipId, OPECon, HISCon);
				} else {
					flag = processBothVMS_OPE(attrValue, equipId, OPECon,
							HISCon);
				}
			} else {
				flag = processBothVMS_OPE(attrValue, equipId, OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stl") || attrType.equals("stg")
				|| attrType.equals("sst") || attrType.equals("stf")) {
			if (attrType.equals("stl")) {
				flag = processBothVMS_STL(attrValue, equipId, OPECon, HISCon);
			} else if (attrType.equals("stg")) {
				IP_VMSMsg_Buffer.addTMDPicCode(equipId, attrValue);
				flag = processBothVMS_STG(attrValue, equipId, OPECon, HISCon);
				vmsMessageChangedEqtId.put(equipId, "TMD");
			} else if (attrType.equals("sst")) {
				String[] lines = processTwoPages_TwoLines(attrValue);

				if (!attrValue.equals(",")) {
					// get stauts field from table gisdbo.GIS_VMS_ATTR
					String status = getStatus(
							"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
							equipId, OPECon, HISCon);
					if (status.equals("2")) {
						// update table gisdbo.GIS_VMS_ATTR and
						// gisdbo.GIS_TUN_VMS_ATTR, set status=4
						flag = processBothVMS_OPE("4", equipId, OPECon, HISCon);
					}
				} else {
					// get stauts field from table gisdbo.GIS_VMS_ATTR
					String status = getStatus(
							"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
							equipId, OPECon, HISCon);
					if (status.equals("4")) {
						// update table gisdbo.GIS_VMS_ATTR and
						// gisdbo.GIS_TUN_VMS_ATTR, set status=4
						flag = processBothVMS_OPE("2", equipId, OPECon, HISCon);
					}
				}
				temp = "set LINE1=?,LINE1A=?,LINE2=?,LINE2A=? where EQT_ID=?";
				flag = updateBoth_GIS_VMS_ATTR_LINE(temp, lines, equipId,
						OPECon, HISCon);

				if (flag) { // add to equip status buffer
					IP_VMSMsg_Buffer.addTMDText(equipId, attrValue);

				}
				if (!init && GlobalVars.isPlatformMode()) {
					boolean flag1 = CorbaClientDEM.OD_EMAS_VMS_Message(equipId,
							attrType, attrValue);
					flag = flag && flag1;
				}
				vmsMessageChangedEqtId.put(equipId, "TMD");
			} else if (attrType.equals("stf")) {
				flag = processBothVMS_STF(attrValue, equipId, OPECon, HISCon);
				if (flag) {
					IP_VMSMsg_Buffer.addTMDFlashingMode(equipId, attrValue);
				}
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsp") || attrType.equals("ds1")
				|| attrType.equals("ds2")) { // DSP, DS1 or DS2
			flag = processBothVMS_DS(attrValue, attrType, equipId, OPECon,
					HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	/**
	 * 
	 * @param attrType
	 * @param attrValue
	 * @param equipId
	 * @param OPECon
	 * @param HISCon
	 * @param init
	 * @param vmsMessageChangedEqtId
	 * @return
	 * @throws SQLException
	 * 
	 *             handle the TTD Equipment msg Yang xiaobo modified 01/08/2006
	 */
	private static boolean processTTD(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) throws SQLException {
		attrValue = attrValue.trim();
		boolean flag = true;
		String temp = null;
		final String query = "select LINE1||LINE1A||LINE1B from gisdbo.GIS_VMS_ATTR where EQT_ID=?";

		if (attrType.equals("ope")) {
			if (equipId.indexOf("aattd_v1") != -1) { // equipment in tunnel
				if (attrValue.equals("2")) {

					// LINE1 LINE1A LINE1B: First, Second, Third line in Page 1
					if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
						flag = processBothVMS_OPE("4", equipId, OPECon, HISCon);
					} else {
						flag = processBothVMS_OPE(attrValue, equipId, OPECon,
								HISCon);
					}
				} else {
					flag = processBothVMS_OPE(attrValue, equipId, OPECon,
							HISCon);
				}
			} else { // equipment is not in tunnel
				if (attrValue.equals("2")) {

					if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
						flag = processVMS_OPE("4", equipId, OPECon, HISCon);
					} else {
						flag = processVMS_OPE(attrValue, equipId, OPECon,
								HISCon);
					}
				} else {
					flag = processVMS_OPE(attrValue, equipId, OPECon, HISCon);
				}
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;

			KPEEqtHandling.EMAS_VMS_OPE_Status(equipId, attrValue);

		} else if (attrType.equals("ssl") || attrType.equals("stf")
				|| attrType.equals("sst") || attrType.equals("stl")) {
			if (attrType.equals("ssl")) {
				// update operational database
				String[] lines = processThreePages_OneLine(attrValue);
				if (equipId.indexOf("aattd_v1") != -1) { // Equipment is in
															// Tunnel
					// if (!attrValue.equals("")) {
					// get stauts field from table gisdbo.GIS_VMS_ATTR

					/* ver 6.27 - bug fix, update message before status */
					temp = "set LINE1=?,LINE1A=?,LINE1B=? where EQT_ID=?";
					flag = updateBoth_GIS_VMS_ATTR_LINE(temp, lines, equipId,
							OPECon, HISCon);
					// ////////////////////////////////////////////////////////////////////////

					// LINE1 LINE1A LINE1B: First, Second, Third line in Page 1
					if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {

						String status = getStatus(
								"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
								equipId, OPECon, HISCon);
						if (status.equals("2")) {
							// update tables gisdbo.GIS_VMS_ATTR and
							// gisdbo.GIS_TUN_VMS_ATTR set status=4

							// flag = processBothVMS_OPE("4", equipId, OPECon,
							// HISCon); /*ver 6.27 - bug fix, update message
							// before status, remove flag*/
							processBothVMS_OPE("4", equipId, OPECon, HISCon);
						}
					} else {
						// get stauts field from table gisdbo.GIS_VMS_ATTR
						String status = getStatus(
								"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
								equipId, OPECon, HISCon);
						if (status.equals("4")) {
							// update tables gisdbo.GIS_VMS_ATTR and
							// gisdbo.GIS_TUN_VMS_ATTR set status=4
							// flag = processBothVMS_OPE("2", equipId, OPECon,
							// HISCon); /*ver 6.27 - bug fix, update message
							// before status, remove flag*/
							processBothVMS_OPE("2", equipId, OPECon, HISCon);
						}
					}

					/* ver 6.27 - shift up , bug fix */
					// temp = "set LINE1=?,LINE1A=?,LINE1B=? where EQT_ID=?";
					// flag = updateBoth_GIS_VMS_ATTR_LINE(temp, lines, equipId,
					// OPECon, HISCon);
					// //////////////////////////////////////////////////////////////////////////

					if (flag) { // add to equip status buffer
						IP_VMSMsg_Buffer.addTTDText(equipId, attrValue);
					}
				} else { // Equipment is not in Tunnel
					// if (!attrValue.equals("")) {
					// get stauts field from table gisdbo.GIS_VMS_ATTR

					/* ver 6.27 - bug fix, update message before status */
					temp = "update gisdbo.GIS_VMS_ATTR set LINE1=?,LINE1A=?,LINE1B=? where EQT_ID=?";
					flag = update_GIS_VMS_ATTR_LINE(temp, lines, equipId,
							OPECon, HISCon);
					// /////////////////////////////////////////////////////////////////////////////

					// LINE1 LINE1A LINE1B: First, Second, Third line in Page 1
					if (!isLinesEmpty(query, equipId, OPECon, HISCon)) {
						String status = getStatus(
								"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
								equipId, OPECon, HISCon);
						if (status.equals("2")) {
							// update table gisdbo.GIS_VMS_ATTR, set status=4
							// flag = processVMS_OPE("4", equipId, OPECon,
							// HISCon);/*ver 6.27 - bug fix, update message
							// before status*/
							processVMS_OPE("4", equipId, OPECon, HISCon);
						}
					} else {
						// get stauts field from table gisdbo.GIS_VMS_ATTR
						String status = getStatus(
								"select STATUS from gisdbo.GIS_VMS_ATTR where EQT_ID=?",
								equipId, OPECon, HISCon);
						if (status.equals("4")) {
							// update table gisdbo.GIS_VMS_ATTR, set status=4
							// flag = processVMS_OPE("2", equipId, OPECon,
							// HISCon);/*ver 6.27 - bug fix, update message
							// before status*/
							processVMS_OPE("2", equipId, OPECon, HISCon);
						}
					}

					/* ver 6.27 - bug fix, update message before status */
					// temp =
					// "update gisdbo.GIS_VMS_ATTR set LINE1=?,LINE1A=?,LINE1B=? where EQT_ID=?";
					// flag = update_GIS_VMS_ATTR_LINE(temp, lines, equipId,
					// OPECon, HISCon);
					// //////////////////////////////////////////////////////////////////////////////

					if (flag) { // add to equip status buffer
						IP_VMSMsg_Buffer.addTTDText(equipId, attrValue);
					}
				}
				if (!init && GlobalVars.isPlatformMode()) {
					boolean flag1 = CorbaClientDEM.OD_EMAS_VMS_Message(equipId,
							attrType, attrValue);
					flag = flag && flag1;
				}
				KPEEqtHandling.EMAS_TTD_Text(equipId, attrValue);
				vmsMessageChangedEqtId.put(equipId, "TTD");
			} else if (attrType.equals("stf")) {
				if (equipId.indexOf("aattd_v1") != -1) {
					flag = processBothVMS_STF(attrValue, equipId, OPECon,
							HISCon);
				} else {
					flag = processVMS_STF(attrValue, equipId, OPECon, HISCon);
				}

				if (flag) {
					IP_VMSMsg_Buffer.addTTDFlashingMode(equipId, attrValue);

				}
			} else if (attrType.equals("sst")) {
				String[] lines = TTDThresholdHandling
						.parseSSTValueToStrings(attrValue);
				if (equipId.indexOf("aattd_v1") != -1) {
					temp = "set DEST1=?,TIME1=?,DEST1A=?,TIME1A=?,DEST2=?,TIME2=?,DEST2A=?,"
							+ "TIME2A=?,DEST3=?,TIME3=?,DEST3A=?,TIME3A=? where EQT_ID=?";
					flag = updateBoth_GIS_VMS_ATTR_LINE(temp, lines, equipId,
							OPECon, HISCon);
				} else {
					temp = "update gisdbo.GIS_VMS_ATTR set DEST1=?,TIME1=?,DEST1A=?,TIME1A=?,"
							+ "DEST2=?,TIME2=?,DEST2A=?,TIME2A=?,DEST3=?,TIME3=?,DEST3A=?,TIME3A=? where EQT_ID=?";
					flag = update_GIS_VMS_ATTR_LINE(temp, lines, equipId,
							OPECon, HISCon);
				}

				KPEEqtHandling.EMAS_TTD_TravelTime(equipId, attrValue);
				vmsMessageChangedEqtId.put(equipId, "TTD");
			} else if (attrType.equals("stl")) {
				if (equipId.indexOf("aattd_v1") != -1) {
					flag = processBothVMS_STL(attrValue, equipId, OPECon,
							HISCon);
				} else {
					flag = processVMS_STL(attrValue, equipId, OPECon, HISCon);
				}
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("ds1") || attrType.equals("ds2")
				|| attrType.equals("ds3") || attrType.equals("ds4")) { // DS1,
																		// DS2
																		// or
																		// DS3
			if (equipId.indexOf("aattd_v1") != -1) {
				flag = processBothVMS_DS(attrValue, attrType, equipId, OPECon,
						HISCon);
			} else {
				flag = processVMS_DS(attrValue, attrType, equipId, OPECon,
						HISCon);
			}
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processVMS_OPE(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		String uquery = "update gisdbo.GIS_VMS_ATTR set STATUS=? where EQT_ID=?";
		return updateString_RT_ATTR(uquery, attrValue, equipId, OPECon, HISCon);
	}

	private static boolean processBothVMS_OPE(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		log.info("Update Vms Ope Equip=" + equipId + " value=" + attrValue);
		String uquery = "set STATUS=? where EQT_ID=?";
		return updateBothString_GIS_VMS_ATTR(uquery, attrValue, equipId,
				OPECon, HISCon);
	}

	private static boolean processVMS_STL(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		String uquery = "update gisdbo.GIS_VMS_ATTR set BRIGHTNESS=? where EQT_ID=?";
		return updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue), equipId,
				OPECon, HISCon);
	}

	private static boolean processBothVMS_STL(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) { // for
													// TID,
													// TED,
													// TMD
													// and
													// TTD
		String uquery = "set BRIGHTNESS=? where EQT_ID=?";
		return updateBothInt_GIS_VMS_ATTR(uquery, Integer.parseInt(attrValue),
				equipId, OPECon, HISCon);
	}

	private static boolean processVMS_STG(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		final String uquery = "update gisdbo.GIS_VMS_ATTR set GRAPHIC_CODE=? where EQT_ID=?";
		return updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue), equipId,
				OPECon, HISCon);
	}

	private static boolean processBothVMS_STG(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		String uquery = "set GRAPHIC_CODE=? where EQT_ID=?";
		return updateBothInt_GIS_VMS_ATTR(uquery, Integer.parseInt(attrValue),
				equipId, OPECon, HISCon);
	}

	private static boolean processVMS_STF(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		String uquery = "update gisdbo.GIS_VMS_ATTR set FLASHING_MODE=? where EQT_ID=?";
		return updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue), equipId,
				OPECon, HISCon);
	}

	private static boolean processBothVMS_STF(String attrValue, String equipId,
			Connection OPECon, Connection HISCon) {
		String uquery = "set FLASHING_MODE=? where EQT_ID=?";
		return updateBothInt_GIS_VMS_ATTR(uquery, Integer.parseInt(attrValue),
				equipId, OPECon, HISCon);
	}

	private static boolean processVMS_DS(String attrValue, String attrType,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = "update gisdbo.GIS_VMS_ATTR set " + attrType
				+ "=? where EQT_ID=?";
		return updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue), equipId,
				OPECon, HISCon);
	}

	private static boolean processBothVMS_DS(String attrValue, String attrType,
			String equipId, Connection OPECon, Connection HISCon) {
		String uquery = "set " + attrType + "=? where EQT_ID=?";
		return updateBothInt_GIS_VMS_ATTR(uquery, Integer.parseInt(attrValue),
				equipId, OPECon, HISCon);
	}

	private static boolean processBothVMS_ATTR(String attrValue,
			String attrType, String equipId, Connection OPECon,
			Connection HISCon) {
		String uquery = "set " + attrType + "=? where EQT_ID=?";
		return updateBothInt_GIS_VMS_ATTR(uquery, Integer.parseInt(attrValue),
				equipId, OPECon, HISCon);
	}

	private static String[] processThreePages_OneLine(String attrValue) {
		String[] lines = new String[3];
		for (int i = 0; i < lines.length; i++) {
			lines[i] = " ";

		}
		if ("".equals(attrValue.trim())) {
			return lines;
		}

		try {
			int i = 0;
			StringTokenizer st = new StringTokenizer(attrValue, "/");
			i = 0;
			while (st.hasMoreTokens()) {
				lines[i++] = st.nextToken();
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
		for (int i = 0; i < lines.length; i++) {
			if (lines[i].equals("")) {
				lines[i] = " ";
			}
		}
		return lines;
	}

	private static String[] processTwoPages_TwoLines(String attrValue) { // 2
																			// lines
																			// 2
																			// pages
		int i = 0, index = -1;
		StringTokenizer st = null;
		String[] lines = new String[4];
		String temp = null;
		try {
			for (i = 0; i < 4; i++) {
				lines[i] = " ";
			}
			if (attrValue.equals("")) {
				return lines;
			}
			i = 0;
			if (attrValue.startsWith(",")) {
				i = 2;
			}
			st = new StringTokenizer(attrValue, ",");
			while (st.hasMoreTokens()) {
				temp = st.nextToken();
				index = temp.indexOf("/");
				if (index != -1) {
					lines[i++] = temp.substring(0, index);
					lines[i++] = temp.substring(index + 1);
				} else {
					lines[i++] = temp;
					lines[i++] = " ";
				}
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}

		for (i = 0; i < lines.length; i++) {
			if (lines[i].equals("")) {
				lines[i] = " ";
			}
		}
		return lines;
	}

	private static String[] processTwoPages_ThreeLines(String attrValue) { // 3
																			// lines
																			// 2
																			// pages
		int i = 0, index = -1, index1 = -1;
		String[] lines = new String[6];
		String temp = null, p = null;

		temp = attrValue;
		try {
			for (i = 0; i < 6; i++) {
				lines[i] = " ";
			}
			if (attrValue.equals("")) {
				return lines;
			}
			i = 0;
			// process the three lines
			for (int j = 0; j < 3; j++) {
				index1 = temp.indexOf(",");
				if (index1 == 0) { // start with ","
					i = (j + 1) * 2;
				} else {
					if (index1 == -1) {
						p = temp;
					} else {
						p = temp.substring(0, index1);
					}
					if (!p.equals("")) {
						index = p.indexOf("/");
						if (index != -1) {
							lines[i++] = p.substring(0, index);
							lines[i++] = p.substring(index + 1);
						} else {
							lines[i++] = p;
							lines[i++] = " ";
						}
					}
				}
				if (j != 2) {
					temp = temp.substring(index1 + 1);
				}
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
		for (i = 0; i < lines.length; i++) {
			if (lines[i].equals("")) {
				lines[i] = " ";
			}
		}
		return lines;
	}

	// private static String[] processTravelTime(String attrValue) { //3 lines 2
	// pages
	// int i = 0, index = -1, index1 = -1;
	// StringTokenizer st = null, st1 = null;
	// String[] lines = new String[12];
	// String p = null, temp = null;
	//
	// temp = attrValue;
	// try {
	// for (i = 0; i < lines.length; i++) {
	// lines[i] = " ";
	// }
	// if (attrValue.equals("")) {
	// return lines;
	// }
	// if (attrValue.startsWith(",") && attrValue.endsWith(",") &&
	// (attrValue.substring(1, attrValue.length() - 1)).trim().equals("")) {
	// return lines;
	// }
	// i = 0;
	// //process the three lines
	// for (int j = 0; j < 3; j++) {
	// index1 = temp.indexOf(",");
	// if (index1 == 0) { //start with ","
	// i = (j + 1) * 4;
	// }
	// else {
	// if (index1 == -1) {
	// p = temp;
	// }
	// else {
	// p = temp.substring(0, index1);
	// }
	// if (!p.equals("")) {
	// index = p.indexOf("/");
	// if (index != -1) {
	// st1 = new StringTokenizer(p.substring(0, index), " ");
	// lines[i++] = st1.nextToken();
	// lines[i++] = st1.nextToken();
	// st1 = new StringTokenizer(p.substring(index + 1), " ");
	// lines[i++] = st1.nextToken();
	// lines[i++] = st1.nextToken();
	// }
	// else {
	// st1 = new StringTokenizer(p, " ");
	// lines[i++] = st1.nextToken();
	// lines[i++] = st1.nextToken();
	// lines[i++] = " ";
	// lines[i++] = " ";
	// }
	// }
	// }
	// if (j != 2) {
	// temp = temp.substring(index1 + 1);
	// }
	// }
	// }
	// catch (Exception e) {
	// ErrorHandling.MiscError("Parse Travel Time Failed, Attribute Value=" +
	// attrValue, e);
	// }
	// for (i = 0; i < lines.length; i++) {
	// if (lines[i].equals("")) {
	// lines[i] = " ";
	// }
	// }
	// return lines;
	// }

	private static boolean processHVB(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")
				|| attrType.equals("std") || attrType.equals("ste")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("std")) {
				flag = processGIS_PMCS_POWER_EQUIP_STD(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("ste")) {
				flag = processGIS_PMCS_POWER_EQUIP_STE(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsa")) {
			attrType = "daa";
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dsc") || attrType.equals("dsp")
				|| attrType.equals("dst")) { // dsc
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processBCP(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("ope")) {
			flag = processGIS_PMCS_POWER_EQUIP_OPE(attrValue, equipId, OPECon,
					HISCon);
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag & flag1;
		} else if (attrType.equals("stc") || attrType.equals("stk")) {
			if (attrType.equals("stc")) {
				flag = processGIS_PMCS_POWER_EQUIP_STC(attrValue, equipId,
						OPECon, HISCon);
			} else if (attrType.equals("stk")) {
				flag = processGIS_PMCS_POWER_EQUIP_STK(attrValue, equipId,
						OPECon, HISCon);
			}
			boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue,
					OPECon, HISCon);
			flag = flag && flag1;
		} else if (attrType.equals("dsa")) {
			attrType = "daa";
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else if (attrType.equals("dsc")) { // dsc
			flag = processGIS_PMCS_POWER_EQUIP_DS(attrType, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processGIS_PMCS_POWER_EQUIP_OPE(String status,
			String equipId, Connection OPECon, Connection HISCon) {
		String temp = "update gisdbo.GIS_PMCS_POWER_EQUIP set STATUS=? where EQT_ID=?";
		return updateString_RT_ATTR(temp, status, equipId, OPECon, HISCon);
	}

	private static boolean processGIS_PMCS_POWER_EQUIP_STC(String status,
			String equipId, Connection OPECon, Connection HISCon) {
		String temp = "update gisdbo.GIS_PMCS_POWER_EQUIP set CIR_BRK=? where EQT_ID=?";
		return updateInt_RT_ATTR(temp, Integer.parseInt(status), equipId,
				OPECon, HISCon);
	}

	private static boolean processGIS_PMCS_POWER_EQUIP_STK(String status,
			String equipId, Connection OPECon, Connection HISCon) {
		String temp = "update gisdbo.GIS_PMCS_POWER_EQUIP set KEY_SWITCH=? where EQT_ID=?";
		return updateInt_RT_ATTR(temp, Integer.parseInt(status), equipId,
				OPECon, HISCon);
	}

	private static boolean processGIS_PMCS_POWER_EQUIP_STD(String status,
			String equipId, Connection OPECon, Connection HISCon) {
		String temp = "update gisdbo.GIS_PMCS_POWER_EQUIP set DISCONNECTOR=? where EQT_ID=?";
		return updateInt_RT_ATTR(temp, Integer.parseInt(status), equipId,
				OPECon, HISCon);
	}

	private static boolean processGIS_PMCS_POWER_EQUIP_STE(String status,
			String equipId, Connection OPECon, Connection HISCon) {
		String temp = "update gisdbo.GIS_PMCS_POWER_EQUIP set EARTH_SWITCH=? where EQT_ID=?";
		return updateInt_RT_ATTR(temp, Integer.parseInt(status), equipId,
				OPECon, HISCon);
	}

	private static boolean processGIS_PMCS_POWER_EQUIP_DS(String attrType,
			String attrValue, String equipId, Connection OPECon,
			Connection HISCon) {
		String uquery = "update gisdbo.GIS_PMCS_POWER_EQUIP set " + attrType
				+ "=? where EQT_ID=?";
		return updateInt_RT_ATTR(uquery, Integer.parseInt(attrValue), equipId,
				OPECon, HISCon);
	}

	private static String getLightingStatus(String attrValue) {
		String temp = null;
		switch (Integer.parseInt(attrValue)) {
		case 0:
			temp = "Night";
			break;
		case 1:
			temp = "Dusk/Dawn";
			break;
		case 2:
			temp = "Overcast";
			break;
		case 3:
			temp = "Cloudy";
			break;
		case 4:
			temp = "Bright";
			break;
		case 5:
			temp = "Sunny";
			break;
		default:
			temp = "Unknow";
			break;
		}
		return temp;
	}

	private static boolean processSTG(String attrType, String attrValue,
			String equipId, Connection OPECon, Connection HISCon) {
		// added by Chen Gang, Sep. 13, 2003
		boolean flag1 = insert_HIST_ATTR(equipId, attrType, attrValue, OPECon,
				HISCon);
		if (attrType.equals("sac")) { // to update sac field of table
										// dbo.strategy_class_attr
			try {
				byte sac = Byte.parseByte(attrValue);
				if (sac == 0 || sac == 1) {
					update(equipId, sac, OPECon, HISCon);
				} else {
					throw new Exception("Wrong sac Value");
				}
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				flag1 = false;
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
				flag1 = false;
			}
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag1;
	}

	private static boolean processFLS_MAT(String attrType, String attrValue,
			String equipId, long detDate, Connection OPECon, Connection HISCon) {
		boolean flag = true;
		if (attrType.equals("dsc")) {
			flag = saveTo_GIS_SYS_HEALTH_CONN(detDate, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processMAC_TAC_HOR(String attrType,
			String attrValue, String equipId, long detDate, Connection OPECon,
			Connection HISCon) {
		boolean flag = true;
		String class_id = GlobalVars.getClassID(equipId);
		if (class_id.equals("tac") && attrType.equals("ste")) {
			// UMHAlarmHandling.EMASTacStatus(equipId,attrValue,detDate);//Nov.
			// 28, 2004, Chen Gang, add for UMH
			if (attrValue.equals("0")) {
				attrValue = "1";
			} else if (attrValue.equals("1")) {
				attrValue = "0";
			}
			flag = saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);
		} else if (class_id.equals("mac") && attrType.equals("stc")) {
			// From Steria, Jan.29, 2004 Set jet fan to 0 (stopped) if receiving
			// stn "1" (clear of maintenance)--Chen Gang
			if (attrValue.equals("0")) {
				attrValue = "1";
			} else if (attrValue.equals("1")) {
				attrValue = "0";
			}
			flag = saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);
		}

		else if (class_id.equals("ims") && attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				attrValue = "0";
			} else {
				attrValue = "1";
			}
			flag = saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);
		}

		else if (class_id.equals("hor") && attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				attrValue = "0";
			} else {
				attrValue = "1";
			}
			flag = saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);
		}

		else if (class_id.equals("efw") && attrType.equals("ope")) {
			if (attrValue.equals("2")) {
				attrValue = "0";
			} else {
				attrValue = "1";
			}
			flag = saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);

		} else if (class_id.equals("mac") && attrType.equals("stl")) {
			insert_HIST_ATTR(equipId, attrType, attrValue, OPECon, HISCon);
		}
		/* ver 6.27 - New FELS attribute,"dsm", fels node, and dsc is fels link */
		else if (attrType.equals("dsm"))// ver 6.27 - new fels class
		{
			flag = saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);
		}

		else {
			return invalidType(attrType, attrValue, equipId);
		}
		return flag;
	}

	private static boolean processAPP(String attrType, String attrValue,
			String equipId, long detDate, Connection OPECon, Connection HISCon) {
		if (attrType.equals("ste")) { // only valide attr type is "ste"
			// UMHAlarmHandling.EMASAppStatus(equipId,attrValue,detDate);//Nov.
			// 28,
			// 2004, add for UMH, Chen Gang
			if (attrValue.equals("0")) { // not running
				attrValue = "1";
				APHandling.APManual(equipId, (short) 0);
			} else if (attrValue.equals("1")) { // running
				attrValue = "0";
				APHandling.APManual(equipId, (short) 1);
			} else {
				return invalidType(attrType, attrValue, equipId);
			}

			return saveTo_GIS_SYS_HEALTH_NODE(detDate, attrValue, equipId,
					OPECon, HISCon);
		} else {
			return invalidType(attrType, attrValue, equipId);
		}
	}

	private static boolean invalidType(String attrType, String attrValue,
			String equipId) {
		StringBuffer sb = new StringBuffer();
		sb.append("RTAttribute_UpdateDB, Not Valid Type, Attr Type=");
		sb.append(attrType);
		sb.append(",Attr Value=");
		sb.append(attrValue);
		sb.append(",Equip ID=");
		sb.append(equipId);
		log.debug(sb.toString());
		return false;
	}

	private static boolean saveTo_GIS_SYS_HEALTH_NODE(long detectionTime,
			String status, String equipmentId, Connection OPECon,
			Connection HISCon) {
		String iquery = "insert into dbo.HIST_HEALTH_STATUS (SYS_ID,DOWN_TIME,UP_TIME) values (?,?,?)";
		PreparedStatement ps = null;
		Timestamp downTime = null;
		boolean flag = false;

		if (Integer.parseInt(status) == DB_Health_Status.STATUS_GOOD) { // need
																		// to
																		// write
																		// to
																		// historical
																		// database
			// get the down time first
			downTime = getNodeDownTime(detectionTime, status, equipmentId,
					OPECon, HISCon);
		}

		updateGIS_SYS_HEALTH_NODE(detectionTime, status, equipmentId, OPECon,
				HISCon);

		if (Integer.parseInt(status) == DB_Health_Status.STATUS_GOOD
				&& downTime != null) { // neet to write to
										// historical database
			try {
				ps = HISCon.prepareStatement(iquery);
				ps.setString(1, equipmentId);
				ps.setTimestamp(2, downTime);
				ps.setTimestamp(3, new Timestamp(detectionTime));
				ps.executeUpdate();
				flag = true;
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				flag = false;
			} finally {
				DB_Connection.close(ps);
			}
		}
		return flag;
	}

	private static Timestamp getNodeDownTime(long detectionTime, String status,
			String equipmentId, Connection OPECon, Connection HISCon) {
		final String query = "select DATE_TIME from gisdbo.GIS_SYS_HEALTH_NODE where SYS_ID=? and STATUS='1'";
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp downTime = null;
		try {
			ps = OPECon.prepareStatement(query);
			ps.setString(1, equipmentId);
			rs = ps.executeQuery();
			if (rs.next()) {
				downTime = GlobalVars.ChangeNull(rs.getTimestamp(1));
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
		return downTime;
	}

	private static void updateGIS_SYS_HEALTH_NODE(long detectionTime,
			String status, String equipmentId, Connection OPECon,
			Connection HISCon) {
		String uquery = "update gisdbo.GIS_SYS_HEALTH_NODE set DATE_TIME=?, STATUS=? where SYS_ID=?";
		PreparedStatement ps = null;

		try {
			// update GIS_SYS_HEALTH_NODE
			ps = OPECon.prepareStatement(uquery);
			ps.setTimestamp(1, new Timestamp(detectionTime));
			ps.setString(2, status);
			ps.setString(3, equipmentId);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
		}
	}

	private static boolean updateString_RT_ATTR(String uquery, String status,
			String equipId, Connection OPECon, Connection HISCon) {
		PreparedStatement ps = null;
		boolean flag = false;
		try {
			ps = OPECon.prepareStatement(uquery);
			ps.setString(1, status);
			ps.setString(2, equipId);
			ps.executeUpdate();
			// DB_Connection.commit(conn);
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps);
		}
		return flag;
	}

	private static boolean saveTo_GIS_SYS_HEALTH_CONN(long detectionTime,
			String status, String equipmentId, Connection OPECon,
			Connection HISCon) {
		String iquery = "insert into dbo.HIST_HEALTH_STATUS (SYS_ID,DOWN_TIME,UP_TIME) values (?,?,?)";
		PreparedStatement ps = null;
		Timestamp downTime = null;
		boolean flag = false;

		if (Integer.parseInt(status) == DB_Health_Status.STATUS_GOOD) { // need
																		// to
																		// write
																		// to
																		// historical
																		// database
			// get the down time first
			downTime = getConnDownTime(equipmentId, OPECon, HISCon);
		}
		updateGIS_SYS_HEALTH_CONN(detectionTime, status, equipmentId, OPECon,
				HISCon);

		try {
			if (Integer.parseInt(status) == DB_Health_Status.STATUS_GOOD
					&& downTime != null) { // neet to write to
											// historical
											// database
				ps = HISCon.prepareStatement(iquery);
				ps.setString(1, equipmentId);
				ps.setTimestamp(2, downTime);
				ps.setTimestamp(3, new Timestamp(detectionTime));
				ps.executeUpdate();
			}
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps);
		}
		return flag;
	}

	private static Timestamp getConnDownTime(String equipmentId,
			Connection OPECon, Connection HISCon) {
		final String query = "select DATE_TIME from gisdbo.GIS_SYS_HEALTH_CONN where CONN_ID=? and STATUS='1'";
		PreparedStatement ps = null;
		ResultSet rsinfo = null;
		Timestamp downTime = null;
		try {
			ps = OPECon.prepareStatement(query);
			ps.setString(1, equipmentId);
			rsinfo = ps.executeQuery();
			if (rsinfo.next()) {
				downTime = GlobalVars.ChangeNull(rsinfo.getTimestamp(1));
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
		}
		return downTime;
	}

	private static void updateGIS_SYS_HEALTH_CONN(long detectionTime,
			String status, String equipmentId, Connection OPECon,
			Connection HISCon) {
		String uquery = "update gisdbo.GIS_SYS_HEALTH_CONN set DATE_TIME=?, STATUS=? where CONN_ID=?";
		// update GIS_SYS_HEALTH_CONN
		PreparedStatement ps = null;
		try {
			ps = OPECon.prepareStatement(uquery);
			ps.setTimestamp(1, new Timestamp(detectionTime));
			ps.setString(2, status);
			ps.setString(3, equipmentId);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(
					"updateGIS_SYS_HEALTH_CONN error, detectionTime= "
							+ detectionTime + ", status=" + status
							+ ", equipmentId=" + equipmentId, e);
		} finally {
			DB_Connection.close(ps);
		}
	}

	private static boolean insert_HIST_ATTR(String equip_id, String attrType,
			String attrValue, Connection OPECon, Connection HISCon) {
		if (RTAttribute_OPE_Buffer.needUpdate(equip_id, attrType, attrValue)) {
			PreparedStatement ps = null;
			boolean flag = false;
			String iquery = "INSERT INTO dbo.HIST_ATTRIBUTE (EQUIP_ID,ATTRIBUTE_TYPE,ATTRIBUTE) values (?,?,?)";
			try {
				ps = HISCon.prepareStatement(iquery);
				ps.setString(1, equip_id);
				ps.setString(2, attrType);
				ps.setString(3, attrValue);
				ps.executeUpdate();
				flag = true;

				// after update success, save the new attr vlaue into buffer
				RTAttribute_OPE_Buffer.saveValue(equip_id, attrType, attrValue);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				flag = false;
			} finally {
				DB_Connection.close(ps);
			}
			return flag;
		} else {
			return true;
		}
	}

	private static boolean updateInt_RT_ATTR(String uquery, int status,
			String equipId, Connection OPECon, Connection HISCon) {
		PreparedStatement ps = null;
		boolean flag = false;
		try {
			ps = OPECon.prepareStatement(uquery);
			ps.setInt(1, status);
			ps.setString(2, equipId);
			ps.executeUpdate();
			// DB_Connection.commit(conn);
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError("Query=" + uquery + ", status=" + status
					+ ", equipId=" + equipId, e);
			flag = false;
		} finally {
			DB_Connection.close(ps);
		}
		return flag;
	}

	private static boolean isLinesEmpty(String query, String equipId,
			Connection OPECon, Connection HISCon) throws SQLException {
		boolean flag = false;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = OPECon.prepareStatement(query);
			ps.setString(1, equipId);
			rs = ps.executeQuery();
			if (rs.next()) {
				String temp = GlobalVars.ChangeNull(rs.getString(1));
				if (temp.trim().equals("")) {
					flag = true;
				} else {
					flag = false;
				}
			} else {
				throw new SQLException("No Recored Found For Eqt ID=" + equipId);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(rs);
		}
		return flag;
	}

	private static String getStatus(String strQuery, String equipId,
			Connection OPECon, Connection HISCon) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String mStatus = "-1";
		try {
			ps = OPECon.prepareStatement(strQuery);
			ps.setString(1, equipId);
			rs = ps.executeQuery();
			if (rs.next()) {
				mStatus = GlobalVars.ChangeNull(rs.getString(1));
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
		return mStatus;
	}

	private static boolean update_GIS_VMS_ATTR_LINE(String uquery,
			String[] lines, String equipId, Connection OPECon, Connection HISCon) {
		PreparedStatement ps = null;
		boolean flag = false;
		try {
			ps = OPECon.prepareStatement(uquery);
			for (int i = 0; i < lines.length; i++) {
				ps.setString(i + 1, lines[i]);
			}
			ps.setString(lines.length + 1, equipId);
			ps.executeUpdate();

			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps);
			lines = null;
		}
		return flag;
	}

	private static boolean updateBoth_GIS_VMS_ATTR_LINE(String uquery,
			String[] lines, String equipId, Connection OPECon, Connection HISCon) {
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		boolean flag = false;
		try {
			ps1 = OPECon.prepareStatement("update gisdbo.GIS_VMS_ATTR "
					+ uquery);
			for (int i = 0; i < lines.length; i++) {
				ps1.setString(i + 1, lines[i]);
			}
			ps1.setString(lines.length + 1, equipId);
			ps1.executeUpdate();

			ps2 = OPECon.prepareStatement("update gisdbo.GIS_TUN_VMS_ATTR "
					+ uquery);
			for (int i = 0; i < lines.length; i++) {
				ps2.setString(i + 1, lines[i]);
			}
			ps2.setString(lines.length + 1, equipId);
			ps2.executeUpdate();
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps1);
			DB_Connection.close(ps2);
			lines = null;
		}
		return flag;
	}

	private static boolean updateBothString_GIS_VMS_ATTR(String uquery,
			String status, String equipId, Connection OPECon, Connection HISCon) {
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		boolean flag = false;
		try {
			ps1 = OPECon.prepareStatement("update gisdbo.GIS_VMS_ATTR "
					+ uquery);
			ps1.setString(1, status);
			ps1.setString(2, equipId);
			ps1.executeUpdate();

			ps2 = OPECon.prepareStatement("update gisdbo.GIS_TUN_VMS_ATTR "
					+ uquery);
			ps2.setString(1, status);
			ps2.setString(2, equipId);
			ps2.executeUpdate();
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps1);
			DB_Connection.close(ps2);
		}
		return flag;
	}

	private static boolean updateBothInt_GIS_VMS_ATTR(String uquery,
			int status, String equipId, Connection OPECon, Connection HISCon) {
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		boolean flag = false;
		try {
			ps1 = OPECon.prepareStatement("update gisdbo.GIS_VMS_ATTR "
					+ uquery);
			ps1.setInt(1, status);
			ps1.setString(2, equipId);
			ps1.executeUpdate();

			ps2 = OPECon.prepareStatement("update gisdbo.GIS_TUN_VMS_ATTR "
					+ uquery);
			ps2.setInt(1, status);
			ps2.setString(2, equipId);
			ps2.executeUpdate();
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps1);
			DB_Connection.close(ps2);
		}
		return flag;
	}

	private static void update(String eqt_id, byte sac, Connection OPECon,
			Connection HISCon) throws SQLException {
		final String sql = "UPDATE dbo.STRATEGY_CLASS_ATTR SET SAC=? WHERE EQT_ID=?";
		PreparedStatement st = null;
		try {
			st = OPECon.prepareStatement(sql);
			int i = 1;
			st.setByte(i++, sac);
			st.setString(i++, eqt_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
		}
	}

	private static int readGraphicGode(Connection OPECon, String eqt_id) {
		final String query = "select GRAPHIC_CODE from gisdbo.GIS_VMS_ATTR where EQT_ID=?";
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = OPECon.prepareStatement(query);
			st.setString(1, eqt_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				throw new SQLException("No Graphic Code Found For Eqt ID="
						+ eqt_id);
			}
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return 0;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
		}
	}

	private static String getOpeStatus(Connection OPECon, String eqt_id) {
		final String sql = "SELECT STATUS FROM gisdbo.GIS_VMS_ATTR WHERE EQT_ID=?";
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = OPECon.prepareStatement(sql);
			st.setString(1, eqt_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getString(1);
			} else {
				throw new SQLException("No Ope Status Found For Eqt ID="
						+ eqt_id);
			}

		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return "";
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
		}
	}

	private static void setOpeStatus(Connection OPECon, String status,
			String eqt_id) {
		final String sql = "UPDATE gisdbo.GIS_VMS_ATTR SET STATUS=? WHERE EQT_ID=?";
		PreparedStatement st = null;
		try {
			st = OPECon.prepareStatement(sql);
			st.setString(1, status);
			st.setString(2, eqt_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(st);
		}
	}

	/**
	 * 
	 * @param OPECon
	 * @param eqt_id
	 * @return Yang xiaobo April 2006
	 */
	private static int getFireAlarmValue(Connection OPECon, String eqt_id) {
		final String sql = "SELECT FIRE_ALARM FROM gisdbo.GIS_PMCS_FIRE_AREA WHERE EQT_ID=?";
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = OPECon.prepareStatement(sql);
			st.setString(1, eqt_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt("FIRE_ALARM");
			} else {
				throw new SQLException("No Fire Alarm Value Found For Eqt ID="
						+ eqt_id);
			}

		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return 0;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
		}
	}

	private static void updatePmcsPowerLine(Connection OPECon, String name,
			String type) {
		final String sql = "UPDATE gisdbo.GIS_PMCS_POWER_LINE SET TYPE=? WHERE NAME=?";
		PreparedStatement st = null;
		try {
			st = OPECon.prepareStatement(sql);
			st.setString(1, type);
			st.setString(2, name);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(st);
		}
	}

	private static void updateSysHealthConnByLa3(Connection OPECon, long detTime) {
		final String[] sqls = {
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F11_L3F21' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F11', 'nmla3_L3F21') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F11_L3F21' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F11', 'nmla3_L3F21') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F21_L3F31' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F21', 'nmla3_L3F31') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F21_L3F31' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F21', 'nmla3_L3F31') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F31_L3CB1' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F31', 'nmla3_L3CB1') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F31_L3CB1' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F31', 'nmla3_L3CB1') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3CB1_L3F41' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3CB1', 'nmla3_L3F41') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3CB1_L3F41' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3CB1', 'nmla3_L3F41') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F41_L3F11' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F41', 'nmla3_L3F11') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F41_L3F11' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F41', 'nmla3_L3F11') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F12_L3F22' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F12', 'nmla3_L3F22') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F12_L3F22' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F12', 'nmla3_L3F22') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F22_L3F32' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F22', 'nmla3_L3F32') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F22_L3F32' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F22', 'nmla3_L3F32') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F32_L3CB2' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F32', 'nmla3_L3CB2') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F32_L3CB2' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F32', 'nmla3_L3CB2') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3CB2_L3F42' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3CB2', 'nmla3_L3F42') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3CB2_L3F42' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3CB2', 'nmla3_L3F42') AND DSR = 0) = 2",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=3 WHERE CONN_ID='con_L3F42_L3F12' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F42', 'nmla3_L3F12') AND DSR = 1) > 0",
				"UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?, STATUS=2 WHERE CONN_ID='con_L3F42_L3F12' AND (select count(*) from gisdbo.GIS_NMS_EQUIP where eqt_id_n in ('nmla3_L3F42', 'nmla3_L3F12') AND DSR = 0) = 2" };
		PreparedStatement st = null;
		try {
			for (String sql : sqls) {
				st = OPECon.prepareStatement(sql);

				st.setTimestamp(1, new Timestamp(detTime));
				int count = st.executeUpdate();
				if (count > 0) {
					log.debug("updateSysHealthConnByLa3, count=" + count
							+ ", sql=" + sql);
				}
				DB_Connection.close(st);
				st = null;
			}

		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(st);
		}
	}
}
