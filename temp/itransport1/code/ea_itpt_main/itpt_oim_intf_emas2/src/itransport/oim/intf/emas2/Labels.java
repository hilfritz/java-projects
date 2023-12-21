package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.IR_Label_Struct;
import itransport.IR_Label_Struct_SeqHolder;

public class Labels {
	private static Logger log = Logger.getLogger(Labels.class);

	public static int createNewLabel(int label_type, int label_id, String label, int label_position) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sqlCheck = "SELECT COUNT(*) FROM LABEL_TYPE WHERE LBT_CODE = ?";
		final String sql = "INSERT INTO LABEL ( LACO, LAB_LAB, LAB_POS, LBT_CODE ) VALUES ( ?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sqlCheck);
			pstmt.setInt(1, label_type);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int count = rs.getInt(1);
				if (count == 0) {
					log.error("createNewLabel Failed, label_type is unknown.");
					return GlobalVars.RETURN_FAILED;
				}
				DB_Connection.close(rs);
				DB_Connection.close(pstmt);

				pstmt = conn.prepareStatement(sql);
				pstmt.setInt(1, label_id);
				pstmt.setString(2, label);
				pstmt.setInt(3, label_position);
				pstmt.setInt(4, label_type);

				pstmt.executeUpdate();
				conn.commit();
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error("createNewLabel Failed, cannot get the count of label_type: " + label_type);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("createNewLabel Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int deleteLabel(int label_type, int label_id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sqlCheck = "SELECT COUNT(*) FROM LABEL_TYPE WHERE LBT_CODE = ?";
		final String sql = "DELETE FROM LABEL WHERE LBT_CODE = ? AND LACO = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sqlCheck);
			pstmt.setInt(1, label_type);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int count = rs.getInt(1);
				if (count == 0) {
					log.error("deleteLabel Failed, label_type is unknown.");
					return GlobalVars.RETURN_FAILED;
				}
				DB_Connection.close(rs);
				DB_Connection.close(pstmt);

				pstmt = conn.prepareStatement(sql);
				pstmt.setInt(1, label_type);
				pstmt.setInt(2, label_id);

				pstmt.executeUpdate();
				conn.commit();
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error("deleteLabel Failed, cannot get the count of label_type: " + label_type);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("deleteLabel Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int modifyLabel(int label_type, int label_id, String label, int label_position) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sqlCheck = "SELECT COUNT(*) FROM LABEL_TYPE WHERE LBT_CODE = ?";
		final String sql = "UPDATE LABEL SET LAB_LAB = ?, LAB_POS = ? WHERE LBT_CODE = ? AND LACO = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sqlCheck);
			pstmt.setInt(1, label_type);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int count = rs.getInt(1);
				if (count == 0) {
					log.error("modifyLabel Failed, label_type is unknown.");
					return GlobalVars.RETURN_FAILED;
				}
				DB_Connection.close(rs);
				DB_Connection.close(pstmt);

				pstmt = conn.prepareStatement(sql);
				pstmt.setString(1, label);
				pstmt.setInt(2, label_position);
				pstmt.setInt(3, label_type);
				pstmt.setInt(4, label_id);

				pstmt.executeUpdate();
				conn.commit();
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error("modifyLabel Failed, cannot get the count of label_type: " + label_type);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("modifyLabel Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getLabels(int label_type, IR_Label_Struct_SeqHolder seq) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sqlCheck = "SELECT COUNT(*) FROM LABEL_TYPE WHERE LBT_CODE = ?";
		final String sql = "SELECT LACO, LAB_LAB FROM LABEL WHERE LBT_CODE = ? ORDER BY LAB_POS DESC";
		seq.value = new IR_Label_Struct[0];
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sqlCheck);
			pstmt.setInt(1, label_type);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int count = rs.getInt(1);
				if (count == 0) {
					log.error("modifyLabel Failed, label_type is unknown.");
					return GlobalVars.RETURN_FAILED;
				}
				DB_Connection.close(rs);
				DB_Connection.close(pstmt);

				pstmt = conn.prepareStatement(sql);
				pstmt.setInt(1, label_type);
				rs = pstmt.executeQuery();

				List<IR_Label_Struct> r = new LinkedList<IR_Label_Struct>();
				while (rs.next()) {
					IR_Label_Struct item = new IR_Label_Struct();
					item.label_id = rs.getShort(1);
					item.label_desc = rs.getString(2);
					r.add(item);
				}
				seq.value = r.toArray(new IR_Label_Struct[r.size()]);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error("modifyLabel Failed, cannot get the count of label_type: " + label_type);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("modifyLabel Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
