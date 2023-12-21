/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import system.database.dbInstance;
import system.properties.Global_Vars;

/**
 *
 * @author harvy
 */
public class SocketMessageHandler {
    
    private static int setFiveMin_ = 0;
    
    private static int setOneMinHist_ = 0;
    private static int setFiveMinHist_ = 0;
    
    private static String strDelimiter_ = ";";
    
    private static OutputStream setOutput = null;
    
    private static DataOutputStream buffOutput_ = null;
    
    private final static org.apache.log4j.Logger writeLog_ = org.apache.log4j.Logger.getLogger("SystemApplicationLog");
    
    public static void sendTrafficData(String arg0_, String arg1_){
        if(setOutput != null && buffOutput_ != null){
            try {
                if (arg0_.contains("Real") && arg1_.contains("1")){
                    sendMinTraff(buffOutput_, "1min RealtimeTrafficData","1");
                }else if (arg0_.contains("Real") && arg1_.contains("5")){
                    sendMinTraff(buffOutput_, "5min RealtimeTrafficData","5");
                }else if (arg0_.contains("Hist") && arg1_.contains("1")){
                    sendMinTraff(buffOutput_, "1min HistoricalTrafficData","1");
                }else{
                    sendMinTraff(buffOutput_, "5min HistoricalTrafficData","5");
                }
            } catch (IOException ex) {
                Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    } 
    
    public static void sendAlarmData(String arg0_){
        if(setOutput != null && buffOutput_ != null){
            try {
                if (arg0_.contains("Hist")){
                    sendAlarm(buffOutput_, "Hist");
                }else{
                    sendAlarm(buffOutput_, "Real");
                }
            } catch (IOException ex) {
                Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    } 
    
    public static void sendingMessage(final Socket serverSocket_) throws IOException, InterruptedException{
        new Thread(new Runnable() {
            @Override
            public void run() {
                
                try {
                    setOutput = serverSocket_.getOutputStream();
                } catch (IOException ex) {
                    Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
                }
                while(true){
                    try{
                        buffOutput_ = new DataOutputStream(setOutput);
                        
                        if(Global_Vars.TCS_ERROR_DETECTED == false){
                            sendMinTraff(buffOutput_, "1min RealtimeTrafficData","1");

                            setFiveMin_++;
                            setOneMinHist_++;
                            setFiveMinHist_++;

                            if (setFiveMin_ == 5){
                                sendAlarm(buffOutput_, "Real");
                                sendMinTraff(buffOutput_, "5min RealtimeTrafficData","5");
                                setFiveMin_ = 0;
                            }

                            if (setOneMinHist_ == 6){
                                sendMinTraff(buffOutput_, "1min HistoricalTrafficData","1");
                                setOneMinHist_ = 0;
                            }

                            if (setFiveMinHist_ == 11){
                                sendAlarm(buffOutput_, "Hist");
                                sendMinTraff(buffOutput_, "5min HistoricalTrafficData","5");
                                setFiveMinHist_ = 0;
                            }                            
                        }

                        try {
                            TimeUnit.MINUTES.sleep(1);
                        } catch (InterruptedException ex) {
                            Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }catch (IOException ex) {
                        Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
                    } 
                }
                
            }
        }).start();
    }
    
    private static void sendMinTraff(DataOutputStream buffOutput, String setDataType, String setMinType) throws IOException{
        String setTrafficData_ = "";
        String setStartAscii = String.valueOf((char)0x01);
        String setEndAscii = String.valueOf((char)0x00);
        
        try{
            dbInstance.objInitOracleConn_.setAutoCommit(false);

            Statement stmt = dbInstance.objInitOracleConn_.createStatement();
            ResultSet result = 
            stmt.executeQuery("SELECT * FROM TCS_TRAFFIC_DATA WHERE DATATYPE = '"+setDataType+"' AND MINUTE_TYPE='"+setMinType+"'");

            int getRecordCount_ = 0;
            String setTrafficRecords_ = "";        
            
            while (result.next()){
                getRecordCount_++;  
                setTrafficRecords_ = setTrafficRecords_ +
                                        "<Record RadarType=\""+        
                                        result.getString(15)+"\">"+
                                        "<EquipId>"+result.getString(10)+"</EquipId>"+
                                        "<DateTime>"+DateFormat.getDateTimeInstance().format(new Date())+"</DateTime>"+
                                        "<Dir>"+result.getString(11)+"</Dir>"+
                                        "<LaneId>"+result.getString(12)+"</LaneId>"+
                                        "<Speed>"+result.getString(1)+"</Speed>"+
                                        "<Volume>"+result.getString(4)+"</Volume>"+
                                        "<Occupancy>"+result.getString(2)+"</Occupancy>"+
                                        "<Headway>"+result.getString(3)+"</Headway>"+
                                        "<Cb1>"+result.getString(5)+"</Cb1>"+
                                        "<Cb2>"+result.getString(6)+"</Cb2>"+
                                        "<Cb3>"+result.getString(7)+"</Cb3>"+
                                        "<Cb4>"+result.getString(8)+"</Cb4>"+
                                        "<Cb5>"+result.getString(9)+"</Cb5>"+
                                        "</Record>";
            }
            
             setTrafficData_= setStartAscii+strDelimiter_+
                    String.valueOf(getRecordCount_)+strDelimiter_+
              "<TCSData DataType=\""+setDataType+"\">"+
              "<Records>"+setTrafficRecords_+"</Records></TCSData>"+
                    strDelimiter_+setEndAscii;
            
            buffOutput.writeUTF(setTrafficData_);
            buffOutput.flush();
                  
            stmt.close();
            
            Console.writeLogInfo("TCS SRV: PROC => "+setMinType+" MIN TRAFFIC SENT");
            
        }catch(Exception ex){
            isError(ex, "TCS SRV: PROC => "+setMinType+" MIN TRAFFIC FAIL!");
            Global_Vars.TCS_ERROR_DETECTED = true;
            for(int x=1; x<=3; x++){
                try {
                    Thread.sleep(30000);
                    buffOutput.writeUTF(setTrafficData_);
                    buffOutput.flush();
                } catch (InterruptedException e) {
                    Console.writeLogInfo("TCS SRV: PROC => "+setMinType+" MIN TRAFFIC FAIL! RETRY..."+x);
                    Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, e);
                    if(x==3){
                        ConnectionHandler.isConnected_=true;
                    }
                }
            }
        }
        
    }
    
    
    
    private static void sendAlarm(DataOutputStream buffOutput, String setDataType) throws IOException{
         String setTrafficData_ = "";
        String setStartAscii = String.valueOf((char)0x01);
        String setEndAscii = String.valueOf((char)0x00);
        
        String setAlarmQuery = "SELECT * FROM TCS_ALARM WHERE CLEARTIME IS NULL";
        
        if (setDataType.contains("Hist")){
            setAlarmQuery = "SELECT * FROM TCS_ALARM WHERE CLEARTIME IS NOT NULL";
        }
        
        try{
            dbInstance.objInitOracleConn_.setAutoCommit(false);

            Statement stmt = dbInstance.objInitOracleConn_.createStatement();
            ResultSet result = 
            stmt.executeQuery(setAlarmQuery);

            int getRecordCount_ = 0;
            String setTrafficRecords_ = ""; 
            
            while (result.next()){
                 getRecordCount_++;
                 setTrafficRecords_ = setTrafficRecords_ +
                          "<Record>"+
                          "<AlarmId>"+result.getString(1)+"</AlarmId>"+
                          "<EquipId>"+result.getString(2)+"</EquipId>"+
                          "<AlarmCode>"+result.getString(3)+"</AlarmCode>"+
                          "<AlarmTime>"+result.getString(4)+"</AlarmTime>"+
                          "<ClearTime>"+result.getString(5)+"</ClearTime>"+
                          "</Record>";
            }
            
            setTrafficData_ = setStartAscii+strDelimiter_+
                    String.valueOf(getRecordCount_)+strDelimiter_+
              "<TCSData DataType=\"AlarmData\">"+
              "<Records>"+setTrafficRecords_+"</Records></TCSData>"+
                    strDelimiter_+setEndAscii;
            
            buffOutput.writeUTF(setTrafficData_);
            buffOutput.flush();
                  
            stmt.close();
            
            Console.writeLogInfo("TCS SRV: ALARM SENT");
            
        }catch(Exception ex){
            isError(ex, "TCS SRV: PROC => ALARM FAIL!");
            Global_Vars.TCS_ERROR_DETECTED = true;
            for(int x=1; x<=3; x++){
                try {
                    Thread.sleep(30000);
                    buffOutput.writeUTF(setTrafficData_);
                    buffOutput.flush();
                } catch (InterruptedException e) {
                    Console.writeLogInfo("TCS SRV: PROC => ALARM FAIL! RETRY..."+x);
                    Logger.getLogger(SocketMessageHandler.class.getName()).log(Level.SEVERE, null, e);
                    if(x==3){
                        ConnectionHandler.isConnected_=true;
                    }
                }
            }
        }
        
    }
    
    public static void isError(Exception ex, String errMsg)
    {
        ex.printStackTrace();
        writeLog_.error(errMsg + " " + ex.getMessage());
    }
}
