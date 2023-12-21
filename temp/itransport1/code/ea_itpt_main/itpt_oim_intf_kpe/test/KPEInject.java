import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Random;

import org.apache.log4j.Logger;

import ITransportKPE.ITransport_KPE_Interface;
import ITransportKPE.ITransport_KPE_InterfaceHelper;
import ITransportKPE.IncidentData;
import ITransportKPE.TrafficData;
import ITransportKPE.TravelTimeData;

public class KPEInject {
    
    private final static Logger log = Logger.getLogger(KPEInject.class);
    
    static ITransport_KPE_Interface intf = null;
    static int sessionId = 1;
    static Random rand = new Random();
    
    public static void main(String[] args) throws Exception {
        // Initialize the ORB.
        org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(new String[0], null);
        
        String name = "C:/Temp/itransportkpeintf.ior";
        BufferedReader input = new BufferedReader(new FileReader(name));
        String iorStr = input.readLine();
        input.close();
        
        org.omg.CORBA.Object narrowObject = orb.string_to_object(iorStr);
        
        intf = ITransport_KPE_InterfaceHelper.narrow(narrowObject);
        
        sessionId = intf.login("kpeitpms", "kpett0103cet");
        log.info("Logged in with session id = " + sessionId);
        
        new TestTravelTimeThread().start();
        new TestTravelTimeThread().start();
        
        new TestOthersThread().start();
        new TestOthersThread().start();
        
        new TestTrafficDataThread().start();
        new TestTrafficDataThread().start();
        new TestIncidentThread().start();
        new TestIncidentThread().start();
    }
    
    public static class TestTravelTimeThread extends Thread {
        
        @Override
        public void run() {
            while (true) {
                try {
                    TravelTimeData[] data = new TravelTimeData[1];
                    data[0] = new TravelTimeData();
                    data[0].destination = "LENTOR";
                    data[0].origin = "SRF";
                    data[0].travelTime = 10;
                    
                } catch (Exception e) {
                    log.error("Error occured ! ", e);
                    return;
                }
            }
        }
    }
    
    public static class TestTrafficDataThread extends Thread {
        
        @Override
        public void run() {
            while (true) {
                try {
                    TrafficData[] trafficData = new TrafficData[rand.nextInt(500)];
                    for (int i = 0; i < trafficData.length; i++) {
                        trafficData[i] = new TrafficData();
                        trafficData[i].averageSpeed = (short) rand.nextInt(100);
                        trafficData[i].averageOccupancy = (short) rand.nextInt(3);
                        trafficData[i].averageHeadway = (short) rand.nextInt(300);
                        trafficData[i].totalVolume = (short) rand.nextInt(50);
                        trafficData[i].class1Volume = (short) rand.nextInt(10);
                        trafficData[i].class2Volume = (short) rand.nextInt(10);
                        trafficData[i].class3Volume = (short) rand.nextInt(10);
                        trafficData[i].class4Volume = (short) rand.nextInt(10);
                        trafficData[i].class5Volume = (short) rand.nextInt(10);
                        trafficData[i].equipmentID = "AIDC_0001";
                    }
                    intf.sendTrafficData(sessionId, System.currentTimeMillis(), trafficData);
                } catch (Exception e) {
                    log.error("Error occured ! ", e);
                    return;
                }
            }
        }
    }
    
    public static class TestOthersThread extends Thread {
        
        @Override
        public void run() {
            while (true) {
                try {
                    intf.sendBarriersStatus(sessionId, "BAR_RQ11", 0);
                    
                    intf.sendCameraStatus(sessionId, "AIDC_0209", true);
                    
                    intf.sendSignBoardDisplay(sessionId, "TID_0005", "39", "");
                    
                    intf.sendSignBoardStatus(sessionId, "TID_0005", true);
                    
                } catch (Exception e) {
                    log.error("Error occured ! ", e);
                    return;
                }
            }
        }
    }
    
    public static class TestIncidentThread extends Thread {
        
        @Override
        public void run() {
            while (true) {
                
                try {
                    long start = System.currentTimeMillis();
                    IncidentData id = new IncidentData();
                    id.incidentID = rand.nextInt(999999);
                    id.accidentType = 3;
                    id.startDateTime = 1329105480000l;
                    id.endDateTime = 0;
                    id.congStatus = false;
                    id.roadName = "KPE";
                    id.direction = 2;
                    id.upPoint = 11.4f;
                    id.dnPoint = 11.4f;
                    id.upLinkID = 0;
                    id.dnLinkID = 0;
                    id.upNodeID = 0;
                    id.dnNodeID = 0;
                    id.upNodeDesc = "";
                    id.dnNodeDesc = "";
                    id.distToUpNode = 0;
                    id.laneBlockage = "29999999111";
                    id.cameraID = "Not Available";
                    id.cause = 0;
                    id.causeSource = 0;
                    id.source = -9;
                    id.sourceOther = "";
                    id.locationType = 1;
                    id.locationCode = 0;
                    id.locationDetail = "";
                    id.status = 1;
                    id.partner = new ITransportKPE.PartnerData[0];
                    id.towing = new ITransportKPE.TowingData[0];
                    id.timeToShoulder = 0;
                    id.congStartDateTime = 0;
                    id.congEndDateTime = 0;
                    id.congEndPointKm = 0.0f;
                    id.accidentType = 0;
                    id.accidentTypeOther = "";
                    id.roadState = 0;
                    id.fatalNo = 0;
                    id.seriousNo = 0;
                    id.slightNo = 0;
                    id.timeOfRemoval = 0;
                    id.damage = "";
                    id.dangerType = 2;
                    id.dangerTypeOther = "";
                    id.workPermitNo = "";
                    id.contractCompany = "";
                    id.supervisorName = "";
                    id.supervisorContactNo = "";
                    id.roadWorkType = 0;
                    id.roadWorkTypeOther = "";
                    id.valuable = "";
                    id.clearByTP = false;
                    id.clearTPOfficer = "";
                    id.unattendedVehicleOther = "";
                    id.breakDownType = 4;
                    id.breakDownTypeOther = "";
                    id.obstacleType = 0;
                    id.obstacleTypeOther = "";
                    id.trafficState = 0;
                    id.weatherEvent = 0;
                    id.weatherDetail = 0;
                    id.opinion = 0;
                    id.visibility = 0;
                    id.plantFailureType = 0;
                    id.comments = "";
                    
                    intf.sendIncidentData(sessionId, id);
                    log.info("IncidentData sent in " + (System.currentTimeMillis() - start) + "ms");
                } catch (Exception e) {
                    log.error("Error occured ! ", e);
                    return;
                }
            }
        }
    }
}