/**
 * 
 */
package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

/**
 * PM WO Auto Generation cron job for WVI.
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationWVI {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationWVI.class);

	/**
	 * Main method
	 * @param args
	 */
    public static void main(String[] args) {
    	PMWOAutoGenerationCommon.generatePM(args[0], "WVI", true, logger);
    }
}
