<!-- begin jsp\app\woreq\addworeq.jsp.   -->
<%--
*********************************************************************************************************
Name: addworeq.jsp

Work Requests Main Form.
This page is used to create a new work request.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.woreq.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.jsp.common.linkdocs.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  DOCLinks bean --%>
<psdi:usembosetbean scope="sacontext" id="linkdoctree" mboname="DOCLINKS"  parentmbo="rec" relationship="DOCLINKS" classname="psdi.jsp.common.linkdocs.LinkDocsTreeBean" actionset="true" />

<%-- DOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="doctypes" mboname="DOCTYPES" classname="psdi.jsp.common.linkdocs.DocTypesBean" />

<%-- MAXAPPS bean --%>
<psdi:usembosetbean scope="session" id="linkdocsmaxapps" mboname="MAXAPPS" classname="psdi.jsp.common.linkdocs.MaxAppsBean" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<psdi:handlerequest classname="psdi.jsp.app.woreq.AddHandler" />

<html>

<head>
<title>MAXIMO - Work Requests - Work Request</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="addworeq.jsp?delayedValidation=mainForm">

<psdi:grid id="help_grid" border="true" left="15" vspacing="-10" >
	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
   	 		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;Use this page to enter information for a new Work Request.
				<ul>
					<li>Type information about the problem or work needed in the fields provided.</li>
					<li>To clear your entries, click Reset.</li>
					<li>To enter the information you typed, click <b>Submit</b>.</li>
					<li>To attach required documents to your work request, use the Attachments table at the bottom of the screen.</li>				</ul>
			</td>
		</tr>
	</table>
</psdi:grid>

<psdi:grid id="grid3" vspacing="0" form="mainForm"  border="true" >

	<psdi:grid id="grid4" colwidths="160,100,340,360" form="mainForm"  border="true" >

		<psdi:textinput label="Description:"			gridrow="2" gridcol="2"		mbosetid="rec"	mboattribute="description"	displaytype="ADDRESS" defaultfocus="true"/>
		<psdi:label	text="Additional Comments:" 		gridrow="2" gridcol="4"       align="left"/>
		<psdi:textarea  								gridrow="3" gridcol="4"    	mbosetid="rec"	mboattribute="description_longdescription" numrows="13" numcols="65" />
		<psdi:textinput label="Location:"				gridrow="3" gridcol="2"		mbosetid="rec"	mboattribute="location"		lookup="locations" menutype="eqloc" 	applink="location" />
		<psdi:textinput title="Location Description"	gridrow="3" gridcol="3"		mbosetid="rec"	mboattribute="location.description"		readonly="true"		longdescreadonly="true"		lookup="longdesc"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="Equipment:"				gridrow="4" gridcol="2"		mbosetid="rec"	mboattribute="eqnum"		lookup="equipment" menutype="eqloc" 			applink="equipmnt" />
		<psdi:textinput title="Equipment Description"	gridrow="4" gridcol="3"		mbosetid="rec"	mboattribute="equipment.description"	readonly="true"		longdescreadonly="true"		lookup="longdesc"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="Failure Class:" 			gridrow="5" gridcol="2"		mbosetid="rec"  mboattribute="failurecode"	lookup="failurelist"	menutype="normal"	applink="failure" applinkquery="FAILURE.FAILURELIST.failurelist" applinkkey="failurelist" applinkreturn="failurecode"/>
		<psdi:textinput label="Problem Code:"			gridrow="6" gridcol="2"		mbosetid="rec"	mboattribute="problemcode"	displaytype="DEFAULT" lookup="failurelist"/>
		<psdi:textinput label="Target Completion Date:"	gridrow="7" gridcol="2"		mbosetid="rec"	mboattribute="targcompdate"	lookup="datelookup" 	displaytype="DATETIME" />
		<psdi:textinput label="WO Priority:"			gridrow="8" gridcol="2"		mbosetid="rec"	mboattribute="wopriority"/>
		<psdi:textinput label="Request #:"				gridrow="9" gridcol="2"		mbosetid="rec" 	mboattribute="wonum"/>
		<psdi:textinput label="Reported By:"			gridrow="10" gridcol="2"   	mbosetid="rec" 	mboattribute="reportedby"/>
		<psdi:textinput label="Work Phone:"				gridrow="11" gridcol="2"   	mbosetid="rec" 	mboattribute="phone"		displaytype="PHONE"/>
		<psdi:textinput label="Reported Date:"			gridrow="12" gridcol="2"   	mbosetid="rec"	mboattribute="reportdate"	lookup="datelookup" 	displaytype="DATETIME" />

	</psdi:grid>

	<psdi:grid id="grid5" buttons="3" form="mainForm" >
			<psdi:button text="Submit" 			name="savereq"	default="true"/>
			<psdi:button text="Reset"		 	name="reset"/>
			<psdi:button text="Cancel" 			name="cancelreq"/>
	</psdi:grid>

</psdi:grid>

<psdi:grid id="grid3" vspacing="20" form="mainForm"  border="true" >
	<psdi:grid id="grid6" vspacing="10" form="mainForm" >
		<psdi:table id="linkdocs_table"
			mbosetid="linkdoctree"
			tabletype="editablenodetails"
			rowsperpage="3"
			title = "Attachments"
			form="mainForm">

			<psdi:tablebody norowmsg="No documents found.">
				<psdi:columndefinition description="Document Name"	dataattribute="document" columntype="openurl" href="weburl" />
				<psdi:columndefinition description="Description"	dataattribute="description"	/>
			</psdi:tablebody>
		</psdi:table>
	</psdi:grid>

	<psdi:grid id="grid7" buttons="1" buttonwidth="150" form="mainForm" top="40" >
			<psdi:button text="Attach a Document" name="attach" image="../../images/txtbtn_paperclip.gif" />
	</psdi:grid>
</psdi:grid>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\woreq\addworeq.jsp  -->

