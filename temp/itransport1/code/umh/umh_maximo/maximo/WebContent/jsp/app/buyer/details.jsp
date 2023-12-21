<!-- begin jsp\app\buyer\requisitiondetails.jsp -->

<%--
*************************************************************************************
Name	:	requisitiondetails.jsp

This page displays detailed requisition information to the user.
This include displays both header and lines. Within an existing table.

Copyright 2000 PSDI and MRO.com, Inc.
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.app.mr.*, psdi.workflow.*, psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>



<%@ include file="getbeans.jsp" %>

<psdi:grid id="grid2" border="true" colwidths="980" left="17" gridpadding="5" vspacing="0" >

		<table class="grid" width="98%" cellspacing="0" cellpadding="0" border="0" align="center">
			<tr>
				<td class="title" width="40%">
					&nbsp;
				</td>
			</tr>

			<tr>
				<td colspan="2">
					<table class="nogridB" width="100%" cellspacing="0" cellpadding="0" border="0">
						<!-- Display Requisition Header information -->
						<tr>
							<td>
								<table class="nogridc" width="100%" cellspacing="0" cellpadding="3" border="0">
									<tr>
										<td class="prompt" width="15%">Requisition:&nbsp;</td>
										<td class="data" width="15%"><%= req.getString("mrnum")%>&nbsp;</td>
										<td class="data" width="70%" colspan="4"><%= req.getString("description")%>&nbsp;</td>
									</tr>

									<tr>
										<td class="prompt">Requested By:&nbsp;</td>
										<td class="data"><%= req.getString("requestedby")%>&nbsp;</td>
										<TD class="prompt" width="15%" rowspan="4" valign="top" nowrap>Additional Comments:&nbsp;</TD>
										<TD class="data" colspan="3" rowspan="4">&nbsp;<TEXTAREA class="default" name="longdescription" readonly style="background-color:ECEDEA" rows=5 cols=70><%= req.getString("description_longdescription")%>&nbsp;</TEXTAREA></TD>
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
										<td class="prompt">Delivery Point:&nbsp;</td>
										<td class="data" width="15%"><%= req.getString("droppoint")%>&nbsp;</td>
										<td class="prompt" width="15%">Date Needed:&nbsp;</td>
										<td class="data"><%= req.getString("requireddate")%>&nbsp;</td>
									</tr>

									<tr>
										<TD>&nbsp;</TD>
										<td class="data"><%= req.getString("address.address4")%></td>
										<td class="prompt">Status:&nbsp;</td>
										<td class="data"><%= req.getString("status") %>&nbsp;</td>
										<td class="prompt">Priority:&nbsp;</td>
										<td class="data"><%= req.getString("priority")%>&nbsp;</td>
									</tr>

									<TR><TD colspan="6">&nbsp;</TD></TR>
									<TR><TD class="heading" colspan="6">Charge Information&nbsp;</TD></TR>
									<TR><TD colspan="6">&nbsp;</TD></TR>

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
											<%= req.getString("currencycode") %></td>
										<TD>&nbsp;</TD>
										<TD>&nbsp;</TD>
										<TD>&nbsp;</TD>
									</tr>

								<!-- End Display Requisition Header information -->
								</table>

							</td>
						</tr>
					</table>

				</tr>
			</td>
		</table>


		<br>
		<br>


		<psdi:table id="reqlines"
			mbosetid="reqLine"
			scope="sacontext"
			rowsperpage="10"
			tabletype="dataonly"
			width="960">

			<psdi:tablebody norowmsg="No Requisition Lines found.">
				<psdi:columndefinition columntype="returnrow"	description="Line"			dataattribute="mrlinenum"  		href="linedetails.jsp"	parameters="linedetails" />
				<psdi:columndefinition columntype="data"		description="Qty"			dataattribute="qty" />
				<psdi:columndefinition columntype="data"		description="Date Needed"	dataattribute="requireddate" />
				<psdi:columndefinition columntype="link"		description="Item"			dataattribute="itemnum" 		href="itemdetail.jsp" 	parameters="itemdetails" 	returnvalues="itemnum" />
				<psdi:columndefinition columntype="data"		description="Description"	dataattribute="description" />
				<psdi:columndefinition columntype="data"		description="Vendor"		dataattribute="vendor" />
				<psdi:columndefinition columntype="data"		description="Storeroom"		dataattribute="storeloc" />
				<psdi:columndefinition columntype="data"		description="Line Cost"		dataattribute="linecost" />
				<psdi:columndefinition columntype="data"		description="Currency"		dataattribute="currencycode" />
			</psdi:tablebody>

		</psdi:table>

		<br>

		<%
				// show cancel button if it is a draft, otherwise show changestatus button
				if (req.isDraft(req.getCurrentRow()) )
				{
		%>
					<psdi:grid id="buttongrid1" buttons="4" form="mainForm" buttonwidth="150,150,80,80" >
						<psdi:button 	text="Cancel Draft" 		name="canceldraft"/>
						<psdi:button 	text="Create Template" 		name="addfavmr"/>
						<psdi:button 	text="Edit" 				name="editmr"/>
						<psdi:button 	text="Cancel" 				name="cancel"		default="true"/>
					</psdi:grid>
		<%
				}
				else if(req.isWorkflowStarted())
				{
					if (req.isReadOnly(req.getCurrentRow()))
					{
						// show the route button if open req
						// don't show edit button if req is readonly and in workflow
		%>
						<psdi:grid id="buttongrid1" buttons="3" form="mainForm" buttonwidth="80,150,80" >
							<psdi:button 	text="Route" 		name="route"/>
							<psdi:button 	text="Create Template" 		name="addfavmr"/>
							<psdi:button 	text="Cancel" 				name="cancel"		default="true"/>
						</psdi:grid>
		<% 			}
					else
					{
						// show edit button if req is not readonly and in workflow
		%>
						<psdi:grid id="buttongrid1" buttons="4" form="mainForm" buttonwidth="80,150,80,80" >
							<psdi:button 	text="Route" 		name="route"/>
							<psdi:button 	text="Create Template" 		name="addfavmr"/>
							<psdi:button 	text="Edit" 				name="editmr"/>
							<psdi:button 	text="Cancel" 				name="cancel"		default="true"/>
						</psdi:grid>
		<%			}
				}
				else if(req.buildStatusList() != 0)
				{
				// show the change status button only if the mr can change status.
		%>
					<psdi:grid id="buttongrid3" buttons="3" form="mainForm" buttonwidth="150,150,80" >
						<psdi:button 	text="Change Status" 		name="changestatus"/>
						<psdi:button 	text="Create Template" 		name="addfavmr"/>
						<psdi:button 	text="Cancel" 				name="cancel"		default="true"/>
					</psdi:grid>
		<%
				}
				else
				{
		%>
					<psdi:grid id="buttongrid4" buttons="2" form="mainForm" buttonwidth="150,80" >
						<psdi:button 	text="Create Template" 		name="addfavmr"/>
						<psdi:button 	text="Cancel" 				name="cancel"		default="true"/>
					</psdi:grid>
		<%
				}
		%>


</psdi:grid>

<!-- End of table row for displaying Requisition line information -->

<!-- end jsp\app\buyer\requisitiondetails.jsp -->