<!-- begin jsp\app\workman\setquery.jsp. -->
<%--
*********************************************************************************************************
Name: setquery.jsp

Assignment Manager Set Labor Query Form.
This page allows the user to view saved Labor queries, edit them, or create and save new 
ones.  Also, they may select one and apply it to the Labor List.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="setquery"   mboname="query" classname="psdi.jsp.app.workman.LaborQuerySetBean"  />

<psdi:handlerequest classname="psdi.jsp.app.workman.SetQueryHandler" />


<html>
<head>
<title>MAXIMO - Assignment Manager - Select Labor Query</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Labor Query" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>To change the labor query applied to the Labor List select a query and click OK. </li>
			<li>To change your default labor query, select the Default check box for a query and click Save. </li>
			<li>To modify a saved query, click View Details next to the query. </li>
			<li>To define a labor query, click New Row and enter a SQL WHERE clause in the Query field. </li>
			<li>To define a saved query without using SQL, use the Find subtab of the Search tab in the Labor application. </li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="setquery.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" vspacing="0" left="17" border="true" >
	
	<psdi:table id="query_table1"
		mbosetid="setquery"
		rowsperpage="20"
		tabletype="editable"
		vspacing="10"
		form="mainForm">

		<psdi:tablebody norowmsg="No saved queries found."	enablefilter="true">
			<psdi:columndefinition description="Name"  dataattribute="clausename" width="33%"/>
			<psdi:columndefinition description="Description"  dataattribute="description"	width="50%"/>
			<psdi:columndefinition description="Default"	dataattribute="default"	width="10%" sortable="false"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="2">
			<psdi:tablebutton text="New Row" buttontype="new"/>
			<psdi:button text="Save" name="amquerytablesave" clickmessage="Query has been saved."/>
		</psdi:grid>

		<psdi:tabledetails >
			<psdi:grid id="grid3" gridpadding="10" colwidths="120,320,200,320" form="mainForm" height="195" border="true">
				<psdi:textinput label="Save Query As:"			gridrow="1" gridcol="2" 	mbosetid="setquery"	mboattribute="clausename"		displaytype="NAME" defaultfocus="true"/>
				<psdi:textinput label="Description:"			gridrow="2" gridcol="2" 	mbosetid="setquery"  	mboattribute="description"		displaytype="DESCRIPTION"/>
				<psdi:checkbox	label="Available to Others?"	gridrow="1" gridcol="4" 	mbosetid="setquery"	mboattribute="ispublic"/>
				<psdi:checkbox	label="My Default?"				gridrow="2" gridcol="4" 	mbosetid="setquery"	mboattribute="default"/>
				<psdi:textarea	label="Query:"					gridrow="4" gridcol="2" 	mbosetid="setquery"	mboattribute="clause"	numrows="5"	numcols="100"/>
				<psdi:grid id="buttongrid2" buttons="3" top="175" form="mainForm">
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
		</psdi:tabledetails>
	</psdi:table>

	<psdi:grid id="grid5" buttons="2" form="mainForm"  >
		<psdi:button text="OK" name="ok" default="true"  />
		<psdi:button text="Cancel" name="cancel"  />
	</psdi:grid>
		
</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>	
<!-- end jsp\app\workman\setquery.jsp. -->
