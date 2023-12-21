<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		the run(execute/submit) query confirmation page
	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.utils.StaticFuncs" %>



<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/actabpanel" prefix="actuate" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-template" prefix="template" %>



<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<logic:present parameter="queryName">

	<bean:parameter id="queryName" name="queryName"/>
	<bean:parameter id="jobId" name="jobId"/>
			
	<template:insert template="/private/templates/simpletemplate.jsp">
	
		<template:put name="title" direct="true">
			<%= StaticFuncs.fixUTF8(queryName) %>
		</template:put>
	
		<template:put name="bodyAttribute" direct="true">
			class="colorLightBG"
		</template:put>

		<template:put name="content" direct="true">
			<html:form action="/query/create" scope="request" method="post">
				<table align="center" cellspacing="0" border=0 height=100%>
					<tr>
						<td align="center">
							<bean:message key="query.popup.label.submitted"
								arg0="<%= StaticFuncs.fixUTF8(queryName) %>" arg1="<%= jobId %>"/>
						</td>
					</tr>
					<tr>
						<td align="center">
							<html:button property="close" styleClass="command"
								onclick="window.close()">
								<bean:message key="BTN_OK"/>
							</html:button>
						</td>
					</tr>
				</table>
			</html:form>
		</template:put>

	</template:insert>

</logic:present>

<logic:notPresent parameter="queryName">
	<SCRIPT>
		window.close();
	</SCRIPT>
</logic:notPresent>
