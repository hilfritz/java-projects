/**
 *
 */
package com.simulator.connections.emas;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;


/**
 * @author Harvy Torres
 *
 */
public class EmasServerApi {

    /* Log Constant for System Application */
	private static Logger logger = Logger.getLogger("Emas");

    private static ServerSocket serverSocket_;

    public static void initEmasServer() {
        new Thread(new Runnable() {
            @Override            
            public void run() {
                while(true){
                    try {
                        serverSocket_ = new ServerSocket(17750);
                        logger.info("EMAS SRV: PROC => PORT='" + serverSocket_.getLocalPort() + "'");
                    } catch (IOException ex) {
                        Logger.getLogger(EmasServerApi.class.getName()).log(Level.ERROR, null, ex);
                    }

                    while(EmasConnHandler.isEmasConnected){
                        try {
                            Socket setEMASSocket_ = serverSocket_.accept();
                            logger.info("EMAS SRV: RCV => CONNECTED "+setEMASSocket_.getRemoteSocketAddress()+" ACCEPTED!");
                            (new EmasConnHandler(setEMASSocket_)).start();

                        } catch (IOException ex) {
                            try {
                                serverSocket_.close();
                            } catch (IOException ex1) {
                                java.util.logging.Logger.getLogger(EmasServerApi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex1);
                            }
                            logger.info("EMAS SRV: RCV => NO CONNECTION!");
                            Logger.getLogger(EmasServerApi.class.getName()).log(Level.ERROR, null, ex);
                        }
                    }
                }
            }
        }).start();
    }
}
