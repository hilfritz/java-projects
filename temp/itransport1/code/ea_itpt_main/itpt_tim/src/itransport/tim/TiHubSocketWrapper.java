package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is a wrapper of socket.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.tim.utils.TiHubConstant;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import org.apache.log4j.Logger;

public class TiHubSocketWrapper {
	private static final Logger log = Logger.getLogger(TiHubSocketWrapper.class);
	
	private static boolean _isReady = false;
	private static boolean _afterPing = false;
	private static Socket _clientSocket = null;
	private static BufferedReader _in = null;
	private static PrintWriter _out = null;
	private static TiHubSocketWriter _writeThread = null;

	/** default constructor */
	public TiHubSocketWrapper() {
	}

	/** create socket */
	public static void createSocket() {
		_isReady = false;
		_afterPing = false;
		long sleepTime = 0;

		while (!_isReady) {
			try {
				_clientSocket = new Socket(TiHubConstant.getSocketServerName(), TiHubConstant.getSocketSreverPort());
				// set socket never time out
				_clientSocket.setSoTimeout(0);
				_clientSocket.setKeepAlive(true);
				_in = new BufferedReader(new InputStreamReader(_clientSocket.getInputStream()));
				_out = new PrintWriter(_clientSocket.getOutputStream(), true);
				_isReady = true;
				// _writeThread = new TiHubSocketWriter();
				// _writeThread.start();
				// log.info("create socket success");
				log.info("create socket success");
			} catch (final Exception e) {
				close();
				// System.err.println("create socket error");
				// e.printStackTrace();
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubSocketWrapper.createSocket "+e.toString());
				sleepTime = TiHubConstant.getSocketClientSleepTime();
				// System.err.println("wait for " + sleepTime + " milli-seconds and re-create again!");
				try {
					Thread.sleep(sleepTime);
				} catch (final Exception se) {
					// se.printStackTrace();
					log.error(se);
					// TiHubCommon.getErrorLog().write("TiHubSocketWrapper.createSocket "+se.toString());
				}
			}
		}
	}

	/** read one line from the socket */
	public static String readLine() {
		try {
			return _in.readLine();
		} catch (final Exception e) {
			// log.info(e.getMessage());
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubSocketWrapper.readLine "+e.toString());
			close();
			return null;
		}
	}

	/** write one line into the socket */
	public static boolean writeLine(final String str) {
		if (_out != null) {
			_out.println(str);
			// log.info(str);
			log.info(str);
			if (_out.checkError()) {
				close();
				return false;
			} else {
				return true;
			}
		} else {
			return false;
		}
	}

	/** close the socket */
	public static void close() {
		_isReady = false;
		_afterPing = false;

		try {
			if (_in != null) {
				_in.close();
				_in = null;
			}
			if (_out != null) {
				_out.close();
				_out = null;
			}
			if (_clientSocket != null) {
				_clientSocket.close();
				_clientSocket = null;
			}
			// log.info("socket is closed");
			log.info("socket is closed");
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubSocketWrapper.close "+e.toString());
		} finally {
			_in = null;
			_out = null;
			_clientSocket = null;
		}
	}

	/** return socket status */
	public static boolean isReady() {
		return _isReady;
	}

	/** return ping status */
	public static boolean isAfterPing() {
		return _afterPing;
	}

	/** set ping flag */
	public static void setAfterPing(final boolean pingFlag) {
		_afterPing = pingFlag;
	}
}