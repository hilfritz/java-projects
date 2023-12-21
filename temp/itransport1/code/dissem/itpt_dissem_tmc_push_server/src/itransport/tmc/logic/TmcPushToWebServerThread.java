package itransport.tmc.logic;

import itransport.tmc.utils.TmcPushConfigs;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.HashMap;
import org.apache.log4j.Logger;

/**
 * This thread will handle the pushing of TMC Type to the web server
 * 
 * @author Wang Da
 * 
 */

public class TmcPushToWebServerThread implements Runnable{

	private static final Logger			log				= Logger.getLogger(TmcPushToWebServerThread.class);
	private HashMap<String,Object>		pushHashMap		= null;
	private static String				ipAddress		= null;
	private static int					port			= -1;
	
	
	public TmcPushToWebServerThread(HashMap<String, Object> pushHashMap) {
		this.pushHashMap = pushHashMap;
		ipAddress = TmcPushConfigs.getWebServerIpAddress();
		port = Integer.parseInt(TmcPushConfigs.getWebServerPort());
	}

	/**
	 * Start to push the TMC Type to web server
	 */
	
	public void push() {
		new Thread(this).start();
	}

	@Override
	public void run() {
		log.debug("Socket Pushing Thread Start");
		Socket socket = null;
		ObjectOutputStream out = null;
		
		try{
			socket = new Socket(ipAddress, port);
			out = new ObjectOutputStream(new BufferedOutputStream(socket.getOutputStream()));
			out.writeObject(pushHashMap);
			out.flush();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally
		{
			if(out != null){
				try{
					out.close();
				}
				catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			if (socket != null){
				try {
					socket.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		log.debug("Socket Pushing Thread End");
	}
}
