<!-- begin jsp\app\buyer\favitems.jsp -->
<%--
*************************************************************************************
Name	:	favitems.jsp

This page will display your favorite items

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>


<!-- favorites bean -->
<psdi:usembosetbean scope="sacontext" id="favs" mboname="MRLINE" classname="psdi.jsp.app.buyer.FavoriteItemsBean"/>

<psdi:handlerequest classname="psdi.jsp.app.buyer.FavoriteItemsHandler"/>


<html>

<head>
	<title> MAXIMO - Desktop Requisitions - Favorite Items </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- menu bar includes --%>
<psdi:dialogtitle title="Favorite Items" />
<%@ include file="../../common/system/menubar.jsp" %>


	<psdi:grid id="helpgrid" colwidths="980" left="15" height="100" border="true" vspacing="10">

		<table width="97%" align="center">
			<tr>
				<td class="help">
					<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This screen displays favorite items to add to your requisition.
					<hr>
				</td>
			</tr>
			<tr>
				<td class="help">
					To select a favorite item to add to your requisition, <b>enter a quantity</b>
					and optionally a Date Needed.
				</td>
			</tr>
			<tr>
				<td class="help">
					To check a favorite item's current price and availability, <b>click the Price Tag</b> button
				</td>
			</tr>
			<tr>
				<td class="help">
					<b>Click Add to Requisition</b> to add the item(s) to your requisition
				</td>
			</tr>
		</table>

	</psdi:grid>

<form name="favoriteItems" action="main.jsp" method="post">

<psdi:grid id="grid1" left="14" vspacing="0" border="true">
<br>
	<psdi:table id="favItems"
		mbosetid="favs"
		scope="sacontext"
		rowsperpage="15"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="No favorite items found." nohighlight="true">
			<psdi:columndefinition columntype="link"	description="Item"		dataattribute="itemnum" 	href="itemdetail.jsp" 	parameters="itemdetails" 	returnvalues="itemnum" />
			<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
			<psdi:columndefinition columntype="data"	description="Vendor"		dataattribute="vendor" />
			<psdi:columndefinition columntype="data"	description="Unit Cost"		dataattribute="unitcost" />
			<psdi:columndefinition columntype="input"	description="Qty"		parameters="qty_"		returnvalues="6"   sortable="false"/>
			<psdi:columndefinition columntype="input"	description="Date Needed"	parameters="dateneeded_"	returnvalues="11"  sortable="false"/>
			<psdi:columndefinition columntype="returnrow"	image="../../images/btn_availability.jpg"	href="favitems.jsp"	parameters="mrlinebean,priceavail"	returnvalues="{favs}" 	imagealttextkey="tooltip_priceavail"/>
			<psdi:columndefinition columntype="returnrow"	image="../../images/btn_delete_on.gif"		href="favitems.jsp"	parameters="remove"			imagealttextkey="tooltip_deleterow"/>
		</psdi:tablebody>

		<psdi:grid id="buttongrid2" buttons="1" left="8" buttonwidth="150"	form="favoriteItems">
			<psdi:button text="Add to Requisition" name="add"/>
			<input type="hidden" name="databean" value="favs">
		</psdi:grid>

	</psdi:table>
</form>

<form name="cancelform" action="favitems.jsp" method="post">

	<psdi:grid id="buttongrid3" buttons="1" form="favoriteItems">
		<psdi:button text="Cancel" name="cancel" default="true"/>
	</psdi:grid>

</psdi:grid>


</form>

</body>
</html>


<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\buyer\favitems.jsp -->
