<!-- begin jsp\app\pr\viewpr.jsp.   -->
<%--
*********************************************************************************************************
Name: viewpr.jsp

ViewPR Form.
This page is used to provide a list of the details, terems and conditions and ship to and reply to information for an PR.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="viewPRLines" parentmbo="rec" relationship="PRLINES" />

<psdi:handlerequest classname="psdi.jsp.app.po.ViewPRHandler" />

<html>

<head>
	<title>MAXIMO - Purchase Orders -  View PR Line Items</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="View PR Line Items" />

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
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewpr.jsp">
<psdi:table id="viewprlines_table"
	mbosetid="viewPRLines"
	rowsperpage="20"
	form="mainForm">

	<psdi:tablebody norowmsg="No PR lines found." enablefilter="open">
                  <psdi:columntextinput description="PO Line" mboattribute="polinenum" displaytype="DEFAULT" readonly="true" sortable="true" size="7" />
                  <psdi:columntextinput description="PR" mboattribute="prnum" displaytype="DEFAULT" readonly="true" sortable="true" size="7" />
                  <psdi:columntextinput description="PR Line" mboattribute="prlinenum" displaytype="DEFAULT" readonly="true" sortable="true" size="7" />
                  <psdi:columntextinput description="Item" mboattribute="itemnum" displaytype="DEFAULT" readonly="true" sortable="true" size="10"/>
                  <psdi:columntextinput description="Description" mboattribute="description" displaytype="DESCRIPTION" readonly="true" sortable="true" size="30" />
                  <psdi:columntextinput description="Quantity" mboattribute="orderqty" displaytype="DEFAULT" readonly="true" sortable="true" size="7"/>
                  <psdi:columntextinput description="Order Unit" mboattribute="orderunit" displaytype="DEFAULT" readonly="true" sortable="true" size="10"/>
                  <psdi:columntextinput description="Conversion" mboattribute="conversion" displaytype="DEFAULT" readonly="true" sortable="true" />
                  <psdi:columntextinput description="Unit Cost" mboattribute="unitcost" displaytype="DEFAULT" readonly="true" sortable="true" size="8"/>
                  <psdi:columntextinput description="Line Cost" mboattribute="linecost" displaytype="DEFAULT" readonly="true" sortable="true" size="8"/>
                  <psdi:columntextinput description="Required Date" mboattribute="reqdeliverydate" displaytype="DATE" readonly="true" size="15"/>
	</psdi:tablebody>
      <psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
            <psdi:button text="OK" 	name="ok" default="true" />
	</psdi:grid>
</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\pr\viewpr.jsp.   -->