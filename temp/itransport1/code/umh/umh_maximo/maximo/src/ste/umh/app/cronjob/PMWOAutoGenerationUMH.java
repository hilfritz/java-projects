/**
 * 
 */
package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

/**
 * PM WO Auto Generation cron job for UMH.
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationUMH {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationUMH.class);

	/**
	 * Main method
	 * @param args
	 */
    public static void main(String[] args) {
    	PMWOAutoGenerationCommon.generatePM(args[0], "UMH", false, false, logger);
    }
}
