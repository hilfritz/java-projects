<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	This page represents the main JSP ReportCast entry page.
	It provides an interface to login by specifying properties
	such as the User Authentication Credentials, TimeZone and
	the Locale.

	PARAMETERS :
	userID = The username as specified in the login page or returned by the security manager
	volume = The volume name to which the user is connected to
	authID = An authentication ID that is internally obtained
	serverURL = <string>
	locale = <string>
	timezone = <string>
	targetPage =

	
--%>
<%@ page contentType="text/html; charset=utf-8" %>

<%@ page import="org.apache.struts.util.RequestUtils,
				 org.apache.struts.action.Action,
				 com.actuate.reportcast.utils.StaticFuncs,
				 javax.servlet.jsp.*" %>
	

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-template" prefix="template" %>

<script language="javascript">
alert("Your session has timed out.");
window.close();
</script>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<%
	String pageTitle = RequestUtils.message( pageContext,
											 Action.MESSAGES_KEY,
	                                         Action.LOCALE_KEY, 
	                                       	 "TBAR_LOGIN",
	                                       	 null );
%>

<template:insert template="/private/templates/simpletemplate.jsp">

	<template:put name="title" direct="true">
		<bean:message key="MSGT_BROWSER" arg0="<%= pageTitle %>"/>
	</template:put>

	<template:put name="banner" content="/private/login_banner.jsp" />

	<template:put name="bodyAttribute" direct="true">
		bgColor="#ffffff" background="<html:rewrite page="/images/background.gif"/>"
	</template:put>
	<template:put name="content" direct="true">

		<table border="0" cellspacing="0" cellpadding="0" width="100%" align="center">
			<tr>
				<td align="center">
					<br>
					<table border="0">
						<tr>
							<td width="50%">
								&nbsp;
							</td>
							<td>
								<%-- LOGIN FORM --%>
								
								<html:form action="/login" 
										name="AcLoginForm"
										type="com.actuate.activeportal.forms.AcLoginForm" 
										scope="request">
										
										<table border="0" cellspacing="3" cellpadding="3" style="WIDTH: 240pt">
												<tr>
													<td colspan="2" nowrap>
														<br>
														<br>
														<p align="left">
															<font id="fntLoginMessage">
																<logic:equal name="AcLoginForm" property="logout" value="true" >
																	<bean:message key="MSG_LOGOUT" />
																</logic:equal>
															</font>
														</p>
													</td>
												</tr>
												<tr>
													<td nowrap>
														<font id="fntLoginText">
															<bean:message key="LBL_VOLUME" />
														</font>
													</td>
													<td width="100%">

														<logic:notPresent name="VolumeList" >
															<font id="fntLoginMessage">
																<bean:message key="ERRMSG_FAILED_VOLUME_NAMES" />
															</font>
														</logic:notPresent>
														
														<logic:present name="VolumeList" >												
															<html:select property="volume" styleClass="loginField">
																	<html:options name="VolumeList" />
															</html:select>
														</logic:present>
														
													</td>
												</tr>
												<tr>
													<td nowrap>
														<font id="fntLoginText">
															<bean:message key="LBL_USERID" />
														</font>
													</td>
													<td width="100%">
														<html:text property="userid" styleClass="loginField" />												
													</td>
												</tr>
												<tr>
													<td nowrap>
														<font id="fntLoginText">
															<bean:message key="LBL_PWD" />		
														</font>
													</td>
													<td width="100%">
														<html:password property="password" styleClass="loginField" />
													</td>
												</tr>
												<tr>
													<td nowrap>
														<font id="fntLoginText">
															<bean:message key="LBL_LANGUAGE" />
														</font>
													</td>
													<td width="100%">														
														<html:select property="locale" styleClass="loginField"
															onchange="this.form.loginpostback.value = 'false'; this.form.submit();">
															<html:options collection="com.actuate.locales"
																property="ID"
																labelProperty="displayName" />
														</html:select>
													</td>
												</tr>
												<tr>
													<td nowrap>
														<font id="fntLoginText">
															<bean:message key="LBL_TIMEZONE" />	
														</font>
													</td>
													<td width="100%">
															
														<html:select property="timezone" styleClass="loginField">
															<html:options collection="com.actuate.timezones"
																property="ID"
																labelProperty="name" />
														</html:select>
													</td>
												</tr>
												<tr>
													<td colspan="2" nowrap>
														<br>
														<font id="fntLoginText">
															<html:submit property="login"
																onclick="this.form.loginpostback.value = 'true';">
																&nbsp;&nbsp;<bean:message key="BTN_LOGIN"/>&nbsp;&nbsp;
															</html:submit>
														</font>
													</td>
												</tr>
										</table>
										<html:hidden property="loginpostback"/>
										<html:hidden property="serverurl"/>
										<html:hidden property="targetpage"/>													
								</html:form>
								
								<%-- end of login form --%>							
									
							</td>

							<td width="50%">
								&nbsp;
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr> 
				<td height="100%">&nbsp;</td>
			</tr>
		</table>
	
	</template:put>

</template:insert>



<jsp:include page="/private/common/errors/error.jsp" flush="true"/>

