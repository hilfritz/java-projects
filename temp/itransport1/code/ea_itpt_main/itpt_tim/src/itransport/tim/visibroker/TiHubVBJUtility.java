package itransport.tim.visibroker;

import itransport.oim.oie.corba.DEM_OIEHelper;
import itransport.sim.demsim.corba.DEM_SIMHelper;
import itransport.tcserver.wstrafinfo.WebServerTrafInfoConsHelper;
import itransport.tem.demtem.corba.DEM_TEMHelper;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.diss.corba.DEM_DISSHelper;
import itransport.tim.utils.TiHubConstant;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExtHelper;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to for Visibroker.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0
 */

public class TiHubVBJUtility {
	private static final Logger log = Logger.getLogger(TiHubVBJUtility.class);
	
	/** default constructor */
	public TiHubVBJUtility() {
	}

	/** get Web Corba server */
	public static void getWebCorbaServer(final int i) {
		BufferedReader input = null;
		String ior = null;
		org.omg.CORBA.Object obj = null;

		try {
			input = new BufferedReader(new FileReader(TiHubConstant.getWebIORName(i)));
			// log.info(TiHubConstant.getWebIORName(i));
			ior = input.readLine();
			obj = TiHubCommonCorba.getOrb().string_to_object(ior);
			TiHubCommonCorba.getWebServerTrafInfoCons()[i] = WebServerTrafInfoConsHelper.narrow(obj);
			// log.info("get Web Server CORBA Server" + i + " success");
		} catch (final Exception e) {
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getWebCorbaServer "+e.toString());
			// log.info("get Web Server CORBA Server" + i + " not success");
			// e.printStackTrace();
		} finally {
			try {
				input.close();
			} catch (final Exception se) {
				log.error(se);
				// se.printStackTrace();
			}
			if (obj != null) {
				obj._release();
			}
			input = null;
			ior = null;
			obj = null;
		}
	}

	/** get Dissemination Corba Server */
	public static void getDISSCorbaServer() {
		BufferedReader input = null;
		String ior = null;
		org.omg.CORBA.Object obj = null;

		try {
			input = new BufferedReader(new FileReader(TiHubConstant.getDISSIORName()));
			// log.info(TiHubConstant.getDISSIORName());
			ior = input.readLine();
			obj = TiHubCommonCorba.getOrb().string_to_object(ior);
			TiHubCommonCorba.setDISSServer(DEM_DISSHelper.narrow(obj));
			// log.info("get Dissemination Server CORBA Server success");
		} catch (final Exception e) {
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getDISSCorbaServer "+e.toString());
			// log.info("get Dissemination Server CORBA Server not success");
			// e.printStackTrace();
		} finally {
			try {
				input.close();
			} catch (final Exception se) {
				log.error(se);
				// se.printStackTrace();
			}
			if (obj != null) {
				obj._release();
			}
			input = null;
			ior = null;
			obj = null;
		}
	}

	// public static void getTelecomCorbaServer()
	// {
	// BufferedReader input = null;
	// String ior = null;
	// org.omg.CORBA.Object obj = null;
	//
	// try
	// {
	// input = new BufferedReader(new FileReader(TiHubConstant.getTelecomIORName()));
	// ior = input.readLine();
	// obj = TiHubCommonCorba.getOrb().string_to_object(ior);
	// TiHubApp._TELECOM_server = TelcoServerTrafficInfoConsHelper.narrow(obj);
	// log.info("get Telecom Server CORBA Server success");
	// }
	// catch (Exception e)
	// {
	// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getTelecomCorbaServer "+e.toString());
	// log.info("get Telecom Server CORBA Server not success");
	// e.printStackTrace();
	// }
	// finally
	// {
	// try
	// {
	// input.close();
	// }
	// catch(Exception se)
	// {}
	// input = null;
	// ior = null;
	// obj = null;
	// }
	// }

	/** get OIE Corba Server */
	public static void getOIECorbaServer() {
		org.omg.CORBA.Object obj = null;

		try {
			obj = TiHubCommonCorba.getCorbaContext().resolve_str(TiHubConstant.getDEMOIENamingService());
			TiHubCommonCorba.setOIEServer(DEM_OIEHelper.narrow(obj));
			// log.info("get OI Engine CORBA Server success");
			// itransport.tim.OIE_DEMImpl.resendTEMSIMStatus();
		} catch (final Exception e) {
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getOIECorbaServer "+e.toString());
			// log.info("get OI Engine CORBA Server not success");
			// e.printStackTrace();
		} finally {
			if (obj != null) {
				obj._release();
			}
			obj = null;
		}
	}

	/** get TEM Corba Server */
	public static void getTEMCorbaServer() {
		org.omg.CORBA.Object obj = null;

		try {
			obj = TiHubCommonCorba.getCorbaContext().resolve_str(TiHubConstant.getDEMTEMNamingService());
			TiHubCommonCorba.setTEMServer(DEM_TEMHelper.narrow(obj));
			// log.info("get Inference CORBA Server success");
		} catch (final Exception e) {
			log.error(e);

		} finally {
			if (obj != null) {
				obj._release();
			}
			obj = null;
		}
	}

	/** get SIM Corba Server */
	public static void getSIMCorbaServer() {
		org.omg.CORBA.Object obj = null;

		try {
			obj = TiHubCommonCorba.getCorbaContext().resolve_str(TiHubConstant.getDEMSIMNamingService());
			TiHubCommonCorba.setSIMServer(DEM_SIMHelper.narrow(obj));
			// log.info("get Simulation CORBA Server success");
		} catch (final Exception e) {
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getSIMCorbaServer "+e.toString());
			// log.info("get Simulation CORBA Server not success");
			// e.printStackTrace();
		} finally {
			if (obj != null) {
				obj._release();
			}
			obj = null;
		}
	}

	/** get ORB */
	public static void getOrb() {
		Properties p = null;
		boolean flag = true;
		while (flag) {
			try {
				p = new Properties();

				p.put("ORBInitRef", "NameService=corbaloc:iiop:" + TiHubConstant.getNameServerAddress() + ":"
						+ TiHubConstant.getNameServerPort() + "/NameService");
				// p.put("borland.enterprise.licenseDir", TiHubConstant.getBorlandLicenseDir());
				log.info(
						"ORBInitRef = NameService=corbaloc:iiop:" + TiHubConstant.getNameServerAddress() + ":"
								+ TiHubConstant.getNameServerPort() + "/NameService");

				TiHubCommonCorba.setOrb(ORB.init(((String[]) (null)), p));

				// p = System.getProperties();
				// p.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
				// p.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");
				// p.put("borland.enterprise.licenseDir", "/usr/local/BES/var/");
				// String temp = "NameService=corbaloc:iiop:" + TiHubConstant.getNameServerAddress() + ":"
				// + TiHubConstant.getNameServerPort() + "/NameService";
				// p.put("ORBInitRef", temp);
				// System.setProperties(p);
				// ORB orb = ORB.init((String[]) null, null);
				// TiHubCommonCorba.setOrb(orb);

				flag = false;

			} catch (final Exception e) {
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getOrb " + e.toString());
				try {
					Thread.sleep(2000);// sleep for 2 seconds
				} catch (final Exception timeout) {
				}
			}
		}
	}

	/** init Naming service */
	public static void initNameService() {
		boolean flag = true;
		TiHubCommonCorba.setCorbaContext(null);

		while (flag) {
			try {
				log.info("Initialize the naming service: resolve initial reference");
				final org.omg.CORBA.Object obj = TiHubCommonCorba.getOrb().resolve_initial_references("NameService");
				log.info("Initialize the naming service: set corba context");
				TiHubCommonCorba.setCorbaContext(NamingContextExtHelper.narrow(obj));
				flag = false;
				// log.info("initNameService success");
				log.info("initNameService success");
			} catch (final Exception e) {
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubVBJUtility.initNameService " + e.toString());
				// e.printStackTrace();
				// log.info("Cannot find Naming Service, will try every 2 seconds");
				try {
					Thread.sleep(2000);// sleep for 2 seconds
				} catch (final Exception timeout) {
				}
			}
		}
	}

	/** reset ORB */
	public static void resetORB() {
		// if (TiHubCommonCorba.getOrb()!=null)
		// {
		// try
		// {
		// TiHubCommonCorba.getOrb().shutdown(false);
		// }
		// catch(Exception e)
		// {
		// TiHubCommon.getErrorLog().write("TiHubVBJUtility.resetORB "+e.toString());
		// e.printStackTrace();
		// }
		// finally
		// {
		// TiHubCommonCorba.getOrb() = null;
		// }
		// }
		if (TiHubCommonCorba.getCorbaContext() != null) {
			try {
				TiHubCommonCorba.getCorbaContext().destroy();
			} catch (final Exception e) {
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubVBJUtility.resetORB "+e.toString());
				// e.printStackTrace();
			} finally {
				TiHubCommonCorba.setCorbaContext(null);
			}
		}
	}
}