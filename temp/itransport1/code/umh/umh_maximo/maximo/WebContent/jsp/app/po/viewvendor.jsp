<!-- begin jsp\app\po\viewvendor.jsp.   -->
<%--
*********************************************************************************************************
Name: orderunits.jsp

Add/Modify Order Units Dialog for the purchasing apps.

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext"	id="viewvendor"	mboname="INVVENDOR" parentmbo="polines" relationship="INVVENDOR"	 classname="psdi.jsp.beans.MboSetBean"  actionset="true"/>

<!-- Handler for page -->
<psdi:handlerequest classname="psdi.jsp.app.po.ViewVendorHandler" />

<html>
<head>
	<title>MAXIMO - Purchase Orders -  View Vendor Analysis</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="View Vendor Analysis" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
			 or click the &nbsp<IMG border="0" SRC="../../images/qf_find.gif"> icon.</li>
			<li>To view the details for a vendor click on the 
			<img border="0" SRC="../../images/img_row_unselect.gif"> 
			icon next to the vendor.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewvendor.jsp">
<psdi:grid id="grid1"  border="true" form="mainForm" height="190">

	<psdi:grid id="grid2" colwidths="100,90,90,90,80,90,100,90,232" border="true"  form="mainForm">
		<psdi:textinput label="Item:"			gridrow="1" gridcol="2"	mbosetid="polines"	mboattribute="itemnum"	 readonly="true"/>
		<psdi:textinput title="Item Description" gridrow="1" gridcol="3" mbosetid="polines" mboattribute="item.description" displaytype="DESCRIPTION" readonly="true"/>
	</psdi:grid>

<psdi:table id="ViewVendorTable"
    mbosetid="viewvendor"
    scope="sacontext"
    rowsperpage="10"
    tabletype="editablenodelete"
    form="mainForm"
	vspacing="30"
	width="962">

    <psdi:tablebody norowmsg="No items found." enablefilter="open">
                <psdi:columndefinition description="Vendor"			dataattribute="vendor"  		sortable="true" />
                <psdi:columndefinition description="Manufacturer"	dataattribute="manufacturer" 		sortable="true" />
                <psdi:columndefinition description="Model"			dataattribute="modelnum" 		sortable="true" />
                <psdi:columndefinition description="Catalog #"			dataattribute="catalogcode"  		sortable="true" />
                <psdi:columndefinition description="Total # Complete POs"			dataattribute="noofcompletepos"  	sortable="false" width="85"/> 				<psdi:columndefinition description="Last Price"			dataattribute="lastcost" 		sortable="true" />
                <psdi:columndefinition description="Last Order Date"			dataattribute="lastdate"  		sortable="true" />
                <psdi:columndefinition description="Promised Delivery Time"	dataattribute="promdeliverytime" 		sortable="true" width="100"/>
                <psdi:columndefinition description="Agreement PO"			dataattribute="agreementponum"  		sortable="false"  />
    </psdi:tablebody>

    <psdi:tabledetails>

          <psdi:grid id="3" border="true" colwidths="100,100,160,100,160,100,150,92" gridpadding="10" form="mainForm" height="140">
                <psdi:textinput label="Vendor:"	  			gridrow="1" gridcol="2" mbosetid="viewvendor"		mboattribute="vendor"	readonly="true"/>
                <psdi:textinput label="Total # of Complete POs:" gridrow="1" gridcol="4" mbosetid="viewvendor"		mboattribute="noofcompletepos"	readonly="true"/>
                <psdi:textinput label="Promised Delivery Time:" gridrow="1" gridcol="6" mbosetid="viewvendor"		mboattribute="promdeliverytime"	readonly="true"/>
                <psdi:textinput label="Quantity Received:"		gridrow="1" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyreceived"	readonly="true"/>

                <psdi:textinput label="Manufacturer:"		gridrow="2" gridcol="2" mbosetid="viewvendor"  		mboattribute="manufacturer"		readonly="true"/>
                <psdi:textinput label="Last Price:" 		gridrow="2" gridcol="4" mbosetid="viewvendor"		mboattribute="lastcost"	readonly="true"/>
                <psdi:textinput label="Last Delivery Time:" gridrow="2" gridcol="6" mbosetid="viewvendor"		mboattribute="lastdeliverytime"	readonly="true"/>
                <psdi:textinput label="Quantity Received YTD:"	gridrow="2" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyreceivedytd" readonly="true"/>

                <psdi:textinput label="Model:" 					gridrow="3" gridcol="2" mbosetid="viewvendor"		mboattribute="modelnum"			displaytype="DEFAULT"  readonly="true"/>
                <psdi:textinput label="Currency:" 				gridrow="3" gridcol="4" mbosetid="viewvendor"		mboattribute="MANUFACTURER.currencycode"	readonly="true"/>
                <psdi:textinput label="Average Delivery Time:" 	gridrow="3" gridcol="6" mbosetid="viewvendor"		mboattribute="avgdeliverytime"	readonly="true"/>
                <psdi:textinput label="Quantity Rejected:"		gridrow="3" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyrejected" readonly="true"/>

                <psdi:textinput label="Catalog #:" 				gridrow="4" gridcol="2" mbosetid="viewvendor"		mboattribute="catalogcode"	readonly="true"/>
                <psdi:textinput label="Last Order Date:" 		gridrow="4" gridcol="4" mbosetid="viewvendor"		mboattribute="lastdate"	readonly="true"/>
                <psdi:textinput label="Percent on Time:" 		gridrow="4" gridcol="6" mbosetid="viewvendor"		mboattribute="percentontime"	readonly="true"/>
                <psdi:textinput label="Quantity Rejected YTD:"	gridrow="4" gridcol="8" mbosetid="viewvendor"  		mboattribute="qtyrejectedytd" readonly="true"/>

                <psdi:textinput label="Order Unit:"				gridrow="5" gridcol="2" mbosetid="viewvendor"		mboattribute="orderunit"	readonly="true"/>
                <psdi:textinput label="Agreement PO:" 			gridrow="5" gridcol="4" mbosetid="viewvendor"		mboattribute="agreementponum"	readonly="true"/>
                <psdi:textinput label="Percent Rejected:"		gridrow="5" gridcol="8" mbosetid="viewvendor"  		mboattribute="percentrejected" readonly="true"/>

                <psdi:textinput label="Conversion:"				gridrow="6" gridcol="2" mbosetid="viewvendor"		mboattribute="conversion"	readonly="true"/>
                <psdi:textinput label="Agreement Type:" 		gridrow="6" gridcol="4" mbosetid="viewvendor"		mboattribute="agreementpotype"	readonly="true"/>
                <psdi:textinput label="Percent Rejected YTD:"	gridrow="6" gridcol="8" mbosetid="viewvendor"  		mboattribute="percentrejectedytd" readonly="true"/>

                <psdi:grid id="TblButtons2"  buttons="2" buttonwidth="120,80" form="mainForm" top="140">
                      <psdi:button text="Set Primary Vendor" 	buttonlink="polines.jsp?actions=setprimary"	name="setprimary"/>
                      <psdi:tablebutton text="Done" 		buttontype="close"/>
                </psdi:grid>

          </psdi:grid>

    </psdi:tabledetails>
</psdi:table>

    <psdi:grid id="grid5" buttons="1" form="mainForm" top="60">
         <psdi:button text="OK" 		name="ok" default="true" />
    </psdi:grid>

</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\viewvendor.jsp.   -->