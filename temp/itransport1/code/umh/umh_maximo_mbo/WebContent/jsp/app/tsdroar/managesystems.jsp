<!-- begin jsp\app\location\managesystems.jsp. -->
<%--
*********************************************************************************************************
Name: managesystems.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" 	id="siteloc"  	   			parentmbo="rec"						relationship="site"						classname="psdi.jsp.beans.MboSetBean" 		actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.location.ManageSystemsHandler" />


<html>

<head>
	<title>MAXIMO - Locations -  Manage Systems</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Manage Systems" />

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
				<li>To change the primary system, enter a value in the <b>Primary System</b> field.</li>
				<li>To create a new system, click <b>New Row</b>. </li>
			</td>
		</tr>																													  
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="managesystems.jsp">
<psdi:grid id="grid1"  border="true" height="130"	colwidths="120,120,740"	form="mainForm" vspacing="-10">

	<psdi:textinput label="Primary System:"		gridrow="1" gridcol="2" 	mbosetid="siteloc"		mboattribute="primarysystem"				displaytype="DEFAULT"		lookup="system"/>
	<psdi:textinput 							gridrow="1" gridcol="3" 	mbosetid="siteloc"		mboattribute="primarysystem.description"	displaytype="DESCRIPTION"	lookup="longdesc"/>
	
	<psdi:table id="locsystem_table"
		mbosetid="sitelocsystem"
		parentmbo="siteloc"
		relationship="locsystem"
		startrow="0"
		rowsperpage="15"
        vspacing="40"
		tabletype="editable"
		title="Systems"
		form="mainForm">

		<psdi:tablebody norowmsg="No systems found."	enablefilter="open">
			<psdi:columndefinition description="System"   							dataattribute="systemid" 		/>
	    	<psdi:columndefinition description="Description"  						dataattribute="description"	sortable="false"	showfilterfield="true"/>
	    	<psdi:columndefinition description="Network?"  							dataattribute="network"		showfilterfield="false"	/>
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	
		<psdi:grid id="grid3" colwidths="110,100,320,100,330" border="true"		form="mainForm"		gridpadding="15">
		<!-- Row One -->
			<psdi:textinput label="System:"					gridrow="1" gridcol="2" 		title="System Identification"	mbosetid="sitelocsystem"		mboattribute="systemid"			displaytype="DEFAULT"	defaultfocus="true"/>
			<psdi:textinput title="System Description:"		gridrow="1" gridcol="3" 		title="System Description"		mbosetid="sitelocsystem"  		mboattribute="description"	 displaytype="DESCRIPTION" lookup="longdesc" />
			<psdi:checkbox	label="Network?"   				gridrow="1" gridcol="5" 	 	title="Network?"				mbosetid="sitelocsystem"		mboattribute="network"/>

			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm" 	top="30">
				<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
	</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid4" buttons="2" form="mainForm" top="40" >
		<psdi:button text="OK" name="ok" clickmessage="Systems have been updated."	default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\location\managesystems.jsp. -->