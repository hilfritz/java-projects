<!-- begin jsp\app\po\polines.jsp.  --->
<%--
*********************************************************************************************************
Name: polines.jsp


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="polines" 		mboname="POLINE"	parentmbo="rec"   relationship="POLINE"  	classname="psdi.jsp.beans.MboSetBean" />

<psdi:usembosetbean scope="sacontext" id="POCost" mboname="POCOST" parentmbo="polines" relationship="POCOST" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.po.DistCostsHandler" />

<html>
<head>
<title>MAXIMO - Purchase Order - Distribute Costs</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Distribute Costs" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>To distribute the cost of the current Purchase Order line to additional
			accounts, select&nbsp; <b>New Row</b>.</li>
			<li>Select&nbsp; <b>OK</b> to return.</li>
			</td>
		</tr>
	</table>	
</psdi:helpgrid>

<form name="mainForm" method="post" action="distcosts.jsp?delayedValidation=mainForm">
<psdi:grid id="grid1"  border="true" form="mainForm" height="160">

	<psdi:grid id="grid2" colwidths="100,90,90,90,80,90,100,90,110" border="true"  form="mainForm">
		<psdi:textinput label="Item:"			gridrow="1" gridcol="2"	mbosetid="polines"	mboattribute="itemnum"	 readonly="true"/>
		<psdi:textinput title="Item Description" gridrow="1" gridcol="3" mbosetid="polines" mboattribute="description" displaytype="DESCRIPTION" readonly="true"/>
		<psdi:textinput label="Quantity:"		gridrow="2" gridcol="2" mbosetid="polines"		mboattribute="orderqty"	 readonly="true"/>
		<psdi:textinput label="Order Unit:"		gridrow="2" gridcol="4" mbosetid="polines"		mboattribute="orderunit"	readonly="true"/>
		<psdi:textinput label="Conversion:"		gridrow="2" gridcol="6" mbosetid="polines"		mboattribute="conversion"	readonly="true"/>
		<psdi:textinput label="Unit Cost:"		gridrow="2" gridcol="8" mbosetid="polines"		mboattribute="unitcost"	 readonly="true"/>
		<psdi:textinput label="Line Cost:"		gridrow="2" gridcol="10" mbosetid="polines"		mboattribute="linecost"	 readonly="true"/>
	</psdi:grid>

	<psdi:table id="pocost_table"
		mbosetid="POCost"
		scope="sacontext"
		rowsperpage="10"
		tabletype="editable"
		form="mainForm"
		vspacing="30">

		<psdi:tablebody norowmsg="No distribute costs found.">
			<psdi:columndefinition description="Percentage" 			dataattribute="percentage"/>
			<psdi:columndefinition description="Line Cost" 			 	dataattribute="linecost"/>
			<psdi:columndefinition description="Loaded Cost" 			dataattribute="loadedcost"/>
			<psdi:columndefinition description="GL Debit Account" 		dataattribute="gldebitacct"/>
		</psdi:tablebody>


		<psdi:grid id="buttongrid1" buttons="1" form="mainForm">
			<psdi:tablebutton text="New Row" 	buttontype="new" />
		</psdi:grid>


		<psdi:tabledetails >

			<psdi:grid id="3" border="true" form="mainForm">

				<psdi:grid id="grid4" border="false" colwidths="130,130,130,130,130,307" form="mainForm" gridpadding="10">
					<psdi:textinput label="Percentage:"		gridrow="1" gridcol="2" mbosetid="POCost"		mboattribute="percentage"	defaultfocus="true" />
					<psdi:textinput label="Line Cost:"		gridrow="1" gridcol="4" mbosetid="POCost"		mboattribute="linecost"	 />
					<psdi:textinput label="GL Debit Account:"	gridrow="1" gridcol="6" mbosetid="POCost"		mboattribute="gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator"   />
				</psdi:grid>

				<psdi:grid id="buttongrid2" buttons="3" form="mainForm">
					<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>					
					<psdi:tablebutton text="Done"  		buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="buttongrid3" buttons="1" form="mainForm" top="60">
		<psdi:button text="OK" 	name="return"/>
	</psdi:grid>



</psdi:grid>

</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\po\polines.jsp  -->

