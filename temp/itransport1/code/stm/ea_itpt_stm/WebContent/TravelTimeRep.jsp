<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Travel Time Report</title>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}
</script>
</head>
<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<body >

<%
	String selTime;
	String selLink;
	
	String selDisplay = request.getParameter("DisplayType");
	
	selTime = request.getParameter("SelTime");
	out.println("Sel Time: " + selTime + "<br>");

	selLink = request.getParameter("SelLink");

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=TP44_zcha.rdf");
	redstr = redstr.concat("&time1=");
	redstr = redstr.concat(selTime);
	redstr = redstr.concat("&destype=cache");
	
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
        				
	redstr = redstr.concat("&p_links=");
	redstr = redstr.concat(selLink);
	response.sendRedirect(redstr);
%>

</body>

</html>
