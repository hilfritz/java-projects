package itransport.oim.intf.umh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

/**
 * <p>Title: UMH Interface - UClientSocketWrapper</p>
 * <p>Description: Client socket wrapper class for implementing a client TCP socket</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050421  TMY       Log exception stack trace to file
 * 5.5        20050513  TMY       Suppress logging of InterruptedException when thread is notified
 * 5.5.1      20050610  TMY       Log completion of write task when task is completed instead of when task thread is successfully started
 */

///////////////////////////////////////////////////////////
public class UClientSocketWrapper {
	private UClientSocketOneShotThread _clientSocketThread = null;

	private ULogger _log = ULogger.getLogger(this.getClass());

	public UClientSocketWrapper(ULocator locator, String host, int port) {
		_clientSocketThread = new UClientSocketOneShotThread(locator, host, port);
	}

	public void sendMessage(String msg) throws IOException {
		try {
			_log.debug( "", msg, UConsts.ERRCODE_CLNTSCKT_WRAPPER_WRITE_START);
			_clientSocketThread.startWriteThread(msg);
			_log.debug( "", msg, UConsts.ERRCODE_CLNTSCKT_WRAPPER_WRITE_DONE);
		}
		catch (IOException ex) {
			_log.warn( ex.toString(), msg, UConsts.ERRCODE_CLNTSCKT_WRAPPER_WRITE_FAIL);
			throw ex;
		}
	}

	public String readMessage() throws IOException {
		try {
			String msg = "";
			_log.debug( "", "", UConsts.ERRCODE_CLNTSCKT_WRAPPER_READ_START);
			msg = _clientSocketThread.startReadThread();
			_log.debug( "", "", UConsts.ERRCODE_CLNTSCKT_WRAPPER_READ_DONE);
			return msg;
		}
		catch (IOException ex) {
			_log.warn( ex.toString(), "", UConsts.ERRCODE_CLNTSCKT_WRAPPER_READ_FAIL);
			throw ex;
		}
	}
}


//////////////////////////////////////////////////////////
class UClientSocketOneShotThread implements Runnable {

	private ULogger _log = ULogger.getLogger(this.getClass());

	private Socket _socket = null;
	private BufferedReader _reader = null;
	private BufferedWriter _writer = null;

	private String _host = "";
	private int _port = 0;
	private boolean _suspended = true;
	private boolean _jobDone = false;
	private Thread _thread = null;

	private int _request = 1;
	private String _writeData = "";
	public String readData = "";

	private final int JOBTYPE_READ  = 0;
	private final int JOBTYPE_WRITE = 1;

	public UClientSocketOneShotThread(ULocator locator, String host, int port) {
		_host = host;
		_port = port;
		_thread = new Thread(this);
	}

	// [20050421] TMY: log exception stack trace to file
	// [20050513] TMY: suppress logging of InterruptedException when thread is notified
	@Override
	public void run() {
		try {
			_socket = new Socket(_host, _port);
			_reader = new BufferedReader(new InputStreamReader(_socket.getInputStream()));
			_writer = new BufferedWriter(new OutputStreamWriter(_socket.getOutputStream()));

			try {
				synchronized (this) {
					while (_suspended)
						wait();
					_suspended = ! _suspended;

					if (performRequest()) {
						_jobDone = true;
						notify();
					}
				}
			}
			catch (InterruptedException ex) {
				//_log.exception(ex);
			}

			_socket.shutdownInput();
			_socket.shutdownOutput();
			_reader.close();
			_writer.close();
			_socket.close();

			// [20050610] TMY: log completion of write task when task is completed instead of when task thread is successfully started
			switch (_request) {
			case JOBTYPE_WRITE:
				_log.debug( "", "", UConsts.ERRCODE_CLNTSCKT_ONESHOTTHD_WRITE_DONE);
				break;
			}
		}
		catch (Exception e) {
			switch (_request) {
			case JOBTYPE_READ:
				_log.warn( e.toString(), "", UConsts.ERRCODE_CLNTSCKT_ONESHOTTHD_READ_FAIL,e);
				break;
			case JOBTYPE_WRITE:
				_log.warn( e.toString(), "", UConsts.ERRCODE_CLNTSCKT_ONESHOTTHD_WRITE_FAIL,e);
				break;
			}
		}
	}

	private boolean performRequest() throws IOException {
		switch (_request) {
		case JOBTYPE_READ:
			readData = _reader.readLine();
			return true;
		case JOBTYPE_WRITE:
			_writer.write(_writeData, 0, _writeData.length());
			_writer.flush();
			return false;
		default:
			return false;
		}
	}

	// [20050513] TMY: suppress logging of InterruptedException when thread is notified
	public synchronized String startReadThread() throws IOException {
		_log.debug( "", "", UConsts.ERRCODE_CLNTSCKT_ONESHOTTHD_READ_START);
		readData = "";
		_suspended = true;
		_thread.start();

		_request = JOBTYPE_READ;
		_jobDone = false;
		_suspended = false;
		notify();
		try {
			while (!_jobDone) {
				wait();
			}
		}
		catch (InterruptedException ex) {
			//_log.exception(ex);
		}

		_log.debug( "", "", UConsts.ERRCODE_CLNTSCKT_ONESHOTTHD_READ_DONE);
		return readData;
	}

	// input to the write() method must be "\n" terminated
	public synchronized void startWriteThread(String msg) throws IOException {
		_log.debug( "", "", UConsts.ERRCODE_CLNTSCKT_ONESHOTTHD_WRITE_START);
		_suspended = true;
		_thread.start();

		_request = JOBTYPE_WRITE;
		_writeData = msg;
		_suspended = false;
		notify();
	}
}