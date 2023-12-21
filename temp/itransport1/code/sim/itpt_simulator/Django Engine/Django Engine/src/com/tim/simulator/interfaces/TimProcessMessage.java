/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.interfaces;

import com.tim.simulator.utils.TiHubConstant;
import itransport.structTEMIR;
import org.apache.log4j.Logger;

/**
 *
 * @author harvy
 */
public class TimProcessMessage {
    private static Logger logger_ = Logger.getLogger(TimProcessMessage.class.getName());
	   
    public static void readMessage(final String arg1){
        new Thread(new Runnable() {
	        @Override
        public void run() {
            try {
                TimClient timClient = new TimClient();
                structTEMIR newIR = new structTEMIR();

                newIR.id = Integer.parseInt(arg1.split(";")[0].toString().trim());
                newIR.type = Byte.parseByte(arg1.split(";")[1].toString().trim());
                newIR.sdt_date = Long.parseLong(arg1.split(";")[2].toString().trim());
                newIR.edt_date = Long.parseLong(arg1.split(";")[3].toString().trim());
                newIR.dir = Byte.parseByte(arg1.split(";")[4].toString().trim());
                newIR.road_name = arg1.split(";")[5].toString().trim();
                newIR.up_point = Float.parseFloat(arg1.split(";")[6].toString().trim());
                newIR.dn_point = Float.parseFloat(arg1.split(";")[7].toString().trim());
                newIR.up_node_id = Integer.parseInt(arg1.split(";")[8].toString().trim());
                newIR.dn_node_id = Integer.parseInt(arg1.split(";")[9].toString().trim());
                newIR.up_site_id = Integer.parseInt(arg1.split(";")[10].toString().trim());
                newIR.dn_site_id = Integer.parseInt(arg1.split(";")[11].toString().trim());
                newIR.loc_type = Byte.parseByte(arg1.split(";")[12].toString().trim());
                newIR.loc_code = Byte.parseByte(arg1.split(";")[13].toString().trim());
                newIR.loc_detail = arg1.split(";")[14].toString().trim();
                newIR.veri_state = Byte.parseByte(arg1.split(";")[15].toString().trim());
                newIR.lane_blockage = arg1.split(";")[16].toString().trim();
                newIR.congt_status = Boolean.parseBoolean(arg1.split(";")[17].toString().trim());
                newIR.q_end_point = Float.parseFloat(arg1.split(";")[18].toString().trim());
                newIR.congt_sdt_date = Long.parseLong(arg1.split(";")[19].toString().trim());
                newIR.congt_edt_date = Long.parseLong(arg1.split(";")[20].toString().trim());
                newIR.time_of_removal = Long.parseLong(arg1.split(";")[21].toString().trim());
                newIR.display_link_id = Integer.parseInt(arg1.split(";")[22].toString().trim());
                newIR.nb_of_veh = Integer.parseInt(arg1.split(";")[23].toString().trim());
                newIR.important = Integer.parseInt(arg1.split(";")[24].toString().trim());      
                newIR.cause = Integer.parseInt(arg1.split(";")[25].toString().trim());   
                newIR.type_detail = Byte.parseByte(arg1.split(";")[26].toString().trim());
                timClient.DI_IR_New(newIR);	
            } catch (Exception e) {
            	e.printStackTrace();
            }
        }
      }).start();
    }
    
    public static void sendMessage(final String arg1){
        new Thread(new Runnable() {
	        @Override
            public void run() {
	         try {
                     TiHubConstant.outputDataStream.writeUTF(arg1);
            } catch (Exception e) {
            	e.printStackTrace();
            }
        }
      }).start();
    }
}
