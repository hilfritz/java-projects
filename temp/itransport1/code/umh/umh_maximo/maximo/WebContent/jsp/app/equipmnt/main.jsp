<!-- begin jsp\app\equipmnt\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Equipment Main Form.
This page is used to create a new piece of equipment, view an existing equipment, and edit also to edit an equipment.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%-- Main App Beans --%>
<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" />


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" left="15" border="true" height="425" colwidths="980" vspacing="-10">
	<!--Main Equipment Section-->
	<psdi:grid id="grid2" border="true" colwidths="980" left="0" top="0"  >
		<psdi:grid id="grid3" colwidths="120,110,310"  form="mainForm"  top="0"	border="true">
			<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"			title="Equipment"					mboattribute="eqnum"					mbosetid="rec"	displaytype="DEFAULT"		/>
			<psdi:textinput 						gridrow="1" gridcol="3"			title="Equipment Description"		mboattribute="description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />

			<psdi:textinput label="Belongs To:"		gridrow="2" gridcol="2"			title="Belongs To"					mboattribute="parent"					mbosetid="rec"	displaytype="DEFAULT"		lookup="equipment" 		menutype="eqlochier" 				applink="equipmnt"/>
			<psdi:textinput 						gridrow="2" gridcol="3"			title="Belongs To Description"		mboattribute="parent.description"	   	mbosetid="rec" 	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true" />

			<psdi:textinput label="Location:"		gridrow="3" gridcol="2"			title="Location"					mboattribute="location"					mbosetid="rec"	displaytype="DEFAULT"		lookup="locations" 		menutype="eqloc" 					applink="location" />
			<psdi:textinput 						gridrow="3" gridcol="3"	 		title="Location Description"		mboattribute="location.description"		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true" />

			<psdi:textinput label="Bin:"  			gridrow="4" gridcol="2" 		title="Bin"							mboattribute="binnum"					mbosetid="rec"	displaytype="DEFAULT"		 lookup="binnum"/>

			<psdi:textinput label="Item:"			gridrow="5" gridcol="2"			title="Item"						mboattribute="itemnum"					mbosetid="rec"	displaytype="DEFAULT"		lookup="item" 			menutype="item" 					applink="item"	secondapplink="inventor"/>
			<psdi:textinput 						gridrow="5" gridcol="3"		   	title="Item Description"			mboattribute="ITEM.description"	 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"longdescreadonly="true"  />
		</psdi:grid>
		<!-- Details Section-->
		<psdi:grid id="grid4"  colwidths="110,110,110,111" form="mainForm" title="Details" vspacing="21" border="true" left="539" top="0">
			<psdi:textinput label="Calendar:" 		gridrow="1" gridcol="2"		 	title="Calendar"		mboattribute="calnum"					mbosetid="rec"	displaytype="datetime"		lookup="calendar"			 />
			<psdi:textinput label="Priority:"  		gridrow="1" gridcol="4" 		title="Priority"		mboattribute="PRIORITY"					mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput label="Asset:" 			gridrow="2" gridcol="2" 		title="Asset"			mboattribute="assetnum"  				mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput label="Failure Class:" 	gridrow="2" gridcol="4" 		title="Failure Class"	mboattribute="failurecode"				mbosetid="rec"	displaytype="DEFAULT"		lookup="failureclass"			menutype="normal" 		applink="failure" 	applinkquery="FAILURELIST.failurelist" applinkkey="failurelist" applinkreturn="failurecode"/>
			<psdi:textinput label="Serial#:"   		gridrow="3" gridcol="2" 		title="Serial"			mboattribute="serialnum"				mbosetid="rec"	displaytype="DEFAULT"		 />
		</psdi:grid>

		<psdi:grid id="grid9"  vspacing="10" colwidths="120,110,310" form="mainForm" title="Purchase Information" top="130"  border="true">
			<psdi:textinput label="Vendor:"			gridrow="1" 	gridcol="2"			title="Vendor"						mboattribute="VENDOR"					mbosetid="rec"	displaytype="DEFAULT"		lookup="companies"  	menutype="normal"					applink="company"/>
			<psdi:textinput 						gridrow="1" 	gridcol="3"	   		title="Vendor Description"			mboattribute="COMPANIES.NAME"  	   		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true"  />

			<psdi:textinput label="Manufacturer:"  		gridrow="2" 	gridcol="2"			title="Manufacturer"				mboattribute="manufacturer"  			mbosetid="rec"	displaytype="DEFAULT"		lookup="companies" 		menutype="normal"					applink="company" />
			<psdi:textinput 						gridrow="2" 	gridcol="3"		   	title="Manufacturer Description"	mboattribute="manufacturer.name"  		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true" />
			<psdi:textinput label="Installation Date:"	gridrow="3" 	gridcol="2"			title="Installation Date"	mboattribute="installdate"		mbosetid="rec"	displaytype="date"													lookup="datelookup"									size="10"/>
			<psdi:textinput label="Warranty Date:"    	gridrow="4" 	gridcol="2"  		title="Warranty Date"		mboattribute="warrantyexpdate"	mbosetid="rec"	displaytype="date"													lookup="datelookup" 							 size="10"/>
			<psdi:textinput label="Purchase Price:" 	gridrow="5" 	gridcol="2" 		title="Purchase Price"		mboattribute="purchaseprice"  	mbosetid="rec"	displaytype="DEFAULT"	 											 />
			<psdi:textinput label="Replacement Cost:" 	gridrow="6" 	gridcol="2" 		title="Replacement Cost"	mboattribute="replacecost"		mbosetid="rec"	displaytype="DEFAULT"	 								/>
		</psdi:grid>



	<!-- Downtime Section-->
			<psdi:grid id="grid5"  vspacing="10" colwidths="200,340" form="mainForm" title="Downtime" top="305" border="true">
			<psdi:checkbox	label="Up?" 				gridrow="1" 	gridcol="2"		  	title="Equipment Up?"	mboattribute="isrunning"  			mbosetid="rec"  />
			<psdi:textinput label="Date:"  				gridrow="2" 	gridcol="2"		  	title="Date"			mboattribute="statusdate"  			mbosetid="rec"	displaytype="datetime"				lookup="datelookup" />
			<psdi:textinput label="Total Downtime:" 	gridrow="3" 	gridcol="2"			title="Total Downtime"	mboattribute="totdowntime"			mbosetid="rec"	displaytype="datetime"	 		/>
		</psdi:grid>

	<!-- Costs Section-->


		<psdi:grid id="grid7"  vspacing="10" colwidths="220,221" form="mainForm" title="Costs" vspacing="20" left="539"	top="130" border="true" height="176">
			<psdi:textinput label="Total:" 				gridrow="1" 	gridcol="2"			title="Total"				mboattribute="totalcost" 		mbosetid="rec"	displaytype="DEFAULT"		/>
			<psdi:textinput label="YTD:"  				gridrow="2" 	gridcol="2" 		title="YTD"					mboattribute="ytdcost"	 		mbosetid="rec"	displaytype="DEFAULT"																			 />
			<psdi:textinput label="Budgeted:" 			gridrow="3" 	gridcol="2" 		title="Budgeted"			mboattribute="budgetcost"		mbosetid="rec"	displaytype="DEFAULT"	 	/>
			<psdi:textinput label="Inventory:" 			gridrow="4" 	gridcol="2" 		title="Inventory"			mboattribute="invcost"	 		mbosetid="rec"	displaytype="DEFAULT"	 	/>
		</psdi:grid>

		<psdi:grid id="grid11"  vspacing="10" colwidths="220,221" form="mainForm" title="Modified" top="305" left="539"	border="true" height="120">
			<psdi:textinput label="Modified By:"		gridrow="1" 	gridcol="2"			title="Modified By"			mboattribute="changeby"	 		mbosetid="rec"	displaytype="default"				/>
			<psdi:textinput label="Date:"   		 	gridrow="2" 	gridcol="2" 	  	title="Modified Date"  		mboattribute="changedate"	 	mbosetid="rec"	displaytype="DATETIME"			lookup="datelookup"			 />
		</psdi:grid>

	</psdi:grid>

</psdi:grid>
</form>



</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\equipmnt\main.jsp  -->

