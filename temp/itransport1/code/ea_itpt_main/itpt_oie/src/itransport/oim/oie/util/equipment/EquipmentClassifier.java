package itransport.oim.oie.util.equipment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: EquipmentClassifier
 * </p>
 * <p>
 * Description: Give db table name based on equipID
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 * @see EquipmentHandling
 */

public class EquipmentClassifier {

	private static Logger log = Logger.getLogger(EquipmentClassifier.class);

	public static final String EQT_CATEGORY_ROAD = "ROAD";
	public static final String EQT_CATEGORY_PMCS = "PMCS";

	public static final String EQT_TYPE_SOS = "SOS";
	public static final String EQT_TYPE_VMS = "VMS";
	public static final String EQT_TYPE_TED = "TED";
	public static final String EQT_TYPE_TMD = "TMD";
	public static final String EQT_TYPE_TTD = "TTD";

	public static final String EQT_TYPE_TTD_TUN = "TTD_TUN";
	public static final String EQT_TYPE_TTD_EWAY = "TTD_EWAY";

	public static final String EQT_TYPE_ASI = "ASI";
	public static final String EQT_TYPE_LUS = "LUS";
	public static final String EQT_TYPE_VTR = "VTR";
	public static final String EQT_TYPE_DET = "DET";
	public static final String EQT_TYPE_WCS = "WCS";
	public static final String EQT_TYPE_PTZ = "PTZ";
	public static final String EQT_TYPE_WEB = "WEB"; // version 6.14
	public static final String EQT_TYPE_JFA = "JFA";
	public static final String EQT_TYPE_TSF = "TSF";
	public static final String EQT_TYPE_TBF = "TBF";
	public static final String EQT_TYPE_ANE = "ANE";
	public static final String EQT_TYPE_COE = "COE";
	public static final String EQT_TYPE_COT = "COT";
	public static final String EQT_TYPE_VIS = "VIS";
	public static final String EQT_TYPE_FPP = "FPP";
	public static final String EQT_TYPE_FPE = "FPE";
	public static final String EQT_TYPE_AIR = "AIR";
	public static final String EQT_TYPE_RTP = "RTP";
	public static final String EQT_TYPE_PHO = "PHO";
	public static final String EQT_TYPE_BSW = "BSW";
	public static final String EQT_TYPE_BLG = "BLG";
	public static final String EQT_TYPE_LPA = "LPA";
	public static final String EQT_TYPE_LLN = "LLN";
	public static final String EQT_TYPE_LLS = "LLS";
	public static final String EQT_TYPE_LSW = "LSW";
	public static final String EQT_TYPE_TMP = "TMP";
	public static final String EQT_TYPE_TMS = "TMS";
	public static final String EQT_TYPE_DWP = "DWP";
	public static final String EQT_TYPE_DWS = "DWS";
	public static final String EQT_TYPE_CLP = "CLP";
	public static final String EQT_TYPE_CLS = "CLS";
	public static final String EQT_TYPE_VDO = "VDO";
	public static final String EQT_TYPE_PDO = "PDO";
	public static final String EQT_TYPE_BRE = "BRE";
	public static final String EQT_TYPE_STA = "STA";
	public static final String EQT_TYPE_PFA = "PFA";
	public static final String EQT_TYPE_NFA = "NFA";
	public static final String EQT_TYPE_HIV = "HIV";
	public static final String EQT_TYPE_HIC = "HIC";
	public static final String EQT_TYPE_HIP = "HIP";
	public static final String EQT_TYPE_HVB = "HVB";
	public static final String EQT_TYPE_HVO = "HVO";
	public static final String EQT_TYPE_HIO = "HIO";
	public static final String EQT_TYPE_HVF = "HVF";
	public static final String EQT_TYPE_HVM = "HVM";
	public static final String EQT_TYPE_HVP = "HVP";
	public static final String EQT_TYPE_LMI = "LMI";
	public static final String EQT_TYPE_LMO = "LMO";
	public static final String EQT_TYPE_UVR = "UVR";
	public static final String EQT_TYPE_DCP = "DCP";
	public static final String EQT_TYPE_GEN = "GEN";
	public static final String EQT_TYPE_ATS = "ATS";
	public static final String EQT_TYPE_MTS = "MTS";
	public static final String EQT_TYPE_EPO = "EPO";
	public static final String EQT_TYPE_UPS = "UPS";
	public static final String EQT_TYPE_UNB = "UNB";
	public static final String EQT_TYPE_UMB = "UMB";
	public static final String EQT_TYPE_UPV = "UPV";
	public static final String EQT_TYPE_ANN = "ANN";
	public static final String EQT_TYPE_EPU = "EPU";
	public static final String EQT_TYPE_BCP = "BCP";
	public static final String EQT_TYPE_FIR = "FIR";
	public static final String EQT_TYPE_COM = "COM";
	public static final String EQT_TYPE_STG = "STG";
	public static final String EQT_TYPE_MON = "MON";

	// TT172
	public static final String EQT_TYPE_ESP = "ESP";
	public static final String EQT_TYPE_PET = "PET";
	public static final String EQT_TYPE_PEW = "PEW";
	public static final String EQT_TYPE_PAV = "PAV";
	public static final String EQT_TYPE_LSC = "LSC";
	public static final String EQT_TYPE_PNW = "PNW";
	public static final String EQT_TYPE_CUP = "CUP";
	public static final String EQT_TYPE_TIO = "TIO";
	public static final String EQT_TYPE_BIO = "BIO";
	public static final String EQT_TYPE_NIO = "NIO";
	public static final String EQT_TYPE_PCC = "PCC";
	public static final String EQT_TYPE_ILF = "ILF";
	public static final String EQT_TYPE_CAS = "CAS";
	public static final String EQT_TYPE_EPI = "EPI";
	public static final String EQT_TYPE_FCT = "FCT";
	public static final String EQT_TYPE_HBB = "HBB";

	public static final String EQT_TYPE_TIP = "TIP";
	public static final String EQT_TYPE_TEP = "TEP";
	public static final String EQT_TYPE_TTP = "TTP";
	public static final String EQT_TYPE_TSP = "TSP";
	public static final String EQT_TYPE_TIC = "TIC";

	public static final String EQT_TYPE_MTT = "MTT";
	public static final String EQT_TYPE_ATT = "ATT";
	public static final String EQT_TYPE_HBC = "HBC";
	public static final String EQT_TYPE_HBD = "HBD";

	// ST EQUIPMENTS
	public static final String ST_EQT_TYPE_ACM = "ACM";
	public static final String ST_EQT_TYPE_ACP = "ACP";
	public static final String ST_EQT_TYPE_AIDS = "AIDS";
	public static final String ST_EQT_TYPE_AMS = "AMS";
	public static final String ST_EQT_TYPE_AVMS = "AVMS";
	public static final String ST_EQT_TYPE_BEA = "BEA";
	public static final String ST_EQT_TYPE_CB = "CB";
	public static final String ST_EQT_TYPE_CIS = "CIS";
	public static final String ST_EQT_TYPE_DCP = "DCP";
	public static final String ST_EQT_TYPE_DEP = "DEP";
	public static final String ST_EQT_TYPE_DET = "DET";
	public static final String ST_EQT_TYPE_DEVS = "DEVS";
	public static final String ST_EQT_TYPE_DIPR = "DIPR";
	public static final String ST_EQT_TYPE_DLCP = "DLCP";
	public static final String ST_EQT_TYPE_DLT = "DLT";
	public static final String ST_EQT_TYPE_DOR = "DOR";
	public static final String ST_EQT_TYPE_DMCP = "DMCP";
	public static final String ST_EQT_TYPE_DPCP = "DPCP";
	public static final String ST_EQT_TYPE_DSV = "DSV";
	public static final String ST_EQT_TYPE_DVR = "DVR";
	public static final String ST_EQT_TYPE_ELDR = "ELDR";
	public static final String ST_EQT_TYPE_EMSB = "EMSB";
	public static final String ST_EQT_TYPE_ERB = "ERB";
	public static final String ST_EQT_TYPE_ERBG = "ERBG";
	public static final String ST_EQT_TYPE_ETS = "ETS";
	public static final String ST_EQT_TYPE_EVMS = "EVMS";
	public static final String ST_EQT_TYPE_FAF = "FAF";
	public static final String ST_EQT_TYPE_FAS = "FAS";
	public static final String ST_EQT_TYPE_FAST = "FAST";
	public static final String ST_EQT_TYPE_FAX = "FAX";
	public static final String ST_EQT_TYPE_FAWZ = "FAZW";
	public static final String ST_EQT_TYPE_FCP = "FCP";
	public static final String ST_EQT_TYPE_FDC = "FDC";
	public static final String ST_EQT_TYPE_FEDR = "FEDR";
	public static final String ST_EQT_TYPE_FELS = "FELS";
	public static final String ST_EQT_TYPE_FMCW = "FMCW";
	public static final String ST_EQT_TYPE_FMR = "FMR";
	public static final String ST_EQT_TYPE_FOP = "FOP";
	public static final String ST_EQT_TYPE_FOT = "FOT";
	public static final String ST_EQT_TYPE_FSAP = "FSAP";
	public static final String ST_EQT_TYPE_GEN = "GEN";
	public static final String ST_EQT_TYPE_GNR = "GNR";
	public static final String ST_EQT_TYPE_HFS = "HFS";
	public static final String ST_EQT_TYPE_HGV = "HGV";
	public static final String ST_EQT_TYPE_IAS = "IAS";
	public static final String ST_EQT_TYPE_IBMS = "IBMS";
	public static final String ST_EQT_TYPE_ISO = "ISO";
	public static final String ST_EQT_TYPE_ITDR = "ITDR";
	public static final String ST_EQT_TYPE_ITPM = "ITPM";
	public static final String ST_EQT_TYPE_JFN = "JFN";
	public static final String ST_EQT_TYPE_JFNG = "JFNG";
	public static final String ST_EQT_TYPE_JOP = "JOP";
	public static final String ST_EQT_TYPE_LSC = "LSC";
	public static final String ST_EQT_TYPE_LUS = "LUS";
	public static final String ST_EQT_TYPE_MAP = "MAP";
	public static final String ST_EQT_TYPE_MGW = "MGW";
	public static final String ST_EQT_TYPE_MPX = "MPX";
	public static final String ST_EQT_TYPE_MRK = "MRK";
	public static final String ST_EQT_TYPE_MSB = "MSB";
	public static final String ST_EQT_TYPE_MVF = "MVF";
	public static final String ST_EQT_TYPE_NDOR = "NDOR";
	public static final String ST_EQT_TYPE_NES = "NES";
	public static final String ST_EQT_TYPE_NLTS = "NLTS";
	public static final String ST_EQT_TYPE_NMS = "NMS";
	public static final String ST_EQT_TYPE_OMR = "OMR";
	public static final String ST_EQT_TYPE_PABX = "PABX";
	public static final String ST_EQT_TYPE_PLC = "PLC";
	public static final String ST_EQT_TYPE_PRN = "PRN";
	public static final String ST_EQT_TYPE_PRTS = "PRTS";
	public static final String ST_EQT_TYPE_PTZ = "PTZ";
	public static final String ST_EQT_TYPE_RBBI = "RBBI";
	public static final String ST_EQT_TYPE_RBIW = "RBIW";
	public static final String ST_EQT_TYPE_RCK = "RCK";
	public static final String ST_EQT_TYPE_SBD = "SBD";
	public static final String ST_EQT_TYPE_SMS = "SMS";
	public static final String ST_EQT_TYPE_SWDC = "SWDC";
	public static final String ST_EQT_TYPE_SWP = "SWP";
	public static final String ST_EQT_TYPE_SWSP = "SWSP";
	public static final String ST_EQT_TYPE_TLC = "TLC";
	public static final String ST_EQT_TYPE_TLS = "TLS";
	public static final String ST_EQT_TYPE_TMD = "TMD";
	public static final String ST_EQT_TYPE_TRP = "TRP";
	public static final String ST_EQT_TYPE_TS = "TS";
	public static final String ST_EQT_TYPE_TSD = "TSD";
	public static final String ST_EQT_TYPE_UPS = "UPS";
	public static final String ST_EQT_TYPE_VAR = "VAR";
	public static final String ST_EQT_TYPE_VRS = "VRS";
	public static final String ST_EQT_TYPE_VSM = "VSM";
	public static final String ST_EQT_TYPE_WDT = "WDT";
	public static final String ST_EQT_TYPE_WKS = "WKS";
	public static final String ST_EQT_TYPE_WWDC = "WWDC";
	public static final String ST_EQT_TYPE_WWDP = "WWDP";
	public static final String ST_EQT_TYPE_WWSP = "WWSP";

	// SGT new eqts
	public static final String ST_EQT_TYPE_STE = "STE";
	public static final String ST_EQT_TYPE_DRTM = "DRTM";
	public static final String ST_EQT_TYPE_CAL = "CAL";
	public static final String ST_EQT_TYPE_WWCP = "WWCP";
	public static final String ST_EQT_TYPE_EDR = "EDR";
	public static final String ST_EQT_TYPE_DDR = "DDR";

	// EA CCMS
	public static final String EA_EQT_TYPE_CAPS = "CAPS";
	public static final String EA_EQT_TYPE_CDBS = "CDBS";
	public static final String EA_EQT_TYPE_BKS = "BKS";
	public static final String EA_EQT_TYPE_SIMS = "SIMS";
	public static final String EA_EQT_TYPE_VTL = "VTL";
	public static final String EA_EQT_TYPE_FCSW = "FCSW";
	public static final String EA_EQT_TYPE_AW = "AW";
	public static final String EA_EQT_TYPE_PRT = "PRT";
	public static final String EA_EQT_TYPE_CSW = "CSW";
	public static final String EA_EQT_TYPE_FW = "FW";
	public static final String EA_EQT_TYPE_FESW = "FESW";
	public static final String EA_EQT_TYPE_IFSW = "IFSW";
	public static final String EA_EQT_TYPE_LEASERW = "LEASERW";
	public static final String EA_EQT_TYPE_PGSLK = "PGSLK";
	public static final String EA_EQT_TYPE_RCSLK = "RCSLK";
	public static final String EA_EQT_TYPE_DXH = "DXH";
	public static final String EA_EQT_TYPE_FMM = "FMM";
	public static final String EA_EQT_TYPE_AWAPP = "AWAPP";
	public static final String EA_EQT_TYPE_DSSSINF = "DSSSINF";
	public static final String EA_EQT_TYPE_TICSINF = "TICSINF";
	public static final String EA_EQT_TYPE_DBMS = "DBMS";
	public static final String EA_EQT_TYPE_BKUPSW = "BKUPSW";
	public static final String EA_EQT_TYPE_NMSSW = "NMSSW";
	public static final String EA_EQT_TYPE_CRAC = "CRAC";
	public static final String EA_EQT_TYPE_TFELS = "TFELS";
	public static final String EA_EQT_TYPE_TFELAPP = "TFELAPP";
	public static final String EA_EQT_TYPE_DCAM = "DCAM";
	public static final String EA_EQT_TYPE_DET = "DET";
	public static final String EA_EQT_TYPE_RVMS = "RVMS";
	public static final String EA_EQT_TYPE_CVMS = "CVMS";
	public static final String EA_EQT_TYPE_ASTORE = "ASTORE";
	public static final String EA_EQT_TYPE_TLB = "TLB";
	public static final String EA_EQT_TYPE_AFELS = "AFELS";
	public static final String EA_EQT_TYPE_CDS = "CDS";
	public static final String EA_EQT_TYPE_AFELAPP = "AFELAPP";
	public static final String EA_EQT_TYPE_PGSINF = "PGSINF";
	public static final String EA_EQT_TYPE_ITPTLK = "ITPTLK";
	public static final String EA_EQT_TYPE_ITPTINF = "ITPTINF";
	public static final String EA_EQT_TYPE_REIF = "REIF";
	public static final String EA_EQT_TYPE_ISCSI = "ISCSI";
	public static final String EA_EQT_TYPE_DMC = "DMC";
	public static final String EA_EQT_TYPE_SURV = "SURV";

	// PGS
	public static final String PGS_EQT_TYPE_CCS = "CCS";
	public static final String PGS_EQT_TYPE_CCSSW = "CCSSW";
	public static final String PGS_EQT_TYPE_VMS1 = "VMS1";
	public static final String PGS_EQT_TYPE_VMS2 = "VMS2";
	public static final String PGS_EQT_TYPE_CMS = "CMS";
	public static final String PGS_EQT_TYPE_LDC = "LDC";

	// RCS
	public static final String RCS_EQT_TYPE_RCSLK = "RCSLK";
	public static final String RCS_EQT_TYPE_CNE = "CNE";
	public static final String RCS_EQT_TYPE_AEB = "AEB";
	public static final String RCS_EQT_TYPE_CEB = "CEB";
	public static final String RCS_EQT_TYPE_DATAGTW = "DATAGTW";
	public static final String RCS_EQT_TYPE_GGSN = "GGSN";
	public static final String RCS_EQT_TYPE_CTRLRTR = "CTRLRTR";
	public static final String RCS_EQT_TYPE_CORERTR = "CORERTR";
	public static final String RCS_EQT_TYPE_MGEGRTR = "MGEGRTR";
	public static final String RCS_EQT_TYPE_SYSSVR = "SYSSVR";
	public static final String RCS_EQT_TYPE_ELITSVR = "ELITSVR";
	public static final String RCS_EQT_TYPE_TMRSVR = "TMRSVR";
	public static final String RCS_EQT_TYPE_ZONECTR = "ZONECTR";
	public static final String RCS_EQT_TYPE_ZONESVR = "ZONESVR";
	public static final String RCS_EQT_TYPE_EBTS = "EBTS";
	public static final String RCS_EQT_TYPE_EAS = "EAS";
	public static final String RCS_EQT_TYPE_TETRCTR = "TETRCTR";
	public static final String RCS_EQT_TYPE_BR = "BR";
	public static final String RCS_EQT_TYPE_EXCITER = "EXCITER";
	public static final String RCS_EQT_TYPE_POWERAM = "POWERAM";
	public static final String RCS_EQT_TYPE_EBTSCTR = "EBTSCTR";
	public static final String RCS_EQT_TYPE_3XRX = "3XRX";
	public static final String RCS_EQT_TYPE_PS = "PS";
	public static final String GIS_EA_VMS_TABLE = "GISDBO.GIS_EA_VMS";
	public static final String GIS_EA_FELS_TABLE = "GISDBO.GIS_EA_FELS_ATTR";
	public static final String GIS_SYS_HEALTH_STATUS = "gisdbo.";

	/**
	 * Returns an Uppercase Class ID based on the equipID. Returns "" if not
	 * identifiable
	 * 
	 * @param equipID The equipment ID to be classified
	 * @return An UpperCase String of the class id of the equipment ID
	 */
	public static String getClassID(String equipID) {
		String classID = "";
		try {
			classID = GlobalVars.getClassID(equipID.toUpperCase()); // get
																	// characters
																	// 2,3,4
		} catch (IndexOutOfBoundsException e) {
			// do nothing - will cause a "" to be returned.
		}
		return classID;
	} // end getClassID()

	/*
	 * Returns an Uppercase Class ID based on the equipID. Returns "" if not
	 * identifiable
	 * 
	 * @param equipID The equipment ID to be classified
	 * 
	 * @return An UpperCase String of the class id of the equipment ID
	 */
	public static String getClassID_ST(String equipID) {
		String classID = "";
		try {
			classID = GlobalVars.getClassID_ST(equipID.toUpperCase()); //
		} catch (IndexOutOfBoundsException e) {
			// do nothing -
		}
		return classID;
	} // end getClassID()

	public static String getClassID_EA(String equipID) {
		String classID = "";
		try {
			classID = GlobalVars.getClassID_EA(equipID.toUpperCase()); //
		} catch (IndexOutOfBoundsException e) {
			// do nothing -
		}
		return classID;
	} // end getClassID()

	// /**
	// * Checks if the equipment is from tunnel (begins with 'ax')
	// * @param equipID The Equipment ID
	// * @return true if from tunnel
	// */
	// public static boolean isEqtFromTunnel(String equipID){
	// boolean returnVal = false;
	// try{
	// String str = equipID.toUpperCase().substring(0,2);
	// if (str.equals("AX"))
	// returnVal = true;
	// }catch (IndexOutOfBoundsException e) {
	// // do nothing -
	// }
	// return returnVal;
	// }// end isEqtFromTunnel()

	/**
	 * Determines the category of the class
	 * 
	 * @param classID Class ID
	 * @return Eqpt Catogory
	 */
	public static String getClassCategory(String classID, String its_id) {

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(
					"SELECT CLASS_CATEGORY from DBO.EQT_CLASSIFIER WHERE CLASS_ID = ? AND SYSTEM_NAME = ? ");
			st.setString(1, classID);
			st.setString(2, its_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getString(1);
			} // if(rs.next())
		} // try
		catch (SQLException e) {
			log.error("Error:", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return null;
	}

	/**
	 * Returns the tablename based on the classID
	 * 
	 * @param classID The equipment class
	 * @return Table Name. Will be "" if not found.
	 */
	public static String getTableNameFromClassID(String classID) {
		return getTableNameFromClassID(classID, new String[] { "EMAS" });
	}

	private static String getTableNameFromClassID(String classID, String[] systemName) {

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String ret = "";

		try {
			final StringBuffer sql = new StringBuffer(
					"SELECT EQT_TABLE_NAME from DBO.EQT_CLASSIFIER WHERE CLASS_ID = ?");
			if (systemName != null && systemName.length > 0) {
				sql.append(" AND SYSTEM_NAME IN( ");
				for (int i = 0; i < (systemName.length - 1); i++) {
					sql.append("?,");
				}
				sql.append("?)");
			}

			con = DB_Connection.getOperationConnection();

			st = con.prepareStatement(sql.toString());
			st.setString(1, classID);
			if (systemName != null) {
				for (int i = 0; i < systemName.length; i++) {
					st.setString(2 + i, systemName[i]);
				}
			}
			rs = st.executeQuery();
			if (rs.next()) {
				if (rs.getString(1) != null) {
					ret = rs.getString(1);
				}
			} // if(rs.next())
		} // try
		catch (SQLException e) {
			log.error("Error:", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return ret;
	} // end getTableNameFromClassID()

	private static String[] getTableNamesFromClassID(String classID, String[] systemName) {

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		ArrayList<String> ret = new ArrayList<String>();

		try {
			final StringBuffer sql = new StringBuffer(
					"SELECT EQT_TABLE_NAME from DBO.EQT_CLASSIFIER WHERE CLASS_ID = ?");
			if (systemName != null && systemName.length > 0) {
				sql.append(" AND SYSTEM_NAME IN( ");
				for (int i = 0; i < (systemName.length - 1); i++) {
					sql.append("?,");
				}
				sql.append("?)");
			}

			con = DB_Connection.getOperationConnection();

			st = con.prepareStatement(sql.toString());
			st.setString(1, classID);
			if (systemName != null) {
				for (int i = 0; i < systemName.length; i++) {
					st.setString(2 + i, systemName[i]);
				}
			}
			rs = st.executeQuery();
			while (rs.next()) {
				if (rs.getString(1) != null) {
					ret.add(rs.getString(1));
				}
			}
		} // try
		catch (SQLException e) {
			log.error("Error:", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return ret.toArray(new String[0]);
	}

	/**
	 * Returns the tablename based on the classID
	 * 
	 * @param classID The equipment class
	 * @return Table Name. Will be "" if not found.
	 */
	public static String getTableNameFromClassID_ST(String classID) {
		String ret = getTableNameFromClassID(classID, new String[] { "ST" });

		if ((ret == null || ret.isEmpty()) && classID.endsWith("W")) {
			ret = getTableNameFromClassID(classID.substring(0, classID.length() - 1), new String[] { "ST" });
		}
		return ret;
	} // end getTableNameFromClassID_ST()

	public static String[] getTableNamesFromClassID_ST(String classID) {
		String[] ret = getTableNamesFromClassID(classID, new String[] { "ST" });

		if ((ret == null || ret.length == 0) && classID.endsWith("W")) {
			ret = getTableNamesFromClassID(classID.substring(0, classID.length() - 1), new String[] { "ST" });
		}
		return ret;
	}

	/**
	 * Returns the tablename based on the classID
	 * 
	 * @param classID The equipment class
	 * @return Table Name. Will be "" if not found.
	 */
	public static String getTableNameFromClassID_EA(String classID) {
		return getTableNameFromClassID(classID, new String[] { "EA", "PGS", "RCS" });
	} // end getGISTableNameFromClassID_EA()

	/**
	 * Returns the tablename based on the equipment ID
	 * 
	 * @param equipID The equipment ID
	 * @return Table Name. Will be "" if not found.
	 */
	public static String getTableName(String equipID) {
		String classID = getClassID(equipID);

		// special handling for TTD - could be from Expressway or from tunnel
		if (classID.equals(EQT_TYPE_TTD)) {
			int position = equipID.indexOf("_");
			String instanceID = equipID.substring(position + 1, equipID.length());
			if (instanceID.toUpperCase().startsWith("V1")) {
				// if instanceID starts with V1, it is from tunnel
				classID = EQT_TYPE_TTD_TUN;
			} else {
				// it is from expressway
				classID = EQT_TYPE_TTD_EWAY;
			}
		}
		return getTableNameFromClassID(classID);
	} // end getTableName

	public static boolean isEMASFullGraphicEquipment(String classID) {
		if (classID.equalsIgnoreCase(EQT_TYPE_TIP) || classID.equalsIgnoreCase(EQT_TYPE_TEP)
				|| classID.equalsIgnoreCase(EQT_TYPE_TSP) || classID.equalsIgnoreCase(EQT_TYPE_TTP)
				|| classID.equalsIgnoreCase(EQT_TYPE_TIC))
			return true;
		else
			return false;

	}

	public static boolean isRCSEquipment(String classID) {
		if (classID.equals(RCS_EQT_TYPE_EBTS) || classID.equals(RCS_EQT_TYPE_EAS)
				|| classID.equals(RCS_EQT_TYPE_TETRCTR) || classID.equals(RCS_EQT_TYPE_BR))
			return true;
		else
			return false;

	}

	/**
	 * Returns boolean
	 */
	public static boolean isEAVMSEquipment(String classID) {
		if (classID.equals(EA_EQT_TYPE_CVMS) || classID.equals(EA_EQT_TYPE_RVMS))
			return true;
		else
			return false;
	}

	/**
	 * Returns boolean
	 */
	public static boolean isPGSVMSEquipment(String classID) {
		if (classID.equals(PGS_EQT_TYPE_VMS1) || classID.equals(PGS_EQT_TYPE_VMS2))
			return true;
		else
			return false;
	}

	/**
	 * Returns boolean
	 */
	public static boolean isEAEquipment(String classID) {
		if (classID.equals(EA_EQT_TYPE_CAPS) || classID.equals(EA_EQT_TYPE_CDBS) || classID.equals(EA_EQT_TYPE_BKS)
				|| classID.equals(EA_EQT_TYPE_SIMS) || classID.equals(EA_EQT_TYPE_VTL)
				|| classID.equals(EA_EQT_TYPE_FCSW) || classID.equals(EA_EQT_TYPE_AW) || classID.equals(EA_EQT_TYPE_PRT)
				|| classID.equals(EA_EQT_TYPE_CSW) || classID.equals(EA_EQT_TYPE_FW) || classID.equals(EA_EQT_TYPE_FESW)
				|| classID.equals(EA_EQT_TYPE_IFSW) || classID.equals(EA_EQT_TYPE_LEASERW)
				|| classID.equals(EA_EQT_TYPE_PGSLK) || classID.equals(EA_EQT_TYPE_RCSLK)
				|| classID.equals(EA_EQT_TYPE_DXH) || classID.equals(EA_EQT_TYPE_FMM)
				|| classID.equals(EA_EQT_TYPE_AWAPP) || classID.equals(EA_EQT_TYPE_DSSSINF)
				|| classID.equals(EA_EQT_TYPE_TICSINF) || classID.equals(EA_EQT_TYPE_DBMS)
				|| classID.equals(EA_EQT_TYPE_BKUPSW) || classID.equals(EA_EQT_TYPE_NMSSW)
				|| classID.equals(EA_EQT_TYPE_CRAC) || classID.equals(EA_EQT_TYPE_DCAM)
				|| classID.equals(EA_EQT_TYPE_DET) || classID.equals(EA_EQT_TYPE_TFELS)
				|| classID.equals(EA_EQT_TYPE_TFELAPP) || classID.equals(EA_EQT_TYPE_RVMS)
				|| classID.equals(EA_EQT_TYPE_CVMS) || classID.equals(EA_EQT_TYPE_AFELS)
				|| classID.equals(EA_EQT_TYPE_ASTORE) || classID.equals(EA_EQT_TYPE_AFELAPP)
				|| classID.equals(EA_EQT_TYPE_CDS) || classID.equals(EA_EQT_TYPE_TLB)
				|| classID.equals(EA_EQT_TYPE_PGSINF) || classID.equals(EA_EQT_TYPE_ITPTLK)
				|| classID.equals(EA_EQT_TYPE_ITPTINF) || classID.equals(EA_EQT_TYPE_REIF)
				|| classID.equals(EA_EQT_TYPE_DMC) || classID.equals(EA_EQT_TYPE_ISCSI)
				|| classID.equals(EA_EQT_TYPE_SURV))
			return true;
		else
			return false;

	}

	public static boolean isPGSEquipment(String classID) {
		if (classID.equals(PGS_EQT_TYPE_CCS) || classID.equals(PGS_EQT_TYPE_CCSSW) || classID.equals(PGS_EQT_TYPE_CMS)
				|| classID.equals(PGS_EQT_TYPE_LDC) || classID.equals(PGS_EQT_TYPE_VMS1)
				|| classID.equals(PGS_EQT_TYPE_VMS2))
			return true;
		else
			return false;

	}

	/**
	 * Returns the tablename based on the equipment ID
	 * 
	 * @param equipID The equipment ID
	 * @return Table Name. Will be "" if not found.
	 */
	public static String getTableName_ST(String equipID) {
		String classID = getClassID_ST(equipID);
		return getTableNameFromClassID_ST(classID);
	} // end getTableName_ST

	public static String[] getTableNames_ST(String equipID) {
		String classID = getClassID_ST(equipID);
		return getTableNamesFromClassID_ST(classID);
	}

	public EquipmentClassifier() {
	}

	public static boolean isRVMSEquipment(String equipId) {
		String equipType = GlobalVars.getClassID_EA(equipId);
		return equipType.equals(EA_EQT_TYPE_RVMS);
	}

	public static boolean isCVMSEquipment(String equipId) {
		String equipType = GlobalVars.getClassID_EA(equipId);
		return equipType.equals(EA_EQT_TYPE_CVMS);
	}

	public static boolean isVMS1Equipment(String equipId) {
		String equipType = GlobalVars.getClassID_EA(equipId);
		return equipType.equals(PGS_EQT_TYPE_VMS1);
	}

	public static boolean isVMS2Equipment(String equipId) {
		String equipType = GlobalVars.getClassID_EA(equipId);
		return equipType.equals(PGS_EQT_TYPE_VMS2);
	}

}
