<!-- begin jsp\app\inventor\selectpoitemsin.jsp. -->
<%--
*********************************************************************************************************
Name: selectpoitems.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="polinein"   mboname="POLINE"			parentmbo="rec" 						relationship="POLINEIN" 	 			classname="psdi.jsp.beans.MboSetBean" 	actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.invissue.SelectPoItemsIn" />

<html>

<head>
	<title>MAXIMO - Issues And Transfers - Select PO Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Select PO Items" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="selectpoitemsin.jsp">
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

<psdi:table id="polinein_table"
	mbosetid="polinein"
	scope="sacontext"
	rowsperpage="20"
	tabletype="multiselect"
	form="mainForm">



			<psdi:tablebody norowmsg="No PO items found."	enablefilter="open">
				<psdi:columndefinition description="PO" 		  	 		dataattribute="ponum" 				sortable="true"  width="10%"/>
				<psdi:columndefinition description="Line" 		  	   	dataattribute="polinenum" 			sortable="true"  width="10%"/>
				<psdi:columndefinition description="Item" 		  	 		dataattribute="itemnum" 		 	sortable="true"  width="10%"/>
				<psdi:columndefinition description="Description" 			dataattribute="item.description" 	sortable="false" width="30%"/>
				<psdi:columndefinition description="Quantity Ordered"   	dataattribute="orderqty"  			sortable="true"	 width="10%"/>
				<psdi:columndefinition description="Quantity Transferred"   dataattribute="receivedqty"  		sortable="true"  width="10%"/>
				<psdi:columndefinition description="From Storeroom"  	 	dataattribute="po.vendor"  		 	sortable="false" width="10%"/>
				<psdi:columndefinition description="Unit Cost"  	 		dataattribute="unitcost"  			sortable="true"  width="10%"/>
			</psdi:tablebody>

		<psdi:grid id="grid6" buttons="2" form="mainForm"   >
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

</psdi:table>



</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\selectpoitems.jsp. -->