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
	String siteId= request.getParameter("SelSiteId");
	String startRec= request.getParameter("SelStartRec");
	String startDate=request.getParameter("SelStartDate");
	String endDate=request.getParameter("SelEndDate");
	String selDateRange=request.getParameter("SelDateRange");
		
	String dbid = Key1;
	String redstr = "";	

        if (startDate==null) startDate="";
        if (endDate==null) endDate="";	
        redstr = REPJSPweb;
        
        if (selDateRange.equals("0"))				
	   redstr = redstr.concat("rdseu701_NODATE_ARTRD_zcha.jsp?");
	else
	   redstr = redstr.concat("rdseu701_DATE_ARTRD_zcha.jsp?");
	
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_site=");
	redstr = redstr.concat(siteId);
	redstr = redstr.concat("&p_startrec=");
	redstr = redstr.concat(startRec);					
	redstr = redstr.concat("&p_startdate=");
	redstr = redstr.concat(startDate);					
	redstr = redstr.concat("&p_enddate=");
	redstr = redstr.concat(endDate);					

	redstr = redstr.concat("&destype=cache");

			
	response.sendRedirect(redstr);
	
%>

</body>

</html>

