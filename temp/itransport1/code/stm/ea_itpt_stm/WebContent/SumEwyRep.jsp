<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Expressway Summary Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body>

<script language="JavaScript">
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>


<%
	//String selRepType = request.getParameter("SelRepType");
	String selDateType = request.getParameter("DateType");
	String selDisplay = request.getParameter("DisplayType");
	
	String selExpWay = request.getParameter("SelExpWay");

	
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
		
	/*if(selRepType.equals("1")){
		redstr = redstr.concat("?report=emas271_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas271_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.1")){
		redstr = redstr.concat("?report=emas2721_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2721_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.2")){
		redstr = redstr.concat("?report=emas2722_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2722_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.3")){
		redstr = redstr.concat("?report=emas2723_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2723_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.4")){
		redstr = redstr.concat("?report=emas2724_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2724_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.5")){
		redstr = redstr.concat("?report=emas2725_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2725_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.6")){
		redstr = redstr.concat("?report=emas2726_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2726_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("2.7")){
		redstr = redstr.concat("?report=emas2727_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2727_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3.1")){
		redstr = redstr.concat("?report=emas2731_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2731_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3.2")){
		redstr = redstr.concat("?report=emas2732_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2732_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3.3")){
		redstr = redstr.concat("?report=emas2733_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2733_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3.4")){
		redstr = redstr.concat("?report=emas2734_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2734_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3.5")){
		redstr = redstr.concat("?report=emas2735_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2735_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3.6")){
		redstr = redstr.concat("?report=emas2736_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas2736_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}*/
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas27_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	 if (selDateType.equals("YearMon"))
      {
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas27_zcha.rdf");
	redstr = redstr.concat("&p_selectedmonth=");
	redstr = redstr.concat(selYear);
	redstr = redstr.concat(selMonth);
	
	redstr = redstr.concat("&destype=cache");
	}
	else
	{
	String selWeek = request.getParameter("SelWeek");
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas27_weekly_zcha.rdf");
	redstr = redstr.concat("&p_selectedweek=");
	redstr = redstr.concat(selWeek);
	
	redstr = redstr.concat("&destype=cache");

	}

	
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
