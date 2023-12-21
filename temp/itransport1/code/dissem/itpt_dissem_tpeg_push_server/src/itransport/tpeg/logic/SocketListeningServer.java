/**
 * This class handles the incoming socket connection
 * @author Wang Da
 */

package itransport.tpeg.logic;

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

import itransport.tpeg.dataobject.TpegUserDO;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;
import org.apache.log4j.Logger;


public class SocketListeningServer implements Runnable{

	private static final Logger			log	=	Logger.getLogger(SocketListeningServer.class);
	private static int 					listeningPort;
	private static String				listeningIpAddress;
	private static String				tpegType;
	private static List<TpegUserDO>		userList;
	private static String				filename;
	
	
	/**
	 * Initialize the server to listen to incoming connection from TPEG server
	 * @throws Exception
	 */	
	public static void init() throws Exception{
		log.info("Initialize the SocketListeningServer start");
		listeningIpAddress = TpegPushConfigs.getWebServerIpAddress();
		listeningPort = Integer.parseInt(TpegPushConfigs.getWebServerPort());
	}
	
	/**
	 * This method will start the listening server for incoming connection from TPEG server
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
			
			while (!Thread.interrupted()){
				Socket socket = null;
				ObjectInputStream in = null;
				
				try {
					socket = listening(serverSocket);
					in = new ObjectInputStream(new BufferedInputStream(socket.getInputStream()));
					
					handleIncomingConnection(socket,in);
				} 
				catch (Exception e) {
					log.error("Error in handling incoming connection");
				}
				finally
				{
					disconnectSocket(socket,in);
				}
			}
		} 
		catch (Exception e) {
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
	private void handleIncomingConnection(Socket socket, ObjectInputStream in) throws Exception{
		if (!socket.getInetAddress().getHostAddress().equals(listeningIpAddress)){
			log.warn("Unauthorised access from ip = " + socket.getInetAddress().getHostAddress());
			return;
		}else{
			HashMap<String, Object> incomingHashMap = (HashMap<String, Object>) in.readObject();
			tpegType 	= (String) incomingHashMap.get("TPEG_TYPE");
			userList	= (List<TpegUserDO>) incomingHashMap.get("TPEG_USER");
			InputStream inputStream = new GZIPInputStream(new ByteArrayInputStream((byte []) incomingHashMap.get("FILE")));
			ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();
			filename   = (String)incomingHashMap.get("FILENAME");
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
			for (int index = 0; index < userList.size(); index++){
				new TpegPushThread(userList.get(index), tpegType).push();
			}
		}
	}
	/**
	 * Clean up resources for server socket
	 * @param serverSocket
	 */
	private void stopServerSocket(ServerSocket serverSocket){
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
	private Socket listening(ServerSocket serverSocket) throws Exception{
		Socket socket = serverSocket.accept();
		log.info("Recieving incoming connection from: " + socket.getInetAddress().getHostAddress());
		return socket;
	}
	
	/**
	 * Generate a listening server socket
	 * @return
	 * @throws IOException
	 */
	private ServerSocket generateServerSocket() throws IOException{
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
	
	/**
	 * Save files to local folder
	 * @author Wang Da
	 * @param byteArrayOutputStream
	 * @param filename
	 * @throws Exception
	 */
	public static void saveFile(ByteArrayOutputStream byteArrayOutputStream, String filename) throws Exception {
		if (TpegConstants.TPEG_TYPE_INCIDENT.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlIncidentFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TpegConstants.TPEG_TYPE_PLANNED_ROADWORK.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlPlannedRoadworkFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TpegConstants.TPEG_TYPE_ROADWORK.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlRoadworkFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TpegConstants.TPEG_TYPE_TECH_ALARM.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlTechnicalAlarmFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TpegConstants.TPEG_TYPE_TRAFFIC_SPEED.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlTrafficSpeedFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlTravelTimeFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA.equals(tpegType)) {
			File file = new File(TpegPushConfigs.getXmlLocation()+ TpegPushConfigs.getXmlEATravelTimeFolder()+'/'+ filename);
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
			byteArrayOutputStream.writeTo(out);	
			out.flush();
			out.close();
		}
	}
}