<!-- begin jsp\app\buyer\favreqdetail.jsp -->

<%--
*************************************************************************************
Name	:	favreqdetail.jsp

This page allows the user to view detailed information about a favorite mr, and its
associated lines.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.app.mr.*, psdi.workflow.*, psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.buyer.ReqDetailsHandler" />


<html>

<head>
	<!-- import the style sheets -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">

	<title>MAXIMO - Desktop Requisitions -  Review Template</title>
</head>

<body>

<psdi:dialogtitle title="Review Template" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>
<psdi:grid id="helpgrid" colwidths="980" left="14" height="90" border="true">

	<table width="97%" align="center">
		<tr>
			<td class="help">
				<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
				This screen displays the details of a saved template requisition.
				<hr>
			</td>
		</tr>
		<tr>
			<td class="help">
				Templates provide a convenient way to create requisitions with the same line items
				multiple times.  <b>Click Edit</b> to revise the line items or requisition information
				on your template.  To create a new requisition from your template, <b>click Copy to a
				New Req</b>
			</td>
		</tr>
	</table>

</psdi:grid>

<br>


<form name="reqreview" method="post" action="favreqdetail.jsp?&mboSetBeanId=mr&key=<%=req.getString("mrnum")%>">


<psdi:grid id="grid2" border="true" colwidths="980" left="14" gridpadding="5">

	<br>
	<!-- Begin Table row for displaying req information -->
	<table class="grid" width="97%" cellspacing="0" cellpadding="0" border="0" align="center">
		<tr>
			<td>
				<table class="nogridB" width="100%" cellspacing="0" cellpadding="0" border="0">
					<!-- Display Requisition Header information -->
					<tr>
						<td>
							<table class="nogridc" width="100%" cellspacing="0" cellpadding="3" border="0">
								<tr>
									<td class="prompt" width="15%">Requisition:&nbsp;</td>
									<td class="data" width="20%"><%= req.getString("mrnum")%>&nbsp;</td>
									<td class="data" colspan="2" width="65%"><%= req.getString("description")%>&nbsp;</td>
								</tr>

								<tr>
									<td class="prompt">Requested By:&nbsp;</td>
									<td class="data"><%= req.getString("requestedby")%>&nbsp;</td>
									<TD class="prompt" rowspan="4" valign="top" width="15%" nowrap>Additional Comments:&nbsp;</TD>
									<TD class="data" rowspan="4">&nbsp;<TEXTAREA class="default"  name="longdescription" readonly style="background-color:ECEDEA" rows=4 cols=60>&nbsp;</TEXTAREA></TD>
								</tr>

								<tr>
									<td class="prompt">Ship to Location:&nbsp;</td>
									<td class="data"><%= req.getString("shipto")%>&nbsp;</td>
								</tr>

								<tr>
									<td class="prompt">Ship to Address:&nbsp;</td>
									<td class="data"><%= req.getString("address.address1")%></td>
								</tr>

								<tr>
									<TD>&nbsp;</TD>
									<td class="data"><%= req.getString("address.address2")%></td>
								</tr>

								<tr>
									<TD>&nbsp;</TD>
									<td class="data"><%= req.getString("address.address3")%></td>
									<td class="prompt">Date Created:&nbsp;</td>
									<td class="data"><%= req.getString("enterdate")%>&nbsp;</td>
								</tr>


								<tr>
									<TD>&nbsp;</TD>
									<td class="data"><%= req.getString("companies.address4")%></td>
								</tr>

								<TR><TD colspan="5">&nbsp;</TD></TR>
								<TR><TD class="heading" colspan="5">Charge Information&nbsp;</TD></TR>
								<TR><TD colspan="5">&nbsp;</TD></TR>

								<tr>
									<td class="prompt">GL Account:&nbsp;</td>
									<td class="data"><%= req.getString("gldebitacct")%>&nbsp;</td>
									<td class="prompt">Work Order:&nbsp;</td>
									<td class="data"><%= req.getString("wonum")%>&nbsp;</td>
									<TD>&nbsp;</TD>
								</tr>

								<tr>
									<td class="prompt" valign="top">Equipment:&nbsp;</td>
									<td class="data" valign="top"><%= req.getString("eqnum")%>&nbsp;</td>
									<td class="prompt">Location:&nbsp;</td>
									<td class="data"><%= req.getString("location")%>&nbsp;</td>
									<TD>&nbsp;</TD>
								</tr>

								<tr>
									<td class="prompt">Order Total:&nbsp;</td>
									<td class="data"><%= req.getString("totalcost") %>&nbsp;
										<%= req.getString("currencycode") %>
									</td>
									<TD>&nbsp;</TD>
									<TD>&nbsp;</TD>
									<TD>&nbsp;</TD>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>

	<br>


	<psdi:table id="reqlines"
		mbosetid="reqLine"
		scope="sacontext"
		rowsperpage="10"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="No lines on requisition.">
			<psdi:columndefinition columntype="returnrow"	description="Line"			dataattribute="mrlinenum"  		href="linedetails.jsp"	parameters="linedetails" />
			<psdi:columndefinition columntype="data"		description="Qty"			dataattribute="qty" />
			<psdi:columndefinition columntype="link"		description="Item"			dataattribute="itemnum" 		href="itemdetail.jsp" 	parameters="itemdetails" 	returnvalues="itemnum" />
			<psdi:columndefinition columntype="data"		description="Description"	dataattribute="description" />
			<psdi:columndefinition columntype="data"		description="Vendor"		dataattribute="vendor" />
			<psdi:columndefinition columntype="data"		description="Line Cost"		dataattribute="linecost" />
			<psdi:columndefinition columntype="data"		description="Currency"		dataattribute="currencycode" />
		</psdi:tablebody>

	</psdi:table>


	<psdi:grid id="buttongrid1" buttons="4" buttonwidth="80,150,150,80" form="reqreview">
		<psdi:button 	text="Edit" 				name="editmr"/>
		<psdi:button 	text="Copy to a New Req" 	name="copyfav"/>
		<psdi:button 	text="Delete Template" 		name="deletefav"/>
		<psdi:button 	text="OK" 					name="cancel"		default="true"/>
	</psdi:grid>


</psdi:grid>


</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\favreqdetail.jsp -->
