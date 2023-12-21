<!-- begin jsp\app\tstpm\generatewo.jsp.   -->
<%--
*********************************************************************************************************
Name: generatewo.jsp

Preventitive Maintenance Generate Work Order page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.pm.GenerateWOHandler" />

<% 	 SAContext sc = SAContext.get(request);
	String isSet = (String)sc.getValue("isSet");
 if (isSet.equals("true"))
{

%>
	<psdi:usembosetbean id="virtualset" parentmbo="set" relationship="pmworkgeneration" actionset="true">
		<psdi:appdefault mboattribute="async" defaultvalue="true"/>
	</psdi:usembosetbean>
<%
}
else if (isSet.equals("false"))
{

%>
	<psdi:usembosetbean id="virtualset" parentmbo="rec" relationship="pmworkgeneration" actionset="true">
		<psdi:appdefault mboattribute="async" defaultvalue="false"/>
	</psdi:usembosetbean>
<%
}
%>


<html>

<head>
<title>MAXIMO - Preventive Maintenance - Generate Work Orders</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Generate Work Orders" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="generatewo.jsp">

<psdi:grid id="grid1" left="15" border="true" height="50" colwidths="980" vspacing="-10">
	<psdi:grid id="grid3" colwidths="260,75,40,180,150" form="mainForm" gridpadding="10" left="140">
		<psdi:textinput gridrow="1" gridcol="2"	label="Generate WOs Due Today Plus Next"	 mbosetid="virtualset" mboattribute="leadtime" displaytype="DATE" />
		<psdi:label     gridrow="1" gridcol="3" text="Days" />
		<psdi:checkbox  gridrow="1" gridcol="5"	label="Use Frequency Criteria?"		mbosetid="virtualset" mboattribute="usefrequency" value="usefrequency" />
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="400,400" form="mainForm" >
		<psdi:checkbox	label="Run work order generation in the background:"	gridrow="2" gridcol="2"	title="Run in the background" mboattribute="async"  	    mbosetid="virtualset"  />
		<psdi:textinput label="Notification e-mail for work order generation:"	gridrow="3" gridcol="2"	title="Notify E-mail Address"  mboattribute="toemailaddr"	mbosetid="virtualset" displaytype="description" />
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\tstpm\generatewo.jsp.   -->