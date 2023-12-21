package itransport.tem.ruleengine;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.engine.IlrRule;
import ilog.rules.engine.IlrRuleset;
import itransport.tem.utils.TEMPpty;

public class TEMRuleset extends IlrRuleset {
	private static final Log LOG = LogFactory.getLog(TEMRuleset.class);
	private Reader shellRuleset;
	public static IlrRuleset temRuleset;

	public IlrRuleset getTEMRules(final String fileName) {
		final IlrRuleset ruleset = new IlrRuleset();

		final long time1 = System.currentTimeMillis();
		final boolean parsed = ruleset.parseFileName(fileName);
		if (!(parsed)) {
			LOG
					.trace("Parsing not OK. \nRuleEngine program terminates.\nPlease inform Knowledge Engineers to check the rulesets");
		}

		final long time2 = System.currentTimeMillis();
		LOG.debug(new StringBuffer("time taken for parsing ruleset: ")
				.append(String.valueOf((time2 - time1) / 1000.0F)).append("sec"));

		return ruleset;
	}

	public static IlrRuleset getCompletedRuleset(final String fileName) {
		final IlrRuleset ruleset = new IlrRuleset();

		final long time1 = System.currentTimeMillis();
		final boolean parsed = ruleset.parseFileName(fileName);
		if (!(parsed)) {
			LOG
					.trace("Parsing not OK. \nRuleEngine program terminates.\nPlease inform Knowledge Engineers to check the rulesets");
		}

		final long time2 = System.currentTimeMillis();
		LOG.trace(new StringBuffer("time taken for parsing ruleset: ")
				.append(String.valueOf((time2 - time1) / 1000.0F)).append("sec"));

		return ruleset;
	}

	public static IlrRule[] getRulePackage(final String fileName, final String packetName) {
		final IlrRuleset ruleset = new IlrRuleset();
		LOG.trace(System.currentTimeMillis() + " start to parse ruleset");

		final boolean parsed = ruleset.parseFileName(fileName);
		if (!(parsed)) {
			LOG
					.trace("Parsing not OK. \nRuleEngine program terminates.\nPlease inform Knowledge Engineers to check the rulesets");
		}

		final IlrRule[] packet = ruleset.getPacketRules(packetName);
		return packet;
	}

	public static IlrRuleset getShellRuleset(final String fileName) {
		final IlrRuleset ruleset = new IlrRuleset();
		try {
			String lineString = "";
			final BufferedReader inFile = new BufferedReader(new FileReader(TEMPpty.fileNameTemRules));

			final StringBuffer rulesetStringBeuufer = new StringBuffer();
			while ((lineString = inFile.readLine()) != null) {
				rulesetStringBeuufer.append(lineString).append("\n");
			}

			inFile.close();
			final long time1 = System.currentTimeMillis();

			final boolean parsed = ruleset.parseString(rulesetStringBeuufer.toString());
			if (!(parsed)) {
				LOG
						.trace("Parsing not OK. \nRuleEngine program terminates.\nPlease inform Knowledge Engineers to check the rulesets");
			}

			final long time2 = System.currentTimeMillis();
			LOG.trace(new StringBuffer("time taken for parsing ruleset: ").append(
					String.valueOf((time2 - time1) / 1000.0F)).append("sec"));
		} catch (final IOException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		return ruleset;
	}

	public static void loadTEMRules(final String fileName) {
		temRuleset = new IlrRuleset();

		final long time1 = System.currentTimeMillis();
		final boolean parsed = temRuleset.parseFileName(fileName);
		if (!(parsed)) {
			LOG
					.info("Parsing not OK. \nRuleEngine program terminates.\nPlease inform Knowledge Engineers to check the rulesets");
		}

		final long time2 = System.currentTimeMillis();
		LOG.info(new StringBuffer("time taken for parsing ruleset: ").append(String.valueOf((time2 - time1) / 1000.0F))
				.append("sec"));
	}

	public void setShellRuleset(final Reader shellRuleset) {
		this.shellRuleset = shellRuleset;
	}

	public Reader getShellRuleset() {
		return this.shellRuleset;
	}
}