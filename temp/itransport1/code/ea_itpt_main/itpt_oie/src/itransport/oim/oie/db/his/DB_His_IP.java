package itransport.oim.oie.db.his;

import java.sql.Array;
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
 * Description:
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

public class DB_His_IP {

	/**
	 * get all activated IP (history IP) for the given IR ID
	 * 
	 * @param ir_id
	 * @throws SQLException
	 * @return IP_Struct[]
	 */
	public static IP_Struct[] retrieve(int ir_id) throws SQLException {
		final String sql = "SELECT IP_ID, ACTIVATED_DATE, ACTIVATED_IP FROM DBO.HIST_ACTIVATED_IP WHERE IR_ID=?";
		LinkedList<IP_Struct> list = new LinkedList<IP_Struct>();
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ir_id);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				IP_Struct ip = new IP_Struct();
				ip.ir_id = ir_id;
				ip.ip_id = rs.getInt("IP_ID");
				ip.issue_date = GlobalVars.ChangeNull(rs.getTimestamp("ACTIVATED_DATE")).getTime();

				// get the nested table "activated_ip_tbl"
				// ARRAY ip_tbl = (ARRAY) rs.getObject("ACTIVATED_IP");//oracle
				// specific
				Array ip_tbl = rs.getArray("ACTIVATED_IP"); // general jdbc

				if (ip_tbl != null) {
					// get the records in "activated_ip_tbl"
					Object[] ip_elem = (Object[]) ip_tbl.getArray();
					ip.cmd_list = getIPCmdList(ip_elem);
				} else {
					ip.cmd_list = new structIPCmd[0];
				}
				list.add(ip);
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

	/**
	 * get IP cmd list and sort it according to cmd ID
	 * 
	 * @param ip_elem Object[]
	 * @throws SQLException
	 * @return structIPCmd[]
	 */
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

	public static void save(int ir_id, int ip_id, long issue_date, structIPCmd[] cmd) throws SQLException {
		final String sql = "INSERT INTO DBO.HIST_ACTIVATED_IP (IR_ID,IP_ID,ACTIVATED_DATE,ACTIVATED_IP) VALUES(?,?,?,?)";
		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getHistoryConnection();

			// for each structIPCmd, fill its contents into one record (of type
			// activated_ip_obj)
			Object[] ip_record = new Object[cmd.length];
			for (int i = 0; i < cmd.length; i++) {
				// Object[] ip_column = new Object[6]; // 6 fields in
				// activated_ip_obj;
				Object[] ip_column = new Object[7]; // 7 fields in
													// activated_ip_obj--Nov.
													// 24, 2004, Chen Gang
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
			pstmt.setTimestamp(3, new Timestamp(issue_date));

			pstmt.setArray(4, cmdARRAY);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void updateDetails(int ir_id, int ip_id, structIPCmd[] cmd) throws SQLException {
		// final String sql =
		// "UPDATE DBO.HIST_ACTIVATED_IP SET ACTIVATED_IP=? WHERE IR_ID=? AND IP_ID=?";
		final String sql = "UPDATE DBO.HIST_ACTIVATED_IP SET ACTIVATED_IP=? WHERE ACTIVATED_DATE = (select max(activated_date) from dbo.hist_activated_ip where ir_id=? and ip_id=?) and IR_ID=? AND IP_ID=? ";
		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getHistoryConnection();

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

	// added for KPE
	public static IP_Struct retrieveOneIP(int ir_id, int ip_id) throws SQLException {
		final String sql = "SELECT ACTIVATED_DATE,ACTIVATED_IP FROM DBO.HIST_ACTIVATED_IP WHERE IR_ID=? and IP_ID=?";
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, ir_id);
			pstmt.setInt(2, ip_id);

			rs = pstmt.executeQuery();
			if (rs.next()) {
				IP_Struct ip = new IP_Struct();
				ip.ir_id = ir_id;
				ip.ip_id = ip_id;
				ip.issue_date = GlobalVars.ChangeNull(rs.getTimestamp("ACTIVATED_DATE")).getTime();

				// get the nested table "activated_ip_tbl"
				// ARRAY ip_tbl = (ARRAY) rs.getObject("ACTIVATED_IP");//oracle
				// specific
				Array ip_tbl = rs.getArray("ACTIVATED_IP"); // general jdbc

				if (ip_tbl != null) {
					// get the records in "activated_ip_tbl"
					Object[] ip_elem = (Object[]) ip_tbl.getArray();
					ip.cmd_list = getIPCmdList(ip_elem);
				} else {
					ip.cmd_list = new structIPCmd[0];
				}
				return ip;
			} else
				throw new SQLException("No IP Found For IR ID=" + ir_id + ", IP ID=" + ip_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
