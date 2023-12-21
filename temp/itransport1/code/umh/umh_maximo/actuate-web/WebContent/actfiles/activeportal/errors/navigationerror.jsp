<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	This TABLE represents a sample error page that may be embedded as a part of 
	another page. The entire HTML content of the error page is first copied into 
	a javascript variable 'errorStr' defined in the enclosing page. This variable is
	then used to write the HTML content into the frame document.

	PARAMETERS :
	N/A (as this page is typically embedded)

--%>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ page import="org.apache.struts.util.RequestUtils,
	org.apache.struts.action.Action" %>


<script language="javascript">	
	
	errorStr += "<html>";
	errorStr += "<body>";
	
<%
	if (eo == null)
	{
 %>
		<%-- UNKNOWN ERROR SOURCE --%>
		errorStr += "<table border='0'>";
		errorStr += "<tr>";
			errorStr += "<td>";
				errorStr += "<font id='fntErrorDescription'>";
				errorStr += '<bean:message key="MSG_UNKNOWN_ERROR" arg0="<br>" arg1="<p>" arg2="<br>" arg3="<p>"/>';
				errorStr += "</font>";
			errorStr += "</td>";
		errorStr += "</tr>";
		errorStr += "</table>";
		
		errorStr += "</body>";
		errorStr += "</html>";
		
				document.open();
				document.write(errorStr);
				document.close();
	</script>
<%
		return;
	}

	if (eo.doesPropertyExist("function"))
	{
		eo.setProperty("function", eo.getInternalFunction() + "(...)");
	}
 %>

errorStr += "<table width='100%' cellspacing='0' cellspacing='0' border='0' valign='top'>";
	errorStr += "<tr>";
		errorStr += "<td>";
			errorStr += "<table border='0' cellspacing='0' cellspacing='0'>";
				errorStr += "<tr>";
					errorStr += "<td>";
						errorStr += "<br>";
						errorStr += '<p><font face="Arial" color="#FF0000"><big><strong><bean:message key="MSG_ERROR_OCCURRED"/></strong></big></font></p>';
					
					<%
						String arg0 = "<strong><font color=\"#0000FF\">" + 
										StaticFuncs.htmlEncode(eo.getOperation()) + 
										"</font></strong>";
						String arg1 = "<font color=\"#0000FF\"><strong>" + StaticFuncs.htmlEncode(eo.getItem()) + 
							"</strong></font>";
					%>
					errorStr += '<p><small>';
					errorStr += '<bean:message key="MSG_LAST_OP_ERROR" arg0="<%= arg0 %>" arg1="<%= arg1 %>" arg2="<BR>" />';
					errorStr += '</small></p>';

					<%
			        	String back = RequestUtils.message(pageContext, Action.MESSAGES_KEY,
							Action.LOCALE_KEY, "MSG_BACK",  null); 
						arg0 = "<a class=\"lnkErrorBack\" href=\"javascript:window.history.back();\">" + 
							back + "</a>";
					%>
					errorStr += '<span id="DoBack"><p><small>';
					errorStr += '<bean:message key="MSG_LAST_OP_PAGE" arg0="<%= arg0 %>" />';
					errorStr += '</font></small></p></span>';
					
					
						errorStr += "<table border='0' width='100%' cellspacing='5' cellpadding='0'>";
						  errorStr += "<tr>";
							errorStr += '<td width="12%" valign="top"><small><font face="Arial"><bean:message key="MSG_OPERATION"/>:</font></small></td>';
							errorStr += "<td width='88%'>";
								errorStr += "<font face='Arial'>";
									errorStr += "<small>";
										errorStr += "<b><%= eo.getOperation() %></b><br>";
										errorStr += '<bean:message key="MSG_CLIENT_SUB_OP"/><%= eo.getClientRequest() %><br>';
										errorStr += '<bean:message key="MSG_SERVER_SUB_OP"/><%= eo.getServerRequest() %><br>';
									errorStr += "</small>";
								errorStr += "</font>";
							errorStr += "</td>";
						  errorStr += "</tr>";
						  errorStr += "<tr>";
							errorStr += '<td width="12%" valign="top"><small><font face="Arial"><bean:message key="MSG_ITEM"/>:</font></small></td>';
							errorStr += "<td width='88%'><font face='Courier New'><small><%= eo.getItem() %></small></font></td>";
						  errorStr += "</tr>"
						  errorStr += "<tr>";
							errorStr += '<td width="12%" valign="top"><small><font face="Arial"><bean:message key="MSG_ERROR_CODE"/>:</font></small></td>';
							errorStr += "<td width='88%'><font face='Courier New' color='#0080C0'><strong><%= eo.getErrorCode() %></strong></font></td>";
						  errorStr += "</tr>";
						  errorStr += "<tr>";
							errorStr += '<td width="12%" valign="top"><small><font face="Arial"><bean:message key="MSG_MESSAGE"/>:</font></small></td>';
							errorStr += "<td width='88%'><font face='Arial'><small><strong><font color='#FF0000'><%= eo.getMessageAsHtml() %></font></strong> </small><br>";
							errorStr += "</font></td>";
						  errorStr += "</tr>";
						  errorStr += "<tr>";
							errorStr += '<td width="12%"valign="top"><small><font face="Arial"><bean:message key="MSG_RESOLUTION"/>:</font></small></td>';
							errorStr += "<td width='88%'><font face='Arial'><small><%= eo.getResolution() %></small></font></td>";
						  errorStr += "</tr>";

						  <% if (eo.doesPropertyExist("clientexception") || eo.doesPropertyExist("class") || eo.doesPropertyExist("function")) { %>
						  errorStr += "<tr>";
							errorStr += '<td width="12%" valign="top"><small><font face="Arial"><bean:message key="MSG_DETAILS"/>:</font></small></td>';
							errorStr += "<td width='88%'>";
								errorStr += "<table border='0' width='100%' cellspacing='5' cellpadding='0'>";
								  errorStr += "<tr>";
									errorStr += '<td width="13%"><small><font face="Arial"><bean:message key="MSG_CLASS"/>:</font></small></td>';
									errorStr += "<td width='87%'><small><font face='Arial'><%= eo.getInternalClass() %></font></small></td>";
								  errorStr += "</tr>";
								  errorStr += "<tr>";
									errorStr += '<td width="13%"><small><font face="Arial"><bean:message key="MSG_FUNCTION"/>:</font></small></td>';
									errorStr += "<td width='87%'><em><font face='Times New Roman'><small><%= eo.getInternalFunction() %></small></font></em></td>";
								  errorStr += "</tr>";
								  <% if (eo.doesPropertyExist("clientexception")) { %>
									errorStr += '<td width="13%" valign="top"><small><font face="Arial"><bean:message key="MSG_EXCEPTION"/>:</font></small></td>';
									errorStr += "<td width='87%'><font face='Courier'><small><small><%= eo.getClientExceptionAsHtml() %></small></small></font></td>";
								  <% } %>
								errorStr += "</table>";
							errorStr += "</td>";
						  errorStr += "</tr>";
						  <% } %>
						errorStr += "</table>";

						errorStr += '<p><small><font face="Arial"><bean:message key="MSG_NOTE_ERROR"/><br></font></small></p>';
					errorStr += "</td>";
				errorStr += "</tr>";
			errorStr += "</table>";
		errorStr += "</td>";
	errorStr += "</tr>";
errorStr += "</table>";

	errorStr += "</body>";
	errorStr += "</html>";
	
	document.open();
	document.write(errorStr);
	document.close();
</script>