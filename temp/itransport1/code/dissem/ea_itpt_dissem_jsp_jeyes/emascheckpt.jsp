<%@page import="java.io.*,java.lang.*,java.util.*" %>
<%!
	String img_fname,junc_fname,temp,ldir,rdir,ldesc,rdesc,captured_time,junc_desc,str_temp;
	String camera2701="",camera2701_time,camera2702="",camera2702_time;
	String camera4703="",camera4703_time,camera4713="",camera4713_time;


	String curr_month_full;
	//
	String EMASFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestEMASFileName.txt";
	Hashtable EMASFile = new Hashtable();
	String eFile = null;
%>
<%
	File a_file,file;
//	String[] file_list;
//	String m_camera,m_hour,m_minute;
//	int m_time,diff_time;
//	temp=request.getParameter("var");
	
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
	//
	BufferedReader ebr = new BufferedReader(new FileReader(EMASFileName));
    	String einLine = null;
	while ((einLine = ebr.readLine()) != null) 
	{
		EMASFile.put(einLine.substring(0,einLine.length()-8),einLine);
	}
	ebr.close();
	//for camera ID 4713
	eFile = (String)EMASFile.get("4713");
	if (eFile!=null) //camera not down
	{
		camera4713=eFile;
		camera4713_time=eFile.substring(4,8);
	}
	//for camera ID 2701
	eFile = (String)EMASFile.get("2701");
	if (eFile!=null) //camera not down
	{
		camera2701=eFile;
		camera2701_time=eFile.substring(4,8);
	}
	//for camera ID 2702
	eFile = (String)EMASFile.get("2702");
	if (eFile!=null) //camera not down
	{
		camera2702=eFile;
		camera2702_time=eFile.substring(4,8);
	}
	//for camera ID 2702
	eFile = (String)EMASFile.get("4703");
	if (eFile!=null) //camera not down
	{
		camera4703=eFile;
		camera4703_time=eFile.substring(4,8);
	}
%>

<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Checkpoint Cameras</title>
<meta name="Microsoft Theme" content="global 101, default"><meta name="Microsoft Border" content="tl, default"></head>
<body>
<p align="center"><b><font size="6" color="#0000FF">Checkpoint Cameras</font></b></p>
<table border="1" width="100%" bordercolordark="#996600" bordercolorlight="#999933" height="154">
<tr>
<td width="50%" align="center" height="109"><img border="0" src="../images/emas/<%=camera2701%>" width="352" height="288"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=camera2701_time%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Woodlands CP(Johor) (2701)</font></td>
<td width="50%" align="center" height="109"><img border="0" src="../images/emas/<%=camera2702%>" width="352" height="288"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=camera2702_time%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Woodlands CP(BKE) (2702)</font></td>
</tr> <tr> <td width="50%" align="center" height="109"><img border="0" src="../images/emas/<%=camera4703%>" width="352" height="288"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=camera4703_time%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Tuas CP(Johor) (4703)</font></td>
<td width="50%" align="center" height="109"><img border="0" src="../images/emas/<%=camera4713%>" width="352" height="288"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=camera4713_time%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">CheckPoint-Tuas CP(AYE)(4713)</font></td>
</tr>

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

