<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Maintenance Report For EMAS Equipment and Connection</title>
</head>
<%@ include file="webaddress.jsp"%>
<body link="#800080" alink="#800080">

<%
	String selDate = request.getParameter("SelDate");
	//String selType = request.getParameter("SelType");
	//String selDisplay = request.getParameter("DisplayType");
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String dbid2= Key2;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPJSPweb;
	
		
	//if(selType.equals("EMAS")){
		redstr = redstr.concat("emas2211_zcha.jsp?");
		redstr = redstr.concat(dbid);
	//}
	//else{
	//	redstr = redstr.concat("emas2212_zcha.jsp?");
	//	redstr = redstr.concat(dbid2);	// OVDBuserid = "ovdb/admin%40ovdb";
	//}
	
	redstr = redstr.concat("&p_selecteddate=");
	redstr = redstr.concat(selDate);
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(selDisplay);
				
	response.sendRedirect(redstr);
	//out.println(redstr);

	//response.sendRedirect(REPORTweb + "?report=emas221_zcha.rdf&userid=dbo/dbo@tt0103&desformat=PDF&p_selecteddate="+ selDate + "&destype=cache");

%>

</body>

</html>
