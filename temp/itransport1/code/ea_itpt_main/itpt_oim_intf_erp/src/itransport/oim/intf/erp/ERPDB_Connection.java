package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies</p>
 * @author Wang Dongyun
 * @version 1.0
 */

import java.sql.Connection;
import java.sql.DriverManager;

import org.apache.log4j.Logger;

public class ERPDB_Connection {
	private static Logger log = Logger.getLogger(ERPDB_Connection.class);

	public ERPDB_Connection() {
	}

	public static Connection getConnection() {
		Connection conn = null;

		for (int i = 0; i < 3; i++) {
			try {
				DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

				conn = DriverManager.getConnection(ERPInterface._ERPurl, ERPInterface._ERPusername,
						ERPInterface._ERPpasswd);
				conn.setAutoCommit(false);
				log.info("Connection get success!");
				return conn;
			} catch (Exception e) {
				log.error("DBConnect.getERPConnection " + e.toString(), e);
				log.info("get ERP DB connection failure, will try 30 seconds later!");
				try {
					Thread.sleep(30 * 1000); // half a minute
				} catch (Exception timeout) {
					log.info("DBConnect.getERPConnection " + timeout.toString());
				}
			}
		}
		return conn;
	}

	public static void close(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
				log.info("Connection close success!");
			} catch (Exception e) {
				log.error(e);
			}
		}
	}
}