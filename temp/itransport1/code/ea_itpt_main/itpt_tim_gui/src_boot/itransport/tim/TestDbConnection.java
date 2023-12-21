package itransport.tim;

import java.sql.Connection;
import java.sql.SQLException;

import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubErrorQueue;

public class TestDbConnection {

	/**
	 * @param args
	 * @throws SQLException
	 */
	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		// load the properties

		TiHubCommon.setErrorLog(new TiHubErrorQueue());
		TiHubCommon.setPropertyFile(args[0]);
		TiHubCommon.setErrorLogDir(args[1]);

		Connection conn = null;
		// test connection to OPEDB
		try {
			TiHubCommon.getErrorLog().write("======= Connecting to OPEDB database... ");
			System.err.println("======= Connecting to OPEDB database... ");

			conn = TiHubDBAccess.getOpeConnecton();
			TiHubCommon.getErrorLog().write("======= Connection to OPEDB database SUCCESSFUL ");
			System.err.println("======= Connection to OPEDB database SUCCESSFUL ");

		} catch (Exception e) {
			TiHubCommon.getErrorLog().write("======= FAILED: Exception in establishing connection to OPEDB database ");
			System.err.println("======= FAILED: Exception in establishing connection to OPEDB database ");
		} finally {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		}

		// test connection to HISTDB
		try {
			TiHubCommon.getErrorLog().write("======= Connecting to HISTDB database... ");
			System.err.println("======= Connecting to HISTDB database... ");
			conn = TiHubDBAccess.getHistConnection();
			TiHubCommon.getErrorLog().write("======= Connection to HISTDB database SUCCESSFUL ");
			System.err.println("======= Connection to HISTDB database SUCCESSFUL ");

		} catch (Exception e) {
			TiHubCommon.getErrorLog().write("======= FAILED: Exception in establishing connection to HISTDB database ");
			System.err.println("======= FAILED: Exception in establishing connection to HISTDB database ");

		} finally {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		}

		// test connection to GISDBO database
		try {
			TiHubCommon.getErrorLog().write("======= Connecting to GISDBO  database... ");
			System.err.println("======= Connecting to GISDBO  database... ");
			conn = TiHubDBAccess.getOpeConnecton();
			TiHubCommon.getErrorLog().write("======= Connection to GISDBO database SUCCESSFUL ");
			System.err.println("======= Connection to GISDBO database SUCCESSFUL ");
		} catch (Exception e) {
			TiHubCommon.getErrorLog().write("======= FAILED: Exception in establishing connection to GISDBO database ");
			System.err.println("======= FAILED: Exception in establishing connection to GISDBO database ");
		} finally {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		}

	}
}
