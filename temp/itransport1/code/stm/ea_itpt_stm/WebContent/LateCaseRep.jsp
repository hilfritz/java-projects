<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Late Case Report Page</title>
</head>

<%@ include file="webaddress.jsp" %>

<body link="#800080" alink="#800080">

</script>


<%
	String selExpWay = request.getParameter("SelExpWay");
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	
	String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("?report=emas2.5_zcha.jsp&userid=");
	redstr = redstr.concat("emas2.5_zcha.jsp?userid=");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_selectedmonth=");
	redstr = redstr.concat(selYear);
	redstr = redstr.concat(selMonth);
	redstr = redstr.concat("&p_selectedroad=");
	redstr = redstr.concat(selExpWay);
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(desformat);
	//redstr = redstr.concat("&mimetype=");
	//redstr = redstr.concat(mimetype);
						
	response.sendRedirect(redstr);

	//response.sendRedirect(REPORTweb + "?report=emas2.5_zcha.jsp&userid=dbo/jurong@ithisdb&p_selectedmonth=" + selYear + selMonth + "&p_selectedroad=" + selExpWay + "&destype=cache");	
	
%>

</body>

</html>
