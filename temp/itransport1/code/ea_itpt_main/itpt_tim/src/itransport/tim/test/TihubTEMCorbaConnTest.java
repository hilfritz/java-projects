package itransport.tim.test;

import itransport.tem.demtem.corba.DEM_TEM;
import itransport.tem.demtem.corba.DEM_TEMHelper;
import itransport.tim.common.TiHubCommon;
import itransport.tim.utils.TiHubConstant;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAPackage.ServantAlreadyActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;

public class TihubTEMCorbaConnTest {
	private static final Logger log = Logger.getLogger(TihubTEMCorbaConnTest.class);

	public static void main(final String[] args) {
		// arguments = C:\Workspace\RP147\ea_itpt_common\data\tihub.properties
		// test TIM-TEM communication

		TiHubCommon.setPropertyFile(args[0]);

		log.info("Testing TIM-TEM communication");
		POA myPoa;
		try {

			// Get TEM Corba Server
			DEM_TEM demTem = getTEMCorbaServer();

			// Ping TEM server
			log.info("Try pinging TEM");
			demTem.DI_Ping();
			log.info("DI_Ping() successful");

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

	private synchronized static DEM_TEM getTEMCorbaServer() throws Exception {
		DEM_TEM dem_obj = null;

		try {
			ORB orb = TiHubCorbaUtils.getOrb();

			log.info("Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
			NamingContextExt context = NamingContextExtHelper.narrow(obj);

			log.info("Registering Naming Service success");
			obj = context.resolve_str(TiHubConstant.getDEMTEMNamingService());

			log.info("Object Resolved");

			dem_obj = DEM_TEMHelper.narrow(obj);
			log.info("Successful in obtaining TEM Corba object.");
		} catch (Exception e) {
			log.error("Error in obtaining TEM corba object:", e);
			throw e;
		}
		return dem_obj;
	}
}
