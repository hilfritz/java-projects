<%--	
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Supported URL parameters:
	Expected JavaBeans:
	Description:	Displays the status of the channel operation.

--%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils,
				 org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs, javax.servlet.jsp.*" %>

<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- Expected JavaBeans: --%>
<jsp:useBean id="requesthandlerbean" class="com.actuate.reportcast.utils.AcRequestHandlerBean" 	scope="request" />

<%	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_EXISTING_REQUESTS",  null); %>

<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>" />
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	
	<template:put name="content">
	
		<logic:present name="channelOperation" >
			<bean:define id="op" name="channelOperation" type="java.lang.String" />
			<%
				String channelName = requesthandlerbean.getParameterFromHttpRequest("name", "" );
				String statusMsg = "ACTION_SUCCESSFUL_" + op.toUpperCase();
				String arg1 = "<b>" + channelName + "</b>"; 
			%>
				
			<table border="0" width="100%" cellspacing="0" cellpadding="10">
				<tr>
					<td>
						<%-- Channel Operation status - MESSAGE DEPENDING ON THE OPERATION --%>
						<font id="fntNewRequestStatus">
							<bean:message key="<%=statusMsg%>" arg0="<%=arg1%>" />
							<br>
						</font>
					</td>
				</tr>
			</table>
		</logic:present>
		
	</template:put>
</template:insert>




