<%--**************************************************************--%>
<%--dissemTTxml.jsp--%>
<%--------------------------------------------------------------------%>
<%--Process user request for NEA Ambient PSI data Information--%>
<%--------------------------------------------------------------------%>
<%--Author:Phang Tian He--%>
<%--Version:1.0.0--%>
<%--CreatedDate:15/06/2017--%>
<%--**************************************************************--%>

<%@pageimport="java.io.*,java.lang.*,java.util.*,java.sql.*,java.text.SimpleDateFormat"
import="itransport.tim.diss.mysqlbean.*"
%>
<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<NEAAmbientPSIDataList>
<%
try
{
	//ConnecttoDB
	sqlSvc.connect();

	//RetrievedatafromDB
	int daysToFirstData = 5;
	int numberOfDays = 5;
	List dataList = sqlSvc.retrieveNEAAmbientPSIByDays(daysToFirstData,numberOfDays);
	
	SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

	if(dataList!=null)
	{
		//For All Ambient PSI Data
		for(Object rawData : dataList)
		{
			NEAAmbientPSI data = (NEAAmbientPSI) rawData;
%>
	<NEAAmbientPSIData>
		<RECORD_DATETIME><%=simpleDateFormat.format(data.getRECORD_DATETIME())%></RECORD_DATETIME>
		<ID><%=data.getID()%></ID>
		<NAME><%=data.getNAME()%></NAME>
		<STATUS><%=data.getSTATUS()%></STATUS>
		<LATITUDE><%=data.getLATITUDE()%></LATITUDE>
		<LONGITUDE><%=data.getLONGITUDE()%></LONGITUDE>
		<NPSI><%=data.getNPSI()%></NPSI>
		<NPSI_CO><%=data.getNPSI_CO()%></NPSI_CO>
		<NPSI_SO2><%=data.getNPSI_SO2()%></NPSI_SO2>
		<NPSI_NO2><%=data.getNPSI_NO2()%></NPSI_NO2>
		<NPSI_O3><%=data.getNPSI_O3()%></NPSI_O3>
		<NPSI_PM10><%=data.getNPSI_PM10()%></NPSI_PM10>
		<NPSI_PM25><%=data.getNPSI_PM25()%></NPSI_PM25>
		<NPSI_PM25_3HR><%=data.getNPSI_PM25_3HR()%></NPSI_PM25_3HR>
		<NO2_1HR_MAX><%=data.getNO2_1HR_MAX()%></NO2_1HR_MAX>
		<NO2_1HR_MAX_UNIT><%=data.getNO2_1HR_MAX_UNIT()%></NO2_1HR_MAX_UNIT>
		<O3_8HR_MAX><%=data.getO3_8HR_MAX()%></O3_8HR_MAX>
		<O3_8HR_MAX_UNIT><%=data.getO3_8HR_MAX_UNIT()%></O3_8HR_MAX_UNIT>
		<SO2_24HR><%=data.getSO2_24HR()%></SO2_24HR>
		<SO2_24HR_UNIT><%=data.getSO2_24HR_UNIT()%></SO2_24HR_UNIT>
		<PM25_24HR><%=data.getPM25_24HR()%></PM25_24HR>
		<PM25_24HR_UNIT><%=data.getPM25_24HR_UNIT()%></PM25_24HR_UNIT>
		<PM10_24HR><%=data.getPM10_24HR()%></PM10_24HR>
		<PM10_24HR_UNIT><%=data.getPM10_24HR_UNIT()%></PM10_24HR_UNIT>
		<CO_8HR_MAX><%=data.getCO_8HR_MAX()%></CO_8HR_MAX>
		<CO_8HR_MAX_UNIT><%=data.getCO_8HR_MAX_UNIT()%></CO_8HR_MAX_UNIT>
	</NEAAmbientPSIData>
<%
		}
	}
}
catch(Exception e)
{
	e.printStackTrace();
}
finally
{
	//DisconnectfromDB
	sqlSvc.disconnect();
}
%>
</NEAAmbientPSIDataList>
