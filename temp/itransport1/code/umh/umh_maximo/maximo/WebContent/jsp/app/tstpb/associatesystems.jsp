<!-- begin jsp\app\location\associatesystems.jsp. -->
<%--
*********************************************************************************************************
Name: associatesystems.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.location.SelectSystemHandler" />


<html>

<head>
	<title>MAXIMO - Locations -  Associate Systems with Location</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Associate Systems with Location" />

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
				<li>To view the details of an existing system, click		 
					<img border="0" SRC="../../images/img_row_unselect.gif"> next to the row. 
				</li>
				<li>To associate a new system with the current location, click <b> New Row</b>. </li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="associatesystems.jsp">

<psdi:grid id="grid1"  border="true" 	form="mainForm" >
	<psdi:table id="addsystem_table"
		mbosetid="systemloc"
		parentmbo="rec"
		relationship="lochierloconly"
		rowsperpage="10"
		tabletype="editable"
		form="mainForm"
		width="960"
		vspacing="10"
		actionset="true">

		<psdi:tablebody norowmsg="No systems found."	enablefilter="open">
			<psdi:columndefinition description="System"   							dataattribute="systemid"/>
			<psdi:columndefinition description="Description"   						dataattribute="locsystem.description"	sortable="false"	showfilterfield="true"/>
		    <psdi:columndefinition description="Belongs To"  						dataattribute="parent"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="100,125,735" form="mainForm"	border="true"	>
			<!-- Row One -->
				<psdi:textinput label="System:"				gridrow="1" gridcol="2" 	title="System Identification"	mbosetid="systemloc"			mboattribute="systemid"									displaytype="DEFAULT"		defaultfocus="true"		lookup="system"/>
				<psdi:textinput 							gridrow="1" gridcol="3" 	title="Description"				mbosetid="systemloc"			mboattribute="locsystem.description"					displaytype="DESCRIPTION"								lookup="longdesc"			readonly="true"		longdescreadonly="true"/>

				<psdi:textinput label="Belongs To:"			gridrow="2" gridcol="2" 	title="Belongs To"				mbosetid="systemloc"  			mboattribute="parent"	 								displaytype="DEFAULT" 											lookup="locations" 		menutype="eqloc"/>
				<psdi:textinput 							gridrow="2" gridcol="3" 	title="Description"				mbosetid="systemloc"  			mboattribute="locations.description"	 				displaytype="DESCRIPTION" 							lookup="longdesc" 			readonly="true"		longdescreadonly="true"/>

				<psdi:grid id="TblButtons2"  buttons="3" form="mainForm" 	top="60">
					<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid4" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\location\associatesystems.jsp. -->