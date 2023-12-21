<%@page import="java.io.*,java.lang.*,java.util.*" %>
<%
	Vector CameraID = new Vector();
	CameraID.add("4701");
	CameraID.add("4702");
	CameraID.add("4704");
	CameraID.add("4705");
	CameraID.add("4706");
	CameraID.add("4707");
	CameraID.add("4708");
	CameraID.add("4709");
	CameraID.add("4710");
	CameraID.add("4712");
	CameraID.add("4714");
	CameraID.add("4716");
	CameraID.add("4798");
	CameraID.add("4799");
	Hashtable CameraFile = new Hashtable();
	Hashtable CameraTime = new Hashtable();
	String curr_month_full = null;
	//
	String EMASFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestEMASFileName.txt";
	Hashtable EMASFile = new Hashtable();
	String eFile = null;
%>
<%	
	File a_file,file;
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
	
	BufferedReader ebr = new BufferedReader(new FileReader(EMASFileName));
    	String einLine = null;
	while ((einLine = ebr.readLine()) != null) 
	{
		EMASFile.put(einLine.substring(0,einLine.length()-8),einLine);
	}
	ebr.close();
	for (int j=0;j<CameraID.size();j++)
	{		
		cameraID = (String)CameraID.elementAt(j);	
		eFile = (String)EMASFile.get(cameraID);
		if (eFile!=null) //camera not down
		{
			CameraFile.put(cameraID,eFile);
 			CameraTime.put(cameraID,eFile.substring(4,8));
		}	
	}
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Camera - All AYE/Sentosa Camera</title>
<meta name="Microsoft Theme" content="global 101, default"><meta name="Microsoft Border" content="tl, default"></head>
<body>
<p align="center"><b><font size="6" color="#0000FF">AYE/Sentosa</font></b></p>
<table border="1" width="100%" bordercolordark="#996600" bordercolorlight="#999933" height="154">
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4701")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Towards Alexandra Road (4701)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4702")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Keppel Viaduct (4702)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4704")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Lover Delta Road (4704)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4705")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Yuan Ching Road (4705)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4706")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Near NUS (4706)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4707")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4707")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Jln Ahmad Ibrahim (4707)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4708")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4708")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Near Dover Drive(4708)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4709")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4709")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Clementi Ave 6 (4709)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4710")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4710")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Towards Pandan Gardens (4710)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4712")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4712")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-After Tuas West Road (Tuas CP) (4712)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4714")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4714")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Near West Coast Walk (4714)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4716")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4716")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">AYE-Entrance from Benoi Rd (4716)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4798")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Sentosa Gateway (Towards Telok Blangah)(4798)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("4799")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("4799")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Sentosa Gateway (Towards Sentosa)(4799)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
</table>&nbsp;
<p align="center"><b><font color="#0000FF" size="3">DATE: <%=curr_date%> <%=curr_month_full%> <%=curr_year%></font></b></p>
<p align="center"><b><font color="#0000FF" size="3">
<%
	if ((curr_hour<10) && (curr_minute<10))
	{
%>		Time:0<%=curr_hour%>0<%=curr_minute%>
<%		
	}	
	if ((curr_hour<10) && (curr_minute>9))
	{
%>		Time:0<%=curr_hour%><%=curr_minute%>
<%		
	}	
	if ((curr_hour>9) && (curr_minute<10))
	{
%>		Time:<%=curr_hour%>0<%=curr_minute%>
<%		
	}	
	if ((curr_hour>9) && (curr_minute>9))
	{
%>		Time:<%=curr_hour%><%=curr_minute%>
<%
	}
%>	</font></b>
</p><p><a href="emasall.jsp">All EMAS Cameras</a></p>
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
<p><a href="http://www.onemotoring.com.sg">One Motoring Website</a></p></body></html>
