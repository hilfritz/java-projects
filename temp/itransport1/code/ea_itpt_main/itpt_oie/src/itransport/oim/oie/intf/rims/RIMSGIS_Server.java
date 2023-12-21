package itransport.oim.oie.intf.rims;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GuardedQueue;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: socket server for RISMGIS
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

public class RIMSGIS_Server {
	private static Logger log = Logger.getLogger(RIMSGIS_Server.class);
	private static GuardedQueue _q_2rims = new GuardedQueue(5000);// queue
																	// holding
																	// msg to
																	// RIMS
	private static GuardedQueue _q_2dem = new GuardedQueue(5000);// queue
																	// holding
																	// msg to
																	// DEM

	private static ServerSocket _ss = null;// server sokcet waiting RIMS
											// interface to connect in
	private static Socket _socket = null;// working socket passing msg to/from
											// RIMS interface

	private static BufferedWriter _writer = null;
	private static BufferedReader _reader = null;

	private static int INIT = 0;
	private static int WAITING = 2;
	private static int ACCEPTED = 3;
	private static int READY = 4;

	private static int _state = -1;
	private static boolean _continue = true;

	public static boolean needInit() {
		return _state == -1;
	}

	// initialize (server socket bind)
	public static boolean init() {
		int port = Configs.getRIMSGIS_ServerPort();
		try {
			_state = INIT;
			_ss = new ServerSocket(port);
			return true;
		} catch (IOException e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	// start threads to work, and allow ONE client connected in
	public static void start() {
		_continue = true;

		// thread to read socket, write the msg to queue
		Thread dRead = new Thread("RIMSGIS_Server.Read") {
			@Override
			public void run() {
				while (_continue) {
					try {
						_state = WAITING;
						log.debug("RIMSGIS_Server To Accept");
						_socket = _ss.accept();
						log.debug("RIMSGIS_Server Accepted");

						_state = ACCEPTED;
						_writer = new BufferedWriter(new OutputStreamWriter(_socket.getOutputStream()));
						_reader = new BufferedReader(new InputStreamReader(_socket.getInputStream()));
						_state = READY;

						SystemStatusHandling.RIMSGIS_InterfacceReady();
						log.debug("RIMSGIS_Server To Read Msg");
						readMsg();
						log.debug("RIMSGIS_Server Read Msg End");
					} catch (Exception e) {
						ErrorHandling.MiscError("RIMSGIS_Server To Close Socket For An Exception", e);
						clear();
						waitAWhile(5);
					} // try
				} // while
			} // run
		};
		dRead.setDaemon(true);
		dRead.start();

		// thread to read queue (msg from RIMS), then write to DEM
		Thread d2dem = new Thread("RIMSGIS_Server.2Dem") {
			@Override
			public void run() {
				while (_continue) {
					String msg = (String) _q_2dem.get();
					waitForDEMReady();
					try {
						passMsgToDEM(msg);
					} catch (Exception e) {
						ErrorHandling.MiscError("RIMSGIS_Server To Close Socket For An Exception", e);
						clear();
					}
				}
			} // run
		};
		d2dem.setDaemon(true);
		d2dem.start();

		// thread read queue (msg from DEM) and write to socket
		Thread d2rims = new Thread("RIMSGIS_Server.2RIMS") {
			@Override
			public void run() {
				while (_continue) {
					String msg = (String) _q_2rims.get();
					waitForSocketReady();
					try {
						log.debug("RIMSGIS_Server, To RIMS Msg=" + msg);
						_writer.write(msg);
						_writer.flush();
					} catch (Exception e) {
						ErrorHandling.MiscError("RIMSGIS_Server To Close Socket For An Exception", e);
						clear();
					}
				}
			} // run
		};
		d2rims.setDaemon(true);
		d2rims.start();
	}

	// do not return untill CorbaClientDEM ready
	private static void waitForDEMReady() {
		while (!CorbaClientDEM.isReady() && _continue) {
			waitAWhile(5);
		}
	}

	// do not return untill socket ready
	private static void waitForSocketReady() {
		while (_writer == null && _continue) {
			waitAWhile(5);
		}
	}

	private static void waitAWhile(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException ex) {
		}
	}

	// keep reading msg from socket, do not return until a null got or exception
	// caught
	private static void readMsg() {
		String msg = "";
		while (msg != null && _continue) {
			try {
				msg = _reader.readLine();
				if (msg != null) {
					log.debug("RIMSGIS_Server, From RIMS Msg=" + msg);

					// set timeout to half year
					long t = System.currentTimeMillis() + 180L * 24L * 60L * 60L * 1000L;
					SystemTimeoutHandling.msgReceived(System_ID.RIMS_GIS, t);

					_q_2dem.put(msg);
				} else {
					log.error("RIMSGIS_Server, Null Msg Got From RIMS, To Close Socket");
					clear();
				}
			} catch (Exception e) {
				ErrorHandling.MiscError("RIMSGIS_Server To Close Socket For An Exception", e);
				clear();
				msg = null;
			}
		} // while(msg!=null)
	}

	// called by CorbaServerDEM to pass request to RIMS
	public static boolean ToRIMS_UploadReq(itransport.structPoint[] points, java.lang.String[] layer_name,
			java.lang.String upload_date) {
		log.debug("RIMSGIS_Server.ToRIMS_UploadReq() Start");
		String msg = RIMSGIS_MsgComposer.composeReq(points, layer_name, upload_date);
		_q_2rims.put(msg);
		log.debug("RIMSGIS_Server.ToRIMS_UploadReq() End");
		return true;
	}

	// called by CorbaServerDEM to pass ack to RIMS
	public static boolean ToRIMS_UploadAck(int msg_type, int mode, int status) {
		log.debug("RIMSGIS_Server.ToRIMS_UploadAck() Start");
		String msg = RIMSGIS_MsgComposer.composeAck(msg_type, mode, status);
		_q_2rims.put(msg);
		log.debug("RIMSGIS_Server.ToRIMS_UploadAck() End");
		return true;
	}

	// pass data got from socket to DEM
	private static void passMsgToDEM(String msg) throws WrongMsgFormatException {
		try {
			if (msg.startsWith("IO1")) {
				passMsgToDEM_IO1(msg.substring(4));
			} else if (msg.startsWith("IO2")) {
				passMsgToDEM_IO2(msg.substring(4));
			} else {
				throw new WrongMsgFormatException("Wrong Msg Type, Msg=" + msg);
			}
		} catch (Exception e) {
			throw new WrongMsgFormatException(e.getMessage());
		}
	}

	private static void passMsgToDEM_IO1(String msg) throws WrongMsgFormatException {
		itransport.structPoint[] points = null;
		String[] layers = null;
		int numLayer;

		try {
			Map<String, String> map = RIMSGIS_MsgParser.parsePairs(msg);

			String date = map.get("TRANSMIT_DATE");
			if (date == null) {
				throw new WrongMsgFormatException("Transmit Date Missed, Msg=" + msg);
			}

			String strNumLayer = map.get("NUM_LYR");
			if (strNumLayer != null) {
				numLayer = Integer.parseInt(strNumLayer);
				String area = map.get("AREA");
				String layer_name = map.get("LYR_NAME");

				if (area == null && layer_name == null) { // whole set date
					points = new itransport.structPoint[0];
					layers = getEmptyStrings(numLayer);
				} else if (area == null && layer_name != null) { // layer name
																	// only
					points = new itransport.structPoint[0];
					layers = RIMSGIS_MsgParser.parseLayerNames(layer_name);
				} else if (area != null && layer_name == null) { // area only
					points = RIMSGIS_MsgParser.parsePoints(area);
					layers = getEmptyStrings(numLayer);
				} else { // both layer name and area
					points = RIMSGIS_MsgParser.parsePoints(area);
					layers = RIMSGIS_MsgParser.parseLayerNames(layer_name);
				}
			} else { // pre-configure schedule
				points = new itransport.structPoint[0];
				layers = new String[0];
			}
			ToDEM_MapReady(points, layers, date);
		} catch (NumberFormatException e) {
			throw new WrongMsgFormatException("Wrong Num Layer, Msg=" + msg);
		} catch (WrongMsgFormatException e) {
			throw e;
		}
	}

	private static String[] getEmptyStrings(int num) {
		String[] values = new String[num];
		for (int i = 0; i < values.length; i++) {
			values[i] = "";
		}
		return values;
	}

	private static void passMsgToDEM_IO2(String msg) throws WrongMsgFormatException {
		Map<String, String> map = RIMSGIS_MsgParser.parsePairs(msg);
		String strMsgType = map.get("MSG_TYPE");
		if (strMsgType != null) {
			try {
				byte msgType = Byte.parseByte(strMsgType);
				ToDEM_ReqAck(msgType);
			} catch (NumberFormatException e) {
				throw new WrongMsgFormatException("Wrong Msg Type, Msg=" + msg);
			}
		} else {
			throw new WrongMsgFormatException("Msg Type Missed, Msg=" + msg);
		}
	}

	private static void ToDEM_MapReady(itransport.structPoint[] points, java.lang.String[] layer_name,
			java.lang.String transmit_date) {
		log.debug("RIMSGIS_Server.ToDEM_MapReady() Start");
		CorbaClientDEM.OD_RIMS_Map_Ready(points, layer_name, transmit_date);
		log.debug("RIMSGIS_Server.ToDEM_MapReady() End");
	}

	private static void ToDEM_ReqAck(byte msg_type) {
		log.debug("RIMSGIS_Server.ToDEM_ReqAck() Start");
		CorbaClientDEM.OD_RIMS_Map_Upload_Adhoc_Req_Ack(msg_type);
		log.debug("RIMSGIS_Server.ToDEM_ReqAck() End");
	}

	// clear socket and its reader, writer
	private static synchronized void clear() {
		SystemStatusHandling.RIMSGISLinkDOwn();
		if (_socket != null) {
			try {
				_socket.shutdownInput();
			} catch (IOException e) {
			}
		}

		if (_socket != null) {
			try {
				_socket.shutdownOutput();
			} catch (IOException e) {
			}
		}

		if (_socket != null) {
			try {
				_socket.close();
				_socket = null;
			} catch (Exception e) {
			}
		}

		if (_reader != null) {
			try {
				_reader.close();
				_reader = null;
			} catch (Exception e) {
			}
		}

		if (_writer != null) {
			try {
				_writer.close();
				_writer = null;
			} catch (Exception e) {
			}
		}
	}

	public static void exit() {
		Thread stop = new Thread(new Runnable() {
			@Override
			public void run() {
				_continue = false;
				clear();
				try {
					_ss.close();
				} catch (Exception ex) {
				}
			}
		});
		stop.setDaemon(true);
		stop.run();
	}

//	public static void main(String[] args) {
//		try {
//			// test parser
//			String s1 = "IO1|TRANSMIT_DATE=19/01/2003\n";
//			passMsgToDEM(s1);
//			String s2 = "IO1|NUM_LYR=36|TRANSMIT_DATE=19/01/2003\n";
//			passMsgToDEM(s2);
//			String s3 = "IO1|NUM_LYR=0003|LYR_NAME={cd,dl,nn}|TRANSMIT_DATE=19/01/2003\n";
//			passMsgToDEM(s3);
//			String s4 = "IO1|NUM_LYR=0064|AREA={(12.0000,12.0012),(13.0000,13.0013),(14.0000,14.0014)}|TRANSMIT_DATE=19/01/2003\n";
//			passMsgToDEM(s4);
//			String s5 = "IO1|NUM_LYR=0002|LYR_NAME={cd,dl}|AREA={(12.0000,12.0012),(13.0000,13.0013),(14.0000,14.0014)}|TRANSMIT_DATE=19/01/2003\n";
//			passMsgToDEM(s5);
//
//			// test composer
//			itransport.structPoint[] points = {
//					new itransport.structPoint(10.001, 10.002),
//					new itransport.structPoint(10.003, 10.004),
//					new itransport.structPoint(10.005, 10.006) };
//
//			String[] layer_name = { "cd", "dl" };
//			java.lang.String upload_date = "19/01/2003";
//
//			ToRIMS_UploadReq(points, layer_name, upload_date);
//
//			byte msg_type = 01;
//			ToDEM_ReqAck(msg_type);
//		} catch (Exception ex) {
//			log.error(ex);
//		}
//	}
}
