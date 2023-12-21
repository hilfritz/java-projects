<!-- begin jsp\app\rfq\createcopytopo.jsp   -->
<%-- 
*********************************************************************************************************
Name: createcopytopo.jsp

Create/Copy to PO Form.
This page is used to provide...

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
		 
<%@ include file="../../common/system/header.jsp" %>


<!--  RFQ Vendor bean -->
<psdi:usembosetbean scope="sacontext" id="RFQVendor" mboname="RFQVENDOR" parentmbo="rec" relationship="RFQVENDOR" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.rfq.CreateCopyToPOHandler" />

<html>
<head>
<title>MAXIMO - Request for Quotation - Create/Copy to PO</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>   
 
<body>
<psdi:dialogtitle title="Create/Copy to PO" /> 
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="rfqtopo.jsp">
<psdi:grid id="grid1" left="14" border="true" height="150" colwidths="970">
&nbsp;

	<psdi:grid id="grid2" left="16" colwidths="102,100,400,118,27,192" form="mainForm"  gridpadding="1" left="15"> 			
			<psdi:textinput label="PO for Vendor:"    	gridrow="1"	gridcol="2" 	mbosetid="RFQVendor"	mboattribute="vendor"  	displaytype="DEFAULT" />
		</psdi:grid>
<br><br>
	
	<psdi:grid id="Tblbuttons1" buttons="2" form="mainForm" left="0"  colwidths="970" > 
		<psdi:button text="OK" name="createpo" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
	
	</psdi:grid>
</form>
		
</body>     
</html>      
 
<%@ include file="../../common/system/footer.jsp" %>		
<!-- end jsp\app\rfq\createcopytopo.jsp   -->