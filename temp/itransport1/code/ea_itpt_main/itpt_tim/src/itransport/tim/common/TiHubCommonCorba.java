package itransport.tim.common;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;

import itransport.structDisseIncident;
import itransport.oim.oie.corba.DEM_OIE;
import itransport.sim.demsim.corba.DEM_SIM;
import itransport.sysaw.corba.SysawTimInterface;
import itransport.tcserver.wstrafinfo.WebServerTrafInfoCons;
import itransport.tem.demtem.corba.DEM_TEM;
import itransport.tim.TiHubCorbaServerThread;
import itransport.tim.dem.corba.OIE_DEM;
import itransport.tim.dem.corba.TEM_DEM;
import itransport.tim.diss.corba.DEM_DISS;
import itransport.tim.utils.TiHubConstant;

public class TiHubCommonCorba {
	private static final Logger log = Logger.getLogger(TiHubCommonCorba.class);
	
	private static DEM_OIE _OIE_server = null;
	private static DEM_TEM _TEM_server = null;
	private static DEM_SIM _SIM_server = null;
	private static DEM_DISS _DISS_server = null;
	private static OIE_DEM _my_oie_obj = null;
	private static TEM_DEM _my_tem_obj = null;
	private static TiHubCorbaServerThread _corbaServer = null;
	private static org.omg.PortableServer.POA _root_poa = null;
	private static ORB _orb = null;
	private static NamingContextExt _corbaContext = null;
	private static WebServerTrafInfoCons[] _WEB_server = null;

	// ST october 2010: Added for RP147- Sysadm module
	private static SysawTimInterface _my_sys_obj = null;

	public static void setOIEServer(final DEM_OIE _OIE_server) {
		TiHubCommonCorba._OIE_server = _OIE_server;
	}

	public static DEM_OIE getOIEServer() {
		return _OIE_server;
	}

	public static void setTEMServer(final DEM_TEM _TEM_server) {
		TiHubCommonCorba._TEM_server = _TEM_server;
	}

	public static DEM_TEM getTEMServer() {
		return _TEM_server;
	}

	public static void setSIMServer(final DEM_SIM _SIM_server) {
		TiHubCommonCorba._SIM_server = _SIM_server;
	}

	public static DEM_SIM getSIMServer() {
		return _SIM_server;
	}

	public static void setDISSServer(final DEM_DISS _DISS_server) {
		TiHubCommonCorba._DISS_server = _DISS_server;
	}

	public static DEM_DISS getDISSServer() {
		return _DISS_server;
	}

	public static void setMyOIEObj(final OIE_DEM _my_oie_obj) {
		TiHubCommonCorba._my_oie_obj = _my_oie_obj;
	}

	public static OIE_DEM getMyOIEObj() {
		return _my_oie_obj;
	}

	public static void setMyTEMObj(final TEM_DEM _my_tem_obj) {
		TiHubCommonCorba._my_tem_obj = _my_tem_obj;
	}

	public static TEM_DEM getMyTEMObj() {
		return _my_tem_obj;
	}

	public static SysawTimInterface getMySysObj() {
		return _my_sys_obj;
	}

	public static void setMySysObj(final SysawTimInterface _my_sys_obj) {
		TiHubCommonCorba._my_sys_obj = _my_sys_obj;
	}

	public static SysawTimInterface getMySYSObj() {
		return _my_sys_obj;
	}

	public static void setCorbaServer(final TiHubCorbaServerThread _corbaServer) {
		TiHubCommonCorba._corbaServer = _corbaServer;
	}

	public static TiHubCorbaServerThread getCorbaServer() {
		return _corbaServer;
	}

	public static void setRootPoa(final org.omg.PortableServer.POA _root_poa) {
		TiHubCommonCorba._root_poa = _root_poa;
	}

	public static org.omg.PortableServer.POA getRootPoa() {
		return _root_poa;
	}

	public static void setOrb(final ORB _orb) {
		TiHubCommonCorba._orb = _orb;
	}

	public static ORB getOrb() {
		return _orb;
	}

	public static void setCorbaContext(final NamingContextExt _corbaContext) {
		TiHubCommonCorba._corbaContext = _corbaContext;
	}

	public static NamingContextExt getCorbaContext() {
		return _corbaContext;
	}

	public static void setWebServerTrafInfoCons(final WebServerTrafInfoCons[] _WEB_server) {
		TiHubCommonCorba._WEB_server = _WEB_server;
	}

	public static WebServerTrafInfoCons[] getWebServerTrafInfoCons() {
		return _WEB_server;
	}

	public static boolean sendToDissem(structDisseIncident dissIR) {
		boolean send = true;
		if (TiHubConstant.getSendIncidentToDissem().equals("N")) {
			send = false;
			log.info("SEND_INCIDENT_TO_DISSEM is disabled, not sending to Dissem");

		} else if (TiHubConstant.getEaBlocked().equals("Y") && dissIR.loc_type == 3) {
			send = false;
			log.info("Incident: EA blocked, not sending to Dissem");
		} else if (TiHubConstant.getEmasBlocked().equals("Y") && (dissIR.loc_type == 0 || dissIR.loc_type == 1)) {
			if (!dissIR.road_name.equals("KPE") && !dissIR.road_name.equals("FCT")){
				send = false;
				log.info("Incident: EMAS blocked, not sending to Dissem");
			}
		} else if (TiHubConstant.getKpeBlocked().equals("Y") && (dissIR.road_name.equals("KPE") || dissIR.road_name.equals("MCE"))) {
			send = false;
			log.info("Incident: KPE/MCE blocked, not sending to Dissem");
		}

		return send;
	}
}
