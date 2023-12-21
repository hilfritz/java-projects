package itransport.oim.intf.ers;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import org.apache.log4j.Logger;

public class ERSSocketServer implements Runnable {
	private static Logger log = Logger.getLogger( ERSSocketServer.class);

	static ServerSocket server;
	protected final static int port = Configs.getServerPort();
	static Socket connection;
	private SocketIO socketio;
	private final static ERSSocketServer ersServer = new ERSSocketServer();
	public static boolean _isReady = false;


	public static ERSSocketServer getInstance(){
		return ersServer;
	}


	public void run(){
		try{
			if(server!=null){
				server.close();
				server = null;
				socketio = null;
				connection = null;
			}


			server = new ServerSocket(port);
			log.info("Socket Server Initialized");
			while (true) {
				connection = server.accept();
				log.info("Listening client on port "+port+"...");
				socketio = new SocketIO(connection);
				GlobalVars.socketio  = socketio;
				String msg;
				while((msg = GlobalVars.socketio.readln())!=null) {
					processERSMsg(msg);
				}
			}
		}
		catch (IOException e) {
		}
		try{
			closeConnection();
		}catch (IOException e) {
		}
	}

	private void processERSMsg(String msg){
		if (!CorbaClientOI.isReady()) {
			log.info("Corba Client Socket is not ready...");
			return;
		}

		log.info("msg rev <---  " + msg);

		GlobalVars._incomingData = true; // status flag

		// message here
		String retMsg = Processer.processERSMsg(msg);

		// update msg arrival time from ERS
		GlobalVars._lastMsgArriveTime = System.currentTimeMillis();

		if (retMsg.equalsIgnoreCase("error") ||
				retMsg.equalsIgnoreCase("alarmack") ||
				retMsg.equalsIgnoreCase("hearbeat") ||
				retMsg.equalsIgnoreCase("statusack")) { // do not need to reply
			//do nothing
			System.err.println("retMsg: "+retMsg);
		}
		else {
			log.info("msg reply ---> " + retMsg);
			try {
				socketio.writeln(retMsg);
			}
			catch (IOException e) {
				log.info("ERSSocketServer::processERSMsg() fail...",e);
			}
		}

	}

	public void closeConnection() throws IOException {
		log.info("ERSSocketServer::closeConnection() start...");
		// try {
		socketio.close();
		GlobalVars.socketio.close();
		GlobalVars.socketio = null;
		connection.close();
		server.close();
		_isReady = false;
		log.info("ERSSocketServer::closeConnection() done...");
		// }catch (IOException e) {
		//   LogWrapper.info("ERSSocketServer::closeConnection()fail...",e);
		//   throw e;
		// }
	}
}