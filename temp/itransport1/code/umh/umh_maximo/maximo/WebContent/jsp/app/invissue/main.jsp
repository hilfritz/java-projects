<!-- begin jsp\app\invissue\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Invissue Main Form.  Issue.
This page is used to create a new piece of invissue, view an existing invissue, and edit also to edit an invissue.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.invissue.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Issues And Transfers - Issue</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1"  border="true" left="15" vspacing="-10">
	<psdi:grid id="grid3" colwidths="150,100,300"  form="mainForm" >
		<psdi:textinput label="From Storeroom:"	gridrow="1" gridcol="2"		title="Storeroom"				mboattribute="location"					mbosetid="rec"	displaytype="DEFAULT"		/>
		<psdi:textinput 						gridrow="1" gridcol="3"		title="Storeroom Description"	mboattribute="description"				mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true" 	readonly="true"/>
	</psdi:grid>
</psdi:grid>
<psdi:table id="issuetab_table"
      mbosetid="issuetab"
      scope="sacontext"
      startrow="0"
      form="mainForm"
      rowsperpage="9"
      tabletype="editable"
      mboname="LOCATIONS"
      parentmbo="rec"
      relationship="MATUSETRANSISSUE">

      <psdi:tablebody norowmsg="No records found.">
            <psdi:columndefinition description="Item"  				dataattribute="itemnum" 				/>
            <psdi:columndefinition description="Description"  		dataattribute="item.description" 		/>
            <psdi:columndefinition description="Bin"  				dataattribute="binnum" 		/>
            <psdi:columndefinition description="Rotating Equipment" dataattribute="roteqnum" 	/>
            <psdi:columndefinition description="Issue Type" 		dataattribute="issuetype" 	/>
            <psdi:columndefinition description="Issue Quantity" 	dataattribute="positivequantity" 	/>
            <psdi:columndefinition description="Work Order" 		dataattribute="wonum" 		/>
      </psdi:tablebody>

      <psdi:grid id="Tblbuttons1" buttonwidth="150,150,80"	form="mainForm">
            <psdi:button text="Select Items for Return" 	name="return"  	buttonlink="main.jsp?actions=returns"/>
            <psdi:button text="Select Reserved Items" 		name="resitems"  		action="resitems"/>
            <psdi:tablebutton text="New Row" buttontype="new"	/>
      </psdi:grid>


      <psdi:tabledetails>
                        <psdi:grid id="grid3" colwidths="162,150,140,230,128,170" form="mainForm"  border="true">
                              <psdi:textinput label="Item:"					gridrow="1" gridcol="2" title="Item"					mbosetid="issuetab"		mboattribute="itemnum"														displaytype="DEFAULT"		 				lookup="item" 				menutype="item" 	applink="item" 	defaultfocus="true"	secondapplink="inventor"/>
                              <psdi:textinput label="Description:"			gridrow="1" gridcol="4" title="Item Description"		mbosetid="issuetab"		mboattribute="item.description"					displaytype="DESCRIPTION"			lookup="longdesc" longdescreadonly="true" 			readonly="true"/>

                              <psdi:textinput label="Quantity:"				gridrow="2" gridcol="2" title="Quantity"				mbosetid="issuetab"		mboattribute="positivequantity"					displaytype="DEFAULT"		 				/>
                              <psdi:textinput label="Issue Unit:"				gridrow="2" gridcol="4" title="Issue Unit"				mbosetid="issuetab"		mboattribute="inventory.issueunit"		displaytype="DEFAULT"		 				readonly="true"/>
                              <psdi:textinput label="Unit Cost:"  			gridrow="2" gridcol="6" title="Unit Cost"				mbosetid="issuetab"		mboattribute="unitcost"													displaytype="DEFAULT"		 				/>

                              <psdi:textinput label="Bin:"					gridrow="3" gridcol="2" title="Bin"						mbosetid="issuetab"		mboattribute="binnum"															displaytype="DEFAULT"		 				lookup="binnum"/>
                              <psdi:textinput label="Rotating Equipment:"		gridrow="3" gridcol="4" title="Rotating Equipment"		mbosetid="issuetab"		mboattribute="roteqnum"													displaytype="DEFAULT"							lookup="equipment" 				menutype="eqloc" 	applink="equipmnt"	 />
                              <psdi:textinput label="Line Cost:"				gridrow="3" gridcol="6" title="Line Cost"				mbosetid="issuetab"		mboattribute="linecost"													displaytype="DEFAULT"		 				/>

                              <psdi:textinput label="Work Order:"				gridrow="4" gridcol="2" title="Work Order"				mbosetid="issuetab"		mboattribute="wonum"																displaytype="DEFAULT"		 				menutype="normal" 				applink="wotrack"	lookup="workorder"		/>
                              <psdi:textinput label="Equipment:"  			gridrow="4" gridcol="4" title="Equipment"				mbosetid="issuetab"		mboattribute="eqnum"																displaytype="DEFAULT"							lookup="equipment" 			menutype="eqloc" 	applink="equipmnt"		 />
                              <psdi:textinput label="Location:"				gridrow="4" gridcol="6" title="Location"				mbosetid="issuetab"		mboattribute="location"													displaytype="DEFAULT"		 				lookup="locations" 		 menutype="eqloc"	applink="location"		/>

                              <psdi:textinput label="GL Debit Account:"  		gridrow="5" gridcol="2" title="Gl Debit Account"		mbosetid="issuetab"		mboattribute="gldebitacct"										displaytype="GLACCOUNT"					lookup="glnavigator" 	/>
                              <psdi:textinput label="Issue Type:"				gridrow="5" gridcol="4" title="Issue Type"				mbosetid="issuetab"		mboattribute="issuetype"												displaytype="DEFAULT"		 				lookup="valuelist" 			/>
                              <psdi:textinput label="Lot:"					gridrow="5" gridcol="6" title="Lot"						mbosetid="issuetab"		mboattribute="lotnum"															displaytype="DEFAULT"		 				lookup="invballot"/>

                              <psdi:textinput label="GL Credit Account:"  	gridrow="6" gridcol="2" title="Credit GL Account"		mbosetid="issuetab"		mboattribute="glcreditacct"	 							displaytype="GLACCOUNT"						lookup="glnavigator" />
                              <psdi:textinput label="Enter By:"   			gridrow="6" gridcol="4" title="Enter By"				mbosetid="issuetab"		mboattribute="enterby"														displaytype="DEFAULT"		 					/>
                              <psdi:textinput label="Request #"   		 	gridrow="6" gridcol="6" title="Request"					mbosetid="issuetab"		mboattribute="invreserve.requestnum"displaytype="DEFAULT"		 					readonly="true"/>

                              <psdi:textinput label="WO Task ID:"				gridrow="7" gridcol="2" title="WO Task ID"				mbosetid="issuetab"		mboattribute="taskid"										displaytype="DEFAULT"	lookup="wptask"		/>
                              <psdi:textinput label="Meter 1 Reading:"   		gridrow="7" gridcol="4" title="Meter 1 Reading"			mbosetid="issuetab"		mboattribute="meterreading"									displaytype="DEFAULT"		 				/>
                              <psdi:textinput label="Meter 2 Reading:"   		gridrow="7" gridcol="6" title="Meter 2 Reading"			mbosetid="issuetab"		mboattribute="meterreading2"								displaytype="DEFAULT"		 				/>

                              <psdi:textinput label="Issue To:"  				gridrow="8" gridcol="2" title="Issue To"				mbosetid="issuetab"		mboattribute="issueto"														displaytype="DEFAULT" 							lookup="labor"	menutype="normal"	applink="labor"	/>
                              <psdi:textinput label="Category:"		 		gridrow="8" gridcol="4" title="Category"				mbosetid="issuetab"		mboattribute="inventory.category"			displaytype="DEFAULT"		 					readonly="true"/>
                              <psdi:checkbox 	label="Outside?"			   	gridrow="8" gridcol="6" title="Outside"					mbosetid="issuetab"		mboattribute="outside"		 										 />

                              <psdi:textinput label="Actual Date:"   			gridrow="9" gridcol="2" title="Actual Date"				mbosetid="issuetab"		mboattribute="actualdate"											displaytype="DATETIME"		 				lookup="datelookup"/>
                              <psdi:textinput label="Memo:"  					gridrow="9" gridcol="4" title="Memo"					mbosetid="issuetab"		mboattribute="memo"  	 													displaytype="DESCRIPTION" 			/>

                              <psdi:textinput label="Transaction Date:"  		gridrow="10" gridcol="2" 	title="Transaction Date"		mbosetid="issuetab"		mboattribute="transdate"   									displaytype="DATETIME"  			 	/>
                              <psdi:textinput label="Requisition:"  			gridrow="10" gridcol="4"  	title="Requisition Number"  	mbosetid="issuetab"		mboattribute="mrnum"																displaytype="DEFAULT"		 lookup="mr"	applink="buyer"		menutype="normal"/>
                              <psdi:textinput label="Requisition Line:"  		gridrow="10" gridcol="6" 	title="Requisition Line"  		mbosetid="issuetab"		mboattribute="mrlinenum"												displaytype="DEFAULT"		 					/>

                              <psdi:textinput label="New Physical Count:"  	gridrow="11" gridcol="2"   	title="New Physical Count"		mbosetid="issuetab"		mboattribute="newphyscnt"   								displaytype="DEFAULT"  			 	/>
                              <psdi:textinput label="New Physical Date:"  	gridrow="11" gridcol="4"  	title="New Physical Count Date"	mbosetid="issuetab"		mboattribute="NEWPHYSCNTDATE"   				displaytype="DATETIME"  			  lookup="datelookup"	/>

                              <psdi:grid id="TblButtons2"  buttons="3" form="mainForm" top="250">
                                    <psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>
                                    <psdi:tablebutton text="Done" 		buttontype="close"/>
                                    <psdi:tablebutton text="Delete"		buttontype="delete"/>
                              </psdi:grid>

                        </psdi:grid>

      </psdi:tabledetails>
</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\invissue\main.jsp  -->

