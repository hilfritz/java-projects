<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>IR Report</title>
</head>

<%@ include file="webaddress.jsp" %>

<body link="#800080" alink="#800080">

<script language="JavaScript">
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>


<%
	String selExpWay = request.getParameter("SelExpWay");
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	String selSDate = request.getParameter("SelStartDate");
	String selEDate = request.getParameter("SelEndDate");
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("?report=emas2.1_zcha.jsp&userid=");
	redstr = redstr.concat("emas2.1_zcha.jsp?");
	redstr = redstr.concat(dbid);
	//redstr = redstr.concat("&p_selectedmonth=");
	//redstr = redstr.concat(selYear);
	//redstr = redstr.concat(selMonth);
	redstr = redstr.concat("&p_selectedroad=");
	redstr = redstr.concat(selExpWay);
	redstr = redstr.concat("&p_selectedsdate=");
	redstr = redstr.concat(selSDate);
	redstr = redstr.concat("&p_selectededate=");
	redstr = redstr.concat(selEDate);
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(desformat);
	//redstr = redstr.concat("&mimetype=");
	//redstr = redstr.concat(mimetype);
						
	response.sendRedirect(redstr);
	//out.println(redstr);

	//response.sendRedirect(REPORTweb + "?report=emas2.1_zcha.jsp&userid=dbo/jurong@ithisdb&p_selectedmonth=" + selYear + selMonth + "&p_selectedroad=" + selExpWay + "&destype=cache");
	
%>

</body>

</html>
