package itransport.oim.intf.ers;

import org.apache.log4j.Logger;
/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class ERSServer {
	private static Logger log = Logger.getLogger(ERSServer.class);

	private SocketWrapper _serverSocketWrapper = null;
	private final static ERSServer ersServer = new ERSServer();
	public static boolean _ready = false;

	public static ERSServer getInstance(){
		return ersServer;
	}

	private SocketWrapper getServerSocketWrapper() {
		if (_serverSocketWrapper == null)
			_serverSocketWrapper = new SocketWrapper();
		return _serverSocketWrapper;
	}

	public synchronized void startServerSocket(int port) {
		log.info("ERSServer::startServerSocket start ... port: "+port);
		_ready = getServerSocketWrapper().openServerSocket(port);
		log.info("ERSServer::startServerSocket done ... port: "+port);

	}

	public synchronized void stopServerSocket() {

		if (_serverSocketWrapper != null)
			log.info("ERSServer::stopServerSocket start... ");
		if (_serverSocketWrapper != null) {
			try {
				getServerSocketWrapper().closeServerSocket();
				log.info("ERSServer::stopServerSocket done! ");
			}
			catch (Exception e) {
				log.info("ERSServer::stopServerSocket fail... ",e);
			}
		}
		else {
			// server socket wrapper does not exist
			log.info("ERSServer::stopServerSocket. server is already closed ");
		}
	}


}