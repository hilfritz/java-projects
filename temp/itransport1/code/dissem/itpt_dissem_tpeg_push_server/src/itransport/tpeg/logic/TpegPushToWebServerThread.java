package itransport.tpeg.logic;

import itransport.tpeg.utils.TpegPushConfigs;

import java.io.BufferedOutputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.HashMap;

import org.apache.log4j.Logger;

public class TpegPushToWebServerThread implements Runnable{
	
	/**
	 * This thread will handle the pushing of TPEG type to the web server
	 * 
	 * @author Wang Da
	 */
	private static final Logger			log			=	Logger.getLogger(TpegPushToWebServerThread.class);
	private HashMap<String, Object>		pushHashMap = 	null;
	private static String				ipAddress	= 	null;
	private static int					port		= 	-1;
	
	public TpegPushToWebServerThread(HashMap<String, Object>pushHashMap){
		this.pushHashMap = pushHashMap;
		ipAddress = TpegPushConfigs.getWebServerIpAddress();
		port = Integer.parseInt(TpegPushConfigs.getWebServerPort());
	}
	
	/**
	 * Start to push the TPEG type to web server
	 */
	
	public void push(){
		new Thread(this).start();
	}
	
	@Override
	public void run() {
		log.debug("Socket Pushing Thread Start");
		Socket socket = null;
		ObjectOutputStream out = null;
		
		try {
			socket = new Socket(ipAddress, port);
			out = new ObjectOutputStream(new BufferedOutputStream(socket.getOutputStream()));
			out.writeObject(pushHashMap);
			out.flush();
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally
		{
			if (out != null)
			{
				try {
					out.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			if (socket != null)
			{
				try {
					socket.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		log.debug("Socket Pushing Thread End");
	}
}
