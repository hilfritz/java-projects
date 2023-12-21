/**
 * This class handles the incoming socket connection
 * @author Wang Da
 * 
 */
package itransport.tmc.logic;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.zip.GZIPInputStream;
import org.apache.log4j.Logger;
import itransport.tmc.dataobject.TmcUserDO;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

public class SocketListeningServer implements Runnable{
	
	private static final Logger 		log = Logger.getLogger(SocketListeningServer.class);
	private static int					listeningPort;
	private static String				listeningIpAddress;
	private static String 				tmcType;
	private static List<TmcUserDO>		userList;
	private static String				filename;
	
	/**
	 * Initialize the server to listen to incoming connection from TMC server
	 * @throws Exception
	 */
	public static void init() throws Exception{
		log.info("Initialize the SocketListeningServer start");
		
		listeningPort = Integer.parseInt(TmcPushConfigs.getWebServerPort());
		listeningIpAddress = TmcPushConfigs.getWebServerIpAddress();
	}
	
	/**
	 * This method will start the listening server for incoming connection from TMC server
	 */
	public static void startListening(){
		log.info("Start listening for incoming connection from ip address = " + listeningIpAddress + ", listening port number = " + listeningPort);
		Thread thread = new Thread (new SocketListeningServer());
		thread.setDaemon(true);
		thread.start();
	}
	
	@Override
	public void run() {
		ServerSocket serverSocket = null;
		
		try {
			serverSocket = generateServerSocket();
			
			while (!Thread.interrupted()) {
				Socket socket = null;
				ObjectInputStream in = null;
				
				try {
					socket = listening(serverSocket);
					in = new ObjectInputStream(new BufferedInputStream(socket.getInputStream()));
					
					handleIncomingConnection(socket,in);
				} catch (Exception e) {
					log.error("Error in handling incoming connection",e);
				}
				finally
				{
					disconnectSocket(socket, in);
				}
			}
		} catch (Exception e) {
			log.error("Failed to listen to port: " + listeningPort, e);
		}
		finally
		{
			stopServerSocket(serverSocket);
			serverSocket = null;
		}
	}

	/**
	 * Process incoming socket message
	 * @param socket
	 * @param in
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private void handleIncomingConnection(Socket socket, ObjectInputStream in)
			throws Exception {
		if (!socket.getInetAddress().getHostAddress()
				.equals(listeningIpAddress)) {
			log.warn("Unauthorised access from ip="
					+ socket.getInetAddress().getHostAddress());
			return;
		} else {
			HashMap<String, Object> incomingHashMap = (HashMap<String, Object>) in
					.readObject();
			tmcType = (String) incomingHashMap.get("TMC_TYPE");
			userList = (List<TmcUserDO>) incomingHashMap.get("TMC_USER");
			filename = (String) incomingHashMap.get("FILENAME");

			InputStream inputStream;
			if (TmcConstants.TMC_TYPE_LOCATION_TABLE.equals(tmcType)) {
				inputStream = new ByteArrayInputStream(
						(byte[]) incomingHashMap.get("FILE"));
			} else {
				inputStream = new GZIPInputStream(new ByteArrayInputStream(
						(byte[]) incomingHashMap.get("FILE")));
			}

			ByteArrayOutputStream byteArrayOutputStream = TmcUtil
					.getNewByteArrayOutputStream();

			byte[] buffer = new byte[1024];
			while (true) {
				int count = inputStream.read(buffer);

				// If nothing to read
				if (count == -1) {
					break;
				} else {
					// Write to buffer
					byteArrayOutputStream.write(buffer, 0, count);
				}
			}
			saveFile(byteArrayOutputStream, filename);
			if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)
					&& (Boolean) incomingHashMap.get("EMPTY_TECH_ALARM") == true) {
			} else {
				for (int index = 0; index < userList.size(); index++) {
					new TmcPushThread(userList.get(index), tmcType).push();
				}
			}
		}
	}

	/**
	 * Save files to local folder
	 * @author Wang Da
	 * @param byteArrayOutputStream
	 * @param filename
	 * @throws Exception
	 */
	public static void saveFile(ByteArrayOutputStream byteArrayOutputStream, String filename) throws Exception {
		if (TmcConstants.TMC_TYPE_INCIDENT.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+TmcPushConfigs.getXmlIncidentFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TmcConstants.TMC_TYPE_PGS.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+ TmcPushConfigs.getXmlPgsFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+ TmcPushConfigs.getXmlTechnicalAlarmFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TmcConstants.TMC_TYPE_TRAFFIC_SPEED.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+ TmcPushConfigs.getXmlTrafficSpeedFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+ TmcPushConfigs.getXmlTravelTimeFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME_EA.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+ TmcPushConfigs.getXmlEATravelTimeFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		}else if (TmcConstants.TMC_TYPE_LOCATION_TABLE.equals(tmcType)) {
			File file = new File(TmcPushConfigs.getXmlLocation()+ TmcPushConfigs.getXmlLocation()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		}
	}

	/**
	 * Clean up resources for server socket
	 * @param serverSocket
	 */
	private void stopServerSocket(ServerSocket serverSocket) {
		if (serverSocket != null){
			try {
				serverSocket.close();
			} catch (IOException e) {
			}
		}
		
	}

	/**
	 * Open socket to listen for incoming connection
	 * @param serverSocket
	 * @return
	 * @throws Exception
	 */
	private Socket listening(ServerSocket serverSocket) throws Exception {
		Socket socket = serverSocket.accept();
		log.info("Recieving incoming connection from: " + socket.getInetAddress().getHostAddress());
		return socket;
	}

	/**
	 * Generate a listening server socket
	 * @return
	 * @throws IOException
	 */
	private ServerSocket generateServerSocket() throws IOException {
		return new ServerSocket(listeningPort);
	}
	
	/**
	 * Cleanup resource for socket connection
	 * @param socket
	 * @param in
	 */
	private void disconnectSocket (Socket socket, ObjectInputStream in){
		if (in != null){
			try {
				in.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		if (socket != null){
			try {
				socket.close();
			} catch (Exception e) {
				e.printStackTrace();	
			}
		}
	}
	
	
}
