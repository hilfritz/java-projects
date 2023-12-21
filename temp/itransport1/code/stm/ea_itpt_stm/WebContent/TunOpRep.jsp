<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Tunnel Op Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body >

<script language="JavaScript">
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>


<%
	String selExpWay = request.getParameter("SelExpWay");
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	//String selRepType = request.getParameter("SelRepType");
	String selDisplay = request.getParameter("DisplayType");

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid=Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	/*if(selRepType.equals("1")){
		redstr = redstr.concat("?report=emas241_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas241_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
		
	}
	else if(selRepType.equals("2")){
		redstr = redstr.concat("?report=emas242_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas242_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3")){
		redstr = redstr.concat("?report=emas243_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas243_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("4")){
		redstr = redstr.concat("?report=emas244_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas244_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("5")){
		redstr = redstr.concat("?report=emas245_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas245_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("6")){
		redstr = redstr.concat("?report=emas246_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas246_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("7")){
		redstr = redstr.concat("?report=emas247_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas247_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("8")){
		redstr = redstr.concat("?report=emas248_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas248_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("9")){
		
		response.sendRedirect("EMAS204_MajorAct.jsp?SelMonth=" + selYear + selMonth + "&DisplayType=" + selDisplay);	
	}
	else if(selRepType.equals("10")){
		
		response.sendRedirect("EMAS204_Event.jsp?SelMonth=" + selYear + selMonth + "&DisplayType=" + selDisplay);	
	}*/
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas24_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas24_zcha.rdf");
	
	redstr = redstr.concat("&p_selectedmonth=");
	redstr = redstr.concat(selYear);
	redstr = redstr.concat(selMonth);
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
