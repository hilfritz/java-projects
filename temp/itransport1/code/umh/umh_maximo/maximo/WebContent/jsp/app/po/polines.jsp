<!-- begin jsp\app\po\polines.jsp.  --->
<%--
*********************************************************************************************************
Name: polines.jsp


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<head>
<title>MAXIMO - Purchase Orders - PO Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="polines.jsp?delayedValidation=mainForm">


<psdi:grid id="grid1" colwidths="102,100,320,80,120,100,158" border="true"  form="mainForm" left="15" vspacing="-10">
	<psdi:textinput label="PO:"		gridrow="1" gridcol="2"				mbosetid="rec"		mboattribute="ponum"	/>
	<psdi:textinput title="PO Description"		gridrow="1" gridcol="3"	mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
	<psdi:textinput label="Status:"		gridrow="1" gridcol="5"			mbosetid="rec"		mboattribute="status"	 />
	<psdi:textinput label="Total Cost:"	gridrow="1" gridcol="7"			mbosetid="rec"		mboattribute="totalcost"	readonly="true"  />
</psdi:grid>

	<psdi:table id="poline_table"
		mbosetid="polines"
		mboname="POLINE"
		parentmbo="rec"
		relationship="POLINE"
		orderby="polinenum"
		scope="sacontext"
		rowsperpage="12"
		title="PO Lines"
		form="mainForm"
		tabletype="editable">


		<psdi:tablebody norowmsg="No PO lines found." enablefilter="true">
			<psdi:columndefinition description="Line" 			 		dataattribute="polinenum"/>
			<psdi:columndefinition description="Item" 			 			dataattribute="itemnum"/>
			<psdi:columndefinition description="Description" 			 	dataattribute="description" />
			<psdi:columndefinition description="Quantity" 			 		dataattribute="orderqty"/>
			<psdi:columndefinition description="Order Unit" 			 	dataattribute="orderunit"/>
			<psdi:columndefinition description="Conversion" 		 		dataattribute="conversion"/>
			<psdi:columndefinition description="Unit Cost"	 			 	dataattribute="unitcost"/>
			<psdi:columndefinition description="Line Cost" 				 	dataattribute="linecost"/>
			<psdi:columndefinition description="Tax Code" 				 	dataattribute="tax1code"/>
			<psdi:columndefinition description="Tax" 				 		dataattribute="tax1"/>
			<psdi:columndefinition description="Distributed?"				dataattribute="isdistributed"/>
		</psdi:tablebody>


		<psdi:grid id="buttongrid1" buttons="3"  buttonwidth="120,120,80" form="mainForm">
			<psdi:button text="Select Spare Parts" buttonlink="polines.jsp?actions=seleqparts"	name="seleqparts"/>
			<psdi:button text="Vendor Items" buttonlink="polines.jsp?actions=venitems"	name="venitems"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

<psdi:tabledetails>

	<psdi:grid id="grid2" border="true" form="mainForm">

		<psdi:grid id="grid3" colwidths="100,120,96,234,120,100,100,91" form="mainForm" height="365">
			<psdi:textinput label="Line:"			gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="polinenum" sizeintable="7"/>
			<psdi:checkbox  label="Service?"			gridrow="1" gridcol="4" mbosetid="polines"		mboattribute="service"		/>
			<psdi:textinput label="Standard Service:"	gridrow="1" gridcol="6" mbosetid="polines"		mboattribute="schargecode"    lookup="schargecode"	/>
			<psdi:textinput label="Manufacturer:"		gridrow="2" gridcol="6" mbosetid="polines"		mboattribute="manufacturer" lookup="companies" menutype="normal" applink="company"	/>
			<psdi:textinput label="Model:"				gridrow="2" gridcol="8" mbosetid="polines"		mboattribute="modelnum"	 	/>
		</psdi:grid>

		<psdi:grid id="grid4" top="57" left="1" colwidths="99,120,234,96,120,100,100,105" form="mainForm" height="50">
			<psdi:textinput label="Item:"				gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="itemnum"		lookup="item" menutype="item" applink="item" defaultfocus="true"	secondapplink="inventor" sizeintable="5"/>
			<psdi:textinput  title="Item Description"	gridrow="1" gridcol="3" mbosetid="polines"  	mboattribute="description"	displaytype="DESCRIPTION" 	lookup="longdesc"  sizeintable="30"/>
			<psdi:textinput label="Category:"			gridrow="1" gridcol="6" mbosetid="polines"		mboattribute="category"	 	/>
			<psdi:textinput label="Catalog #:"			gridrow="1" gridcol="8" mbosetid="polines"		mboattribute="catalogcode"	/>
		</psdi:grid>

		<psdi:grid id="grid5" border="true" top="92"  colwidths="100,110"  form="mainForm"  gridpadding="10" height="293">
			<psdi:textinput label="Storeroom:"		gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="storeloc"	menutype="normal" applink="storeroom" lookup="storeroom"  />
			<psdi:textinput label="Quantity:"		gridrow="2" gridcol="2" mbosetid="polines"		mboattribute="orderqty"	 sizeintable="6"/>
			<psdi:textinput label="Order Unit:"		gridrow="3" gridcol="2" mbosetid="polines"		mboattribute="orderunit"	lookup="orderunit"    sizeintable="5"/>
			<psdi:textinput label="Conversion:"		gridrow="4" gridcol="2" mbosetid="polines"		mboattribute="conversion"	/>
			<psdi:textinput label="Unit Cost:"		gridrow="5" gridcol="2" mbosetid="polines"		mboattribute="unitcost"	 />
			<psdi:textinput label="Line Cost:"		gridrow="6" gridcol="2" mbosetid="polines"		mboattribute="linecost"	 sizeintable="7"/>
			<psdi:textinput label="Tax Code:"		gridrow="7" gridcol="2" mbosetid="polines"		mboattribute="tax1code"	 lookup="taxcode" sizeintable="4"/>
			<psdi:textinput label="Tax Amount:"		gridrow="8" gridcol="2" mbosetid="polines"		mboattribute="tax1"	 sizeintable="4"/>
			<psdi:textinput label="Loaded Cost:"	gridrow="9" gridcol="2" mbosetid="polines"		mboattribute="loadedcost"	 />
		</psdi:grid>

		<psdi:grid id="grid6" border="true" top="92" colwidths="138,113"  form="mainForm"  gridpadding="10"  left="209" height="125">
			<psdi:textinput label="Work Order:"			gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="wonum"		lookup="workorder" menutype="normal"  applink="wotrack"  />
			<psdi:textinput label="WO Task ID:"			gridrow="2" gridcol="2" mbosetid="polines"		mboattribute="taskid"		lookup="wptask" />
			<psdi:textinput label="Location:"			gridrow="3" gridcol="2" mbosetid="polines"		mboattribute="location"		lookup="locations" menutype="eqloc"	applink="location"/>
			<psdi:textinput label="Equipment:"			gridrow="4" gridcol="2" mbosetid="polines"		mboattribute="eqnum"		lookup="equipment" menutype="eqloc"	applink="equipmnt"  />
			<psdi:textinput label="GL Debit Account:"		gridrow="5" gridcol="2" mbosetid="polines"		mboattribute="gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator"   />
		</psdi:grid>

		<psdi:grid id="grid7" border="true" top="92" colwidths="185,40,160,136"  form="mainForm"  gridpadding="10"  left="459" height="105">
			<psdi:checkbox	label="Receipt Required?"		gridrow="1" gridcol="2" mbosetid="polines"	mboattribute="receiptreqd"	/>
			<psdi:checkbox	label="Inspection Required?"	gridrow="1" gridcol="4" mbosetid="polines"	mboattribute="inspectionrequired"	/>
			<psdi:checkbox	label="Issue on Receipt?"		gridrow="2" gridcol="2" mbosetid="polines"	mboattribute="issue"	/>
			<psdi:checkbox	label="Charge To Store?"		gridrow="2" gridcol="4" mbosetid="polines"	mboattribute="chargestore"	/>
			<psdi:checkbox	label="Distributed?"		gridrow="3" gridcol="2" 	mbosetid="polines"	mboattribute="isdistributed" />
			<psdi:checkbox	label="Prorate Service?"		gridrow="3" gridcol="4" mbosetid="polines"	mboattribute="prorateservice"	/>
		</psdi:grid>

		<psdi:grid id="grid8" border="true" top="215" colwidths="138,113"  form="mainForm"  gridpadding="10" left="209" height="170">
			<psdi:checkbox label="Receipts Complete?"		gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="receiptscomplete"	 />
			<psdi:textinput label="Quantity Received:"		gridrow="2" gridcol="2" mbosetid="polines"		mboattribute="receivedqty"	 />
			<psdi:textinput label="Received Unit Cost:"		gridrow="3" gridcol="2" mbosetid="polines"		mboattribute="receivedunitcost"	   />
			<psdi:textinput label="Received Line Cost:"		gridrow="4" gridcol="2" mbosetid="polines"		mboattribute="receivedtotalcost"	   />
			<psdi:textinput label="Requisition:"			gridrow="5" gridcol="2" mbosetid="polines"		mboattribute="mrnum"	  />
			<psdi:textinput label="Requisition Line:"		gridrow="6" gridcol="2" mbosetid="polines"		mboattribute="mrlinenum"	  />
			<psdi:textinput label="Quantity Rejected:"		gridrow="7" gridcol="2" mbosetid="polines"		mboattribute="rejectedqty"	 />
		</psdi:grid>

		<psdi:grid id="grid9" border="true" top="196" colwidths="110,130,120,161"  form="mainForm"  gridpadding="10" left="459" height="189">
			<psdi:textinput label="Agreement PO:"	gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="agreementponum" />
			<psdi:textinput label="Agreement Type:"	gridrow="1" gridcol="4" mbosetid="polines"		mboattribute="agreementpotype" />
			<psdi:textinput label="Entered By:"		gridrow="2" gridcol="2" mbosetid="polines"		mboattribute="enterby"	  />
			<psdi:textinput label="Entered Date:"	gridrow="2" gridcol="4" mbosetid="polines"		mboattribute="enterdate"	displaytype="DATETIME" lookup="datelookup"   />
			<psdi:textinput label="Requested By:"	gridrow="3" gridcol="2" mbosetid="polines"		mboattribute="requestedby" />
			<psdi:textinput label="Required Date:"	gridrow="3" gridcol="4" mbosetid="polines"		mboattribute="reqdeliverydate" 	displaytype="DATETIME" lookup="datelookup"   />
			<psdi:textinput label="Supervisor:"		gridrow="4" gridcol="2" mbosetid="polines"		mboattribute="supervisor" 		lookup="labor"	     />
			<psdi:textinput label="Vendor Date:"	gridrow="4" gridcol="4" mbosetid="polines"		mboattribute="vendeliverydate" 	displaytype="DATETIME" lookup="datelookup"   />
			<psdi:textinput label="Remarks:"		gridrow="5" gridcol="2" mbosetid="polines"		mboattribute="remark" displaytype="ADDRESS" lookup="longdesc"  />
		</psdi:grid>

		<psdi:grid id="buttongrid2" buttons="6" buttonwidth="120,120,120,80,80,80" form="mainForm" >
			<psdi:button text="Vendor Analysis"	buttonlink="polines.jsp?actions=viewvendor"	name="viewvendor"/>
			<psdi:button text="View Agreements"  	buttonlink="polines.jsp?actions=viewagreements"	name="viewagreements"/>
			<psdi:button text="Distribute Costs" 	buttonlink="polines.jsp?actions=distcosts"	name="distcosts"/>
			<psdi:tablebutton text="New Row" 		buttontype="new" default="true"/>
			<psdi:tablebutton text="Done"  			buttontype="close"/>
			<psdi:tablebutton text="Delete" 		buttontype="delete"/>
		</psdi:grid>
	</psdi:grid>

	</psdi:tabledetails>

</psdi:table>
</form>

<form name="DefaultForm" method="post" action="polines.jsp">
<psdi:grid id="grid10" title="Default Table Data" colwidths="110,200,130,180,130,130,100" form="DefaultForm"  border="true"   left="15" vspacing="-10">
			<psdi:textinput label="Work Order:"		gridrow="1" gridcol="2" mbosetid="polines"		mboattribute="wonum"		lookup="workorder" menutype="normal"  applink="wotrack"  defaultinput="true"/>
			<psdi:textinput label="Location:"		gridrow="1" gridcol="4" mbosetid="polines"		mboattribute="location"		lookup="locations" menutype="eqloc"	applink="location" defaultinput="true"/>
			<psdi:textinput label="Equipment:"		gridrow="1" gridcol="6" mbosetid="polines"		mboattribute="eqnum"		lookup="equipment" menutype="eqloc"	applink="equipmnt"  defaultinput="true"/>
			<psdi:textinput label="Storeroom:"		gridrow="2" gridcol="2" mbosetid="polines"		mboattribute="storeloc"	lookup="storeroom"  menutype="normal" applink="storeroom" defaultinput="true"/>
			<psdi:textinput label="Requested By:"	gridrow="2" gridcol="4" mbosetid="polines"		mboattribute="requestedby"  defaultinput="true"/>
			<psdi:textinput label="GL Debit Account:"	gridrow="2" gridcol="6" mbosetid="polines"	mboattribute="gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator"    defaultinput="true"/>
</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\po\polines.jsp  -->

