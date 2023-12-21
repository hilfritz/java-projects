package itransport.oim.intf.ers;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import org.apache.log4j.Logger;

public class SocketWrapper {

    private ServerSocketThread _serverSocketThread = null;
    private int _port = Configs.getServerPort();
    public static boolean _ready = false;

	private static Logger log = Logger.getLogger(SocketWrapper.class);

    public SocketWrapper() {
   }

    public boolean openServerSocket(int port) {
      _port = port;
      try {
        if ((_serverSocketThread == null) || (!_serverSocketThread.isAlive()))
          _serverSocketThread = new ServerSocketThread(port);
          _serverSocketThread.start();
          _ready =true;
      }
        catch (Exception e) {
           log.debug("SocketWrapper::openServerSocket("+port+")",e);
            _ready = false;
        }
        return _ready;
    }

    public synchronized void closeServerSocket() {
        if ((_serverSocketThread != null) && (_serverSocketThread.isAlive())) {
           log.info("SocketWrapper::closeServerSocket() start...");
            try {
                _serverSocketThread.interrupt();
                _serverSocketThread = null;
                _ready = false;
               log.info("SocketWrapper::closeServerSocket() end");
            }
            catch (Exception e) {
              log.info("SocketWrapper::closeServerSocket() fail ",e);
               _ready = false;
            }
        }
        else {
            // server socket thread does not exist
           log.info("SocketWrapper::closeServerSocket() Server socket is alreay closed!");
            _ready = false;
        }
    }

    public int getServerPort() {
        int port = Configs.getServerPort();
        if ((_serverSocketThread != null) && (_serverSocketThread.isAlive())) {
            port = _port;
        }
        return port;
    }
}


////////////////////////////////////////////////////////
class ServerSocketThread extends Thread {
    private int _port = Configs.getServerPort();
    private ServerSocket _serverSocket = null;
    private ServerSocketListenerThread _serverSocketListenerThread = null;

	private static Logger log = Logger.getLogger(ServerSocketThread.class);

    public ServerSocketThread(int port) {
        super();
        _port = port;
    }

    public void run() {
       log.info("SocketWrapper::ServerSocketThread start... ");
        try {
            _serverSocket = new ServerSocket(_port);
            _serverSocketListenerThread = new ServerSocketListenerThread(_serverSocket);
            _serverSocketListenerThread.start();
            synchronized(this) {
                wait();
            }
        } catch (InterruptedException e) {
           log.info("SocketWrapper::ServerSocketThread, InterruptedException, ",e );
            return;
        } catch (IOException e) {
           log.info("SocketWrapper::ServerSocketThread, IOException, ", e);

            return;
        } catch (SecurityException e) {
            log.info("SocketWrapper::ServerSocketThread, SecurityException,  ",e);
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
           log.info("SocketWrapper::ServerSocketThread, run fail,  ",e);

            return;
        }

       log.info("SocketWrapper::ServerSocketThread, Threaded server socket closed");
    }
}


////////////////////////////////////////////////////////
class ServerSocketListenerThread extends Thread {
    private ServerSocket _serverSocket = null;
    public boolean listen = true;

	private static Logger log = Logger.getLogger(ServerSocketListenerThread.class);

    public ServerSocketListenerThread(ServerSocket serverSocket) {
        super();
        _serverSocket = serverSocket;
    }

    public void run() {
      log.info("SocketWrapper::ServerSocketListenerThread, start...");
        while ((_serverSocket != null) && (listen)) {
            try {
                Socket sckt = _serverSocket.accept();

                ServerSocketClientConnectionThread
                    serverSocketClientConnectionThread = new
                    ServerSocketClientConnectionThread(sckt);

                // TODO: server socket accepted client connection event (DEBUG)
                serverSocketClientConnectionThread.start();
            }
            catch (IOException e) {
                log.info("SocketWrapper::ServerSocketListenerThread fail...",e);
            }
        }
       log.info("SocketWrapper::ServerSocketListenerThread, done!");
    }
}


//////////////////////////////////////////////////////////////////
class ServerSocketClientConnectionThread implements Runnable {
    private Socket _socket = null;
    private boolean _init = false;

	private static Logger log = Logger.getLogger(ServerSocketClientConnectionThread.class);

    private SocketIO socketio = null;

    public ServerSocketClientConnectionThread(Socket socket) {
        _socket = socket;
        try {
            _socket = socket;
            socketio = new SocketIO(_socket);
            GlobalVars.socketio = socketio;
            _init = true;
        } catch (Exception e) {
           log.info("SocketWrapper::ServerSocketClientConnectionThread fail...",e);
        }
    }

    public void run() {
     log.info("SocketWrapper::ServerSocketClientConnectionThread start...");
        try {
            String msg = null;
             while((msg = socketio.readln()) !=null ){
               processERSMsg(msg, socketio);
             }

           log.info("SocketWrapper::ServerSocketClientConnectionThread done");
        }
        catch (IOException e) {
           log.info("SocketWrapper::ServerSocketClientConnectionThread fail", e);
        }
        finally {
            try {
                closeConnection();
            }
            catch (IOException ex) {
               log.info("SocketWrapper::ServerSocketClientConnectionThread fail", ex);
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
        }
    }

    private void processERSMsg(String msg,SocketIO socketio){
      if (!CorbaClientOI.isReady()) {
       log.info("Corba Client Socket is not ready...");
        return;
      }

     log.info("::  msg rev <--  " + msg);
  // message here
      String retMsg = Processer.processERSMsg(msg);

  // update msg arrival time from ERS
      GlobalVars._lastMsgArriveTime = System.currentTimeMillis();

      if (retMsg.equalsIgnoreCase("error") ||
          retMsg.equalsIgnoreCase("alarmack") ||
          retMsg.equalsIgnoreCase("hearbeat") ||
          retMsg.equalsIgnoreCase("statusack")) { // do not need to reply
        //do nothing
      }
      else {
       log.info(":: msg reply --> " + retMsg);
        try{
          GlobalVars.socketio.writeln(retMsg);
        }catch (IOException e) {
            log.info("SocketWrapper::ServerSocketClientConnectionThread, processERSMsg() fail...",e);
         }
      }

    }

    private void closeConnection() throws IOException {
       log.info("SocketWrapper::ServerSocketClientConnectionThread, closeConnection() start...");
        try {
            _init = false;
            _socket.shutdownInput();
            _socket.shutdownOutput();
            GlobalVars.socketio.close();
            GlobalVars.socketio = null;
           log.info("SocketWrapper::ServerSocketClientConnectionThread, closeConnection() done...");
        }
        catch (IOException e) {
           log.info("SocketWrapper::ServerSocketClientConnectionThread, closeConnection() fail...",e);
            throw e;
        }
    }

}
