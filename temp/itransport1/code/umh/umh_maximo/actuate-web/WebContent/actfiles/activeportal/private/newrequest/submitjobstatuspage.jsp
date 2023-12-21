<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		included by submitjobstatus.jsp
-------------------------------------------------------------------------- --%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.utils.*,
	org.apache.struts.util.RequestUtils,
	org.apache.struts.action.Action" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/actabpanel" prefix="ui" %>

<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- EXPECTED PARAMETERS ------------------------------------------------- --%>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" scope="session"/>
<jsp:useBean id="jobName" class="java.lang.String" scope="request"/>
<jsp:useBean id="inputFile" class="java.lang.String" scope="request"/>
<jsp:useBean id="jobId" class="java.lang.String" scope="request"/>
<jsp:useBean id="scheduleType" class="java.lang.String" scope="request"/>

<form>
	<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="7">
		<tr><td valign="top">
				<table width="100%" border="0" cellspacing="0" cellpadding="5">
					<tr><td>
						<table width="100%" border="0" cellspacing="5" cellpadding="5" class="filter">
							<tr><td>
								<input type="button" value="<bean:message key="BTN_JOB_STATUS"/>" onClick='
									javascript:struts_viewJobDetail(
										"<%= request.getContextPath()%>",
										"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
										"<%= jobId %>")'>
								&nbsp;
								<logic:equal name="scheduleType" value="immediate">
									<input type="button" value="<bean:message key="BTN_CANCEL_JOB"/>" onClick='
										javascript:struts_cancelRequest(
											"<%= request.getContextPath()%>",
											"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
											"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
											"<%= jobId %>")'>
								</logic:equal>
								<logic:notEqual name="scheduleType" value="immediate">
									<input type="button" value="<bean:message key="BTN_DELETE_JOB"/>" onClick='
										javascript:struts_deleteJob(
											"<%= request.getContextPath()%>",
											"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
											"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
											"<%= jobId %>",
											"")'>
								</logic:notEqual>
							</td></tr>
						</table>
					</td></tr>
					
					<tr><td>
						<table width="100%" border="0" cellspacing="5" cellpadding="5">
							<tr><td>
								<font id="fntNewRequestStatus">
								<%
									Object[] parameter = new Object[5];
									parameter[0] = "<font id=\"fntNewRequestStatusHighlight\">" + jobName + "</font> ";
									parameter[1] = "<font id=\"fntNewRequestStatusHighlight\">" + inputFile + "</font> ";
									parameter[2] = "<font id=\"fntNewRequestStatusHighlight\">" + userinfobean.getProperty("serverurl") + "</font> ";
									parameter[3] = "<font id=\"fntNewRequestStatusHighlight\">" + jobId + "</font> ";
								%>	
								<%=	RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "STATUS_JOB_SUBMISSION", parameter)%>
								</font>
							</td></tr>
						</table>
					</td></tr>
				</table>
		</td></tr>
	</table>
</form>
