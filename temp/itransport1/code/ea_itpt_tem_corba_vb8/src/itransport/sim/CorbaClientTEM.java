package itransport.sim;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import itransport.tem.logger.ILogger;
import itransport.tem.temintf.corba.SIM_TEM;
import itransport.tem.temintf.corba.SIM_TEMHelper;
import itransport.tem.utils.TEMPpty;

public class CorbaClientTEM {
	private static final Log LOG = LogFactory.getLog(CorbaClientTEM.class);

	public static boolean isReady() {
		return _ready;
	}

	public CorbaClientTEM() {
		log_.debug("sim", "CorbaClientTEM",
				"Instantiating CorbaClientTEM().  Acting as SIMClient to send data from SIM to TEM.");
		if (_tem_obj == null)
			try {
				getTEMCorbaServer();
			} catch (Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
	}

	public static boolean getTEMCorbaServer() throws Exception {
		String name = String.valueOf(String.valueOf((new StringBuffer(String
				.valueOf(String.valueOf(TEMPpty.siNameLvl1)))).append(TEMPpty.siNameLvl2).append(TEMPpty.siNameLvl3)));
		try {
			log_.debug("sim", "CorbaClientTEM", "Initialising ORB...");
			String ORBInitRef = "NameService=corbaloc:iiop:";
			ORBInitRef = String.valueOf(ORBInitRef)
					+ String.valueOf(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String
							.valueOf(TEMPpty.nameServerAddress)))).append(":").append(TEMPpty.nameServerPort).append(
							"/").append(TEMPpty.nameService))));
			Properties orbPpty = new Properties();
			orbPpty.put("ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(((String[]) (null)), orbPpty);
			log_.debug("sim", "CorbaClientTEM", "Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.nameService);
			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			log_.debug("sim", "CorbaClientTEM", "Resolving Name:".concat(String.valueOf(String.valueOf(name))));
			obj = context.resolve_str(name);
			log_.debug("sim", "CorbaClientTEM", "Object Resolved");
			_tem_obj = SIM_TEMHelper.narrow(obj);
			_ready = true;
			log_.debug("sim", "CorbaClientTEM",
					"Successful in obtaining TEM Corba object. Ready for SIM to send data to TEM");
		} catch (Exception e) {
			log_.error("sim", "CorbaClientTEM", "Error in obtaining TEM corba object:".concat(String.valueOf(String
					.valueOf(e.getMessage()))));
			LOG.error("Exception caught: " + e.getMessage(), e);
			throw e;
		}
		return _ready;
	}

	public boolean sendEventImpact(int sim_id, long sim_end_time, float ave_speed, int ave_delay, int ave_density,
			String Road_Name[], float Q_Length[]) {
		boolean isProcessOk = _tem_obj.SI_EventImpact(sim_id, sim_end_time, ave_speed, ave_delay, ave_density,
				Road_Name, Q_Length);
		log_.debug("sim", "CorbaClientTEM", String.valueOf(String
				.valueOf((new StringBuffer("sendEventImpact(): ReqID=")).append(sim_id).append(" Spd=").append(
						ave_speed).append(" delay=").append(ave_delay).append(" density=").append(ave_density))));
		return isProcessOk;
	}

	public boolean sendIPMOE(int sim_id, long sim_end_time, float ave_speed, int ave_delay, int ave_density,
			int time_restoreLOS, String Road_Name[]) {
		boolean isProcessOk = _tem_obj.SI_ActionPlanMOE(sim_id, sim_end_time, ave_speed, ave_delay, ave_density,
				time_restoreLOS, Road_Name);
		log_.debug("sim", "CorbaClientTEM", String.valueOf(String.valueOf((new StringBuffer("sendIPMOE(): ReqID="))
				.append(sim_id).append(" Spd=").append(ave_speed).append(" delay=").append(ave_delay).append(
						" density=").append(ave_density))));
		return isProcessOk;
	}

	public static void main(String args[]) {
		String property_filename[] = new String[args.length];
		property_filename = args;
		PPTY = new TEMPpty(property_filename);
		boolean isProcess1OK = false;
		boolean isProcess2OK = false;
		int reqID = 1;
		float aveSpd = 11.2F;
		int aveDelay = 3;
		int aveDensity = 44;
		int timeToRestoreLOS = 55;
		String name[] = { "ADAM ROAD", "ALEXANDRA ROAD" };
		float q[] = { 3.2F, 2.1F };
		CorbaClientTEM simClientTest = new CorbaClientTEM();
		int test_case_switch = TEMPpty.getIntPpty("Test_case_switch");
		switch (test_case_switch) {
		default:
			break;

		case 1: // '\001'
			reqID = 1;
			isProcess1OK = simClientTest.sendEventImpact(reqID, System.currentTimeMillis(), aveSpd, aveDelay,
					aveDensity, name, q);
			if (isProcess1OK)
				log_.debug("sim", "CorbaClientTEM", "1 Test SI_EventImpact(): ReqID=".concat(String.valueOf(String
						.valueOf(reqID))));
			else
				log_.debug("sim", "CorbaClientTEM", "Error with SI_EventImpact(), unable to set system status, ID="
						.concat(String.valueOf(String.valueOf(reqID))));
			break;

		case 2: // '\002'
			reqID = 2;
			isProcess1OK = simClientTest.sendIPMOE(reqID, System.currentTimeMillis(), aveSpd, aveDelay, aveDensity,
					timeToRestoreLOS, name);
			if (isProcess1OK)
				log_.debug("sim", "CorbaClientTEM", "2 Test SI_ActionPlanMOE(): Update system status to true, ID="
						.concat(String.valueOf(String.valueOf(reqID))));
			else
				log_.debug("sim", "CorbaClientTEM", "Error with SI_ActionPlanMOE(), unable to set system status, ID="
						.concat(String.valueOf(String.valueOf(reqID))));
			break;
		}
	}

	private static SIM_TEM _tem_obj = null;
	private static boolean _ready;
	private static final ILogger log_ = ILogger.getLogger();
	private static final String pkg_ = "sim";
	private static final String class_ = "CorbaClientTEM";
	private static TEMPpty PPTY;

}
