<!-- begin jsp\app\rfq\creatpo.jsp   -->
<%--
*********************************************************************************************************
Name: viewhist.jsp

View Status History Form.
This page is used to provide a list of status changes for Purchase Requisitions.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="RFQInput" parentmbo="RFQVendor" relationship="POFROMRFQINPUT" classname="psdi.jsp.beans.MboSetBean" />


<psdi:handlerequest classname="psdi.jsp.app.rfq.CreatePOHandler" />


<html>
<head>
<title>MAXIMO - Request for Quotation - Create PO</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Create PO" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			Create a PO be either entering a unique number in the PO field or by selecting Autonumber.  
			<br>Select&nbsp; <b>OK</b> when finished.
			</td>
		</tr>
	</table>	
</psdi:helpgrid>

<form name="mainForm" method="post" action="createpo.jsp">
<psdi:table id="createpo_rfq_tbl"
	mbosetid="RFQInput"
	rowsperpage="15"
	form="mainForm">

		<psdi:tablebody norowmsg="No rows found.">
		  <psdi:columntextinput  description="PO" 		mboattribute="ponum" size="10" sortable="false"  align="center" width="80"/>
		  <psdi:columntextinput  description="Description" 	mboattribute="description" size="169" sortable="false"  align="center" width="900"/>
		</psdi:tablebody>

	<psdi:grid id="buttongrid3" buttons="3" buttonwidth="120,80,80" form="mainForm">
		<psdi:button text="Autonumber" name="autonumber" />
		<psdi:button text="OK" name="ok" default="true" />
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\creatpo.jsp   -->