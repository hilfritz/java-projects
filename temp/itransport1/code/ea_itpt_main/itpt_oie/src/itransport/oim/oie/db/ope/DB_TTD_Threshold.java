package itransport.oim.oie.db.ope;

import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import org.apache.log4j.Logger;

import itransport.TTDThresholdStruct;
import itransport.TTThresholdStruct;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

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
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class DB_TTD_Threshold {
	private static Logger log = Logger.getLogger(DB_TTD_Threshold.class);

	/**
	 * Modifies the threshold struct of an equipment.
	 * 
	 * @param threshold The new threshold
	 * @return Number of rows affected
	 * @throws SQLException
	 */
	public static int updateEquipThreshold(TTDThresholdStruct threshold) throws SQLException {
		log.debug("DB_TTD_Threshold.updateEquipThreshold() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		// Just update the threshold into TTD_THRESHOLD. Assume the equipment is
		// already in
		// the respective equipment tables GIS_TUN_VMS_ATTR & GIS_VMS_ATTR.
		// Ignore the Loc_desc
		try {
			conn = DB_Connection.getOperationConnection();
			update = "update DBO.TTD_THRESHOLD set THRESHOLD = ? where EQUIP_ID = '" + threshold.EQT_ID + "'";

			TTThresholdStruct[] ttthresholdList = threshold.TTT_LIST;
			Object[] ttdobjArray = new Object[ttthresholdList.length];

			// for each TTThreshold, construct the TTThreshold object into a
			// ttthresholdStruct, and into ttdArray
			for (int i = 0; i < ttthresholdList.length; i++) {
				Object[] ttthresholdAttribs = new Object[2]; // 2 fields in
																// TTThresholdStruct
				ttthresholdAttribs[0] = ttthresholdList[i].DESTINATION;
				ttthresholdAttribs[1] = new Integer(ttthresholdList[i].THRESHOLD);

				StructDescriptor sd = StructDescriptor.createDescriptor("DBO.THRESHOLD_OBJ",
						DB_Connection.getPhysicalConnection(conn));
				STRUCT ttthresholdStruct = new STRUCT(sd, DB_Connection.getPhysicalConnection(conn),
						ttthresholdAttribs);

				ttdobjArray[i] = ttthresholdStruct;
			}

			ArrayDescriptor ad;
			ARRAY thresholdARRAY = null;

			// convert the object array into ARRAY
			ad = ArrayDescriptor.createDescriptor("DBO.THRESHOLD_TBL", DB_Connection.getPhysicalConnection(conn));
			thresholdARRAY = new ARRAY(ad, DB_Connection.getPhysicalConnection(conn), ttdobjArray);

			pstmt = conn.prepareStatement(update);
			pstmt.setArray(1, thresholdARRAY);
			count = pstmt.executeUpdate();

			log.debug("DB_TTD_Threshold.updateEquipThreshold() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return count;
	} // end modifyEquipThreshold()

	public static int insertEquipThreshold(TTDThresholdStruct threshold) throws SQLException {
		log.debug("DB_TTD_Threshold.insertEquipThreshold() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		// Just insert the threshold into TTD_THRESHOLD. Assume the equipment is
		// already in
		// the respective equipment tables GIS_TUN_VMS_ATTR & GIS_VMS_ATTR.
		// Ignore the Loc_desc
		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.TTD_THRESHOLD (EQUIP_ID, THRESHOLD) values(?,?)";

			TTThresholdStruct[] ttthresholdList = threshold.TTT_LIST;

			Object[] ttdobjArray = new Object[ttthresholdList.length];
			// for each TTThreshold, construct the TTThreshold object into a
			// ttthresholdStruct, and into ttdArray
			for (int i = 0; i < ttthresholdList.length; i++) {
				Object[] ttthresholdAttribs = new Object[2]; // 2 fields in
																// TTThresholdStruct
				ttthresholdAttribs[0] = ttthresholdList[i].DESTINATION;
				ttthresholdAttribs[1] = new Integer(ttthresholdList[i].THRESHOLD);

				StructDescriptor sd = StructDescriptor.createDescriptor("DBO.THRESHOLD_OBJ",
						DB_Connection.getPhysicalConnection(conn));
				STRUCT ttthresholdStruct = new STRUCT(sd, DB_Connection.getPhysicalConnection(conn),
						ttthresholdAttribs);
				ttdobjArray[i] = ttthresholdStruct;
			}

			// convert the object array into ARRAY
			ArrayDescriptor ad = ArrayDescriptor.createDescriptor("DBO.THRESHOLD_TBL",
					DB_Connection.getPhysicalConnection(conn));
			ARRAY thresholdARRAY = new ARRAY(ad, DB_Connection.getPhysicalConnection(conn), ttdobjArray);

			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, threshold.EQT_ID);
			pstmt.setArray(2, thresholdARRAY);
			count = pstmt.executeUpdate();

			log.debug("DB_TTD_Threshold.insertEquipThreshold() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return count;
	} // end insertEquipThreshold()

	private static LinkedList<TTDThresholdStruct> retrieveAllThresholds(ResultSet rs) throws SQLException {
		String equipID;
		// ARRAY ttthresholdARRAY;
		Array ttthresholdARRAY;
		LinkedList<TTDThresholdStruct> vtr = new LinkedList<TTDThresholdStruct>();
		while (rs.next()) {
			// locDesc = GlobalVars.ChangeNull(rs.getString("LOC_DESC"));
			equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

			TTThresholdStruct[] ttthresholdList;
			ttthresholdARRAY = rs.getArray("THRESHOLD"); // (OracleResultSet)
															// rs).getARRAY("THRESHOLD");

			if (ttthresholdARRAY != null) {
				Object[] thresholdList = (Object[]) ttthresholdARRAY.getArray();
				ttthresholdList = new TTThresholdStruct[thresholdList.length];
				String destination;
				int thresholdVal;

				for (int i = 0; i < thresholdList.length; i++) {
					STRUCT struct = (STRUCT) thresholdList[i];
					Object[] thresholdAttribs = struct.getAttributes();
					if (thresholdAttribs[0] != null) {
						destination = thresholdAttribs[0].toString();
					} else {
						destination = "";
					}
					try {
						thresholdVal = Integer.parseInt(thresholdAttribs[1].toString());
					} catch (NumberFormatException e) {
						ErrorHandling.DBError("Wrong Threshold Value, default value 1000 will be used: equipmentID="
								+ equipID + ",destination=" + destination, e);
						thresholdVal = 1000;
					}
					ttthresholdList[i] = new TTThresholdStruct(destination, (short) thresholdVal);
				} // outer loop - each ttthreshold
			} // end if not null
			else {
				ttthresholdList = new TTThresholdStruct[0];
			}

			TTDThresholdStruct thresholdStruct = new TTDThresholdStruct(equipID, "No Use", ttthresholdList);
			vtr.add(thresholdStruct);
		}
		return vtr;
	} // end retrieveAllThresholds()

	/**
	 * Retrieves all thresholds
	 * 
	 * @return a structure containing all thresholds
	 * @throws SQLException
	 */
	public static TTDThresholdStruct[] retrieveAllThresholds() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		TTDThresholdStruct[] returnStruct = null;

		log.info("DB_TTD_Threshold.retrieveAllThresholds() START");

		try {
			conn = DB_Connection.getOperationConnection();

			final String query = "select EQUIP_ID, THRESHOLD from DBO.TTD_THRESHOLD";

			LinkedList<TTDThresholdStruct> vtr = new LinkedList<TTDThresholdStruct>();
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			vtr.addAll(retrieveAllThresholds(rs));

			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new TTDThresholdStruct[0]);
			} else {
				returnStruct = new TTDThresholdStruct[0];
			}
			log.info("DB_TTD_Threshold.retrieveAllThresholds() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveAllThresholds
}
