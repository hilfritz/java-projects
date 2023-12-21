<!-- begin jsp\app\inventor\reorder.jsp.   -->
<%--
*********************************************************************************************************
Name: reorder.jsp

Reorder Details main tab.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Inventory - Reorder Details</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="reorder.jsp?delayedValidation=mainForm">

	<!--Main Inventory Section-->
      <psdi:grid id="grid3" colwidths="120,100,320,440" form="mainForm"  border="true" left="15" vspacing="-10">
            <psdi:textinput label="Item:"			gridrow="1" gridcol="2"	title="Item"					mboattribute="itemnum"				  		mbosetid="rec"	displaytype="DEFAULT"	menutype="item"/>
            <psdi:textinput 					gridrow="1" gridcol="3"	title="Item Description"		mboattribute="item.description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"/>
            <psdi:textinput label="Storeroom:"		gridrow="2" gridcol="2"	title="Storeroom"				mboattribute="location"						mbosetid="rec"	displaytype="DEFAULT"		lookup="storeroom" menutype="normal" applink="storeroom" />
            <psdi:textinput 					gridrow="2" gridcol="3"	title="Storeroom Description"	mboattribute="locations.description"		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true" readonly="true"/>
      </psdi:grid>

      <psdi:grid id="grid5" colwidths="130,90,220,150,150,240" form="mainForm"  title="Reorder Details" left="15" border="true" vspacing="-10">
            <psdi:textinput label="Reorder Point:"					gridrow="1" gridcol="2"	title="Reorder Point"		mboattribute="minlevel"	 	mbosetid="rec"	displaytype="DEFAULT"		 />
            <psdi:textinput label="Lead Time Days:"					gridrow="1" gridcol="4"	title="Lead Time Days"		mboattribute="deliverytime" mbosetid="rec"	displaytype="DEFAULT"		 />
            <psdi:textinput label="Issue Unit:"   					gridrow="1" gridcol="6"	title="Issue Unit"			mboattribute="issueunit"  	mbosetid="rec"	displaytype="DEFAULT"	  lookup="orderunit"	 />
            <psdi:textinput label="Safety Stock:"					gridrow="2" gridcol="2"	title="Safety Stock"		mboattribute="sstock"	 	mbosetid="rec"	displaytype="DEFAULT"		 />
            <psdi:textinput label="Economic Order Qty:"	 			gridrow="2"	gridcol="4"	title="Economic Order Qty"	mboattribute="orderqty" 	mbosetid="rec"	displaytype="DEFAULT"		 />
            <psdi:textinput label="Order Unit:"   					gridrow="2" gridcol="6"	title="Order Unit"			mboattribute="orderunit"  	mbosetid="rec"	displaytype="DEFAULT"	  lookup="orderunit"	 />
            <psdi:textinput label="Conversion Factor:"				gridrow="3" gridcol="6"	title="Conversion Factor"	mboattribute="conversion"   mbosetid="rec"	displaytype="DEFAULT"	 	 />
      </psdi:grid>

	<psdi:grid id="grid7" colwidths="132,102,222,122,120,282" form="mainForm"  title="Vendors" left="15" border="true" vspacing="-10">
		<psdi:textinput label="Primary Vendor:"					gridrow="1" gridcol="2"	title="Vendor"						mboattribute="vendor"	 				mbosetid="rec"	displaytype="DEFAULT"		 	lookup="companies" menutype="normal" applink="company" applinkkey="company" />
		<psdi:textinput 									gridrow="1" gridcol="3"	title="Vendor Description"			mboattribute="vendor.name"	  			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true" readonly="true"/>
		<psdi:textinput label="Catalog #:"						gridrow="1" gridcol="6"	title="Catalog Code"				mboattribute="catalogcode"  			mbosetid="rec"	displaytype="DEFAULT"	   />
		<psdi:textinput label="Manufacturer:"					gridrow="2" gridcol="2"	title="Manufacturer"				mboattribute="manufacturer"				mbosetid="rec"	displaytype="DEFAULT"	lookup="companies" menutype="normal" applink="company"	 />
		<psdi:textinput 									gridrow="2" gridcol="3"	title="Manufacturer Description"	mboattribute="manufacturer.name"	   mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true" readonly="true"/>
		<psdi:textinput label="Model:"						gridrow="2" gridcol="6"	title="Model Number"				mboattribute="modelnum"  				mbosetid="rec"	displaytype="DEFAULT"	   />
	</psdi:grid>

	<psdi:table id="prec_table"
		mbosetid="invvendor_ora"
            scope="sacontext"
            startrow="0"
            rowsperpage="6"
            title="Vendors"
            tabletype="editable"
            form="mainForm"
            parentmbo="rec"
            relationship="INVVENDOR">

		<psdi:tablebody norowmsg="No vendors found."	enablefilter="true">
			<psdi:columndefinition description="Vendor"  						dataattribute="vendor"/>
			<psdi:columndefinition description="Manufacturer"  					dataattribute="manufacturer"/>
			<psdi:columndefinition description="Model" 		 					dataattribute="modelnum"/>
			<psdi:columndefinition description="Catalog #" 						dataattribute="catalogcode"/>
			<psdi:columndefinition description="Promised Lead Time (Days)" 		dataattribute="promdeliverytime"/>
			<psdi:columndefinition description="Currency" 						dataattribute="vendor.currencycode"	sortable="false"/>
			<psdi:columndefinition description="Last Price" 					dataattribute="lastcost"/>
			<psdi:columndefinition description="Last Order Date"  				dataattribute="lastdate"/>
			<psdi:columndefinition description="Order Unit"  					dataattribute="orderunit"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons3" buttons="1">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails>
                  <psdi:grid id="grid9" colwidths="190,120,200,470" form="mainForm" border="true">
                        <psdi:textinput label="Vendor:"					gridrow="1" gridcol="2" mbosetid="invvendor_ora"		mboattribute="vendor"																	displaytype="DEFAULT"		lookup="companies" menutype="normal" applink="company"				defaultfocus="true" applinkkey="company"/>
                        <psdi:textinput title="Description"				gridrow="1" gridcol="3"	mbosetid="invvendor_ora"		mboattribute="vendor.name"	  									displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"	longdescreadonly="true" />
                        <psdi:textinput label="Manufacturer:"			gridrow="2" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="manufacturer"											displaytype="DEFAULT" 	lookup="companies" menutype="normal" applink="company"/>
                        <psdi:textinput title="Description"				gridrow="2" gridcol="3"	mbosetid="invvendor_ora"		mboattribute="manufacturer.name"	   	displaytype="DESCRIPTION"	lookup="longdesc" readonly="true" longdescreadonly="true" />
                        <psdi:textinput label="Model:"					gridrow="3" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="modelnum"															displaytype="DEFAULT" />
                        <psdi:textinput label="Catalog #:" 				gridrow="3" gridcol="4" mbosetid="invvendor_ora"  		mboattribute="catalogcode"   									displaytype="DEFAULT" />
                        <psdi:textinput label="Promised Lead Time:"		gridrow="4" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="promdeliverytime"   				displaytype="DEFAULT" />
                        <psdi:textinput label="Currency:"				gridrow="4" gridcol="4" mbosetid="invvendor_ora"  		mboattribute="vendor.currencycode"   	displaytype="DEFAULT" readonly="true"/>
                        <psdi:textinput label="Last Price:" 			gridrow="5" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="lastcost"   												displaytype="DEFAULT" />
                        <psdi:textinput label="Last Order Date:"  		gridrow="5" gridcol="4" mbosetid="invvendor_ora"  		mboattribute="lastdate"   												displaytype="DATE" 				lookup="datelookup"/>
                        <psdi:textinput label="Tax Code:" 		 		gridrow="6" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="tax1code"   												displaytype="DEFAULT" 			lookup="taxcode"  />
                        <psdi:checkbox	label="Vendor Disqualified?" 	gridrow="6" gridcol="4" mbosetid="invvendor_ora"  		mboattribute="vendor.disabled"   	 			/>
                        <psdi:checkbox  label="Default Vendor?" 		gridrow="7" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="isdefault"   														/>
                        <psdi:textinput label="Catalog Web Page:" 		gridrow="7" gridcol="4" mbosetid="invvendor_ora"  		mboattribute="catalogwebpage"   						displaytype="WEBPAGEDISP" 			/>
                        <psdi:textinput label="Order Unit:" 			gridrow="8" gridcol="2" mbosetid="invvendor_ora"  		mboattribute="orderunit"   					lookup="orderunit"									/>

                        <psdi:grid id="TblButtons4"  buttons="3" form="mainForm" top="180">
                              <psdi:tablebutton text="New Row" 		buttontype="new"		default="true"/>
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
<!--end jsp\app\inventor\reorder.jsp  -->

