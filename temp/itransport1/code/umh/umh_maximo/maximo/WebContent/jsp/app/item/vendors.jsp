<!-- begin jsp\app\item\vendors.jsp.   -->
<%--
*********************************************************************************************************
Name: vendors.jsp



Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Item Master - Vendors</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="vendors.jsp?delayedValidation=mainForm">

	<psdi:grid id="grid2"  colwidths="150,150,680"  form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Item:" 		gridrow="1" gridcol="2" mboattribute="ITEMNUM"	displaytype="DATETIME"		mbosetid="rec"   menutype="item"/>
		<psdi:textinput					gridrow="1" gridcol="3"  	mboattribute="DESCRIPTION"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc"/>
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
          <psdi:columndefinition description="Promised Lead Time (Days)" 		dataattribute="promdeliverytime"	width="22%"/>
          <psdi:columndefinition description="Currency" 						dataattribute="vendor.currencycode"	sortable="false" showfilterfield="true"/>
          <psdi:columndefinition description="Last Price" 					dataattribute="lastcost"/>
          <psdi:columndefinition description="Last Order Date"  				dataattribute="lastdate"	width="16%"/>
          <psdi:columndefinition description="Order Unit"  					dataattribute="orderunit"/>
      </psdi:tablebody>

      <psdi:grid id="Tblbuttons3" buttons="1">
          <psdi:tablebutton text="New Row" buttontype="new"/>
      </psdi:grid>

      <psdi:tabledetails>
                      <psdi:grid id="grid9" colwidths="190,120,200,470" form="mainForm" border="true">
                            <psdi:textinput label="Vendor:"					gridrow="1" gridcol="2" title="Table Window Vendor"					mbosetid="invvendor_ora"		mboattribute="vendor"																	displaytype="DEFAULT"		lookup="companies" menutype="normal" applink="company"				defaultfocus="true" applinkkey="company"/>
                            <psdi:textinput 								gridrow="1" gridcol="3"	title="Table Window Vendor Description"		mbosetid="invvendor_ora"		mboattribute="vendor.name"	  									displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"	longdescreadonly="true" />
                            <psdi:textinput label="Manufacturer:"			gridrow="2" gridcol="2" title="Table Window Manufacturer"			mbosetid="invvendor_ora"  		mboattribute="manufacturer"											displaytype="DEFAULT" 	lookup="companies" menutype="normal" applink="company"/>
                            <psdi:textinput 								gridrow="2" gridcol="3"	title="Table Window Manufacturer Description"	mbosetid="invvendor_ora"		mboattribute="manufacturer.name"	   	displaytype="DESCRIPTION"	lookup="longdesc" readonly="true" longdescreadonly="true" />
                            <psdi:textinput label="Model:"					gridrow="3" gridcol="2" title="Table Window Model Number"			mbosetid="invvendor_ora"  		mboattribute="modelnum"															displaytype="DEFAULT" />
                            <psdi:textinput label="Catalog #:" 				gridrow="3" gridcol="4" title="Table Window Catalog Code"			mbosetid="invvendor_ora"  		mboattribute="catalogcode"   									displaytype="DEFAULT" />
                            <psdi:textinput label="Promised Lead Time:"		gridrow="4" gridcol="2" title="Table Window Promised Lead Time"		mbosetid="invvendor_ora"  		mboattribute="promdeliverytime"   				displaytype="DEFAULT" />
                            <psdi:textinput label="Currency:"				gridrow="4" gridcol="4" title="Table Window Currency Code"			mbosetid="invvendor_ora"  		mboattribute="vendor.currencycode"   	displaytype="DEFAULT" readonly="true"/>
                            <psdi:textinput label="Last Price:" 			gridrow="5" gridcol="2" title="Table Window Last Price"				mbosetid="invvendor_ora"  		mboattribute="lastcost"   												displaytype="DEFAULT" />
                            <psdi:textinput label="Last Order Date:"  		gridrow="5" gridcol="4" title="Table Window Last Order Date"		mbosetid="invvendor_ora"  		mboattribute="lastdate"   												displaytype="DATE" 				lookup="datelookup"/>
                            <psdi:textinput label="Tax Code:" 		 		gridrow="6" gridcol="2" title="Table Window Tax Code"				mbosetid="invvendor_ora"  		mboattribute="tax1code"   												displaytype="DEFAULT" 			lookup="taxcode"/>
                            <psdi:checkbox label="Vendor Disqualified?"	gridrow="6" gridcol="4" title="Table Window Vendor Disqualified"	mbosetid="invvendor_ora"  		mboattribute="vendor.disabled"											/>
                            <psdi:checkbox  label="Default Vendor?" 		gridrow="7" gridcol="2" title="Table Window Default Vendor"	  		mbosetid="invvendor_ora"  		mboattribute="isdefault"   														/>
                            <psdi:textinput label="Catalog Web Page:" 		gridrow="7" gridcol="4" title="Table Window Catalog Web Page"		mbosetid="invvendor_ora"  		mboattribute="catalogwebpage"   						displaytype="WEBPAGEDISP" 			/>
                            <psdi:textinput label="Order Unit:" 			gridrow="8" gridcol="2" title="Table Window Order Unit"	 	 		mbosetid="invvendor_ora"  		mboattribute="orderunit"   					lookup="orderunit"									/>

                            <psdi:grid id="TblButtons4"  buttons="3" form="mainForm" top="180">
                                  <psdi:tablebutton text="New Row" 	buttontype="new"		default="true"/>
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
<!-- end jsp\app\item\vendors.jsp.   -->

