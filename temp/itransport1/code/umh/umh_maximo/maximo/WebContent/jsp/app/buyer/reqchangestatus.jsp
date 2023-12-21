<!-- begin jsp\app\buyer\reqchangestatus.jsp -->
<%--
*************************************************************************************
Name: reqchangestatus.jsp

This page allows the user to change the status of invoices.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.buyer.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, java.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.buyer.ChangeStatusHandler" />


<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Desktop Requisitions - Change Status</title>
</head>

<body>
<psdi:dialogtitle title="Change Status" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<form name="mainForm" method="post" action="reqchangestatus.jsp">

<psdi:grid id="grid1" left="15" border="true" height="75" vspacing="-10">

	<br>
	<br>


	<psdi:grid id="grid2" colwidths="102,100,100,338,127,193" form="mainForm" border="true" left="8" gridpadding="1">
		<psdi:label	text="Requisition:" gridrow="1" gridcol="1" />
		<psdi:value mboattribute="mrnum"		mbosetid="req" gridrow="1" gridcol="2" />
		<psdi:label	text="Description:" gridrow="1" gridcol="3" />
		<psdi:value mboattribute="description"	mbosetid="req" gridrow="1" gridcol="4" />
		<psdi:label	text="Current Status:" 	gridrow="1" gridcol="5" />
		<psdi:value mboattribute="status"	mbosetid="req" gridrow="1" gridcol="6" />
	</psdi:grid>

	<br>
	<br>

	<psdi:grid id="grid3" colwidths="102,120,158,117,159,200" vspacing="20" form="mainForm" >


		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="right">

			<TR>
				<td class="data" width="35%" align="center">
						<b>&nbsp;&nbsp;&nbsp;New Status:</b>
						<SELECT name="statuslist">
						<option value=>Choose new status

								<%
								int count = req.buildStatusList();
								int i = 0;

								Vector statusCode = new Vector();
								Vector statusDesc = new Vector();

								for (int x = 0 ; x < count ; x ++)
								{
									try
									{
										statusCode.addElement(req.getStatus(x));
										statusDesc.addElement(req.getStatusDesc(x));
										i++;
									}
									catch (Exception e)
									{
									}
								}

								for ( int j = 0 ; j < i ; j++ )
								{
								%>
									<option value="<%= (String)statusCode.elementAt(j) %>"> <%= (String)statusDesc.elementAt(j) %>
								<%
								}
								%>

						</SELECT>
				</td>

				<TD class="prompt" width="50%" align="center">
					Memo:
					<input type="text" name="memo" size="55"/>
				</TD>

				<td class="prompt" width="30%" align="center">
					Date Changed:&nbsp;
				</td>
				<td class="data">
<%
					MXSession s = (MXSession)session.getValue("MXSession");
					Object o = saContext.getValue("statusdate");
					String tempDate = null;
					if (o != null)
						tempDate = MXFormat.dateTimeToString((java.util.Date)o,request.getLocale());

					if (tempDate != null)
						{	%>
						<input type="text" name="statusdate" value = "<%= tempDate %>" size="15"/>
<%									}
					else
					{	%>
						<input type="text" name="statusdate" value = "<%= ChangeStatusHandler.getCurrentDate(request)%>" size="15"/>
<%									}	%>

				<% saContext.removeValue("statusdate"); %>

				</td>
			</TR>

		</table>

	</psdi:grid>

	<br>


	<psdi:grid id="grid4" buttons="2" colwidths="970" top="75"  form="mainForm" >
		<psdi:button text="OK" name="savestatus" default="true" />
		<psdi:button text="Cancel" name="cancelstatus" />
	</psdi:grid>

</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\buyer\reqchangestatus.jsp -->
