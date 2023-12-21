package itransport.tem.stub;

import java.sql.SQLException;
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

import itransport.tem.db.DBConnect;
import itransport.tem.utils.TEMPpty;
import itransport.tim.dem.corba.TEM_DEM;
import itransport.tim.dem.corba.TEM_DEMImpl;

public class DEMServerTest {

	private static final Log LOG = LogFactory.getLog(DEMServerTest.class);
	private static String namePOA = "dem_poa";
	private static TEMPpty ppty;

	public DEMServerTest() {
	}

	public static void main(String args[]) {
		ppty = new TEMPpty(args);
		try {
			LOG.debug("Initialising ORB...");
			String ORBInitRef = String
					.valueOf(new StringBuffer("NameService=corbaloc:iiop:").append(
							TEMPpty.getStringPpty("NameServerAddress_")).append(":").append(
							TEMPpty.getStringPpty("NameServerPort_")).append("/").append(
							TEMPpty.getStringPpty("NameService_")));
			LOG.debug("ORB Init reference = " + ORBInitRef);
			Properties orbPpty = new Properties();
			orbPpty.put("org.omg.CORBA.ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(args, orbPpty);
			LOG.debug("Getting root POA reference...");
			POA root_poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
			LOG.debug("Creating policies...");
			LOG.debug("Persistent lifespan policy");
			Policy my_policies[] = { root_poa.create_lifespan_policy(LifespanPolicyValue.PERSISTENT) };
			// Policy my_policies[] = { root_poa.create_lifespan_policy(LifespanPolicyValue.TRANSIENT) };
			LOG.debug("Creating dem POA...");
			POA my_poa = root_poa.create_POA(namePOA, root_poa.the_POAManager(), my_policies);
			LOG.debug("Creating the DEM servant...");
			TEM_DEMImpl my_dem_servant = new TEM_DEMImpl();
			LOG.debug("Creating the CORBA object & assoicate with servant...");
			my_poa.activate_object(my_dem_servant);
			TEM_DEM my_dem_obj = my_dem_servant._this(orb);
			LOG.debug("Registering with naming service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.getStringPpty("NameService_"));
			LOG.debug("Getting naming context...");
			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			LOG.debug("Context creation & binding...");
			String strName = TEMPpty.getStringPpty("ID_nameLvl1_");
			org.omg.CosNaming.NameComponent name[] = context.to_name(strName);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context 1 was bound earlier. No need to bind.");
			}
			strName = String.valueOf(TEMPpty.getStringPpty("ID_nameLvl1_"))
					+ String.valueOf(TEMPpty.getStringPpty("ID_nameLvl2_"));
			name = context.to_name(strName);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context 2 was bound earlier. No need to bind.");
			}
			strName = TEMPpty.getStringPpty("ID_nameLvl1_") + TEMPpty.getStringPpty("ID_nameLvl2_")
					+ TEMPpty.getStringPpty("ID_nameLvl3_");
			LOG.debug("Binding " + strName);
			name = context.to_name(strName);
			context.rebind(name, my_dem_obj);
			LOG.debug("Activate POA...");
			root_poa.the_POAManager().activate();
			LOG.debug("TIM Server is ready to receive data from TEM...");
			// cleanTEMTablesInDB();
			orb.run();
		} catch (Exception e) {
			LOG.error("Error while initialising DEM Server: " + e.getMessage(), e);
		}
	}

	private static void cleanTEMTablesInDB() {
		try {
			DBConnect dbconnectHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);

			String sqlDelete = "DELETE FROM DBO.EQT_STATUS_BEF_IP WHERE IR_ID>30000";
			dbconnectHist.executeUpdate(sqlDelete);
			sqlDelete = "DELETE FROM DBO.HIST_ACTIVATED_IP WHERE IR_ID>30000";

			dbconnectHist.executeUpdate(sqlDelete);

			LOG
					.debug("cleanTEMTablesInDB(): DBO.EQT_STATUS_BEF_IP,DBO.HIST_TEM_PLAN,DBO.HIST_TEM_EVENT,DBO.HIST_ACTIVATED_IP");
			dbconnectHist.dbClose();
		} catch (SQLException sqle) {
			LOG.error("Error connecting to database:" + sqle.getMessage(), sqle);
		}
	}

}
