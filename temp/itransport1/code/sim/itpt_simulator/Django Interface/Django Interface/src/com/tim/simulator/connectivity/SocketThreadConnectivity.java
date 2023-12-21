/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.connectivity;

import com.simulator.global.Console;
import com.simulator.global.GlobalVariable;
import com.tim.simulator.frame.TiHubPanel;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author harvy
 */
public class SocketThreadConnectivity {

    public static InputStream s1In = null;
    public static OutputStream s1Out = null;
    public static DataInputStream dis = null;
    public static DataOutputStream dos = null;
    public static Socket clientSocket_;
    /**
     * @param args
     */
    public static void connectSocket() {
        new Thread(new Runnable() {
            @Override
            public void run() {

                int queryConnection = 0;
                boolean isInterfaceInitialize = true;
                String getTimeStamp = String.valueOf(new java.util.Date().getTime());
                
                try {
                   clientSocket_ = new Socket("10.180.8.48", 11248);
//                   clientSocket_ = new Socket("10.66.1.190", 11248);
                   clientSocket_.setSoTimeout(3000);
                   s1In = clientSocket_.getInputStream();
                   s1Out = clientSocket_.getOutputStream();
                   dis = new DataInputStream(s1In); 
                   dos = new DataOutputStream(s1Out);
                   Console.writeLogInfo("Connection successful");
                } catch (UnknownHostException e) {
                    System.err.println("Don't know about host: " + "10.180.8.48" + ".");
                } catch (IOException e) {
                    System.err.println("Couldn't get I/O for " +
                     "the connection to: " + "10.180.8.48" + "");
                }

                while(true){

                    try {

                        if(!GlobalVariable.messages.isEmpty()||
                                !"".equals(GlobalVariable.messages)){
                            dos.writeUTF(GlobalVariable.messages);
                            dos.flush();
                            GlobalVariable.messages = "";
                        }
                                               
                        while(dis.available()>0){
                            String getMessage = dis.readUTF();
                            if("".equals(getMessage) || getMessage == null){
                            }else{
                                TiHubPanel.panelUi.insertItems(getMessage);
                                Console.writeLogInfo(getMessage);
                            }
                        }

                    } catch (IOException e) {
                    }

                    try {
                        TimeUnit.SECONDS.sleep(2);
                        queryConnection = queryConnection + 2;
                    } catch (InterruptedException e) {
                    }

                }
            }
        }).start();
    }

    public static String convertStatus(String arg0){
        if(arg0.equals("0")){
            return "Success";
        }else{
            return "Failed";
        }
    }
}
