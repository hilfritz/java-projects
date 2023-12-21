package itransport.tim.test;

import itransport.tim.utils.TiHubConstant;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;

public class TiHubCorbaUtils {
	private static final Logger log = Logger.getLogger(TiHubCorbaUtils.class);
	
	private static ORB orb = null;
	
	
	public static ORB getOrb() {
		
		if (orb == null){
			log.info("Initialising ORB...");
			
			Properties p = new Properties();
	
			p.put("org.omg.CORBA.ORBInitRef", "NameService=corbaloc:iiop:" + TiHubConstant.getNameServerAddress()
					+ ":" + TiHubConstant.getNameServerPort() + "/NameService");
	
			log.info(
					"ORBInitRef = NameService=corbaloc:iiop:" + TiHubConstant.getNameServerAddress() + ":"
							+ TiHubConstant.getNameServerPort() + "/NameService");
	
			orb = ORB.init((String[]) null, p);
		}
		
		return orb;
		
	}
}
