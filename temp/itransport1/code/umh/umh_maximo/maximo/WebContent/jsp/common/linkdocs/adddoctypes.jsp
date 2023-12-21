<!-- begin jsp\common\linkdocs\adddoctypes.jsp. -->
<%--
*********************************************************************************************************
Name: adddoctypes.jsp

Page to edit/add the doctypes

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<head>
<title>MAXIMO - Manage All Document Folders</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%-- DOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="editdoctypes" mboname="DOCTYPES" classname="psdi.jsp.common.linkdocs.DocTypesBean" actionset="true" orderby="doctype" />

<psdi:handlerequest classname="psdi.jsp.common.linkdocs.AddDoctypesHandler" />

<body>

<psdi:dialogtitle title="Manage All Document Folders" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
			 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
			<li>To edit the details of a document folder click 
			<img border="0" SRC="../../images/img_row_unselect.gif"> 
			next to the row.</li>
			<li>To create a new document folder for the current application, click <b>Add a New Document Folder</b>.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="../../common/linkdocs/adddoctypes.jsp">

<psdi:grid id="grid1" border="true">

	<psdi:table id="doctypes_table"
		mbosetid="editdoctypes"
		tabletype="details"
		rowsperpage="18"
		form="mainForm"
		vspacing="10">

		<psdi:tablebody norowmsg="No document folders found." enablefilter="open">
				<psdi:columndefinition description="Document Folder" dataattribute="doctype"/>
				<psdi:columndefinition description="Description" dataattribute="description"/>
				<psdi:columndefinition description="Default File Path" dataattribute="defaultfilepath"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" buttonwidth="200">
			<psdi:tablebutton text="Add a New Document Folder" buttontype="new" />
		</psdi:grid>
	
		<psdi:tabledetails >
			<psdi:grid id="grid3" colwidths="150,200,260,350" form="mainForm"  border="true">
				<psdi:textinput label="Document Folder:"		gridrow="1" gridcol="2" 		mbosetid="editdoctypes"		mboattribute="doctype"	displaytype="DEFAULT" defaultfocus="true"/>
				<psdi:textinput label="Description:"		gridrow="1" gridcol="4" 		mbosetid="editdoctypes"		mboattribute="description"	displaytype="DESCRIPTION"/>
				<psdi:textinput label="Default File Path:"		gridrow="2" gridcol="2" 	mbosetid="editdoctypes"		mboattribute="defaultfilepath"	displaytype="DESCRIPTION"/>
				<psdi:grid id="TblButtons4" buttons="3" buttonwidth="200,80,80"form="mainForm" top="60">
					<psdi:tablebutton text="Add a New Document Folder" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
		</psdi:tabledetails>
		
	</psdi:table>

	<psdi:grid id="buttongrid1" buttons="2" colwidths="980" form="mainForm">
			<psdi:button text="OK" name="save" default="true" />
			<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\linkdocs\adddoctypes.jsp. -->
