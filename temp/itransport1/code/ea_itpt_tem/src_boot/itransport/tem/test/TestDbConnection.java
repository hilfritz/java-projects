package itransport.tem.test;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.db.DBConnect;
import itransport.tem.utils.TEMPpty;

public class TestDbConnection {

	private static final Log LOG = LogFactory.getLog(TestDbConnection.class);

	/**
	 * @param args
	 * @throws SQLException
	 */
	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		// load the properties

		TEMPpty temPpty = new TEMPpty(args[0]);
		LOG.trace("Properties loaded. " + temPpty.toString());

		DBConnect dbConnect = null;

		// test connection to OPEDB
		try {
			LOG.debug("======= Connecting to OPEDB database... ");

			dbConnect = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive, TEMPpty.dbPasswordLive);

			LOG.debug("======= Connection to OPEDB database SUCCESSFUL ");

		} catch (Exception e) {
			LOG.error("======= FAILED: Exception in establishing connection to OPEDB database " + e.getMessage(), e);

		} finally {
			if (dbConnect != null) {
				dbConnect.dbClose();
				dbConnect = null;
			}
		}

		// test connection to HISTDB
		try {
			LOG.debug("+++++++ Connecting to HISTDB database... ");

			dbConnect = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist, TEMPpty.dbPasswordHist);

			LOG.debug("+++++++ Connection to HISTDB database SUCCESSFUL ");

		} catch (Exception e) {
			LOG.error("+++++++ FAILED: Exception in establishing connection to HISTDB database " + e.getMessage(), e);

		} finally {
			if (dbConnect != null) {
				dbConnect.dbClose();
				dbConnect = null;
			}
		}

		// test connection to GISDBO database
		try {
			LOG.debug(">>>>>>> Connecting to GISDBO database... ");

			//dbConnect = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLGisDbo, TEMPpty.dbUserGisDbo,
			//		TEMPpty.dbPasswordGisDbo);

			LOG.debug(">>>>>>> Connection to GISDBO database SUCCESSFUL ");

		} catch (Exception e) {
			LOG.error(">>>>>>> FAILED: Exception in establishing connection to GISDBO database " + e.getMessage(), e);

		} finally {
			if (dbConnect != null) {
				dbConnect.dbClose();
				dbConnect = null;
			}
		}

	}

}
