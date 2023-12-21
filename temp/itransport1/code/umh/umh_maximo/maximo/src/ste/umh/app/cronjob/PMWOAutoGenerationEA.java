/**
 * 
 */
package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

/**
 * PM WO Auto Generation cron job for EMAS Arterial.
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationEA {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationEA.class);

	/**
	 * Main method
	 * @param args
	 */
    public static void main(String[] args) {
    	PMWOAutoGenerationCommon.generatePM(args[0], "EA", true, logger);
    }
}
