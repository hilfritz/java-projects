<!-- begin jsp\app\inventor\physcntselect.jsp. -->
<%--
*********************************************************************************************************
Name: physcntselect.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" 	id="physcntselect"	parentmbo="set" 	relationship="INVBALANCES"  	classname="psdi.jsp.app.inventor.PhysCntBean" actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.inventor.PhysCntSelect" />


<html>

<head>
	<title>Inventory -  Adjust Physical Count</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Physical Count Adjustment" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="physcntselect.jsp">

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
			 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
			<li>Type the number for the new physical count for the selected item(s) in the list in the <b>New Count</b> field.</li>
			<li>To adjust the physical count for the modified item(s), click <b>OK</b>.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<psdi:table id="physcnt_table"
	mbosetid="physcntselect"
	scope="sacontext"
	startrow="0"
	rowsperpage="20"
	tabletype="editablenodetails"
	form="mainForm"
	vspacing="10"
	width="980">


	<psdi:tablebody norowmsg="No records found."	enablefilter="open">
		<psdi:columntextinput description="Item"  			mboattribute="itemnum" 	sortable="true"/>
		<psdi:columntextinput description="Storeroom"  	 	mboattribute="location"	sortable="true"/>
		<psdi:columntextinput description="Bin #"  			mboattribute="binnum"		sortable="true"/>
		<psdi:columntextinput description="Lot #"	 	 	mboattribute="lotnum"		sortable="true"/>
		<psdi:columntextinput description="Current Count"   mboattribute="physcnt"/>
		<psdi:columntextinput description="New Count"   	mboattribute="adjustedphyscnt"/>
	</psdi:tablebody>

	<psdi:grid id="grid11" buttons="2" form="mainForm">
		<psdi:button text="OK" 				name="ok" 		default="true" />
	 	<psdi:button text="Cancel" 			name="cancel" 			/>
	</psdi:grid>
</psdi:table>


</form>
</body>


</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\physcntselect.jsp. -->