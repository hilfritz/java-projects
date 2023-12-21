package itransport.tem.test;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.exception.DAORuntimeException;
import itransport.tem.ime.TEMException;
import itransport.tem.stub.DEMClientTest;
import itransport.tem.stub.DEMServerTest;
import itransport.tem.temintf.TEMIntf;

public class Launcher {

	private static final Log LOG = LogFactory.getLog(Launcher.class);

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		String module = "";
		String[] args2 = null;
		try {
			if (args.length < 1) {
				System.out.println("Not enough parameter: default is 'TEMWithCorba'");
				LOG.error("Module name not found. Exiting...");

				System.exit(-1);
			}

			module = args[0];
			args2 = new String[args.length - 1];
			for (int i = 1; i < args.length; i++) {

				args2[i - 1] = args[i];
			}

			if (module.equalsIgnoreCase("TEMCore")) {

				// run only the core engine of TEM (plan generation)
				// provide one IRID or 2 IRID (multiple) in the args parameter
				// plan is output in a txt file
				TestMain.main(args2);

			} else if (module.equalsIgnoreCase("TEMNoCorba")) {
				// For parallel run. TEM retrieves IR from IR_RP147 and send plan to IP_TEM
				TEMNoCorba.main(args2);

			} else if (module.equalsIgnoreCase("TEMWithCorba")) {
				// TEM with CORBA
				TEMIntf.main(args2);

			} else if (module.equalsIgnoreCase("DEMClientTest")) {
				// Simulate the DEM Client. Read data from ./data/test_ir.csv and send the IR to TEM via corba
				DEMClientTest.main(args2);
			} else if (module.equalsIgnoreCase("DEMServerTest")) {
				// Simulate the DEM Server. Initialize the DEM server and receive plan from TEM via corba
				DEMServerTest.main(args2);
			} else if (module.equalsIgnoreCase("DbConnection")) {
				// Simulate the DEM Server. Initialize the DEM server and receive plan from TEM via corba
				TestDbConnection.main(args2);
			} else {
				LOG.error("Unable to run TEM");
			}

		} catch (SQLException e) {
			LOG.error("SQLException error in Launcher: " + e.getMessage(), e);
		} catch (TEMException e) {
			LOG.error("TEMException error in Launcher: " + e.getMessage(), e);
		} catch (DAORuntimeException e) {
			LOG.error("DAORuntimeException error in Launcher: " + e.getMessage(), e);
		}

	}

}
