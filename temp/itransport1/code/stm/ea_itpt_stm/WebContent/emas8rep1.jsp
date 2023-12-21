<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Show EMAS 8 Report 1</title>

</head>

<body bgcolor="#CCCCFF">
<%
	String selEwy;
	String selInc;
	String selStartDate;
	String selStartHour;
	String selEndDate;
	String selEndHour;
	String selTime1, selTime2;
	
	selEwy = (String)session.getAttribute("selEwy");
	selInc = (String)session.getAttribute("selInc");
	selStartDate = (String)session.getAttribute("selStartDate");
	selStartHour = (String)session.getAttribute("selStartHour");
	selEndDate = (String)session.getAttribute("selEndDate");
	selEndHour = (String)session.getAttribute("selEndHour");

	selTime1 = selStartDate.concat(" ");
	selTime1 = selTime1.concat(selStartHour);
	selTime1 = selTime1.concat("00");
	out.println("selTime1: "+ selTime1);

	selTime2 = selEndDate.concat(" ");
	selTime2 = selTime2.concat(selEndHour);
	selTime2 = selTime2.concat("00");
	out.println("selTime2: "+ selTime2);

	out.println("Sel Expressway: " + selEwy + "<br>");
	out.println("Sel Incident: " + selInc + "<br>");
	out.println("Sel Start Date: " + selStartDate + "<br>");
	out.println("Sel Start Hour: " + selStartHour + "<br>");
	out.println("Sel End Date: " + selEndDate + "<br>");
	out.println("Sel End Hour: " + selEndHour + "<br>");

	//response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=emas281_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=PDF&roadname=" + selEwy + "&time1=" + selTime1 + "&time2=" + selTime2 + "&destype=cache");
	
	response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=emas281_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=PDF&time1=" + selStartDate + " " + selStartHour + "00" + "&time2=" + selEndDate + " " + selEndHour + "00" + "&destype=cache");
	//response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=emas281_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=PDF&P_selectedyear="+ selYear + "&destype=cache");

	//armstr = "&ARM=".concat(arminfo);
	//redirectstr = "ShowPhase.htm?Box=2&PH=".concat(totalphase);
	//redirectstr = redirectstr.concat(armstr);

	//out.println(redirectstr);
	//response.sendRedirect (redirectstr);
%>

</body>
</html>