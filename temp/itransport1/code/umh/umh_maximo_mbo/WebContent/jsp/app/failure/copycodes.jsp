<!-- begin jsp\app\failure\copycodes.jsp.   -->
<%--
*********************************************************************************************************
Name: copycodes.jsp

Failure Code's copy failure codes page.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.failure.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Copy Codes bean -->
<psdi:usembosetbean scope="sacontext" id="CopyCodes"  parentmbo="rec"	relationship="SHOWALLPROBLEMS" classname="psdi.jsp.beans.MboSetBean" 	actionset="true"/>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.app.failure.CopyCodesHandler" />

<html>

<head>
<title>MAXIMO - Failure Codes - Copy Failure Hierarchy</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Copy Failure Hierarchy" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b> or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
				<li>To select values, select the check box on the row(s) containing the value(s).</li>
				<li>To return with the selected Failure Hierarchies, click <b>OK</b>.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="copycodes.jsp">
<br>
<psdi:table id="copy_table"
	mbosetid="CopyCodes"
	scope="sacontext"
	rowsperpage="20"
	tabletype="multiselect"
	form="mainForm"
	width="980"
	vspacing="-20">

	<psdi:tablebody norowmsg="No failure codes found."	enablefilter="open">
		<psdi:columndefinition description="Failure Class" 		dataattribute="failureclass" 			sortable="true"/>
   		<psdi:columndefinition description="Description" 		dataattribute="FLCDescription" 			sortable="true"/>
		<psdi:columndefinition description="Problem Code" 		dataattribute="failurecode" />
		<psdi:columndefinition description="Description" 		dataattribute="failurecode.description"	sortable="true" />
	</psdi:tablebody>

<psdi:grid id="grid1" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" clickmessage="Failure hierarchy has been copied."	default="true" />
		<psdi:button text="Cancel" name="cancel" />
</psdi:grid>

</psdi:table>


</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\failure\copycodes.jsp.   -->