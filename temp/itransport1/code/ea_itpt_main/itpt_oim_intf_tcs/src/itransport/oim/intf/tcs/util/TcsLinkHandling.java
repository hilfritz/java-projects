package itransport.oim.intf.tcs.util;

import itransport.oim.intf.tcs.corba.CorbaClientOI;

import org.apache.log4j.Logger;

public class TcsLinkHandling {
	private static Logger log = Logger.getLogger(TcsLinkHandling.class);

	public static void sendTcsLinkUp() {
		try {
			CorbaClientOI.TCO_TCS_Link_Up();
		} catch (Exception e) {
			log.error("Error in sendTcsLinkUp", e);
		}
	}

	public static void sendTcsLinkDown() {
		try {
			CorbaClientOI.TCO_TCS_Link_Down();
		} catch (Exception e) {
			log.error("Error in sendTcsLinkDown", e);
		}
	}

}
