<!-- begin jsp\app\receipts\selordsrvs.jsp. -->
<%--
*********************************************************************************************************
Name: selordsrvs.jsp

Allows the selection of Ordered Services.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Matrectrans bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="SERVRECEIPTINPUT"		classname="psdi.jsp.beans.MboSetBean" actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.receipts.SelOrdSrvsHandler" />

<html>
<head>
<title>MAXIMO - Receiving - Select Ordered Services</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Select Ordered Services" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>Select one or more values by checking the <IMG border="0" SRC="../../images/btn_subselectoff.gif">
			icon on the row(s) containing the value(s). To select all values check the 
			<IMG border="0" SRC="../../images/btn_subselectoff.gif"> icon on the header.</li>
			<li>Press <b>OK</b> to return with value(s).</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="selordsrvs.jsp?">
<psdi:table id="selordsrvs_table"
	mbosetid="virtualset"
	scope="sacontext"
	tabletype="multiselect"
	rowsperpage="200"
	form="mainForm"	>

		<psdi:grid id="buttongrid2" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

	
		<psdi:tablebody norowmsg="No ordered service lines found." pageselectall="true" >
			<psdi:columntextinput  description="Line" 			mboattribute="polinenum" sortable="false" readonly="true" width="35" size="2"/>
			<psdi:columntextinput  description="Description" 		mboattribute="description" sortable="false" readonly="true" displaytype="DESCRIPTION" width="228" size="39"/>			
			<psdi:columntextinput  description="Quantity Due" 		mboattribute="qtyrequested"    sortable="false"  width="80"/>
			<psdi:columntextinput  description="Quantity Ordered" 	mboattribute="orderqty" sortable="false" readonly="true" width="80"/>
			<psdi:columntextinput  description="Line Cost Due" 	 	mboattribute="currencyamttorcv" sortable="false" readonly="true"/>
			<psdi:columntextinput  description="Line Cost Ordered" 	mboattribute="currencylinecost" sortable="false" readonly="true"/>
		    <psdi:columntextinput  description="Invoice #" 				mboattribute="invoicenum" sortable="false"  />
		    <psdi:columntextinput  description="Remarks" 			mboattribute="remark" sortable="false"  width="237" size="41"/>
		</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok"  default="true" />
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\receipts\selordsrvs.jsp -->
