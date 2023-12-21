<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Network Information Link Report</title>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}
</script>
</head>
<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body link="#800080" alink="#800080">

<%
	String selLink = request.getParameter("SelLink");
	String selDisplay = request.getParameter("DisplayType");
	


                String dbid = Key1;
                String desformat = REPORTdesformat;
		String mimetype = REPORTmimetype;	
		String redstr = "";
	
		redstr = REPORTweb;
		
		redstr = redstr.concat("?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&report=TP45_zcha.rdf");
		redstr = redstr.concat("&destype=cache");
		
		if(selDisplay.equals("CSV"))
			redstr = redstr.concat("&desformat=delimiteddata");
		else{
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}
	        redstr=redstr.concat("&p_links=");
	        redstr=redstr.concat(selLink);
		response.sendRedirect(redstr);
			
%>

</body>

</html>
