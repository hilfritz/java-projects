package itransport.tem.stub;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import itransport.sim.TEM_SIMImpl;
import itransport.sim.corba.TEM_SIM;
import itransport.tem.utils.TEMPpty;

public class SIMServerTest {

	private static final Log LOG = LogFactory.getLog(SIMServerTest.class);
	private static String namePOA = "sim_poa";
	private static TEMPpty ppty;

	public SIMServerTest() {
	}

	public static void main(String args[]) {
		String property_filename[] = new String[args.length];
		property_filename = args;
		ppty = new TEMPpty(property_filename);
		try {
			LOG.debug("Initialising ORB...");
			String ORBInitRef = String.valueOf(new StringBuffer("NameService=corbaloc:iiop:").append(
					TEMPpty.nameServerAddress).append(":").append(TEMPpty.nameServerPort).append("/").append(
					TEMPpty.nameService));
			Properties orbPpty = new Properties();
			orbPpty.put("ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(args, orbPpty);
			LOG.debug("Getting root POA reference...");
			POA root_poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
			LOG.debug("Creating policies");
			Policy my_policies[] = { root_poa.create_lifespan_policy(LifespanPolicyValue.PERSISTENT) };
			LOG.debug("Creating tem_sim POA...");
			POA my_poa = root_poa.create_POA(namePOA, root_poa.the_POAManager(), my_policies);
			LOG.debug("Creating the SIM servant...");
			TEM_SIMImpl my_dem_servant = new TEM_SIMImpl();
			LOG.debug("Creating the CORBA object & assoicate with servant...");
			my_poa.activate_object(my_dem_servant);
			TEM_SIM my_dem_obj = my_dem_servant._this(orb);
			LOG.debug("Registering with naming service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.nameService);
			LOG.debug("Getting naming context...");
			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			LOG.debug("Context creation & binding...");
			String strName = TEMPpty.isNameLvl1;
			org.omg.CosNaming.NameComponent name[] = context.to_name(strName);

			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context 1 was bound earlier. No need to bind.");
			}
			strName = TEMPpty.isNameLvl1 + TEMPpty.isNameLvl2;
			name = context.to_name(strName);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context 2 was bound earlier. No need to bind.");
			}
			strName = String.valueOf(new StringBuffer(TEMPpty.isNameLvl1).append(TEMPpty.isNameLvl2).append(
					TEMPpty.isNameLvl3));
			LOG.debug("Binding " + strName);
			name = context.to_name(strName);
			context.rebind(name, my_dem_obj);
			LOG.debug("Activate POA...");
			root_poa.the_POAManager().activate();
			LOG.debug("SIM Server is ready to receive data from TEM...");
			orb.run();
		} catch (Exception exc) {
			LOG.error("Exception in SIMServerTest " + exc.getMessage(), exc);
		}
	}
}
