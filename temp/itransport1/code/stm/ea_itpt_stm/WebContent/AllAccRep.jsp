<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>All Accident and BreakDown Detail Report</title>
</head>
<%@ include file="webaddress.jsp" %>
<body>


<%
	String selExpWay = request.getParameter("SelExpWay");
	String selStartDate = request.getParameter("SelStartDate");
	String selEndDate = request.getParameter("SelEndDate");
	//String selDisplay = request.getParameter("DisplayType");

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("emas214_zcha.jsp?userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("emas214_zcha.jsp?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&time1=");
	redstr = redstr.concat(selStartDate);
	redstr = redstr.concat("&time2=");
	redstr = redstr.concat(selEndDate);
	redstr = redstr.concat("&P_selectedroad=");
        redstr = redstr.concat(selExpWay);
		
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(desformat);
	//redstr = redstr.concat("&mimetype=");
	//redstr = redstr.concat(mimetype);
				
	response.sendRedirect(redstr);

	//response.sendRedirect("emas214_zcha.jsp?userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&p_selectedroad=" + selExpWay + "&destype=cache");
	
	
%>

</body>

</html>
