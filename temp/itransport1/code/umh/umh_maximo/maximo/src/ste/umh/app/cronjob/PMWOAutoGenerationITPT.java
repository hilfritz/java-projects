/**
 * 
 */
package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

/**
 * PM WO Auto Generation cron job for i-transport.
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationITPT {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationITPT.class);

	/**
	 * Main method
	 * @param args
	 */
    public static void main(String[] args) {
    	PMWOAutoGenerationCommon.generatePM(args[0], "ITPT", false, false, logger);
    }
}
