package itransport.tem.test;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.structTEMIR;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.db.TEMPlanDBSender;
import itransport.tem.temintf.SIM_TEMImpl;
import itransport.tem.utils.TEMPpty;

public class SimTest {

	private static TEMPpty temPpty;
	private static final Log LOG = LogFactory.getLog(SimTest.class);

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// load the properties
		String[] args2 = null;

		temPpty = new TEMPpty(args[0]);
		LOG.trace("Properties loaded. " + temPpty.toString());

		args2 = new String[args.length - 1];
		for (int i = 1; i < args.length; i++) {
			args2[i - 1] = args[i];
		}

		// load the IR from the DB
		try {

			structTEMIR inc = new structTEMIR(199991, Byte.parseByte("1"), new Date().getTime(), new Date().getTime(),
					Byte.parseByte("2"), "BKE", Float.parseFloat("5.0"), Float.parseFloat("5.0"), 0, 0, 0, 0, Byte
							.parseByte("0"), Byte.parseByte("0"), "", Byte.parseByte("3"), "19999999992", 0, false,
					new Date().getTime(), new Date().getTime(), Float.parseFloat("0.0"), new Date().getTime(), Byte
							.parseByte("0"), -1, 1, 0);

			TEMEngine engineTEM = new TEMEngine(2);

			// set the plan sender to be into the database (IP_TEM)
			TEMEngine.setTEMSender(new TEMPlanDBSender());
			SIM_TEMImpl simTem = new SIM_TEMImpl();
			simTem.SI_IP_request(inc);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
