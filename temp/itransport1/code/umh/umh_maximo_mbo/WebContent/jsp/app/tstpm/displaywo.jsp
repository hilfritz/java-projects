<!-- begin jsp\app\tstpm\displaywo.jsp.   -->
<%-- 
*********************************************************************************************************
Name: displaywo.jsp

Preventitive Maintenance display Work Order page.
This page is used to display generated work orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.pm.DisplayWOHandler" />
<html>

<head>
<title>MAXIMO - Preventive Maintenance - Display Work Orders Generated</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>

<psdi:dialogtitle title="Display Work Orders Generated" /> 
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="displaywo.jsp">

<psdi:grid id="grid1" border="true" height="50">
<%String  messages =  (String)sac.getValue("genWoMessage");
	if (!Util.isNull(messages))
	{
%>
	<b>The following work orders have been generated:</b><br>
		<%=  messages  %>


	
<%
	}
 else if (Util.isNull(messages))
{
%>
	<psdi:grid id="grid22" colwidths="870,100" form="mainForm" gridpadding="10">
		<psdi:outputhtml gridrow="1" gridcol="1" text="No work orders have been generated."/>
	</psdi:grid>
	
<% } %>

	<psdi:grid id="grid4" buttons="1" form="mainForm" > 
		<psdi:button text="OK" name="ok" default="true" />
	</psdi:grid>


</psdi:grid>


</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\tstpm\displaywo.jsp.   -->