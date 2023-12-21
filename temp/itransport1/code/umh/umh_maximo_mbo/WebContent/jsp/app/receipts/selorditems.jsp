<!-- begin jsp\app\receipts\selorditems.jsp. -->
<%--
*********************************************************************************************************
Name: selorditems.jsp

Allows the selection of Ordered Items.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<%--  Matrectrans bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualsetfind" parentmbo="rec" relationship="RECEIPTINPUTFIND"	classname="psdi.jsp.beans.MboSetBean" />

<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MATRECEIPTINPUT"	classname="psdi.jsp.beans.MboSetBean" actionset="true"/>


<psdi:handlerequest classname="psdi.jsp.app.receipts.SelOrdItemsHandler" />


<html>
<head>
<title>MAXIMO - Receiving - Select Ordered Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Select Ordered Items" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="SearchForm" method="post" action="selorditems.jsp">
<!-- Search Grid 1 -->
<psdi:grid id="grid1" border="true">

	<psdi:grid id="grid2" colwidths="110,130" form="SearchForm" >
			<psdi:textinput label="Storeroom:"	gridrow="1" gridcol="2"	mbosetid="virtualsetfind" mboattribute="storeloc"	lookup="storeroom"/>
	</psdi:grid>

	<psdi:grid id="grid3" buttons="1" form="SearchForm"  >
		<psdi:button text="Find" name="find" default="true" />
	</psdi:grid>
</psdi:grid>
</form>

<form name="mainForm" method="post" action="selorditems.jsp?">
<psdi:table id="selorditems_table"
	mbosetid="virtualset"
	form="mainForm"
	scope="sacontext"
	tabletype="multiselect"
	rowsperpage="200">

		<psdi:grid id="buttongrid2" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>


		<psdi:tablebody norowmsg="No ordered item lines found." pageselectall="true">
			<psdi:columntextinput  description="Line" 			mboattribute="polinenum" sortable="false" readonly="true" width="35" size="2"/>
			<psdi:columntextinput  description="Item" 				mboattribute="itemnum" sortable="false" readonly="true" width="60" size="7"/>
			<psdi:columntextinput  description="Description" 		mboattribute="description" sortable="false" readonly="true" displaytype="DESCRIPTION" width="228" size="36"/>
		    <psdi:columntextinput  description="Packing Slip #" 	mboattribute="packingslipnum" sortable="false"  width="100"/>
			<psdi:columntextinput  description="Storeroom" 		 	mboattribute="tostoreloc" sortable="false" readonly="true" width="80"/>
			<psdi:columntextinput  description="Quantity Due" 		mboattribute="qtyrequested"    sortable="false"  width="80"/>
			<psdi:columntextinput  description="Quantity Ordered" 	mboattribute="orderqty" sortable="false" readonly="true" width="80"/>
		    <psdi:columntextinput  description="Invoice" 			mboattribute="invoicenum" sortable="false"  width="80"/>
		    <psdi:columntextinput  description="Remarks" 			mboattribute="remark" sortable="false"  width="237" size="36"/>
		</psdi:tablebody>



	<psdi:grid id="buttongrid1" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\receipts\selorditems.jsp -->
