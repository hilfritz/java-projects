package itransport.tim.test;

import itransport.structTEMIR;
import itransport.tem.demtem.corba.DEM_TEM;
import itransport.tem.demtem.corba.DEM_TEMHelper;
import itransport.tim.utils.TiHubConstant;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAPackage.ServantAlreadyActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;

public class TIMTEMIntfTest {
	private static final Logger log = Logger.getLogger(TIMTEMIntfTest.class);

	public void main(final String[] args) {

		log.info("Testing TEM <--> TIM communication");
		POA myPoa;
		try {

			// Get TEM Corba Server
			DEM_TEM demTem = getTEMCorbaServer();

			// Ping TEM server
			log.info("Try pinging TEM");
			demTem.DI_Ping();
			log.info("DI_Ping() successful");

			// Send IR to TEM
			log.info("Try sending IR to TEM");

			structTEMIR irNew = new structTEMIR(199991, Byte.parseByte("0"), new Date().getTime(),
					new Date().getTime(), Byte.parseByte("2"), "PIE", Float.parseFloat("10.0"), Float
							.parseFloat("10.0"), 0, 0, 0, 0, Byte.parseByte("0"), Byte.parseByte("0"), "", Byte
							.parseByte("3"), "19999999992", 0, false, new Date().getTime(), new Date().getTime(), Float
							.parseFloat("0.0"), new Date().getTime(), Byte.parseByte("0"), -1, 1, 0);
			demTem.DI_IR_New(irNew);
			log.info("DI_IR_New() successful");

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

	public synchronized DEM_TEM getTEMCorbaServer() throws Exception {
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
			log.error("Error in obtaining TEM corba object", e);
			throw e;
		}
		return dem_obj;
	}
}
