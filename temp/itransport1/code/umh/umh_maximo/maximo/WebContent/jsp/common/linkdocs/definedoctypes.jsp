<!-- begin jsp\common\linkdocs\definedoctypes.jsp. -->
<%--
*********************************************************************************************************
Name: definedoctypes.jsp

Page to display the doctypes for the application.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%-- APPDOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="appdoctypes" mboname="APPDOCTYPE" classname="psdi.jsp.common.linkdocs.AppDocTypeBean" actionset="true" orderby="doctype" />

<psdi:handlerequest classname="psdi.jsp.common.linkdocs.DefineDoctypesHandler" />

<html>
<head>
<title>MAXIMO - Associate Existing Document Folders of this Application</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Associate Existing Document Folders of this Application" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="definedoctypes.jsp">

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To associate additional document folders to the current application, click <b>New Row</b>.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br>
<psdi:grid id="grid1" border="true">

	<psdi:table id="appdoctypes_table"
		mbosetid="appdoctypes"
		tabletype="details"
		rowsperpage="20"
		form="mainForm"
		vspacing="10" >

		<psdi:tablebody norowmsg="No document folders found." enablefilter="open">
				<psdi:columndefinition description="Document Folder" dataattribute="doctype"/>
				<psdi:columndefinition description="Description"   dataattribute="doctypes.description" sortable="false" showfilterfield="true" />
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails >

			<psdi:grid id="grid3" colwidths="150,150,150,510" left="9" form="mainForm" border="true">
				<psdi:textinput label="Document Folder:"	gridrow="1" gridcol="2" mbosetid="appdoctypes"		mboattribute="doctype"			displaytype="DEFAULT"	 defaultfocus="true" lookup="doctype" />
				<psdi:textinput label="Description:"		gridrow="1" gridcol="4" mbosetid="appdoctypes"		mboattribute="doctypes.description"	displaytype="DESCRIPTION" readonly="true"/>
				<psdi:grid id="TblButtons4" buttons="3" form="mainForm" top="40">
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>

		</psdi:tabledetails>
	</psdi:table>

	<psdi:grid id="buttongrid1" buttons="2" colwidths="980" form="mainForm">
			<psdi:button text="OK" name="save" default="true"/>
			<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\linkdocs\definedoctypes.jsp. -->
