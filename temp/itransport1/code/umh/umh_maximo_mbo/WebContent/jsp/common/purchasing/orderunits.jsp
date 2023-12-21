<!-- begin jsp\common\purchasing\orderunits.jsp.   -->
<%--
*********************************************************************************************************
Name: orderunits.jsp

Add/Modify Order Units Dialog for the purchasing apps.

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.purchasing.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext"	id="orderunits"	mboname="ORDERUNIT"	 classname="psdi.jsp.beans.MboSetBean"  actionset="true"/>

<!-- Handler for page -->
<psdi:handlerequest classname="psdi.jsp.common.purchasing.OrderUnitsHandler" />


<html>
<head>
<title>MAXIMO - Add/Modify Order Unit Values</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Add/Modify Order Unit Values" />
<%@ include file="../system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<div>To refine the list of Order Unit Values, type the filter criteria for the column(s) and press <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif">.</div>

			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="orderunits.jsp">
<psdi:grid id="grid1"  border="true" form="mainForm">
	<psdi:table id="OrderUnitsTable"
		mbosetid="orderunits"
		scope="sacontext"
		rowsperpage="20"
		title="Add/Modify Order Unit Values"
		tabletype="editable"
		form="mainForm"
		vspacing="10">

		<psdi:tablebody norowmsg="No order units found."	enablefilter="open">
				<psdi:columndefinition description="Order Unit"			dataattribute="orderunit"  		sortable="true" />
				<psdi:columndefinition description="Conversion Factor"	dataattribute="conversion" 		sortable="true" />
				<psdi:columndefinition description="Unit of Measure"	dataattribute="uomcode" 		sortable="true" />
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new" />
		</psdi:grid>


		<psdi:tabledetails>

			<psdi:grid id="3" border="true" colwidths="140,120,140,140,140,280" gridpadding="10" form="mainForm">

				<psdi:textinput label="Order Unit:"	  			gridrow="1" gridcol="2" mbosetid="orderunits"		mboattribute="orderunit"		displaytype="DEFAULT"/>
				<psdi:textinput label="Conversion Factor:"		gridrow="1" gridcol="4" mbosetid="orderunits"  		mboattribute="conversion"		displaytype="DEFAULT" />
				<psdi:textinput label="Unit of Measure:" 		gridrow="1" gridcol="6" mbosetid="orderunits"		mboattribute="uomcode"			displaytype="DEFAULT"/>

				<psdi:grid id="TblButtons2"  buttons="3" form="mainForm" top="30">
					<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>
					<psdi:tablebutton text="Done" 		buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid5" buttons="2" form="mainForm" >
		<psdi:button text="OK" 		name="ok" default="true" />
		<psdi:button text="Cancel" 	name="cancel"  />
	</psdi:grid>

</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\purchasing\orderunits.jsp.   -->