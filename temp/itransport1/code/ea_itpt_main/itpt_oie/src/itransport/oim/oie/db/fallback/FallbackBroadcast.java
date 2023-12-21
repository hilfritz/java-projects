package itransport.oim.oie.db.fallback;

//import java.io.IOException;
//import java.net.DatagramPacket;
//import java.net.DatagramSocket;
//import java.net.InetAddress;
//import java.net.UnknownHostException;
//import java.util.ArrayList;
//import itransport.oim.oie.Configs;
//import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class only be used in fallback mode to broadcast IP address
 * and port number of OI Engine, which is the same as name server, so all IW can
 * know where to find name service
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
public class FallbackBroadcast {
//	private static Logger log = Logger.getLogger(FallbackBroadcast.class);
//	private static int _sleepTime;
//
//	private static InetAddress _name_server_address; // name server address,
//														// need to tell IWs
//	private static int _name_server_port; // name server port, need to tell IWs
//
//	private static DatagramSocket _dsocket = null;
//	private static DatagramPacket[] _dps = null;
//	private static byte[] _buffer = null;
//
//	private static void copyToBuffer(byte[] dest, int offset, long value) {
//		dest[offset] = (byte) ((value & 0xFF00) >> 8);
//		dest[offset + 1] = (byte) (value & 0x00FF);
//	}
//
//	public static void start() {
//		log.debug("Start Fallback Broadbast in Fallback Mode");
//		_sleepTime = Configs.getFallbackBroadcastSleepTime();
//
//		// UDP address for broadcasting
//		String udp_address = Configs.getFallbackBroadcastUDPAddress();
//		// UDP port for broadcasting
//		short udp_port = Configs.getFallbackBroadcastUDPPort();
//
//		try {
//			String temp = Configs.getNameServerAddress();
//
//			// if localhost as IP address, getByName() may return 127.0.0.1,
//			// which is not what we need
//			// so we use getLocalHost() in this situation
//			if ("localhost".equals(temp) || "127.0.0.1".equals(temp)) {
//				_name_server_address = InetAddress.getLocalHost();
//			} else {
//				_name_server_address = InetAddress.getByName(temp);
//
//			}
//			_name_server_port = Configs.getNameServerPort();
//			_dsocket = new DatagramSocket();
//
//			byte[] address_data = _name_server_address.getAddress();
//			// the buffer is the data we will send, it contains name server port
//			// and name server address
//			_buffer = new byte[address_data.length + 2];
//
//			copyToBuffer(_buffer, 0, _name_server_port); // copy name server
//															// port to the first
//															// 2 bytes
//			System.arraycopy(address_data, 0, _buffer, 2, address_data.length); // and
//																				// address
//																				// to
//																				// remaining
//																				// bytes
//			String mode = Configs.getFallbackUDPCastingMode();
//			if ("multicast".equalsIgnoreCase(mode) ) {
//				String udp_msk = udp_address.substring(0, udp_address.lastIndexOf(".") + 1);
//				ArrayList<DatagramPacket> dps = new ArrayList<DatagramPacket>();
//				for (int i=1; i<255; i++) {
//					log.info("multicastiong to "+udp_msk+i);
//					dps.add(new DatagramPacket(_buffer, 0, _buffer.length,
//							InetAddress.getByName(udp_msk+i), udp_port));
//				}
//				_dps = dps.toArray(new DatagramPacket[0]);
//				
//			} else {
//				log.info("broadcasting to "+udp_address);
//				_dps = new DatagramPacket[]{new DatagramPacket(_buffer, 0, _buffer.length,
//						InetAddress.getByName(udp_address), udp_port)};
//			}
//		} catch (UnknownHostException e) {
//			log.error("Fatal error, Get Localhost Address Failed. ",e);
//			System.exit(0);
//		} catch (IOException e) {
//			log.error("Fatal error, Fallback Broadcast Socket Init Failed. ",e);
//			System.exit(0);
//		}
//
//		Thread d = new Thread(new Runnable() {
//			public void run() {
//				while (true) {
//					// broadcast only when EMAS Interface OR GLIDE Interface
//					// ready
//					// if(CorbaClientEMAS.isReady()
//					// ||CorbaClientGLIDE.isReady()){
//					log.debug("Broadcasting to "+_dps.length+" ips....");
//					for (int i=0; i<_dps.length; i++) {
//						
//						for (int j=0; j<100; j++) {
//							try {
//								_dsocket.send(_dps[i]); // broadcast ip address and port of
//													// name service to all IWs
//							} catch (IOException e) {
//								ErrorHandling.MiscError(e);
//							}
//						}
//					}
//					// }//if
//					try {
//						Thread.sleep(_sleepTime * 1000);
//					} catch (InterruptedException ex) {
//					}
//				}
//			} // while(true)
//		}, "FallbackBroadcast");
//		d.setDaemon(true);
//		d.start();
//	}

//	public static void main(String[] args) {
//		if (!Configs.loadProperties(args[0])) { // properties must be loaded
//												// before doing anything
//			System.out.println("Load properties file " + args[0] + " failed");
//			System.exit(0);
//		}
//		FallbackBroadcast.start();
//	}

}
