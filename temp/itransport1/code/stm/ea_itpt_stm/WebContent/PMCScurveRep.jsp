<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS - Tunnel Equipment Measure Curve Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body link="#800080" alink="#800080">
<%
	String eqtid = request.getParameter("EqtID");
	String eqtname = request.getParameter("EqtName");
	String selDate = request.getParameter("date1");
	String selDisplay = request.getParameter("DisplayType");
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	//redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas218_zcha.rdf&userid=");
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("emas218_zcha.jsp?userid=");
	
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("emas218_zcha.jsp?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_sdate=");
	redstr = redstr.concat(selDate);
	redstr = redstr.concat("&p_equip_id=");
	redstr = redstr.concat(eqtid);
	redstr = redstr.concat("&p_equip_name=");
	redstr = redstr.concat(eqtname);
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(selDisplay);
				
	response.sendRedirect(redstr);

	//out.println(REPORTweb + "?report=emas218_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selecteddate=" + selDate + "&eqtid=" + eqtid + "&mcode=" + mcode + "&destype=cache");
	//response.sendRedirect(REPORTweb + "?report=emas218_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selecteddate=" + selDate + "&eqtid=" + eqtid = "&mcode=" + mcode + "&destype=cache");

	//response.sendRedirect(REPORTweb + "?report=emas218_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selecteddate=" + selDate + "&MTS1=" + selMTS1 +  "&MTS2=" + selMTS2 + "&MTS3=" + selMTS3 + "&MTS4=" + selMTS4 + "&MTS5=" + selMTS5 + "&destype=cache");
	
%>

</body>

</html>
