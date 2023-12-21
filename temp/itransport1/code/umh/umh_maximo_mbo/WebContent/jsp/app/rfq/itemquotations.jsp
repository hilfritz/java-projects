<!-- begin jsp\app\rfq\itemquotations.jsp. -->

<%--
*********************************************************************************************************
Name: itemquotations.jsp

This is the include for the item quotation lines.

Copyright 2000-2003 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>
<psdi:grid id="grid1" left="17" vspacing="0" height="420" border="true">
<br>
<!-- RFQ Lines Table -->
<psdi:table id="rfqlinesitems_table"
	mbosetid="RFQLines"
	rowsperpage="6"
	form="mainForm">

	<psdi:tablebody norowmsg="No rfq lines found." enablefilter="true">
			<psdi:columndefinition description="Line" dataattribute="rfqlinenum" sortable="true"  width="40"/>
			<psdi:columndefinition description="Item" dataattribute="itemnum" sortable="true"  width="100"/>
			<psdi:columndefinition description="Description" dataattribute="description" sortable="true" width="660" />
	</psdi:tablebody>

</psdi:table>

<!-- Item Table -->
<psdi:table id="rfqquotationitem_table"
	mbosetid="QuotationLineItems"
	titleattributes="itemnum"
	title="Quotations for Item {0}"
      parentemptytitle="Quotations for Item"
	tabletype="editable"
	rowsperpage="6"
	form="mainForm"
	vspacing="10">

	<psdi:tablebody norowmsg="No item lines found" enablefilter="true">
			<psdi:columntextinput  description="Vendor" mboattribute="vendor" sortable="true"  readonly="true"/>
			<psdi:columndefinition description="Order Unit" dataattribute="orderunit" sortable="true" />
			<psdi:columndefinition description="Quantity" dataattribute="orderqty" sortable="true" />
			<psdi:columndefinition description="Unit Cost" dataattribute="unitcost" sortable="true" />
			<psdi:columndefinition description="Manufacturer" dataattribute="manufacturer" sortable="true" />
			<psdi:columndefinition description="Model" dataattribute="modelnum" sortable="true" />
			<psdi:columndefinition description="Delivery Time" dataattribute="deliverytime" sortable="true" />
			<psdi:columndefinition description="Awarded?" dataattribute="isawarded" sortable="true" />
	</psdi:tablebody>


	<psdi:tabledetails >
		<psdi:grid id="grid6item" border="true" height="265">

			<psdi:grid id="grid7item"  left="0" colwidths="130,158,100,130,140,120,120,60"  height="70" form="mainForm">
				<psdi:textinput label="Line:"				gridrow="1" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="rfqlinenum"	 />
				<psdi:checkbox 	label="Service?"			gridrow="1" gridcol="4" mbosetid="QuotationLineItems"		mboattribute="service"	 />
				<psdi:textinput label="Standard Service:"	gridrow="1" gridcol="6" mbosetid="QuotationLineItems"		mboattribute="schargecode"	 />
				<psdi:checkbox  label="Awarded?"			gridrow="1" gridcol="8" mbosetid="QuotationLineItems" 		mboattribute="isawarded" 	  />
			</psdi:grid>

			<psdi:grid id="grid8item"  top="40" left="1" colwidths="129,120,708"  height="30" form="mainForm" >
				<psdi:textinput label="Item:"				gridrow="1" gridcol="2" mbosetid="QuotationLineItems"  		mboattribute="itemnum"	lookup="item" menutype="item" applink="item" secondapplink="inventor"/>
				<psdi:textinput title="Description:"		gridrow="1" gridcol="3" mbosetid="QuotationLineItems"		mboattribute="description" 		displaytype="DESCRIPTION"  lookup="longdesc" longdescreadonly="true"	/>
			</psdi:grid>


			<psdi:grid id="grid9item"  top="69"   colwidths="130,170"  height="196" border="true" form="mainForm" >
				<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="orderqty"	 />
				<psdi:textinput label="Order Unit:"			gridrow="2" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="orderunit"		lookup="orderunit" />
				<psdi:textinput label="Conversion:" 		gridrow="3" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="conversion"/>
				<psdi:textinput label="EOQ:" 				gridrow="4" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="eoq"		 />
				<psdi:textinput label="Unit Cost:" 			gridrow="5" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="unitcost"		 />
				<psdi:textinput label="Line Cost:"			gridrow="6" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="linecost"	 />
				<psdi:textinput label="Tax Code:"			gridrow="7" gridcol="2" mbosetid="QuotationLineItems"  		mboattribute="tax1code"			lookup="taxcode"  />
				<psdi:textinput label="Tax Amount:"			gridrow="8" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="tax1"	 />
	 		</psdi:grid>

			<psdi:grid id="grid10item" left="269" top="69"   colwidths="120,130,140,301"  height="196" border="true" form="mainForm" >
				<psdi:textinput label="Manufacturer:"		gridrow="1" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="manufacturer"			 	/>
				<psdi:textinput label="Model:"				gridrow="1" gridcol="4" mbosetid="QuotationLineItems"		mboattribute="modelnum"	 />
				<psdi:textinput label="Category:"			gridrow="2" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="rfqline.category"	 />
				<psdi:textinput label="Catalog #:"			gridrow="2" gridcol="4" mbosetid="QuotationLineItems"		mboattribute="catalogcode"	 />
				<psdi:textinput label="Remarks:"				gridrow="3" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="memo" 			displaytype="DESCRIPTION"  lookup="longdesc"  />
				<psdi:textinput label="Quote Start Date:"	gridrow="5" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="quotestartdate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
				<psdi:textinput label="Quote End Date:"		gridrow="5" gridcol="4" mbosetid="QuotationLineItems"		mboattribute="quoteenddate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
				<psdi:textinput label="Delivery Date:"		gridrow="6" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="deliverydate"	displaytype="DATETIME"  lookup="datelookup"		/>
				<psdi:textinput label="Delivery Time:"		gridrow="6" gridcol="4" mbosetid="QuotationLineItems"  		mboattribute="deliverytime"	  />
				<psdi:textinput label="Entered By:"			gridrow="7" gridcol="2" mbosetid="QuotationLineItems"		mboattribute="enterby"	/>
				<psdi:textinput label="Entered Date:"		gridrow="7" gridcol="4" mbosetid="QuotationLineItems"		mboattribute="enterdate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
	 		</psdi:grid>

                  <psdi:grid id="TblButtons4bitem" buttons="2" top="180">
                        <psdi:tablebutton text="Done" buttontype="close"/>
                        <psdi:tablebutton text="Delete"		buttontype="delete"/>
                  </psdi:grid>
            </psdi:grid>
	</psdi:tabledetails>
</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\rfq\itemquotations.jsp. -->
