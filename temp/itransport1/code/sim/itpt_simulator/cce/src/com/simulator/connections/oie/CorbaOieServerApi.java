package com.simulator.connections.oie;

import com.simulator.base.DatabaseImplement;
import itransport.OctetListHolder;
import itransport.UMH_Dup_Alarm;
import itransport.structAPCmd;
import itransport.structIPCmd;
import itransport.structSystemInfoHolder;
import itransport.oim.iw.corba.OIE_IW_InterfacePOA;
import java.sql.SQLException;
import org.apache.log4j.Logger;


public class CorbaOieServerApi extends OIE_IW_InterfacePOA{

    private static final Logger log = Logger.getLogger(CorbaOieServerApi.class.getName());
        
    @Override
    public int OC_Messenger_SendMessage(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_ReturnImageSnapshot(String string, byte[] bytes) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean OC_Get_System_Info(structSystemInfoHolder sih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean OC_Property_File(byte[] bytes) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean OC_Get_Property_File(OctetListHolder olh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean OC_Reload_Property_File() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_Duplicate_Alarm(UMH_Dup_Alarm umhda) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_AP(long l, int i, int i1, structAPCmd[] apcs, int i2, int i3, structAPCmd[] apcs1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_IP(long l, int i, structIPCmd[] ipcs, int i1) {
        try{
            DatabaseImplement db = new DatabaseImplement();
            log.debug("OC_IP starting... long l="+l+", int i="+i+", int i1="+i1);
            for(structIPCmd arg0:ipcs){
                log.debug(arg0);
                String getIP = IWDbQuery.insertIPChannel(arg0,l,i,i1);
                db.execQuery(getIP, DatabaseImplement.DBType.ORACLE);
            }
            return 0;
        }catch(SQLException ex){
            log.error("SQLException: "+ex.getStackTrace());
        }
        return 1;
    }

    @Override
    public int OC_Reply_PP_Command(int i, String string, int i1, int i2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_Reply_IP_Command(int i, int i1, String string, int i2, int i3) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_Reply_AP_Command(int i, int i1, String string, String string1, int i2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int OC_EMAS_Reply_Command(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


}
