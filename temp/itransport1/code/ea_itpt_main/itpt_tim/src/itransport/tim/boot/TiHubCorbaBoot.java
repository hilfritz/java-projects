package itransport.tim.boot;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is the TI-Hub main thread.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import itransport.tim.TiHubCorbaServerThread;
import itransport.tim.TiHubMonitorSIMThread;
import itransport.tim.TiHubMonitorTEMThread;
import itransport.tim.TiHubNSMonitorThread;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.dem.corba.TEM_DEMImpl;
import itransport.tim.visibroker.TiHubVBJUtility;

import org.apache.log4j.Logger;

public class TiHubCorbaBoot {
	private static final Logger log = Logger.getLogger(TiHubCorbaBoot.class);

	/** default constructor */
	public TiHubCorbaBoot() {
	}

	// Main method
	public static void main(final String[] args) {
		try {
			log.info("TI-HUB Corba Boot started... ");

			if (args.length < 2) {
				log.info("Usage: i-transprot.tim.TiHubApp <TiHub property file name> <Error log dir>");
				System.exit(0);
			}

			TiHubCommon.setPropertyFile(args[0]);

			// initialize the orb
			log.info("Initialize the orb");
			TiHubVBJUtility.getOrb();

			// obtain the reference of poa
			log.info("Getting root poa reference");

			TiHubCommonCorba.setRootPoa(org.omg.PortableServer.POAHelper.narrow(TiHubCommonCorba.getOrb()
					.resolve_initial_references("RootPOA")));

			// create policies
			// org.omg.CORBA.Policy[] my_policies =
			// {_root_poa.create_lifespan_policy(org.omg.PortableServer.LifespanPolicyValue.PERSISTENT)};
			log.info("Create policies");

			final org.omg.CORBA.Policy[] my_policies = { TiHubCommonCorba.getRootPoa().create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.TRANSIENT) };

			// init naming service
			log.info("Iinitialize the naming service");
			TiHubVBJUtility.initNameService();

			// create a new poa
			log.info("Create new POA");
			final org.omg.PortableServer.POA my_poa = TiHubCommonCorba.getRootPoa().create_POA("tihub_poa",
					TiHubCommonCorba.getRootPoa().the_POAManager(), my_policies);

			// for OIE_DEM interface
			log.info("Create OIE_DEM interface");
			final OIE_DEMImpl my_oie_servant = new OIE_DEMImpl();
			my_poa.activate_object(my_oie_servant);
			TiHubCommonCorba.setMyOIEObj(my_oie_servant._this(TiHubCommonCorba.getOrb()));

			// for TEM_DEM interface
			log.info("Create TEM_DEM interface");
			final TEM_DEMImpl my_tem_servant = new TEM_DEMImpl();
			my_poa.activate_object(my_tem_servant);
			TiHubCommonCorba.setMyTEMObj(my_tem_servant._this(TiHubCommonCorba.getOrb()));

			// init corba server
			log.info("Init corba server");
			TiHubCommonCorba.setCorbaServer(new TiHubCorbaServerThread());
			TiHubCommonCorba.getCorbaServer().start();

			// Naming Service monitor
			log.info("Init Naming Service monitor");
			new TiHubNSMonitorThread().start();
			// TEM Corba service monitor
			log.info("Init TEM Corba service monitor");
			new TiHubMonitorTEMThread().start();
			// SIM Corba service monitor
			log.info("Init SIM Corba service monitor");
			new TiHubMonitorSIMThread().start();

			log.info("== TIHUB STARTED ==");
		} catch (final Exception e) {
			log.error("Error", e);

		}
	}
}