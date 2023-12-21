
<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	This TABLE represents a sample error page that may
	be embedded as a part of another page.

	PATH     : XXX.jsp => detail.jsp
	LEVEL    : 1
	LOCATION : typically, right-center (sometimes, full page)

	PARAMETERS :
	N/A (as this page is typically embedded)

--%>
<%@ page import="java.text.MessageFormat" %>

<%
	java.util.ResourceBundle bdlDetailJsp = java.util.ResourceBundle.getBundle("com.actuate.reportcast.resources.rc.General", lLocale);
%>

<%
	if (eo == null)
	{
 %>
		<%-- UNKNOWN ERROR SOURCE --%>
		<table border="0">
			<tr>
				<td>
					<font id="fntErrorDescription">
					<%= MessageFormat.format(StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_UNKNOWN_ERROR")),
											new Object[] {"<br>","<p>","<br>","<p>"}) %>
					</font>
				</td>
			</tr>
		</table>
<%
		return;
	}

	if (eo.doesPropertyExist("function"))
	{
		eo.setProperty("function", eo.getInternalFunction() + "(...)");
	}
 %>

<table width="100%" cellspacing="0" cellspacing="0" border="0" valign="top">
	<tr>
		<td>
			<table border="0" cellspacing="0" cellspacing="0">
				<tr>
					<td>
						<br>
						<p><font face="Arial" color="#FF0000"><big><strong><%= bdlDetailJsp.getString("MSG_ERROR_OCCURRED") %></strong></big></font></p>
					
					<%= MessageFormat.format("<p><font face=\"Arial\"><small>" + StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_LAST_OP_ERROR")) + "</small></font></p>",
							new Object [] {	"<strong><font color=\"#0000FF\">" + StaticFuncs.htmlEncode(eo.getOperation()) + "</font></strong>",
											"<font color=\"#0000FF\"><strong>" + StaticFuncs.htmlEncode(eo.getItem()) + "</strong></font>", "<br>" } ) %>

					<span id="DoBack">
					<Script>
						<% String strMsg =  MessageFormat.format("<p><small><font face=\"Arial\">" + (bdlDetailJsp.getString("MSG_LAST_OP_PAGE"))
											+ "</font></small></p>",
							new Object [] { "<a class=\"lnkErrorBack\" href=\"javascript:window.history.back();\">" + (bdlDetailJsp.getString("MSG_BACK")) + "</a>"});
							
						%>
						msg = "<%= StaticFuncs.jsEncode(strMsg) %>";
						if( window.history.length > 0 )
						{
							document.write(msg);
						}
					</Script>
					</span>
						<table border="0" width="100%" cellspacing="5" cellpadding="0">
						  <tr>
							<td width="12%" valign="top"><small><font face="Arial"><%= bdlDetailJsp.getString("MSG_OPERATION") %>:</font></small></td>
							<td width="88%">
								<font face="Arial">
									<small>
										<b><%= eo.getOperation() %></b><br>
										<%= bdlDetailJsp.getString("MSG_CLIENT_SUB_OP") %><%= eo.getClientRequest() %><br>
										<%= bdlDetailJsp.getString("MSG_SERVER_SUB_OP") %><%= eo.getServerRequest() %><br>
									</small>
								</font>
							</td>
						  </tr>
						  <tr>
							<td width="12%" valign="top"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_ITEM")) %>:</font></small></td>
							<td width="88%"><font face="Courier New"><small><%= eo.getItem() %></small></font></td>
						  </tr>
						  <tr>
							<td width="12%" valign="top"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_ERROR_CODE")) %>:</font></small></td>
							<td width="88%"><font face="Courier New" color="#0080C0"><strong><%= eo.getErrorCode() %></strong></font></td>
						  </tr>
						  <tr>
							<td width="12%"valign="top"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_MESSAGE")) %>:</font></small></td>
							<td width="88%"><font face="Arial"><small><strong><font color="#FF0000"><%= eo.getMessageAsHtml() %></font></strong> </small><br>
							</font></td>
						  </tr>
						  <tr>
							<td width="12%"valign="top"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_RESOLUTION")) %>:</font></small></td>
							<td width="88%"><font face="Arial"><small><%= eo.getResolution() %></small></font></td>
						  </tr>

						  <% if (eo.doesPropertyExist("clientexception") || eo.doesPropertyExist("class") || eo.doesPropertyExist("function")) { %>
						  <tr>
							<td width="12%" valign="top"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_DETAILS")) %>:</font></small></td>
							<td width="88%">
								<table border="0" width="100%" cellspacing="5" cellpadding="0">
								  <tr>
									<td width="13%"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_CLASS")) %>:</font></small></td>
									<td width="87%"><small><font face="Arial"><%= eo.getInternalClass() %></font></small></td>
								  </tr>
								  <tr>
									<td width="13%"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_FUNCTION")) %>:</font></small></td>
									<td width="87%"><em><font face="Times New Roman"><small><%= eo.getInternalFunction() %></small></font></em></td>
								  </tr>
								  <% if (eo.doesPropertyExist("clientexception")) { %>
									<td width="13%" valign="top"><small><font face="Arial"><%= StaticFuncs.htmlEncode(bdlDetailJsp.getString("MSG_EXCEPTION")) %>:</font></small></td>
									<td width="87%"><font face="Courier"><small><small><%= eo.getClientExceptionAsHtml() %></small></small></font></td>
								  <% } %>
								</table>
							</td>
						  </tr>
						  <% } %>
						</table>

						<p><small><font face="Arial"><%= bdlDetailJsp.getString("MSG_NOTE_ERROR") %><br></font></small></p>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>