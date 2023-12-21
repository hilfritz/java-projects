<!-- begin jsp\app\inventor\selectreserveditems.jsp. -->
<%--
*********************************************************************************************************
Name: selectreserveditems.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="invreserve"  		mboname="INVRESERVE"			parentmbo="rec" 					relationship="INVRESERVE" 				classname="psdi.jsp.beans.MboSetBean" 	actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.invissue.SelectReservedItems" />


<html>

<head>
	<title>MAXIMO - Issues And Transfers - Select Reserved Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Select Reserved Items" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="selectreserveditems.jsp">

<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

  <psdi:table id="invreserve_Table"
		mbosetid="invreserve"
		scope="sacontext"
		rowsperpage="20"
		tabletype="multiselect"
		form="mainForm" >

                <psdi:tablebody norowmsg="No inventory reservations found."	enablefilter="open">
                            <psdi:columndefinition description="Item" 					 	dataattribute="itemnum" 		sortable="true" />
                            <psdi:columndefinition description="Description"  		  	 	dataattribute="description"  	sortable="true" />
                            <psdi:columndefinition description="Quantity to Be Issued" 	  	dataattribute="reservedqty"  	sortable="true" />
                            <psdi:columndefinition description="Work Order"  	   		 	dataattribute="displaywonum" 	sortable="false" showfilterfield="true"/>
                            <psdi:columndefinition description="Task ID"  		   		 	dataattribute="displaytaskid" 	sortable="false"  showfilterfield="true"/>
                            <psdi:columndefinition description="Requested By"  	   		 	dataattribute="requestedby"   	sortable="true" />
                            <psdi:columndefinition description="Requisition" 	  		 	dataattribute="mrnum" 	  		sortable="true" />
                            <psdi:columndefinition description="Required Date" 	   		 	dataattribute="requireddate"  	sortable="true" />
                </psdi:tablebody>

		  <psdi:grid id="grid7" buttons="2" form="mainForm" >
				<psdi:button text="OK" name="ok" default="true" />
				<psdi:button text="Cancel" name="cancel" />
		  </psdi:grid>
   </psdi:table>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\selectreserveditems.jsp. -->