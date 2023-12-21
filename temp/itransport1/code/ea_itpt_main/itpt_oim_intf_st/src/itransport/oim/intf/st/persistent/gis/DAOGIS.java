package itransport.oim.intf.st.persistent.gis;

import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.helper.EquipStatusHelper;
import itransport.utils.DB_Connection;
import itransportITPMS.EquipStatusData;
import itransportITPMS.PlantReadingData;
import itransportITPMS.stRBBI_CurrMsg;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;

/**
 * <p>
 * Title: DAOGIS
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class DAOGIS {
	private static Logger log = Logger.getLogger(DAOGIS.class);

	public int updateVMSMsgPageData(final String equipID, final IDLEntity[] sData) throws SQLException {

		String[] message = EquipStatusHelper.formatVMSMsgPageDataForGIS(sData);

		if (message == null) {
			log.info("update(AVMSMsgPageData[]) error, data value is invalid! ");
			return Constant.FAILURE_DATA_FORMAT;
		}

		String[] UpdateVMS_DISP_MSG_SQL = new String[] {
				"UPDATE GISDBO.GIS_ST_VMS SET PAGE_FLAG = ?, PAGE_MSG = ?, FLASH_MODE = ? WHERE EQT_ID = ?",
				"UPDATE GISDBO.GIS_ST_TUN_VMS SET PAGE_FLAG = ?, PAGE_MSG = ?, FLASH_MODE = ? WHERE EQT_ID = ?" };

		Connection conn = null;
		PreparedStatement ps = null;
		int results = 0;

		try {
			conn = itransport.utils.DB_Connection.getOperationConnection(false);

			for (int i = 0; i < UpdateVMS_DISP_MSG_SQL.length; i++) {
				ps = conn.prepareStatement(UpdateVMS_DISP_MSG_SQL[i]);
				ps.setString(1, message[0].toString()); // msgType
				ps.setString(2, message[1].toString()); // msg
				ps.setString(3, message[2].toString()); // flash mode
				ps.setString(4, equipID);
				results += ps.executeUpdate();
				ps.close();
			}

			if (results != UpdateVMS_DISP_MSG_SQL.length) {
				log.warn("updateVMSMsgPageData - " + equipID + " no row updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}

			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updateVMSMsgPageData failed - " + equipID + "," + sData, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	public int updateVMSCurrDimLvl(final String equipID, short dimLevel, byte dimMode) throws SQLException {
		return updateCurrDimLvl(new String[] { "GISDBO.GIS_ST_TUN_VMS", "GISDBO.GIS_ST_VMS" }, equipID, dimLevel,
				dimMode);
	}

	public int updatLUSCurrDimLvl(final String equipID, short dimLevel, byte dimMode) throws SQLException {
		return updateCurrDimLvl(new String[] { "GISDBO.GIS_ST_TUN_LUS" }, equipID, dimLevel, dimMode);
	}

	public int updatTSSCurrDimLvl(final String equipID, short dimLevel, byte dimMode) throws SQLException {
		return updateCurrDimLvl(new String[] { "GISDBO.GIS_ST_TUN_VMS" }, equipID, dimLevel, dimMode);
	}
	
	private int updateCurrDimLvl(final String[] gisTables, final String equipID, short dimLevel, byte dimMode)
			throws SQLException {
		String mode;
		if (dimMode == (byte) 65) {
			mode = "A"; // 65 is 'A'
		} else {
			mode = "M";
		}
		String[] strArray = new String[gisTables.length];

		if (dimMode == (byte) 65) {
			for (int i = 0; i < gisTables.length; i++) {
				strArray[i] = "UPDATE " + gisTables[i] + " SET DIM_MODE = ? WHERE EQT_ID = ?";
			}
		} else {
			for (int i = 0; i < gisTables.length; i++) {
				strArray[i] = "UPDATE " + gisTables[i] + " SET DIM_LEVEL = ? , DIM_MODE = ? WHERE EQT_ID = ?";
			}
		}

		Connection conn = null;
		PreparedStatement ps = null;
		int results = 0;

		try {
			// conn = this.getConnection(false);
			conn = DB_Connection.getOperationConnection(false);

			for (int i = 0; i < strArray.length; i++) {
				ps = conn.prepareStatement(strArray[i]);
				if (dimMode == (byte) 65) {
					ps.setString(1, mode);
					ps.setString(2, equipID);
				} else {
					ps.setShort(1, dimLevel);
					ps.setString(2, mode);
					ps.setString(3, equipID);
				}
				results += ps.executeUpdate();
				ps.close();
			}

			if (results != strArray.length) {
				log.warn("updateVMSCurrDimLvl - " + equipID + " no row updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}
			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updateVMSCurrDimLvl failed - " + equipID, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	/**
	 * Update LUS status
	 * 
	 * @param equipID
	 * @param sData
	 * @param which
	 * @return
	 * @throws SQLException
	 */

	public synchronized int updateLUSStatus(final String equipID, final short sData) throws SQLException {

		Connection conn = null;
		PreparedStatement ps = null;
		final int result;

		try {
			conn = DB_Connection.getOperationConnection(false);

			ps = conn.prepareStatement("UPDATE GISDBO.GIS_ST_TUN_LUS SET DISP_STATUS = ? WHERE EQT_ID = ?");
			ps.setShort(1, sData);
			ps.setString(2, equipID);
			result = ps.executeUpdate();

			if (result != 1) {
				log.warn("updateLUSStatus - " + equipID + " invalid number of rows updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}
			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updateLUSStatus failed - " + equipID + "," + sData, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}
	
	/**
	 * Update TS status
	 * 
	 * @param equipID
	 * @param sData
	 * @param which
	 * @return
	 * @throws SQLException
	 */

	public synchronized int updateTSSStatus(final String equipID, final short sData) throws SQLException {

		Connection conn = null;
		PreparedStatement ps = null;
		final int result;

		try {
			conn = DB_Connection.getOperationConnection(false);

			ps = conn.prepareStatement("UPDATE GISDBO.GIS_ST_TUN_VMS SET STATUS = ? WHERE EQT_ID = ?");
			ps.setShort(1, sData);
			ps.setString(2, equipID);
			result = ps.executeUpdate();

			if (result != 1) {
				log.warn("updateTSSStatus - " + equipID + " invalid number of rows updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}
			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updateTSSStatus failed - " + equipID + "," + sData, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	/**
	 * Update ETS status
	 * 
	 * @param equipID
	 * @param sData
	 * @param which
	 * @return
	 * @throws SQLException
	 */

	public synchronized int updateETSStatus(final String equipID, final short sData) throws SQLException {

		Connection conn = null;
		PreparedStatement ps = null;
		final int result;

		try {
			conn = DB_Connection.getOperationConnection(false);

			ps = conn.prepareStatement("UPDATE GISDBO.GIS_ST_TUN_PHONE SET STATUS = ? WHERE EQT_ID = ?");
			ps.setShort(1, sData);
			ps.setString(2, equipID);
			result = ps.executeUpdate();

			if (result != 1) {
				log.warn("updateETSStatus - " + equipID + " invalid number of rows updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}
			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updateETSStatus failed - " + equipID + "," + sData, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}
	
	public synchronized int updateIASCStatus(final String equipID, final short sData) throws SQLException {

		Connection conn = null;
		PreparedStatement ps = null;
		final int result;

		try {
			conn = DB_Connection.getOperationConnection(false);

			ps = conn.prepareStatement("UPDATE GISDBO.GIS_ST_PLANT_IAS SET STATUS = ? WHERE EQT_ID = ?");
			ps.setShort(1, sData);
			ps.setString(2, equipID);
			result = ps.executeUpdate();

			if (result != 1) {
				log.warn("updateIASCStatus - " + equipID + " invalid number of rows updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}
			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updateIASCStatus failed - " + equipID + "," + sData, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}
	
	/**
	 * Update PLC equipment
	 * 
	 * @param equipID
	 * @param sData
	 * @param which
	 * @throws SQLException
	 */

	public synchronized int updatePLCStatus(EquipStatusData sData) throws SQLException {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String tableName = "";
		String columnName = "";
		try {
			conn = DB_Connection.getOperationConnection(false);

			// Search for the tables / columns to update
			ps = conn.prepareStatement("SELECT GIS_TABLE, GIS_COLUMN, GIS_COLUMN_TYPE "
					+ "from ST_EQUIP_STATUS where CLASS_ID = ? and TAG = ?");
			ps.setString(1, sData.equipType);
			ps.setString(2, sData.statusCode);
			rs = ps.executeQuery();

			Map<String, String> sqls = new HashMap<String, String>();
			while (rs.next()) {
				tableName = rs.getString("GIS_TABLE");
				columnName = rs.getString("GIS_COLUMN");
				
				String sql = "UPDATE " + tableName + " SET " + columnName
						+ "=? WHERE EQT_ID=?";
				sqls.put(sql, rs.getString("GIS_COLUMN_TYPE"));
			}
			rs.close();
			ps.close();

			// Extract status value
			String data = sData.statusValue.extract_string();

			// Execute queries
			int results = 0;
			for (String sql : sqls.keySet()) {
				ps = conn.prepareStatement(sql);

				if ("BIT".equals(sqls.get(sql))) {
					int val = Integer.parseInt(data, 2);
					ps.setString(1, Integer.toString(val));
				} else {
					ps.setString(1, data);
				}
				ps.setString(2, sData.equipID);

				int result = ps.executeUpdate();
				results += result;
				log.debug(sql + " ==> " + result + " rows updated.");
				ps.close();
			}

			if (results == 0) {
				log.warn(sData.equipID + " (" + sData.equipType + "/" + sData.statusCode
						+ ") nothing was updated in GIS table:" + tableName + " column:" + columnName );
			} else {
				log.info(sData.equipID + " (" + sData.equipType + "/" + sData.statusCode
						+ "/" + data + ") was updated in GIS table:" + tableName + " column:" + columnName);
			}
			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException("updatePLCStatus failed - " + sData, ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	/**
	 * Update plant reading
	 * 
	 * @param equipID
	 * @param readingValue
	 * @param which
	 * @return
	 * @throws SQLException
	 */

	public synchronized int updateReadingValue(PlantReadingData reading) throws SQLException {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			final float readingValue = reading.readingValue.extract_float();

			conn = DB_Connection.getOperationConnection(false);

			// Search for the tables / columns to update
			ps = conn.prepareStatement("SELECT GIS_TABLE, GIS_COLUMN "
					+ "from ST_EQUIP_READINGS where CLASS_ID = ? and TAG = ?");
			ps.setString(1, reading.equipType);
			ps.setString(2, reading.readingCode);
			rs = ps.executeQuery();

			List<String> sqls = new LinkedList<String>();
			while (rs.next()) {
				sqls.add("UPDATE " + rs.getString("GIS_TABLE") + " SET " + rs.getString("GIS_COLUMN")
						+ "=? WHERE EQT_ID=?");
			}
			rs.close();
			ps.close();

			int results = 0;
			for (String sql : sqls) {

				// Update the table
				ps = conn.prepareStatement(sql);
				ps.setFloat(1, readingValue);
				ps.setString(2, reading.equipID);

				int result = ps.executeUpdate();
				results += result;
				log.debug(sql + " ==> " + result + " rows updated.");
				ps.close();
			}

			if (results == 0) {
				log.warn(reading.equipID + " (" + reading.equipType + "/" + reading.readingCode
						+ ") nothing was updated in GIS table");
			}

			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			log.error("updateReadingValue failed - " + reading, ex);
			DB_Connection.close(conn, ps, rs);
			throw new SQLException(ex.getMessage(), ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	public synchronized int updateRBBI_RecMsg(Tunnel tunnel, String title, String descText, int zone, String filename,
			int msgID) throws SQLException {

		final String sql = "UPDATE DBO.RBBI_MESSAGE SET MSG_TITLE = ?, MSG_TEXT = ?, MSG_ZONE = ?, MSG_FILENAME = ? "
				+ "WHERE MSG_ID = ? AND ZONE_ID = ?";

		Connection conn = null;
		PreparedStatement ps = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(sql);
			ps.setString(1, title);
			ps.setString(2, descText);
			ps.setInt(3, zone);
			ps.setString(4, filename);
			ps.setInt(5, msgID);
			ps.setShort(6, tunnel.getZoneID());

			final int result = ps.executeUpdate();
			if (result == 0) {
				log.warn("updateRBBI_RecMsg failed!  no row has been updated!");
				conn.rollback();
				return Constant.FAILURE_DATA_FORMAT;
			}

			conn.commit();
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException(ex.getMessage(), ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	public List<String> getVMS_EquipmentIdByType(final String type) throws SQLException {

		List<String> result = new ArrayList<String>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = DB_Connection.getOperationConnection(true);
			ps = conn.prepareStatement("SELECT EQT_ID FROM GISDBO.GIS_ST_VMS where TYPE = ?");
			ps.setString(1, type);
			rs = ps.executeQuery();

			while (rs.next()) {
				result.add(rs.getString(1));
			}

		} catch (final Exception ex) {
			throw new SQLException("getVMS_EquipmentIdByType(" + type + ") failed", ex);
		} finally {
			DB_Connection.close(conn, ps, rs);
		}
		return result;
	}
	
	public int updateRBBI_DBStatus(final String equipID, final int newStatus) throws SQLException{
		final String sql = "UPDATE GISDBO.GIS_ST_TUN_RBBI SET STATUS = ? "
			+ "WHERE EQT_ID = ?";

		Connection conn = null;
		PreparedStatement ps = null;
	
		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(sql);
			ps.setInt(1, newStatus);
			ps.setString(2, equipID);
	
			final int result = ps.executeUpdate();
			if (result == 0) {
				log.warn("updateRBBI_RecMsg failed!  no row has been updated!");
				conn.rollback();
				return Constant.FAILURE;
			}
	
			conn.commit();
			return Constant.SUCCESS;
	
		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException(ex.getMessage(), ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}
}