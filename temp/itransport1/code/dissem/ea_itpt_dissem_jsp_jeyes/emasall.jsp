<%@page import="java.io.*,java.lang.*,java.util.*" %>
<%
	String dispCameraFile, dispCameraTime, dispCameraDesc;
	Vector EMASCameraID = new Vector();
	EMASCameraID.addElement("4701");
	EMASCameraID.add("4702");
	EMASCameraID.add("4704");
	EMASCameraID.add("4705");
	EMASCameraID.add("4706");
	EMASCameraID.add("4707");
	EMASCameraID.add("4708");
	EMASCameraID.add("4709");
	EMASCameraID.add("4710");
	EMASCameraID.add("4712");
	EMASCameraID.add("4714");
	EMASCameraID.add("4716");
	EMASCameraID.add("9703");
	EMASCameraID.add("9706");
	EMASCameraID.add("1701");
	EMASCameraID.add("1703");
	EMASCameraID.add("1702");
	EMASCameraID.add("1705");
	EMASCameraID.add("1707");
	EMASCameraID.add("1709");
	EMASCameraID.add("1704");
	EMASCameraID.add("1706");
	EMASCameraID.add("1711");
	EMASCameraID.add("8701");
	EMASCameraID.add("8702");
	EMASCameraID.add("8704");
	EMASCameraID.add("8706");
	EMASCameraID.add("3798");
	EMASCameraID.add("3797");
	EMASCameraID.add("3796");
	EMASCameraID.add("3795");
	EMASCameraID.add("3793");
	EMASCameraID.add("3702");
	EMASCameraID.add("3704");
	EMASCameraID.add("3705");
	EMASCameraID.add("5794");
	EMASCameraID.add("5795");
	EMASCameraID.add("5797");
	EMASCameraID.add("5798");
	EMASCameraID.add("5799");
	EMASCameraID.add("6701");
	EMASCameraID.add("6703");
	EMASCameraID.add("6704");
	EMASCameraID.add("6705");
	EMASCameraID.add("6706");
	EMASCameraID.add("6708");
	EMASCameraID.add("6710");
	EMASCameraID.add("6711");
	EMASCameraID.add("6712");
	EMASCameraID.add("6713");
	EMASCameraID.add("6714");
	EMASCameraID.add("6715");
	EMASCameraID.add("6716");
	EMASCameraID.add("9701");
	EMASCameraID.add("9702");
	EMASCameraID.add("9704");
	EMASCameraID.add("9705");
	EMASCameraID.add("7798");
	EMASCameraID.add("7796");
	EMASCameraID.add("7794");
	EMASCameraID.add("7791");
	EMASCameraID.add("7793");
	EMASCameraID.add("7795");
	EMASCameraID.add("7797");
	EMASCameraID.add("2701");
	EMASCameraID.add("2702");
	EMASCameraID.add("2703");
	EMASCameraID.add("2704");
	EMASCameraID.add("2705");
	EMASCameraID.add("2706");
	EMASCameraID.add("2707");
	EMASCameraID.add("2708");
	EMASCameraID.add("4703");
	EMASCameraID.add("4713");
	EMASCameraID.add("4798");
	EMASCameraID.add("4799");
	Hashtable EMASCameraFile = new Hashtable();
	Hashtable EMASCameraTime = new Hashtable();
	//for KPE
	Vector KPECameraID = new Vector();
	KPECameraID.add("1001");
	KPECameraID.add("1002");
	KPECameraID.add("1003");
	KPECameraID.add("1004");
	KPECameraID.add("1005");
	KPECameraID.add("1006");
	KPECameraID.add("1501");
	KPECameraID.add("1502");
	KPECameraID.add("1503");
	KPECameraID.add("1504");
	KPECameraID.add("1505");
	Hashtable KPECameraFile = new Hashtable();
	Hashtable KPECameraTime = new Hashtable();

	String curr_month_full = null;
	String EMASFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestEMASFileName.txt";
	String KPEFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestKPEFileName.txt";
	Hashtable EMASFile = new Hashtable();
	Hashtable KPEFile = new Hashtable();
	String eFile = null, kFile = null;
%>
<%
	File a_file,file;
	//set time zone
	SimpleTimeZone stz = new SimpleTimeZone(28800000,"SGT");
	TimeZone.setDefault(stz);
	
	//get current hour and minute
	Calendar cal = Calendar.getInstance();
	int curr_hour = cal.get(Calendar.HOUR_OF_DAY);
	int curr_minute = cal.get(Calendar.MINUTE);
	int curr_time = curr_hour*60+curr_minute;
	int curr_date=cal.get(Calendar.DATE);
	int curr_month=cal.get(Calendar.MONTH);
	int curr_year=cal.get(Calendar.YEAR);
	String temp_minute="";
	if (curr_minute<10)
	{
		temp_minute="0"+curr_minute;
	}
	else
	{
		temp_minute=""+curr_minute;
	}
	int tempTime = Integer.parseInt(""+curr_hour+temp_minute);
	//System.out.println(tempTime);


	switch (curr_month+1)
	{
		case 1: curr_month_full="January";
		break;
		case 2: curr_month_full="February";
		break;
		case 3: curr_month_full="March";
		break;
		case 4: curr_month_full="April";
		break;
		case 5: curr_month_full="May";
		break;
		case 6: curr_month_full="June";
		break;
		case 7: curr_month_full="July";
		break;
		case 8: curr_month_full="August";
		break;
		case 9: curr_month_full="September";
		break;
		case 10: curr_month_full="October";
		break;
		case 11: curr_month_full="November";
		break;
		case 12: curr_month_full="December";
		break;
	}
	String cameraID = null;
	String[] names = null;
	Object imageFile = null;
	//for EMAS Images
	BufferedReader ebr = new BufferedReader(new FileReader(EMASFileName));
    	String einLine = null;
	while ((einLine = ebr.readLine()) != null) 
	{
		EMASFile.put(einLine.substring(0,einLine.length()-8),einLine);
	}
	ebr.close();
	for (int j=0;j<EMASCameraID.size();j++)
	{
		cameraID = (String)EMASCameraID.elementAt(j);
		eFile = (String)EMASFile.get(cameraID);
		if (eFile!=null) //camera not down
		{
			EMASCameraFile.put(cameraID,eFile);
			EMASCameraTime.put(cameraID,eFile.substring(4,8));
		}
	}
					
	//for KPE Image
	BufferedReader kbr = new BufferedReader(new FileReader(KPEFileName));
    	String kinLine = null;
	while ((kinLine = kbr.readLine()) != null) 
	{
		KPEFile.put(kinLine.substring(0,kinLine.length()-8),kinLine);
	}
	kbr.close();
	for (int j=0;j<KPECameraID.size();j++)
	{
		cameraID = (String)KPECameraID.elementAt(j);
		kFile = (String)KPEFile.get(cameraID); 
		if (kFile!=null) //camera not down
		{
			KPECameraFile.put(cameraID,kFile);
			KPECameraTime.put(cameraID,kFile.substring(4,8));
		}
	}
%>

<html>
<head>
<title>Camera - All EMAS Cameras</title>
<meta name="Microsoft Theme" content="global 101, default"><meta name="Microsoft Border" content="tl, default"></head>
<body>
<p align="center"><b><font size="6" color="#0000FF">All EMAS Cameras</font></b></p>
<table border="1" width="100%" bordercolordark="#996600" bordercolorlight="#999933" height="154">
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4701.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4701")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Towards Alexandra Road (4701)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4702.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4702")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Keppel Viaduct (4702)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Lower Delta Road (4704)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4705.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4705")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Yuan Ching Rd (4705)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4706.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4706")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Near NUS (4706)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4707.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4707")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4707")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance Jln Ahmad Ibrahim (4707)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4708.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4708")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4708")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Near Dover Drive(4708)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4710.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4709")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4709")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Clementi Ave 6 (4709)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4710.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4710")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4710")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Towards Pandan Gardens (4710)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4712.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4712")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4712")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-After Tuas West Road (Tuas CP) (4712)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4714.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4714")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4714")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Near West Coast Walk (4714)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4716.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4716")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4716")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Benoi Rd (4716)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4798.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4798")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Sentosa Gateway (Towards Telok Blangah)(4798)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4799.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4799")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4799")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Sentosa Gateway (Towards Sentosa)(4799)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2703.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2703")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2703")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">BKE-Chantek Flyover(PIE)(2703)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">BKE-Woodlands Flyover(Woodland Checkpoint)(2704)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2705.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2705")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">BKE-Dairy Farm Flyover(PIE)(2705)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2706.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2706")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">BKE (Looking at SLE Exit) (2706)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2707.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2707")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2707")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">BKE (Looking at Mandai Entrance) (2707)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2708.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2708")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2708")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">BKE (Looking at Exit to Bukit Panjang) (2708)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1701.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1701")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Moulmein Flyover (1701)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1702.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1702")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Braddell Flyover(SLE) (1702)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1703.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1703")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1703")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-St George's Road(SLE) (1703)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Chin Swee Road(SLE) (1704)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1705.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1705")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Ang Mo Kio Ave 5 Flyover(City) (1705)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1706.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1706")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Yio Chu Kang Flyover(SLE) (1706)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1707.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1707")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1707")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Bukit Merah Flyover(AYE) (1707)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1709.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1709")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1709")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Exit 6 Bukit Timah Road (1709)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_1711.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("1711")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("1711")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CTE-Ang Mo Kio Ave 1 Flyover(City) (1711)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_8701.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("8701")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("8701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KJE-Choa Chu Kang West Flyover (8701)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_8702.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("8702")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("8702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KJE-Exit To BKE (8702)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_8704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("8704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("8704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KJE-Entrance from Choa Chu Kang Dr (8704)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_8706.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("8706")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("8706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KJE-Tengah Flyover (8706)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_3702.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3702")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Entrance from PIE (3702)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_3704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Entrance from MCE (3704)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_3705.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3705")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Exit 2A to Changi Coast Road (3705)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_3798.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3798")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Benjamin Sheares Bridge(Changi)(3798)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_3797.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3797")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3797")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Tanjong Rhu Flyover (3797)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_3796.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3796")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3796")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Tanjong Katong Flyover (3796)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5795.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3795")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3795")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Marine Parade Flyover (3795)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5793.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("3793")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("3793")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Laguna Flyover(Changi)(3793)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6701.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6701")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Kim Keat(Changi) (6701)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6703.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6703")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6703")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Thomson Road (6703)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Mt Pleasant (6704)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6705.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6705")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Adam Road (6705)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6706.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6706")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-BKE (6706)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6708.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6708")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6708")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Jurong West St.81(Tuas) (6708)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5799.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("5799")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("5799")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Woodsville Flyover (5799)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6710.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6710")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6710")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Looking at Bukit Timah Entrance to PIE (6710)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6711.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6711")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6711")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Entrance to PIE from ECP/Airport) (6711)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6712.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6712")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6712")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Tuas) exit 27 to Clementi Ave 6 (6712)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6713.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6713")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6713")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Entrance from Simei Ave) (6713)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6714.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6714")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6714")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE Towards Changi Exit 35 (6714)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6715.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6715")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6715")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Hong Kah Flyover) (6715)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_6716.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("6716")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("6716")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE Towards Changi (AYE FO) (6716)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5798.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("5798")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("5798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Kallang (5798)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5797.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("5797")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("5797")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Paya Lebar Flyover (5797)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5795.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("5795")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("5795")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Eunos Flyover (5795)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_5794.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("5794")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("5794")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Bedok North (5794)</font></td>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_9701.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("9701")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("9701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">SLE-Lentor Flyover(TPE) (9701)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_9702.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("9702")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("9702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">SLE-from Upp Thomson Flyover(TPE) (9702)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_9704.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("9704")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("9704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">SLE-from Ulu Sembawang Flyover(TPE) (9704)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_9705.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("9705")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("9705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">SLE-Entrance from Woodlands ave 2(TPE) (9705)</font></td>
</tr>

<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_9703.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("9703")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("9703")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">SLE-from SLE(BKE) exit (9703)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_9706.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("9706")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("9706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">SLE-from Mandai Flyover (9706)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7791.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7791")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7791")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-Upper Changi Flyover(PIE)(7791)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7793.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7793")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7793")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-from Tampines Ave 10 entrance (7793)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7795.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7795")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7795")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-from Tampines Flyover (7795)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7797.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7797")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7797")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-from Seletar Flyover (7797)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7794.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7794")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7794")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-from TPE(KPE) exit (7794)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7796.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7796")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7796")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-from exit to Sengkang East rd (7796)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_7798.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("7798")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("7798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">TPE-from Seletar Flyover (7798)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2701.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2701")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Woodlands CP(Johor) (2701)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_2702.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("2702")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("2702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Woodlands CP(BKE) (2702)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4703.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4703")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4703")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Tuas CP(Johor) (4703)</font></td>
<td width="25%" align="center" height="109"><font size="3"><b>STE(ICS)</b></font><p align="center" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><a href="emasecpnew_4713.jsp" target="_blank"><img border="0" src="../images/emas/<%=(String)EMASCameraFile.get("4713")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)EMASCameraTime.get("4713")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Tuas CP(AYE)(4713)</font></td>
</tr>
<!-- added by Wang Dong yun on 20080609 for KPE images -->
<tr>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1001.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1001")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1001")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KPE-ECP(1)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1002.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1002")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1002")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KPE-Kallang Bahru (2)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1003.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1003")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1003")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KPE-PIE (3)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1004.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1004")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1004")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KPE-Kallang Way Flyover (4)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1005.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1005")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1005")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KPE-Defu Flyover (5)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1006.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1006")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1006")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">KPE-KPE 8.5km (6)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1501.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1501")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1501")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">MCE-Maxwell Road (501)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1502.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1502")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1502")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">MCE-Marina Boulevard/Marina Coastal Drive (502)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1503.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1503")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1503")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">MCE-MCE 1.02km (503)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1504.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1504")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1504")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">MCE-MCE/ECP (504)</font></td>
<td width="25%" align="center" height="109"><font size="3"><a href="emasecpnew_1505.jsp" target="_blank"><img border="0" src="../images/kpe/<%=(String)KPECameraFile.get("1505")%>" width="127" height="98"></a><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)KPECameraTime.get("1505")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">MCE-Marina Boulevard (505)</font></td>
<td width="25%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<!-- end add -->
</table>
 
<p align="center"><b><font color="#0000FF" size="3">DATE: <%=curr_date%> <%=curr_month_full%> <%=curr_year%></font></b></p>
<p align="center"><b><font color="#0000FF" size="3">

<%
	if ((curr_hour<10) && (curr_minute<10)){%>
	Time:0<%=curr_hour%>0<%=curr_minute%>
<%		}
	if ((curr_hour<10) && (curr_minute>9)){%>
	Time:0<%=curr_hour%><%=curr_minute%>
<%		}
	if ((curr_hour>9) && (curr_minute<10)){%>
	Time:<%=curr_hour%>0<%=curr_minute%>
<%		}
	if ((curr_hour>9) && (curr_minute>9)){%>
	Time:<%=curr_hour%><%=curr_minute%><%}%>
	
</font></b></p>
<p><a href="emasall.jsp">All EMAS Cameras</a></p> 
<p><a href="emasallbig.jsp">All EMAS Cameras (Large Image)</a></p> 
<p><a href="emascheckpt.jsp">Checkpoint Cameras</a></p> 
<p><a href="emasaye.jsp">AYE/Sentosa</a></p>
<p><a href="emasbke.jsp">BKE</a></p>
<p><a href="emascte.jsp">CTE</a></p>
<p><a href="emasecp.jsp">ECP</a></p>
<p><a href="emaskje.jsp">KJE</a></p>
<p><a href="emaskpe.jsp">KPE/MCE</a></p>
<p><a href="emaspie.jsp">PIE</a></p>
<p><a href="emassle.jsp">SLE</a></p>
<p><a href="emastpe.jsp">TPE</a></p>
<p><a href="http://www.onemotoring.com.sg">One Motoring Website</a></p>
</body>
</html>
