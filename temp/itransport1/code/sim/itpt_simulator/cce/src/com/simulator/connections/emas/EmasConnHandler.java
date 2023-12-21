/**
 *
 */
package com.simulator.connections.emas;

import static com.simulator.connections.emas.SocketMsgApi.sendMERStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import system.properties.GlobalVariable;


/**
 * @author Harvy Torres
 *
 */
public class EmasConnHandler  extends Thread{

    private Socket serverSocket_;

    public static BufferedReader bufferInRead = null;
    public static BufferedWriter bufferOutRead = null;

    public static boolean isEmasConnected = true;
    public static boolean isEmasSocketTerminate = false;

    /* Log Constant for System Application */
    private static Logger logger = Logger.getLogger("Emas");

    public EmasConnHandler(Socket serverSocket_) {
        this.serverSocket_ = serverSocket_;
    }

    public void run() {

    	boolean initConnHandler = true;

        try {
            try {
            	bufferInRead = new BufferedReader(new InputStreamReader(serverSocket_.getInputStream()));
            	bufferOutRead = new BufferedWriter(new OutputStreamWriter(serverSocket_.getOutputStream()));
                logger.info("EMAS SRV: PROC => CONNECTION HANDLING INITIATED");
            } catch (Exception getException) {
                Logger.getLogger(EmasServerApi.class.getName()).log(Level.ERROR, null, getException);
                return;
            }

            GlobalVariable.IS_EMAS_SYSTEM_NEW = true;

            SocketMsgApi.sendBufferStream(bufferOutRead);

            SocketMsgApi.sendBufferSecondStream(bufferOutRead);

            logger.info("EMAS SRV: PROC => MESSAGE SENGDING STARTED");

            SocketMsgApi.sendTimeMessage();

            SocketMsgApi.sendMERStream();
            
            while(isEmasConnected){
            	try{
                    String getMessage = bufferInRead.readLine();

                	if(getMessage == null || getMessage == ""){

                	}else if(getMessage.contains("00aicc")){
                		logger.info("IT=>EM: Ping: "+getMessage);
                		SocketMsgApi.sendPingMessage();

                	}else if(getMessage.contains("06aicc")){
                		logger.info("IT=>EM: Acknowledge Traffic Alert: "+getMessage);

                	}else if(getMessage.contains("18aicc")){
                		logger.info("IT=>EM: Scenario Launching: "+getMessage);

                	}else if(getMessage.contains("19aicc")){
                		logger.info("IT=>EM: Strategy Activation Message: "+getMessage);

                	}else if(getMessage.contains("22aicc")){
                		logger.info("IT=>EM: CLAID Control Message: "+getMessage);

                	}else if(getMessage.contains("30aicc")){
                		logger.info("IT=>EM: i-transport Travel Time: "+getMessage);

                	}else if(getMessage.contains("08aicc")){
                		logger.info("IT=>EM: Acknowledge Tech Alarm: "+getMessage);

            		}else if(getMessage.contains("09aicc")){
                                  
                            logger.info("IT=>EM: Remote Control: "+getMessage);
                            GlobalVariable.EMAS_REMOTE_VMS_MSG = getMessage;
                            SocketMsgApi.acknowledgeRemoteControl(getMessage);
                            SocketMsgApi.sendIndTrafficAttrMessage(
                                getMessage.split("\\|")[2],
                                getMessage.split("\\|")[3],
                                getMessage.split("\\|")[4]);
                            
                	}else if(getMessage.contains("02aicc")){
                            SocketMsgApi.sendAllTrafficAttrMessage();
                            SocketMsgApi.sendAllPmcsMeasuresMessage();
                            SocketMsgApi.sendEndOfRtAttributeValueInit();
                        if(initConnHandler){
                                SocketMsgApi.send1minTrafficMessage();
                                initConnHandler = false;
                        }
                    }else{
                        logger.info("IT=>EM: Message: "+getMessage);
                    }

            	}catch(Exception ex){
                    isEmasSocketTerminate = true;
            		ex.printStackTrace();
            	}

                try {
                    if (isEmasSocketTerminate){
                        isEmasConnected = false;
                        bufferInRead.close();
                        bufferOutRead.close();
                        serverSocket_.close();
                        logger.info("EMAS SRV: PROC => CONNECTION HANDLING TERMINATED");
                    }
                } catch ( IOException getException ) {;}

            }
        } catch (Exception ex) {
            Logger.getLogger(EmasConnHandler.class.getName()).log(Level.ERROR, null, ex);
        }
    }

    public static void isError(Exception ex, String errMsg)
    {
        logger.error(errMsg + " " + ex.getMessage());
    }
}
