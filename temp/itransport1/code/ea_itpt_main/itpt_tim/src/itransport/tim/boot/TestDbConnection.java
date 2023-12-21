package itransport.tim.boot;

import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.log4j.Logger;

public class TestDbConnection {
	private static final Logger log = Logger.getLogger(TestDbConnection.class);

	/**
	 * @param args
	 * @throws SQLException
	 */
	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		// load the properties

		TiHubCommon.setPropertyFile(args[0]);

		Connection conn = null;
		// test connection to OPEDB
		try {
			log.info("======= Connecting to OPEDB database... ");

			conn = TiHubDBAccess.getOpeConnecton();
			log.info("======= Connection to OPEDB database SUCCESSFUL ");

		} catch (Exception e) {
			log.error("======= FAILED: Exception in establishing connection to OPEDB database", e);
		} finally {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		}

		// test connection to HISTDB
		try {
			log.info("======= Connecting to HISTDB database... ");
			conn = TiHubDBAccess.getHistConnection();
			log.info("======= Connection to HISTDB database SUCCESSFUL ");

		} catch (Exception e) {
			log.error("======= FAILED: Exception in establishing connection to HISTDB database", e);

		} finally {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		}

		// test connection to GISDBO database
		try {
			log.info("======= Connecting to GISDBO  database... ");
			conn = TiHubDBAccess.getOpeConnecton();
			log.info("======= Connection to GISDBO database SUCCESSFUL ");
		} catch (Exception e) {
			log.error("======= FAILED: Exception in establishing connection to GISDBO database", e);
		} finally {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		}

	}
}
