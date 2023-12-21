<!-- begin jsp\app\inventor\adjustaveragecost.jsp. -->
<%--
*********************************************************************************************************
Name: adjustaveragecost.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="INVADJUSTMENT" actionset="true"	classname="psdi.jsp.app.inventor.AverageCost"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - Average Cost Adjustment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Average Cost Adjustment" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="adjustaveragecost.jsp">
<psdi:grid id="grid1"  border="true" left="15" vspacing="-10">
	<psdi:grid id="grid2" colwidths="282,101,50,201,200" form="mainForm">
		<psdi:textinput label="Storeroom:"						gridrow="1" gridcol="2"	mboattribute="location"				title="Location"							mbosetid="virtualset"	displaytype="DEFAULT"		/>

		<psdi:textinput label="Average Cost:"					gridrow="2" gridcol="2"	mboattribute="oldavgcost"		 	title="Average Cost"						mbosetid="virtualset"	displaytype="DEFAULT"		/>
		<psdi:textinput label="Inventory Control Account:"  				gridrow="1" gridcol="5"	mboattribute="controlacc"  			title="Control Account"						mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />

		<psdi:textinput label="Percentage Increase:"			gridrow="3" gridcol="2"	mboattribute="percentageincrease"	title="Percentage Increase"					mbosetid="virtualset"	displaytype="DEFAULT"		defaultfocus="true"/>
		<psdi:textinput label="New Average Cost:"				gridrow="4" gridcol="2"	mboattribute="newcost"			 	title="New Average Cost"					mbosetid="virtualset"	displaytype="DEFAULT"		/>

		<psdi:textinput label="Cost Adjustment Account:" 		gridrow="2" gridcol="5"	mboattribute="INVCOSTADJACC"  		title="Inventory Cost Adjustment Account"	mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="OK" 		name="ok" default="true" clickmessage="Average Cost has been Adjusted."/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\adjustaveragecost.jsp. -->