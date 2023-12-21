<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Repoprt Route Mapping Configuration Temp Page</title>
</head>

<body bgcolor="#CCCCFF">

<%
	String RepName= request.getParameter("ReportName");

	if(RepName.equals("ERP RATE")){
		
	}
	else if(RepName.equals("ERP RATE REVIEW")){
		response.sendRedirect("ReviewRouteMap.jsp");
	}
	else if(RepName.equals("ERP REDUCTION REPORT")){
		
	}
	else if(RepName.equals("ERP TRIGGER")){
		response.sendRedirect("TriggerRouteMap.jsp");
	}
	else if(RepName.equals("TRAFFIC SCAN ROUTES - PHASE 2B MONITORING POINTS")){
		
	}
%>

</body>

</html>
