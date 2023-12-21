<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Error Page</title>
</head>

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function closewin(Msg){
	//alert('Close this window');
	window.close();
	//top.document.location = "Template.html";
}
</script>

<body>

<%
	int DiffMinute = Integer.parseInt(request.getParameter("DiffMinute"));
	int SessionTOut = Integer.parseInt(request.getParameter("SessionTOut"));
	
	//out.println("Session Time Out: " + SessionTOut + "<br>");
%>

<p><b><font color="#FF0000" size="5" face="Arial">Your previous session still in active. Please wait for <%=SESSIONTIMEOUT - DiffMinute%> minutes to log on again</font></b></p>

<a href="<%=STATweb%>TMLogOn.jsp">log on</a></font></b></p>

</body>

</html>
