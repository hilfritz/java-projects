<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	Displays the status of the job operations:
					- deleteJob
					- deleteJobNotice
					- cancelJob
-------------------------------------------------------------------------- --%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="java.util.Date,java.util.Properties,java.text.MessageFormat,com.actuate.reportcast.dstruct.*" %>
<%@ page import="java.util.Vector, com.actuate.reportcast.utils.*" %>
<%@ page import="org.apache.struts.util.RequestUtils, org.apache.struts.action.Action" %>

<%-- Tag libraries include	 --%>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<%-- Expected JavaBeans: --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 				scope="session" />
<jsp:useBean id="requesthandlerbean" class="com.actuate.reportcast.utils.AcRequestHandlerBean" 	scope="request" />


<%
	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String sJobID 	= requesthandlerbean.getParameterFromHttpRequest("jobid", null );
	String sJobName = requesthandlerbean.getParameterFromHttpRequest("jobname", null );
	if (sJobName == null) sJobName = ""; else sJobName += " ";
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_ACTION_STATUS",  null);
%>

<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>"/>
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" >
	
		<%-- TABLE: OUTERMOST TABLE THAT HOLDS EVERYTHING --%>
		<table>
			<logic:present name="jobOperation" >
			<td valign="top">
				<table border="0" width="100%" cellspacing="0" cellpadding="10">
					<tr>
						<td>
							<%-- DYNAMIC JOB/JOB NOTIC OPERATION STATUS DEPENDING ON THE jobOperation --%>
							<font id="fntNewRequestStatus">
								<%-- A SINGLE JOB BEING DROPPED --%>
								<logic:equal name="jobOperation" value="deleteJob" >
									<% String argVal = 	"<font id=\"fntNewRequestStatusHighlight\">" + sJobID + "</font>"; %>
									<bean:message key="MSG_DELETED_JOB_STATUS" arg0="<%=argVal%>" />
								</logic:equal>
								
								<%-- A SINGLE JOB NOTICE BEING DELETED --%>
								<logic:equal name="jobOperation" value="deleteJobNotice" >
									<% String argVal ="<font id=\"fntNewRequestStatusHighlight\">" + sJobID + "</font>"; %>
									<bean:message key="MSG_DELETED_NOTICE_STATUS" arg0="<%=argVal%>" />	
								</logic:equal>
								
								<%-- A SINGLE JOB BEING CANCELLED --%>
								<logic:equal name="jobOperation" value="cancelJob" >
									<% 
										String sStatus = (String) request.getAttribute( "cancelJobStatusString");
										String argVal ="<font id=\"fntNewRequestStatusHighlight\">" + sJobID + "</font>"; 
									 	if ( sStatus != "Succeeded" ) { 
										String errorDescription = (String) request.getAttribute( "errorDescription" );
										String argVal1 = "<font id=\"fntNewRequestStatusHighlight\">" +errorDescription + "</font>"; 
									%>
										
										<bean:message key="MSG_CANCEL_FAILED" arg0="<%=argVal%>" arg1="<%=argVal1%>" />	
									<% } else {%>
										<bean:message key="MSG_CANCELLED_JOB_STATUS" arg0="<%=argVal%>" />	
									<% } %>
								</logic:equal>
								
								<BR>
								<%-- RANDOM ACCESS BACK TO THE LIST OF REQUESTS --%>
								<% String viewJobListPage = "<A href=\"" + request.getContextPath() + "/selectjobs.do\" class=lnkRequestDetail>here</A>"; %>
								<bean:message key="MSG_CLICK_TO_RETURN" arg0="<%= viewJobListPage %>" />
								
							</font>
						</td>
			
						
					</tr>
				</table>
			
				<table width="100%" border="0" cellspacing="5" cellpadding="5">
					<tr>
						<td>
						</td>
					</tr>
				</table>
			</td>
			</logic:present>
		</table>
	</template:put>
</template:insert>




