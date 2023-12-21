<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Error Page</title>
</head>


<%@ include file="webspecifics.jsp"%>

<script language="javascript">
function closewin(Msg){
	//alert('Close this window');
	window.close();
	//top.document.location = "<%=STATweb%>Template.html";
}
</script>

<body>

<%
	int errCode = Integer.parseInt(request.getParameter("Msg"));

	if(errCode == 1){
%>

<p><b><font color="#FF0000" size="5" face="Arial">Multiple log on from same user is not allowed!!</font></b></p>
<p><b><font face="Bookman Old Style" color="#FF0000" size="2"><a href="TMLogOn.jsp">log
on</a></font></b></p>
<%
	}
	else if(errCode == 2){
%>
	<p><b><font color="#FF0000" size="5" face="Arial">Access denied! Please close this window. <br>Approach your Statistical Administrator to reset your access account!! </font></b></p>
	<p><b><font face="Bookman Old Style" color="#FF0000" size="2"></p>
	
<%
		
	}

	else if(errCode == 3){
%>
	<p><b><font color="#FF0000" size="5" face="Arial">Session error!!! Access denied! Please close this window. Approach your STAT supervisor to reset your access account!! </font></b></p>
	<p><b><font face="Bookman Old Style" color="#FF0000" size="2"></p>

<%
	}
%>

</body>

</html>
