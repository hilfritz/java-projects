package itransport.twitter.server;

import itransport.twitter.client.ConnectingClient;
import itransport.twitter.dataobject.Incident;
import itransport.twitter.utils.TwitterConfigs;
import itransport.twitter.utils.TwitterConstants;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;
import java.util.HashMap;

import org.apache.log4j.Logger;

public class ListeningServer implements Runnable {
	private static final Logger	log	= Logger.getLogger(ListeningServer.class);

	private static int			listeningPort;
	private static String		incomingIpAddr;

	/**
	 * Initialise the Server to listening to incoming connection from
	 * Duplication Service
	 * 
	 * @throws Exception
	 */
	public static void init() throws Exception {
		log.info("Initialise the ListeningServer Start");

		listeningPort = TwitterConfigs.getListeningPort();
		incomingIpAddr = TwitterConfigs.getListeningIncomingIp();

		startListening();

		log.info("Initialise the ListeningServer End");
	}

	/**
	 * This method will start the listening server for incoming connection from
	 * Duplication Service
	 */
	public static void startListening() {
		log.info("Start listening for incoming connection from ip=" + incomingIpAddr + ", listening port="
					+ listeningPort);
		new Thread(new ListeningServer()).start();
	}

	@Override
	public void run() {
		ServerSocket serverSocket = null;

		try {
			// Create Server Socket, reserving the port number
			serverSocket = generateServerSocket();
			serverSocket.setReuseAddress(true);

			while (!Thread.interrupted()) {
				Socket socket = null;
				ObjectInputStream in = null;

				try {
					// Listen to incoming connection
					socket = listening(serverSocket);
					in = new ObjectInputStream(new BufferedInputStream(socket.getInputStream()));

					// Handle the incoming connection
					handleIncomingConnection(socket, in);
				} catch (Exception ex) {
					log.error("Error in handling incoming connection", ex);
				} finally {
					disconnectSocket(socket, in);
				}
			}
		} catch (Exception ex) {
			log.error("Failed to listen to port: " + listeningPort, ex);
		} finally {
			stopServerSocket(serverSocket);
			serverSocket = null;
		}
	}

	/**
	 * Generate a listening ServerSocket
	 * 
	 * @return
	 * @throws IOException
	 */
	private ServerSocket generateServerSocket() throws IOException {
		return new ServerSocket(listeningPort);
	}

	/**
	 * Open socket to listen for incoming connection
	 * 
	 * @param serverSocket
	 * @return
	 * @throws Exception
	 */
	private Socket listening(ServerSocket serverSocket) throws Exception {
		Socket socket = serverSocket.accept();
		log.debug("Recieving incoming connection from: " + socket.getInetAddress().getHostAddress());
		return socket;
	}

	/**
	 * Cleanup resource for socket connection
	 * 
	 * @param socket
	 * @param in
	 * @param out
	 */
	private void disconnectSocket(Socket socket, ObjectInputStream in) {
		if (in != null) {
			try {
				in.close();
			} catch (Exception e) {
			}
		}

		if (socket != null) {
			try {
				socket.close();
			} catch (Exception e) {
			}
		}
	}

	/**
	 * Cleanup resource for server socket
	 * 
	 * @param socket
	 */
	private void stopServerSocket(ServerSocket serverSocket) {
		if (serverSocket != null) {
			try {
				serverSocket.close();
			} catch (IOException e) {
			}
		}

	}

	/**
	 * Process incoming connection
	 * 
	 * @param socket
	 * @param in
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private void handleIncomingConnection(Socket socket, ObjectInputStream in) throws Exception {

		// Check whether incoming ip address is authorised
		if (!socket.getInetAddress().getHostAddress().equals(incomingIpAddr)) {
			log.warn("Unauthorised access from ip=" + socket.getInetAddress().getHostAddress());
			return;
		} else {

			// Read the Incident HashMap from socket
			HashMap<String, Object> incidentHashMap = (HashMap<String, Object>) in.readObject();

			// Populate the incident object
			Incident incident = new Incident();
			incident.setIrId((Integer) incidentHashMap.get(TwitterConstants.IR_ID_KEY));
			incident.setType((Integer) incidentHashMap.get(TwitterConstants.IR_TYPE_KEY));
			incident.setSubType((Integer) incidentHashMap.get(TwitterConstants.IR_SUB_TYPE_KEY));
			incident.setStartDate((Date) incidentHashMap.get(TwitterConstants.START_DATE_KEY));
			incident.setEndDate((Date) incidentHashMap.get(TwitterConstants.END_DATE_KEY));
			incident.setNewMsg((String) incidentHashMap.get(TwitterConstants.NEW_MSG_KEY));
			incident.setOldMsg((String) incidentHashMap.get(TwitterConstants.OLD_MSG_KEY));
			log.info("Incident recieved from Duplication Service: " + incident);

			// Process the Incident to Tweets
			ConnectingClient.handleIncident(incident);
		}
	}
}
