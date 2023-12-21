package itransport.oim.intf.umh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * <p>Title: UMH Interface - UServerSocketWrapper</p>
 * <p>Description: Server socket wrapper class for implementing a listening TCP socket </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.5        20050513  TMY       Suppress logging of InterruptedException when thread is interrupted
 * 5.5.1      20050608  TMY       Ensure client socket spawned from server listening socket connection is always explicitly closed
 * 5.5.1      20050609  TMY       Enter accept-connection blocking wait in ServerSocketListenerThread.run() before creating thread for handling new connection
 */

////////////////////////////////////////////////////////
public class UServerSocketWrapper {

	private static ULogger _log = ULogger.getLogger(UServerSocketWrapper.class);
	
	private ServerSocketThread _serverSocketThread = null;
    private ULocator _locator = null;
    private int _port = 0;

    public UServerSocketWrapper(ULocator locator) {
        _locator = locator;
    }

    public void openServerSocket(int port) {
        _port = port;
        String extraInfo = getPortInfo();
        _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_OPEN_START);
        try {
            if ((_serverSocketThread == null) || (!_serverSocketThread.isAlive()))
                _serverSocketThread = new ServerSocketThread(_locator, port);
            _serverSocketThread.start();
            _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_OPEN_DONE);
        }
        catch (Exception e) {
            _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_OPEN_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);
        }
    }

    public synchronized void closeServerSocket() {
        String extraInfo = getPortInfo();
        if ((_serverSocketThread != null) && (_serverSocketThread.isAlive())) {
            _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_CLOSE_START);
            try {
                _serverSocketThread.interrupt();
                _serverSocketThread = null;
                _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_CLOSE_DONE);
            }
            catch (Exception e) {
                _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_CLOSE_FAIL);

                // [20050426] TMY: log exception stack trace
                _log.exception(e);
            }
        }
        else {
            // server socket thread does not exist
            _log.warn( "", extraInfo, UConsts.ERRCODE_SVRSCKT_WRAPPER_ALREADY_CLOSE);
        }
    }

    public int getServerPort() {
        int port = 0;
        if ((_serverSocketThread != null) && (_serverSocketThread.isAlive())) {
            port = _port;
        }
        return port;
    }

    private String getPortInfo() {
        String info = "";
        int port = getServerPort();
        if (port > 0)
            info = "port=" + Integer.toString(port);
        return info;
    }
}


////////////////////////////////////////////////////////
class ServerSocketThread extends Thread {
    private ULocator _locator = null;
    private int _port = 0;
    private ServerSocket _serverSocket = null;
    private ServerSocketListenerThread _serverSocketListenerThread = null;

	private static ULogger _log = ULogger.getLogger(ServerSocketThread.class);

    public ServerSocketThread(ULocator locator, int port) {
        super();
        super.setName(this.getClass().getName());
        _locator = locator;
        _port = port;
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is notified
    @Override
	public void run() {
        String extraInfo = "port=" + Integer.toString(_port);
        _log.info( "", extraInfo, UConsts.ERRCODE_SVRSCKT_THD_RUN_START);
        try {
            _serverSocket = new ServerSocket(_port);

            _serverSocketListenerThread = new ServerSocketListenerThread(_locator, _serverSocket);
            _serverSocketListenerThread.start();
            synchronized(this) {
                wait();
            }
        } catch (InterruptedException e) {
            //_log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_THD_RUN_FAIL);

            // [20050426] TMY: log exception stack trace
            //_log.exception(e);

            return;
        } catch (IOException e) {
            _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_THD_RUN_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);

            return;
        } catch (SecurityException e) {
            _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_THD_RUN_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);

            return;
        }

        if (_serverSocketListenerThread != null) {
            _serverSocketListenerThread.listen = false;
            _serverSocketListenerThread.interrupt();
        }

        try {
            _serverSocket.close();
            _serverSocket = null;
        } catch (IOException e) {
            // log failure to close server socket event
            _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_THD_RUN_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);

            return;
        }
        // log server socket close event
        log("Threaded server socket closed");
        _log.info( "", extraInfo, UConsts.ERRCODE_SVRSCKT_THD_RUN_DONE);
    }

    private static void log(String msg) {
        _log.info(msg);
    }
}


////////////////////////////////////////////////////////
class ServerSocketListenerThread extends Thread {
    private ULocator _locator = null;
    private ServerSocket _serverSocket = null;
    public boolean listen = true;

	private static ULogger _log = ULogger.getLogger(ServerSocketListenerThread.class);

    
    public ServerSocketListenerThread(ULocator locator, ServerSocket serverSocket) {
        super();
        super.setName(this.getClass().getName());
        _locator = locator;
        _serverSocket = serverSocket;
    }

    @Override
	public void run() {
        String extraInfo = "";
        if (_serverSocket != null)
            extraInfo = "port=" + Integer.toString(_serverSocket.getLocalPort());

        _log.info( "", extraInfo, UConsts.ERRCODE_SVRSCKT_LISTTHD_RUN_START);
        while ((_serverSocket != null) && (listen)) {
            try {
                // [20050609] TMY: enter accept-connection blocking wait before creating thread for handling new connection
                //ServerSocketClientConnectionThread
                //    serverSocketClientConnectionThread = new
                //    ServerSocketClientConnectionThread(_locator, _serverSocket.accept());

                Socket sckt = _serverSocket.accept();
                ServerSocketClientConnectionThread
                    serverSocketClientConnectionThread = new
                    ServerSocketClientConnectionThread(_locator, sckt);

                // TODO: server socket accepted client connection event (DEBUG)
                serverSocketClientConnectionThread.start();
            }
            catch (IOException e) {
                // TODO: log server socket exception event
                _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_LISTTHD_RUN_FAIL);

                // [20050426] TMY: log exception stack trace
                _log.exception(e);
            }
        }
        _log.info( "", extraInfo, UConsts.ERRCODE_SVRSCKT_LISTTHD_RUN_DONE);
    }
}


//////////////////////////////////////////////////////////////////
class ServerSocketClientConnectionThread implements Runnable {
    private ULocator _locator = null;
    private Socket _socket = null;
    private BufferedReader _reader = null;
    private BufferedWriter _writer = null;
    private boolean _init = false;
    private boolean _doRead = false;
    private boolean _doWrite = false;

	private static ULogger _log = ULogger.getLogger(ServerSocketClientConnectionThread.class);
    
    public ServerSocketClientConnectionThread(ULocator locator, Socket socket) {
        _locator = locator;
        _socket = socket;
        try {
            _reader = new BufferedReader(new InputStreamReader(_socket.getInputStream()));
            _writer = new BufferedWriter(new OutputStreamWriter(_socket.getOutputStream()));
            _init = true;
        } catch (IOException e) {
            _log.warn( e.toString(), getPortInfo(), UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_IO_SETUPFAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);
        }
    }

    // [20050608] TMY: Ensure client socket spawned from server listening socket connection is always explicitly closed
    @Override
	public void run() {
        String id = _log.getFormattedIncidentID();
        String extraInfo = id + " " + getPortInfo();
        _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_RUN_START);
        try {
            // Customise server-client socket behaviour here
            String msg = read(id);
            // parse & handle msg
            _locator.socketManager.handleSocketMsg(id, msg);
            //Thread.currentThread().sleep(SendText.getDelayBeforeCloseConn());
            //closeConnection();
            _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_RUN_DONE);
        }
        catch (IOException e) {
            _log.warn( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_RUN_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);
        }
        //catch (InterruptedException e) {
        //    _log.warn( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_THD_INTERRUPT);
        //}
        finally {
            try {
                closeConnection();
            }
            catch (IOException ex) {
                _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_RUN_FAIL);
                _log.exception(ex);
            }
        }
    }

    public boolean isInit() {
        return _init;
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is interrupted
    public void start() {
        Thread thread = new Thread(this);
        try {
            thread.start();
            thread.join();
        } catch (InterruptedException e) {
            //_log.warn( e.toString(), getPortInfo(), UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_THD_INTERRUPT);

            // [20050426] TMY: log exception stack trace
            //_log.exception(e);
        }
    }

    private String read(String id) throws IOException {
        String extraInfo = id + " " + getPortInfo();
        _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_READ_START);
        String msg = "";
        try {
            msg = _reader.readLine();
            _log.debug( "", extraInfo + " msg=" + msg, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_READ_DONE);
        } catch (IOException e) {
            _log.warn( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_READ_FAIL);
            throw e;
        }
        return msg;
    }

    private void write(String id, String msg) throws IOException {
        String extraInfo = id + " " + getPortInfo();
        _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_WRITE_START);
        try {
            _writer.write(msg);
            _writer.flush();
            _log.debug( "", extraInfo + " msg=" + msg, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_WRITE_DONE);
        } catch (IOException e) {
            _log.warn( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_WRITE_FAIL);
            throw e;
        }
    }

    private void closeConnection() throws IOException {
        String extraInfo = getPortInfo();
        _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_CLOSECONN_START);
        try {
            _init = false;
            _socket.shutdownInput();
            _socket.shutdownOutput();
            _reader.close();
            _reader = null;
            _writer.close();
            _writer = null;
            _socket.close();
            _socket = null;
            // TODO: log close client connection event
            log("Client connection closed");
            _log.debug( "", extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_CLOSECONN_DONE);
        }
        catch (IOException e) {
            _log.warn( e.toString(), extraInfo, UConsts.ERRCODE_SVRSCKT_CLNTCONNTHD_CLOSECONN_FAIL);
            throw e;
        }
    }

    private String getPortInfo() {
        String extraInfo = "";
        if (_socket != null)
            extraInfo = "localport=" + Integer.toString(_socket.getLocalPort()) + " remoteport=" + Integer.toString(_socket.getPort());
        return extraInfo;
    }

    private static void log(String msg) {
        _log.info(msg);
    }
}