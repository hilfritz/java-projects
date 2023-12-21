package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.EAEqtInfoStruct;
import itransport.PGSEqtInfoStruct;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: Steria
 * </p>
 * 
 * @author ST
 * @version 1.0, 13 October 2010
 */
public class DB_EAEquipment {
	private static Logger log = Logger.getLogger(DB_EAEquipment.class);

	static private java.util.Vector<String> eaEquipVtr = new java.util.Vector<String>(); // equipment
	// name
	// only,
	// type
	// String
	static private HashMap<String, EAEqtInfoStruct> rvmsEqptListMap = new HashMap<String, EAEqtInfoStruct>();
	static private HashMap<String, EAEqtInfoStruct> cvmsEqptListMap = new HashMap<String, EAEqtInfoStruct>();
	static private HashMap<String, PGSEqtInfoStruct> vms1EqptListMap = new HashMap<String, PGSEqtInfoStruct>();
	static private HashMap<String, PGSEqtInfoStruct> vms2EqptListMap = new HashMap<String, PGSEqtInfoStruct>();
	static private EAEqtInfoStruct[] eaEqptList = new EAEqtInfoStruct[0]; // equipment
																			// details,
																			// type
																			// EAEqtInfoStruct
	static private PGSEqtInfoStruct[] pgsEqptList = new PGSEqtInfoStruct[0]; // equipment
																				// details,
																				// type
																				// EAEqtInfoStruct

	public synchronized static EAEqtInfoStruct[] getOtherEAEquipment(String equipClass) {
		EAEqtInfoStruct[] list = new EAEqtInfoStruct[0];

		Vector<EAEqtInfoStruct> vtr = new Vector<EAEqtInfoStruct>();

		for (int i = 0; i < eaEqptList.length; i++) {
			EAEqtInfoStruct info = eaEqptList[i];
			String equipId = info.eqpt_code;
			String classId = GlobalVars.getClassID_EA(equipId);
			if (equipClass.equals(classId)) {
				vtr.add(info);
			}
		}

		if (vtr.size() > 0) {
			list = vtr.toArray(new EAEqtInfoStruct[0]);
		}

		log.debug("DB_EAEquipment.classID=" + equipClass + ", eaEqptList size=" + list.length);
		return list;
	}

	public synchronized static PGSEqtInfoStruct[] getOtherPGSEquipment(String equipClass) {
		PGSEqtInfoStruct[] list = new PGSEqtInfoStruct[0];

		Vector<PGSEqtInfoStruct> vtr = new Vector<PGSEqtInfoStruct>();

		for (int i = 0; i < pgsEqptList.length; i++) {
			PGSEqtInfoStruct info = pgsEqptList[i];
			String equipId = info.eqpt_code;
			String classId = GlobalVars.getClassID_EA(equipId);
			if (equipClass.equals(classId)) {
				vtr.add(info);
			}
		}

		if (vtr.size() > 0) {
			list = vtr.toArray(new PGSEqtInfoStruct[0]);
		}

		log.debug("DB_PGSEquipment. classID=" + equipClass + ", pgsEqptList size=" + list.length);
		return list;
	}

	public synchronized static boolean isValidEquipment(String equip_id) {
		return eaEquipVtr.contains(equip_id);
	}

	public synchronized static EAEqtInfoStruct getEAEqpt(String equip_id) {
		EAEqtInfoStruct info = null;
		String eqptType = GlobalVars.getClassID_EA(equip_id);

		if (eqptType.equals("RVMS")) {
			info = rvmsEqptListMap.get(equip_id);

		} else if (eqptType.equals("CVMS")) {
			info = cvmsEqptListMap.get(equip_id);
		}

		return info;
	}

	public synchronized static EAEqtInfoStruct[] getEAEqptList(String eqptType) {
		Iterator<String> iter = null;
		EAEqtInfoStruct[] list = new EAEqtInfoStruct[0];
		if (eqptType.equals("RVMS")) {

			log.debug("DB_EAEquipment.getEAEqptList RVMS size=" + rvmsEqptListMap.size());
			iter = rvmsEqptListMap.keySet().iterator();
			list = new EAEqtInfoStruct[rvmsEqptListMap.size()];

			int i = 0;
			if (iter != null) {
				while (iter.hasNext()) {
					String id = iter.next();
					EAEqtInfoStruct info = rvmsEqptListMap.get(id);
					info.tagging = TaggingHandling.getTag(info.eqpt_code).tagging;
					list[i++] = info;
					log.debug("DB_EAEquipment.getEAEqptList info" + info);
				}
			}

		} else if (eqptType.equals("CVMS")) {
			log.debug("DB_EAEquipment.getEAEqptList CVMS size=" + cvmsEqptListMap.size());
			iter = cvmsEqptListMap.keySet().iterator();

			list = new EAEqtInfoStruct[cvmsEqptListMap.size()];

			int i = 0;
			if (iter != null) {
				while (iter.hasNext()) {
					String id = iter.next();
					EAEqtInfoStruct info = cvmsEqptListMap.get(id);
					info.tagging = TaggingHandling.getTag(info.eqpt_code).tagging;
					list[i++] = info;
					log.debug("DB_EAEquipment.getEAEqptList info" + info);
				}
			}
		}

		return list;
	}

	public synchronized static PGSEqtInfoStruct[] getPGSEqptList(String eqptType) {
		Iterator<String> iter = null;
		PGSEqtInfoStruct[] list = new PGSEqtInfoStruct[0];
		;
		if (eqptType.equals("VMS1")) {
			log.debug("DB_EAEquipment.getEAEqptList VMS1 size=" + vms1EqptListMap.size());
			iter = vms1EqptListMap.keySet().iterator();
			list = new PGSEqtInfoStruct[vms1EqptListMap.size()];

			int i = 0;
			if (iter != null) {
				while (iter.hasNext()) {
					String id = iter.next();
					PGSEqtInfoStruct info = vms1EqptListMap.get(id);
					list[i++] = info;
					log.debug("DB_EAEquipment.getPGSEqptList info" + info);
				}
			}
		} else if (eqptType.equals("VMS2")) {
			log.debug("DB_EAEquipment.getEAEqptList VMS2 size=" + vms2EqptListMap.size());
			iter = vms2EqptListMap.keySet().iterator();
			list = new PGSEqtInfoStruct[vms2EqptListMap.size()];

			int i = 0;
			if (iter != null) {
				while (iter.hasNext()) {
					String id = iter.next();
					PGSEqtInfoStruct info = vms2EqptListMap.get(id);
					list[i++] = info;
					log.debug("DB_EAEquipment.getPGSEqptList info" + info);
				}
			}
		}

		return list;
	}

	public synchronized static void init() {
		final String sql = "select EQPT_CODE from dbo.EAC_EQUIPMENT";
		final String sql2 = "select EQPT_CODE from dbo.PGS_EQUIPMENT";

		init(sql);
		init(sql2);
		initEqtStatus();
	}

	public synchronized static void init(String sql) {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			log.info("Retrieve data from DB table: "+sql);
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				String eid = GlobalVars.ChangeNull(rs.getString("EQPT_CODE"));
				eaEquipVtr.add(eid);
			}
			log.info("Successfully retrieve data from DB table: "+sql);
		} catch (SQLException e) {
			log.debug("Fatal error, EAC_EQUIPMENT.init() failed, program exit:" + e.getMessage());
			log.error(e);
			System.exit(0);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public synchronized static void initEqtStatus() {

		try {
			EAEqtInfoStruct[] rvmslist = DB_Equipment.getEAEqtList("RVMS");

			log.debug("DB_EAEquipment.initEqtStatus rvmslist = " + rvmslist.length);

			for (EAEqtInfoStruct info : rvmslist) {
				rvmsEqptListMap.put(info.eqpt_code, info);
			}

			EAEqtInfoStruct[] cvmslist = DB_Equipment.getEAEqtList("CVMS");
			log.debug("DB_EAEquipment.initEqtStatus cvmslist = " + cvmslist.length);
			for (EAEqtInfoStruct info : cvmslist) {
				cvmsEqptListMap.put(info.eqpt_code, info);
			}

			EAEqtInfoStruct[] list = DB_Equipment.getEAEqtList("");
			log.debug("DB_EAEquipment.initEqtStatus for all EA class types, list = " + list.length);
			eaEqptList = list;

			PGSEqtInfoStruct[] vms1list = DB_Equipment.getPGSEqtList("VMS1");
			log.debug("DB_EAEquipment.initEqtStatus vms1list = " + vms1list.length);
			for (PGSEqtInfoStruct info : vms1list) {
				vms1EqptListMap.put(info.eqpt_code, info);
			}

			PGSEqtInfoStruct[] vms2list = DB_Equipment.getPGSEqtList("VMS2");
			log.debug("DB_EAEquipment.initEqtStatus vms2list = " + vms2list.length);
			for (PGSEqtInfoStruct info : vms2list) {
				vms2EqptListMap.put(info.eqpt_code, info);
			}

			PGSEqtInfoStruct[] pgslist = DB_Equipment.getPGSEqtList("");
			log.debug("DB_EAEquipment.initEqtStatus for all PGS class types, list = " + list.length);
			pgsEqptList = pgslist;

		} catch (SQLException e) {
			log.debug("Fatal error, DB_EAEquipment.initEqtStatus() failed, program exit:" + e.getMessage());
			log.error(e);
			System.exit(0);
		}
	}
}
