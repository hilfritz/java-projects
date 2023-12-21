<%@page import="java.io.*,java.lang.*,java.util.*" %>
<%
	Vector CameraID = new Vector();
	CameraID.add("3798");
	CameraID.add("3797");
	CameraID.add("3796");
	CameraID.add("3795");
	CameraID.add("3793");
	CameraID.add("3702");
	CameraID.add("3704");
	CameraID.add("3705");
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
<title>Camera - All ECP Camera</title>
<meta name="Microsoft Theme" content="global 101, default"><meta name="Microsoft Border" content="tl, default"></head>
<body>
<p align="center"><b><font size="6" color="#0000FF">ECP</font></b></p>
<table border="1" width="100%" bordercolordark="#996600" bordercolorlight="#999933" height="154">
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3702")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3702")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Entrance from PIE (3702)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3704")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3704")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Entrance from MCE (3704)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3705")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3705")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Exit 2A to Changi Coast Road (3705)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3798")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3798")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Benjamin Sheares Bridge(Changi) (3798)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3797")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3797")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Tanjong Rhu Flyover (3797)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3796")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3796")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Tanjong Katong Flyover (3796)</font></td>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3795")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3795")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Marine Parade Flyover (3795)</font></td>
</tr>
<tr>
<td width="25%" align="center" height="109"><img border="0" src="../images/emas/<%=(String)CameraFile.get("3793")%>" width="127" height="98"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=(String)CameraTime.get("3793")%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">ECP-Laguna Flyover(Changi) (3798)</font></td>
<td width="25%" align="center" height="8">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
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
<p><a href="emasaye.jsp">AYE</a></p>
<p><a href="emasbke.jsp">BKE/Sentosa</a></p>
<p><a href="emascte.jsp">CTE</a></p>
<p><a href="emasecp.jsp">ECP</a></p>
<p><a href="emaskje.jsp">KJE</a></p>
<p><a href="emaskpe.jsp">KPE/MCE</a></p>
<p><a href="emaspie.jsp">PIE</a></p>
<p><a href="emassle.jsp">SLE</a></p>
<p><a href="emastpe.jsp">TPE</a></p>
<p><a href="http://www.onemotoring.com.sg">One Motoring Website</a></p></body></html>
