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

<NEAWeatherDataList>
<%
try
{
	//ConnecttoDB
	sqlSvc.connect();

	//RetrievedatafromDB
	int daysToFirstData = 1;
	int numberOfDays = 1;
	List dataList = sqlSvc.retrieveNEAWeatherDataByDays(daysToFirstData,numberOfDays);
	
	SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

	if(dataList!=null)
	{
		//For All Ambient PSI Data
		for(Object rawData : dataList)
		{
			NEAWeatherData data = (NEAWeatherData) rawData;
%>
	<NEAWeatherData>
		<RECORD_DATETIME><%=simpleDateFormat.format(data.getRECORD_DATETIME())%></RECORD_DATETIME>
		<ID><%=data.getID()%></ID>
		<NAME><%=data.getNAME()%></NAME>
		<LATITUDE><%=data.getLATITUDE()%></LATITUDE>
		<LONGITUDE><%=data.getLONGITUDE()%></LONGITUDE>
		<TB1_RAINFALL_5MIN_TOTAL_F><%=data.getTB1_RAINFALL_5MIN_TOTAL_F()%></TB1_RAINFALL_5MIN_TOTAL_F>
		<TB1_RAINFALL_5MIN_TOTAL_F_UNIT><%=data.getTB1_RAINFALL_5MIN_TOTAL_F_UNIT()%></TB1_RAINFALL_5MIN_TOTAL_F_UNIT>
	</NEAWeatherData>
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
</NEAWeatherDataList>
