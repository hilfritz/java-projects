<!-- begin jsp\app\receipts\apprmatrcpts.jsp. -->
<%--
*********************************************************************************************************
Name: apprmatrcpts.jsp

Action tab for the Approving Material receipts.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<%--  Servrectrans bean --%>
<psdi:usembosetbean scope="sacontext" id="apprmatrcpts"  parentmbo="rec" relationship="UNAPPROVEDMATRECTRANS" 	classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.receipts.ApprMatRcptsHandler" />

<html>
<head>
<title>MAXIMO - Receiving - Approve Material Receipts</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Approve Material Receipts" />

<%@ include file="../../common/system/menubar.jsp" %>
<form name="mainForm" method="post" action="apprmatrcpts.jsp?">

    <psdi:tabgroup id="apprcpts" tabcount="2" type="table" param="tabletab"  left="15">
                    <psdi:tab
                        tabid="srvrcpts"
                       	text="Approve Service Receipts"
                        href="apprsrvrcpts.jsp?tabletab=srvrcpts"
                        default="true"/>
                   <psdi:tab
                        tabid="matrcpts"
                        text="Approve Material Receipts"
						href="apprmatrcpts.jsp?tabletab=matrcpts&init=true" />
    </psdi:tabgroup>

<psdi:grid id="grid1" vspacing="0" left="15" border="true" colwidths="980">
<psdi:tabbody tabgroup="apprcpts" tabid="matrcpts" >
<br>
<psdi:table id="apprmatlrcpts_table"
      mbosetid="apprmatrcpts"
      scope="sacontext"
      tabletype="multiselect"
      rowsperpage="200"
      form="mainForm"
      width="950">

  		<psdi:grid id="buttongrid2" buttons="2" colwidths="950" form="mainForm" >
			<psdi:button text="OK" 				name="apprmatrcpts" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

            <psdi:tablebody norowmsg="No material receipts found." enablefilter="true" pageselectall="true">
                        <psdi:columndefinition description="Description" 			 	dataattribute="description" sortable="false"/>
                        <psdi:columndefinition description="Quantity" 			 		dataattribute="receiptquantity" sortable="false"/>
                        <psdi:columndefinition description="Unit Cost"	 			 	dataattribute="pounitcost" sortable="false"/>
                        <psdi:columndefinition description="Line Cost" 				 	dataattribute="polinecost" sortable="false"/>
		</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="2" colwidths="950" form="mainForm">
 	   	<psdi:button text="OK" name="apprmatrcpts" default="true"/>
  	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
</psdi:tabbody>
<br>
</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\receipts\apprmatrcpts.jsp -->
