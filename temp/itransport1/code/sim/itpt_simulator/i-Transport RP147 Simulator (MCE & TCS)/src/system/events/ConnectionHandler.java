/*
 * To change this template, choose Tools | Templates
 * and open the template buffInput_ the editor.
 */
package system.events;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author harvy
 */
public class ConnectionHandler extends Thread{

    private Socket serverSocket_;
    
    public static boolean isConnected_ = true;
    public static boolean isClientTerminated_ = false;

    /* Log Constant for System Application */
    public final static org.apache.log4j.Logger writeLog_ = org.apache.log4j.Logger.getLogger("SystemApplicationLog");
    
    public ConnectionHandler(Socket serverSocket_) {
        this.serverSocket_ = serverSocket_;
    }

    public void run() {
        try {
            DataInputStream buffInput_;
            DataOutputStream buffOutput_;
                        
            Console.writeLogInfo("TCS SRV: PROC => CONNECTION HANDLING INITIATED");
            
            try {

                buffInput_ = new DataInputStream(serverSocket_.getInputStream());

            } catch (IOException getException) {
                Logger.getLogger(TCSServerAPI.class.getName()).log(Level.SEVERE, null, getException);
                return;
            }
                  
            //TODO: Enhance writing data
            SocketMessageHandler.sendingMessage(serverSocket_);
            Console.writeLogInfo("TCS SRV: PROC => MESSAGE SENGDING STARTED");

            while(isConnected_){
                
                try {
                    TimeUnit.MINUTES.sleep(1);
                } catch (InterruptedException ex) {
                    Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
                }

                //TODO: Enhance reading message
                try {
                    byte[] msg = new byte[4096];
                    int bytesRead = 0;
                    int n;

                    while((n = buffInput_.read(msg, bytesRead, 256)) != -1) {
                        bytesRead += n;
                        if (bytesRead == 4096) {
                            break;
                        }
                        if (buffInput_.available() == 0) {
                            break;
                        }
                    }

                } catch(IOException getException) {
//                    Logger.getLogger(TCSServerAPI.class.getName()).log(Level.SEVERE, null, getException);  
                }

                try {
                    if (isClientTerminated_){
                        isConnected_ = false;
                        buffInput_.close();
                        serverSocket_.close();
                        Console.writeLogInfo("TCS SRV: PROC => CONNECTION HANDLING TERMINATED");  
                    }
                } catch ( IOException getException ) {;}
            }
        } catch (IOException ex) {
            Logger.getLogger(ConnectionHandler.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(ConnectionHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void isError(Exception ex, String errMsg)
    {
        ex.printStackTrace();
        writeLog_.error(errMsg + " " + ex.getMessage());
    }
}
