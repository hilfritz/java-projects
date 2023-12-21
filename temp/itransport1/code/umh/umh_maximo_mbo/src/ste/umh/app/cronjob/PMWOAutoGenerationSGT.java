package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

public class PMWOAutoGenerationSGT {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationSGT.class);

	/**
	 * Main method
	 */
	public static void main(String[] args) {
		PMWOAutoGenerationCommon.generatePM(args[0], "SGT", true, logger);
	}
}
