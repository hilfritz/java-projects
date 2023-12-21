<!-- begin jsp\app\inventor\issuecuritem.jsp. -->
<%--
*********************************************************************************************************
Name: issuecuritem.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="ISSUECURRENTITEM" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - Issue Current Item</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Issue Current Item" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="issuecuritem.jsp">
	<psdi:grid id="grid4" title="Storeroom" titlealign="center"  form="mainForm"	colwidths="170,150,150,150,150,210"	 border="true" left="15" vspacing="-10">
		<psdi:textinput label="Item:"						gridrow="1" gridcol="2"	mboattribute="itemnum"		   title="Item"					mbosetid="virtualset"	displaytype="DEFAULT"		menutype="item"/>
		<psdi:textinput label="Description:" 				gridrow="1" gridcol="4"	mboattribute="item.description" title="Item Description"		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true"/>

		<psdi:textinput label="Storeroom:"			 		gridrow="2" gridcol="2"	mboattribute="storeloc"		   title="Storeroom"		 	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="storeroom" 		menutype="normal"	applink="storeroom"/>
		<psdi:textinput label="Bin:"				 		gridrow="2" gridcol="4"	mboattribute="binnum"		   title="Binnum"   			mbosetid="virtualset"	displaytype="DEFAULT"	   	lookup="binnum"/>
		<psdi:textinput label="Lot:"				 		gridrow="2" gridcol="6"	mboattribute="lotnum"		   title="Lot Type"  		 	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="invballot"/>
	</psdi:grid>

	<psdi:grid id="grid3" colwidths="170,150,150,150,150,210" form="mainForm" titlealign="center"  title="Details" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Quantity:"			 		gridrow="1" gridcol="2"	mboattribute="quantity"		   title="Issue Quantity"	 	mbosetid="virtualset"	displaytype="DEFAULT"		/>
		<psdi:textinput label="Work Order:"			 		gridrow="1" gridcol="4"	mboattribute="wonum"		   title="Work Order Number"   	mbosetid="virtualset"	displaytype="DEFAULT"		menutype="normal" applink="wotrack"	lookup="workorder"/>
		<psdi:textinput label="Unit Cost:"			 		gridrow="1" gridcol="6"	mboattribute="unitcost"		   title="Unit Cost"  		 	mbosetid="virtualset"	displaytype="DEFAULT"		/>

		<psdi:textinput label="Rotating Equipment:"	 		gridrow="2" gridcol="2"	mboattribute="roteqnum"		   title="Rotating Equipment"	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="equipment"			menutype="eqloc"/>
		<psdi:textinput label="WO Task ID:" 			 	gridrow="2" gridcol="4"	mboattribute="taskid"	   	   title="Work Plan Task ID" 	mbosetid="virtualset"	displaytype="DEFAULT"		/>
		<psdi:textinput label="Line Cost:"			 		gridrow="2" gridcol="6"	mboattribute="linecost"		   title="Line Cost"  		 	mbosetid="virtualset"	displaytype="DEFAULT"		/>

		<psdi:textinput label="Issue Type:"	 				gridrow="3" gridcol="2"	mboattribute="issuetype"  	   title="Issue Type"			mbosetid="virtualset"	displaytype="DEFAULT"		lookup="valuelist"/>
		<psdi:textinput label="Equipment:"			 		gridrow="3" gridcol="4"	mboattribute="eqnum"		   title="Equipment Number"   	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="equipment" 		menutype="eqloc" 	applink="equipmnt"/>

		<psdi:checkbox	label="Rotating?" 					gridrow="3" gridcol="6"	mboattribute="rotating" 	   title="Rotating"				mbosetid="virtualset"  		 />

		<psdi:textinput label="Requisition:"	 			gridrow="4" gridcol="2"	mboattribute="mrnum"		   title="Mr Number"  		 	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="mr" menutype="normal" applink="buyer"/>
		<psdi:textinput label="Location:"			 		gridrow="4" gridcol="4"	mboattribute="location"		   title="Location"  		 	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="locations" menutype="eqloc" applink="location"/>

		<psdi:textinput label="Entered By:"	gridrow="6" gridcol="2"	mboattribute="enterby"		   title="Entered By"		 	mbosetid="virtualset"	displaytype="DEFAULT"	/>
		<psdi:textinput label="Entered Date:"		 		gridrow="6" gridcol="4"	mboattribute="enterdate"  	   title="Entered Date"   	   	mbosetid="virtualset"	displaytype="DATETIME"		lookup="datelookup"/>

		<psdi:textinput label="GL Debit Account:"  	 		gridrow="7" gridcol="2"	mboattribute="gldebitacct"	   title="Debit GL Account"	   	mbosetid="virtualset"	displaytype="GLACCOUNT"		lookup="glnavigator"/>
		<psdi:textinput label="GL Credit Account:"		   	gridrow="7" gridcol="4"	mboattribute="glcreditacct"    title="Credit GL Account"   	mbosetid="virtualset"	displaytype="GLACCOUNT"		lookup="glnavigator"/>

		<psdi:textinput label="Issue To:"				   	gridrow="8" gridcol="2"	mboattribute="issueto"  	   title="Issue To"  		 	mbosetid="virtualset"	displaytype="DEFAULT"		lookup="labor"	menutype="normal"	applink="labor"/>
		<psdi:textinput label="Memo:"			  	 		gridrow="8" gridcol="4"	mboattribute="memo"	  		   title="Memo"	 		   		mbosetid="virtualset"	displaytype="DESCRIPTION"  />

		<psdi:grid id="grid7" buttons="2" form="mainForm" top="170" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Item has been issued."/>
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

	</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\issuecuritem.jsp. -->