<!-- begin jsp\app\rfq\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a RFQ.  It is the main page of the RFQ search.
Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp">
<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true" form="mainForm">
	<psdi:grid id="grid2" vspacing="-3" border="true"  form="mainForm">
		<psdi:grid id="grid3"  left="0" colwidths="110,110,200,200,110,100,129" form="mainForm" height="220" >
			<psdi:textinput label="RFQ:"			gridrow="1" gridcol="2"	mbosetid="set" mboattribute="rfqnum" query="true" />
			<psdi:textinput title="RFQ Description:" gridrow="1" gridcol="3"	mbosetid="set" mboattribute="description" displaytype="DESCRIPTION" query="true" />
			<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="set" mboattribute="status"  query="true"  lookup="valuelist"  />
   			<psdi:textinput label="Type:"			gridrow="1" gridcol="7"	mbosetid="set" mboattribute="rfqtype"   	query="true" />
			<psdi:textinput label="Company:"		gridrow="2" gridcol="2"	mbosetid="set" 	mboattribute="rfqvendor.vendor"  	query="true" lookup="companies" menutype="normal" applink="company" />
			<psdi:textinput label="Contact:"		gridrow="2" gridcol="5" mbosetid="set"	mboattribute="rfqvendor.contact"	query="true" displaytype="PHONE"	 />
			<psdi:textinput label="Modified By:"	gridrow="2" gridcol="7"	mbosetid="set" mboattribute="changeby"    	query="true"   />
			<psdi:textinput label="Requested By:"	gridrow="3" gridcol="2"	mbosetid="set" mboattribute="requestedby"   query="true"  />
			<psdi:textinput label="Customer #:"		gridrow="3" gridcol="5" mbosetid="set"	mboattribute="rfqvendor.customernum"	query="true" displaytype="PHONE"	 />
			<psdi:textinput label="History?"			gridrow="3" gridcol="7"	mbosetid="set" mboattribute="historyflag"   displaytype="YORN" query="true"/>
			<psdi:textinput label="Entered By:"			gridrow="4" gridcol="2"	mbosetid="set" mboattribute="enterby"     	query="true"    />
   			<psdi:textinput label="Buyer:"				gridrow="4" gridcol="5"	mbosetid="set" mboattribute="purchaseagent"  lookup="labor" query="true"    />
   			<psdi:textinput label="Priority:"			gridrow="4" gridcol="7"	mbosetid="set" mboattribute="priority"   	query="true"  	displaytype="PRIORITYOP" />
		</psdi:grid>

		<!--Dates Section-->
		<psdi:grid id="grid9" top="110"  colwidths="110,130,10,100,160"   height="130" border="true"  form="mainForm">
			<psdi:label text="From"			 			gridrow="1" gridcol="2"  align="center" style="bold"/>
			<psdi:label text="To"			 			gridrow="1" gridcol="4"  align="center" style="bold"/>

			<psdi:textinput label="Required:"			gridrow="2" gridcol="2" mbosetid="set"	mboattribute="requireddate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput title="Required:"	gridrow="2" gridcol="4" mbosetid="set"	mboattribute="requireddate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Printed:"			gridrow="3" gridcol="2" mbosetid="set"	mboattribute="printdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput title="Printed:"	gridrow="3" gridcol="4" mbosetid="set"	mboattribute="printdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Modified:"			gridrow="4" gridcol="2" mbosetid="set"	mboattribute="changedate"	prepend=">="		displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput title="Modified:"	gridrow="4" gridcol="4" mbosetid="set"	mboattribute="changedate"	prepend="<="		displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Reply:"				gridrow="5" gridcol="2" mbosetid="set"	mboattribute="replydate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput title="Reply:"	gridrow="5" gridcol="4" mbosetid="set"	mboattribute="replydate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
		</psdi:grid>

		<psdi:grid id="grid7" left="423" top="110" title="Line Items" colwidths="110,110,190,128"  height="130" border="true" vspacing="10"  form="mainForm">
			<psdi:textinput label="Item:"			gridrow="1" gridcol="2"	mbosetid="set" 	mboattribute="rfqline.itemnum"  	query="true" lookup="item" menutype="item" applink="item" secondapplink="inventor"/>
   			<psdi:textinput title="Item Description:"	gridrow="1" gridcol="3"		mbosetid="set" 	mboattribute="rfqline.DESCRIPTION"  query="true"  displaytype="DESCRIPTION"  />
			<psdi:textinput label="Category:"		gridrow="2" gridcol="2" mbosetid="set"	mboattribute="rfqline.category"	query="true"  />
			<psdi:textinput label="Model:"			gridrow="2" gridcol="4" mbosetid="set"	mboattribute="rfqline.modelnum"	query="true"	 />
			<psdi:textinput label="Manufacturer:"	gridrow="3" gridcol="2" mbosetid="set"	mboattribute="rfqline.manufacturer"	query="true" lookup="companies" menutype="normal" applink="company"	/>
	 	</psdi:grid>


		<psdi:grid id="grid10" buttons="2" form="mainForm">
			<psdi:button text="Find" name="commonqueryfind" default="true" />
			<psdi:button text="Clear" name="commonqueryclear"/>
		</psdi:grid>

	</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>
</psdi:grid>
</form>
<!-- end jsp\app\rfq\qbe.jsp. -->