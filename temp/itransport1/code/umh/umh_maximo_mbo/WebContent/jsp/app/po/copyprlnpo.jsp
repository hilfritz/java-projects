<!-- begin jsp\app\po\copyprlnpo.jsp. -->
<%--
*********************************************************************************************************
Name: copyprlnpo.jsp

Correct comment needed here.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="PRLines" mboname="PRLINE"  relationship="PRLINE" classname="psdi.jsp.app.po.PRLineBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.po.PRLineToPOHandler" />

<html>
<head>
	<title>MAXIMO - Purchase Orders - Copy PR Line Items To PO</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<psdi:dialogtitle title="Copy PR Line Items To PO" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

<form name="mainForm" method="post" action="copyprlnpo.jsp">
<psdi:table id="polines_table"
    mbosetid="PRLines"
    scope="sacontext"
    startrow="0"
    rowsperpage="200"
    form="mainForm"
    tabletype="multiselect"
	vspacing="10">

		<psdi:grid id="grid6" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="copytopo" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>
	
    <psdi:tablebody norowmsg="No PR lines found." pageselectall="true" enablefilter="open">
          <psdi:columndefinition description="PR" dataattribute="prnum" sortable="true"  />
          <psdi:columndefinition description="Vendor" dataattribute="pr.vendor" sortable="false" showfilterfield="true"/>
          <psdi:columndefinition description="Item" dataattribute="itemnum" sortable="true" />
          <psdi:columndefinition description="Description" dataattribute="description" sortable="true" />
          <psdi:columndefinition description="Quantity" dataattribute="orderqty" sortable="true"  />
          <psdi:columndefinition description="Storeroom" dataattribute="storeloc" sortable="true" />
	      <psdi:columndefinition description="Work Order" dataattribute="refwo" sortable="true"  />
          <psdi:columndefinition description="Requested By" dataattribute="requestedby" sortable="true" />
          <psdi:columndefinition description="Required Date" dataattribute="reqdeliverydate" sortable="true"  />
    </psdi:tablebody>

    <psdi:grid id="grid5" buttons="2" form="mainForm" >
              <psdi:button text="OK" name="copytopo" default="true" />
              <psdi:button text="Cancel" name="cancel"  />
	</psdi:grid>

</psdi:table>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\copyprlnpo.jsp. -->