package com.tim.simulator.visibroker;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to implement TEM_DEM interface.</p>

 * @version 1.0
 */

import com.tim.simulator.interfaces.TimProcessMessage;
import itransport.structIPCmd;
import itransport.tim.dem.corba.TEM_DEMPOA;
import java.lang.reflect.Field;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;

public class TEM_DEMImpl extends TEM_DEMPOA {
	private static final Logger log = Logger.getLogger(TEM_DEMImpl.class);
	
	/** implement IDL ID_IP() method */
    @Override
    public boolean ID_IP(final int irId, final int ipId, final long genDate, final structIPCmd[] ipList,
			final int glideRelatedIPFlag) {
        try {
//                log.info("ID_IR: " + irId);
//
//                log.info("ID_IP: " + ipId);
//
//                log.info("GEN_DATE: " + genDate);
//
//                log.info("Starting IP Reading");
//
//                GetAllDataInformation(ipList);
//
//                log.info("Ending IP Reading");
//
//                log.info("Glide Related IP Flag: " + glideRelatedIPFlag);
            
            String getFieldData = "";

            for (IDLEntity arg0 : ipList) {
                Class<? extends IDLEntity> cls = arg0.getClass();

                if(!"".equals(getFieldData)){
                        getFieldData = getFieldData + ",";
                }

                for (Field mt : arg0.getClass().getDeclaredFields()) {
                    try {
                        cls.getDeclaredField(mt.getName()).setAccessible(true);
                        if ((mt.getName() != "_printMap") && (mt.getName() != "_cmpMap")){
                            if("".equals(getFieldData)){
    //      						getFieldData = mt.getName() + " = " + cls.getDeclaredField(mt.getName()).get(arg0);
                                    getFieldData = (String) cls.getDeclaredField(mt.getName()).get(arg0);
                            }else{
                                    getFieldData = getFieldData + "/" + cls.getDeclaredField(mt.getName()).get(arg0);
                            }
    //                                        log.info(mt.getName() + "=" + cls.getDeclaredField(mt.getName()).get(arg0));
                        }
                    } catch (Exception ex) {
                            log.info("Error in DataFields " + ex.getMessage());
                    }
                }   
              log.info(irId+":"+ipId+":"+genDate+":"+glideRelatedIPFlag+":"+getFieldData);
              TimProcessMessage.sendMessage(irId+":"+ipId+":"+genDate+":"+glideRelatedIPFlag+":"+getFieldData);
              getFieldData="";
            }

        } catch (final Exception cf) {
            log.error(cf);
        }
        return true;
    }

    public boolean ID_Ping() {
        log.info("Received ID_Ping");
            return true;
    }
        
}