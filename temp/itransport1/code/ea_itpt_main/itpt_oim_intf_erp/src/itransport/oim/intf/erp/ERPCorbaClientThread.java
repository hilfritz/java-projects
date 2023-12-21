package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies</p>
 * @author Wang Dongyun
 * @version 1.0
 */

import itransport.oim.erp.corba.ERP_OIE_InterfaceHelper;
import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

public class ERPCorbaClientThread implements Runnable {
	private static Logger log = Logger.getLogger(ERPCorbaClientThread.class);

	private boolean _ready = false;
	private NamingContextExt _context = null;
	private ORB _orb = null;

	public ERPCorbaClientThread() {
	}

	public void start() {
		Thread d = new Thread(this);
		d.start();
	}

	@Override
	public void run() {

		while (true) {
			if (!_ready) {
				init();
			}
			doPing();
			try {
				Thread.sleep(30000);
			} catch (Exception timeout) {
			}
		}
	}

	public void init() {
		String fullname = null;

		try {
			resetORB();

			Properties pp = PropertiesUtil.getApplicationProperties();

			String projectContextName = pp.getProperty("ProjectContextName");
			String oiContextName = pp.getProperty("OIContextName");
			String erp_OIInterfaceName = pp.getProperty("ERPOIInterfaceName");
			String nameServerAddress = pp.getProperty("NameServerAddress");
			String nameServerPort = pp.getProperty("NameServerPort");

			Properties p = new Properties();
			p.put("ORBInitRef", "NameService=corbaloc:iiop:" + nameServerAddress + ":" + nameServerPort
					+ "/NameService");
			p.putAll(PropertiesUtil.getVbrokerProperties());

			_orb = ORB.init((String[]) null, p);

			org.omg.CORBA.Object obj = _orb.resolve_initial_references("NameService");
			_context = NamingContextExtHelper.narrow(obj);
			// we can also resolve the name in one step:
			fullname = projectContextName + "/" + oiContextName + "/" + erp_OIInterfaceName;
			NameComponent[] ns_fullname = _context.to_name(fullname);
			obj = _context.resolve(ns_fullname);
			ERPInterface._intf = ERP_OIE_InterfaceHelper.narrow(obj);
			_ready = true;
			log.info("Init ERP CorbaClient success:" + fullname);

		} catch (Exception e) {
			log.error("ERPCorbaClientThread.init ", e);
			_ready = false;
		}
	}

	public void resetORB() {
		if (_orb != null) {
			try {
				_orb.shutdown(true);
			} catch (Exception e) {
				log.error("ERPCorbaClientThread.resetORB " + e.toString());
			} finally {
				_orb = null;
			}
		}
		if (_context != null) {
			try {
				_context.destroy();
			} catch (Exception e) {
				log.error("ERPCorbaClientThread.resetORB " + e.toString());
			} finally {
				_context = null;
			}
		}
		ERPInterface._intf = null;
	}

	private void doPing() {
		try {
			ERPInterface._intf.ERPO_Ping(ERPInterface._dataStatus);
			log.info("ERPO_Ping"); // added by Wang Dongyun on 22/04/2005
		} catch (Exception e) {
			_ready = false;
			log.error("ERPCorbaClientThread.doPing " + e.toString());
		}
	}
}