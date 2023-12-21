/**
 * 
 */
package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

/**
 * PM WO Auto Generation cron job for PGS.
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationWVT {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationWVT.class);

	/**
	 * Main method
	 * @param args
	 */
    public static void main(String[] args) {
    	PMWOAutoGenerationCommon.generatePM(args[0], "WVT", true, logger);
    }
}
