<!-- begin jsp\app\multisite\inventory.jsp. -->
<%--
*********************************************************************************************************
Name: inventory.jsp

Page to display inventoryoptions  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%--   virtualset bean --%>
<psdi:usembosetbean  scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUTINVENTORYDEFAULTS"   actionset="true"/>

<psdi:usembosetbean scope="sacontext" id="virtualset_site" parentmbo="rec" relationship="MAXVARINPUTINVENTORYCOST"   actionset="true" classname="psdi.jsp.beans.MaxVarInputSetBean"/>

<%-- Handler --%>
<psdi:handlerequest classname="psdi.jsp.app.multisite.InventoryOptionsHandler" />

<html>
<head>
<title>MAXIMO - Multisite Setup - Inventory Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Inventory Options" />

<%@ include file="../../common/system/menubar.jsp" %>

<psdi:tabgroup id="inventory" tabcount="3" type="table" param="tabletab" left ="15">
	   <psdi:tab
		default="true"
		tabid="inventorydefaults"
		text="Inventory Defaults"
		href="inventory.jsp?tabletab=inventorydefaults" />

	<psdi:tab
		tabid="reorder"
		text="Reorder"
		href="inventory.jsp?tabletab=reorder" />


	<psdi:tab
		tabid="inventorycosts"
		text="Inventory Costs"
		href="inventory.jsp?tabletab=inventorycosts" />
</psdi:tabgroup>
		
	<psdi:tabbody tabgroup="inventory" tabid="inventorydefaults" include="inventorydefaults.jsp"/>
	<psdi:tabbody tabgroup="inventory" tabid="reorder" include="reorder.jsp" />
	<psdi:tabbody tabgroup="inventory" tabid="inventorycosts" include="inventorycosts.jsp" />

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\inventory.jsp. -->
