package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Struct;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;

import itransport.IP_Struct;
import itransport.structIPCmd;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: To persistant IP
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang , May 05, 2004
 * @version 1.0
 */

public class DB_IP {

	public static void save(int ir_id, int ip_id, int glideRelatedIPFlag, long issue_date, structIPCmd[] cmd)
			throws SQLException {
		final String sql = "INSERT INTO DBO.IP (IR_ID,IP_ID,GlideRelatedIPFlag,Issue_Date,IP_CMD_LIST) VALUES(?,?,?,?,?)";

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection();
			// for each structIPCmd, fill its contents into one record (of type
			// activated_ip_obj)
			Object[] ip_record = new Object[cmd.length];
			for (int i = 0; i < cmd.length; i++) {
				Object[] ip_column = new Object[7]; // 7 fields in
													// activated_ip_obj;
				ip_column[0] = new Integer(cmd[i].cmd_id);
				ip_column[1] = cmd[i].sys_id;
				ip_column[2] = cmd[i].eqt_ctrl_type;

				ip_column[3] = cmd[i].eqt_site_id;
				ip_column[4] = cmd[i].cmd_parameter_list;
				ip_column[5] = cmd[i].cmd_status;

				ip_column[6] = new Integer(cmd[i].ack);

				// change ip_column from Object[] to record of type
				// DBO.ACTIVATED_IP_OBJ (case sensitive)
				StructDescriptor desc = StructDescriptor.createDescriptor("DBO.ACTIVATED_IP_OBJ",
						DB_Connection.getPhysicalConnection(conn));
				ip_record[i] = new STRUCT(desc, DB_Connection.getPhysicalConnection(conn), ip_column);
			}

			// convert ip_record (an array of Object) into type
			// DBO.ACTIVATED_IP_TBL (case sensitive)
			ArrayDescriptor ad = ArrayDescriptor.createDescriptor("DBO.ACTIVATED_IP_TBL",
					DB_Connection.getPhysicalConnection(conn));
			ARRAY cmdARRAY = new ARRAY(ad, DB_Connection.getPhysicalConnection(conn), ip_record);

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ir_id);
			pstmt.setInt(2, ip_id);
			pstmt.setInt(3, glideRelatedIPFlag);

			pstmt.setTimestamp(4, new Timestamp(issue_date));
			pstmt.setArray(5, cmdARRAY);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static IP_Struct[] retrieveAll() throws SQLException {
		final String sql = "SELECT IR_ID, IP_ID,GlideRelatedIPFlag, Issue_Date, IP_CMD_LIST FROM DBO.IP";
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getOperationConnection();
			LinkedList<IP_Struct> list = new LinkedList<IP_Struct>();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				IP_Struct ip = new IP_Struct();
				ip.ir_id = rs.getInt("IR_ID");
				ip.ip_id = rs.getInt("IP_ID");
				ip.glideRelatedIPFlag = rs.getInt("GlideRelatedIPFlag");

				ip.issue_date = GlobalVars.ChangeNull(rs.getTimestamp("Issue_Date")).getTime();

				// get the nested table "activated_ip_tbl"
				ARRAY ip_tbl = (ARRAY) rs.getObject("IP_CMD_LIST");

				if (ip_tbl != null) {
					// get the records in "activated_ip_tbl"
					Object[] ip_elem = (Object[]) ip_tbl.getArray();
					ip.cmd_list = getIPCmdList(ip_elem);
					// ip.cmd_list = new structIPCmd[ip_elem.length];
					// for (int i = 0; i < ip_elem.length; i++) {
					// //get each column from every record
					// Object[] attr = ((STRUCT) ip_elem[i]).getAttributes();
					// ip.cmd_list[i] = new structIPCmd(); //remember to call
					// new structIPCmd() !
					// ip.cmd_list[i].cmd_id =
					// Integer.parseInt(attr[0].toString());
					// ip.cmd_list[i].sys_id = (attr[1] == null ? "" :
					// attr[1].toString());
					// ip.cmd_list[i].eqt_ctrl_type = (attr[2] == null ? "" :
					// attr[2].toString());
					//
					// ip.cmd_list[i].eqt_site_id = (attr[3] == null ? "" :
					// attr[3].toString());
					// ip.cmd_list[i].cmd_parameter_list = (attr[4] == null ? ""
					// : attr[4].toString());
					// ip.cmd_list[i].cmd_status = (attr[5] == null ? "" :
					// attr[5].toString());
					//
					// ip.cmd_list[i].ack =
					// Integer.parseInt(attr[6].toString());
					// }//for
					list.add(ip);
				} else {
					ip.cmd_list = new structIPCmd[0];
				}
			}
			return list.toArray(new IP_Struct[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static structIPCmd[] getIPCmdList(Object[] ip_elem) throws SQLException {
		Map<Integer, structIPCmd> map = new TreeMap<Integer, structIPCmd>();
		for (int i = 0; i < ip_elem.length; i++) { // for each record
			// get each column
			// Object[] attr = ((STRUCT) ip_elem[i]).getAttributes();//oracle
			// specific
			Object[] attr = ((Struct) ip_elem[i]).getAttributes(); // jdbc
																	// general
			structIPCmd cmd_list = new structIPCmd(); // remember to call new
														// structIPCmd() !

			cmd_list.cmd_id = Integer.parseInt(attr[0].toString());
			cmd_list.sys_id = (attr[1] == null ? "" : attr[1].toString());
			cmd_list.eqt_ctrl_type = (attr[2] == null ? "" : attr[2].toString());

			cmd_list.eqt_site_id = (attr[3] == null ? "" : attr[3].toString());
			cmd_list.cmd_parameter_list = (attr[4] == null ? "" : attr[4].toString());
			cmd_list.cmd_status = (attr[5] == null ? "" : attr[5].toString());

			cmd_list.ack = Integer.parseInt(attr[6].toString());
			map.put(new Integer(cmd_list.cmd_id), cmd_list);
		} // for i
		return map.values().toArray(new structIPCmd[0]);
	}

	public static void update(int ir_id, int ip_id, structIPCmd[] cmd) throws SQLException {
		final String sql = "UPDATE DBO.IP SET Issue_Date=?,IP_CMD_LIST=? WHERE IR_ID=? AND IP_ID=?";

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection();

			Object[] ip_record = new Object[cmd.length];
			// for each structIPCmd, fill its contents into one record (of type
			// activated_ip_obj)
			for (int i = 0; i < cmd.length; i++) {
				Object[] ip_column = new Object[7]; // 7 fields in
													// activated_ip_obj;
				ip_column[0] = new Integer(cmd[i].cmd_id);
				ip_column[1] = cmd[i].sys_id;
				ip_column[2] = cmd[i].eqt_ctrl_type;

				ip_column[3] = cmd[i].eqt_site_id;
				ip_column[4] = cmd[i].cmd_parameter_list;
				ip_column[5] = cmd[i].cmd_status;

				ip_column[6] = new Integer(cmd[i].ack);
				StructDescriptor desc = StructDescriptor.createDescriptor("DBO.ACTIVATED_IP_OBJ",
						DB_Connection.getPhysicalConnection(conn));
				ip_record[i] = new STRUCT(desc, DB_Connection.getPhysicalConnection(conn), ip_column);
			}

			// convert ip_record (an array of Object) into type activated_ip_tbl
			ArrayDescriptor ad = ArrayDescriptor.createDescriptor("DBO.ACTIVATED_IP_TBL",
					DB_Connection.getPhysicalConnection(conn));
			ARRAY cmdARRAY = new ARRAY(ad, DB_Connection.getPhysicalConnection(conn), ip_record);

			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setTimestamp(i++, new Timestamp(System.currentTimeMillis()));
			pstmt.setArray(i++, cmdARRAY);
			pstmt.setInt(i++, ir_id);
			pstmt.setInt(i++, ip_id);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(int ir_id, int ip_id) throws SQLException {
		final String sql = "DELETE DBO.IP WHERE IR_ID=? AND IP_ID=?";

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ir_id);
			pstmt.setInt(2, ip_id);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(int ir_id) throws SQLException {
		final String sql = "DELETE DBO.IP WHERE IR_ID=?";

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ir_id);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteAll() {
		final String sql = "DELETE DBO.IP";

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.execute();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void updateDetails(int ir_id, int ip_id, structIPCmd[] cmd) throws SQLException {
		final String sql = "UPDATE DBO.IP SET IP_CMD_LIST=? WHERE IR_ID=? AND IP_ID=?";

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection();

			Object[] ip_record = new Object[cmd.length];
			// for each structIPCmd, fill its contents into one record (of type
			// activated_ip_obj)
			for (int i = 0; i < cmd.length; i++) {
				Object[] ip_column = new Object[7]; // 7 fields in
													// activated_ip_obj;
				ip_column[0] = new Integer(cmd[i].cmd_id);
				ip_column[1] = cmd[i].sys_id;
				ip_column[2] = cmd[i].eqt_ctrl_type;

				ip_column[3] = cmd[i].eqt_site_id;
				ip_column[4] = cmd[i].cmd_parameter_list;
				ip_column[5] = cmd[i].cmd_status;

				ip_column[6] = new Integer(cmd[i].ack);
				StructDescriptor desc = StructDescriptor.createDescriptor("DBO.ACTIVATED_IP_OBJ",
						DB_Connection.getPhysicalConnection(conn));
				ip_record[i] = new STRUCT(desc, DB_Connection.getPhysicalConnection(conn), ip_column);
			}

			// convert ip_record (an array of Object) into type activated_ip_tbl
			ArrayDescriptor ad = ArrayDescriptor.createDescriptor("DBO.ACTIVATED_IP_TBL",
					DB_Connection.getPhysicalConnection(conn));
			ARRAY cmdARRAY = new ARRAY(ad, DB_Connection.getPhysicalConnection(conn), ip_record);

			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setArray(i++, cmdARRAY);
			pstmt.setInt(i++, ir_id);
			pstmt.setInt(i++, ip_id);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
