/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the socket server code
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2014
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization 
 * 
 ***************************************************************************/

package com.simulator.connections.socket;

import com.simulator.message.api.Message;
import com.simulator.message.api.MessageProcessor;
import com.simulator.message.api.MessageResponse;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import org.apache.log4j.Logger;

/**
 *
 * @author ubuntu
 */
public class ObjectSerializationServer {
 
    private static final int PORT = 5000;

    private static final Logger log = 
            Logger.getLogger(ObjectSerializationServer.class.getName());
    
    public static void ThreadSocketServer(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(true){
                    boolean flagB = true;
                    
                    ServerSocket serverSocket = null;
                    try {
                        //Creates a new server socket with the given port number
                        serverSocket = new ServerSocket(PORT);
                        log.info("Accessing the port");
                    } catch (IOException ex) {
                        log.info("Error occured while creating the server socket");
                        return;
                    }

                    Socket socket = null;
                    try {
                        //Waits untill a connection is made, and returns that socket
                        socket = serverSocket.accept();
                    } catch (IOException ex) {
                        log.info("Error occured while accepting the socket");
                        return;
                    }
                    //Now we have established the a connection with the client
                    log.info("Connection created, client IP: " + socket.getInetAddress());
                    ObjectInputStream in = null;
                    ObjectOutputStream out = null;
                    Message message = null;
                    MessageResponse getData = null;
                    
                    while (flagB) {
                        try {
                            if (in == null) {
                                in = new ObjectInputStream(socket.getInputStream());
                                log.info("Client said: " + in.readObject());
                            }else{
                                message = (Message) in.readObject();
                                MessageProcessor procMsg = new MessageProcessor(
                                    message.getIntf(),message.getCmd(),
                                        message.getValue());
                                
                                procMsg.processMessage();
                                log.info("Client said: " + message.getMessage());

                            }

//                            //Send a reply to the client
                            if (out == null) {
                                out = new ObjectOutputStream(socket.getOutputStream());
                                out.writeObject("Server Connection established!");
                                out.flush();
                                out.reset(); 
                            }else{
                                getData = new MessageResponse(
                                        message.getIntf(),message.getCmd(),"Success");

                                out.writeObject(getData);
                                out.flush();
                                out.reset();  
                            }

                        } catch (Exception ex) {
                            ex.printStackTrace();
                            log.info("Error: " + ex);
                            flagB = false;
                        }  finally {
                            try {
                                if (serverSocket != null) {
                                    serverSocket.close();
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        }).start();
    }
}
