<!-- begin jsp\app\inventor\viewvendor.jsp.   -->
<%--
*********************************************************************************************************
Name: orderunits.jsp

Add/Modify Order Units Dialog for the purchasing apps.

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext"	id="viewvendor"	mboname="INVVENDOR" parentmbo="rec" relationship="INVVENDOR"	 classname="psdi.jsp.beans.MboSetBean"  actionset="true"/>

<!-- Handler for page -->
<psdi:handlerequest classname="psdi.jsp.app.inventor.ViewVendorHandler" />

<html>
<head>
	<title>MAXIMO - Inventory -  View Vendor Analysis</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="View Vendor Analysis" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="viewvendor.jsp">

<psdi:grid id="grid1"  border="true" form="mainForm"	vspacing="-10">
	<psdi:table id="ViewVendorTable"
		mbosetid="viewvendor"
		scope="sacontext"
		rowsperpage="18"
		tabletype="editable"
		form="mainForm"
		vspacing="10">

		<psdi:tablebody norowmsg="No items found." enablefilter="open">
				<psdi:columndefinition description="Vendor"			dataattribute="vendor"  		sortable="true" />
				<psdi:columndefinition description="Manufacturer"	dataattribute="manufacturer" 		sortable="true" />
				<psdi:columndefinition description="Model"			dataattribute="modelnum" 		sortable="true" />
				<psdi:columndefinition description="Catalog #"			dataattribute="catalogcode"  		sortable="true" />
				<psdi:columndefinition description="Total # Complete PO's"			dataattribute="noofcompletepos"  	sortable="false" width="85"/> 				<psdi:columndefinition description="Last Price"			dataattribute="lastcost" 		sortable="true" />
				<psdi:columndefinition description="Last Order Date"			dataattribute="lastdate"  		sortable="true" />
				<psdi:columndefinition description="Promised Delivery Time"	dataattribute="promdeliverytime" 		sortable="true" width="85"/>
				<psdi:columndefinition description="Agreement #"			dataattribute="agreementponum"  		sortable="false" />
		</psdi:tablebody>

		<psdi:tabledetails>

			<psdi:grid id="3" border="true" colwidths="100,100,160,100,160,100,150,90" gridpadding="10" form="mainForm">

				<psdi:textinput label="Vendor:"	  			gridrow="1" gridcol="2" mbosetid="viewvendor"		mboattribute="vendor"	readonly="true"/>
				<psdi:textinput label="Total # of Complete PO's:" gridrow="1" gridcol="4" mbosetid="viewvendor"		mboattribute="noofcompletepos"	readonly="true"/>
				<psdi:textinput label="Promised Delivery Time:" gridrow="1" gridcol="6" mbosetid="viewvendor"		mboattribute="promdeliverytime"	readonly="true"/>
				<psdi:textinput label="Quantity Received:"		gridrow="1" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyreceived"	readonly="true"/>


				<psdi:textinput label="Manufacturer:"		gridrow="2" gridcol="2" mbosetid="viewvendor"  		mboattribute="manufacturer"		readonly="true"/>
				<psdi:textinput label="Last Price:" 		gridrow="2" gridcol="4" mbosetid="viewvendor"		mboattribute="lastcost"	readonly="true"/>
				<psdi:textinput label="Last Delivery Time:" gridrow="2" gridcol="6" mbosetid="viewvendor"		mboattribute="lastdeliverydate"	readonly="true"/>
				<psdi:textinput label="Quantity Received YTD:"	gridrow="2" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyreceivedytd" readonly="true"/>

				<psdi:textinput label="Model:" 					gridrow="3" gridcol="2" mbosetid="viewvendor"		mboattribute="modelnum"			displaytype="DEFAULT" readonly="true"/>
				<psdi:textinput label="Last Order Date:" 		gridrow="3" gridcol="4" mbosetid="viewvendor"		mboattribute="lastdate"	readonly="true"/>
				<psdi:textinput label="Average Delivery Time:" 	gridrow="3" gridcol="6" mbosetid="viewvendor"		mboattribute="avgdeliverytime"	readonly="true"/>
				<psdi:textinput label="Quantity Rejected:"		gridrow="3" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyrejected" readonly="true"/>


				<psdi:textinput label="Catalog #:" 				gridrow="4" gridcol="2" mbosetid="viewvendor"		mboattribute="catalogcode"	readonly="true"/>
				<psdi:textinput label="Agreement PO:" 			gridrow="4" gridcol="4" mbosetid="viewvendor"		mboattribute="agreementponum"	readonly="true"/>
				<psdi:textinput label="Percent on Time:" 		gridrow="4" gridcol="6" mbosetid="viewvendor"		mboattribute="percentontime"	readonly="true"/>
				<psdi:textinput label="Quantity Rejected YTD:"	gridrow="4" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyrejectedytd" readonly="true"/>


				<psdi:textinput label="Currency:" 				gridrow="5" gridcol="2" mbosetid="viewvendor"		mboattribute="MANUFACTURER.currencycode"	readonly="true"/>
				<psdi:textinput label="Agreement Type:" 		gridrow="5" gridcol="4" mbosetid="viewvendor"		mboattribute="agreementpotype"	readonly="true"/>
				<psdi:textinput label="% Rejected:"				gridrow="5" gridcol="8" mbosetid="viewvendor"  		mboattribute="percentrejected" readonly="true"/>

				<psdi:textinput label="% Rejected YTD:"				gridrow="6" gridcol="8" mbosetid="viewvendor"  		mboattribute="percentrejectedytd" readonly="true"/>

				<psdi:grid id="TblButtons2"  buttons="1" form="mainForm" top="140">
					<psdi:tablebutton text="Done" 		buttontype="close"/>
				</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid5" buttons="1" form="mainForm" >
		<psdi:button text="OK" 		name="ok" default="true" />
	</psdi:grid>

</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\viewvendor.jsp.   -->