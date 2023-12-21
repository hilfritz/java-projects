<!-- begin jsp\app\rfq\updmultquo.jsp   -->
<%--
*********************************************************************************************************
Name: updmultquo.jsp

Select Modify Multiple Quotation Lines Form.
This page is used to provide a list of status changes for rfq.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="QuotationLine" mboname="QUOTATIONLINE" parentmbo="RFQVendor" relationship="QUOTATIONLINEVENDOR" classname="psdi.jsp.beans.MboSetBean" />
<!--  RFQ Vendor bean -->
<psdi:usembosetbean scope="sacontext" id="RFQVendor" mboname="RFQVENDOR" parentmbo="rec" relationship="RFQVENDOR" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.rfq.ModMultQuotationHandler" />

<html>
<head>
<title>MAXIMO - Request for Quotation - Select/Modify Multiple Quotation Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Select/Modify Multiple Quotation Lines" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="updmultquo.jsp">

<br>
<br>
<!-- Quotation Lines Table -->
<psdi:grid id="grid1" colwidths="200,200,572" form="mainForm" border="true" left="17" gridpadding="1">
		<!-- Row One -->
				<psdi:textinput label="Quotations for Vendor:"			gridrow="1" gridcol="2"	mbosetid="RFQVendor" mboattribute="vendor"/>
</psdi:grid>
<br>

<!-- Vendor Table -->
<psdi:table id="rfqquotation_table"
	mbosetid="QuotationLine"
	tabletype="editable"
	rowsperpage="6"	>

	<psdi:tablebody norowmsg="No Data Found">
			<psdi:columndefinition description="Line:" dataattribute="rfqlinenum" sortable="true"  />
			<psdi:columndefinition description="Item:" dataattribute="itemnum" sortable="false" />
			<psdi:columndefinition description="Description:" dataattribute="description" sortable="true" />
			<psdi:columndefinition description="Manufacture:" dataattribute="manufacturer" sortable="true" />
			<psdi:columndefinition description="Model:" dataattribute="modelnum" sortable="true" />
			<psdi:columndefinition description="Quantity:" dataattribute="orderqty" sortable="true" />
			<psdi:columndefinition description="Order Unit:" dataattribute="orderunit" sortable="true" />
			<psdi:columndefinition description="Unit Cost:" dataattribute="unitcost" sortable="true" />
			<psdi:columndefinition description="Awarded?" dataattribute="isawarded" sortable="true" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" colwidths="970" left="15">
		<psdi:button text="OK" name="okquo" />
	</psdi:grid>



	<psdi:tabledetails >
				<psdi:grid id="grid3" colwidths="140,280,110,140,160,140" left="15" form="mainForm" gridpadding="10">
						<psdi:textinput label="Line:"				gridrow="2" gridcol="2" mbosetid="QuotationLine"		mboattribute="rfqlinenum"	 />
						<psdi:textinput label="Item:"				gridrow="2" gridcol="4" mbosetid="QuotationLine"  		mboattribute="itemnum"			lookup="item"  />
						<psdi:textinput label="Manufacturer:"		gridrow="2" gridcol="6" mbosetid="QuotationLine"		mboattribute="manufacturer"			 	/>
						<psdi:textinput label="Description:"		gridrow="3" gridcol="2" mbosetid="QuotationLine"		mboattribute="description" 		displaytype="DESCRIPTION" 	/>
						<psdi:textinput label="Model:"				gridrow="3" gridcol="4" mbosetid="QuotationLine"		mboattribute="modelnum"	 />
						<psdi:textinput label="Quantity:"			gridrow="3" gridcol="6" mbosetid="QuotationLine"		mboattribute="orderqty"	 />
						<psdi:textinput label="Order Unit:"			gridrow="4" gridcol="2" mbosetid="QuotationLine"		mboattribute="orderunit"		lookup="orderunit" />
						<psdi:textinput label="Unit Cost:" 			gridrow="4" gridcol="4" mbosetid="QuotationLine"		mboattribute="unitcost"		 />
						<psdi:checkbox  label="Awarded?"			gridrow="4" gridcol="6" mbosetid="QuotationLine" 		mboattribute="isawarded" 	  />
						<psdi:textinput label="Conversation Factor:" gridrow="5" gridcol="2" mbosetid="QuotationLine"		mboattribute="conversion"		lookup="orderunit" />
						<psdi:textinput label="Line Cost:"			gridrow="5" gridcol="4" mbosetid="QuotationLine"		mboattribute="linecost"	 />
						<psdi:textinput label="EOQ:"			 	gridrow="5" gridcol="6" mbosetid="QuotationLine"		mboattribute="eoq"	 />
						<psdi:textinput label="Delivery Time:"		gridrow="6" gridcol="2" mbosetid="QuotationLine"  		mboattribute="deliverytime"	  />
						<psdi:textinput label="Delivery Date:"		gridrow="6" gridcol="4" mbosetid="QuotationLine"		mboattribute="deliverydate"	displaytype="DATE"  lookup="datelookup"		/>
						<psdi:textinput label="Entered Date:"		gridrow="6" gridcol="6" mbosetid="QuotationLine"		mboattribute="enterdate" 		displaytype="DATE" 	lookup="datelookup"		/>
						<psdi:textinput label="Entered By:"			gridrow="7" gridcol="2" mbosetid="QuotationLine"		mboattribute="enterby"	  	/>
						<psdi:textinput label="Tax Code:"			gridrow="7" gridcol="4" mbosetid="QuotationLine"  		mboattribute="tax1code"			lookup="taxcode"  />
						<psdi:textinput label="Tax:"				gridrow="7" gridcol="6" mbosetid="QuotationLine"		mboattribute="tax1"	 />
						<psdi:textinput label="Remark:"				gridrow="8" gridcol="2" mbosetid="QuotationLine"		mboattribute="remark" 			displaytype="DESCRIPTION"  lookup="longdesc"  />
						<psdi:textinput label="Catalog #:"			gridrow="8" gridcol="4" mbosetid="QuotationLine"		mboattribute="catalogcode"	 />
						<psdi:checkbox 	label="Service:"			gridrow="8" gridcol="6" mbosetid="QuotationLine"		mboattribute="service"	 />
						<psdi:textinput label="Standard Service:"	gridrow="9" gridcol="2" mbosetid="QuotationLine"		mboattribute="chargecode"	 />
						<psdi:textinput label="Quote Start Date:"	gridrow="9" gridcol="4" mbosetid="QuotationLine"		mboattribute="quotestartdate" 		displaytype="DATE" 	lookup="datelookup"		/>
						<psdi:textinput label="Quote End Date:"		gridrow="9" gridcol="6" mbosetid="QuotationLine"		mboattribute="quoteenddate" 		displaytype="DATE" 	lookup="datelookup"		/>
				</psdi:grid>

				<psdi:grid id="TblButtons4" left="14" left="15" colwidths="970" buttons="3">
						<psdi:button text="OK" name="okquo" />
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

	</psdi:tabledetails>
</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\updmultquo.jsp   -->