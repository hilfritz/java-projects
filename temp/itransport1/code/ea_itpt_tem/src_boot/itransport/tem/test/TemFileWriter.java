package itransport.tem.test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.businessobject.HistActivatedIPCmd;
import itransport.tem.businessobject.IpTem;
import itransport.tem.dao.HistActivatedIPCmdDAO;
import itransport.tem.dao.HistActivatedIPDAO;
import itransport.tem.exception.DAORuntimeException;
import itransport.tem.exception.ObjectNotFoundException;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.TEMPlanDetail;

public class TemFileWriter {
	private static final Log LOG = LogFactory.getLog(TemFileWriter.class);

	final static String ROOT_DIR = "TEMPlans";
	final static String OK_DIR = ROOT_DIR + "/ok/";
	final static String FAULTY_DIR = ROOT_DIR + "/faulty/";
	final static String NOT_FOUND_DIR = ROOT_DIR + "/notFound/";

	private static void createOutputDir() {
		new File(ROOT_DIR).mkdir();
		new File(OK_DIR).mkdir();
		new File(FAULTY_DIR).mkdir();
		new File(NOT_FOUND_DIR).mkdir();

	}

	public static void comparePlanTest(final Hashtable plans) throws DAORuntimeException {

		compareAndWriteToFile(plans, "test");
	}

	public static void generatePlanReport(final IpTem ipTem, final HistActivatedIPCmd histIp)
			throws DAORuntimeException {
		compareAndWriteToFile(ipTem, histIp);
	}

	private static void compareAndWriteToFile(final IpTem ipTem, final HistActivatedIPCmd histIp) {

		createOutputDir();

		// compare with historical plan from DB and write the result into a file
		LOG.debug("\n\n==== ACTUAL PLAN ====");
		LOG.debug(ipTem.toString());

		LOG.debug("\n\n");

		LOG.debug("\n\n===== HIST PLAN =====");
		LOG.debug(histIp.toString());

		try {

			// get the Ir

			if (StringUtils.isEmpty(histIp.toString())) {
				writePlanToFile(null, ipTem, histIp, NOT_FOUND_DIR);
			} else {

				if (histIp.isSameTEMPlan(ipTem)) {
					writePlanToFile(null, ipTem, histIp, OK_DIR);
				} else {
					writePlanToFile(null, ipTem, histIp, FAULTY_DIR);
				}
			}
		} catch (final DAORuntimeException exc) {
			LOG.error("DAORuntimeException in compareAndWriteToFile for IR_ID = " + ipTem.getIRID() + " and IP_ID = "
					+ ipTem.getIPID());
			LOG.error("DAORuntimeException in compareAndWriteToFile ", exc);
			writePlanToFile(null, ipTem, null, FAULTY_DIR);
		} catch (final TEMException exc) {
			LOG.error("TEMException in compareAndWriteToFile for IR_ID = " + ipTem.getIRID() + " and IP_ID = "
					+ ipTem.getIPID());
			LOG.error("TEMException in compareAndWriteToFile ", exc);
			writePlanToFile(null, ipTem, null, FAULTY_DIR);
		}

	}

	private static void compareAndWriteToFile(final Hashtable plans, final String environment) {

		int step = 500;
		createOutputDir();

		String subDirOK = "";
		String subDirFaulty = "";
		String subDirNotFound = "";

		// write the plan in a file
		subDirOK = ROOT_DIR;

		Enumeration enumeration = plans.keys();
		int cpt = 0;
		while (enumeration.hasMoreElements()) {
			TEMEventDetail event = (TEMEventDetail) enumeration.nextElement();

			TEMPlanDetail plan = (TEMPlanDetail) plans.get(event);

			// writePlanToFile(event, plan, null, subDirOK);

			// For historical/actual comparison
			// create a new folder each time 'step' files have been added
			if (cpt % step == 0) {
				subDirOK = getSubFolderNumberingName(cpt, OK_DIR, step);
				subDirFaulty = getSubFolderNumberingName(cpt, FAULTY_DIR, step);
				subDirNotFound = getSubFolderNumberingName(cpt, NOT_FOUND_DIR, step);
			}

			// compare with historical plan from DB and write the result into a file

			LOG.debug("\n\n==== ACTUAL PLAN ====");
			LOG.debug(plan.toString());

			LOG.debug("\n\n");
			try {
				HistActivatedIPCmd histPlan = null;
				if (environment.equals("test")) {
					histPlan = HistActivatedIPCmdDAO.findByIR(plan.getIRID());
				} else {
					histPlan = HistActivatedIPDAO.findByIP(plan.getIRID(), plan.getIPID());
				}
				LOG.debug("\n\n===== HIST PLAN =====");
				LOG.debug(histPlan.toString());

				if (histPlan.isSameTEMPlan(plan)) {
					writePlanToFile(event, plan, histPlan, subDirOK);
				} else {
					writePlanToFile(event, plan, histPlan, subDirFaulty);
				}
			} catch (final ObjectNotFoundException exc) {
				LOG.error("ObjectNotFoundException in compareAndWriteToFile for IR_ID = " + plan.getIRID()
						+ " and IP_ID = " + plan.getIPID());
				writePlanToFile(event, plan, null, subDirNotFound);
			} catch (final DAORuntimeException exc) {
				LOG.error("DAORuntimeException in compareAndWriteToFile for IR_ID = " + plan.getIRID()
						+ " and IP_ID = " + plan.getIPID());
				LOG.error("DAORuntimeException in compareAndWriteToFile ", exc);
				writePlanToFile(event, plan, null, subDirFaulty);
			} catch (final TEMException exc) {
				LOG.error("TEMException in compareAndWriteToFile for IR_ID = " + plan.getIRID() + " and IP_ID = "
						+ plan.getIPID());
				LOG.error("TEMException in compareAndWriteToFile ", exc);
				writePlanToFile(event, plan, null, subDirFaulty);
			}
		}
	}

	private static String getSubFolderNumberingName(final int position, final String parentFolderName, final int step) {

		String dirName = parentFolderName;

		if (position % step == 0) {
			dirName = parentFolderName + String.valueOf(position + 1) + "-" + String.valueOf(position + step);
			new File(dirName).mkdir();
		}

		return dirName;
	}

	private static void writePlanToFile(final TEMEventDetail evt, final TEMPlanDetail plan,
			final HistActivatedIPCmd histPlan, final String filePath) {
		BufferedWriter outActual = null;
		// write to files
		try {
			int irId = -1;
			if (evt == null) {
				irId = plan.getIRID();
			} else {
				irId = evt.getIrId();
			}

			final String fileNameActual = filePath + "/IR_" + irId + "-" + plan.getIPID() + ".properties";
			String thePlan = plan.toString();
			String evtDetails = "";
			if (evt != null) {
				evtDetails = evt.toString();
			}

			outActual = new BufferedWriter(new FileWriter(fileNameActual));
			if (evt == null) {
				outActual.write("IR_ID = " + irId + "\n");
			} else {
				outActual.write("#" + evtDetails + "\n");
			}

			outActual.write("\n\n---- Actual plan ----\n");
			outActual.write(thePlan);

			if (histPlan != null) {
				final String theHistPlan = histPlan.toString();
				outActual.write("\n\n---- Expected plan ----\n");
				outActual.write(theHistPlan);
			}

			outActual.close();

		} catch (final IOException e) {
			LOG.trace("IOException = " + e.getMessage());
		}
	}
}
