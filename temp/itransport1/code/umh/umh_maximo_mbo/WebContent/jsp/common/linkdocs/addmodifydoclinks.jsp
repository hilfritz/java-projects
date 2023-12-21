<!-- begin jsp\common\linkdocs\addmodifydoclinks.jsp. -->
<%--
*********************************************************************************************************
Name: addmodifydoclinks.jsp

Page to Link or Add Registered Documents.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  DOCINFO bean --%>
<psdi:usembosetbean scope="sacontext" id="docinfo" mboname="DOCINFO"  classname="psdi.jsp.beans.MboSetBean" actionset="true" orderby="document" apprestrictions="show='{YES}'" />

<psdi:handlerequest classname="psdi.jsp.common.linkdocs.AddModifyDocLinksHandler" />

<html>

<head>
<title>MAXIMO - Create Attachments from Documents in the Library</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Create Attachments from Documents in the Library" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchmultihelp.jsp" %>

<form name="mainForm" method="post" action="../../common/linkdocs/addmodifydoclinks.jsp">

	<%
		String foldername = "&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp";
		foldername = foldername + "Select one or more documents from the library to attach to the " + sac.getValue("doctype") + " folder.";
	%>
	<span id="foldertitle" class="startcenterwelcome"><%=foldername%></span>

	<psdi:table id="docinfos_table"
		mbosetid="docinfo"
		tabletype="multiselect"
		rowsperpage="16"
		form="mainForm">

		<psdi:tablebody norowmsg="No  documents found." enablefilter="open">
			<psdi:columndefinition description="Document Name"	dataattribute="document" columntype="openurl" href="weburl" width="120" />
			<psdi:columndefinition description="Description" 	dataattribute="description" />
			<psdi:columndefinition description="Doc Folder"		dataattribute="doctype"/>
			<psdi:columndefinition description="Type"			dataattribute="urltype"/>
			<psdi:columndefinition description="Path" 			dataattribute="urlname" />
			<psdi:columndefinition description="Updated By" 	dataattribute="changeby" />
			<psdi:columndefinition description="Last Update" 	dataattribute="changedate" width="120" />
			<psdi:columndefinition description="Print?"			dataattribute="printthrulinkdflt"/>
		</psdi:tablebody>

		<psdi:grid id="buttongrid1" buttons="2" form="mainForm">
				<psdi:button text="OK" name="addlink" default="true"/>
				<psdi:button text="Cancel" name="cancel"/>
		</psdi:grid>

	</psdi:table>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\linkdocs\addmodifydoclinks.jsp. -->
