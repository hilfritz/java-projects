/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.interfaces;

import com.tim.simulator.visibroker.TiHubCommonCorba;
import itransport.OctetListHolder;
import itransport.SysInfoHolder;
import itransport.structIPCmd;
import itransport.structTEMIR;
import java.lang.reflect.Field;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;

/**
 *
 * @author harvy.torres
 */
public class TimClient {

    private static final Logger log = Logger.getLogger(TimClient.class);
    
    public boolean DI_AppUpgrade(String string, byte[] bytes) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public boolean DI_Get_PptyFile(String string, OctetListHolder olh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    public boolean DI_Get_System_Info(short s, SysInfoHolder sih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    public boolean DI_Reload_Property_File(String string, byte[] bytes) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    public boolean DI_Need_IP(boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    public int DI_IP_Manual(boolean manual, int irID) {
        try{
            log.info("start DI_IP_Manual:" + manual + "," + irID);
            int ret = TiHubCommonCorba.getTEMServer().DI_IP_Manual(manual, irID);
            log.info("end DI_IP_Manual:" + manual + "," + irID);
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_Ping() {
        try{
            boolean ret = TiHubCommonCorba.getTEMServer().DI_Ping();
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
        
    }

    
    public boolean DI_Activated_IP(int ir_id, int ap_id, long activated_date, structIPCmd[] ap_list) {
        try{
            log.info("start DI_Activated_IP:" + ir_id + "," + ap_id);
            boolean ret = TiHubCommonCorba.getTEMServer().DI_Activated_IP(ir_id, ap_id, activated_date, ap_list);
            log.info("end DI_Activated_IP:" + ir_id + "," + ap_id);
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_IRList_Update(structTEMIR[] temirs) {
        try{
            log.info("start DI_IRList_Update:" + temirs.length);
            boolean ret = TiHubCommonCorba.getTEMServer().DI_IRList_Update(temirs);
            log.info("end DI_IRList_Update");
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_IRList_New(structTEMIR[] temirs) {
        try{
            log.info("start DI_IRList_New size:" + temirs.length);
            boolean ret = TiHubCommonCorba.getTEMServer().DI_IRList_New(temirs);
            log.info("end DI_IRList_New");
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_IR_Finish(int id) {
        try {
            log.info("start DI_IR_Finish:" + id);
            boolean ret = TiHubCommonCorba.getTEMServer().DI_IR_Finish(id);
            log.info("end DI_IR_Finish:" + id);
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_IR_Update(structTEMIR temir) {
        try{
            log.info("start DI_IR_Update:" + temir.id);
            GetDataInformation(temir);
            boolean ret = TiHubCommonCorba.getTEMServer().DI_IR_Update(temir);
            log.info("end DI_IR_Update:" + temir.id);
            return ret;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_IR_New(structTEMIR newIR) {
        try{
            log.info("start DI_IR_New:" + newIR.id);
            log.info("TEM Server:" + TiHubCommonCorba.getTEMServer());
            GetDataInformation(newIR);
            TiHubCommonCorba.getTEMServer().DI_IR_New(newIR);
            log.info("end DI_IR_New:" + newIR.id);
            return true;
        }catch(Exception ex){
            ex.printStackTrace();
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    
    public boolean DI_GLIDE_DS(long l, String string, int[] ints, int[] ints1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    public static String GetDataInformation(IDLEntity arg0) throws Exception{
	    Class<? extends IDLEntity> cls = arg0.getClass();

	    String getFieldData = "";
	    		
	    for (Field mt : arg0.getClass().getDeclaredFields()) {
	    	try {
	    		cls.getDeclaredField(mt.getName()).setAccessible(true);
  				
	            if ((mt.getName() != "_printMap") && (mt.getName() != "_cmpMap")){
	            	if("".equals(getFieldData)){
	            		getFieldData = mt.getName() + " = " + cls.getDeclaredField(mt.getName()).get(arg0);
	            	}else{
	            		getFieldData = getFieldData + "/" + mt.getName() + " = " + cls.getDeclaredField(mt.getName()).get(arg0);
	            	}
                        log.info(mt.getName() + "=" + cls.getDeclaredField(mt.getName()).get(arg0));
	            }
	        } catch (Exception ex) {
	        	log.info("Error in DataFields " + ex.getMessage());
	        }
	    }
	    
	    return getFieldData;
    }
    
        
    public static String GetAllDataInformation(IDLEntity[] arg1) throws Exception {
	      
        String getFieldData = "";

        for (IDLEntity arg0 : arg1) {
            Class<? extends IDLEntity> cls = arg0.getClass();

            if(!"".equals(getFieldData)){
                    getFieldData = getFieldData + ",";
            }

            for (Field mt : arg0.getClass().getDeclaredFields()) {
                    try {
                            cls.getDeclaredField(mt.getName()).setAccessible(true);
                            if ((mt.getName() != "_printMap") && (mt.getName() != "_cmpMap")){
                                    if("".equals(getFieldData)){
                                            getFieldData = mt.getName() + " = " + cls.getDeclaredField(mt.getName()).get(arg0);
                                    }else{
                                            getFieldData = getFieldData + " / " + mt.getName() + " = " + cls.getDeclaredField(mt.getName()).get(arg0);
                                    }
                                    log.info(mt.getName() + "=" + cls.getDeclaredField(mt.getName()).get(arg0));
                            }
                    } catch (Exception ex) {
                            log.info("Error in DataFields " + ex.getMessage());
                    }
          }

        }

        return getFieldData;
    }
}
