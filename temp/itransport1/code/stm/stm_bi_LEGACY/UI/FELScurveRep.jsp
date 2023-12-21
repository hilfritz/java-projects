<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS - Traffic Measure Curves - FELS Report</title>
</head>
<%@ include file="webspecifics.jsp"%>
<body link="#800080" alink="#800080">
<%
	String selType = request.getParameter("SelType");
	String p_mcode = request.getParameter("P_MCode");
	
	String selDate = request.getParameter("SelDate");
	String selInterval = request.getParameter("Interval");
	String selDisplay = request.getParameter("DisplayType");

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	//redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas219_zcha.rdf&userid=");
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("emas219_zcha.jsp?userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("emas219_zcha.jsp?");
	redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("&p_sdate=");
	redstr = redstr.concat(selDate);
	redstr = redstr.concat("&p_mcode=");
	redstr = redstr.concat(p_mcode);
	redstr = redstr.concat("&p_equip_id=");
	redstr = redstr.concat(selType);
	redstr = redstr.concat("&p_inv=");
	redstr = redstr.concat(selInterval);
	
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(selDisplay);
				
	response.sendRedirect(redstr);

	//response.sendRedirect(REPORTweb + "?report=emas219_zcha.rdf&userid=dbo/dbo@tt0103&desformat=PDF&p_selecteddate=" + selDate + "&MTS1=" + selMTS1 +  "&MTS2=" + selMTS2 + "&MTS3=" + 	selMTS3 + "&MTS4=" + selMTS4 + "&MTS5=" + selMTS5 + "&Interval=" + selInterval + "&destype=cache");
	
%>

</body>

</html>
