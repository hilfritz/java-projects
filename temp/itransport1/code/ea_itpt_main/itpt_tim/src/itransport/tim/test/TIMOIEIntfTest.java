package itransport.tim.test;

import itransport.oim.oie.corba.DEM_OIE;
import itransport.oim.oie.corba.DEM_OIEHelper;
import itransport.tim.utils.TiHubConstant;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAPackage.ServantAlreadyActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;

public class TIMOIEIntfTest {
	private static final Logger log = Logger.getLogger(TIMOIEIntfTest.class);

	public void main(final String[] args) {

		log.info("Testing OIM <--> TIM communication");
		POA myPoa;
		try {

			// Get OIM Corba Server
			DEM_OIE demOie = getOIMCorbaServer();

			// Send TEM status to OIE
			log.info("Try sending TEM Status to OIE");
			demOie.DO_TEMStatus(true);
			log.info("OD_TEMStatus() successful");

			// Send SIM status to OIE
			log.info("Try sending SIM Status to OIE");
			demOie.DO_SIMStatus(true);
			log.info("OD_SIMStatus() successful");

			// Get data from OIE
			log.info("Ping OIE Server");
			OIEClientTest.main(args);

		} catch (InvalidName e) {
			log.error("Invalid name exception", e);
		} catch (ServantAlreadyActive e) {
			log.error("ServantAlreadyActive exception", e);
		} catch (WrongPolicy e) {
			log.error("WrongPolicy exception", e);
		} catch (Exception e) {
			log.error("Unexpected exception", e);
		}
	}

	public synchronized DEM_OIE getOIMCorbaServer() throws Exception {
		DEM_OIE dem_obj = null;

		try {
			ORB orb = TiHubCorbaUtils.getOrb();

			log.info("Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
			NamingContextExt context = NamingContextExtHelper.narrow(obj);

			log.info("Registering Naming Service success");
			obj = context.resolve_str(TiHubConstant.getDEMOIENamingService());

			log.info("Object Resolved");

			dem_obj = DEM_OIEHelper.narrow(obj);
			log.info("Successful in obtaining OIE Corba object.");
		} catch (Exception e) {
			log.error("Error in obtaining OIE corba object:", e);
			throw e;
		}
		return dem_obj;
	}

}
