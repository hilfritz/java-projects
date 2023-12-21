package system.database;


public class DB_Queries extends DB_Properties{

	public static String query_eqpt_code(){
		return "select distinct(EQPT_CODE) from sim_st_wsv_equipment";
	}
	
	public static String query_eqpt_status(){
		return "select distinct(eqpt_code), eqpt_typ, eqpt_status from sim_st_wsv_equipment";
	}
	
	public static Object[] query_eqpt_type(String strType) throws Exception{
		Object[] results = retrieve_results(("select distinct(EQPT_TYP) from sim_st_wsv_equipment " +
															"where EQPT_CODE='"+ strType +"'"),"EQPT_TYP");
		return results;
	}
	
	public static Object[] query_failure_class(String strType) throws Exception{
		Object[] results = retrieve_results(("select distinct(FAILURE_CLASS) from sim_st_wsv_equipment " +
															"where EQPT_CODE='"+ strType +"'"),"FAILURE_CLASS");
		return results;
	}
	
	public static Object[] query_problem_code(String strType) throws Exception{
		Object[] results = retrieve_results(("select distinct(PROBLEM_CODE) from umh_problemcode " +
															"where FAILURE_CLASS='"+ strType +"'"),"PROBLEM_CODE");
		return results;
	}
	
	public static String query_tech_alarm(){
		return "select alarm_code, equip_id, failure_class, status from sim_st_techalarm";
	}
	
	public static String query_traffic_alert(){
		return "select alert_id, equip_id, incident_type, lane_affected from sim_st_traffic_alert";
	}

//	public static String insertIRData(itransportITPMS.IncidentData irData){
//		String dbStatment = "INSERT INTO SIM_IR_DATA (TIME,INCIDENTID,EAINCIDENTID,INCIDENTTYPE," +
//				"STATE,STARTDATETIME,ENDDATETIME,CONGSTATUS,ROADNAME,DIRECTION,UPPOINT,DNPOINT,UPNODE," +
//				"DNNODE,LANEBLOCKAGE,CAMERAID,CAUSE,SOURCE,SOURCEOTHER,LOCATIONTYPE,LOCATIONCODE,LOCATIONDETAIL," +
//				"CONGSTARTDATETIME,CONGENDDATETIME,CONGENDPOINTKM,ACCIDENTTYPE,ACCIDENTTYPEOTHER,ROADSTATE,FATALNO," +
//				"SERIOUSNO,SLIGHTNO,TIMEOFREMOVAL,DAMAGE,DANGERTYPE,DANGERTYPEOTHER,WORKPERMITNO,CONTRACTCOMPANY," +
//				"SUPERVISORNAME,SUPERVISORCONTACTNO,ROADWORKTYPE,ROADWORKTYPEOTHER,VALUABLE,CLEARBYTP,CLEARTPOFFICER," +
//				"UNATTENDEDVEHICLEOTHER,BREAKDOWNTYPE,BREAKDOWNTYPEOTHER,OBSTACLETYPE,OBSTACLETYPEOTHER,TRAFFICSTATE," +
//				"WEATHEREVENT,WEATHERDETAIL,OPINION,VISIBILITY,COMMENTS) VALUES ('"+ ServerImpl.convertMilliseconds((new Date().getTime()))+
//				"','"+irData.incidentID+"','"+irData.eaIncidentID+
//				"','"+irData.incidentType+"','"+irData.state+"','"+irData.startDateTime+"','"+irData.endDateTime+
//				"','"+irData.congStatus+"','"+irData.roadName+"','"+irData.direction+"','"+irData.upPoint+"','"+irData.dnPoint+
//				"','"+irData.upNode+"','"+irData.dnNode+"','"+irData.laneBlockage+"','"+irData.cameraID+"','"+irData.cause+
//				"','"+irData.source+"','"+irData.sourceOther+"','"+irData.locationType+"','"+irData.locationCode+
//				"','"+irData.locationDetail+"','"+irData.congStartDateTime+"','"+irData.congEndDateTime+"','"+irData.congEndPointKm+
//				"','"+irData.accidentType+"','"+irData.accidentTypeOther+"','"+irData.roadState+"','"+irData.fatalNo+"','"+irData.seriousNo+
//				"','"+irData.slightNo+"','"+irData.timeOfRemoval+"','"+irData.damage+"','"+irData.dangerType+"','"+irData.dangerTypeOther+
//				"','"+irData.workPermitNo+"','"+irData.contractCompany+"','"+irData.supervisorName+"','"+irData.supervisorContactNo+
//				"','"+irData.roadWorkType+"','"+irData.roadWorkTypeOther+"','"+irData.valuable+"','"+irData.clearByTP+"','"+irData.clearTPOfficer+
//				"','"+irData.unattendedVehicleOther+"','"+irData.breakDownType+"','"+irData.breakDownTypeOther+"','"+irData.obstacleType+
//				"','"+irData.obstacleTypeOther+"','"+irData.trafficState+"','"+irData.weatherEvent+"','"+irData.weatherDetail+"','"+irData.opinion+
//				"','"+irData.visibility+"','"+irData.comments+"')";
//		return dbStatment;
//	}
	
}
