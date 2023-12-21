package itransport.tem.temintf;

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

import itransport.tem.logger.ILogger;
import itransport.tem.temintf.corba.SIM_TEM;
import itransport.tem.utils.TEMPpty;

public class CorbaServerSIM {
	private static final Log LOG = LogFactory.getLog(CorbaServerSIM.class);

	public CorbaServerSIM() {
		log.debug("temintf", "CorbaServerSIM", "Instantiate CorbaServerSIM()....");
		init();
	}

	public void init() {
		try {
			String ORBInitRef = String.valueOf(String.valueOf((new StringBuffer("NameService=corbaloc:iiop:")).append(
					TEMPpty.nameServerAddress).append(":").append(TEMPpty.nameServerPort).append("/").append(
					TEMPpty.nameService)));
			Properties orbPpty = new Properties();
			orbPpty.put("ORBInitRef", ORBInitRef);
			log.debug("temintf", "CorbaServerSIM", "Initialising ORB....Naming Server at ".concat(String.valueOf(String
					.valueOf(ORBInitRef))));
			ORB orb = ORB.init(((String[]) (null)), orbPpty);
			log.debug("temintf", "CorbaServerSIM", "Getting root POA reference...");
			POA root_poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
			log.debug("temintf", "CorbaServerSIM", "Setting policies...");
			Policy itransport_policies[] = { root_poa.create_lifespan_policy(LifespanPolicyValue.PERSISTENT) };
			log.debug("temintf", "CorbaServerSIM", "Creating inference POA (tem_poa) ...");
			POA inference_poa = root_poa.create_POA(TEMPpty.siNamePOA, root_poa.the_POAManager(), itransport_policies);
			SIM_TEMImpl tem_servant = new SIM_TEMImpl();
			log.debug("temintf", "CorbaServerSIM", "Creating CORBA obj & associating with servant ...");
			inference_poa.activate_object(tem_servant);
			SIM_TEM sim_temintf = tem_servant._this(orb);
			log.debug("temintf", "CorbaServerSIM", "Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.nameService);
			log.debug("temintf", "CorbaServerSIM", "Getting context...");
			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			log.debug("temintf", "CorbaServerSIM", "Context creation & binding...");
			String str_name = TEMPpty.siNameLvl1;
			org.omg.CosNaming.NameComponent name[] = context.to_name(str_name);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				log.debug("temintf", "CorbaServerSIM", "Context was bound earlier. No need to bind.");
			}
			str_name = String.valueOf(TEMPpty.siNameLvl1) + String.valueOf(TEMPpty.siNameLvl2);
			name = context.to_name(str_name);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				log.debug("temintf", "CorbaServerSIM", "Context was bound earlier. No need to bind.");
			}
			str_name = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String
					.valueOf(TEMPpty.siNameLvl1)))).append(TEMPpty.siNameLvl2).append(TEMPpty.siNameLvl3)));
			log.debug("temintf", "CorbaServerSIM", "Binding context with name = ".concat(String.valueOf(String
					.valueOf(str_name))));
			name = context.to_name(str_name);
			context.rebind(name, sim_temintf);
			log.debug("temintf", "CorbaServerSIM", "Activate POA ...");
			root_poa.the_POAManager().activate();
			log.debug("temintf", "CorbaServerSIM", "TEM Server is ready to receive data from SIM...");
			orb.run();
		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public static void main(String args1[]) {
	}

	private static final ILogger log = ILogger.getLogger();
	private static final String pkg_ = "temintf";
	private static final String class_ = "CorbaServerSIM";

}
