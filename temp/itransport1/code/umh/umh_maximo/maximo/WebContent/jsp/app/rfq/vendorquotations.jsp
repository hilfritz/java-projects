<!-- begin jsp\app\rfq\vendorquotations.jsp. -->

<%--
*********************************************************************************************************
Name: vendorquotations.jsp

This is the include for the quotations dialog.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:grid id="grid1" left="17" vspacing="0" border="true" height="420" form="mainForm">

<br>
<!-- Vendor Table -->
<psdi:table id="rfqvendorquo_table"
	mbosetid="RFQVendor"
	tabletype="editable"
	rowsperpage="6"
	form="mainForm">

	<psdi:tablebody norowmsg="No vendors found." enablefilter="true">
			<psdi:columndefinition description="Vendor" dataattribute="vendor" sortable="true"  />
			<psdi:columndefinition description="Name" dataattribute="companies.name" sortable="false" />
			<psdi:columndefinition description="Contact" dataattribute="contact" sortable="true" />
			<psdi:columndefinition description="Phone" dataattribute="phone" sortable="true" />
			<psdi:columndefinition description="Fax" dataattribute="faxphone" sortable="true" />
			<psdi:columndefinition description="E-mail" dataattribute="email" sortable="true" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid2" border="true" form="mainForm">

			<psdi:grid id="grid3"  colwidths="75,110,85,126,73"   form="mainForm" height="125">
				<psdi:textinput label="Vendor:"			gridrow="1" gridcol="2" mbosetid="RFQVendor"		mboattribute="vendor"  lookup="companies" menutype="normal" applink="company" applinkkey="company"	defaultfocus="true" />
				<psdi:textinput title="Vendor Name:"	gridrow="1" gridcol="3" mbosetid="RFQVendor"  		mboattribute="companies.name"	 displaytype="DESCRIPTION" readonly="true" sizeintable="30"/>
				<psdi:textinput label="Contact:"		gridrow="2" gridcol="2" mbosetid="RFQVendor"		mboattribute="contact"	lookup="compcontact"	/>
				<psdi:textinput label="Customer #:"		gridrow="2" gridcol="4" mbosetid="RFQVendor"		mboattribute="customernum"	 />
				<psdi:textinput label="Phone:"			gridrow="3" gridcol="2" mbosetid="RFQVendor"		mboattribute="phone" displaytype="PHONE" />
				<psdi:textinput label="Fax:"			gridrow="3" gridcol="4" mbosetid="RFQVendor"		mboattribute="faxphone" displaytype="PHONE" />
				<psdi:textinput label="E-mail:"			gridrow="4" gridcol="2" mbosetid="RFQVendor"		mboattribute="email"  displaytype="DESCRIPTION" sizeintable="40"/>
				<psdi:textinput label="Currency:"		gridrow="5" gridcol="2" mbosetid="RFQVendor"		mboattribute="currencycode" lookup="currency"	 />
				<psdi:checkbox  label="Pay Tax to Vendor?" gridrow="5" gridcol="5" mbosetid="RFQVendor"		mboattribute="inclusive1"	/>
			</psdi:grid>

			<psdi:grid id="grid4" left="468" colwidths="110,100,145,135"  top="10"  border="false" form="mainForm"  height="125">
				<psdi:textinput label="Ship Via:"			gridrow="1" gridcol="2" mbosetid="RFQVendor"		mboattribute="shipvia"  lookup="valuelist"/>
				<psdi:textinput label="FOB:"				gridrow="1" gridcol="4" mbosetid="RFQVendor"  		mboattribute="fob"	   />
				<psdi:textinput label="Payment Terms:"		gridrow="2" gridcol="2" mbosetid="RFQVendor"		mboattribute="paymentterms"	 />
				<psdi:textinput label="Freight Terms:"		gridrow="3" gridcol="2" mbosetid="RFQVendor"		mboattribute="freightterms"   displaytype="DESCRIPTION" lookup="longdesc" />
				<psdi:textinput label="Vendor Quote #:"		gridrow="5" gridcol="2" mbosetid="RFQVendor"		mboattribute="vendorquotenum"	/>
				<psdi:textinput label="Date of Vendor's Reply:" gridrow="5" gridcol="4" mbosetid="RFQVendor"		mboattribute="replieddate" displaytype="DATETIME" lookup="datelookup"	/>
			</psdi:grid>

			<psdi:grid id="TblButtons4" buttons="4" form="mainForm">
				<psdi:button text="Create PO" buttonlink="quotations.jsp?actions=rfqtopo"	name="rfqtopo"/>
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
	</psdi:grid>
	</psdi:tabledetails>
</psdi:table>

<!-- Quutations Table -->
<psdi:table id="rfqquotation_table"
	mbosetid="QuotationLine"
	titleattributes="vendor"
	title="Quotations for Vendor {0}"
      parentemptytitle="Quotations for Vendor"
	tabletype="editable"
	rowsperpage="6"
      form="mainForm"
	vspacing="10">

	<psdi:tablebody norowmsg="No quotation lines found" enablefilter="true">
			<psdi:columndefinition description="Line" dataattribute="rfqlinenum" sortable="true"  />
			<psdi:columndefinition description="Item" dataattribute="itemnum" sortable="false" />
			<psdi:columndefinition description="Description" dataattribute="description" sortable="true" />
			<psdi:columndefinition description="Manufacturer" dataattribute="manufacturer" sortable="true" />
			<psdi:columndefinition description="Model" dataattribute="modelnum" sortable="true" />
			<psdi:columndefinition description="Quantity" dataattribute="orderqty" sortable="true" />
			<psdi:columndefinition description="Order Unit" dataattribute="orderunit" sortable="true" />
			<psdi:columndefinition description="Unit Cost" dataattribute="unitcost" sortable="true" />
			<psdi:columndefinition description="Awarded?" dataattribute="isawarded" sortable="true" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1a" buttons="2" buttonwidth="80,120" form="mainForm">
		<psdi:button text="Award All" name="awardall" />
		<psdi:button text="Select RFQ Lines" buttonlink="quotations.jsp?actions=selrfqline"	name="selrfqline"/>
	</psdi:grid>

	<psdi:tabledetails >

		<psdi:grid id="grid6" border="true" form="mainForm">

			<psdi:grid id="grid7"  left="0" colwidths="130,158,100,130,140,120,120,60"  height="245" form="mainForm">
				<psdi:textinput label="Line:"				gridrow="1" gridcol="2" mbosetid="QuotationLine"		mboattribute="rfqlinenum"	 sizeintable="3"/>
				<psdi:checkbox 	label="Service?"			gridrow="1" gridcol="4" mbosetid="QuotationLine"		mboattribute="service"	 />
				<psdi:textinput label="Standard Service:"	gridrow="1" gridcol="6" mbosetid="QuotationLine"		mboattribute="schargecode"	 />
				<psdi:checkbox  label="Awarded?"			gridrow="1" gridcol="8" mbosetid="QuotationLine" 		mboattribute="isawarded" 	/>
			</psdi:grid>

			<psdi:grid id="grid8"  top="40" left="1" colwidths="129,120,708"  height="30" form="mainForm" >
				<psdi:textinput label="Item:"				gridrow="1" gridcol="2" mbosetid="QuotationLine"  		mboattribute="itemnum"	lookup="item" menutype="item" applink="item" secondapplink="inventor"/>
				<psdi:textinput title="Description:"		gridrow="1" gridcol="3" mbosetid="QuotationLine"		mboattribute="description" 		displaytype="DESCRIPTION" sizeintable="35" 	lookup="longdesc" longdescreadonly="true"/>
			</psdi:grid>

			<psdi:grid id="grid9"  top="69"   colwidths="130,170"  height="196" border="true" form="mainForm" >
				<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2" mbosetid="QuotationLine"		mboattribute="orderqty"	 />
				<psdi:textinput label="Order Unit:"			gridrow="2" gridcol="2" mbosetid="QuotationLine"		mboattribute="orderunit"		lookup="orderunit" />
				<psdi:textinput label="Conversion:" 		gridrow="3" gridcol="2" mbosetid="QuotationLine"		mboattribute="conversion"/>
				<psdi:textinput label="EOQ:" 				gridrow="4" gridcol="2" mbosetid="QuotationLine"		mboattribute="eoq"		 />
				<psdi:textinput label="Unit Cost:" 			gridrow="5" gridcol="2" mbosetid="QuotationLine"		mboattribute="unitcost"		 />
				<psdi:textinput label="Line Cost:"			gridrow="6" gridcol="2" mbosetid="QuotationLine"		mboattribute="linecost"	 />
				<psdi:textinput label="Tax Code:"			gridrow="7" gridcol="2" mbosetid="QuotationLine"  		mboattribute="tax1code"			lookup="taxcode"  />
				<psdi:textinput label="Tax Amount:"			gridrow="8" gridcol="2" mbosetid="QuotationLine"		mboattribute="tax1"	 />
	 		</psdi:grid>

			<psdi:grid id="grid10" left="269" top="69"   colwidths="120,130,140,301"  height="196" border="true" form="mainForm" >
				<psdi:textinput label="Manufacturer:"		gridrow="1" gridcol="2" mbosetid="QuotationLine"		mboattribute="manufacturer"			sizeintable="15" 	/>
				<psdi:textinput label="Model:"				gridrow="1" gridcol="4" mbosetid="QuotationLine"		mboattribute="modelnum"	sizeintable="7" />
				<psdi:textinput label="Category:"			gridrow="2" gridcol="2" mbosetid="QuotationLine"		mboattribute="rfqline.category"	 />
				<psdi:textinput label="Catalog #:"			gridrow="2" gridcol="4" mbosetid="QuotationLine"		mboattribute="catalogcode"	 />
				<psdi:textinput label="Remarks:"				gridrow="3" gridcol="2" mbosetid="QuotationLine"		mboattribute="memo" 			displaytype="DESCRIPTION"  lookup="longdesc"  />
				<psdi:textinput label="Quote Start Date:"	gridrow="5" gridcol="2" mbosetid="QuotationLine"		mboattribute="quotestartdate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
				<psdi:textinput label="Quote End Date:"		gridrow="5" gridcol="4" mbosetid="QuotationLine"		mboattribute="quoteenddate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
				<psdi:textinput label="Delivery Date:"		gridrow="6" gridcol="2" mbosetid="QuotationLine"		mboattribute="deliverydate"	displaytype="DATETIME"  lookup="datelookup"		/>
				<psdi:textinput label="Delivery Time:"		gridrow="6" gridcol="4" mbosetid="QuotationLine"  		mboattribute="deliverytime"	  />
				<psdi:textinput label="Entered By:"			gridrow="7" gridcol="2" mbosetid="QuotationLine"		mboattribute="enterby"	/>
				<psdi:textinput label="Entered Date:"		gridrow="7" gridcol="4" mbosetid="QuotationLine"		mboattribute="enterdate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
	 		</psdi:grid>

				<psdi:grid id="TblButtons4a" buttons="3"  form="mainForm">
						<psdi:button text="Award All" name="awardall" />
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>
</psdi:table>
<br>

</psdi:grid>

<!-- end jsp\app\rfq\vendorquotations.jsp. -->
