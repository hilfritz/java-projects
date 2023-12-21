<!-- begin jsp\app\buyer\itemavailability.jsp -->
<%--
*************************************************************************************
Name	:	itemavailability.jsp

This page will display a table of item availability information from the inventory
table.  The user will see the available balance in each storeroom, and will be able
to add the item to the cart.

Copyright 2000-2001 MRO Software Inc.
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.app.buyer.* , psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.app.inventory.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="iteminfo" mboname="ITEM" classname="psdi.jsp.app.buyer.ItemSearchBean"/>
<psdi:usembosetbean scope="sacontext" id="iteminv" mboname="INVENTORY" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.buyer.ItemDetailsHandler"/>


<html>
<head>
	<title>MAXIMO - Desktop Requisitions -  Item Availability</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- menu bar includes -->
<psdi:dialogtitle title="Item Availability" />
<%@ include file="../../common/system/menubar.jsp" %>


<!-- page content -->
<br>

	<psdi:grid id="helpgrid" colwidths="980" left="14" height="100" border="true">

		<table width="97%" align="center">
			<tr>
				<td class="help">
					<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This screen shows the quantity available and cost at each of the locations that stock the item.					<hr>
				</td>
			</tr>
			<tr>
				<td class="help">
					To add the item to your requisition, <b>enter a quantity</b> and optionally a date needed.</li>
				</td>
			</tr>
			<tr>
				<td class="help">
					<b>Click Add to Requisition</b> to add the item to your requisition.
				</td>
			</tr>
		</table>

	</psdi:grid>


<br>


<form name="additems" action="main.jsp" method="post">

	<psdi:grid id="grid99"   border="true" height="50"  >

		<psdi:grid id="grid2" colwidths="150,150,660"   form="additems" border="true"  >
			<psdi:textinput label="Item:" 	gridrow="1" gridcol="2" 	displaytype="DATETIME" 	mboattribute="itemnum"		mbosetid="iteminv" />
			<psdi:textinput    		gridrow="1" gridcol="3" 	title="Description" 	mboattribute="item.description"	mbosetid="iteminv"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>
		</psdi:grid>

		<br>
		<br>

		<psdi:table id="inventory"
			mbosetid="iteminv"
			rowsperpage="12"
			title="Storeroom Information"
			form="mainForm"
			tabletype="dataonly"
			width="960">

			<psdi:tablebody norowmsg="No data found." nohighlight="true">
				<psdi:columndefinition description="Storeroom"		dataattribute="location"/>
				<psdi:columndefinition description="Qty Available"	dataattribute="avblbalance" />
				<psdi:columndefinition description="Unit"		dataattribute="orderunit" />
				<psdi:columndefinition description="Issue Cost"		dataattribute="avgcost" />
				<psdi:columndefinition columntype="input"		description="Qty"		parameters="qty_"		returnvalues="6"   sortable="false"/>
				<psdi:columndefinition columntype="input"		description="Date Needed"	parameters="dateneeded_"	returnvalues="11"  sortable="false"/>
			</psdi:tablebody>

			<psdi:grid id="buttongrid2" buttons="1" left="8" buttonwidth="150"	form="favoriteItems">
				<psdi:button text="Add to Requisition" name="add"/>
				<input type="hidden" name="databean" value="iteminv">
			</psdi:grid>

		</psdi:table>

 </form>

<form name="cancelform" action="itemavailability.jsp" method="post">
	<psdi:grid id="buttongrid3" buttons="1" vspacing="-20" form="cancelform">
		<psdi:button text="Cancel" name="cancel"	default="true" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%-- Every application page should include this directive last --%>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\buyer\itemavailability.jsp -->
