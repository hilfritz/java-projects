<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS Technical Alarm Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body>
<%
	String selType = request.getParameter("SelType");
	String selSDate = request.getParameter("P_SDate");
	
	String selEDate = request.getParameter("P_EDate");
	
	String selDisplay = request.getParameter("DisplayType");

			
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas216_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas216_zcha.rdf");
	
	redstr = redstr.concat("&p_sdate=");
	redstr = redstr.concat(selSDate);
	redstr = redstr.concat("&p_edate=");
	redstr = redstr.concat(selEDate);
	redstr = redstr.concat("&p_equip_id=");
	redstr = redstr.concat(selType);
	redstr = redstr.concat("&destype=cache");
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
				
	response.sendRedirect(redstr);

	//response.sendRedirect(REPORTweb + "?report=emas216_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_time1=" + selTime1 + "&p_time2=" + selTime2 +  "&p_equip_type=" + selType + "&destype=cache");
		
%>

</body>

</html>
