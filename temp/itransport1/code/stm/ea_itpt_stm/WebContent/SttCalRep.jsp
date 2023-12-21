<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS Statistical Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body >
<%
	String selEwy = request.getParameter("SelExpWay");
	String selType = request.getParameter("SelType");
	String selStartDate = request.getParameter("SelStartDate");
	String selStartHour = request.getParameter("SelStartHour");
	String selEndDate = request.getParameter("SelEndDate");
	String selEndHour = request.getParameter("SelEndHour");
	String selTime1, selTime2;
	String selInci = request.getParameter("InciType");
	String selDisplay = request.getParameter("DisplayType");

	selTime1 = selStartDate.concat(" ");
	selTime1 = selTime1.concat(selStartHour);
	selTime1 = selTime1.concat("00");
	
	selTime2 = selEndDate.concat(" ");
	selTime2 = selTime2.concat(selEndHour);
	selTime2 = selTime2.concat("00");
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	
	
	if(selType.equals("Location")){
		//redstr = redstr.concat("?report=emas281_zcha.rdf");
		//redstr = redstr.concat("&userid=");
		//redstr = redstr.concat(dbid);
		
		redstr = redstr.concat("?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&report=emas281_zcha.rdf");
		redstr = redstr.concat("&p_selectedroad=");
		redstr = redstr.concat(selEwy);
		//response.sendRedirect(REPORTweb + "?report=emas281_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedroad=" + selEwy + "&time1=" + selTime1 + "&time2=" + selTime2 + "&destype=cache");
	}
	else if(selType.equals("Time")){
		//redstr = redstr.concat("?report=emas282_zcha.rdf");
		//redstr = redstr.concat("&userid=");
		//redstr = redstr.concat(dbid);
		
		redstr = redstr.concat("?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&report=emas282_zcha.rdf");
		redstr = redstr.concat("&p_selectedroad=");
		redstr = redstr.concat(selEwy);	
		//response.sendRedirect(REPORTweb + "?report=emas282_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedroad=" + selEwy + "&time1=" + selTime1 + "&time2=" + selTime2 + "&destype=cache");
	}
	else if(selType.equals("Source")){
		//redstr = redstr.concat("?report=emas283_zcha.rdf");
		//redstr = redstr.concat("&userid=");
		//redstr = redstr.concat(dbid);
		
		redstr = redstr.concat("?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&report=emas283_zcha.rdf");
		redstr = redstr.concat("&p_selectedroad=");
		redstr = redstr.concat(selEwy);
		redstr = redstr.concat("&InciType=");
		redstr = redstr.concat(selInci);
		//response.sendRedirect(REPORTweb + "?report=emas283_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedroad=" + selEwy + "&time1=" + selTime1 + "&time2=" + selTime2 + "&InciType=" + selInci + "&destype=cache");	//response.sendRedirect("http://10.66.19.12:8888/reports/rwservlet?report=emas283_zcha.rdf&userid=dbo/dbo@tt0103&desformat=PDF&IR_type=0&p_selectedroad=" + selEwy + "&time1=" + selTime1 + "&time2=" + selTime2 + "&InciType=" + selInci + "&destype=cache");
	}
	else if(selType.equals("Type")){
		//redstr = redstr.concat("?report=emas284_zcha.rdf");
		//redstr = redstr.concat("&userid=");
		//redstr = redstr.concat(dbid);
		
		redstr = redstr.concat("?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&report=emas284_zcha.rdf");
		//response.sendRedirect(REPORTweb + "?report=emas284_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&time1=" + selTime1 + "&time2=" + selTime2 + "&destype=cache");
	}
	
	redstr = redstr.concat("&time1=");
	redstr = redstr.concat(selTime1);
	redstr = redstr.concat("&time2=");
	redstr = redstr.concat(selTime2);
	redstr = redstr.concat("&destype=cache");
	
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
				
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(selDisplay);
							
	response.sendRedirect(redstr);

%>

</body>

</html>
