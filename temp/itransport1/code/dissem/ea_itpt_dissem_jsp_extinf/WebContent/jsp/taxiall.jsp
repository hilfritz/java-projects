<%@page import="java.io.*,java.lang.*,java.util.*" %>
<%
	String img_fname,junc_fname,temp,ldir,rdir,ldesc,rdesc,captured_time,junc_desc,str_temp;
	
	String curr_month_full = null;
	//
	String TAXIFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestTAXIFileName.txt";
	Hashtable TAXIFile = new Hashtable();
	String eFile = null;
%>
<%
	File a_file,file;

	HashMap taxiStandDescriptions = new HashMap();
	taxiStandDescriptions.put("A01", "Lucky Plaza");
	taxiStandDescriptions.put("A09", "Ngee Ann City");
	taxiStandDescriptions.put("D06", "Upper Cross Street outside OG Building");
	taxiStandDescriptions.put("E09", "Keck Seng Tower");
	taxiStandDescriptions.put("E32", "Hitachi Tower");
	taxiStandDescriptions.put("F30", "HarbourFront Centre");
	taxiStandDescriptions.put("F62", "VivoCity");
	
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

	//for TAXI images
	BufferedReader tbr = new BufferedReader(new FileReader(TAXIFileName));
    	String tinLine = null;
	while ((tinLine = tbr.readLine()) != null) 
	{
		TAXIFile.put(tinLine.substring(0,tinLine.length()-4),tinLine);
	}
	tbr.close();
%>

<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Camera - All Taxi Cameras</title>
<meta name="Microsoft Theme" content="global 101, default"><meta name="Microsoft Border" content="tl, default"></head>
<body>
<p align="center"><b><font size="6" color="#0000FF">All Taxi Cameras</font></b></p>
<table border="1" width="100%" bordercolordark="#996600" bordercolorlight="#999933" height="154">
<%
	Object[] keys = TAXIFile.keySet().toArray();
	Arrays.sort(keys);
	
	for(int i = 0; i < keys.length; i += 2) {
		String waitingTimeBand = (keys[i].toString().length() == 20) ? keys[i].toString().substring(19, 20) : "";
%>
<tr>
<td width="50%" align="center" height="109"><p><b><%=taxiStandDescriptions.get(keys[i].toString().substring(0,3))%> (<%=keys[i].toString().substring(0,3)%>)</b></p><img border="0" src="../images/taxi/<%=(String)TAXIFile.get(keys[i])%>"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=keys[i].toString().substring(10,14)%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Waiting Time: <%=keys[i].toString().substring(15,18)%> mins</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Waiting Time Band: <%=waitingTimeBand%></font></td>
<%
		if(i + 1 < keys.length) {
			waitingTimeBand = (keys[i+1].toString().length() == 20) ? keys[i+1].toString().substring(19, 20) : "";
%>
<td width="50%" align="center" height="109"><p><b><%=taxiStandDescriptions.get(keys[i+1].toString().substring(0,3))%> (<%=keys[i+1].toString().substring(0,3)%>)</b></p><img border="0" src="../images/taxi/<%=(String)TAXIFile.get(keys[i+1])%>"><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Time: <%=keys[i+1].toString().substring(10,14)%> hrs</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Waiting Time: <%=keys[i+1].toString().substring(15,18)%> mins</font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1">Waiting Time Band: <%=waitingTimeBand%></font></td>
<%
		} else {
%>
<td width="50%" align="center" height="109">&nbsp;<p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font><p align="left" style="word-spacing: 0; margin-top: 0; margin-bottom: 0"><font size="1"></font></td>
<%
		}
%>
</tr>
<%
	}
%>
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
</body>
</html>
