<!-- begin jsp\app\receipts\roteqnum.jsp-->
<%--
*********************************************************************************************************
Name: roteqnum.jsp

Allows the selection of Rotating Items

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<%--  Matrectrans bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="EQUIPMENTINPUT"	classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.receipts.RotatingItemsHandler" />


<html>
<head>
<title>MAXIMO - Receiving - Receive Rotating Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Receive Rotating Items" />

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
			 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
			<li>Enter an equipment number.  To generate one, click &nbsp;<b>Autonumber</b>.</li>
			<li>To apply an item assembly structure to an equipment record, click <IMG border="0" SRC="../../images/btn_applyias.gif">.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>


<form name="mainForm" method="post" action="roteqnum.jsp">
<psdi:table id="rotatingitems_table"
	mbosetid="virtualset"
	form="mainForm"
	scope="sacontext"
	rowsperpage="20"
	vspacing="10">
		<psdi:tablebody norowmsg="No rotating items found.">
			<psdi:columntextinput  description="Equipment"	mboattribute="eqnum" sortable="false" />
			<psdi:columntextinput  description="Description" mboattribute="description" sortable="false" displaytype="DESCRIPTION" />
			<psdi:columntextinput  description="Item" mboattribute="itemnum"  readonly="true" size="10" sortable="false"/>
			<psdi:columntextinput  description="Unit Cost" mboattribute="unitcost"  readonly="true" sortable="false"/>
			<psdi:columntextinput  description="GL Account" mboattribute="glaccount" sortable="false" />
			<psdi:columntextinput  description="Serial #"   mboattribute="serialnum" sortable="false" />
			<psdi:columndefinition columntype="returnrow"  parameters="applyias,row" returnvalues="{1}" image="../../images/btn_applyias.gif" imagealttextkey="applyias" />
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

<!-- end jsp\app\receipts\roteqnum.jsp -->
