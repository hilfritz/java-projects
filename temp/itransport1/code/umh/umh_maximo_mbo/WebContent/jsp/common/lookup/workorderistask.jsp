<!-- begin jsp\common\lookup\workorderistask.jsp-->
<%--
*************************************************************************************
Name:	workorderistask.jsp

Display a list of all workorders.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="workorder"  />

<%
	if (Lookup.handleRequest(pageContext))
		return;
	String no = "=" + Util.getNo(pageContext);

	lookup_mboSet.setQbe("istask", no);
     lookup_mboSet.reset();
%>
<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Work Order</title>
</head>

<body>

<psdi:dialogtitle title="Select Work Order" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="../../common/lookup/searchbar.jsp" %>

<psdi:table id="WOlookupTbl"
		mbosetid="lookup_mboSet"
		scope="session"
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm"
        >

		<psdi:tablebody	norowmsg="No work orders found." enablefilter="open" >
			<psdi:columndefinition description="Work Order" 	dataattribute="wonum" 		width="20%"/>
			<psdi:columndefinition description="Description" 	dataattribute="description" width="60%"/>
			<psdi:columndefinition description="Is Task?" 	dataattribute="istask" 	width="20%"/>
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1" colwidths="980">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\workorderistask.jsp-->
