<!-- begin jsp\app\po\venitems.jsp. -->
<%--
*********************************************************************************************************
Name: venitems.jsp

Page to display vendor items
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--   virtualset bean --%>
<psdi:usembosetbean scope="sacontext" id="poline" parentmbo="rec"  relationship="POLINE" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec"  relationship="INVVENDOR" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.po.VenItemsHandler" />
<html>
<head>
<title>MAXIMO - Purchase Orders - Select Items from Vendor List</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Select Items From Vendor List" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

<form name="mainForm" method="post" action="venitems.jsp?">
	  <psdi:table id="virtualset1"
	  mbosetid="virtualset"
	  tabletype="multiselect"
	  rowsperpage="200"
      form="mainForm"
	  vspacing="10">

		<psdi:grid id="grid4" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

	  
	  <psdi:tablebody norowmsg="No items found." pageselectall="true" enablefilter="open" >
			  <psdi:columntextinput description="Item" mboattribute="itemnum" width="80" readonly="true"/>
			  <psdi:columntextinput description="Description" mboattribute="item.description" displaytype="DESCRIPTION" width="322" readonly="true" sortable="false"  showfilterfield="true"/>
			  <psdi:columntextinput description="Manufacturer" mboattribute="manufacturer" width="130" readonly="true" />
			  <psdi:columntextinput description="Quantity" mboattribute="orderQty" size="5" sortable="false"  align="center" width="66"/>
			  <psdi:columntextinput description="Model" mboattribute="modelnum" width="80" readonly="true"/>
			  <psdi:columntextinput description="Catalog #" mboattribute="catalogcode" width="80" readonly="true"/>
			  <psdi:columntextinput description="Order Unit" mboattribute="orderunit" width="80" readonly="true"/>
			  <psdi:columntextinput description="Unit Cost" mboattribute="lastcost" width="80" readonly="true"/>

	  </psdi:tablebody>
        <psdi:grid id="grid3" buttons="2" form="mainForm">
             <psdi:button text="OK" name="ok" default="true" />
             <psdi:button text="Cancel" name="cancel"  />
        </psdi:grid>

	</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\po\venitems.jsp. -->
