<!-- begin jsp\app\inventor\adjuststandardcost.jsp. -->
<%--
*********************************************************************************************************
Name: adjuststandardcost.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="INVADJUSTMENT" actionset="true"	classname="psdi.jsp.app.inventor.StandardCost"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - Standard Cost Adjustment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Standard Cost Adjustment" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="adjuststandardcost.jsp">

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>Enter the new Standard Cost and select different GL Accounts if required.</li>
			<li>Press <b>OK</b> to adjust the Standard Cost for the item in the displayed storeroom.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<psdi:grid id="grid1"  border="true" left="15" vspacing="10">
	<psdi:grid id="grid2" colwidths="300,101,50,170,200" form="mainForm" >
		<psdi:textinput label="Item:"						gridrow="1" gridcol="2"	title="Item"				mboattribute="itemnum"				  		mbosetid="rec"	displaytype="DEFAULT"				readonly="true"/>
		<psdi:textinput label="Storeroom:"					gridrow="1" gridcol="5"	mboattribute="location"		 title="Storeroom"							mbosetid="virtualset"	displaytype="DEFAULT"		/>

		<psdi:textinput label="Standard Cost:"				gridrow="2" gridcol="2"	mboattribute="oldstdcost"	 title="Standard Cost"	 					mbosetid="virtualset"	displaytype="DEFAULT"		/>
		<psdi:textinput label="Control Account:"  			gridrow="2" gridcol="5"	mboattribute="controlacc"  	 title="Control Account"					mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />

		<psdi:textinput label="New Standard Cost:"			gridrow="3" gridcol="2"	mboattribute="newcost"		 title="New Standard Cost"					mbosetid="virtualset"	displaytype="DEFAULT"		defaultfocus="true"/>
		<psdi:textinput label="Inventory Cost Adjustment:" 	gridrow="3" gridcol="5"	mboattribute="INVCOSTADJACC" title="Inventory Cost Adjustment Account"	mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="OK" 		name="ok" default="true" clickmessage="Standard Cost has been adjusted."/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\adjuststandardcost.jsp. -->