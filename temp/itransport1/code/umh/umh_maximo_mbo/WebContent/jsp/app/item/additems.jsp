<!-- begin jsp\app\item\additems.jsp. -->
<%--
*********************************************************************************************************
Name: additems.jsp


This page is used to  add items  to storeroom .

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:dialogtitle title="Add Items to Storeroom" />

<psdi:handlerequest classname="psdi.jsp.app.item.AddItemsHandler" />

<%@ include file="../../common/system/menubar.jsp" %>

<html>

<head>
<title>MAXIMO - Items - Add Items to Storeroom </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<form name="mainForm" method="post" action="additems.jsp">

<!-- Search Grid 1 -->
 <psdi:grid id="grid1"   border="true" >
 	<psdi:grid id="grid3"  colwidths="100,200,100,560" form="mainForm"  border="true" >
 		<psdi:textinput label="Storeroom:"		gridrow="1" gridcol="2" displaytype="DATETIME"	mbosetid="additems"	mboattribute="addToStoreLoc"   readonly="true" />
		<psdi:textinput label="Description:"	gridrow="1" gridcol="4" displaytype="DATETIME"	mbosetid="additems"  		mboattribute="LOCATIONS_ADDTOSTORE.DESCRIPTION"	displaytype="DESCRIPTION" 	lookup="longdesc" readonly="true" longdescreadonly="true"/>
	</psdi:grid>
	<br><br>

	<psdi:table id="inventorytable"
		mbosetid="newinventory"
		rowsperpage="12"
		tabletype="editable"
		title="Storeroom Information"
		tabletype="editable"
		mboname="INVENTORY"
		form="mainForm">

		  <psdi:tablebody norowmsg="No data found." noactioncolumn="true">
		  	  <psdi:columndefinition description="Item"		dataattribute="itemnum"/>
			  <psdi:columndefinition description="Default Bin"		dataattribute="binnum" />
			  <psdi:columndefinition description="Stock Category"		dataattribute="category" />
			  <psdi:columndefinition description="Standard Cost"		dataattribute="stdcost" />
			  <psdi:columndefinition description="Average Cost"		dataattribute="avgcost" />
			  <psdi:columndefinition description="Last Receipt Cost"	dataattribute="lastcost" />
			  <psdi:columndefinition description="Current Bin Balance"	dataattribute="curbal" />
			  <psdi:columndefinition description="Lot"	dataattribute="lotnum" />
		  </psdi:tablebody>
		  <psdi:tabledetails>

			<psdi:grid id="grid3" colwidths="150,150,200,460" form="mainForm" gridpadding="10" border="true" >
				<psdi:textinput label="Item:"					gridrow="2" gridcol="2" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="itemnum"	  displaytype="DATETIME" lookup="item" defaultfocus="true"/>
				<psdi:textinput label="Default Bin:"			gridrow="3" gridcol="2" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="binnum"  	/>
				<psdi:textinput label="Stock Category:"			gridrow="3" gridcol="4" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="category"  lookup="valuelist" />
				<psdi:textinput label="Standard Cost:"			gridrow="4" gridcol="2" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="stdcost"  />
				<psdi:textinput label="Last Receipt Cost:"		gridrow="4" gridcol="4" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="lastcost" />
				<psdi:textinput label="Current Bin Balance:"	gridrow="5" gridcol="2" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="curbal"  	/>
				<psdi:textinput label="Average Cost:"			gridrow="5" gridcol="4" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="avgcost"  />
				<psdi:textinput label="Lot:"		    	 	gridrow="6" gridcol="2" displaytype="DATETIME"	mbosetid="newinventory"			mboattribute="lotnum"  lookup="invlot"	size="15"/>

				<psdi:grid id="buttongrid2"  buttons="2" form="mainForm" top="150">
					<psdi:tablebutton text="Done"		buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
			</psdi:tabledetails>
	</psdi:table>
	<psdi:grid id="grid5" buttons="2" form="mainForm" >
		<psdi:button text="OK" 	name="ok"  default="true" clickmessage="Items have been added to the storeroom" />
		<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>

</psdi:grid>


</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\item\additems.jsp. -->