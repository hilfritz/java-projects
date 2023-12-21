package itransport.oim.oie.tests.corba;

import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.STProperties;
import itransport.utils.PropertiesUtil;
import itransportITPMS.EquipStatusData;
import itransportITPMS.ITPMS_itransport_Interface;
import itransportITPMS.ITPMS_itransport_InterfaceHelper;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.PlantReadingData;

import java.util.Properties;

import junit.framework.TestCase;

import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;

public class Test_CorbaClientST extends TestCase {
    
    private ITPMS_itransport_Interface intf = null;
    private int sessionID = -1;
    
    @Override
    public void setUp() throws Exception {
        super.setUp();
        STProperties
                .loadSTProperties("C:/Projects/itransport/dev/itpt_main/itpt_oim_intf_st/target/generated-package/data-dev-steria/stintf.properties");
        
        // Init ORB
        final Properties props = System.getProperties();
        props.put(Constant.ORB_INIT_REF, STProperties.getSTORBInitRef());
        props.putAll(PropertiesUtil.getVbrokerProperties());
        
        System.setProperties(props);
        String[] args = new String[0]; // to make ORB.init() happy
        ORB orb = ORB.init(args, null);
        
        // NAming Context
        org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
        org.omg.CosNaming.NamingContextExt context = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
        
        // Get ST interface OIE server
        String fullname = STProperties.getNamingContext();
        NameComponent[] ns_fullname = context.to_name(fullname);
        
        obj = context.resolve(ns_fullname);
        
        intf = ITPMS_itransport_InterfaceHelper.narrow(obj);
        
        sessionID = intf.ST_ITPT_Login("fct", "fct", 0l, 0l);
        
    }
    
    @Override
    public void tearDown() throws Exception {
    }
    
    public Any anyString(String s) {
        Any any = ORB.init().create_any();
        any.insert_string(s);
        return any;
    }
    
    public Any anyFloat(float f) {
        Any any = ORB.init().create_any();
        any.insert_float(f);
        return any;
    }
    
    public EquipStatusData status(String eqtClass, String eqtId, String statusCode, String statusVal) {
        EquipStatusData status = new EquipStatusData(System.currentTimeMillis(), eqtClass, eqtId, statusCode,
                anyString(statusVal));
        return status;
        
    }
    
    public PlantReadingData reading(String eqtClass, String eqtId, String readingCode, float readingVal) {
        PlantReadingData reading = new PlantReadingData(eqtClass, eqtId, System.currentTimeMillis(), readingCode,
                anyFloat(readingVal));
        return reading;
        
    }
    
    public void test_ST_ITPT_Equip_Status() throws InvalidSessionIdException {
        // assertEquals(Constant.SUCCESS,
        // intf.ST_ITPT_Equip_Status(sessionID, "FAF", status("FAF", "FAF_00_00001", "FAN-STATE", "1")));
        // assertEquals(Constant.SUCCESS,
        // intf.ST_ITPT_Equip_Status(sessionID, "FAF", status("FAF", "FAF_00_00001", "PWR-STATE", "1")));
        
        assertEquals(Constant.SUCCESS,
                intf.ST_ITPT_Equip_Status(sessionID, "JFNG", status("JFNG", "JFNG_00_00001", "DIRECTION", "00000010")));
        
    }
    
    public void test_ST_ITPT_Plant_Reading() throws InvalidSessionIdException {
        // assertEquals(Constant.SUCCESS,
        // intf.ST_ITPT_Equip_Status(sessionID, "FAF", status("FAF", "FAF_00_00001", "FAN-STATE", "1")));
        // assertEquals(Constant.SUCCESS,
        // intf.ST_ITPT_Equip_Status(sessionID, "FAF", status("FAF", "FAF_00_00001", "PWR-STATE", "1")));
        
        assertEquals(Constant.SUCCESS,
                intf.ST_ITPT_Plant_Reading(sessionID, reading("AMS", "AMS_00_00001", "VEL-READING", -14.9f)));
        
    }
}
