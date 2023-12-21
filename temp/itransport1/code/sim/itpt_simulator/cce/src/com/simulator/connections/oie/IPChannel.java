/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.simulator.connections.oie;

import com.simulator.base.DatabaseImplement;
import itransport.IP_Struct;
import itransport.IP_StructHelper;
import itransport.structIPCmd;
import java.sql.SQLException;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CosEventComm.Disconnected;
import org.omg.CosNotifyComm.StructuredPullSupplier;


/**
 *
 * @author qtp_alm
 */
public class IPChannel {
  
  private static boolean _ready = false;  
  
  private static StructuredPullSupplier pullSupplier = null;
  
  private static final Logger log = Logger.getLogger(IPChannel.class.getName());
  
  public static void init()
  {
    try
    {
      pullSupplier = Corba.createStructuredProxyPullSupplier();

      _ready = true;
      if (true) {
        Thread d = new Thread(new Runnable()
        {
          public void run() {
              
            DatabaseImplement db = new DatabaseImplement();
            
            while (IPChannel._ready)
              try {
                Any data = IPChannel.pullSupplier.
                        pull_structured_event().remainder_of_body;
                
                try{
                    log.info("CorbaIwIpChannel: Saving IP...");
                    
                    IP_Struct ipData = IP_StructHelper.extract(data);

                    log.debug("Glide Flag"+ipData.glideRelatedIPFlag);
                    log.debug("IR ID"+ipData.ir_id);
                    log.debug("IP ID"+ipData.ip_id);

                    for(structIPCmd eachCmd:ipData.cmd_list){
                        log.debug("Ack:"+eachCmd.ack);
                        log.debug("Cmd Id:"+eachCmd.cmd_id);
                        log.debug("Sys Id:"+eachCmd.sys_id);
                        log.debug("Eqt Type:"+eachCmd.eqt_ctrl_type);
                        log.debug("Eqt Site Id:"+eachCmd.eqt_site_id);
                        log.debug("Ope Status:"+eachCmd.eqt_ope_status);
                        log.debug("Tagging Status:"+eachCmd.eqt_tagging_status);
                        log.debug("Cmd Status:"+eachCmd.cmd_status);
                        log.debug("Cmd Para List:"+eachCmd.cmd_parameter_list);
                        String getIP = IWDbQuery.insertIPChannel(
                                eachCmd,ipData.ir_id,ipData.ip_id,
                                ipData.glideRelatedIPFlag);
                        db.execQuery(getIP, DatabaseImplement.DBType.ORACLE);
                    }
                    
                    log.info("CorbaIwIpChannel: Executing IP... ");
                    CorbaOieClientApi getClient = new CorbaOieClientApi();
                    getClient.CO_Activate_IP_Thread(ipData);
                    log.info("CorbaIwIpChannel: Executing IP... Completed!");

                    log.info("CorbaIwIpChannel: Saving IP... Completed!");
                }catch(SQLException e){
                    log.error("SQLException: Saving IP... Failed!"+
                            e.getStackTrace());
                }
              } catch (Disconnected e) {
                  log.error("Disconnected: Error in handling of data from "
                          + "pullSupplier"+e.getStackTrace());
              }
          }
        });
        d.start();
      }
    } catch (Exception e) {
        disconnect();
        log.error("Error in createStructuredProxyPullSupplier", e);
    }
  }

  public static void disconnect() {
    Corba.cleanup(pullSupplier);
  }
  
}
