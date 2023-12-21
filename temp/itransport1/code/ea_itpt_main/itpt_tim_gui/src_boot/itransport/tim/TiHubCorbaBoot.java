package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is the TI-Hub main thread.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.dem.corba.TEM_DEMImpl;
import itransport.tim.utils.TiHubErrorLogger;
import itransport.tim.utils.TiHubErrorQueue;
import itransport.tim.visibroker.TiHubVBJUtility;

public class TiHubCorbaBoot {

	/** default constructor */
	public TiHubCorbaBoot() {
	}

	// Main method
	public static void main(final String[] args) {
		try {
			TiHubCommon.setErrorLog(new TiHubErrorQueue());
			// error log
			new TiHubErrorLogger().start();
			TiHubCommon.getErrorLog().write("TI-HUB Corba Boot started... ");

			if (args.length < 2) {
				System.out.println("Usage: i-transprot.tim.TiHubApp <TiHub property file name> <Error log dir>");
				System.exit(0);
			}

			TiHubCommon.setPropertyFile(args[0]);
			TiHubCommon.setErrorLogDir(args[1]);

			// initialize the orb
			TiHubCommon.getErrorLog().write("Initialize the orb");
			TiHubVBJUtility.getOrb();

			// obtain the reference of poa
			TiHubCommon.getErrorLog().write("Getting root poa reference");

			TiHubCommonCorba.setRootPoa(org.omg.PortableServer.POAHelper.narrow(TiHubCommonCorba.getOrb()
					.resolve_initial_references("RootPOA")));

			// create policies
			// org.omg.CORBA.Policy[] my_policies =
			// {_root_poa.create_lifespan_policy(org.omg.PortableServer.LifespanPolicyValue.PERSISTENT)};
			TiHubCommon.getErrorLog().write("Create policies");

			final org.omg.CORBA.Policy[] my_policies = { TiHubCommonCorba.getRootPoa().create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.TRANSIENT) };

			// init naming service
			TiHubCommon.getErrorLog().write("Iinitialize the naming service");
			TiHubVBJUtility.initNameService();

			// create a new poa
			TiHubCommon.getErrorLog().write("Create new POA");
			final org.omg.PortableServer.POA my_poa = TiHubCommonCorba.getRootPoa().create_POA("tihub_poa",
					TiHubCommonCorba.getRootPoa().the_POAManager(), my_policies);

			// for OIE_DEM interface
			TiHubCommon.getErrorLog().write("Create OIE_DEM interface");
			final OIE_DEMImpl my_oie_servant = new OIE_DEMImpl();
			my_poa.activate_object(my_oie_servant);
			TiHubCommonCorba.setMyOIEObj(my_oie_servant._this(TiHubCommonCorba.getOrb()));

			// for TEM_DEM interface
			TiHubCommon.getErrorLog().write("Create TEM_DEM interface");
			final TEM_DEMImpl my_tem_servant = new TEM_DEMImpl();
			my_poa.activate_object(my_tem_servant);
			TiHubCommonCorba.setMyTEMObj(my_tem_servant._this(TiHubCommonCorba.getOrb()));

			// init corba server
			TiHubCommon.getErrorLog().write("Init corba server");
			TiHubCommonCorba.setCorbaServer(new TiHubCorbaServerThread());
			TiHubCommonCorba.getCorbaServer().start();

			// Naming Service monitor
			TiHubCommon.getErrorLog().write("Init Naming Service monitor");
			new TiHubNSMonitorThread().start();
			// TEM Corba service monitor
			TiHubCommon.getErrorLog().write("Init TEM Corba service monitor");
			new TiHubMonitorTEMThread().start();
			// SIM Corba service monitor
			TiHubCommon.getErrorLog().write("Init SIM Corba service monitor");
			new TiHubMonitorSIMThread().start();

			TiHubCommon.getErrorLog().write("== TIHUB STARTED ==");
		} catch (final Exception e) {
			TiHubCommon.getErrorLog().write(e);

		}
	}
}