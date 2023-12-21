package itransport.oim.intf.ts;

import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.ITTSUtil;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.utils.DB_Connection;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * TSInterface main function class <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20051010  TMY       use log4j's DailyRollingFileAppender for logging; remove date info from default log filename
 * 1.1        20051010  TMY       rollover existing default log file if TS Intf is restarted on a day different from the last log day
 */

public class TSInterface {
    private static Logger log = Logger.getLogger(LinkManager.class);

	private static boolean _initialStartup = true;  // indicate whether IT_TS_LINK is being setup for the first time (if true, thread group need to be started; if false, thread group should wait/stop waiting)

	/**
	 * setup TSIntf connections for OIE_IT_LINK and IT_TS_LINK
	 * */
	public synchronized static void setupTSIntfConns() {
		boolean intLinkUp = false;
		boolean extLinkUp = false;
		Link link = null;
		/* setup the links only if both are down */
		try {
			link = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
			intLinkUp = link.isLinkUp();
			link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
			extLinkUp = link.isLinkUp();
		}
		catch (Exception ex) {
		}

		if (intLinkUp && extLinkUp) {
			return;
		}

		/**
		 * If it is not the first time for application to run then make all system made threads
		 * waiting
		 * */
		/*if(!ITTSServer.isInitialized())
          ITTSUtil.startThreadWaiting();*/

		setupOIEITLink();
		setupITTSLink();
	}

	/**
	 * setup OIE_IT_LINK
	 * */
	public static void setupOIEITLink() {
		Link link = null;
		/* setup OIE_IT_LINK only if it is down */
		try {
			link = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
			if (link.isLinkUp()) {
				return;
			}
		}
		catch (Exception ex) {
			log.error("OIE-TSIntf link setup Error.", ex);
		}

		log.info("OIE-TSIntf link setup Start.");

		/* build OIE_IT_LINK */
		while (true) {
			try {
				link = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
				if (!link.isLinkUp()) {
					link.startup();
				}
				break;
			}
			catch (Exception ex) {
				log.error("OIE-TSIntf link setup Error.", ex);
				try {
					Thread.sleep(PropertiesTSIntf.getCPerioConnect());
				}
				catch (InterruptedException interrupted) {
				}
			}
		}
		if (!isInitialStartup()) {
			ITTSUtil.stopThreadWaiting(BeanFactory.getRunnableIntLinkStatusMonitor());
		}
		log.info("OIE-TSIntf link setup End.");
	}

	/**
	 * setup IT_TS_LINK
	 * */
	public synchronized static void setupITTSLink() {
		//synchronized (lockITTS) {
		Link link = null;
		/* setup IT_TS_LINK only if it is down */
		try {
			link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
			if (link.isLinkUp()) {
				return;
			}
		}
		catch (Exception ex) {
			log.error("TS-TSIntf link setup Error.", ex);
		}

		log.info("TS-TSIntf link setup Start.");
		/**
		 * If it is not the first time for application to run then make all system made threads
		 * waiting
		 * */
		/*if (!ITTSServer.isInitialized())
          ITTSUtil.startThreadWaiting();*/

		/**
		 * build IT_TS_LINK up
		 * */
		try {
			link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
			if (!link.isLinkUp()) {
				link.startup();
				/**
				 * If it is not the first time for system to run then resume all system
				 * made threads
				 * */
			}
			if (link.isLinkUp()) {
				/* check whether IT_TS_LINK is being started for the first time */
				if (!isInitialStartup()) {
					ITTSUtil.stopThreadsWaiting();
				}
				else {
					ITTSUtil.startThreads(); // startup all system threads
					setInitialStartup(false);
				}
				log.info("TS-TSIntf link setup End.");
			}
			else {
				/* IT_TS_LINK failed to start up after calling link.startup(), due to IT-TS ping failure or TS-IT ping timeout */
				log.error("TS-TSIntf link setup Error. Ping failed or ping timed out.");
				try {
					Thread.sleep(PropertiesTSIntf.getCPerioConnect());
				}
				catch (InterruptedException ie) {
				}
			}
		}
		catch (Exception ex) {
			/* LinkException encountered in link.startup() */
			log.error("TS-TSIntf link setup Error.", ex);
			try {
				Thread.sleep(PropertiesTSIntf.getCPerioConnect());
			}
			catch (InterruptedException ie) {
			}
		}
		//}
	}

	/**
	 * get initialized value
	 *
	 * @return boolean
	 * */
	public static boolean isInitialStartup() {
		return _initialStartup;
	}

	/**
	 * set initialized value
	 *
	 * @param _init boolean
	 * */
	protected static void setInitialStartup(boolean init) {
		_initialStartup = init;
	}

	public static void main(String[] args) {
		if (args == null || args.length != 1) {
			log.fatal("Invalid invocation arguments. Application will now exit.");
			System.exit(0);
		}

		try {
			PropertiesTSIntf.loadPropertiesByPath(args[0]); // load main properties file

			/* Setup DB Connection pools */
			DB_Connection.initPool(DB_Connection.CONN.OPE, 
					PropertiesTSIntf.getDBOpeURL(),
					PropertiesTSIntf.getDBOpeUserName(),
					PropertiesTSIntf.getDBOpePassword(),
					PropertiesTSIntf.getDBOpeMaxPoolSize());            

			DB_Connection.initPool(DB_Connection.CONN.HIST, 
					PropertiesTSIntf.getDBHistURL(),
					PropertiesTSIntf.getDBHistUserName(),
					PropertiesTSIntf.getDBHistPassword(),
					PropertiesTSIntf.getDBHistMaxPoolSize());            

			/* setup TSIntf connections with OIE & TS */
			setupTSIntfConns();
		}
		catch (Exception ex) {
			/* perform application resource cleanup*/
			releaseResource();

			log.fatal("Fatal Error. Application will now exit.", ex);
			System.exit(0);
		}
	}

	/**
	 * release resource
	 * */
	private static void releaseResource() {
		try {
			BeanFactory.destroyNamingServiceITPT();
			BeanFactory.destroyNamingServiceTS();
		}
		catch (Exception ex) {
			log.error("Release resource Error.", ex);
		}
	}
}