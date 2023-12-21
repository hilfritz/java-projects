<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Counting Station Report</title>
</head>
<%@ include file="../webaddress.jsp"%>

<body >
<%
	String selRoad = request.getParameter("SelRoad");
	String selStartDate = request.getParameter("SelStartDate");
	String selEndDate = request.getParameter("SelEndDate");
	String selTime1, selTime2;
	String selDetId=request.getParameter("SelDetId");
	
	selTime1 = selStartDate;
	//selTime1 = selStartDate.concat(" ");
	//selTime1 = selTime1.concat(selStartHour);
	//selTime1 = selTime1.concat("00");
	
	selTime2 = selEndDate;
	//selTime2 = selEndDate.concat(" ");
	//selTime2 = selTime2.concat(selEndHour);
	//selTime2 = selTime2.concat("00");
	
	String dbid = Key1;
	String redstr = "";
	redstr = REPJSPweb;
		
	redstr = redstr.concat("rdseu701_EXWAY_zcha.jsp?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_sdate=");
	redstr = redstr.concat(selTime1);
	redstr = redstr.concat("&p_edate=");
	redstr = redstr.concat(selTime2);
	redstr = redstr.concat("&p_sroad_id=");
	redstr = redstr.concat(selRoad);
	redstr = redstr.concat("&p_det_id=");
	redstr = redstr.concat(selDetId);
	
	redstr = redstr.concat("&destype=cache");
	response.sendRedirect(redstr);

%>

</body>

</html>






