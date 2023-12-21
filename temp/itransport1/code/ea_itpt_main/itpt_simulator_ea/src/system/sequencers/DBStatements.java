/**
 * 
 */
package system.sequencers;

import java.util.Date;

import org.omg.CORBA.portable.IDLEntity;

import system.modules.ServerImpl;

/**
 * @author harvy.torres
 *
 */
public class DBStatements {

	public static String insertRemoteControlData(String execId, String cmdId, itransportEA.RemoteCtrlData remoteData){
		String dbStatement = "INSERT INTO SIM_REMOTECTRL (EXEC_ID, COM_ID, EQUIP_ID, " +
							 "EQUIP_TYPE, CMD_CODE) VALUES ('"+execId+"','"+cmdId+"','" 
							 +remoteData.equipID+"','"+ remoteData.equipType+"','"+remoteData.cmdCode+"') ";
		return dbStatement;
	}
	
	public static String insertIRData(itransportEA.IncidentData irData){
		String dbStatment = "INSERT INTO SIM_IR_DATA (TIME,INCIDENTID,EAINCIDENTID,INCIDENTTYPE," +
				"STATE,STARTDATETIME,ENDDATETIME,CONGSTATUS,ROADNAME,DIRECTION,UPPOINT,DNPOINT,UPNODE," +
				"DNNODE,LANEBLOCKAGE,CAMERAID,CAUSE,SOURCE,SOURCEOTHER,LOCATIONTYPE,LOCATIONCODE,LOCATIONDETAIL," +
				"CONGSTARTDATETIME,CONGENDDATETIME,CONGENDPOINTKM,ACCIDENTTYPE,ACCIDENTTYPEOTHER,ROADSTATE,FATALNO," +
				"SERIOUSNO,SLIGHTNO,TIMEOFREMOVAL,DAMAGE,DANGERTYPE,DANGERTYPEOTHER,WORKPERMITNO,CONTRACTCOMPANY," +
				"SUPERVISORNAME,SUPERVISORCONTACTNO,ROADWORKTYPE,ROADWORKTYPEOTHER,VALUABLE,CLEARBYTP,CLEARTPOFFICER," +
				"UNATTENDEDVEHICLEOTHER,BREAKDOWNTYPE,BREAKDOWNTYPEOTHER,OBSTACLETYPE,OBSTACLETYPEOTHER,TRAFFICSTATE," +
				"WEATHEREVENT,WEATHERDETAIL,OPINION,VISIBILITY,COMMENTS) VALUES ('"+ ServerImpl.convertMilliseconds((new Date().getTime()))+
				"','"+irData.incidentID+"','"+irData.eaIncidentID+
				"','"+irData.incidentType+"','"+irData.state+"','"+irData.startDateTime+"','"+irData.endDateTime+
				"','"+irData.congStatus+"','"+irData.roadName+"','"+irData.direction+"','"+irData.upPoint+"','"+irData.dnPoint+
				"','"+irData.upNode+"','"+irData.dnNode+"','"+irData.laneBlockage+"','"+irData.cameraID+"','"+irData.cause+
				"','"+irData.source+"','"+irData.sourceOther+"','"+irData.locationType+"','"+irData.locationCode+
				"','"+irData.locationDetail+"','"+irData.congStartDateTime+"','"+irData.congEndDateTime+"','"+irData.congEndPointKm+
				"','"+irData.accidentType+"','"+irData.accidentTypeOther+"','"+irData.roadState+"','"+irData.fatalNo+"','"+irData.seriousNo+
				"','"+irData.slightNo+"','"+irData.timeOfRemoval+"','"+irData.damage+"','"+irData.dangerType+"','"+irData.dangerTypeOther+
				"','"+irData.workPermitNo+"','"+irData.contractCompany+"','"+irData.supervisorName+"','"+irData.supervisorContactNo+
				"','"+irData.roadWorkType+"','"+irData.roadWorkTypeOther+"','"+irData.valuable+"','"+irData.clearByTP+"','"+irData.clearTPOfficer+
				"','"+irData.unattendedVehicleOther+"','"+irData.breakDownType+"','"+irData.breakDownTypeOther+"','"+irData.obstacleType+
				"','"+irData.obstacleTypeOther+"','"+irData.trafficState+"','"+irData.weatherEvent+"','"+irData.weatherDetail+"','"+irData.opinion+
				"','"+irData.visibility+"','"+irData.comments+"')";
		return dbStatment;
	}
	
	public static String insertIRPartner(itransportEA.IncidentData irData, itransportEA.PartnerData irPartnerData){
		String dbStatement = "INSERT INTO SIM_IR_PARTNER (TIME,INCIDENTID,NOTIFYDATETIME," +
				"ARRIVALDATETIME,DEPARTDATETIME,OFFICERNAME,VEHICLENO,PARTNERDATA) VALUES ('"+ ServerImpl.convertMilliseconds((new Date().getTime()))+
				"','"+irData.incidentID+"','"+irPartnerData.notifyDateTime+"','"+
				irPartnerData.arrivalDateTime+"','"+irPartnerData.departDateTime+"','"+irPartnerData.officerName+"','"+
				irPartnerData.vehicleNo+"','"+irPartnerData.partnerType+"')";	
		return dbStatement;  
	}
	
	public static String insertIRTowing(itransportEA.IncidentData irData, itransportEA.TowingData irTowingData){
		String dbStatement = "INSERT INTO SIM_IR_TOWING (TIME,INCIDENTID,NOTIFYDATETIME,ARRIVALDATETIME,DEPARTDATETIME,OFFICERNAME," +
				"TOWEDVEHICLENO,TOWEDVEHICLECAT,TOWINGVEHICLECAT,TOWINGCOMPANY,REPORTNO,CARPARKNO,TOWINGTYPE) VALUES ('"+ ServerImpl.convertMilliseconds((new Date().getTime()))+
				"','"+irData.incidentID+"','"+
				irTowingData.notifyDateTime+"','"+irTowingData.arrivalDateTime+"','"+irTowingData.departDateTime+"','"+
				irTowingData.officerName+"','"+irTowingData.towedVehicleNo+"','"+irTowingData.towingVehicleNo+"','"+
				irTowingData.towedVehicleCat+"','"+irTowingData.towingVehicleCat+"','"+irTowingData.towingCompany+"','"+
				irTowingData.reportNo+"','"+irTowingData.carParkNo+"')";			
		return dbStatement;
	}
	
	public static String insertIROver(itransportEA.IncidentData irData){
		String dbStatement = "";
		
		return dbStatement;
	}
	
	public static String queryIDLType(IDLEntity idlType){
		String dbStatement = "Select * from "+idlType.getClass().getSimpleName();
		return dbStatement;
	}
	
	public static String queryTechAlarm(){
		String dbStatement = "Select * from SIM_TECHALARM";
		return dbStatement;
	}
	
	public static String queryHistTravelTime(){
		String dbStatement = "Select * from SIM_HIST_EA_TRAVELTIME";
		return dbStatement;
	}
	
	public static String queryIRData(){
		String dbStatement = null;
		return dbStatement;
	}
	
	
}
