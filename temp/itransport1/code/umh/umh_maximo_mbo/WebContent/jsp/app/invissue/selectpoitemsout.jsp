<!-- begin jsp\app\inventor\selectpoitemsout.jsp. -->
<%--
*********************************************************************************************************
Name: selectpoitemsout.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="polineout"  mboname="POLINE"			parentmbo="rec" 						relationship="POLINEOUT" 	 			classname="psdi.jsp.beans.MboSetBean" 	actionset="true"  />

<psdi:handlerequest classname="psdi.jsp.app.invissue.SelectPoItemsOut" />

<html>

<head>
	<title>MAXIMO - Issues And Transfers - Select PO Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Select PO Items" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="selectpoitemsout.jsp">
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

	<psdi:table id="polineout_table"
	mbosetid="polineout"
	scope="sacontext"
	rowsperpage="20"
	form="mainForm"
	tabletype="multiselect">



			<psdi:tablebody norowmsg="No PO items found."	enablefilter="open">
					<psdi:columndefinition description="PO" 		  	 		dataattribute="ponum" 				sortable="true" width="10%"/>
					<psdi:columndefinition description="Line" 		  	   	dataattribute="polinenum" 			sortable="true" width="10%"/>
					<psdi:columndefinition description="Item" 		  	 		dataattribute="itemnum" 		 	sortable="true" width="10%"/>
					<psdi:columndefinition description="Description" 			dataattribute="item.description" 	sortable="false" width="30%"/>
					<psdi:columndefinition description="Quantity Ordered"   	dataattribute="orderqty"  			sortable="true" width="10%"/>
					<psdi:columndefinition description="Quantity Transferred"   dataattribute="receivedqty"  		sortable="true" width="10%"/>
					<psdi:columndefinition description="To Storeroom"  	 		dataattribute="storeloc"  			sortable="true" width="10%"/>
					<psdi:columndefinition description="Unit Cost"  	 		dataattribute="unitcost"  			sortable="true" width="10%"/>
			</psdi:tablebody>

		<psdi:grid id="grid5" buttons="2" form="mainForm2"  >
			<psdi:button text="OK" 		name="ok" 			default="true" />
		 	<psdi:button text="Cancel" 	name="cancel" />
		</psdi:grid>

	</psdi:table>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\selectpoitemsout.jsp. -->