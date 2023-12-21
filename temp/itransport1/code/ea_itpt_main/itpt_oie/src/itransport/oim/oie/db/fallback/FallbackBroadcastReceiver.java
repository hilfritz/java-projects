package itransport.oim.oie.db.fallback;

//import java.io.IOException;
//import java.io.InterruptedIOException;
//import java.net.DatagramPacket;
//import java.net.DatagramSocket;
//import java.net.SocketException;
//import java.net.SocketTimeoutException;
//
//import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class used in when OI Engine started (in both Platform and
 * Fallback mode). If OI Engine can get UDP broadcast and the sender is not
 * itself, then it knows that there must be an OI Engine running in Fallback
 * mode. If this OI Engine is also in Fallback mode then it should do Fallback
 * to Fallback switch, otherwise it should do Fallback to Platform switch.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */
@Deprecated
public class FallbackBroadcastReceiver {
//	private static Logger log = Logger
//			.getLogger(FallbackBroadcastReceiver.class);
//	private static DatagramSocket _dsocket = null;
//	private static DatagramPacket _dp = null;
//	private static byte[] _buffer = new byte[10];
//	private static boolean _msg_got = false;
//
//	public static void start() {
//		log.debug("FallbackBroadcastReceiver starts");
//		int waitTime = Configs.getFallbackBroadcastSleepTime();
//
//		Thread d = new Thread(new Runnable() {
//			public void run() {
//				synchronized (_buffer) {
//					waitForMsg();
//				}
//			}
//		}, "FallbackBroadcastReceiver");
//		d.start();
//		try {
//			Thread.sleep(2000 * waitTime);
//		} catch (InterruptedException ex) {
//		}
//	}
//
//	public static void waitForMsg() {
//		// this function will block untill a UDP msg got (return true) or time
//		// out (return false)
//		short udp_port = Configs.getFallbackBroadcastUDPPort(); // the port we
//																// should listen
//																// on
//		int waitTime = Configs.getFallbackBroadcastSleepTime();
//
//		try {
//			_dp = new DatagramPacket(_buffer, _buffer.length);
//			_dsocket = new DatagramSocket(udp_port);
//			_dsocket.setSoTimeout(waitTime * 1500);
//			_dsocket.receive(_dp);
//			_msg_got = true;
//		} catch (SocketTimeoutException cte) {
//			log.info("No OIE is broadcasting ....");
//			_msg_got = false;
//		} catch (SocketException e) {
//			log.error(e);
//			_msg_got = false;
//		} catch (InterruptedIOException e) {
//			log.error(e);
//			_msg_got = false;
//		} catch (IOException e) {
//			log.error(e);
//			_msg_got = false;
//		}
//	}
//
//	public static boolean isUDPBroadcasting() {
//		// this function will be blocked only when waitForMsg() is not still
//		// waiting
//		// otherwise, it will return if a msg got
//		synchronized (_buffer) {
//			/*
//			 * if (!_started) {
//			 * System.err.println("Fatal error, The Receiver must be started first"
//			 * ); System.exit(0); }
//			 */
//			log.debug("isUDPBroadcasting, msg = " + _buffer.toString());
//			return _msg_got;
//		}
//	}

//	public static void main(String[] args) {
//		if (!Configs.loadProperties(args[0])) { // properties must be loaded
//												// before doing anything
//			System.out.println("Load properties file " + args[0] + " failed");
//			System.exit(0);
//		}
//		FallbackBroadcastReceiver.start();
//		if (FallbackBroadcastReceiver.isUDPBroadcasting()) {
//			System.out.println("msg got" + _buffer.toString());
//		} else {
//			System.out.println("msg not got");
//		}
//	}
}
