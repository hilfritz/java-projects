<!-- begin jsp\app\quickrep\failrep.jsp. -->
<%--
*********************************************************************************************************
Name: failrep.jsp


Failure reporting for quick reporting app.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<body>

<form name="mainForm" method="post" action="failrep.jsp?">
<psdi:grid id="grid4" left="17" vspacing="0" border="true">
	<psdi:grid id="remarksGrid" colwidths="102,110,150,250,368" form="mainForm">
		<psdi:textinput label="Remark:"  		gridrow="1" gridcol="2" 	mbosetid="rec"  	mboattribute="remarkdesc"			displaytype="DESCRIPTION"	lookup="longdesc" size="72" defaultfocus="true"/>
		<psdi:textinput label="Remark Date:" 	gridrow="1" gridcol="5" 	mbosetid="rec"  	mboattribute="remarkenterdate"		displaytype="DATETIME"		lookup="datelookup" />
		<psdi:textinput label="Failure Class:"  gridrow="2" gridcol="2" 	mbosetid="rec"  	mboattribute="failurecode"			displaytype="DEFAULT" 		lookup="failureclass"  menutype="normal" applink="failure" applinkquery="FAILURE.FAILURELIST.failurelist" applinkkey="failurelist" applinkreturn="failurecode"/>
		<psdi:textinput 						gridrow="2" gridcol="3" 	mbosetid="rec"  	mboattribute="failure.description"	displaytype="DESCRIPTION"  readonly="true"/>
	</psdi:grid>
<br>
	<psdi:table id="failure_report"
		mbosetid="failurereport"
		parentmbo="rec"
		relationship="FAILUREREPORT"
		rowsperpage="10"
		form="mainForm"
		tabletype="editable">

		<psdi:tablebody norowmsg="No codes found." enablefilter="false">
			<psdi:columndefinition description="Type"	 		dataattribute="type" sortable="false" />
	   		<psdi:columndefinition description="Code"	 		dataattribute="failurecode" sortable="false" />
	   		<psdi:columndefinition description="Description" 	dataattribute="failurecode.description" sortable="false" />
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1"  buttonwidth="150" form="mainForm">
			<psdi:button name="listfailurecodes" text="Select Failure Codes" action="listfailurecodes"/>
		</psdi:grid>
	</psdi:table>
<br>
</psdi:grid>
</form>
</body>
</html>

<!-- end jsp\app\quickrep\failrep.jsp. -->