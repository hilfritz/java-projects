package itransport.oim.intf.ers;

import itransport.Tech_Alarm_ERS;
import itransport.oim.oie.corba.ERS_OI_Interface;
import itransport.oim.oie.corba.ERS_OI_InterfaceHelper;

import java.util.Date;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class CorbaClientOI {
	private static boolean _ready;
	public static boolean firstEstablished = true;

	private static Logger log = Logger.getLogger(CorbaClientOI.class);

	static ERS_OI_Interface _ers_oi_intf = null;

	public static void init() {
		Properties p = System.getProperties();
		p.put("ORBInitRef", Configs.getORBInitRef());
		p.put("vbroker.orb.enableBiDir","both");//server|both|none
		System.setProperties(p);
		firstEstablished = false;

		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			String fullname = Configs.getProjectContextName() + "/" +
			Configs.getOIContextName() + "/" +
			Configs.getERSOIInterfaceName();

			NameComponent[] ns_fullname = context.to_name(fullname);

			org.omg.CORBA.Object obj = context.resolve(ns_fullname);
			_ers_oi_intf = ERS_OI_InterfaceHelper.narrow(obj);

			//actually call the server to see if it is really up
			_ers_oi_intf.ERS_OI_Ping();
			_ready = true;
		}
		catch (Exception e) {
			_ready = false;
			log.error(e);
		}
	}

	public static boolean isReady() {
		return _ready;
	}


	public static int ERS_OI_Link_Status(boolean status){
		if (!_ready) {
			log.warn("CorbaClientOI::ERS_OI_Link_Status(), CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try{
			_ers_oi_intf.ERS_OI_Link_Status(status);

			if(status)
				log.info("CorbaClientOI::ERS_OI_Link_Status(), ERS link is up");
			else
				log.info("CorbaClientOI::ERS_OI_Link_Status(), ERS link is down");

			return GlobalVars.RETURN_SUCCESS;
		}catch (Exception e) {
			log.error(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int ERS_OI_Ping() throws Exception {
		if (!_ready) {
			log.warn("CorbaClientOI::ERS_OI_Ping(), CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI::ERS_OI_Ping() ");
			int result = _ers_oi_intf.ERS_OI_Ping();
			_ready = true;
			log.info("CorbaClientOI::ERS_OI_Ping() done, "+result);
			return result;
		}
		catch (Exception e) {
			log.error(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int ERS_OI_Equip_Refresh(String sign_id){
		if (!_ready) {
			log.warn("CorbaClientOI::ERS_OI_Equip_Refresh(), CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.warn("CorbaClientOI::ERS_OI_Equip_Refresh() Sign_ID = "+sign_id);
			int result = _ers_oi_intf.ERS_OI_Equip_Refresh(sign_id);
			log.info("CorbaClientOI::ERS_OI_Equip_Refresh() done, "+result+"(sign_id = "+sign_id+")");
			return result;
		}
		catch (Exception e) {
			log.error(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int ERS_OI_Alarm(Tech_Alarm_ERS alarm){
		if (!_ready) {
			log.warn("CorbaClientOI::ERS_OI_Alarm(), CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try{
			Date sTime = new Date(alarm.detectDate);
			log.info("CorbaClientOI::ERS_OI_Alarm() alarm -> "+sTime.toString()+"\n" +alarm.toString());
			int result = _ers_oi_intf.ERS_OI_Alarm(alarm);
			log.info("CorbaClientOI::ERS_OI_Alarm() End, "+result);
			return result;
		}catch(Exception e){
			log.error(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}


}
