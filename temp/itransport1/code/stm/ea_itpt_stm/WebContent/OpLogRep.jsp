<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS Operation Log Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body link="#800080" alink="#800080">
<%
	String selType = request.getParameter("SelType");
	String selStartDate = request.getParameter("SelStartDate");
	String selStartHour = request.getParameter("SelStartHour");
	String selEndDate = request.getParameter("SelEndDate");
	String selEndHour = request.getParameter("SelEndHour");
	String selDisplay = request.getParameter("DisplayType");
	
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
		
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
		
	if(selType.equals("1")){
		redstr = redstr.concat("&report=emas2151_zcha.rdf");	
	}
	else if(selType.equals("2")){
		redstr = redstr.concat("&report=emas2152_zcha.rdf");
	}
	else if(selType.equals("3")){
		redstr = redstr.concat("&report=emas2153_zcha.rdf");
	}
	else if(selType.equals("4")){
		redstr = redstr.concat("&report=emas2154_zcha.rdf");
	}
	else if(selType.equals("5")){
		redstr = redstr.concat("&report=emas2155_zcha.rdf");
	}
	else if(selType.equals("6")){
                redstr = redstr.concat("&report=emas2156_zcha.rdf");
        }

	redstr = redstr.concat("&time1=");
	redstr = redstr.concat(selStartDate);
	redstr = redstr.concat(" ");
	redstr = redstr.concat(selStartHour);
	redstr = redstr.concat("00");
	redstr = redstr.concat("&time2=");
	redstr = redstr.concat(selEndDate);
	redstr = redstr.concat(" ");
	redstr = redstr.concat(selEndHour);
	redstr = redstr.concat("00");
	
	redstr = redstr.concat("&destype=cache");
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
	response.sendRedirect(redstr);
	
%>

</body>

</html>
