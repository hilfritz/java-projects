<!-- begin jsp\app\sgtwocm\failrep.jsp. -->
<%--
*********************************************************************************************************
Name: failrep.jsp


Failure Reporting tab on Work Orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*  , psdi.app.workorder.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Work Order Tracking - Failure Reporting</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="failrep.jsp?">

	<psdi:grid id="grid1" colwidths="102,100,300,118,110,100,150" form="mainForm" border="true"  vspacing="-10">
		<!-- Row One -->
			<psdi:textinput label="Work Order:"				gridrow="1" gridcol="2" 	mbosetid="rec" 		mboattribute="wonum"		displaytype="DEFAULT"/>
			<psdi:textinput title="Work Order Description:"	gridrow="1" gridcol="3"   	mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION" 	lookup="longdesc"  />
			<psdi:textinput label="Status:" 				gridrow="1" gridcol="5" 	mbosetid="rec"		mboattribute="status"		displaytype="DEFAULT"  />
			<psdi:textinput label="Parent WO:" 	    		gridrow="1" gridcol="7"		mbosetid="rec"		mboattribute="parent"		displaytype="DEFAULT" menutype="hier" movetoattribute="wonum"   lookup="workorderistask" />
	</psdi:grid>
	<psdi:grid id="remarksGrid" colwidths="102,110,300,100,368" form="mainForm" border="true" >
		<psdi:textinput label="Remark:"  					gridrow="1" gridcol="2" 	mbosetid="rec"  	mboattribute="remarkdesc"			displaytype="DESCRIPTION"	lookup="longdesc" size="72" />
		<psdi:textinput label="Remark Date:" 				gridrow="1" gridcol="5" 	mbosetid="rec"  	mboattribute="remarkenterdate"		displaytype="DATETIME"		lookup="datelookup" />
		<psdi:textinput label="Failure Class:"  			gridrow="2" gridcol="2" 	mbosetid="rec"  	mboattribute="failurecode"			displaytype="DEFAULT" 		lookup="failureclass"   menutype="normal" applink="failure" applinkquery="FAILURE.FAILURELIST.failurelist" applinkkey="failurelist" applinkreturn="failurecode"/>
		<psdi:textinput title="Failure Class Description:"	gridrow="2" gridcol="3" 	mbosetid="rec"  	mboattribute="failure.description"	displaytype="DESCRIPTION"  readonly="true"/>
	</psdi:grid>
	<psdi:table id="failure_report"
		mbosetid="failurereport"
		parentmbo="rec"
		relationship="FAILUREREPORT"
		rowsperpage="10"
		form="mainForm"
		tabletype="editablenodetails"
        vspacing="12">

		<psdi:tablebody norowmsg="No codes found." enablefilter="false">
			<psdi:columndefinition description="Type"	 		dataattribute="type" sortable="false" />
	   		<psdi:columndefinition description="Code"	 		dataattribute="failurecode" sortable="false" />
	   		<psdi:columndefinition description="Description" 	dataattribute="failurecode.description" sortable="false" />
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1"  buttonwidth="150" form="mainForm">
			<psdi:button name="listfailurecodes" text="Select Failure Codes" action="listfailurecodes"/>
		</psdi:grid>
	</psdi:table>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\failrep.jsp. -->