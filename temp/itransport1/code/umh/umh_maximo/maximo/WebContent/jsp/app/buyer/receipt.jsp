<!-- begin jsp\app\buyer\receipt.jsp-->

<%--
*************************************************************************************
Name	:	receipt.jsp

Main entry point to the MAXIMO Buyer desktop receiving page

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.app.inventory.*, psdi.app.labor.* " %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<psdi:usembosetbean scope="sacontext" mboname="MATRECTRANS" 	id="searchbean" 	classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" mboname="POLINE" 		id="pobean" 		classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" mboname="MATRECTRANS" 	id="matRecTransBean" 	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" mboname="SERVRECTRANS" 	id="servRecTransBean" 	classname="psdi.jsp.beans.MboSetBean"/>


<psdi:handlerequest classname="psdi.jsp.app.buyer.ReceivingHandler" />


<html>
	<head>
		<title>MAXIMO - Desktop Requisitions - Receiving</title>
		<link rel=stylesheet type="text/css" href="../../css/power.css">
	</head>

<body>

<%-- Standard navigation bar for receiving--%>
<%@ include file="../../common/system/ssnavbar.jsp" %>
<%@ include file="tabbar.jsp" %>


		<%
		//check if we need to display message if the receipt is done.
		if(!Util.isNull((String)saContext.getValue("receiveconfirm")))
		{
		%>
		<table width="100%">
			<tr>
				<td class="title" style="color:#CC6600" align="center">
					Your items and services have been received.
				</td>
			</tr>
		</table>
		<%
			saContext.removeValue("receiveconfirm");
		}
		%>


<form name="mainForm" method="post" action="receipt.jsp">

<psdi:grid id="help_grid" border="true" left="15" vspacing="-10" >
	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
   	 		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
				Use this tab to search for and receive items and services.
				<ul>
					<li>By default, MAXIMO displays all your requisitions.  Use the search fields and click <b>Find</b> to refine your results.</li>
					<li>Select the check box on each line you want to receive.  To select all lines, click the top check box on the heading. </li>
					<li>Enter a quantity in the <b>Qty to Receive</b> field.</li>  
					<li>To receive the selected lines, click <b>Receive</b> . </li>
					<li>To view and receive ordered services, click the Services to Receive subtab.</li>
					
				</ul>
			</td>
		</tr>
	</table>
	
</psdi:grid>

	<%
	String receiptfind = (String)saContext.getValue("receiptfind");
	if(!Util.isNull(receiptfind) && receiptfind.equals("true"))
	{
	%>
		<table width="97%" border="0" cellspacing="0" cellpadding="0" align="center">

			<tr>
				<td>
					<table width="97%">
						<tr>
							<td>
								&nbsp;&nbsp;&nbsp;
							</td>
							<td class="title" style="color:#CC6600" align="center">
								<%=matRecTransBean.count()%> items and <%=servRecTransBean.count()%> services can be received.
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
	<%
	}
	else
	{
	}
	%>


<psdi:grid id="grid2" left="14" colwidths="980" border="true" vspacing="0">

	<psdi:grid id="grid3" colwidths="120,140,120,140,120,120" left="8" form="mainForm">
		<psdi:textinput label="Requested By:"	gridrow="1" gridcol="2"	mboattribute="requestedby"		mbosetid="searchbean"	query="true" />
		<psdi:textinput label="Item:"		gridrow="2" gridcol="2"	mboattribute="itemnum"			mbosetid="searchbean"	query="true" 	lookup="item" 	menutype="item"		applink="item" />
		<psdi:textinput label="Packing Slip #:"	gridrow="3" gridcol="2"	mboattribute="packingslipnum"		mbosetid="searchbean"	query="true"/>

		<psdi:textinput label="PO:"		gridrow="1" gridcol="4"	mboattribute="ponum"			mbosetid="searchbean"	query="true"	lookup="po"	menutype="normal"	applink="po" />
		<psdi:textinput label="Model:"	gridrow="2" gridcol="4"	mboattribute="modelnum"			mbosetid="searchbean"	query="true"/>

		<psdi:textinput label="Requisition:"		gridrow="1" gridcol="6"	mboattribute="mrnum"			mbosetid="searchbean"	query="true"	lookup="mr"/>
		<psdi:textinput label="Vendor #:"	gridrow="2" gridcol="6"	mboattribute="poline.catalogcode"	mbosetid="searchbean"	query="true"/>
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm">
		<psdi:button text="Find"  name="find" default="true" />
		<psdi:button text="Reset" name="reset" />
	</psdi:grid>

</psdi:grid>

</form>


<!-- end of search form -->

<!-- form for items and services -->
<form name="receiveForm" method="post" action="receipt.jsp">

	<table align="center" cellspacing="0" cellpadding="0" border="0" width="97%" style="position:relative;top=-10">
		<tr>
			<td align="left">

				<psdi:tabgroup id="receipt" tabcount="2" type="table" param="tabletab" width ="335">

					<psdi:tab
						default="true"
						width="150"
						tabid="items"
						text="Materials to Receive"
						href="receipt.jsp?tabletab=items" />

					<psdi:tab
						width="150"
						tabid="services"
						text="Services to Receive"
						href="receipt.jsp?tabletab=services" />

				</psdi:tabgroup>

			</td>
		</tr>
	</table>


<!-- Items tab -->
<psdi:tabbody tabgroup="receipt" tabid="items">
	<psdi:grid id="itemsgrid" left="17" colwidths="980" border="true" vspacing="-10">
<br>
		<psdi:table id="matrectable"
			mbosetid="matRecTransBean"
			scope="sacontext"
			rowsperpage="200"
			tabletype="multiselect"
			form="receiveForm">

			<psdi:tablebody norowmsg="No requisitions found." pageselectall="true" >
				<psdi:columntextinput 		description="Qty to Receive"	mboattribute="receiptquantity"	width="80" size="10"	sortable="false"/>
				<psdi:columndefinition columntype="link"		description="Item"			dataattribute="itemnum" width="50" href="itemdetail.jsp" 	parameters="itemdetails" 	returnvalues="itemnum" />
				<psdi:columntextinput 		description="Description"		mboattribute="description"  width="130"	size="30" readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="PO"				mboattribute="ponum" 		width="50" size="3" readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="Order Qty"			mboattribute="orderqty" 	width="50" size="3" readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="Qty Already Rec'd"	mboattribute="qtyalreadyrecvd" width="80" readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="Line Cost"			mboattribute="linecost" 	width="60" size="5" readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="Currency"			mboattribute="currencycode"  width="60" size="5"	readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="ASN?"				mboattribute="asn" 	width="40" size="3" readonly="true" sortable="false"/>
				<psdi:columntextinput 		description="Packing Slip #"	mboattribute="packingslipnum" width="80" 	sortable="false" sortable="false"/>
				<psdi:columntextinput 		description="Remarks"			mboattribute="remark"		width="80" sortable="false"  sortable="false"/>
			</psdi:tablebody>

		</psdi:table>

		<psdi:grid id="buttongrid2" buttons="1" form="receiveForm">
			<psdi:button 	text="Receive" 			name="receive"/>
		</psdi:grid>

	</psdi:grid>

</psdi:tabbody>


<!-- Services tab -->
<psdi:tabbody tabgroup="receipt" tabid="services">

	<psdi:grid id="itemsgrid" left="17" colwidths="980" border="true" vspacing="-10">
<br>
	<psdi:table id="servrectable"
			mbosetid="servRecTransBean"
			scope="sacontext"
			rowsperpage="200"
			tabletype="multiselect"
			form="receiveForm">

			<psdi:tablebody norowmsg="No requisitions found." pageselectall="true" >
				<psdi:columntextinput description="Qty to Receive"	mboattribute="qtytoreceive"		width="80" size="10" sortable="false" />
				<psdi:columntextinput description="Amt to Rec'v"	mboattribute="amttoreceive"		width="80" size="10" sortable="false"/>
				<psdi:columntextinput description="% to Rec'v"		mboattribute="percentage"		width="50" size="5" sortable="false"/>
				<psdi:columntextinput description="Description"		mboattribute="description" width="130" size="30" readonly="true" sortable="false"/>
				<psdi:columntextinput description="PO"				mboattribute="ponum" width="50" size="3" readonly="true" sortable="false"/>
				<psdi:columntextinput description="Order Qty"		mboattribute="orderqty" width="50" size="3" readonly="true" sortable="false"/>
				<psdi:columntextinput description="Qty Rec'd to Date"	mboattribute="qtyalreadyrecvd" width="50" size="3" readonly="true" sortable="false"/>
				<psdi:columntextinput description="Line Cost"		mboattribute="linecost" width="80" size="10" readonly="true" sortable="false"/>
				<psdi:columntextinput description="Line Cost Rec'd to Date"	mboattribute="linecostalreadyrecvd" width="80" size="10" readonly="true" sortable="false"/>
				<psdi:columntextinput description="Currency"		mboattribute="currencycode" width="50" size="5" readonly="true" sortable="false"/>
				<psdi:columntextinput description="Remarks"			mboattribute="remark" 		width="80" size="10" sortable="false"/>
			</psdi:tablebody>

		</psdi:table>

		<psdi:grid id="buttongrid2" buttons="1" colwidths="960">
			<psdi:button 	text="Receive" 			name="receiveservice"/>
		</psdi:grid>

	</psdi:grid>

</psdi:tabbody>


</form>

<!-- end of form for items and services -->


</body>
</html>



<!-- javascript to display OK/Cancel message box-->

<%
	//if the resultset is greater than 25 records display message box to user and
	//proceed according to user's input(OK/Cancel).
	String receiptMessage = (String)session.getValue("MXReceiptMessage");
    	String requestUri= ((HttpServletRequest)pageContext.getRequest()).getRequestURI();
    	if(receiptMessage!=null)
    	{

		out.println("<SCRIPT language=javascript>");
		out.println("if (confirm(\"" + receiptMessage + "\"))");
		out.println("		location.replace(\"" + requestUri + "?" + "userinput=confirmOK" + "\");");
		out.println("  else ");
		out.println("		location.replace(\""  + requestUri + "?" + "userinput=confirmCANCEL" + "\");");
		out.println("</SCRIPT>");

		session.removeValue("MXReceiptMessage");
	}

%>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\receipt.jsp-->
