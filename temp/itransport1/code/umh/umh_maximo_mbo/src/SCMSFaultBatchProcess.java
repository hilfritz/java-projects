import org.apache.log4j.Logger;

public class SCMSFaultBatchProcess {

	private static final Logger logger = Logger.getLogger(SCMSFaultBatchProcess.class);

	public static void main(String[] args) {
		final SCMSFaultBatchFiles scmsFaultBatchFiles = new SCMSFaultBatchFiles();

		while (true) {
			System.out.println("SCMSFaultBatchProcess " + new java.util.Date() + " starts.");
			logger.info("SCMSFaultBatchProcess " + new java.util.Date() + " starts.");

			try {
				scmsFaultBatchFiles.SCMSFaultBatchFilesCheck();
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Encountered error on SCMSFaultBatchProcess " + e.getMessage());
				logger.error("Encountered error on SCMSFaultBatchProcess ", e);
			}

			System.out.println("SCMSFaultBatchProcess " + new java.util.Date() + " ends.");
			logger.info("SCMSFaultBatchProcess " + new java.util.Date() + " ends.");
		}
	}
}
