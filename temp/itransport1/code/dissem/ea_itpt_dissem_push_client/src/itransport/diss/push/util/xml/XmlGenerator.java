package itransport.diss.push.util.xml;

import itransport.diss.push.stub.DissemWsStub.ERPRate;
import itransport.diss.push.stub.DissemWsStub.ERPTimeRange;
import itransport.diss.push.stub.DissemWsStub.ERPZone;
import itransport.diss.push.stub.DissemWsStub.EaTravelTime;
import itransport.diss.push.stub.DissemWsStub.EwaySegTravelTime;
import itransport.diss.push.stub.DissemWsStub.EwayTravelTime;
import itransport.diss.push.stub.DissemWsStub.Incident;
import itransport.diss.push.stub.DissemWsStub.Pgs;
import itransport.diss.push.stub.DissemWsStub.RoadOpening;
import itransport.diss.push.stub.DissemWsStub.TechnicalAlarm;
import itransport.diss.push.stub.DissemWsStub.TrafficDataTime;
import itransport.diss.push.stub.DissemWsStub.VMSMsg;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class XmlGenerator {
	private static final String	XML_HEADER	= "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";

	private static String getXmlStartTag(String attributeName) {
		return "<" + attributeName + ">";
	}

	private static String getXmlStartTagWithNewLine(String attributeName) {
		return getXmlStartTag(attributeName) + "\n";
	}

	private static String getXmlEndTag(String attributeName) {
		return "</" + attributeName + ">\n";
	}

	private static String getXmlTagWithValue(String attributeName, String value) {
		return getXmlStartTag(attributeName) + value + getXmlEndTag(attributeName);
	}
	
	//This method will return empty string if Link ID is zero
	private static String convertZeroLinkIdToEmptyString(int linkID) {
		return linkID == 0 ? "" : "" + linkID;
	}

	public static InputStream convertToIncidentXmlStream(Incident[] incidents) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("IncidentsInfo"));
		for (Incident incident : incidents) {
			buffer.append(getXmlStartTagWithNewLine("Incident"));

			buffer.append(getXmlTagWithValue("StartXCoor", "" + incident.getStartXCoor()));
			buffer.append(getXmlTagWithValue("StartYCoor", "" + incident.getStartYCoor()));
			buffer.append(getXmlTagWithValue("DLinkID", "" + incident.getDownLinkId()));
			buffer.append(getXmlTagWithValue("EndXCoor", "" + incident.getEndXCoor()));
			buffer.append(getXmlTagWithValue("EndYCoor", "" + incident.getEndYCoor()));
			buffer.append(getXmlTagWithValue("ULinkID", "" + incident.getUpLinkId()));
			buffer.append(getXmlTagWithValue("Type", "" + incident.getType()));
			buffer.append(getXmlTagWithValue("RoadName", incident.getRoadName()));
			buffer.append(getXmlTagWithValue("Message", incident.getMsg()));

			buffer.append(getXmlEndTag("Incident"));
		}
		buffer.append(getXmlEndTag("IncidentsInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToVMSXmlStream(VMSMsg[] vmsMsgs) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("VMSInfo"));
		for (VMSMsg vmsMsg : vmsMsgs) {
			buffer.append(getXmlStartTagWithNewLine("VMSmsg"));

			buffer.append(getXmlTagWithValue("Date", vmsMsg.getDate()));
			buffer.append(getXmlTagWithValue("EquipmentID", vmsMsg.getEquipID()));
			buffer.append(getXmlTagWithValue("LinkID", "" + convertZeroLinkIdToEmptyString(vmsMsg.getLinkId())));
			buffer.append(getXmlTagWithValue("Attribute", vmsMsg.getAttribute()));
			buffer.append(getXmlTagWithValue("Message", vmsMsg.getMsg()));

			buffer.append(getXmlEndTag("VMSmsg"));
		}
		buffer.append(getXmlEndTag("VMSInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToTechnicalAlarmXmlStream(TechnicalAlarm[] technicalAlarms) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("AlarmInfo"));
		for (TechnicalAlarm technicalAlarm : technicalAlarms) {
			buffer.append(getXmlStartTagWithNewLine("TAlarm"));

			buffer.append(getXmlTagWithValue("AlarmID", technicalAlarm.getAlarmID()));
			buffer.append(getXmlTagWithValue("NodeID", "" + technicalAlarm.getNodeID()));
			buffer.append(getXmlTagWithValue("JunctionName", "" + technicalAlarm.getJunctionName()));
			buffer.append(getXmlTagWithValue("XCoor", "" + technicalAlarm.getXCoor()));
			buffer.append(getXmlTagWithValue("YCoor", "" + technicalAlarm.getYCoor()));
			buffer.append(getXmlTagWithValue("StartDate", technicalAlarm.getStartDate()));
			buffer.append(getXmlTagWithValue("EndDate", technicalAlarm.getEndDate()));
			buffer.append(getXmlTagWithValue("Type", "" + technicalAlarm.getType()));
			buffer.append(getXmlTagWithValue("Message", technicalAlarm.getMsg()));

			buffer.append(getXmlEndTag("TAlarm"));
		}
		buffer.append(getXmlEndTag("AlarmInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToTravelTimeXmlStream(EwayTravelTime[] travelTimes) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("TravelTimeInfo"));
		for (EwayTravelTime travelTime : travelTimes) {
			buffer.append(getXmlStartTagWithNewLine("EwayTT"));

			buffer.append(getXmlTagWithValue("Name", travelTime.getEwayName()));
			buffer.append(getXmlTagWithValue("Dir", "" + travelTime.getDir()));
			buffer.append(getXmlTagWithValue("FarEndPt", travelTime.getFarEndPoint()));

			for (EwaySegTravelTime segTravelTime : travelTime.getSegTravelTimeList()) {
				buffer.append(getXmlStartTagWithNewLine("SegTT"));

				buffer.append(getXmlTagWithValue("StartPt", segTravelTime.getStartPoint()));
				buffer.append(getXmlTagWithValue("EndPt", segTravelTime.getEndPoint()));
				buffer.append(getXmlTagWithValue("TravelTime", "" + segTravelTime.getTravelTime()));

				buffer.append(getXmlEndTag("SegTT"));
			}
			buffer.append(getXmlEndTag("EwayTT"));
		}
		buffer.append(getXmlEndTag("TravelTimeInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToTravelTimeEaXmlStream(EaTravelTime[] travelTimes) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("TravelTimeEaInfo"));
		for (EaTravelTime travelTime : travelTimes) {
			buffer.append(getXmlStartTagWithNewLine("LinkEaTT"));

			buffer.append(getXmlTagWithValue("Origin", travelTime.getOrigin()));
			buffer.append(getXmlTagWithValue("Destination", travelTime.getDestination()));
			buffer.append(getXmlTagWithValue("TravelTime", "" + travelTime.getTravelTime()));

			buffer.append(getXmlEndTag("LinkEaTT"));
		}
		buffer.append(getXmlEndTag("TravelTimeEaInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToERPRateXmlStream(ERPRate[] erpRates) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("ERPInfo"));
		for (ERPRate erpRate : erpRates) {
			buffer.append(getXmlStartTagWithNewLine("ERPRate"));

			buffer.append(getXmlTagWithValue("VCCType", erpRate.getVccType()));
			buffer.append(getXmlTagWithValue("DayType", erpRate.getDayType()));
			buffer.append(getXmlTagWithValue("EffectiveDate", erpRate.getEffectiveDate()));

			for (ERPTimeRange erpTimeRange : erpRate.getErpTimeRanges()) {

				buffer.append(getXmlTagWithValue("StartTime", erpTimeRange.getStartTime()));
				buffer.append(getXmlTagWithValue("EndTime", erpTimeRange.getEndTime()));

				buffer.append(getXmlStartTagWithNewLine("ZoneData"));
				for (ERPZone erpZone : erpTimeRange.getErpZones()) {
					buffer.append(getXmlTagWithValue("ZoneID", erpZone.getZoneID()));
					buffer.append(getXmlTagWithValue("ChargeAmt", "" + erpZone.getChargeAmt()));
				}
				buffer.append(getXmlEndTag("ZoneData"));
			}
			buffer.append(getXmlEndTag("ERPRate"));
		}
		buffer.append(getXmlEndTag("ERPInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToRoadOpeningXmlStream(RoadOpening[] roadOpenings) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("RoadInfo"));
		for (RoadOpening roadOpening : roadOpenings) {
			buffer.append(getXmlStartTagWithNewLine("ROpening"));

			buffer.append(getXmlTagWithValue("RoadID", roadOpening.getId()));
			buffer.append(getXmlTagWithValue("Type", roadOpening.getType()));
			buffer.append(getXmlTagWithValue("StartDate", roadOpening.getStartDate()));
			buffer.append(getXmlTagWithValue("EndDate", roadOpening.getEndDate()));
			buffer.append(getXmlTagWithValue("SvcDept", roadOpening.getSvcDeptName()));
			buffer.append(getXmlTagWithValue("RoadName", roadOpening.getRoadname()));
			buffer.append(getXmlTagWithValue("LaneClosure", roadOpening.getLaneClosure()));
			buffer.append(getXmlTagWithValue("Other", roadOpening.getRoTelNbr()));

			buffer.append(getXmlEndTag("ROpening"));
		}
		buffer.append(getXmlEndTag("RoadInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToPlannedRoadOpeningXmlStream(RoadOpening[] roadOpenings) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("RoadInfo"));
		for (RoadOpening roadOpening : roadOpenings) {
			buffer.append(getXmlStartTagWithNewLine("PROpening"));

			buffer.append(getXmlTagWithValue("RoadID", roadOpening.getId()));
			buffer.append(getXmlTagWithValue("Type", roadOpening.getType()));
			buffer.append(getXmlTagWithValue("StartDate", roadOpening.getStartDate()));
			buffer.append(getXmlTagWithValue("EndDate", roadOpening.getEndDate()));
			buffer.append(getXmlTagWithValue("SvcDept", roadOpening.getSvcDeptName()));
			buffer.append(getXmlTagWithValue("RoadName", roadOpening.getRoadname()));
			buffer.append(getXmlTagWithValue("LaneClosure", roadOpening.getLaneClosure()));
			buffer.append(getXmlTagWithValue("Other", roadOpening.getPRTelNbr()));

			buffer.append(getXmlEndTag("PROpening"));
		}
		buffer.append(getXmlEndTag("RoadInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToTrafficDataTimeXmlStream(TrafficDataTime trafficDataTime) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("TDataTime"));
		if (trafficDataTime != null) {
			buffer.append(getXmlTagWithValue("Date", trafficDataTime.getDate()));
		}
		buffer.append(getXmlEndTag("TDataTime"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}

	public static InputStream convertToPgsXmlStream(Pgs[] pgs) {
		StringBuilder buffer = new StringBuilder(5000);
		buffer.append(XML_HEADER);

		buffer.append(getXmlStartTagWithNewLine("PGSInfo"));

		if (pgs.length > 0) {
			buffer.append(getXmlTagWithValue("Timestamp", pgs[0].getTimestamp()));
		}

		for (Pgs pg : pgs) {
			buffer.append(getXmlStartTagWithNewLine("PGSData"));

			buffer.append(getXmlTagWithValue("Area_ID", pg.getAreaId()));
			buffer.append(getXmlTagWithValue("CMS_ID", "" + pg.getCmsId()));
			buffer.append(getXmlTagWithValue("Development", pg.getDevelopment()));
			buffer.append(getXmlTagWithValue("Lots", "" + pg.getLots()));

			buffer.append(getXmlEndTag("PGSData"));
		}
		buffer.append(getXmlEndTag("PGSInfo"));

		return new ByteArrayInputStream(buffer.toString().getBytes());
	}
}
