package itransport.tem.test;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import itransport.tem.utils.TEMPpty;
import itransport.tim.dem.corba.TEM_DEM;
import itransport.tim.dem.corba.TEM_DEMImpl;

public class TIMServerTest {

	private static final Log LOG = LogFactory.getLog(TIMServerTest.class);
	private static String namePOA = "dem_poa";
	private static TEMPpty ppty;

	public TIMServerTest() {
	}

	public static void main(String args[]) {
		ppty = new TEMPpty(args);
		try {
			// 1- Initializing the ORB
			LOG.debug("Initialising the ORB...");

			String ORBInitRef = String
					.valueOf(new StringBuffer("NameService=corbaloc:iiop:").append(
							TEMPpty.getStringPpty("NameServerAddress_")).append(":").append(
							TEMPpty.getStringPpty("NameServerPort_")).append("/").append(
							TEMPpty.getStringPpty("NameService_")));
			Properties orbPpty = new Properties();
			orbPpty.setProperty("org.omg.CORBA.ORBInitRef", ORBInitRef);
			ORB orb = ORB.init((String[]) null, orbPpty);
			LOG.debug("Initialising the ORB SUCCESSFUL");

			// 3- Obtain the reference of POA
			LOG.debug("Getting root POA reference...");
			POA rootPoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
			LOG.debug("Getting root POA reference SUCCESSFUL");

			// 4- Creating policies
			LOG.debug("Creating policies (TRANSIENT)...");
			org.omg.CORBA.Policy[] myPolicies = { rootPoa
					.create_lifespan_policy(org.omg.PortableServer.LifespanPolicyValue.TRANSIENT) };

			// 5- Create a new POA
			POA myPoa = rootPoa.create_POA(namePOA, rootPoa.the_POAManager(), myPolicies);

			// 6- Creating the TEM-DEM servant (interface)
			LOG.debug("Creating the TEM-DEM servant...");
			TEM_DEMImpl my_dem_servant = new TEM_DEMImpl();
			LOG.debug("Creating the CORBA object & assoicate with servant...");
			myPoa.activate_object(my_dem_servant);
			TEM_DEM my_dem_obj = my_dem_servant._this(orb);

			// 2- Initializing the Name Service
			LOG.debug("Initialising the Name Service");
			org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
			NamingContextExt corbaContext = NamingContextExtHelper.narrow(obj);
			LOG.debug("Initialising the Name Service SUCCESSFUL");

			// 7- Context creation and binding
			LOG.debug("Context creation & binding...");
			String strName = TEMPpty.getStringPpty("ID_nameLvl1_");
			org.omg.CosNaming.NameComponent name[] = corbaContext.to_name(strName);
			try {
				corbaContext.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context 1 (" + strName + ") was bound earlier. No need to bind.");
			}
			strName = String.valueOf(TEMPpty.getStringPpty("ID_nameLvl1_"))
					+ String.valueOf(TEMPpty.getStringPpty("ID_nameLvl2_"));
			name = corbaContext.to_name(strName);
			try {
				corbaContext.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context 2 (" + strName + ") was bound earlier. No need to bind.");
			}
			strName = TEMPpty.getStringPpty("ID_nameLvl1_") + TEMPpty.getStringPpty("ID_nameLvl2_")
					+ TEMPpty.getStringPpty("ID_nameLvl3_");
			LOG.debug("Binding " + strName);

			name = corbaContext.to_name(strName);
			corbaContext.rebind(name, my_dem_obj);

			LOG.debug("Activate POA...");
			rootPoa.the_POAManager().activate();
			LOG.debug("TIM Server is ready to receive data from TEM...");
			orb.run();

		} catch (Exception e) {
			LOG.error("Error while initialising DEM Server: " + e.getMessage(), e);
		}
	}

}
