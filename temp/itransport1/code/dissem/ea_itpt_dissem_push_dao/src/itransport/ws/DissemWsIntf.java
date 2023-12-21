package itransport.ws;

import itransport.diss.data.ERPRate;
import itransport.diss.data.EaTravelTime;
import itransport.diss.data.EwayTravelTime;
import itransport.diss.data.FullGraphicVMSMsg;
import itransport.diss.data.Incident;
import itransport.diss.data.Pgs;
import itransport.diss.data.RoadOpening;
import itransport.diss.data.TechnicalAlarm;
import itransport.diss.data.TrafficDataTime;
import itransport.diss.data.VMSMsg;

/*
 * Interface for Dissem PUSH web service
 */
public interface DissemWsIntf {

	public Incident[] getIncident(String username, String password);

	public FileWrapper getTrafficData(String username, String password);

	public TrafficDataTime getTrafficDataTime(String username, String password);

	public FileWrapper getTrafficDataVol(String username, String password);

	public FileWrapper getTrafficDataSpd(String username, String password);

	public VMSMsg[] getVMSMsgs(String username, String password);
	
	public FileWrapper getFullGraphicVMSMsgs(String eqtid, String username, String password);		//WangDa

	public TechnicalAlarm[] getTechnicalAlarms(String username, String password);

	public EwayTravelTime[] getTravelTimes(String username, String password);

	public RoadOpening[] getRoadOpenings(String username, String password);

	public RoadOpening[] getPlannedRoadOpenings(String username, String password);

	public ERPRate[] getErpRates(String username, String password);

	public FileWrapper getStaticFiles(String filename, String username, String password);

	public FileWrapper getStaticImages(String imagename, String username, String password);

	public void triggerStaticFileUpdate(String filename, String username, String password);

	public void triggerPush(String trafficData, String username, String password);

	public String[] verifyLogin(String username, String password);

	public Pgs[] getPgs(String username, String password);

	public void keepAlive(String username, String password);

	public EaTravelTime[] getEaTravelTimes(String username, String password);
	
	public FileWrapper getTrafficDataSpdBand(String username, String password);
}
