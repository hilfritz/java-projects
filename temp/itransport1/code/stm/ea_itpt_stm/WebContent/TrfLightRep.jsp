<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>GLIDE Traffic Light Report</title>
</head>

<%@ include file="webaddress.jsp"%>

<body>

<script language="JavaScript">
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>


<%
	String selYear=request.getParameter("SelYear");
	String selMonth=request.getParameter("SelMonth");
	
	//String dbid = DBuserid;
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("glide33_zcha.jsp?userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("glide33_zcha.jsp?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_selectedmonth=");
	redstr = redstr.concat(selYear);
	redstr = redstr.concat(selMonth);
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat("PDF");
	//redstr = redstr.concat(desformat);
	//redstr = redstr.concat("&mimetype=");
	//redstr = redstr.concat(mimetype);
			
	response.sendRedirect(redstr);
	//out.println("url: " + redstr + "<br>");
	

	//out.println("glide33_zcha.jsp&userid=dbo/dbo@tt0103&desformat=PDF&p_selectedmonth=" + selYear + selMonth + "&destype=cache&desformat=delimiteddata");

	//response.sendRedirect(REPORTweb + "?report=glide33_zcha.jsp&userid=dbo/jurong@ithisdb&p_selectedmonth=" + selYear + selMonth + "&destype=cache&desformat=delimiteddata");
	//response.sendRedirect("http://10.66.19.12:8888/reports/rwservlet?report=glide3.3_zcha.rdf&userid=dbo/dbo@tt0103&desformat=PDF&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
	
%>

</body>

</html>
