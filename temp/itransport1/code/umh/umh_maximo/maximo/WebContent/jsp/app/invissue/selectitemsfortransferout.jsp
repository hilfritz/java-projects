<!-- begin jsp\app\invissue\selectitemsfortransferout.jsp. -->
<%--
*********************************************************************************************************
Name: selectitemsfortransferout.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="invbalancesout"  mboname="INVBALANCES"			parentmbo="rec" 					relationship="INVBALANCESOUT" 			classname="psdi.jsp.beans.MboSetBean"		 actionset="true"	/>
<psdi:handlerequest classname="psdi.jsp.app.invissue.SelectItemsForTransferOut" />


<html>

<head>
	<title>MAXIMO - Issues And Transfers - Select Items For Transfer</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Select Items For Transfer" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selectitemsfortransferout.jsp">

<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

<psdi:table id="invbalancesout_Table"
	mbosetid="invbalancesout"
	scope="sacontext"
	rowsperpage="20"
	tabletype="multiselect"
	form="mainForm">


			<psdi:tablebody norowmsg="No items found." enablefilter="true"	enablefilter="open">
					<psdi:columndefinition description="Item" 		  	 			dataattribute="itemnum" 				sortable="true" />
					<psdi:columndefinition description="Description" 				dataattribute="item.description" 		sortable="true" />
					<psdi:columndefinition description="Bin"  		  	 			dataattribute="binnum"  				sortable="true" />
					<psdi:columndefinition description="Lot" 					  	dataattribute="lotnum"  				sortable="true" />
					<psdi:columndefinition description="Current Balance"  	   		dataattribute="curbal" 					sortable="true" />
					<psdi:columndefinition description="Manufacturer Lot#"    		dataattribute="invlot.mfglotnum"    	sortable="false" />
					<psdi:columndefinition description="Shelf Life"  		   		dataattribute="invlot.shelflife"  	 	sortable="false" />
					<psdi:columndefinition description="Expiration Date"      		dataattribute="invlot.useby" 			sortable="false" />
			</psdi:tablebody>

		<psdi:grid id="grid5" buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\invissue\selectitemsfortransferout.jsp. -->