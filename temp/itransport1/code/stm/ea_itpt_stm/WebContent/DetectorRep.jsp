<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>GLIDE Outstanding Detectors Quartery Report</title>
</head>

<%@ include file="webaddress.jsp"%>

<body>


<%
	//String selYear=request.getParameter("SelYear");
	//String selMonth=request.getParameter("SelMonth");
	String quarter = request.getParameter("Quarter");
	
	//String dbid = DBuserid;
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	
	redstr = REPJSPweb;
	
	

	if(quarter.equals("")){
		//redstr = redstr.concat("glide36_zcha.jsp?userid=");
		redstr = redstr.concat("glide36_zcha.jsp?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&destype=cache");		
	}
	else{
		//redstr = redstr.concat("glide36_q_zcha.jsp?userid=");
		redstr = redstr.concat("glide36_q_zcha.jsp?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&p_selectedquarter=");
		redstr = redstr.concat(quarter);
		redstr = redstr.concat("&destype=cache");
	}
	response.sendRedirect(redstr);
	//out.println(redstr);

%>

</body>

</html>
