/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import system.database.getTCSDBInfo;

/**
 *
 * @author harvy
 */
public class TCSServerAPI{
    
    /* Log Constant for System Application */
    public final static org.apache.log4j.Logger writeLog_ = org.apache.log4j.Logger.getLogger("SystemApplicationLog");
    
    private static ServerSocket serverSocket_;
    
    public static void TCSServerAPI(int port) throws IOException{
        serverSocket_ = new ServerSocket(port);
//        serverSocket_.setSoTimeout(300000);
    }

    public static void initTcsServer() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                // Disable to use 
                try {
                    //TODO: Please change the the port to get from DB
                    TCSServerAPI(getTCSDBInfo.getTCSConfigPort());
                    Console.writeLogInfo("TCS SRV: PROC => PORT='" + serverSocket_.getLocalPort() + "'");
                } catch (IOException ex) {
                    Logger.getLogger(TCSServerAPI.class.getName()).log(Level.SEVERE, null, ex);
                }
                while(ConnectionHandler.isConnected_){                   
                    try {
                        Socket setTCSSocket_ = serverSocket_.accept();
                        Console.writeLogInfo("TCS SRV: RCV => CONNECTED "+setTCSSocket_.getRemoteSocketAddress()+" ACCEPTED!");
                        (new ConnectionHandler(setTCSSocket_)).start();

                    } catch (IOException ex) {  
                        Console.writeLogInfo("TCS SRV: RCV => NO CONNECTION!");
                        Logger.getLogger(TCSServerAPI.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }).start();
    }
    
    public static void isError(Exception ex, String errMsg)
    {
        ex.printStackTrace();
        writeLog_.error(errMsg + " " + ex.getMessage());
    }
    
}
