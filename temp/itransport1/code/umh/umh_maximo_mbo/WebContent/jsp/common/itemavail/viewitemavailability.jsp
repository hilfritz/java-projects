<!-- begin jsp\common\viewitemavailability.jsp.   -->
<%--
*********************************************************************************************************
Name: viewitemavailability.jsp

View Item Availability.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.itemavail.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

	<psdi:usembosetbean scope="sacontext" 	id="item" 			mboname="ITEM" 																classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
	<psdi:usembosetbean scope="sacontext" 	id="alllocations" 	mboname="INVENTORY" 														classname="psdi.jsp.beans.MboSetBean" />
	<psdi:usembosetbean scope="sacontext" 	id="alllots" 		mboname="INVBALANCES"  														classname="psdi.jsp.beans.MboSetBean" />
	<psdi:usembosetbean scope="sacontext" 	id="balances" 		mboname="INVBALANCES"  														classname="psdi.jsp.beans.MboSetBean" />
	<psdi:usembosetbean scope="sacontext" 	id="purchasing" 					 		relationship="POLINE_NOHIST"  	parentmbo="item"	classname="psdi.jsp.beans.MboSetBean" />
	<psdi:usembosetbean scope="sacontext" 	id="alternates" 					  		relationship="ALTITEM"			parentmbo="item"	classname="psdi.jsp.beans.MboSetBean" />
	<psdi:usembosetbean scope="sacontext" 	id="reservations" 						  	relationship="INVRESERVE"		parentmbo="item"	classname="psdi.jsp.beans.MboSetBean" />
	<psdi:usembosetbean scope="sacontext" 	id="purchasing2" 							relationship="PRLINE_NOHIST"  	parentmbo="item"	classname="psdi.jsp.beans.MboSetBean" />

	<!-- Handler for page -->
	<psdi:handlerequest classname="psdi.jsp.common.itemavail.ViewItemAvailabilityHandler" />

<html>

<head>
<title>MAXIMO - Inventory - View Item Availability</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="View Item Availability" />

<%@ include file="../../common/system/menubar.jsp" %>

	<psdi:tabgroup tabcount="5" id="itemavail" type="table" param="tabletab" left="15">
			<psdi:tab
				tabid="alllocations"
				default="true"
				text="All Locations"
				href="viewitemavailability.jsp?tabletab=alllocations"/>

			<psdi:tab
				tabid="alllots"
				text="All Lots"
				href="viewitemavailability.jsp?tabletab=alllots"/>

			<psdi:tab
				tabid="purchasing"
				text="Purchasing"
				href="viewitemavailability.jsp?tabletab=purchasing"/>

			<psdi:tab
				tabid="alternates"
				text="Alternates"
				href="viewitemavailability.jsp?tabletab=alternates"/>

			<psdi:tab
				tabid="reservations"
				text="Reservations"
				href="viewitemavailability.jsp?tabletab=reservations"/>

	</psdi:tabgroup>

<psdi:tabbody tabgroup="itemavail" tabid="alllocations" include="alllocations.jsp" />
<psdi:tabbody tabgroup="itemavail" tabid="alllots" 		include="alllots.jsp" />
<psdi:tabbody tabgroup="itemavail" tabid="purchasing" 	include="purchasing.jsp" />
<psdi:tabbody tabgroup="itemavail" tabid="alternates" 	include="alternates.jsp" />
<psdi:tabbody tabgroup="itemavail" tabid="reservations" include="reservations.jsp" />

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\viewitemavailability.jsp.   -->