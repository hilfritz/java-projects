package itransport.tem.temintf;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.PortableServer.POA;

import itransport.tem.utils.TEMPpty;

public class CorbaServerDEM implements Runnable {

	private static final Log LOG = LogFactory.getLog(CorbaServerDEM.class);
	Thread thisThread;

	public CorbaServerDEM() {
		thisThread = null;
	}

	public void start() {
		thisThread = new Thread(this, "CorbaServerDEM");
		thisThread.start();
	}

	public void run() {
		initCorbaServer();
	}

	public void stop() {
		thisThread = null;
	}

	public static void initCorbaServer() {
		try {
			NamingContextExt context = TEMIntf.intfContext;
			ORB orb = TEMIntf.intfORB;
			POA rootPoa = TEMIntf.intfRootPOA;
			String strName = TEMPpty.diNameLvl1;
			org.omg.CosNaming.NameComponent name[] = context.to_name(strName);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context was bound earlier. No need to bind.");
			}
			strName = TEMPpty.diNameLvl1 + TEMPpty.diNameLvl2;
			name = context.to_name(strName);
			try {
				context.bind_new_context(name);
			} catch (AlreadyBound e) {
				LOG.debug("Context was bound earlier. No need to bind.");
			}
			strName = TEMPpty.diNameLvl1 + TEMPpty.diNameLvl2 + TEMPpty.diNameLvl3;
			LOG.debug("Binding context with name = " + strName);
			name = TEMIntf.intfContext.to_name(strName);
			TEMIntf.intfContext.rebind(name, TEMIntf.intfDemTem);
			LOG.debug("Activate POA ...");
			rootPoa.the_POAManager().activate();
			LOG.debug("TEM CORBA Server is ready to receive data from DEM...");
			orb.run();
		} catch (Exception exc) {
			LOG.debug("Unable to set TEM CORBA Server " + exc.getMessage(), exc);
		}
	}

}
