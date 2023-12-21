package itransport.oim.intf.simints.corba.servant;

import ITransportKPE.AuthenticationFailedException;
import ITransportKPE.ITransport_KPE_InterfacePOA;
import ITransportKPE.IncidentData;
import ITransportKPE.InvalidSessionIdException;
import ITransportKPE.LabelData;
import ITransportKPE.TrafficData;
import ITransportKPE.TravelTimeData;

public class CorbaServantKPE extends ITransport_KPE_InterfacePOA {
    
    @Override
    public short updateLabels(int sessionID, short lableCategory, LabelData[] labelData)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short ackRecommendedAction(int sessionID, int incidentID, int inferencePlanID, boolean actionTaken)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendRecommendedAction(int sessionID, int incidentID, int inferencePlanID, String recommendedAction)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendPastTrafficData(int sessionID, long dateTime, TrafficData[] trafficData)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendCameraStatus(int sessionID, String cameraID, boolean status) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendBarriersStatus(int sessionID, String barriersID, int status) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendSignBoardStatus(int sessionID, String equipmentID, boolean status)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendSignBoardDisplay(int sessionID, String equipmentID, String bitmapDisplay, String textDisplay)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendTravelTimeData(int sessionID, long dateTime, TravelTimeData[] travelTimeData)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendTrafficData(int sessionID, long dateTime, TrafficData[] trafficData)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short sendIncidentData(int sessionID, IncidentData incidentData) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public void logout(int sessionID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        
    }
    
    @Override
    public int login(String userName, String password) throws AuthenticationFailedException {
        // TODO Auto-generated method stub
        return 2312;
    }
    
}
