package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Persist current logged-in IW users
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_Curr_Login_Info {

	private static String changeToString(byte[] zone_id) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < zone_id.length; i++) {
			sb.append(zone_id[i]);
			sb.append(',');
		}
		return sb.toString();
	}

	private static byte[] changeToByteArray(String zone_id) {
		StringTokenizer st = new StringTokenizer(zone_id, ",");
		List<String> list = new LinkedList<String>();
		while (st.hasMoreTokens()) {
			list.add(st.nextToken());
		}
		byte[] ret = new byte[list.size()];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = Byte.parseByte(list.get(i));
		}
		return ret;
	}

	public static void save(UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.CURR_LOGIN_INFO(IW_ID,USER_ID,ZONE_ID,PROFILE_ID,PROFILE_DESC,TRAINING_FLAG) VALUES (?,?,?,?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String zone_id = changeToString(user_profile.getZoneID());

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, user_profile.getIwID()); // iw id
			st.setString(i++, user_profile.getUserID()); // user id
			st.setString(i++, zone_id); // zone id
			st.setString(i++, user_profile.getProfileID()); // profile id
			st.setString(i++, user_profile.getProfileDescription()); // profile
																		// desc
			st.setShort(i++, user_profile.getTrainingFlag()); // trainning flag
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static void update(UserProfile user_profile) throws SQLException {
		try {
			delete(user_profile.getUserID());
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		save(user_profile);
	}

	public static void delete(UserProfile user_profile) throws SQLException {
		delete(user_profile.getUserID());
	}

	public static void delete(String user_id) throws SQLException {
		final String sql = "DELETE FROM dbo.CURR_LOGIN_INFO WHERE USER_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, user_id); // user id
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static UserProfile[] getAll() {
		final String sql = "SELECT IW_ID,USER_ID,ZONE_ID,PROFILE_ID,PROFILE_DESC,TRAINING_FLAG FROM dbo.CURR_LOGIN_INFO";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UserProfile> list = new LinkedList<UserProfile>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				String iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				String userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				byte[] zoneID = changeToByteArray(GlobalVars.ChangeNull(rs.getString("ZONE_ID")));

				String profileID = GlobalVars.ChangeNull(rs.getString("PROFILE_ID"));
				String profileDescription = GlobalVars.ChangeNull(rs.getString("PROFILE_DESC"));
				short training = rs.getShort("TRAINING_FLAG");

				UserProfile user_profile = new UserProfile(userID, iwID, profileDescription, profileID, zoneID,
						training);
				list.add(user_profile);
			} // while(rs.next())
			return list.toArray(new UserProfile[0]);
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new UserProfile[0];
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static void deleteAll() throws SQLException {
		final String sql = "DELETE FROM dbo.CURR_LOGIN_INFO";
		Connection con = null;
		Statement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.createStatement();
			st.execute(sql);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

}
