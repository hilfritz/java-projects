<!-- begin jsp\app\location\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location"/>

<psdi:actionpopupslist actionslist="LOCSTATUS"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Locations - Location</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<%	if (rec.isNewRow())
	{
%>

<psdi:grid id="grid1" colwidths="980" height="140"	form="mainForm" 	border="true" left="15" vspacing="-10">

<!--Main Location Section-->
<psdi:grid id="grid2" colwidths="116,110,350,145,204" form="mainForm">

	<psdi:textinput label="Location:"		gridrow="1" gridcol="2"			title="Location"					mboattribute="location"					mbosetid="rec"	displaytype="DEFAULT"/>
	<psdi:textinput 						gridrow="1" gridcol="3"			title="Location Description"		mboattribute="description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />

	<psdi:textinput label="Type:"   		gridrow="1" gridcol="5"	   		title="Type" 						mboattribute="type"  					mbosetid="rec"	displaytype="DEFAULT"		lookup="valuelist"	 />

	<psdi:textinput label="System:"			gridrow="2" gridcol="2"		  	title="System"					mboattribute="systemid"					mbosetid="rec"	displaytype="DEFAULT"		lookup="system"/>
	<psdi:textinput 						gridrow="2" gridcol="3"	  	  	title="System Description"		mboattribute="locsystem.description"	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" />

	<psdi:textinput label="Belongs To:"		gridrow="2"	gridcol="5"		  	title="Belongs To"				mboattribute="parent"	 				mbosetid="rec"	displaytype="DEFAULT"		lookup="locations"		menutype="eqlochier"/>

	<psdi:textinput label="Item:"			gridrow="3" gridcol="2"			title="Item"						mboattribute="itemnum"	 				mbosetid="rec"	displaytype="DEFAULT"		lookup="item" 			menutype="item" 	applink="item"	 secondapplink="inventor"/>
	<psdi:textinput 						gridrow="3" gridcol="3"		  	title="Item Description"			mboattribute="item.description" 		mbosetid="rec" 	displaytype="DESCRIPTION"	lookup="longdesc" 	readonly="true"		longdescreadonly="true"/>

	<psdi:textinput label="Internal Labor Account:"			gridrow="3" gridcol="5"		  title="Internal Labor Account"		mboattribute="intlabrec"	 		mbosetid="rec"	displaytype="GLACCOUNT"		lookup="glnavigator"/>

</psdi:grid>

<psdi:grid id="grid3" colwidths="116,150,60,85,150,160,150" 	form="mainForm">

	<psdi:textinput label="GL Account:"   	gridrow="1"	gridcol="2"	 		title="GL Account"				mboattribute="glaccount" 				mbosetid="rec"	displaytype="GLACCOUNT"												lookup="glnavigator" />
	<psdi:textinput label="Status:"  		gridrow="1" gridcol="5"	      	title="Status"					mboattribute="status"  					mbosetid="rec"	size="13"															lookup="valuelist"/>
	<psdi:textinput label="Calendar:"  		gridrow="1" gridcol="7"	   		title="Calendar"				mboattribute="calnum"					mbosetid="rec"	displaytype="DEFAULT"		lookup="calendar"		 />
	<psdi:textinput label="Failure Class:" 	gridrow="2"	gridcol="2"	 	   	title="Failure Class"			mboattribute="failurecode"				mbosetid="rec"	displaytype="DEFAULT"												lookup="failureclass"	menutype="normal"	applink="failure" 	applinkquery="FAILURELIST.failurelist"  applinkkey="failurelist" applinkreturn="failurecode"/>
	<psdi:textinput label="Priority:"  		gridrow="2"	gridcol="5"	 		title="Priority"				mboattribute="locpriority"	 			mbosetid="rec"	displaytype="PRIORITYOP"/>
	<psdi:textinput label="Warranty Date:" 	gridrow="2"	gridcol="7"	  		title="Warranty Date"			mboattribute="warrantyexpdate"			mbosetid="rec"	displaytype="DATETIME"												lookup="datelookup"  />

</psdi:grid>
</psdi:grid>
<%
	}
	else
	{
%>

<psdi:grid id="grid4"  height="110" border="true" left="15" vspacing="-10">
<!--Main Location Section-->
<psdi:grid id="grid5" colwidths="116,110,350,145,260" form="mainForm">

	<psdi:textinput label="Location:"		gridrow="1" gridcol="2"			title="Location"					mboattribute="location"					mbosetid="rec"	displaytype="DEFAULT"/>
	<psdi:textinput 						gridrow="1" gridcol="3"			title="Location Description"		mboattribute="description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />

	<psdi:textinput label="Type:"   		gridrow="1" gridcol="5"	   		title="Type" 						mboattribute="type"  					mbosetid="rec"	displaytype="DEFAULT"		lookup="valuelist"	 />

	<psdi:textinput label="Item:"			gridrow="2" gridcol="2"	  		title="Item"						mboattribute="itemnum"	 				mbosetid="rec"	displaytype="DEFAULT"		lookup="item" 			menutype="item" 	applink="item"	 secondapplink="inventor"/>
	<psdi:textinput 						gridrow="2" gridcol="3"	 	  	title="Item Description"			mboattribute="item.description" 		mbosetid="rec" 	displaytype="DESCRIPTION"	lookup="longdesc" 		readonly="true"		longdescreadonly="true"/>

	<psdi:textinput label="Internal Labor Account:"			gridrow="2" gridcol="5"	  		  title="Internal Labor Account"		mboattribute="intlabrec"	 		mbosetid="rec"	displaytype="GLACCOUNT"		lookup="glnavigator"/>
</psdi:grid>

<!-- Details Section-->
<psdi:grid id="grid6" colwidths="116,120,175,175,135,260" form="mainForm" >
	<psdi:textinput label="GL Account:"   		gridrow="1" 	gridcol="2"		   	title="GL Account"			mboattribute="glaccount" 				mbosetid="rec"	displaytype="GLACCOUNT"												lookup="glnavigator" />
	<psdi:textinput label="Status:"  			gridrow="1" 	gridcol="4" 		title="Status"				mboattribute="status"  					mbosetid="rec"	size="13"															lookup="valuelist"/>
	<psdi:textinput label="Calendar:"  			gridrow="1" 	gridcol="6" 		title="Calendar"			mboattribute="calnum"					mbosetid="rec"	displaytype="DEFAULT"												lookup="calendar"		 />

	<psdi:textinput label="Failure Class:" 		gridrow="2" 	gridcol="2"		 	title="Failure Class"		mboattribute="failurecode"				mbosetid="rec"	displaytype="DEFAULT"												lookup="failureclass"	menutype="normal"	applink="failure"  applinkquery="FAILURELIST.failurelist"  applinkkey="failurelist" applinkreturn="failurecode"/>
	<psdi:textinput label="Priority:"  			gridrow="2" 	gridcol="4" 	   	title="Priority"			mboattribute="locpriority"	 			mbosetid="rec"	displaytype="PRIORITYOP"/>
	<psdi:textinput label="Warranty Date:" 		gridrow="2" 	gridcol="6" 	  	title="Warranty Date"		mboattribute="warrantyexpdate"			mbosetid="rec"	displaytype="DATETIME"												lookup="datelookup"  />
</psdi:grid>
</psdi:grid>
</form>
<form name="mainForm2" method="post" action="main.jsp?delayedValidation=mainForm2">
<psdi:table id="system_table"
	mbosetid="systemlocation"
	parentmbo="rec"
	relationship="LOCSYSTEMS_FOR_LOCATION"
	rowsperpage="3"
	title="Systems"
      vspacing="-20"
	form="mainForm2"
	tabletype="dataonly">

	<psdi:tablebody norowmsg="No systems found."	noactioncolumn="true"	alwaysselected="true"	enablefilter="true">
			<psdi:columndefinition description="System" 		dataattribute="systemid" 	width="9%"/>
		    <psdi:columndefinition description="Description" 	 	dataattribute="description" 				sortable="false"		showfilterfield="true"/>
		    <psdi:columndefinition description="Network"	 	dataattribute="network"	width="12%"	 		sortable="false"/>
	</psdi:tablebody>

</psdi:table>
</form>

<form name="mainForm3" method="post" action="main.jsp?delayedValidation=mainForm3">
<psdi:table id="belongsto_table"
	mbosetid="lochierparents"
	parentmbo="systemlocation"
	relationship="LOCHIERARCHY_PARENTS"
	orderby="parent"
	rowsperpage="6"
	titleattributes="location,systemid"
	title="Parent of {0} in the {1} System"
      parentemptytitle="Parents in the System"
      vspacing="-30"
	form="mainForm3"
	tabletype="editable">

	<psdi:tablebody norowmsg="No parents found."	enablefilter="true">
		    <psdi:columndefinition description="Location" 		dataattribute="parent" width="9%"/>
		    <psdi:columndefinition description="Description" 	 	dataattribute="locations.description" 						sortable="false"		showfilterfield="true"/>
		    <psdi:columndefinition description="Item" 			dataattribute="locations.itemnum" 			width="10%" 		sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm3">
			<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="116,110,350,145,259" form="mainForm3"  border="true"	gridpadding="15">
			<psdi:textinput label="Location:"				gridrow="1" gridcol="2" 	title="Location"				mbosetid="lochierparents"		mboattribute="parent"									displaytype="DEFAULT"				lookup="locations"				menutype="eqlochier"		applink="location"	defaultfocus="true"/>
			<psdi:textinput title="Description:"			gridrow="1" gridcol="3" 	title="Location Description"	mbosetid="lochierparents"  		mboattribute="locations.description"					displaytype="DESCRIPTION"			lookup="longdesc"				longdescreadonly="true"		readonly="true"/>
			<psdi:textinput label="Item:"					gridrow="2" gridcol="2"  	title="Item"					mbosetid="lochierparents"		mboattribute="locations.itemnum"						displaytype="DEFAULT"												readonly="true"/>

			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm3"	top="50">
				<psdi:tablebutton text="New Row" buttontype="new"	default="true"	/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
	</psdi:tabledetails>
</psdi:table>

</form>

<form name="tableForm" method="post" action="main.jsp?delayedValidation=tableForm">

<psdi:table id="children_table"
	mbosetid="lochierchildren"
	parentmbo="systemlocation"
	relationship="LOCHIERARCHY_CHILDREN"
	orderby="location"
	rowsperpage="6"
	titleattributes="location,systemid"
	title="Children of {0} in the {1} System"
      parentemptytitle="Children in the System"
      vspacing="-40"
	form="tableForm"
	tabletype="editable">

	<psdi:tablebody norowmsg="No children found."	enablefilter="true">
		<psdi:columndefinition description="Location" 		 		dataattribute="location" width="9%"/>
		<psdi:columndefinition description="Description" 	 		dataattribute="childlocations.description" sortable="false"		showfilterfield="true"/>
		<psdi:columndefinition description="Item" 				dataattribute="childlocations.itemnum" width="10%" sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="1" form="tableForm">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid4" colwidths="116,110,350,145,259" form="tableForm" 	border="true"	gridpadding="15">
			<psdi:textinput label="Location:"				gridrow="1" gridcol="2" 	   title="Location"		mbosetid="lochierchildren"		mboattribute="location"							displaytype="DEFAULT"						 lookup="locations"				menutype="eqlochier"		applink="location"	defaultfocus="true"/>
			<psdi:textinput title="Description:"			gridrow="1" gridcol="3" 	   title="Description"	mbosetid="lochierchildren"  	mboattribute="childlocations.description"		displaytype="DESCRIPTION"					 lookup="longdesc"				readonly="true"				longdescreadonly="true"/>
			<psdi:textinput label="Item:"					gridrow="2" gridcol="2"  	   title="Item"			mbosetid="lochierchildren"		mboattribute="childlocations.itemnum"			displaytype="DEFAULT"														readonly="true"/>

			<psdi:grid id="TblButtons4"  buttons="3" form="tableForm"	top="50">
				<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>

</psdi:table>

<%
	}
%>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\location\main.jsp  -->

