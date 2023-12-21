<!-- begin jsp\app\woreq\woreqchangestatus.jsp -->

<%--
*************************************************************************************
Name: changestatus.jsp

This page allows the user to change the status of Work Orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* ,java.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean	id="virtualset" parentmbo="rec"	relationship="WOChangeStatus" actionset="true">
<%
	MboSetBean rec = Util.getRecordBean(pageContext);
	rec.setAttribute("wonum");
	rec.setAttribute("description");
	rec.setAttribute("status");
%>
</psdi:usembosetbean>

<psdi:handlerequest classname="psdi.jsp.app.woreq.ChangeStatusHandler" />

<html>
<head>
	<title>MAXIMO - Work Requests - Change Status</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%@ include file="../../common/system/menubar.jsp" %>

<br>

<form name="mainForm" method="post" action="woreqchangestatus.jsp">


<psdi:grid id="grid1" border="true" left="15" vspacing="-10">

	<psdi:grid id="grid2" colwidths="100,100,100,340,130,180" form="mainForm" border="true" left="17" gridpadding="1">
		<psdi:label	text="Request #:" 		gridrow="1" gridcol="1" />
		<psdi:value 						gridrow="1" gridcol="2"		mboattribute="wonum"		mbosetid="rec"/>
		<psdi:label	text="Description:" 	gridrow="1" gridcol="3" />
		<psdi:value 						gridrow="1" gridcol="4" 	mboattribute="description"	mbosetid="rec"/>
		<psdi:label	text="Current Status:"	gridrow="1" gridcol="5" />
		<psdi:value 						gridrow="1" gridcol="6" 	mboattribute="status"		mbosetid="rec"/>
	</psdi:grid>

	<psdi:grid id="grid3" colwidths="100,130,200,200,50,300" vspacing="20" form="mainForm" >
		<psdi:combobox label="New Status:"	    gridrow="1" gridcol="2"	mbosetid="virtualset"	mboattribute="Status"  width="185"/>
		<psdi:textinput label="Date Changed:"	gridrow="1" gridcol="4"	mbosetid="virtualset"	mboattribute="AsOfDate"	displaytype="DATETIME"	lookup="datelookup" />
		<psdi:textinput label="Memo:"			gridrow="1" gridcol="6"	mbosetid="virtualset"	mboattribute="Memo"		displaytype="DESCRIPTION" />
	</psdi:grid>

	<psdi:grid id="grid4" buttons="2" form="mainForm" >
		<psdi:button text="OK" 		name="savestatus" default="true" clickmessage="Status has been changed."  />
		<psdi:button text="Cancel" 	name="cancelstatus" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\woreq\woreqchangestatus.jsp -->
