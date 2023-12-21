<!-- begin jsp\app\buyer\linedetails.jsp-->

<%--
*************************************************************************************
Name	:	linedetails.jsp

This page allows the user to view detailed information about a particular line item in the
requisition.  This page is for display purposes only.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>


<psdi:usembosetbean scope="sacontext" id="reqLineOrderInfo" parentmbo="reqLine" relationship="PO" 	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="doclinks" parentmbo="reqLine" relationship="DOCLINKS" classname="psdi.jsp.app.buyer.DocLinksBean"/>

<psdi:handlerequest classname="psdi.jsp.app.buyer.ReqLineDetailsHandler"/>


<html>

<head>
	<title>MAXIMO - Desktop Requisitions -  Line Item Details</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Requisition Line Details" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>

	<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>This screen displays the details associated with the line item.</li>
			<li>The Line Item Details table displays the item's description, cost and vendor information.</li>
			<li>The Line Item Order Information displays any order information, including PR, RFQ and PO numbers and their status.</li>
			</td>
		</tr>
	</table>	
</psdi:helpgrid>

<form name="mainForm" method="post" action="linedetails.jsp">
<psdi:grid id="grid2" border="true" colwidths="980" left="15" vspacing="-5">
	
	<div class="tabletitle" vspacing="15">Item Information</div>
	<psdi:grid id="inner_grid2" border="true"  vspacing="-10" >
		
		<psdi:grid id="grid6" colwidths="100,100,110,350" left="8" form="mainForm" >
			<psdi:label	text="Item:"			gridrow="1" 	gridcol="1" />
			<psdi:value	 				gridrow="1" 	gridcol="2"		mboattribute="itemnum"			mbosetid="reqLine" />
			<psdi:label	text="Description:"		gridrow="1" 	gridcol="3" />
			<psdi:value	 				gridrow="1" 	gridcol="4"		mboattribute="description"		mbosetid="reqLine" />

		</psdi:grid>

		<psdi:grid id="grid7" colwidths="100,100,110,180,140,100,110,100" left="8" form="mainForm"  >

			<psdi:label	text="Quantity:"		gridrow="1" 	gridcol="1" />
			<psdi:value	 				gridrow="1" 	gridcol="2"		mboattribute="qty"				mbosetid="reqLine" />
			<psdi:label	text="Order Unit:"		gridrow="2" 	gridcol="1" />
			<psdi:value	 				gridrow="2" 	gridcol="2"		mboattribute="orderunit"		mbosetid="reqLine" />
			<psdi:label	text="Unit Cost:"		gridrow="3" 	gridcol="1" />
			<psdi:value	 				gridrow="3" 	gridcol="2"		mboattribute="unitcost"			mbosetid="reqLine" />
			<psdi:label	text="Line Cost:"		gridrow="4" 	gridcol="1" />
			<psdi:value	 				gridrow="4" 	gridcol="2"		mboattribute="linecost"			mbosetid="reqLine" />
			<psdi:label	text="Currency:"		gridrow="5" 	gridcol="1" />
			<psdi:value	 				gridrow="5" 	gridcol="2"		mboattribute="currencycode"		mbosetid="reqLine" />
			
			<psdi:label	text="GL Account:"		gridrow="1" 	gridcol="3" />
			<psdi:value	 				gridrow="1" 	gridcol="4"		mboattribute="gldebitacct"		mbosetid="reqLine" />
			<psdi:label	text="Storeroom:"		gridrow="2" 	gridcol="3" />
			<psdi:value	 				gridrow="2" 	gridcol="4"		mboattribute="storeloc"			mbosetid="reqLine" />
			<psdi:label	text="Date Needed:"		gridrow="3" 	gridcol="3" />
			<psdi:value	 				gridrow="3" 	gridcol="4"		mboattribute="requireddate"		mbosetid="reqLine" />	
			<psdi:label	text="Agreement PO:"		gridrow="4" 	gridcol="3" />
			<psdi:value	 				gridrow="4" 	gridcol="4"		mboattribute="agreementponum"	mbosetid="reqLine" />
			<psdi:label	text="Service?"			gridrow="5" 	gridcol="3" />
			<psdi:value	 				gridrow="5" 	gridcol="4"		mboattribute="service"			mbosetid="reqLine" />
			
			<psdi:label	text="Inspection Required?"	gridrow="1" 	gridcol="5" />
			<psdi:value	 				gridrow="1" 	gridcol="6"		mboattribute="inspectionrequired"	mbosetid="reqLine" />
			<psdi:label	text="Vendor:"			gridrow="2" 	gridcol="5" />
			<psdi:value	 				gridrow="2" 	gridcol="6"		mboattribute="vendor"			mbosetid="reqLine" />
			<psdi:label	text="Vendor #:"		gridrow="3" 	gridcol="5" />
			<psdi:value	 				gridrow="3" 	gridcol="6"		mboattribute="catalogcode"		mbosetid="reqLine" />	
			<psdi:label	text="Manufacturer:"		gridrow="4" 	gridcol="5" />
			<psdi:value	 				gridrow="4" 	gridcol="6"		mboattribute="manufacturer"		mbosetid="reqLine" />
			<psdi:label	text="Manufacturer's #:"	gridrow="5" 	gridcol="5" />
			<psdi:value	 				gridrow="5" 	gridcol="6"		mboattribute="modelnum"			mbosetid="reqLine" />
			
			<psdi:label	text="Catalog Item?"		gridrow="1" 	gridcol="7" />
			<psdi:value	 				gridrow="1" 	gridcol="8"		mboattribute="mktplcitem"		mbosetid="reqLine" />
			<psdi:label	text="Commodity:"		gridrow="2" 	gridcol="7" />
			<psdi:value	 				gridrow="2" 	gridcol="8"		mboattribute="classificationid"	mbosetid="reqLine" />

		</psdi:grid>
		<psdi:grid id="buttongrid1" buttons="1" buttonwidth="150" >
			<psdi:button 	text="Add to Favorite Items" 		name="addfavitem"/>
			<!-- a href="../../app/dr/favoriteitems.jsp?addfav=<%= reqLine.getCurrentRow() %>&databean=reqLine"-->
		</psdi:grid>
		
	</psdi:grid>
		<br>
		<div class="tabletitle">Line Item Order Information</div>
		
		<psdi:grid id="grid8" colwidths="100,100,10,400,140,100,110"  form="mainForm" border="true" vspacing="-10" >

			<psdi:label	text="Requisition:"		gridrow="1" 	gridcol="1" />
			<psdi:value	 				gridrow="1" 	gridcol="2"		mboattribute="mr.mrnum"			mbosetid="reqLine" />
			<psdi:value	 				gridrow="1" 	gridcol="4"		mboattribute="mr.description"	mbosetid="reqLine" />
			<psdi:label	text="Status:"			gridrow="1" 	gridcol="5" />
			<psdi:value	 				gridrow="1" 	gridcol="6"		mboattribute="mr.status"		mbosetid="reqLine" />

			<psdi:label	text="PR:"			gridrow="2" 	gridcol="1" />
			<psdi:value	 				gridrow="2" 	gridcol="2"		mboattribute="pr.prnum"			mbosetid="reqLine" />
			<psdi:value	 				gridrow="2" 	gridcol="4"		mboattribute="pr.description"	mbosetid="reqLine" />
			<psdi:label	text="Status:"			gridrow="2" 	gridcol="5" />
			<psdi:value	 				gridrow="2" 	gridcol="6"		mboattribute="pr.status"		mbosetid="reqLine" />

			<psdi:label	text="RFQ:"			gridrow="3" 	gridcol="1" />
			<psdi:value	 				gridrow="3" 	gridcol="2"		mboattribute="rfq.rfqnum"			mbosetid="reqLine" />
			<psdi:value	 				gridrow="3" 	gridcol="4"		mboattribute="rfq.description"	mbosetid="reqLine" />
			<psdi:label	text="Status:"			gridrow="3" 	gridcol="5" />
			<psdi:value	 				gridrow="3" 	gridcol="6"		mboattribute="rfq.status"		mbosetid="reqLine" />

			<psdi:label	text="PO:"			gridrow="4" 	gridcol="1" />
			
			<%
				String ponum=reqLine.getURLString("po.ponum");
				if(Util.isNull(ponum))
				{%>
					<psdi:value	gridrow="4" 	gridcol="2"		mboattribute="po.ponum"			mbosetid="reqLine" />
				<%}
				else
				{%>
					<a href="podetails.jsp?podetails=<%= ponum%>" style="cursor:hand"><psdi:value	gridrow="4" 	gridcol="2"		mboattribute="po.ponum"			mbosetid="reqLine" /></a>
				<%}
			%>
				
			<psdi:value	 				gridrow="4" 	gridcol="4"		mboattribute="po.description"	mbosetid="reqLine" />
			<psdi:label	text="Status:"			gridrow="4" 	gridcol="5" />
			<psdi:value	 				gridrow="4" 	gridcol="6"		mboattribute="po.status"		mbosetid="reqLine" />

			<br>

		</psdi:grid>

		<br>

	<% String titleStr = "Attached documents for Requisition # "+req.getString("MRNUM")+", line#"+reqLine.getString("MRLINENUM");%>

	<psdi:table id="doclines"
		mbosetid="doclinks"
		scope="sacontext"
		rowsperpage="6"
		title="<%=titleStr%>"
		tabletype="dataonly"
		form="doclineForm">

		<psdi:tablebody norowmsg="No documents attached to current requisition line">
			<psdi:columndefinition columntype="data"		description="Send?"		   	dataattribute="printthrulink"   sortable="false"/>
			<psdi:columndefinition columntype="data"		description="Document Name"	dataattribute="document" columntype="openurl" href="weburl" />
			<psdi:columndefinition columntype="data"		description="Description"  	dataattribute="description" />
			<psdi:columndefinition columntype="data"		description="Type"		   	dataattribute="urltype" />
			<psdi:columndefinition columntype="data"		description="Doc Folder"   	dataattribute="doctype" />
			<psdi:columndefinition columntype="data"		description="Created By"	dataattribute="createby" />
			<psdi:columndefinition columntype="data"		description="Creation Date"	dataattribute="createdate" />
			<psdi:columndefinition columntype="data"		description="Changed By"	dataattribute="changeby" />
			<psdi:columndefinition columntype="data"		description="Changed Date"	dataattribute="changedate" />
		</psdi:tablebody>

	</psdi:table>

<psdi:grid id="buttongrid2" buttons="1" buttonwidth="80" >
	<psdi:button 	text="OK" 						name="cancel"/>
	<!-- a href="../../app/dr/favoriteitems.jsp?addfav=<%= reqLine.getCurrentRow() %>&databean=reqLine"-->
</psdi:grid>

</psdi:grid>


</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\linedetails.jsp-->
