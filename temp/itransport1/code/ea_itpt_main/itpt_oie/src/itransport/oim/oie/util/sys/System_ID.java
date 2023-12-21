package itransport.oim.oie.util.sys;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.ope.DB_EAC_Sys_Health_Mapping;
import itransport.oim.oie.db.ope.DB_EA_LINK_RECOVERY;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class define constants system IDs for all modules used in OI
 * Engine *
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

public class System_ID {
	private static Logger log = Logger.getLogger(System_ID.class);
	public static final String OI_ENGINE = "oie";
	public static final String IW = "iw";

	public static final String DEM = "tim";

	public static final String EMAS_INTERFACE1 = "emasi";
	public static final String EMAS = "emas";
	public static final String EMAS_PMCS_TRAFFIC = "emasd";

	public static final String EA_GLIDE_DATA = "eaglide";

	// added by Wang Dongyun on 01/03/2005 for KPE
	public static final String KPE_MCE_INTERFACE = "kpei/mcei";
	public static final String KPE_MCE = "kpe/mce";
	//

	public static final String EMAS_INTERFACE2 = "emasi2";
	public static final String EMAS_INTERFACE2_DB = "emasi2db";

	public static final String GLIDE_INTERFACE = "glidei";
	public static final String GLIDE = "glide";

	public static final String JEYE3_INTERFACE = "jeyei";
	public static final String JEYE3 = "jeye";

	public static final String JEYE1 = "je1";
	public static final String JEYE1_INTERFACE = "je1i";

	public static final String SIMULATE = "sim";
	public static final String TEM = "tem";

	public static final String TRAFFIC_SCAN_INTERFACE = "tsi";
	public static final String TRAFFIC_SCAN = "ts";
	public static final String TRAFFIC_SCAN_NO_TRAFFIC_DATA = "tsd";

	public static final String TCS_INTERFACE = "tcsi";
	public static final String TCS = "tcs";

	public static final String ERP_INTERFACE = "erpi";
	public static final String ERP = "erp";

	public static final String RIMS_TSM_INTERFACE = "rimstsmi";
	public static final String RIMS_TSM = "rimstsm";

	public static final String RIMS_RO_INTERFACE = "rimsroi";
	public static final String RIMS_RO = "rimsro";

	public static final String RIMS_GIS_INTERFACE = "rimsgisi";
	public static final String RIMS_GIS = "rimsgis";

	public static final String OIE_DB = "oie_db";
	public static final String OIE_FALLBACK_DB = "oie_fb_db";

	public static final String UMH_INTERFACE = "umhi";
	public static final String UMH = "umh";
	public static final String SMS_SERVER = "sms";

	public static final String STAGING_SERVER = "staging";
	public static final String POWER = "power";

	public static final String ST_INTERFACE = "sti";
	public static final String ST = "st";

	public static final String ERS_INTERFACE = "ersi"; // ver ERS - Interface
														// link
	public static final String ERS = "ers"; // ver ERS - ERS ext Link

	private static String[] iw_ids = null;
	private static String[] system_ids = null;
	private static String[] server_only_system_ids = null;
	private static String[] ea_ids = null;

	// EA october 2010: added for RP147-EA
	public static final String EA_INTERFACE = "eai";
	public static final String EA = "ea";
	public static final String PGS = "pgs";
	public static final String RCS = "rcs";
	public static final String TFELS = "tfels";

	public static String[] getAllIWIDs() {
		if (iw_ids == null) {
			init_iw_id();
		}
		return iw_ids;
	}

	public static String[] getAllSystemIDs() {
		if (system_ids == null) {
			init_system_id();
		}
		return system_ids;
	}

	public static String[] getEASubsystemIDs() {
		if (ea_ids == null) {
			init_ea_system_id();
		}
		return ea_ids;
	}

	public static String[] getServerOnlySystemIDs() {
		if (server_only_system_ids == null) {
			init_server_only_system_id();
		}
		return server_only_system_ids;
	}

	public static void init() {
		init_iw_id();
		init_system_id();
		init_server_only_system_id();
		init_ea_system_id();
	}

	private static void init_ea_system_id() {
		List<String> list = new LinkedList<String>();
		Set<Entry<String, String>> set = DB_EAC_Sys_Health_Mapping.getConnId();

		Iterator<Entry<String, String>> i = set.iterator();

		while (i.hasNext()) {
			Entry<String, String> entry = i.next();
			list.add(entry.getValue());
		}
		ea_ids = list.toArray(new String[0]);
	}

	private static void init_system_id() {
		List<String> list = new LinkedList<String>();

		list.add(System_ID.EMAS_INTERFACE1);
		list.add(System_ID.EMAS_INTERFACE2);
		list.add(System_ID.EMAS);
		list.add(System_ID.EMAS_PMCS_TRAFFIC);

		list.add(System_ID.KPE_MCE_INTERFACE);
		list.add(System_ID.KPE_MCE);

		list.add(System_ID.ST_INTERFACE);
		list.add(System_ID.ST);

		list.add(System_ID.GLIDE_INTERFACE);
		list.add(System_ID.GLIDE);

		list.add(System_ID.JEYE1_INTERFACE);
		list.add(System_ID.JEYE1);

		list.add(System_ID.OI_ENGINE);

		list.add(System_ID.DEM);
		list.add(System_ID.SIMULATE);
		list.add(System_ID.TEM);

		list.add(System_ID.JEYE3_INTERFACE);
		list.add(System_ID.JEYE3);

		list.add(System_ID.TRAFFIC_SCAN_INTERFACE);
		list.add(System_ID.TRAFFIC_SCAN);
		list.add(System_ID.TRAFFIC_SCAN_NO_TRAFFIC_DATA);

		list.add(System_ID.TCS_INTERFACE);
		list.add(System_ID.TCS);

		list.add(System_ID.ERP);
		list.add(System_ID.ERP_INTERFACE);

		list.add(System_ID.RIMS_TSM_INTERFACE);
		list.add(System_ID.RIMS_TSM);

		list.add(System_ID.RIMS_RO_INTERFACE);
		list.add(System_ID.RIMS_RO);

		list.add(System_ID.RIMS_GIS_INTERFACE);
		list.add(System_ID.RIMS_GIS);

		list.add(System_ID.OIE_DB);
		list.add(System_ID.OIE_FALLBACK_DB);

		list.add(System_ID.UMH_INTERFACE);
		list.add(System_ID.UMH);

		list.add(System_ID.SMS_SERVER);
		// list.add(System_ID.STAGING_SERVER);
		list.add(System_ID.POWER);

		// //////////ver ERS//////////////
		list.add(System_ID.ERS);
		list.add(System_ID.ERS_INTERFACE);
		// ///////////////////////////////

		// //////////ver EA//////////////
		list.add(System_ID.EA);
		list.add(System_ID.EA_INTERFACE);
		list.add(System_ID.PGS);
		list.add(System_ID.RCS);

		// ///////////////////////////////

		system_ids = list.toArray(new String[0]);
	}

	private static void init_server_only_system_id() {
		// all these IDs of the interfaces act only as client, oi as server,
		// this is no way of oi
		// to know if it is down or up. the only way to know it is down is catch
		// time out
		List<String> list = new LinkedList<String>();

		list.add(System_ID.JEYE1_INTERFACE);
		// list.add(System_ID.JEYE1);

		list.add(System_ID.JEYE3_INTERFACE);
		// list.add(System_ID.JEYE3);

		list.add(System_ID.TRAFFIC_SCAN_INTERFACE);
		// list.add(System_ID.TRAFFIC_SCAN);

		list.add(System_ID.TCS_INTERFACE);

		list.add(System_ID.ERP);
		// list.add(System_ID.ERP_INTERFACE);

		list.add(System_ID.RIMS_RO_INTERFACE);
		// list.add(System_ID.RIMS_RO);

		// list.add(System_ID.RIMS_GIS_INTERFACE);//RIMS GIS interface down/up
		// can be kown from socket
		list.add(System_ID.RIMS_GIS);// RIMS GIS up can be kown from msg
										// received, but no way to know if it
										// down

		server_only_system_ids = list.toArray(new String[0]);
	}

	private static void init_iw_id() {
		// read all iw ids
		final String sql = "select CONN_ID from GISDBO.GIS_SYS_HEALTH_CONN where CONN_ID like 'iw%'";
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<String> list = new LinkedList<String>();
		try {
			log.info("Retrieve data from DB table: GISDBO.GIS_SYS_HEALTH_CONN");
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				String temp = GlobalVars.ChangeNull(rs.getString(1));
				list.add(temp);
			}
			iw_ids = list.toArray(new String[0]);
			log.info("Successfully retrieve data from DB table: GISDBO.GIS_SYS_HEALTH_CONN");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			iw_ids = new String[0];
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

}
