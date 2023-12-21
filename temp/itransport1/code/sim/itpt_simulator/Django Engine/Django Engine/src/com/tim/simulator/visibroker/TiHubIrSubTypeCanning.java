package com.tim.simulator.visibroker;

import com.tim.simulator.db.TiHubDBAccess;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.HashSet;

import org.apache.log4j.Logger;

/**
 * This class will store the list of Incident Type/Sub Type that are allowed to
 * canned the Incident Sub Type Name
 * 
 * @author kokkuan.ang
 * 
 */
public class TiHubIrSubTypeCanning {
	private static final Logger log = Logger.getLogger(TiHubIrSubTypeCanning.class);
	
	private static final HashMap<Integer, HashSet<Integer>>			irSubTypeCanning	= new HashMap<Integer, HashSet<Integer>>();
	private static final HashMap<Integer, HashMap<Integer, String>>	irSubTypeNames		= new HashMap<Integer, HashMap<Integer, String>>();

	static {
		Connection conn = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				throw new Exception("Unable to get OPE DB Connection");
			}

			// Populate Incident Sub Type Name from Database
			populateAccidentSubTypes(conn);
			populateRoadworkSubTypes(conn);
			populateVehicleBreakdownSubTypes(conn);
			populateWeatherSubTypes(conn);
			populateObstacleSubTypes(conn);
			populateHeavyTrafficSubTypes(conn);
			populateUnattendedVehicleSubTypes(conn);
			populatePlantFailureSubTypes(conn);

		} catch (Exception ex) {
			log.error(ex);
		} finally {
			TiHubDBAccess.closeOPE(conn);
		}
	}

	public static void init(String configString) {

		synchronized (irSubTypeCanning) {
			irSubTypeCanning.clear();

			log.info("IR_SUB_TYPE_CANNING: " + configString);

			// Only process if configured
			if (configString.length() > 0) {
				String[] irTypeSets = configString.split(";");

				// Process the IR Types
				for (String irTypeSet : irTypeSets) {
					String[] temp = irTypeSet.split("=");

					int irType = Integer.parseInt(temp[0]);
					String[] irSubTypeSets = temp[1].split(",");

					// Process the IR Sub Types
					HashSet<Integer> irSubTypes = new HashSet<Integer>();
					for (String subType : irSubTypeSets) {
						irSubTypes.add(Integer.parseInt(subType));
					}

					irSubTypeCanning.put(irType, irSubTypes);
				}
			}
		}
	}

	private static void populatePlantFailureSubTypes(Connection conn) {
		String TABLE_NAME = "ir_plant_failure_type";
		String DESCRIPTION_COLUMN_NAME = "failure_type_desc";
		String SUB_TYPE_COLUMN_NAME = "failure_type_id";
		int IR_TYPE = 16;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateUnattendedVehicleSubTypes(Connection conn) {
		String TABLE_NAME = "ir_danger_type";
		String DESCRIPTION_COLUMN_NAME = "danger_type_desc";
		String SUB_TYPE_COLUMN_NAME = "danger_type_id";
		int IR_TYPE = 14;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateHeavyTrafficSubTypes(Connection conn) {
		String TABLE_NAME = "ir_traffic_state";
		String DESCRIPTION_COLUMN_NAME = "traffic_state_desc";
		String SUB_TYPE_COLUMN_NAME = "traffic_state_id";
		int IR_TYPE = 8;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateObstacleSubTypes(Connection conn) {
		String TABLE_NAME = "ir_obstacle_type";
		String DESCRIPTION_COLUMN_NAME = "obstacle_type_desc";
		String SUB_TYPE_COLUMN_NAME = "obstacle_type_id";
		int IR_TYPE = 5;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateWeatherSubTypes(Connection conn) {
		String TABLE_NAME = "ir_weather_event";
		String DESCRIPTION_COLUMN_NAME = "weather_event_desc";
		String SUB_TYPE_COLUMN_NAME = "weather_event_id";
		int IR_TYPE = 4;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateVehicleBreakdownSubTypes(Connection conn) {
		String TABLE_NAME = "ir_breakdown_type";
		String DESCRIPTION_COLUMN_NAME = "breakdown_type_desc";
		String SUB_TYPE_COLUMN_NAME = "breakdown_type_id";
		int IR_TYPE = 3;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateRoadworkSubTypes(Connection conn) {
		String TABLE_NAME = "ir_rdwk_type";
		String DESCRIPTION_COLUMN_NAME = "rdwk_type_desc";
		String SUB_TYPE_COLUMN_NAME = "rdwk_type_id";
		int IR_TYPE = 1;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateAccidentSubTypes(Connection conn) {
		String TABLE_NAME = "ir_accident_type";
		String DESCRIPTION_COLUMN_NAME = "acc_type_desc";
		String SUB_TYPE_COLUMN_NAME = "acc_type_id";
		int IR_TYPE = 0;
		populateFromDatabase(conn, TABLE_NAME, DESCRIPTION_COLUMN_NAME, SUB_TYPE_COLUMN_NAME, IR_TYPE);
	}

	private static void populateFromDatabase(Connection conn, String tableName, String descriptionColumnName,
												String subTypeColumnName, int irType) {
		String query = "select " + descriptionColumnName + ", " + subTypeColumnName + " from " + tableName;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			HashMap<Integer, String> subTypeNames = new HashMap<Integer, String>();
			while (rs.next()) {
				String desc = rs.getString(descriptionColumnName) == null ? "" : rs.getString(descriptionColumnName);
				desc = desc.trim();
				int subType = rs.getInt(subTypeColumnName);

				// If the sub type description is not empty
				if (desc.length() > 0) {
					subTypeNames.put(subType, desc);
				}
			}

			// If there are sub type names, store the mapping
			if (subTypeNames.size() > 0) {
				log.info("IR Type: " + irType + ", Number of Sub Types: " + subTypeNames.size());
				irSubTypeNames.put(irType, subTypeNames);
			}
		} catch (Exception ex) {
			log.error(ex);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(stmt);
		}
	}

	/**
	 * Check if the IR Type/Sub Type is allowed to canned Sub Type Name
	 * 
	 * @param irType
	 * @param irSubType
	 * @return
	 */
	public static boolean isAllowedIrTypeSubType(int irType, int irSubType) {

		synchronized (irSubTypeCanning) {

			// Try to get the IR Type
			HashSet<Integer> irSubTypes = irSubTypeCanning.get(irType);
			if (irSubTypes != null) {
				// Try to get the IR Sub Type
				return irSubTypes.contains(irSubType);
			} else {
				return false;
			}
		}
	}

	/**
	 * Retrieve the Sub Type Name from the mapping.<br>
	 * If not available, return null.
	 * 
	 * @param irType
	 * @param subType
	 * @return
	 */
	public static String getIrSubTypeName(int irType, int subType) {

		// Try to get the sub type names based on IR type
		HashMap<Integer, String> subTypeNames = irSubTypeNames.get(irType);
		if (subTypeNames != null) {

			// Try to get the sub type name
			if (subTypeNames.containsKey(subType)) {
				return subTypeNames.get(subType);
			} else {
				return null;
			}

		} else {
			return null;
		}
	}
}
