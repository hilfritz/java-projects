package itransport.oim.intf.tcs.socket;

import itransport.oim.intf.tcs.schedule.TcsSocketTimeout;
import itransport.oim.intf.tcs.util.Configs;
import itransport.oim.intf.tcs.xml.XmlMessageHandler;

import java.io.DataInputStream;
import java.net.Socket;

import org.apache.log4j.Logger;

public class SocketClientTCS implements Runnable {
	private static Logger log = Logger.getLogger(SocketClientTCS.class);

	private static final byte START_MESSAGE = 0x01;
	private static final byte END_MESSAGE = 0x00;

	private static String ipAddress = null;
	private static int portNo = 0;
	private static Socket socket = null;

	public static void init() {
		ipAddress = Configs.getTCSAddress();
		portNo = Configs.getTCSPort();
	}

	public static void startClient() {
		try {

			synchronized (SocketClientTCS.class) {
				endClient();
				connect();
			}

			Thread thread = new Thread(new SocketClientTCS());
			thread.setDaemon(true);
			thread.start();

		} catch (Exception ex) {
			log.error("Error in SocketClientTCS.start", ex);
			endClient();
		}
	}

	public static void endClient() {
		synchronized (SocketClientTCS.class) {
			TcsSocketTimeout.reset();
			disconnect();
		}
	}

	public static boolean isSocketConnected() {
		synchronized (SocketClientTCS.class) {
			return socket != null;
		}
	}

	private static void connect() throws Exception {
		log.info("Connect TCS socket Start");
		socket = new Socket(ipAddress, portNo);
		log.info("Connect TCS socket End");
	}

	private static void disconnect() {
		if (socket != null) {
			try {
				log.info("Disconnect TCS socket Start");
				socket.close();
				log.info("Disconnect TCS socket End");
			} catch (Exception ex) {
				log.error("Error in SocketClientTCS.disconnect", ex);
			} finally {
				socket = null;
			}
		}
	}

	public void run() {
		try {
			DataInputStream in = new DataInputStream(socket.getInputStream());

			while (true) {
				log.info("Start listening for Start Message...");
				if (!isStartMessageDetected(in)) {
					log.error("Message should start with 0x01");
					throw new Exception("Message should start with 0x01");
				} else {
					log.info("New message received from TCS");
					TcsSocketTimeout.onSocketReceived();
				}

				int messageSize = getMessageSize(in);
				log.debug("messageSize=" + messageSize);

				String message = getMessageBody(in, messageSize);
				if (log.isDebugEnabled()) {
					log.debug("message=" + message);
				}

				if (!isEndMessageDetected(in)) {
					log.error("Message should end with 0x00");
					throw new Exception("Message should end with 0x00");
				}
				log.info("End listening for message (End message detected)");
				
				log.info("Start Processing received message");
				if (!processMessage(message)) {
					log.error("Failed to extract XML from message=" + message);
					throw new Exception("Failed to extract XML from message");
				}
				log.info("End Processing received message");
				
			}
		} catch (Exception ex) {
			log.error("Error in SocketClientTCS.run", ex);
		} finally {
			endClient();
		}
	}

	private static boolean isStartMessageDetected(DataInputStream in)
			throws Exception {
		log.debug("Reading for Start byte...");
		byte incomingData = in.readByte();
		log.debug("Read ["+incomingData+"]... Comparing with Start message ["+START_MESSAGE+"]");
		return incomingData == START_MESSAGE;
	}

	private static int getMessageSize(DataInputStream in) throws Exception {
		log.debug("Reading Message Size...");
		Integer messageSize = Integer.reverseBytes(in.readInt());
		log.debug("Received message size = [" + messageSize + "]");
		return messageSize;
	}

	private static String getMessageBody(DataInputStream in, int size)
			throws Exception {
		log.debug("Reading message content");
		byte[] buffer = new byte[size];
		in.readFully(buffer, 0, size);
		String messageBody = new String(buffer);
		log.debug("Received full message content = " + messageBody);

		return messageBody;
	}

	private static boolean isEndMessageDetected(DataInputStream in)
			throws Exception {
		log.debug("Reading for End byte...");
		byte incomingData = in.readByte();
		log.debug("Read ["+incomingData+"]... Comparing with End message ["+END_MESSAGE+"]");
		return incomingData == END_MESSAGE;
	}

	private static boolean processMessage(String message) {
		log.debug("Start Handling XML message...");
		boolean result = XmlMessageHandler.handleXmlMessage(message);
		log.debug("End Handling XML message... result=" + result);
		return result;
	}
}
