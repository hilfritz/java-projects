package itransport.oim.intf.rimsro;

import itransport.oim.rimsro.corba.RIMSRO_OIE_InterfaceHelper;

import java.io.FileInputStream;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Lu Bin
 * @version 1.0
 */

public class RIMSROCorbaClientThread implements Runnable {
	private static Logger log = Logger.getLogger(RIMSROCorbaClientThread.class);
	private static boolean _ready = false;
	private String _ProjectContextName = null;
	private String _OIContextName = null;
	private String _RIMSRO_OIInterfaceName = null;
	private String _NameServerAddress = null;
	private String _NameServerPort = null;
	private NamingContextExt _context = null;
	private ORB _orb = null;
	private String _fileName = null;

	public RIMSROCorbaClientThread(String name) {
		_fileName = name;
	}

	public void start() {
		Thread d = new Thread(this);
		d.start();
	}

	@Override
	public void run() {
		try {
			Properties pp = new Properties();
			FileInputStream fis = new FileInputStream(_fileName);
			pp.load(fis);
			fis.close();
			_ProjectContextName = pp.getProperty("ProjectContextName");
			_OIContextName = pp.getProperty("OIContextName");
			_RIMSRO_OIInterfaceName = pp.getProperty("RIMSROOIInterfaceName");
			_NameServerAddress = pp.getProperty("NameServerAddress");
			_NameServerPort = pp.getProperty("NameServerPort");
		} catch (Exception e) {
			log.error("RIMSROCorbaClientThread.run ", e);
			System.exit(1);
		}
		while (true) {
			if (!_ready) {
				init();
			}
			doPing();
			try {
				Thread.sleep(120000);
			} catch (Exception timeout) {
			}
		}
	}

	/*
	 * public static boolean isReady() { return _ready; }
	 */

	/*
	 * public static void setReady(boolean ready) { _ready=ready; }
	 */
	private void doPing() {
		try {
			RIMSROInterface._intf.RIMSRO_Ping(RIMSROInterface._dataStatus);
			// System.out.println("RIMSRO_Ping");
			log.info("RIMSRO_Ping");
		} catch (Exception e) {
			_ready = false;
			log.error("RIMSROCorbaClientThread.doPing ", e);
		}
	}

	public void init() {
		String fullname = null;

		// System.out.println("Init RIMSRO CorbaClient");
		log.info("Init RIMSRO CorbaClient");
		try {
			resetORB();
			Properties p = new Properties();
			p.put("ORBInitRef", "NameService=corbaloc:iiop:" + _NameServerAddress + ":" + _NameServerPort
					+ "/NameService");
			_orb = ORB.init((String[]) null, p);
			// ORB orb = ORB.init((String[])null,null);
			org.omg.CORBA.Object obj = _orb.resolve_initial_references("NameService");
			_context = NamingContextExtHelper.narrow(obj);
			// we can also resolve the name in one step:
			fullname = _ProjectContextName + "/" + _OIContextName + "/" + _RIMSRO_OIInterfaceName;
			NameComponent[] ns_fullname = _context.to_name(fullname);
			obj = _context.resolve(ns_fullname);
			RIMSROInterface._intf = RIMSRO_OIE_InterfaceHelper.narrow(obj);
			_ready = true;
			// _intf.OE_Ping();
			// System.out.println("Init RIMSRO CorbaClient success:"+fullname);
			log.info("Init RIMSRO CorbaClient success:" + fullname);
		} catch (Exception e) {
			log.error("RIMSROCorbaClientThread.init ", e);
			// e.printStackTrace();
		}
	}

	public void resetORB() {
		if (_orb != null) {
			try {
				_orb.shutdown(true);
			} catch (Exception e) {
				log.error("RIMSROCorbaClientThread.resetORB ", e);
				// e.printStackTrace();
			} finally {
				_orb = null;
			}
		}
		if (_context != null) {
			try {
				_context.destroy();
			} catch (Exception e) {
				log.error("RIMSROCorbaClientThread.resetORB ", e);
				// e.printStackTrace();
			} finally {
				_context = null;
			}
		}
		RIMSROInterface._intf = null;
	}

	/*
	 * public void resolve() { String fullname=null; try { //we can also resolve the name in one step: fullname =
	 * _ProjectContextName + "/" + _OIContextName + "/" + _RIMSRO_OIInterfaceName;
	 * 
	 * NameComponent[] ns_fullname = _context.to_name(fullname); org.omg.CORBA.Object obj =
	 * _context.resolve(ns_fullname); _intf = RIMSRO_OIE_InterfaceHelper.narrow(obj); _ready=true; //_intf.OE_Ping(); //
	 * System.out.println("Init CorbaClientRIMSRO success:"+fullname); } catch (Exception e) { // e.printStackTrace();
	 * _ready = false; } }
	 */
}