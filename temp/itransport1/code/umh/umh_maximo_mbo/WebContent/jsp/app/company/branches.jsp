<!-- begin jsp\app\company\branches.jsp.   -->
<%--
*********************************************************************************************************
Name: branches.jsp

Companies branches page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<head>
<title>MAXIMO - Companies - Branches</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="branches.jsp">

<psdi:grid id="grid1" colwidths="125,100,755" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Company:"			gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="company"			displaytype="DEFAULT"	/>
		<psdi:textinput title="Company Description"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="name"				displaytype="DESCRIPTION"		lookup="longdesc"/>
		<psdi:textinput label="Parent:"				gridrow="2" gridcol="2"		mbosetid="rec"		mboattribute="parentcompany"	displaytype="DEFAULT"	menutype="hier"		lookup="companies"	movetoresultset="rec"	movetoattribute="company"/>
		<psdi:textinput title="Parent Description"	gridrow="2" gridcol="3"		mbosetid="rec"		mboattribute="companychildren.name"				displaytype="DESCRIPTION"		lookup="longdesc"	readonly="true" longdescreadonly="true"/>
</psdi:grid>

<psdi:table id="branches_table"
	mbosetid="Branches"
	parentmbo="rec"
	relationship="COMPANYPARENT"
	scope="sacontext"
	form="mainForm"
	rowsperpage="13"
	title="Branches"
	tabletype="editable">

	<psdi:tablebody norowmsg="No branches found." enablefilter="true">
		<psdi:columndefinition description="Company Branch" 					dataattribute="company" width="21%"/>
   		<psdi:columndefinition description="Description" 						dataattribute="name" width="52%"/>
		<psdi:columndefinition description="Use Parent Remit To?" 	 			dataattribute="useparentremitto" width="23%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid3" colwidths="200,100,680" form="mainForm" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Company Branch:"							gridrow="1" gridcol="2" 			mbosetid="Branches"		mboattribute="company"				displaytype="DEFAULT"	 defaultfocus="true"	menutype="hier"		lookup="companies"	movetoresultset="rec"	movetoattribute="company"/>
			<psdi:textinput title="Description:"							gridrow="1" gridcol="3" 			mbosetid="Branches"		mboattribute="name"					displaytype="DESCRIPTION"/>
			<psdi:checkbox label="Use Parent Remit To?:"					gridrow="2" gridcol="2" 			mbosetid="Branches"		mboattribute="useparentremitto"/>

		<psdi:grid id="TblButtons2" top="50" buttons="3" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete" buttontype="delete"/>
		</psdi:grid>
	</psdi:grid>
  	</psdi:tabledetails>

</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\company\branches.jsp.   -->
