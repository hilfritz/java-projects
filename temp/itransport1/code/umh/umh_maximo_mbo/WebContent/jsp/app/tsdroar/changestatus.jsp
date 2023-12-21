<!-- begin jsp\app\location\changestatus.jsp.   -->
<%-- 
*********************************************************************************************************
Name: changestatus.jsp

Equipment Change Item Number Dialog.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, java.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="LOCCHANGESTATUS"		actionset="true"/>
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Traffic Signal ID - Change Status</title>

<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Change Status"  height="280" width="510"/>

<%@ include file="../../common/system/menubarpopup.jsp" %>

					

<form name="mainForm" method="post" action="changestatus.jsp">


<psdi:grid id="grid1" border="true" height="75" colwidths="480" vspacing="15">

	<psdi:grid id="grid2" colwidths="130,40,100,190" form="mainForm" border="true" vspacing="0" > 	
		<psdi:label	text="Location:" 			gridrow="1" gridcol="1" />
		<psdi:value mboattribute="location"		gridrow="1" gridcol="2" 	mbosetid="rec" />
		<psdi:label	text="Description:" 		gridrow="1" gridcol="3" />
		<psdi:value mboattribute="description"	gridrow="1" gridcol="4" 	mbosetid="rec" />	
		<psdi:label	text="Current Status:" 		gridrow="2" gridcol="1" />
		<psdi:value mboattribute="status"		gridrow="2" gridcol="2" 	mbosetid="rec" />	    
	</psdi:grid>

	<psdi:grid id="grid3" left="14" border="false" colwidths="140,5,300"  vspacing="20"  form="mainForm">
		<psdi:combobox label="New Status:"	    gridrow="1" gridcol="2"								mbosetid="virtualset"		mboattribute="Status"  width="185"/>
		<psdi:textinput label="Date:"			gridrow="2" gridcol="2"	  	title="Date"			mbosetid="virtualset"		mboattribute="asofdate"			displaytype="DATETIME"	lookup="datelookup"	/>	
		<psdi:textinput label="Memo:"			gridrow="3" gridcol="2"		title="Memo"			mbosetid="virtualset"		mboattribute="memo"				displaytype="DESCRIPTION"	/>	
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm" left="0" top="60" colwidths="480" > 
		<psdi:button text="OK" 		name="ok" default="true"	clickmessage="Location status has been changed." />
		<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>

</psdi:grid>
	

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\location\changeitemnum.jsp.   -->