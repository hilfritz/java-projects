<!-- begin jsp\app\inventor\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

inventor storeroom Form.
This page is used to display and create inventor Items, view existing inventor, and edit also to edit inventor items.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="INVENTORY" actionclass="psdi.jsp.app.inventor.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Inventory - Inventory</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" border="true" height="245" left="15" vspacing="-10">
	<!--Main Inventory Section-->
	<psdi:grid id="grid2" border="true" left="0" top="0" height="113">
		<psdi:grid id="grid3" colwidths="120,120,300,200,100" form="mainForm" >
			<psdi:textinput label="Item:"				gridrow="1" gridcol="2"	title="Item"					mboattribute="itemnum"				  		mbosetid="rec"	displaytype="DEFAULT"		menutype="item"/>
			<psdi:textinput 							gridrow="1" gridcol="3"	title="Item Description"		mboattribute="item.description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true"/>
			<psdi:textinput label="Storeroom:"			gridrow="2" gridcol="2"	title="Storeroom"				mboattribute="location"						mbosetid="rec"	displaytype="DEFAULT"		menutype="normal" applink="storeroom" />
			<psdi:textinput 							gridrow="2" gridcol="3"	title="Storeroom Description"	mboattribute="locations.description"		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc" readonly="true" longdescreadonly="true" />

			<psdi:checkbox	label="Rotating?" 			gridrow="1" gridcol="5"	title="Rotating"				mboattribute="item.rotating"  		 		mbosetid="rec"  />
			<psdi:textinput label="Lot Type:"			gridrow="2" gridcol="5"	title="Lot Type"				mboattribute="item.lottype"					mbosetid="rec"	displaytype="DEFAULT"	    />
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="120,120,200,300,200" form="mainForm" >
			<psdi:checkbox	label="Capitalized?"   		gridrow="1" gridcol="5"	title="Capitalized"				mboattribute="item.capitalized"  		 	mbosetid="rec"  />

			<psdi:textinput label="Default Bin:"		gridrow="1" gridcol="2"	title="Default Bin"				mboattribute="binnum"		  	 			mbosetid="rec"	displaytype="DEFAULT"/>
			<psdi:textinput label="Standard Cost:"		gridrow="2" gridcol="2"	title="Standard Cost"			mboattribute="stdcost"		   				mbosetid="rec"	displaytype="DEFAULT"		 />

			<psdi:textinput label="Last Receipt Cost:" 	gridrow="1" gridcol="4"	title="Last Receipt Cost"		mboattribute="lastcost"  	  	 			mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput label="Average Cost:"		gridrow="2" gridcol="4"	title="Average Cost"			mboattribute="avgcost"  	  	 			mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput label="Stock Category:"		gridrow="2" gridcol="5"	title="Stock Category"			mboattribute="category"  	  	 			mbosetid="rec"	displaytype="DEFAULT"		 lookup="valuelist"/>

		</psdi:grid>
	</psdi:grid>

	<psdi:grid id="grid5" colwidths="200,110" form="mainForm"  title="Balance Summary" top="112" left="0" border="true" height="135">
		<psdi:textinput label="Current Balance:"				gridrow="1" gridcol="2"	title="Current Balance"				mboattribute="curbaltotal"	 	mbosetid="rec"	displaytype="DEFAULT"		 />
		<psdi:textinput label="Quantity Currently Reserved:"	gridrow="2" gridcol="2"	title="Quantity Currently Reserved"	mboattribute="reservedqty"	 	mbosetid="rec"	displaytype="DEFAULT"		 />
		<psdi:textinput label="Expired Quantity In Stock:"		gridrow="3" gridcol="2"	title="Expired Quantity In Stock"	mboattribute="expiredqty"	 	mbosetid="rec"	displaytype="DEFAULT"		 />
		<psdi:textinput label="Quantity Available:"				gridrow="4" gridcol="2"	title="Quantity Available"			mboattribute="avblbalance"	 	mbosetid="rec"	displaytype="DEFAULT"		 />
	</psdi:grid>

	<psdi:grid id="grid8" colwidths="120,115" form="mainForm"  title="ABC Analysis" top="112" left="306" border="true" height="135" >
		<psdi:textinput label="ABC Type:"						gridrow="1" gridcol="2"	title="ABC Type"					mboattribute="abctype"  		mbosetid="rec"	displaytype="DEFAULT"		 displaytype="date" 		lookup="valuelist" />
		<psdi:textinput label="Count Frequency:"  				gridrow="2" gridcol="2"	title="Count Frequency"				mboattribute="ccf"	 			mbosetid="rec"	displaytype="DEFAULT"		 displaytype="date"/>
	</psdi:grid>

	<psdi:grid id="grid7"	colwidths="120,102,120,100" form="mainForm"  title="Issue History" top="112" left="538" border="true" height="135">
		<psdi:textinput label="Last Issue Date:"				gridrow="1" gridcol="2"	title="Last Issue Date"				mboattribute="lastissuedate"  	mbosetid="rec"	displaytype="DEFAULT"		 displaytype="datetime" 		lookup="datelookup" />
		<psdi:textinput label="Year To Date:"					gridrow="2" gridcol="2"	title="Year To Date"				mboattribute="issueytd"	 		mbosetid="rec"	displaytype="DEFAULT"		 displaytype="date"/>
		<psdi:textinput label="2 Years Ago:"					gridrow="2" gridcol="4"	title="2 Years Ago"					mboattribute="issue2yrago"		mbosetid="rec"	displaytype="DEFAULT"		 displaytype="date"/>
		<psdi:textinput label="Last Year:"						gridrow="3" gridcol="2"	title="Last Year"					mboattribute="issue1yrago"		mbosetid="rec"	displaytype="DEFAULT"		 displaytype="date"/>
		<psdi:textinput label="3 Years Ago:"					gridrow="3" gridcol="4"	title="3 Years Ago"					mboattribute="issue3yrago"		mbosetid="rec"	displaytype="DEFAULT"		 displaytype="date"/>
	</psdi:grid>


</psdi:grid>

<psdi:table id="invbalances_table"
      mbosetid="invbal"
      scope="sacontext"
      startrow="0"
      rowsperpage="10"
      form="mainForm"
      title="Balances"
      tabletype="editable"
      parentmbo="rec"
      relationship="INVBALANCES">

      <psdi:tablebody norowmsg="No balances found."	enablefilter="true">
          <psdi:columndefinition description="Bin"  							dataattribute="binnum"/>
          <psdi:columndefinition description="Lot"  							dataattribute="lotnum"/>
          <psdi:columndefinition description="Current Balance"  				dataattribute="curbal"/>
          <psdi:columndefinition description="Physical Count"  					dataattribute="physcnt"/>
          <psdi:columndefinition description="Count Date" 	 					dataattribute="physcntdate"/>
          <psdi:columndefinition description="Reconciled?"  					dataattribute="reconciled"/>
          <psdi:columndefinition description="Shelf Life(Days)"  			  	dataattribute="shelflife" 	sortable="false"/>
          <psdi:columndefinition description="Expiration Date"  				dataattribute="useby" 		sortable="false"/>
      </psdi:tablebody>

      <psdi:grid id="Tblbuttons1" buttons="3"	buttonwidth="200,200,80"	form="mainForm">
          <psdi:button text="Current Balance Adjustment" name="curbaladj"	buttonlink="main.jsp?actions=curbaladj"/>
          <psdi:button text="Physical Count Adjustment" name="pyhscntadj"	buttonlink="main.jsp?actions=physcntadj"/>
          <psdi:tablebutton text="New Row" buttontype="new" />
      </psdi:grid>

      <psdi:tabledetails>
        <psdi:grid id="grid12" colwidths="190,300,150,100,240" form="mainForm" border="true" >
            <psdi:textinput label="Bin:"							gridrow="1" gridcol="2" title="Table Window Bin"					mbosetid="invbal"		mboattribute="binnum"	  		displaytype="DEFAULT"		defaultfocus="true"/>
            <psdi:textinput label="Lot:"							gridrow="1" gridcol="4" title="Table Window Lot"					mbosetid="invbal"		mboattribute="lotnum"			displaytype="DEFAULT"		lookup="invlot"/>

            <psdi:textinput label="Current Balance:"  				gridrow="2" gridcol="2" title="Table Window Current Balance"  		mbosetid="invbal"  		mboattribute="curbal"	  		displaytype="DEFAULT"	 />
            <psdi:textinput label="Physical Count:"	 				gridrow="2" gridcol="4" title="Table Window Physical Count"	  		mbosetid="invbal"  		mboattribute="physcnt"	  		displaytype="DEFAULT"		/>

            <psdi:textinput label="Count Date:" 	 				gridrow="3" gridcol="2" title="Table Window Current Balance"  		mbosetid="invbal"  		mboattribute="physcntdate"	 	displaytype="DATETIME"		lookup="datelookup"/>
            <psdi:checkbox	label="Reconciled?"  					gridrow="3" gridcol="4"	title="Table Window Rotating"			  	mbosetid="invbal"  		mboattribute="reconciled"		/>

            <psdi:textinput label="Shelf Life(Days):"  				gridrow="4" gridcol="2" title="Table Window Shelf Life"  			mbosetid="invbal"		mboattribute="shelflife"	 	displaytype="DEFAULT"	 />
            <psdi:textinput label="Expiration Date:"				gridrow="4" gridcol="4" title="Table Window Expiration Date"   		mbosetid="invbal"		mboattribute="useby"	 		displaytype="datetime" 		lookup="datelookup"/>

            <psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="100">
                  <psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
                  <psdi:tablebutton text="Done" buttontype="close"/>
                  <psdi:tablebutton text="Delete"		buttontype="delete"/>
            </psdi:grid>

        </psdi:grid>
      </psdi:tabledetails>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\inventor\storeroom.jsp  -->

