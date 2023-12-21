package itransport.tim.test;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import itransport.tim.dem.corba.TEM_DEM;
import itransport.tim.dem.corba.TEM_DEMHelper;
import itransport.tim.utils.TiHubConstant;

public class TEMClientTest {
	private static final Logger log = Logger.getLogger(TEMClientTest.class);
	
	public static void main(final String[] args) {

		// test TEM-DEM communication

		final ORB orb = ORB.init(args, null);
		log.info("Resolving the root Naming Context");
		try {
			org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
			final NamingContextExt context = NamingContextExtHelper.narrow(obj);
			log.info("Resolving name:");
			obj = context.resolve_str(TiHubConstant.getTEMDEMNamingService());
			log.info("Object is resolved");
			final TEM_DEM sa = TEM_DEMHelper.narrow(obj);
			log.info("finished");

			// ping TEM

			log.info("Trying ID_Ping()");
			sa.ID_Ping();
			log.info("ID_Ping() successful");
		} catch (final Exception e) {
			log.error(e);
		}
	}
}