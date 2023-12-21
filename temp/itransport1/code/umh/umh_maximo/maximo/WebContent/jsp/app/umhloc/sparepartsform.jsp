<!-- begin jsp\app\equipmnt\sparepartsform.jsp.   -->
<%--
*********************************************************************************************************
Name: spareparts.jsp

Equipment Spare Parts Form.
This page is used to show equipment spare parts.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Spare Parts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="sparepartsform.jsp?delayedValidation=mainForm">

	<!--Main Spareparts Section-->

<psdi:grid id="grid1" colwidths="110,110,760" form="mainForm" border="true" left="15" vspacing="-10">
	<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"		title="Equipment"				mboattribute="eqnum"		  		mbosetid="rec"	displaytype="DEFAULT"		 />
	<psdi:textinput 						gridrow="1" gridcol="3"		title="Equipment Description"	mboattribute="description"			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
	<psdi:textinput label="Belongs To:"  	gridrow="2" gridcol="2"		title="Belongs To"				mboattribute="parent.eqnum"	   		mbosetid="rec"	displaytype="DEFAULT"		lookup="equipment"		menutype="EQLOCHIER" applink="EQUIPMNT" />
	<psdi:textinput 						gridrow="2" gridcol="3"		title="Belongs To Description"	mboattribute="parent.description" 	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"		longdescreadonly="true"		  />
</psdi:grid>

<psdi:table id="sub_assemb"
	mbosetid="eqchildren"
	parentmbo="rec"
	relationship="EQCHILDREN"
	rowsperpage="6"
	title="Subassemblies"
	tabletype="editable"
	form="mainForm">
	<psdi:tablebody norowmsg="No subassemblies found."	enablefilter="true">
		<psdi:columndefinition description="Equipment" 		dataattribute="eqnum" width="11%"/>
		<psdi:columndefinition description="Description"	dataattribute="description" 	showfilterfield="true"/>
		<psdi:columndefinition description="Location" 		dataattribute="location" width="11%"/>
      </psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails >
		<psdi:grid id="grid2" colwidths="110,110,300,460" form="mainForm" left="15" gridpadding="15"	border="true">
				<psdi:textinput label="Equipment:"				gridrow="1" gridcol="2" 	 	mbosetid="eqchildren"		mboattribute="eqnum"						displaytype="DEFAULT"				lookup="equipment"							menutype="eqlochier"				defaultfocus="true"/>
				<psdi:textinput title="Equipment Description:"	gridrow="1" gridcol="3" 		mbosetid="eqchildren"  		mboattribute="description"					displaytype="DESCRIPTION" 			lookup="longdesc" 	 longdescreadonly="true"/>
				<psdi:textinput label="Location:"				gridrow="2" gridcol="2" 		mbosetid="eqchildren"		mboattribute="location"						displaytype="DEFAULT"				lookup="locations" 							menutype="eqloc" 					applink="location" 	/>
				<psdi:textinput title="Location Description:"	gridrow="2" gridcol="3" 		mbosetid="eqchildren"  		mboattribute="location.description"			displaytype="DESCRIPTION" 			lookup="longdesc" 	 longdescreadonly="true"/>
			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm"		top="55">
				<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>
				<psdi:tablebutton text="Done" 		buttontype="close"/>
				<psdi:tablebutton text="Delete" buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>

</form>

<form name="mainForm2" method="post" action="sparepartsform.jsp?delayedValidation=mainForm2">
<psdi:table id="parts_table"
	mbosetid="sparepart"
	parentmbo="rec"
	relationship="SPAREPART"
	rowsperpage="6"
	title="Spare Parts"
	form="mainForm2"
	tabletype="editable"
      vspacing="-10">

	<psdi:tablebody norowmsg="No spare parts found."	enablefilter="true">
		<psdi:columndefinition description="Item"  			dataattribute="itemnum" 		width="9%"/>
		<psdi:columndefinition description="Description" 	dataattribute="item.description"	sortable="false"	showfilterfield="true"/>
		<psdi:columndefinition description="Quantity"  		dataattribute="quantity" 		width="9%"/>
		<psdi:columndefinition description="Remark" 		dataattribute="description" 	width="15%"/>
	</psdi:tablebody>
	<psdi:grid id="Tblbuttons3" buttons="2" buttonwidth="150,80"	form="mainForm2">
				<psdi:button text="Select Spare Parts" name="sparepart"  buttonlink="sparepartsform.jsp?actions=seleqparts"/>
				<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>
	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="110,110,300,460" form="mainForm2" gridpadding="20"	border="true"	gridpadding="15">
			<!-- Row One -->
				<psdi:textinput label="Item:"					gridrow="1" gridcol="2" 		mbosetid="sparepart"			mboattribute="itemnum"														displaytype="DEFAULT"	menutype="ITEM"	applink="item"		lookup="item" 	defaultfocus="true"	secondapplink="inventor"/>
				<psdi:textinput title="Item Description:"		gridrow="1" gridcol="3" 	 	mbosetid="sparepart"  			mboattribute="item.description"					displaytype="DESCRIPTION" lookup="longdesc"  readonly="true" longdescreadonly="true" />
			<!-- Row Two -->
				<psdi:textinput label="Quantity:"				gridrow="2" gridcol="2" 		mbosetid="sparepart"			mboattribute="quantity"													displaytype="DEFAULT" />
				<psdi:textinput label="Remark:"				gridrow="2" gridcol="4" 		mbosetid="sparepart"			mboattribute="description"										displaytype="DESCRIPTION" />

			<psdi:grid id="TblButtons4"  buttons="3"  form="mainForm2"		top="55">
				<psdi:tablebutton text="New Row" 	buttontype="new"		default="true"/>
				<psdi:tablebutton text="Done" 		buttontype="close"/>
				<psdi:tablebutton text="Delete" 	buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\equipmnt\sparepartsform.jsp  -->

