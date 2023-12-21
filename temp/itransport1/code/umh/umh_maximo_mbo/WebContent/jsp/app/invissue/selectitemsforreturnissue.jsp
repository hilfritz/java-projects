<!-- begin jsp\app\inventor\selectitemsforreturnissue.jsp. -->
<%--
*********************************************************************************************************
Name: selectitemsforreturn.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* ,psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

	<psdi:usembosetbean scope="sacontext" id="returnissue" 		mboname="MATUSETRANS"			parentmbo="rec" 					relationship="MATUSETRANSRETURN"  		classname="psdi.jsp.beans.MboSetBean" 	actionset="true"/>

	<!-- Handler for page -->
	<psdi:handlerequest classname="psdi.jsp.app.invissue.SelectItemsForReturnIssue" />

<html>

<head>
	<title>MAXIMO - Issues And Transfers -  Select Items For Return</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Select Items For Return" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selectitemsforreturnissue.jsp">

<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

		<psdi:table id="invreserve_Table"
			mbosetid="returnissue"
			scope="sacontext"
			rowsperpage="20"
			form="mainForm"
			tabletype="multiselect"
			width="980">


				<psdi:tablebody norowmsg="No issued items found."	enablefilter="open">
						<psdi:columndefinition description="Item" 					 	dataattribute="itemnum" 		sortable="true" width="10%"/>
						<psdi:columndefinition description="Description"  		  	 	dataattribute="description"  	sortable="true" width="25%"/>
						<psdi:columndefinition description="Issued Quantity" 	  		dataattribute="quantity"  	   	sortable="true" width="13%"/>
				<psdi:columndefinition description="Returned Quantity" 	  	dataattribute="qtyreturned"  	sortable="true" width="10%"/>
						<psdi:columndefinition description="Issue To" 				  	dataattribute="issueto"  		sortable="true" width="10%"/>
						<psdi:columndefinition description="Work Order"  	   		 	dataattribute="refwo" 			sortable="true" width="10%"/>
						<psdi:columndefinition description="GL Debit Account"  		 	dataattribute="gldebitacct" 	sortable="true" width="12%"/>
						<psdi:columndefinition description="Issue Date"  			 	dataattribute="actualdate" 		sortable="true" width="12%"/>
				</psdi:tablebody>


			<psdi:grid id="grid6" buttons="2" form="mainForm">
				<psdi:button text="OK" name="ok" default="true"/>
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>

		</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\selectitemsforreturnissue.jsp. -->