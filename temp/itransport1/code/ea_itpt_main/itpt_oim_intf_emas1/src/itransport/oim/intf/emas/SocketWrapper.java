package itransport.oim.intf.emas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Wrapper class of socket
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.5
 *
 *          version 6.4. logging all exception
 */
class SocketOpener implements Runnable {
	private static Logger log = Logger.getLogger(SocketOpener.class);

	private String _host = null;
	private int _port;
	private Socket _socket = null;

	private SocketOpener(String host, int port) {
		_host = host;
		_port = port;
	}

	private Socket getSocket() {
		return _socket;
	}

	@Override
	public void run() {
		try {
			_socket = new Socket(_host, _port);
		} catch (IOException e) {
			log.error(e);
		}
	}

	public static Socket openSocket(String host, int port, int timeout) {
		SocketOpener opener = new SocketOpener(host, port);

		Thread thread = new Thread(opener);
		thread.start();
		try {
			thread.join(timeout);
		} catch (InterruptedException e) {
			log.error(e);
			return null;
		}
		return opener.getSocket();
	}
}

public class SocketWrapper {
	private static Logger log = Logger.getLogger(SocketWrapper.class);
	private static Socket _socket = null;
	private static BufferedReader _reader = null;
	private static BufferedWriter _writer = null;
	private static boolean _bReady = false;

	public static boolean init() {
		_bReady = false;
		String host = Configs.getEMASAddress();
		int port = Configs.getEMASPort();

		if (_socket != null) {
			try {
				_socket.close();
				_socket = null;
			} catch (IOException e) {
				log.error(e);
			}
		}

		try {
			// next line will be blocked until a socket return or time out
			_socket = SocketOpener.openSocket(host, port, Configs.getC_PERIO_CHECK() * 1000);

			if (_socket != null) {
				// _writer = new BufferedWriter( new
				// OutputStreamWriter(_socket.getOutputStream()));
				_writer = new BufferedWriter(new OutputStreamWriter(_socket.getOutputStream()));
				_reader = new BufferedReader(new InputStreamReader(_socket.getInputStream()));
				_bReady = true;
				return true;
			} else {
				log.error("Connection to server failed, try again");
				return false;
			}
		} catch (Exception e) {
			log.error(e);
			return false;
		}
	}

	private SocketWrapper() throws IOException {
	}

	public static boolean isReady() {
		return _bReady;
	}

	public static void setReady(boolean value) {
		_bReady = value;
	}

	public static void writeln(String s) throws IOException {
		try {
			_writer.write(s + '\n');
			_writer.flush();
		} catch (IOException e) {
			_bReady = false;
			log.error(e);
			throw e;
		}
	}

	public static String readln() throws IOException {
		try {
			return _reader.readLine();
		} catch (IOException e) {
			_bReady = false;
			log.error(e);
			throw e;
		}
	}

	public synchronized static void close(String callerName) {
		log.info("Close socket, callerName=" + callerName);
		if (_socket != null) {
			log.debug(callerName + ", to shutdown input");
			try {
				_socket.shutdownInput();
			} catch (IOException e) {
				log.error(e);
			}
			try {
				_socket.shutdownOutput();
			} catch (IOException e) {
				log.error(e);
			}
		}

		// close reader
		if (_reader != null) {
			log.debug(callerName + ", to close reader");
			try {
				_reader.close();
				_reader = null;
			} catch (Exception e) {
				log.error(e);
			}
		}

		// close writer
		if (_writer != null) {
			log.debug(callerName + ", to close writer");
			try {
				_writer.close();
				_writer = null;
			} catch (Exception e) {
				log.error(e);
			}
		}

		// close socket
		if (_socket != null) {
			log.debug(callerName + ", to close socket");
			try {
				_socket.close();
				_socket = null;
			} catch (Exception e) {
				log.error(e);
			}
		}
		_bReady = false;
	}
}
