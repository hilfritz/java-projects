/**
 * 
 */
package ste.umh.app.cronjob;

import org.apache.log4j.Logger;

/**
 * PM WO Auto Generation cron job for DAS.
 * 
 * @author olivier.huang
 */
public class PMWOAutoGenerationDAS {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PMWOAutoGenerationDAS.class);

	/**
	 * Main method
	 * @param args
	 */
    public static void main(String[] args) {
    	PMWOAutoGenerationCommon.generatePM(args[0], "DAS", false, logger);
    }
}
