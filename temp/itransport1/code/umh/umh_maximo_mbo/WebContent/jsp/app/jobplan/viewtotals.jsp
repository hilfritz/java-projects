<!-- begin jsp\app\jobplan\viewtotals.jsp.   -->
<%--
*********************************************************************************************************
Name: viewtotals.jsp

View Totals page.
This page is used to view the total hours and costs of a job plan.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.jobplan.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.jobplan.ViewTotalsHandler" />

<html>

<head>
<title>MAXIMO - Job Plans - View Totals</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="View Totals" />
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="viewtotals.jsp">
<psdi:grid id="grid1"  height="200"  border="true" left="15" vspacing="-10">
	<!--Hours Section-->
	<psdi:grid id="grid2"  title="Total Man Hours" top="30" left="230" colwidths="200"  border="true" height="150" >
		<psdi:grid id="grid3"  vspacing="-15" colwidths="100,50" form="mainForm" left="30" >
		    <psdi:label text='Labor Hours:' gridrow="1" gridcol="1" adjtop="-5"/>
		    <psdi:label text='<%= MXFormat.doubleToDuration(ViewTotalsHandler.getTotalCostsAt(pageContext,0))  %>' gridrow="1" gridcol="2" align="left" adjtop="-5"/>
		</psdi:grid>
	</psdi:grid>
	<!--Costs Section-->
	<psdi:grid id="grid4" title="Costs" top="30" left="460" colwidths="200"  border="true" height="150" >
		<psdi:grid id="grid5" vspacing="-15" colwidths="75,75" form="mainForm" left="20" >
		<psdi:label text='Labor:' gridrow="1" gridcol="1" adjtop="-5"/>
		<psdi:label text='<%= MXFormat.amountToString(ViewTotalsHandler.getTotalCostsAt(pageContext,1),2,Util.getLocale(pageContext))  %>' gridrow="1" gridcol="2" align="right" adjtop="-5"/>
		<psdi:label text='Materials:' gridrow="2" gridcol="1" adjtop="-5"/>
		<psdi:label text='<%= MXFormat.amountToString(ViewTotalsHandler.getTotalCostsAt(pageContext,2),2,Util.getLocale(pageContext))  %>' gridrow="2" gridcol="2" align="right" adjtop="-5"/>
		<psdi:label text='Tools:' gridrow="3" gridcol="1" adjtop="-5"/>
		<psdi:label text='<%= MXFormat.amountToString(ViewTotalsHandler.getTotalCostsAt(pageContext,3),2,Util.getLocale(pageContext))  %>' gridrow="3" gridcol="2" align="right" adjtop="-5"/>
		<psdi:label text='Total:' gridrow="4" gridcol="1" adjtop="-5"/>
		<psdi:label text='<%= MXFormat.amountToString(ViewTotalsHandler.getTotalCostsAt(pageContext,4),2,Util.getLocale(pageContext))  %>' gridrow="4" gridcol="2" align="right" adjtop="-5"/>
		</psdi:grid>
	</psdi:grid>

	<psdi:grid id="grid6" height="200" vspacing="-20" buttons="1"  form="mainForm" top="180">
		<psdi:button text="OK" buttonlink="main.jsp" name="ok" default="true" />
	</psdi:grid>
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\jobplan\viewtotals.jsp.   -->