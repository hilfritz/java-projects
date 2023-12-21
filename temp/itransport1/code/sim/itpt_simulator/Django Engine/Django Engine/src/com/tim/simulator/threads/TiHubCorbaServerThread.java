package com.tim.simulator.threads;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import com.tim.simulator.connectivity.SocketConnectivity;
import com.tim.simulator.visibroker.TiHubCommonCorba;
import com.tim.simulator.utils.TiHubConstant;

import java.util.StringTokenizer;

import org.apache.log4j.Logger;
import org.omg.CORBA.Object;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;

public class TiHubCorbaServerThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubCorbaServerThread.class);
	
	/** default constructor */
	public TiHubCorbaServerThread() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		initCorbaServer();
	}

	/** init Corba server */
	public static void initCorbaServer() {
		try {
			// TiHubVBJUtility.resetORB();

			final StringTokenizer st = new StringTokenizer(TiHubConstant.getOIEDEMNamingService(), "/");
			String str_name = st.nextToken();
			NameComponent[] name = TiHubCommonCorba.getCorbaContext().to_name(str_name);
			try {
				TiHubCommonCorba.getCorbaContext().bind_new_context(name);
			} catch (final AlreadyBound abe) {
				log.warn(
						"The context with name '" + str_name + "' already exists, continuing...");
			}
			str_name += "/" + st.nextToken();
			name = TiHubCommonCorba.getCorbaContext().to_name(str_name);
			try {
				TiHubCommonCorba.getCorbaContext().bind_new_context(name);
			} catch (final AlreadyBound abe) {
				// log.info("The context with name '" + str_name + "' already exists, continuing...");
				log.warn(
						"The context with name '" + str_name + "' already exists, continuing...");
			}

			// bind TI-Hub interface for OIE
//			name = TiHubCommonCorba.getCorbaContext().to_name(str_name + "/" + st.nextToken());
//			TiHubCommonCorba.getCorbaContext().rebind(name, (Object) TiHubCommonCorba.getMyOIEObj());

			// bind TI-Hub interface for TEM
			name = TiHubCommonCorba.getCorbaContext().to_name(TiHubConstant.getTEMDEMNamingService());
			TiHubCommonCorba.getCorbaContext().rebind(name, (Object) TiHubCommonCorba.getMyTEMObj());

			// bind TI-Hub interface for SYSAW
//			name = TiHubCommonCorba.getCorbaContext().to_name(TiHubConstant.getSYSDEMNamingService());
//			TiHubCommonCorba.getCorbaContext().rebind(name, (Object) TiHubCommonCorba.getMySysObj());

			TiHubCommonCorba.getRootPoa().the_POAManager().activate();
			
                        log.info("Server is ready");
			TiHubCommonCorba.getOrb().run();
                        


		} catch (final Exception e) {
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubCorbaServerThread.initCorbaServer " + e.toString());
		}
	}
}