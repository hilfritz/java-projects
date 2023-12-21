<!-- begin jsp\app\buyer\mktplcprice.jsp-->

<%-- 
*************************************************************************************
Name	:	price.jsp
	
This page displays the price and availability information for a marketplace item
	
Copyright 2000 PSDI and MRO.com, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.buyer.* " %>

<%@ include file="../../common/system/header.jsp" %>



<!-- favorites bean -->
<psdi:usembosetbean scope="sacontext" id="favorites" mboname="MRLINE" classname="psdi.jsp.app.buyer.FavoriteItemsBean"/>

<!-- availability bean -->
<psdi:usembosetbean scope="sacontext" id="availability" classname="psdi.jsp.app.buyer.MktplcPriceBean"/>

<psdi:handlerequest classname="psdi.jsp.app.buyer.MktplcPriceHandler"/>


<html>

<head>
	<!-- import the style sheets -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">

	<title>MAXIMO - Desktop Requisitions -  Price and Availability</title>	
</head>

<body>


<%-- menu bar includes --%>
<psdi:dialogtitle title="Price and Availability" /> 
<%@ include file="../../common/system/menubar.jsp" %>


	<psdi:grid id="helpgrid" colwidths="980" left="14" height="100" border="true">

		<table width="97%" align="center">
			<tr>    
				<td class="help">
					<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This screen shows the quantity available and cost for the specified vendor.
					<hr>
				</td>
			</tr>			
			<tr>    
				<td class="help">
					To add an item to your requisition, <b>enter a quantity</b> and optionally a Date Needed.</li>
					<b>Click Add to Requisition</b> to add the item(s) to your requisition
				</td>
			</tr>			
		</table>

	</psdi:grid>

<br>



<form name="mainForm" action="mktplcprice.jsp" method="post">


<psdi:grid id="grid1" left="14" vspacing="0" border="true">
	<br>

	<psdi:table id="availtable"
			mbosetid="availability" 
			scope="sacontext" 
			rowsperpage="15" 
			tabletype="dataonly">

			<psdi:tablebody norowmsg="No price and availability data found." nohighlight="true"> 
				<psdi:columndefinition columntype="data"	description="Catalog #"		dataattribute="catalogcode" 	sortable="false"/>  
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="item_description" 	sortable="false"/>  
				<psdi:columndefinition columntype="data"	description="Qty Available"	dataattribute="availqty" 	sortable="false"/>  
				<psdi:columndefinition columntype="data"	description="Unit"		dataattribute="orderunit" 	sortable="false"/> 
				<psdi:columndefinition columntype="data"	description="Unit Cost"		dataattribute="price"   	sortable="false"/>
				<psdi:columndefinition columntype="data"	description="Availability"	dataattribute="availabledate" 	sortable="false"/>  
				<psdi:columndefinition columntype="input"	description="Qty"		parameters="qty_"		returnvalues="6"   sortable="false"/>  
				<psdi:columndefinition columntype="input"	description="Date Needed"	parameters="dateneeded_"	returnvalues="11"  sortable="false"/>  
			</psdi:tablebody>

			<psdi:grid id="buttongrid2" buttons="1" left="8" buttonwidth="150"	form="mainForm">
				<psdi:button text="Add to Requisition" name="add"/> 
				<input type="hidden" name="databean" value="availability">
				<input type="hidden" name="mrlinebean" value="favorites">
				<input type="hidden" name="mrlinerow" value="<%= request.getParameter("priceavail") %>">
			</psdi:grid>

	</psdi:table>

	<psdi:grid id="buttongrid3" buttons="1" buttonwidth="100" form="mainForm">
		<psdi:button text="Cancel" name="cancel" default="true"/> 
	</psdi:grid>

</psdi:grid>



</form>

<br>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\mktplcprice.jsp-->
