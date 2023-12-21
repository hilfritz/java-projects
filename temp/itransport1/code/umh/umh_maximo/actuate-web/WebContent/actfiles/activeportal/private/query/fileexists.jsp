<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		the confirmation page
	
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
						<td colspan="2" align="center">
							<bean:message key="query.popup.label.alreadyexists"
								arg0="<%= StaticFuncs.fixUTF8(queryName) %>"/>
						</td>
					</tr>
					<tr>
						<td align="center">
							<html:button property="yes" styleClass="command"
								onclick="window.opener.document.forms[0].elements['queryOverwrite'].value='true';window.opener.document.forms[0].submit();window.close();">
								<bean:message key="query.popup.button.yes"/>
							</html:button>
						</td>
						<td align="center">
							<html:button property="no" styleClass="command"
								onclick="window.close()">
								<bean:message key="query.popup.button.no"/>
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