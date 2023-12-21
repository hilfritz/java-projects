package itransport.oim.intf.ers;

import itransport.oim.ersintf.corba.OI_ERS_Interface;
import itransport.oim.ersintf.corba.OI_ERS_InterfaceHelper;
import itransport.oim.ersintf.corba.OI_ERS_InterfacePOA;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class CorbaServerOI extends OI_ERS_InterfacePOA{
	private static boolean _ready = false;

	private static Logger log = Logger.getLogger(CorbaClientOI.class);

	public CorbaServerOI() {
	}

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		try {
			POA my_poa = GlobalVars.getPOA("OI_ERS_Interface_poa");
			CorbaServerOI servant = new CorbaServerOI();

			// Decide on the ID for the servant
			byte[] ap_id = my_poa.activate_object(servant);
			OI_ERS_Interface ap = OI_ERS_InterfaceHelper.narrow(
					my_poa.id_to_reference(ap_id));

			//get naming context
			NamingContextExt rootContext = GlobalVars.getNamingContext();

			//resolve project context
			String name1 = Configs.getProjectContextName();
			NamingContext context1 = GlobalVars.bindContext(rootContext, name1);

			//resolve intermidiate context
			String name2 = Configs.getERSContextName();
			NamingContext context2 = GlobalVars.bindContext(context1, name2);

			//then we bind our interface
			String interfaceName = Configs.getOIERSInterfaceName();
			NameComponent[] ns_name = {new NameComponent(interfaceName, "")};
			context2.rebind(ns_name, ap);

			//activate servant
			my_poa.the_POAManager().activate();
			_ready = true;
			runOrb();
		}
		catch (Exception e) {
			_ready = false;
			log.error(e);
		}
	}

	private static void runOrb() {
		Thread d = new Thread(new Runnable() {
			public void run() {
				log.info("Entering the ORB event loop...\n");
				GlobalVars.orb.run();
				log.info("runOrb() exits");
			}
		},"CorbaServerOI");
		d.start();
	}


	public int OI_ERS_ACK (long time,
			String sign_id,
			String type,
			String message)
	{
		try{
			log.info("CorbaServerOI::OI_ERS_ACK() start,  sign_id="+
					sign_id+ " type="+type+" message="+message);

			time = System.currentTimeMillis();
			if(sign_id.equalsIgnoreCase("ERS_IT_CLNK")){
				log.info("CorbaServerOI::OI_ERS_ACK() end");
				return GlobalVars.RETURN_SUCCESS;
			}
			String msg = Processer.processAlarmAck(time,sign_id,type,message);

			if(GlobalVars.socketio != null){
				GlobalVars.socketio.writeln(msg);
				log.info("CorbaServerOI::OI_ERS_ACK() end");
				return GlobalVars.RETURN_SUCCESS;
			}
		}catch(IOException e){
			log.error(e);
		}
		log.info("CorbaServerOI::OI_ERS_ACK() Socket is not ready");
		return GlobalVars.RETURN_FAILED;

	}

	public int OI_ERS_Ping ()
	{
		log.info("CorbaServerOI::OI_ERS_Ping()");
		return GlobalVars.RETURN_SUCCESS;
	}


}