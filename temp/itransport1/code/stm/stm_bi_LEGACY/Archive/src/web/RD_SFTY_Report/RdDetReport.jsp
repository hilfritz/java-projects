<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>RdDet Report</title>
</head>

<%@ include file="../webaddress.jsp" %>

<body>
<%
	String selJuncId = request.getParameter("SelJuncID");;
	String selSDate = request.getParameter("P_SDate");	
	//String selEDate = request.getParameter("P_EDate");
	
	String dbid = Key1;
	String redstr = "";	
	redstr = REPJSPweb;

	redstr = redstr.concat("rdseu702_zcha.jsp?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_sdate=");
	redstr = redstr.concat(selSDate);
	//redstr = redstr.concat("&p_edate=");
	//redstr = redstr.concat(selEDate);
	redstr = redstr.concat("&p_site_id=");
	redstr = redstr.concat(selJuncId);
	redstr = redstr.concat("&destype=cache");
	response.sendRedirect(redstr);

		
%>
	
</body>

</html>
