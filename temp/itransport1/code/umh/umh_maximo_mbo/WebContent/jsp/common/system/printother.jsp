<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<html>

<head>
<title>MAXIMO - Print Documents</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">    
</head>

<% 
	Vector printList = (Vector)session.getValue("PRINT_LIST");
	String documentName = (String)printList.elementAt(Integer.parseInt(request.getParameter("vectorindex")));
%>


<body onload="printFrame(idFrame)" >


<IFRAME style="visibility: visible" name="idFrame" width="100%" height="100%" src="<%= documentName %>">
</IFRAME>

<object id="printWB" width=0 height=0 classid="clsid:8856F961-340A-11D0-A96B-00C04FD705A2"></object>


<script language=JScript>

var printStatus = 0;

function printFrame(frame)
{
	frame.focus();
	window.printWB.execWB(6, 6);
	window.printWB.outerHTML = "";
	setTimeout("setPrintStatus(1)", 3000);
}

function getPrintStatus()
{
	return printStatus;
}

function setPrintStatus(value)
{
	printStatus = value;
	window.opener.setStatus(<%= Integer.parseInt(request.getParameter("vectorindex")) %>, value);
}

</script>

</body>
</html>
