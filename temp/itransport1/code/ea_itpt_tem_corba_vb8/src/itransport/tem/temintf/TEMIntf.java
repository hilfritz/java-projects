package itransport.tem.temintf;

import java.sql.SQLException;
import java.util.Properties;

import javax.swing.JOptionPane;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import itransport.sim.corba.TEM_SIM;
import itransport.sim.corba.TEM_SIMHelper;
import itransport.tem.TEMCorbaSender;
import itransport.tem.db.DBConnect;
import itransport.tem.demtem.corba.DEM_TEM;
import itransport.tem.demtem.corba.DEM_TEMImpl;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.db.TEMPlanDBSender;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;
import itransport.tim.dem.corba.TEM_DEM;
import itransport.tim.dem.corba.TEM_DEMHelper;

public class TEMIntf {
	private static final Log LOG = LogFactory.getLog(TEMIntf.class);

	private static String propertyFilename[];
	private static TEMPpty temPpty;
	public static TEM_DEM intfTemDem = null;
	public static DEM_TEM intfDemTem = null;
	public static TEMEngine engineTEM = null;
	public static ORB intfORB = null;
	public static NamingContextExt intfContext = null;
	public static POA intfRootPOA = null;
	protected static CorbaServerDEM corbaServer = null;

	public static TEM_SIM intfTemSim = null;

	public static void main(String args[]) {
		propertyFilename = new String[args.length];
		propertyFilename = args;
		temPpty = new TEMPpty(propertyFilename);
		TEMIntf temItf = new TEMIntf();
	}

	public TEMIntf() {
		try {
			LOG.debug("Starting TEM Interface (with CORBA)...");

			intfTemDem = getDEMCorbaServer();
			// intfTemSim = getSIMCorbaServer();

			String ORBInitRef = String.valueOf(new StringBuffer("NameService=corbaloc:iiop:").append(
					TEMPpty.nameServerAddress).append(":").append(TEMPpty.nameServerPort).append("/").append(
					TEMPpty.nameService));
			LOG.debug("Initialising ORB....Naming Server at " + ORBInitRef);

			getOrb(ORBInitRef);

			LOG.debug("Getting root POA reference...");
			intfRootPOA = POAHelper.narrow(intfORB.resolve_initial_references("RootPOA"));

			LOG.debug("Setting policies...");
			Policy itransportPolicies[] = { intfRootPOA.create_lifespan_policy(LifespanPolicyValue.PERSISTENT) };
			// Policy itransportPolicies[] = { intfRootPOA.create_lifespan_policy(LifespanPolicyValue.TRANSIENT) };

			LOG.debug("Creating inference POA...");
			POA inferencePoa = intfRootPOA.create_POA(TEMPpty.diNamePOA, intfRootPOA.the_POAManager(),
					itransportPolicies);

			LOG.debug("Creating inference servant ...");
			DEM_TEMImpl temServant = new DEM_TEMImpl();

			LOG.debug("Creating CORBA obj & associating with servant ...");
			inferencePoa.activate_object(temServant);
			intfDemTem = temServant._this(intfORB);
			LOG.debug("Registering with Naming Service...");
			LOG.debug("Getting context...");
			initNameService(TEMPpty.nameService);

			engineTEM = new TEMEngine(1);

			if (TEMPpty.sendMode.equalsIgnoreCase("CORBA")) {
				TEMEngine.setTEMSender(new TEMCorbaSender());
			} else {
				TEMEngine.setTEMSender(new TEMPlanDBSender());
			}

			corbaServer = new CorbaServerDEM();
			corbaServer.start();

		} catch (Exception e) {
			LOG.error("Error in TEM Interface. Unable to start TEM Engine." + e.getMessage(), e);
		}
	}

	public static synchronized void reloadBuffer() {
		LOG.debug("TEM interface: reloading buffer... ");
		if (engineTEM != null) {
			engineTEM.reloadBufferAftDBChange();
		}

		LOG.debug("TEM interface: buffer reloaded OK. ");
		JOptionPane.showMessageDialog(null, "Buffer reloaded sucessfully.", "Reload Buffer", 1);
	}

	public static synchronized void reloadPptyFile(String pptyfile[]) {
		TEMPpty.reloadProperties(pptyfile);
		LOG.debug("TEM interface: reloading properties file and ruleset file...");
		if (engineTEM != null) {
			engineTEM.reloadBufferAftDBChange();
		} else {
			engineTEM = new TEMEngine(1);
		}

		DataConfig.reloadDataConfig();
		LOG.debug("TEM interface: reloading properties file and ruleset file OK");
		JOptionPane.showMessageDialog(null, "Property file reloaded sucessfully.", "Reload Buffer", 1);
	}

	public static synchronized void stopEngines() {
		LOG.debug("Stopping all engines....");
		if (engineTEM != null) {
			engineTEM.stopTEMEngineClearBuffer();
		}

	}

	public static synchronized TEM_DEM getDEMCorbaServer() throws Exception {
		TEM_DEM dem_obj = null;
		String name = String.valueOf(new StringBuffer(TEMPpty.idNameLvl1).append(TEMPpty.idNameLvl2).append(
				TEMPpty.idNameLvl3));
		try {
			LOG.debug("Initialising ORB...");
			String ORBInitRef = "NameService=corbaloc:iiop:";

			ORBInitRef = ORBInitRef
					+ String.valueOf(new StringBuffer(TEMPpty.nameServerAddress).append(":").append(
							TEMPpty.nameServerPort).append("/").append(TEMPpty.nameService));
			LOG.debug(ORBInitRef);
			Properties orbPpty = new Properties();

			orbPpty.setProperty("ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(((String[]) (null)), orbPpty);

			LOG.debug("Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.nameService);

			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			LOG.debug("Resolving Name:" + name);

			obj = context.resolve_str(name);
			LOG.debug("Object Resolved");

			dem_obj = TEM_DEMHelper.narrow(obj);
			LOG.debug("Successful in obtaining TIM Corba object.");
		} catch (Exception e) {
			LOG.error("Error in obtaining TIM corba object:" + e.getMessage(), e);
			throw e;
		}
		return dem_obj;
	}

	public static synchronized TEM_SIM getSIMCorbaServer() throws Exception {
		TEM_SIM dem_obj = null;
		String name = String.valueOf(new StringBuffer(TEMPpty.isNameLvl1).append(TEMPpty.isNameLvl2).append(
				TEMPpty.isNameLvl3));
		try {
			LOG.debug("Initialising ORB...");
			String ORBInitRef = "NameService=corbaloc:iiop:";

			ORBInitRef = ORBInitRef
					+ String.valueOf(new StringBuffer(TEMPpty.nameServerAddress).append(":").append(
							TEMPpty.nameServerPort).append("/").append(TEMPpty.nameService));
			LOG.debug(ORBInitRef);
			Properties orbPpty = new Properties();

			orbPpty.setProperty("ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(((String[]) (null)), orbPpty);

			LOG.debug("Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.nameService);

			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			LOG.debug("Resolving Name:" + name);

			obj = context.resolve_str(name);
			LOG.debug("Object Resolved");

			dem_obj = TEM_SIMHelper.narrow(obj);
			LOG.debug("Successful in obtaining TIM Corba object.");
		} catch (Exception e) {
			LOG.error("Error in obtaining TIM corba object:" + e.getMessage(), e);
			throw e;
		}
		return dem_obj;
	}

	public static synchronized void getOrb(String ORBInitRef) {

		for (boolean flag = true; flag;)
			try {
				Properties orbPpty = new Properties();
				orbPpty.setProperty("ORBInitRef", ORBInitRef);
				intfORB = ORB.init(((String[]) (null)), orbPpty);
				flag = false;
			} catch (Exception e) {
				LOG.error(new StringBuffer("Cannot init ORB, trying every ").append(TEMPpty.corbaRetryCycle / 1000)
						.append(" seconds"));
				try {
					Thread.sleep(TEMPpty.corbaRetryCycle);
				} catch (Exception timeout) {
					LOG.error("Timeout getOrb :" + timeout.getMessage(), timeout);
				}
			}

	}

	public static synchronized void initNameService(String nameService) {
		for (boolean flag = true; flag;)
			try {
				org.omg.CORBA.Object obj = intfORB.resolve_initial_references(nameService);
				intfContext = NamingContextExtHelper.narrow(obj);
				flag = false;
			} catch (Exception e) {
				LOG.debug(new StringBuffer("Cannot find Naming Service, trying every ").append(
						TEMPpty.corbaRetryCycle / 1000).append(" seconds"));
				try {
					Thread.sleep(TEMPpty.corbaRetryCycle);
				} catch (Exception timeout) {
					LOG.error("Timeout initNameService :" + timeout.getMessage(), timeout);
				}
			}

	}

	public static int updateTEMSubSysStatusToDB(String funcname, int status) {
		int isSaveOk = 0;
		DBConnect dbconnLive = null;
		try {
			LOG.trace("updateTEMSubSysStatusToDB(): establishLiveConnection");
			dbconnLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
			String sqlString = String.valueOf(new StringBuffer("UPDATE DBO.TEM_STATUS SET STATUS=").append(status)
					.append(" WHERE FUNC_NAME='").append(funcname).append("'"));

			dbconnLive.executeUpdate(sqlString);

			LOG.debug(new StringBuffer("updateTEMSubSysStatusToDB():DBO.TEM_STATUS funcname=").append(funcname).append(
					" status=").append(status));
		} catch (SQLException e) {
			LOG.error("Error in updateTEMSubSysStatusToDB(). " + e.getMessage(), e);
			isSaveOk = -1;
		} finally {
			try {
				if (dbconnLive != null) {
					dbconnLive.dbClose();
				}

			} catch (Exception e) {
				LOG.error("Error in updateTEMSubSysStatusToDB(). " + e.getMessage(), e);

			}
		}
		return isSaveOk;
	}

	public static int initTEMSubSysStatusFromDB(String funcname) {
		OracleResultSet result = null;
		int status = 1;
		DBConnect dbconnLive = null;
		try {
			LOG.trace("initTEMSubSysStatusFromDB(): establishLiveConnection");
			dbconnLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
			String sql_string = String.valueOf(new StringBuffer("SELECT * FROM DBO.TEM_STATUS WHERE FUNC_NAME='")
					.append(funcname).append("'"));
			result = dbconnLive.executeQuery(sql_string);
			while (result.next()) {
				status = result.getNUMBER("STATUS").intValue();
			}

			LOG.debug(new StringBuffer("initTEMSubSysStatusFromDB():DBO.TEM_STATUS funcname=").append(funcname).append(
					" status=").append(status));
		} catch (SQLException e) {
			LOG.error("Error in initTEMSubSysStatusFromDB(). " + e.getMessage());

		} finally {
			try {
				if (result != null) {
					result.close();
				}
				if (dbconnLive != null) {
					dbconnLive.dbClose();
				}
			} catch (Exception e) {
				LOG.error("Error in updateTEMSubSysStatusToDB(). " + e.getMessage(), e);

			}
		}
		return status;
	}

}
