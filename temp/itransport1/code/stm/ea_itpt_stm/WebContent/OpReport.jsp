<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Op Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body link="#800080" alink="#800080">

<%
	String selExpWay = request.getParameter("SelExpWay");
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	//String selRepType = request.getParameter("SelRepType");
	String selDisplay = request.getParameter("DisplayType");

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	
	/*if(selRepType.equals("1")){
		redstr = redstr.concat("?report=emas231_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas231_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
		
	}
	else if(selRepType.equals("2")){
		redstr = redstr.concat("?report=emas232_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas232_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("3")){
		redstr = redstr.concat("?report=emas233_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas233_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("4")){
		redstr = redstr.concat("?report=emas234_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas234_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("5")){
		redstr = redstr.concat("?report=emas235_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas235_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("6")){
		redstr = redstr.concat("?report=emas236_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas236_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("7")){
		redstr = redstr.concat("?report=emas237_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas237_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("8")){
		redstr = redstr.concat("?report=emas238_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas238_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	else if(selRepType.equals("9")){
		redstr = redstr.concat("?report=emas239_zcha.rdf&userid=");
		//response.sendRedirect(REPORTweb + "?report=emas239_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedroad="+ selExpWay + "&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	}
	*/
	
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas23_zcha.rdf&userid=");
	//redstr = redstr.concat("?report=emas23_zcha.rdf&");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);

        if (selExpWay.equals("KPE"))
	   redstr = redstr.concat("&report=emas23_zcha_kpe.rdf");
        else	
           redstr = redstr.concat("&report=emas23_zcha_nokpe.rdf");
	
	redstr = redstr.concat("&p_selectedmonth=");
	redstr = redstr.concat(selYear);
	redstr = redstr.concat(selMonth);
	redstr = redstr.concat("&p_selectedroad=");
	redstr = redstr.concat(selExpWay);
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
