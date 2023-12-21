package itransport.tim.diss.sysaw;

import itransport.sysaw.corba.DissemUser;
import itransport.sysaw.corba.DissemUserHolder;
import itransport.sysaw.corba.SysawDissemIR;
import itransport.sysaw.corba.SysawDissemTechAlarm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DissemDbDao {
	private static final int	DEFAULT_PULL_SERVICE_ALLOW_LIMIT	= 1450;

	private static long extractDate(Timestamp date) {
		if (date == null) {
			return -1;
		} else {
			return date.getTime();
		}
	}
	
	public static ArrayList<String>
			getDissemServicesConfiguration(String dataType, String serviceName) throws Exception {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<String> result = new ArrayList<String>();

			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("SELECT DATA_NAME FROM DISSEM_SERVICES WHERE DATA_TYPE = ? AND SERVICE_NAME = ? ORDER BY DATA_NAME");
			psmt.setString(1, dataType);
			psmt.setString(2, serviceName);

			rs = psmt.executeQuery();
			while (rs.next()) {
				result.add(rs.getString("DATA_NAME"));
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in getDissemServicesConfiguration dataType=" + dataType + ", serviceName="
								+ serviceName);
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadDissemPullUser(String userName, DissemUserHolder userHolder) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("select COMPANY_ID, ALLOW_FUNC from COMPANY_INFO WHERE COMPANY_ID = ? ORDER BY ALLOW_FUNC");
			psmt.setString(1, userName);

			rs = psmt.executeQuery();

			DissemUser dissemPullUser = new DissemUser();
			ArrayList<String> dataTypeList = new ArrayList<String>();
			ArrayList<String> cameraIdList = new ArrayList<String>();
			ArrayList<String> staticFileList = new ArrayList<String>();
			String companyId = null;

			boolean isUserExist = false;
			while (rs.next()) {
				isUserExist = true;
				companyId = rs.getString("COMPANY_ID");

				if (rs.getString("ALLOW_FUNC").startsWith("IMAGE_")) {
					cameraIdList.add(rs.getString("ALLOW_FUNC"));
				} else if (rs.getString("ALLOW_FUNC").startsWith("STATIC_")) {
					staticFileList.add(rs.getString("ALLOW_FUNC"));
				} else {
					dataTypeList.add(rs.getString("ALLOW_FUNC"));
				}
			}

			if (isUserExist) {
				dissemPullUser.name = companyId;
				dissemPullUser.dataTypes = dataTypeList.toArray(new String[0]);
				dissemPullUser.cameraIDs = cameraIdList.toArray(new String[0]);
				dissemPullUser.staticFiles = staticFileList.toArray(new String[0]);

				userHolder.value = dissemPullUser;
				result = true;
			} else {
				result = false;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in loadDissemPullUser userName=" + userName);
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadDissemPushUser(String userName, DissemUserHolder userHolder) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("select USER_ID, USER_NAME, USER_IP, PORT_NO, IS_ACTIVE from USER_WS WHERE USER_NAME = ?");
			psmt.setString(1, userName);

			rs = psmt.executeQuery();
			if (rs.next()) {
				DissemUser dissemPushUser = new DissemUser();

				int userId = rs.getInt("USER_ID");
				dissemPushUser.name = rs.getString("USER_NAME");
				dissemPushUser.isActive = rs.getBoolean("IS_ACTIVE");
				dissemPushUser.ipAddress = rs.getString("USER_IP");
				dissemPushUser.portNumber = rs.getInt("PORT_NO");

				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				ArrayList<String> dataTypeList = new ArrayList<String>();
				ArrayList<String> cameraIdList = new ArrayList<String>();
				ArrayList<String> staticFileList = new ArrayList<String>();

				psmt = conn.prepareStatement("select TRAFFIC_INFO_TYPE from USER_WS_CONFIG WHERE USER = ? ORDER BY TRAFFIC_INFO_TYPE");
				psmt.setInt(1, userId);

				rs = psmt.executeQuery();
				while (rs.next()) {
					if (rs.getString("TRAFFIC_INFO_TYPE").startsWith("IMAGE_")) {
						cameraIdList.add(rs.getString("TRAFFIC_INFO_TYPE"));
					} else if (rs.getString("TRAFFIC_INFO_TYPE").startsWith("XML_") ||
							   rs.getString("TRAFFIC_INFO_TYPE").startsWith("FG_")) {
						dataTypeList.add(rs.getString("TRAFFIC_INFO_TYPE"));
					} else if (rs.getString("TRAFFIC_INFO_TYPE").startsWith("STATIC_")) {
						staticFileList.add(rs.getString("TRAFFIC_INFO_TYPE"));
					}
				}

				dissemPushUser.dataTypes = dataTypeList.toArray(new String[0]);
				dissemPushUser.cameraIDs = cameraIdList.toArray(new String[0]);
				dissemPushUser.staticFiles = staticFileList.toArray(new String[0]);

				userHolder.value = dissemPushUser;
				result = true;
			} else {
				result = false;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in loadDissemPushUser userName=" + userName);
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadDissemTmcUser(String userName, DissemUserHolder userHolder) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("select USER_ID, USER_NAME, USER_IP, PORT_NO, IS_ACTIVE from TMC_USER WHERE USER_NAME = ?");
			psmt.setString(1, userName);

			rs = psmt.executeQuery();
			if (rs.next()) {
				DissemUser dissemTmcUser = new DissemUser();

				int userId = rs.getInt("USER_ID");
				dissemTmcUser.name = rs.getString("USER_NAME");
				dissemTmcUser.isActive = rs.getBoolean("IS_ACTIVE");
				dissemTmcUser.ipAddress = rs.getString("USER_IP");
				dissemTmcUser.portNumber = rs.getInt("PORT_NO");

				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				ArrayList<String> dataTypeList = new ArrayList<String>();

				psmt = conn.prepareStatement("select TMC_TYPE from TMC_USER_CONFIG where USER_ID = ? ORDER BY TMC_TYPE");
				psmt.setInt(1, userId);

				rs = psmt.executeQuery();
				while (rs.next()) {
					dataTypeList.add(rs.getString("TMC_TYPE"));
				}

				dissemTmcUser.dataTypes = dataTypeList.toArray(new String[0]);
				dissemTmcUser.cameraIDs = new String[0];
				dissemTmcUser.staticFiles = new String[0];

				userHolder.value = dissemTmcUser;
				result = true;
			} else {
				result = false;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in loadDissemTmcUser userName=" + userName);
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadDissemTpegUser(String userName, DissemUserHolder userHolder) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("select USER_ID, USER_NAME, USER_IP, PORT_NO, IS_ACTIVE from TPEG_USER WHERE USER_NAME = ?");
			psmt.setString(1, userName);

			rs = psmt.executeQuery();
			if (rs.next()) {
				DissemUser dissemTpegUser = new DissemUser();

				int userId = rs.getInt("USER_ID");
				dissemTpegUser.name = rs.getString("USER_NAME");
				dissemTpegUser.isActive = rs.getBoolean("IS_ACTIVE");
				dissemTpegUser.ipAddress = rs.getString("USER_IP");
				dissemTpegUser.portNumber = rs.getInt("PORT_NO");

				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				ArrayList<String> dataTypeList = new ArrayList<String>();

				psmt = conn.prepareStatement("select TPEG_TYPE from TPEG_USER_CONFIG where USER_ID = ? ORDER BY TPEG_TYPE");
				psmt.setInt(1, userId);

				rs = psmt.executeQuery();
				while (rs.next()) {
					dataTypeList.add(rs.getString("TPEG_TYPE"));
				}

				dissemTpegUser.dataTypes = dataTypeList.toArray(new String[0]);
				dissemTpegUser.cameraIDs = new String[0];
				dissemTpegUser.staticFiles = new String[0];

				userHolder.value = dissemTpegUser;
				result = true;
			} else {
				result = false;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in loadDissemTpegUser userName=" + userName);
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean createDissemPullUser(DissemUser newUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from COMPANY_INFO WHERE COMPANY_ID = ?");
			psmt.setString(1, newUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {
				result = false;
				System.out.println("User Name already existed in createDissemPullUser userName=" + newUserAcc.name);
			} else {
				DissemDbConnection.closeStatement(psmt);

				int numOfInsertion = 0;
				psmt = conn.prepareStatement("INSERT INTO COMPANY_INFO (COMPANY_ID, ALLOW_FUNC, ALLOW_LIMIT, ACCESS_DATE, ACCESSED_TIMES) VALUES (?, ?, ?, ?, ?)");

				for (String dataType : newUserAcc.dataTypes) {
					psmt.setString(1, newUserAcc.name);
					psmt.setString(2, dataType);
					psmt.setInt(3, DEFAULT_PULL_SERVICE_ALLOW_LIMIT);
					psmt.setDate(4, null);
					psmt.setInt(5, 0);
					psmt.executeUpdate();
					numOfInsertion++;
				}

				for (String cameraID : newUserAcc.cameraIDs) {
					psmt.setString(1, newUserAcc.name);
					psmt.setString(2, cameraID);
					psmt.setInt(3, DEFAULT_PULL_SERVICE_ALLOW_LIMIT);
					psmt.setDate(4, null);
					psmt.setInt(5, 0);
					psmt.executeUpdate();
					numOfInsertion++;
				}

				for (String staticFile : newUserAcc.staticFiles) {
					psmt.setString(1, newUserAcc.name);
					psmt.setString(2, staticFile);
					psmt.setInt(3, DEFAULT_PULL_SERVICE_ALLOW_LIMIT);
					psmt.setDate(4, null);
					psmt.setInt(5, 0);
					psmt.executeUpdate();
					numOfInsertion++;
				}

				if (numOfInsertion > 0) {
					result = true;
					conn.commit();
				} else {
					DissemDbConnection.rollback(conn);
					throw new Exception("No Services configured in createDissemPullUser userName=" + newUserAcc.name);
				}
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in createDissemPullUser userName=" + newUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean createDissemPushUser(DissemUser newUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from USER_WS WHERE USER_NAME = ?");
			psmt.setString(1, newUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {
				result = false;
				System.out.println("User Name already existed in createDissemPushUser userName=" + newUserAcc.name);
			} else {
				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("select max(USER_ID) from USER_WS");
				rs = psmt.executeQuery();
				rs.next();
				int newUserId = rs.getInt(1) + 1;

				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO USER_WS (USER_ID,USER_NAME,PASSWORD,USER_IP,PORT_NO,IS_ACTIVE,LAST_LOGIN,TRIGGER_XML_PUSH,TRIGGER_STATIC_FILE_PUSH,LAST_CONN_FAILURE,ONE_MINS_TD) VALUES (?,?,?,?,?,?,?,?,?,?,?)");
				psmt.setInt(1, newUserId);
				psmt.setString(2, newUserAcc.name);
				psmt.setString(3, newUserAcc.password);
				psmt.setString(4, newUserAcc.ipAddress);
				psmt.setInt(5, newUserAcc.portNumber);
				psmt.setInt(6, 1);
				psmt.setTimestamp(7, null);
				psmt.setInt(8, 0);
				psmt.setInt(9, 0);
				psmt.setTimestamp(10, null);
				psmt.setInt(11, 0);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO USER_WS_CONFIG (TRAFFIC_INFO_TYPE,USER) VALUES (?,?)");
				for (String dataType : newUserAcc.dataTypes) {
					psmt.setString(1, dataType);
					psmt.setInt(2, newUserId);
					psmt.executeUpdate();
				}

				for (String cameraID : newUserAcc.cameraIDs) {
					psmt.setString(1, cameraID);
					psmt.setInt(2, newUserId);
					psmt.executeUpdate();
				}

				for (String staticFile : newUserAcc.staticFiles) {
					psmt.setString(1, staticFile);
					psmt.setInt(2, newUserId);
					psmt.executeUpdate();
				}

				conn.commit();
				result = true;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in createDissemPushUser userName=" + newUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean createDissemTmcUser(DissemUser newUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from TMC_USER WHERE USER_NAME = ?");
			psmt.setString(1, newUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {
				result = false;
				System.out.println("User Name already existed in createDissemTmcUser userName=" + newUserAcc.name);
			} else {
				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("select max(USER_ID) from TMC_USER");
				rs = psmt.executeQuery();
				rs.next();
				int newUserId = rs.getInt(1) + 1;

				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO TMC_USER (USER_ID,USER_NAME,PASSWORD,USER_IP,PORT_NO,IS_ACTIVE,LAST_LOGIN,TRIGGER_TMC_PUSH,TRIGGER_LOCATION_TABLE_PUSH,LAST_CONN_FAILURE) VALUES (?,?,?,?,?,?,?,?,?,?)");
				psmt.setInt(1, newUserId);
				psmt.setString(2, newUserAcc.name);
				psmt.setString(3, newUserAcc.password);
				psmt.setString(4, newUserAcc.ipAddress);
				psmt.setInt(5, newUserAcc.portNumber);
				psmt.setInt(6, 1);
				psmt.setTimestamp(7, null);
				psmt.setInt(8, 0);
				psmt.setInt(9, 0);
				psmt.setTimestamp(10, null);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO TMC_USER_CONFIG (TMC_TYPE,USER_ID) VALUES (?,?)");
				for (String dataType : newUserAcc.dataTypes) {
					psmt.setString(1, dataType);
					psmt.setInt(2, newUserId);
					psmt.executeUpdate();
				}

				conn.commit();
				result = true;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in createDissemTmcUser userName=" + newUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean createDissemTpegUser(DissemUser newUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from TPEG_USER WHERE USER_NAME = ?");
			psmt.setString(1, newUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {
				result = false;
				System.out.println("User Name already existed in createDissemTpegUser userName=" + newUserAcc.name);
			} else {
				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("select max(USER_ID) from TPEG_USER");
				rs = psmt.executeQuery();
				rs.next();
				int newUserId = rs.getInt(1) + 1;

				DissemDbConnection.closeResultset(rs);
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO TPEG_USER (USER_ID,USER_NAME,PASSWORD,USER_IP,PORT_NO,IS_ACTIVE,LAST_LOGIN,TRIGGER_TPEG_PUSH,LAST_CONN_FAILURE) VALUES (?,?,?,?,?,?,?,?,?)");
				psmt.setInt(1, newUserId);
				psmt.setString(2, newUserAcc.name);
				psmt.setString(3, newUserAcc.password);
				psmt.setString(4, newUserAcc.ipAddress);
				psmt.setInt(5, newUserAcc.portNumber);
				psmt.setInt(6, 1);
				psmt.setTimestamp(7, null);
				psmt.setInt(8, 0);
				psmt.setTimestamp(9, null);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO TPEG_USER_CONFIG (TPEG_TYPE,USER_ID) VALUES (?,?)");
				for (String dataType : newUserAcc.dataTypes) {
					psmt.setString(1, dataType);
					psmt.setInt(2, newUserId);
					psmt.executeUpdate();
				}

				conn.commit();
				result = true;
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in createDissemTpegUser userName=" + newUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean updateDissemPullUser(DissemUser updatedUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from COMPANY_INFO WHERE COMPANY_ID = ? ORDER BY ALLOW_FUNC");
			psmt.setString(1, updatedUserAcc.name);

			rs = psmt.executeQuery();

			ArrayList<String> existingDataTypes = new ArrayList<String>();
			ArrayList<String> existingCameraIDs = new ArrayList<String>();
			ArrayList<String> existingStaticFiles = new ArrayList<String>();
			while (rs.next()) {
				result = true;

				if (rs.getString("ALLOW_FUNC").startsWith("IMAGE_")) {
					existingCameraIDs.add(rs.getString("ALLOW_FUNC"));
				} else if (rs.getString("ALLOW_FUNC").startsWith("STATIC_")) {
					existingStaticFiles.add(rs.getString("ALLOW_FUNC"));
				} else {
					existingDataTypes.add(rs.getString("ALLOW_FUNC"));
				}
			}

			if (result == true) {
				DissemDbConnection.closeStatement(psmt);
				
				if(updatedUserAcc.dataTypes.length == 0 && updatedUserAcc.cameraIDs.length == 0 && updatedUserAcc.staticFiles .length == 0) {
					throw new Exception("No Services configured in updateDissemPullUser userName=" + updatedUserAcc.name);
				}

				List<String> updatedDataTypes = Arrays.asList(updatedUserAcc.dataTypes);
				List<String> updatedCameraIDs = Arrays.asList(updatedUserAcc.cameraIDs);
				List<String> updatedStaticFiles = Arrays.asList(updatedUserAcc.staticFiles);

				ArrayList<String> toBeRemovedDataTypes = new ArrayList<String>(existingDataTypes);
				toBeRemovedDataTypes.removeAll(updatedDataTypes);

				ArrayList<String> toBeRemovedCameraIDs = new ArrayList<String>(existingCameraIDs);
				toBeRemovedCameraIDs.removeAll(updatedCameraIDs);

				ArrayList<String> toBeRemovedStaticFiles = new ArrayList<String>(existingStaticFiles);
				toBeRemovedStaticFiles.removeAll(updatedStaticFiles);

				psmt = conn.prepareStatement("DELETE FROM COMPANY_INFO WHERE COMPANY_ID = ? AND ALLOW_FUNC = ?");

				for (String dataType : toBeRemovedDataTypes) {
					psmt.setString(1, updatedUserAcc.name);
					psmt.setString(2, dataType);
					psmt.executeUpdate();
				}

				for (String cameraID : toBeRemovedCameraIDs) {
					psmt.setString(1, updatedUserAcc.name);
					psmt.setString(2, cameraID);
					psmt.executeUpdate();
				}

				for (String staticFile : toBeRemovedStaticFiles) {
					psmt.setString(1, updatedUserAcc.name);
					psmt.setString(2, staticFile);
					psmt.executeUpdate();
				}

				DissemDbConnection.closeStatement(psmt);

				ArrayList<String> toBeAddedDataTypes = new ArrayList<String>(updatedDataTypes);
				toBeAddedDataTypes.removeAll(existingDataTypes);

				ArrayList<String> toBeAddedCameraIDs = new ArrayList<String>(updatedCameraIDs);
				toBeAddedCameraIDs.removeAll(existingCameraIDs);

				ArrayList<String> toBeAddedStaticFiles = new ArrayList<String>(updatedStaticFiles);
				toBeAddedStaticFiles.removeAll(existingStaticFiles);

				psmt = conn.prepareStatement("INSERT INTO COMPANY_INFO (COMPANY_ID, ALLOW_FUNC, ALLOW_LIMIT, ACCESS_DATE, ACCESSED_TIMES) VALUES (?, ?, ?, ?, ?)");

				for (String dataType : toBeAddedDataTypes) {
					psmt.setString(1, updatedUserAcc.name);
					psmt.setString(2, dataType);
					psmt.setInt(3, DEFAULT_PULL_SERVICE_ALLOW_LIMIT);
					psmt.setDate(4, null);
					psmt.setInt(5, 0);
					psmt.executeUpdate();
				}

				for (String cameraID : toBeAddedCameraIDs) {
					psmt.setString(1, updatedUserAcc.name);
					psmt.setString(2, cameraID);
					psmt.setInt(3, DEFAULT_PULL_SERVICE_ALLOW_LIMIT);
					psmt.setDate(4, null);
					psmt.setInt(5, 0);
					psmt.executeUpdate();
				}

				for (String staticFile : toBeAddedStaticFiles) {
					psmt.setString(1, updatedUserAcc.name);
					psmt.setString(2, staticFile);
					psmt.setInt(3, DEFAULT_PULL_SERVICE_ALLOW_LIMIT);
					psmt.setDate(4, null);
					psmt.setInt(5, 0);
					psmt.executeUpdate();
				}

				conn.commit();
			} else {
				result = false;
				System.out.println("User Name not found in updateDissemPullUser userName=" + updatedUserAcc.name);
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in updateDissemPullUser userName=" + updatedUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean updateDissemPushUser(DissemUser updatedUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from USER_WS WHERE USER_NAME = ?");
			psmt.setString(1, updatedUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {
				int userId = rs.getInt("USER_ID");
				String password = rs.getString("PASSWORD");
				String userIp = rs.getString("USER_IP");
				int portNo = rs.getInt("PORT_NO");

				if (updatedUserAcc.password.length() > 0) {
					password = updatedUserAcc.password;
				}

				if (updatedUserAcc.ipAddress.length() > 0) {
					userIp = updatedUserAcc.ipAddress;
				}

				if (updatedUserAcc.portNumber > 0) {
					portNo = updatedUserAcc.portNumber;
				}
				DissemDbConnection.closeStatement(psmt);
				
				psmt = conn.prepareStatement("UPDATE USER_WS SET PASSWORD = ?, USER_IP = ?, PORT_NO = ? WHERE USER_ID = ?");
				psmt.setString(1, password);
				psmt.setString(2, userIp);
				psmt.setInt(3, portNo);
				psmt.setInt(4, userId);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("DELETE FROM USER_WS_CONFIG WHERE USER = ?");
				psmt.setInt(1, userId);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO USER_WS_CONFIG (TRAFFIC_INFO_TYPE,USER) VALUES (?,?)");
				for (String dataType : updatedUserAcc.dataTypes) {
					psmt.setString(1, dataType);
					psmt.setInt(2, userId);
					psmt.executeUpdate();
				}

				for (String cameraID : updatedUserAcc.cameraIDs) {
					psmt.setString(1, cameraID);
					psmt.setInt(2, userId);
					psmt.executeUpdate();
				}

				for (String staticFile : updatedUserAcc.staticFiles) {
					psmt.setString(1, staticFile);
					psmt.setInt(2, userId);
					psmt.executeUpdate();
				}

				conn.commit();
				result = true;
			} else {
				result = false;
				System.out.println("User Name not found in updateDissemPushUser userName=" + updatedUserAcc.name);
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in updateDissemPushUser userName=" + updatedUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean updateDissemTmcUser(DissemUser updatedUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from TMC_USER WHERE USER_NAME = ?");
			psmt.setString(1, updatedUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {

				int userId = rs.getInt("USER_ID");
				String password = rs.getString("PASSWORD");
				String userIp = rs.getString("USER_IP");
				int portNo = rs.getInt("PORT_NO");

				if (updatedUserAcc.password.length() > 0) {
					password = updatedUserAcc.password;
				}

				if (updatedUserAcc.ipAddress.length() > 0) {
					userIp = updatedUserAcc.ipAddress;
				}

				if (updatedUserAcc.portNumber > 0) {
					portNo = updatedUserAcc.portNumber;
				}
				DissemDbConnection.closeStatement(psmt);
				
				psmt = conn.prepareStatement("UPDATE TMC_USER SET PASSWORD = ?, USER_IP = ?, PORT_NO = ? WHERE USER_ID = ?");
				psmt.setString(1, password);
				psmt.setString(2, userIp);
				psmt.setInt(3, portNo);
				psmt.setInt(4, userId);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("DELETE FROM TMC_USER_CONFIG WHERE USER_ID = ?");
				psmt.setInt(1, userId);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO TMC_USER_CONFIG (TMC_TYPE,USER_ID) VALUES (?,?)");
				for (String dataType : updatedUserAcc.dataTypes) {
					psmt.setString(1, dataType);
					psmt.setInt(2, userId);
					psmt.executeUpdate();
				}

				conn.commit();
				result = true;
			} else {
				result = false;
				System.out.println("User Name not found in updateDissemTmcUser userName=" + updatedUserAcc.name);
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in updateDissemTmcUser userName=" + updatedUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean updateDissemTpegUser(DissemUser updatedUserAcc) throws Exception {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("select * from TPEG_USER WHERE USER_NAME = ?");
			psmt.setString(1, updatedUserAcc.name);

			rs = psmt.executeQuery();
			if (rs.next()) {

				int userId = rs.getInt("USER_ID");
				String password = rs.getString("PASSWORD");
				String userIp = rs.getString("USER_IP");
				int portNo = rs.getInt("PORT_NO");

				if (updatedUserAcc.password.length() > 0) {
					password = updatedUserAcc.password;
				}

				if (updatedUserAcc.ipAddress.length() > 0) {
					userIp = updatedUserAcc.ipAddress;
				}

				if (updatedUserAcc.portNumber > 0) {
					portNo = updatedUserAcc.portNumber;
				}
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("UPDATE TPEG_USER SET PASSWORD = ?, USER_IP = ?, PORT_NO = ? WHERE USER_ID = ?");
				psmt.setString(1, password);
				psmt.setString(2, userIp);
				psmt.setInt(3, portNo);
				psmt.setInt(4, userId);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("DELETE FROM TPEG_USER_CONFIG WHERE USER_ID = ?");
				psmt.setInt(1, userId);
				psmt.executeUpdate();
				DissemDbConnection.closeStatement(psmt);

				psmt = conn.prepareStatement("INSERT INTO TPEG_USER_CONFIG (TPEG_TYPE,USER_ID) VALUES (?,?)");
				for (String dataType : updatedUserAcc.dataTypes) {
					psmt.setString(1, dataType);
					psmt.setInt(2, userId);
					psmt.executeUpdate();
				}

				conn.commit();
				result = true;
			} else {
				result = false;
				System.out.println("User Name not found in updateDissemTpegUser userName=" + updatedUserAcc.name);
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in updateDissemTpegUser userName=" + updatedUserAcc.name);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static ArrayList<SysawDissemTechAlarm> loadAlarms() throws Exception {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<SysawDissemTechAlarm> result = new ArrayList<SysawDissemTechAlarm>();

			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("SELECT ALARM_ID, DISPLAYABLE, TYPE, JUNCTION_NAME, MSG, START_TIME, END_TIME, NODE_ID FROM TECHNICAL_ALARM");
			
			rs = psmt.executeQuery();
			while (rs.next()) {
				SysawDissemTechAlarm alarm = new SysawDissemTechAlarm();
				
				alarm.id = rs.getString("ALARM_ID");
				alarm.isHidden = rs.getBoolean("DISPLAYABLE");
				alarm.type = rs.getByte("TYPE");
				alarm.road_name = rs.getString("JUNCTION_NAME");
				alarm.msg = rs.getString("MSG");
				alarm.s_dt = extractDate(rs.getTimestamp("START_TIME"));
				alarm.e_dt = extractDate(rs.getTimestamp("END_TIME"));
				alarm.node_id = rs.getInt("NODE_ID");
				
				result.add(alarm);
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in loadAlarms");
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static ArrayList<SysawDissemIR> loadIRs() throws Exception {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<SysawDissemIR> result = new ArrayList<SysawDissemIR>();

			conn = DissemDbConnection.getConnection();

			psmt = conn.prepareStatement("SELECT IR_ID, DISPLAYABLE, TYPE, ROADNAME, MSG, START_DATE, END_DATE, UP_POINT, DN_POINT, SOURCE FROM INCIDENT");
			
			rs = psmt.executeQuery();
			while (rs.next()) {
				SysawDissemIR ir = new SysawDissemIR();
				
				ir.id = rs.getInt("IR_ID");
				ir.isHidden = rs.getBoolean("DISPLAYABLE");
				ir.type = rs.getByte("TYPE");
				ir.road_name = rs.getString("ROADNAME");
				ir.msg = rs.getString("MSG");
				
				ir.s_dt = extractDate(rs.getTimestamp("START_DATE"));
				ir.e_dt = extractDate(rs.getTimestamp("END_DATE"));
				
				ir.up_point = rs.getFloat("UP_POINT");
				ir.dn_point = rs.getFloat("DN_POINT");
				ir.source = rs.getByte("SOURCE");
				
				result.add(ir);
			}

			return result;
		} catch (Exception e) {
			System.out.println("Error in loadIRs");
			e.printStackTrace();
			throw e;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean updateAlarm(String alrmID, boolean newStatus) {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("UPDATE TECHNICAL_ALARM SET DISPLAYABLE = ? WHERE ALARM_ID = ?");
			psmt.setBoolean(1, newStatus);
			psmt.setString(2, alrmID);

			if (psmt.executeUpdate() == 0) {
				result = false;
			} else {
				result = true;
			}
			conn.commit();

			return result;
		} catch (Exception e) {
			System.out.println("Error in updateAlarm alrmID=" + alrmID + ", newStatus=" + newStatus);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean updateIR(int irID, boolean newStatus) {
		boolean result = false;

		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);

			psmt = conn.prepareStatement("UPDATE INCIDENT SET DISPLAYABLE = ? WHERE IR_ID = ?");
			psmt.setBoolean(1, newStatus);
			psmt.setInt(2, irID);

			if (psmt.executeUpdate() == 0) {
				result = false;
			} else {
				result = true;
			}
			conn.commit();

			return result;
		} catch (Exception e) {
			System.out.println("Error in updateIR irID=" + irID + ", newStatus=" + newStatus);
			e.printStackTrace();
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}
}
