/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.connectivity;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;

/**
 *
 * @author harvy
 */
public class SocketConnectivity {
    private static Logger log  = 
			Logger.getLogger(SocketConnectivity.class.getName());
	
    ServerSocket echoServer = null;
    Socket clientSocket = null;
    int numConnections = 0;
    int port;
	
//	public static void initServerSocket() {
    public static void main(String args[]) {
        int port = 11248;
        SocketConnectivity server = new SocketConnectivity(port);
        server.startServer();
    }
    
    public static void startSocketServer(){
        int port = 11248;
        SocketConnectivity server = new SocketConnectivity(port);
        server.startServer();
    }

    // declare a server socket and a client socket for the server;
    // declare the number of connections
	
    public SocketConnectivity( int port ) {
        this.port = port;
    }

    public void stopServer() {
        log.info( "Server cleaning up." );
        if(echoServer.isClosed()){
            try {
                echoServer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void startServer() {
        // Try to open a server socket on the given port
        // Note that we can't choose a port less than 1024 if we are not
        // privileged users (root)
		
        try {
            echoServer = new ServerSocket(port);
            echoServer.setSoTimeout(60000);
        }catch (IOException e) {
            e.printStackTrace();
            log.error(e);
        }   
	
        log.info( "Server is started and is waiting for connections." );
        log.info( "With multi-threading, multiple connections are allowed." );
        log.info( "Any client can send -1 to stop the server." );

        // Whenever a connection is received, start a new thread to process the connection
        // and wait for the next connection.

        while ( true ) {
            try {
                clientSocket = echoServer.accept();
                numConnections ++;
                SocketServerConnection oneconnection = new SocketServerConnection(clientSocket, numConnections, this);
                new Thread(oneconnection).start();
            }catch (IOException e) {
                try {
                    TimeUnit.SECONDS.sleep(30);
                } catch (InterruptedException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }
    
}
