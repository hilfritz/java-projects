<!-- begin jsp\app\location\viewparents.jsp. -->
<%--
*********************************************************************************************************
Name: viewparents.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext"	id="location"	mboname="LOCATIONS"		parentmbo="rec"		classname="psdi.jsp.beans.MboSetBean"	orderby="location"	actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.location.ViewParent"/>


<html>

<head>
	<title>MAXIMO - Traffic Signal ID -  View/Modify Parents</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="View/Modify Parents" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
				<li>To change the parent of this location for a given system, type a value in the <b>New Parent</b> field in the appropriate row(s).
				<li>To apply your changes and return, click <b>OK</b>.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewparents.jsp">
<psdi:grid id="grid1"  border="true" 	form="mainForm" >
	<psdi:table id="location_table"
		mbosetid="systemloc"
		parentmbo="rec"
		relationship="lochierloconly"
		classname="psdi.jsp.beans.MboSetBean"
		scope="sacontext"
		rowsperpage="12"
		tabletype="editablenodetails"
		form="mainForm"
		titleattributes="location"
		title="View/Modify Parents"
            parentemptytitle="View/Modify Parents"
		vspacing="10">

		<psdi:tablebody norowmsg="No parents found."	noactioncolumn="true"	enablefilter="open">
			<psdi:columntextinput description="System"		   			mboattribute="systemid" readonly="true"/>
			<psdi:columntextinput description="Parent Location"   		mboattribute="parent" 	readonly="true"/>
			<psdi:columntextinput description="Description"  			mboattribute="locations.description"	displaytype="DESCRIPTION" sortable="false" showfilterfield="true" lookup="longdesc" readonly="true" longdescreadonly="true"/>
			<psdi:columntextinput description="New Parent"		   		mboattribute="newparent" lookup="locations"	menutype="eqlochier" sortable="false"	showfilterfield="false"/>
		</psdi:tablebody>
	</psdi:table>

	<psdi:grid id="grid4" buttons="1" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\location\viewparents.jsp. -->