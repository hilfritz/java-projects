<!-- begin jsp\app\inventor\reorderresults.jsp. -->
<%--
*********************************************************************************************************
Name: reorderresults.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.inventor.ReorderDialog" />

<html>

<head>
	<title>MAXIMO - Inventory - Reorder Results</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Reorder Results" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="reorderresults.jsp">
<psdi:grid id="grid1" left="14" border="true"  colwidths="980">
	<psdi:grid id="grid2" colwidths="290,120,80,120" form="mainForm" left="70">
		<psdi:textinput label="Number of Items Reordered:" 	gridrow="2" gridcol="2"	title="Number of Items Reordered"				mboattribute="totalnum"								mbosetid="virtualset"		displaytype="DEFAULT"				/>
		<psdi:textinput label="PRs Generated From:"	   		gridrow="3" gridcol="2"	title="Starting PR Number"						mboattribute="startprnum"							mbosetid="virtualset"		displaytype="DEFAULT"				/>
		<psdi:textinput label="To:"	   						gridrow="3" gridcol="4"	title="Ending PR Number"						mboattribute="endprnum"								mbosetid="virtualset"		displaytype="DEFAULT"				/>
		<psdi:textinput label="POs Generated From:"	   		gridrow="4" gridcol="2"	title="Starting PO Number"						mboattribute="startponum"							mbosetid="virtualset"		displaytype="DEFAULT"				/>
		<psdi:textinput label="To:"	   						gridrow="4" gridcol="4"	title="Ending PO Number"						mboattribute="endponum"								mbosetid="virtualset"		displaytype="DEFAULT"				/>
	</psdi:grid>

<br>
	<psdi:grid id="grid11" buttons="1" form="mainForm" left="0"	colwidths="975">
		<psdi:button text="OK" 		name="cancelall" default="true" />
	</psdi:grid>
</psdi:grid>




</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\reorderresults.jsp. -->