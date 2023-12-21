/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.visibroker;

import com.tim.simulator.utils.TiHubConstant;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExtHelper;

/**
 *
 * @author harvy.torres
 */
public class TiHubVisibroker {
    private static final Logger log = Logger.getLogger(TiHubVisibroker.class);
    
    /** get ORB */
    public static void getOrb() {
        Properties p = null;
        boolean flag = true;
        while (flag) {
                try {
                        p = new Properties();

                        log.info(TiHubConstant.getNameServerAddress());
                        
                        log.info(TiHubConstant.getNameServerPort());
                        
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
                            e.printStackTrace();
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
