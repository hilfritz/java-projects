<!-- begin jsp\app\pr\distcosts.jsp.  --->
<%--
*********************************************************************************************************
Name: distcosts.jsp


Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%-- cost bean --%>
<psdi:usembosetbean scope="sacontext" id="PRCost" mboname="PRCOST" parentmbo="PRLines" relationship="PRCOST" classname="psdi.jsp.beans.MboSetBean" />


<psdi:handlerequest classname="psdi.jsp.app.pr.DistCostsHandler" />
<html>

<head>
<title>MAXIMO - Purchase Requisitions - Distribute Costs</title>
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
			<li>To distribute the cost of the current Purchase Requistion line to additional
			accounts, select&nbsp; <b>New Row</b>.</li>
			<li>Select&nbsp; <b>OK</b> to return.</li>
			</td>
		</tr>
	</table>	
</psdi:helpgrid>

<form name="mainForm" method="post" action="distcosts.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1"  border="true" form="mainForm" height="160">

	<psdi:grid id="grid2" colwidths="100,90,90,90,80,90,100,90,110" border="true"  form="mainForm">
		<psdi:textinput label="Item:"			gridrow="1" gridcol="2"	mbosetid="PRLines"	mboattribute="itemnum"	 readonly="true"/>
		<psdi:textinput title="Item Description" gridrow="1" gridcol="3" mbosetid="PRLines" mboattribute="description" displaytype="DESCRIPTION" readonly="true"/>
		<psdi:textinput label="Quantity:"		gridrow="2" gridcol="2" mbosetid="PRLines"		mboattribute="orderqty"	 readonly="true"/>
		<psdi:textinput label="Order Unit:"		gridrow="2" gridcol="4" mbosetid="PRLines"		mboattribute="orderunit"	readonly="true"/>
		<psdi:textinput label="Conversion:"		gridrow="2" gridcol="6" mbosetid="PRLines"		mboattribute="conversion"	readonly="true"/>
		<psdi:textinput label="Unit Cost:"		gridrow="2" gridcol="8" mbosetid="PRLines"		mboattribute="unitcost"	 readonly="true"/>
		<psdi:textinput label="Line Cost:"		gridrow="2" gridcol="10" mbosetid="PRLines"		mboattribute="linecost"	 readonly="true"/>
	</psdi:grid>

	<psdi:table id="pocost_table"
		mbosetid="PRCost"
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
			<psdi:tablebutton text="New Row" 		buttontype="new" />
		</psdi:grid>

	<psdi:tabledetails >

			<psdi:grid id="grid3" border="true" form="mainForm">

				<psdi:grid id="grid4" border="false" colwidths="130,130,130,130,130,130" form="mainForm" >
					<psdi:textinput label="Percentage:"		gridrow="1" gridcol="2" mbosetid="PRCost"		mboattribute="percentage"	defaultfocus="true" />
					<psdi:textinput label="Line Cost:"		gridrow="1" gridcol="4" mbosetid="PRCost"		mboattribute="linecost"	 />
					<psdi:textinput label="GL Debit Account:"	gridrow="1" gridcol="6" mbosetid="PRCost"		mboattribute="gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator"   />
				</psdi:grid>

				<psdi:grid id="buttongrid2" buttons="3" form="mainForm">
					<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>					
					<psdi:tablebutton text="Done"  		buttontype="close"/>
					<psdi:tablebutton text="Delete" 	buttontype="delete"/>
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
<!--end jsp\app\pr\distcosts.jsp  -->

