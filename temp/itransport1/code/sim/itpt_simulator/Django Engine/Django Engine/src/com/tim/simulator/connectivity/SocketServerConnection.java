/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.connectivity;

import com.tim.simulator.interfaces.TimProcessMessage;
import com.tim.simulator.utils.TiHubConstant;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;
import org.apache.log4j.Logger;

/**
 *
 * @author harvy
 */
public class SocketServerConnection implements Runnable {
    
    private static Logger log = Logger.getLogger(SocketServerConnection.class.getName());
	
    int id;
    Socket clientSocket;
    SocketConnectivity server;
    
    PrintStream printStream;
    BufferedReader readBuffer;
    DataInputStream inputDataStream;
    
    OutputStream outputStream = null;
    DataOutputStream outputDataStream = null;
    
    public SocketServerConnection(Socket clientSocket, int id, SocketConnectivity server) {
        this.clientSocket = clientSocket;
        this.id = id;
        this.server = server;

        log.info( "Connection " + id + " established with: " + clientSocket );

        try {
            readBuffer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            inputDataStream = new DataInputStream(clientSocket.getInputStream());
            printStream = new PrintStream(clientSocket.getOutputStream());
            outputStream = clientSocket.getOutputStream();
            outputDataStream = new DataOutputStream(outputStream);
            TiHubConstant.outputDataStream = outputDataStream;
        } catch (IOException e) {
            log.info(e);
        }
    }

    public void run() {
        try {
            while(true){
                String message = "";
                try {
                    while(inputDataStream.available()>0){
                        try{
                            message = inputDataStream.readUTF().toString();
                            if (!message.isEmpty()){
                                TimProcessMessage.readMessage(message);
                            }
                        }catch(Exception ex){
                            ex.printStackTrace();
                        }
                    }

                } catch (IOException e) {
                    log.info("Disconnecting client "+id);		
                    stop();
                    break;
                }

               try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                   e.printStackTrace();
                }
            }
        } catch (Exception e) {
            log.info(e);
        }
    }
    
    public void stop(){
    	
        log.info( "Connection " + id + " closed." );

        try{
            readBuffer.close();
            printStream.close();
            clientSocket.close();
            inputDataStream.close();
            outputStream.close();
            server.stopServer();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    public void sendMessage(String message){
    	try {
            outputDataStream.writeUTF(message);
            outputDataStream.flush();
            log.info( "Message: " + message + ". sent to client " + id );
        } catch (IOException e) {
//			e.printStackTrace();
            stop();
        }
    }
}
