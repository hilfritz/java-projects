import itransport.IR_Main;
import itransport.oim.intf.kpe.GeoInfo.GeoInfo;

import org.apache.log4j.Logger;

public class GeoInfoTest {
    private final static Logger log = Logger.getLogger(GeoInfoTest.class);
    
    public static String server;
    
    public static void main(String[] args) {
        server = args[0];
        log.info("Test on server : " + server);
        new TestThread().start();
        new TestThread().start();
        
    }
    
    public static class TestThread extends Thread {
        
        @Override
        public void run() {
            GeoInfo geoinfo = new GeoInfo(server, 5151, "gisdbo", "gisdbo");
            while (true) {
                IR_Main irMain = new IR_Main();
                irMain.ROAD_NAME = "KPE";
                irMain.LOC_DETAIL = "";
                irMain.DIR = 2;
                irMain.UP_POINT = 11.4f;
                irMain.DN_POINT = 11.4f;
                irMain.CONGT_STATUS = 0;
                irMain.Q_END_POINT = 0.0f;
                
                geoinfo.calculateGeoInfo(irMain);
                
                log.info(irMain);
            }
        }
        
    }
}
