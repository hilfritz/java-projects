<!-- begin jsp\app\equipmnt\adjmeter.jsp.   -->
<%-- 
*********************************************************************************************************
Name: adjmeter.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="ADJUSTMETER" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.AdjustMeter" />

<html>

<head>
<title>MAXIMO - Equipment - Adjust Meter</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Adjust Meter" /> 

<%@ include file="../../common/system/menubar.jsp" %>
		

<form name="mainForm" method="post" action="adjmeter.jsp">
<psdi:grid id="grid1" border="true" height="60" colwidths="980"	vspacing="-10">
		<psdi:grid id="grid3" colwidths="300,200,200,200" vspacing="10" form="mainForm" >
			<psdi:textinput label="Current Meter Reading:" 	gridrow="1" gridcol="3" 	title="Current Meter Reading"	mboattribute="METERREADING" 		mbosetid="virtualset"	displaytype="DEFAULT" />
			<psdi:textinput label="Adjusted Meter Reading:"	gridrow="2" gridcol="3"	  	title="Adjusted Meter Reading"  	mboattribute="NEWMETERREADING" 		mbosetid="virtualset"	displaytype="DEFAULT" />	
			<psdi:textinput label="Adjustment Average:"	gridrow="3" gridcol="3"	 	title="Adjustment Average"  	mboattribute="ADJUSTEDAVG" 		mbosetid="virtualset"	displaytype="DEFAULT" />	
			<psdi:textinput label="New Reading Date:" 	gridrow="4" gridcol="3"	  	title="New Reading Date"  	mboattribute="NEWREADINGDATE" 		mbosetid="virtualset"	displaytype="DATETIME" lookup="datelookup"/>	
		</psdi:grid>

		<psdi:grid id="grid4" buttons="2" form="mainForm" left="0" top="20" colwidths="980" > 
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

		
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\equipmnt\adjmeter.jsp.   -->