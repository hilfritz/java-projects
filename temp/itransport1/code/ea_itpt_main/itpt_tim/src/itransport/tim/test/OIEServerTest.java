package itransport.tim.test;

import java.util.StringTokenizer;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;

import itransport.oim.oie.corba.DEM_OIE;
import itransport.oim.oie.corba.DEM_OIEImpl;

public class OIEServerTest {
	private static final Logger log = Logger.getLogger(OIEServerTest.class);
	
	public static void main(final String[] args) {

		// simulate OIE corba server

		try {
			// initialize the orb
			final ORB orb = ORB.init(args, null);
			// obtain the reference of poa
			final org.omg.PortableServer.POA root_poa = org.omg.PortableServer.POAHelper.narrow(orb
					.resolve_initial_references("RootPOA"));
			// create policies
			final org.omg.CORBA.Policy[] my_policies = { root_poa
					.create_lifespan_policy(org.omg.PortableServer.LifespanPolicyValue.PERSISTENT) };
			// create a new poa
			final org.omg.PortableServer.POA my_poa = root_poa.create_POA("oie_poa", root_poa.the_POAManager(),
					my_policies);
			// for OIE_DEM interface
			final DEM_OIEImpl my_dem_servant = new DEM_OIEImpl();
			my_poa.activate_object(my_dem_servant);
			final DEM_OIE my_dem_obj = my_dem_servant._this(orb);

			// get initial naming context
			final org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
			final NamingContextExt context = NamingContextExtHelper.narrow(obj);
			final StringTokenizer st = new StringTokenizer("ITRANSPORT/OI/dem_oi", "/");
			String str_name = st.nextToken();
			NameComponent[] name = context.to_name(str_name);
			try {
				context.bind_new_context(name);
			} catch (final AlreadyBound abe) {
				log.info("The context with name '" + str_name + "' already exists, continuing...");
			}
			str_name += "/" + st.nextToken();
			name = context.to_name(str_name);
			try {
				context.bind_new_context(name);
			} catch (final AlreadyBound abe) {
				log.info("The context with name '" + str_name + "' already exists, continuing...");
			}

			// bind TI-Hub interface for OI Engine
			name = context.to_name(str_name + "/" + st.nextToken());
			context.rebind(name, my_dem_obj);

			root_poa.the_POAManager().activate();
			log.info("OIE Server is ready");
			orb.run();
		} catch (final Exception e) {
			log.error(e);
		}
	}
}