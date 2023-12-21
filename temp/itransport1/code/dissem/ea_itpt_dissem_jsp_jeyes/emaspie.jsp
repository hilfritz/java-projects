<%@page import="java.io.*,java.lang.*,java.util.*" %>
<%
	Vector CameraID = new Vector();
	CameraID.add("6701");
	CameraID.add("6702");
	CameraID.add("6703");
	CameraID.add("6704");
	CameraID.add("6705");
	CameraID.add("6706");
	CameraID.add("6708");
	CameraID.add("6710");
	CameraID.add("6711");
	CameraID.add("6712");
	CameraID.add("6713");
	CameraID.add("6714");
	CameraID.add("6715");
	CameraID.add("6716");
	CameraID.add("5799");
	CameraID.add("5798");
	CameraID.add("5797");
	CameraID.add("5796");
	CameraID.add("5795");
	CameraID.add("5794");
	CameraID.add("5793");
	Hashtable CameraFile = new Hashtable();
	Hashtable CameraTime = new Hashtable();
	String curr_month_full = null;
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

	for (int j=0;j<CameraID.size();j++)
	{		
		cameraID = (String)CameraID.elementAt(j);		
		a_file = new File("/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/emas");		
		names =a_file.list();		
		for (int i=0;i<names.length;i++)		
		{
			imageFile = CameraFile.get(cameraID);			
			if (names[i].substring(0,names[i].indexOf(".")-4).equals(cameraID))			
			{				
				if (imageFile==null)
				{
					CameraFile.put(cameraID,names[i]);					
					CameraTime.put(cameraID,names[i].substring(names[i].indexOf(".")-4,names[i].indexOf(".")));				}
				else
				{
					if (Math.abs(tempTime-Integer.parseInt(names[i].substring(4,8)))<Math.abs(tempTime-Integer.parseInt((String)CameraTime.get(cameraID))))
					{
						CameraFile.put(cameraID,names[i]);						
						CameraTime.put(cameraID,names[i].substring(names[i].indexOf(".")-4,names[i].indexOf(".")));
					}
				}
//				break;
			}
		}
	}
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Camera - All PIE Camera</title>
<meta name="Microsoft Theme" content="global 101, default"><meta name="Microsoft Border" content="tl, default"></head>
<body>
<p align="center"><b><font size="6" color="#0000FF">PIE</font></b></p>
<table border="1" width="100%" bordercolordark="#996600" bordercolorlight="#999933" height="154">
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("5794")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("5794")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Bedok North (Towards Jurong) (5794)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("5795")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("5795")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Eunos Flyover (5795)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("5797")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("5797")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Paya Lebar Flyover (5797)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("5798")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("5798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Kallang (5798)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("5799")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("5799")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(E)-Woodsville Flyover (5799)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6701")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6701")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Kim Keat(Changi) (6701)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6703")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6703")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Thomson Road (6703)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6704")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Mt. Pleasant (6704)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6705")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Adam Road (6705)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6706")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6706")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-BKE (6706)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6708")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6708")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE(W)-Jurong West St.81(Tuas) (6708)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6710")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6710")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Looking at Bukit Timah Entrance to PIE (6710)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6711")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6711")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Entrance to PIE from ECP/Airport) (6711)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6712")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6712")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Tuas) exit 27 to Clementi Ave 6 (6712)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6713")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6713")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Entrance from Simei Ave) (6713)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6714")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6714")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE Towards Changi Exit 35 (6714)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6715")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6715")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE (Hong Kah Flyover) (6715)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("6716")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("6716")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">PIE Towards Changi (AYE FO) (6716)</font></td>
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
