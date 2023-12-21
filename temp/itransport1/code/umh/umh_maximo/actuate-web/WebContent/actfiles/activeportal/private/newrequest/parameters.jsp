<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	
	Description:
		create actuate query page
	
	Supported URL parameters:
		selectedTab, used by ui:tabPanel as selectedTabParameter	
-------------------------------------------------------------------------- --%>
<%@ page import="com.actuate.schemas.*,
	com.actuate.activeportal.forms.AcSubmitJobActionForm" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>

<logic:notPresent name="AcSubmitJobActionForm" property="parameterDefinitions">
<table width="100%" border="0" cellspacing="0" cellpadding="0"
	class="propertysheet" bgcolor="#efebde">
	<tr>
		<td valign="top">
			<table width="100%" cellspacing="3" cellpadding="3">
				<tr>
					<td colspan="3">
						&nbsp;
						<font id="fntParameter">
							<bean:message key="MSG_NO_PARAMS"/>
						</font>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</logic:notPresent>

<logic:present name="AcSubmitJobActionForm" property="parameterDefinitions">
<%@ include file="/private/query/combostyle.jsp"%>

<table width="100%" border="0" cellspacing="0" cellpadding="2" class="propertysheet" bgcolor="#efebde">
<tr><td>
	<table border="0" cellspacing="0" cellpadding="2" bgcolor="#efebde">
		<tr>
			<td colspan="4">
				&nbsp;
			</td>
		</tr>
		<%
			AcSubmitJobActionForm form = (AcSubmitJobActionForm)
				session.getAttribute("AcSubmitJobActionForm");
			if (null != form) {
				ParameterDefinition [] parameterDefinitions = 
					form.getParameterDefinitions();
				ParameterValue [] parameterValues =
					form.getParameters();
					if ((null != parameterDefinitions) && (null != parameterValues))
						for (int i=0;i<parameterDefinitions.length;i++) {
							ParameterValue parameterValue = parameterValues[i];
							if (null != parameterValue) {
								request.setAttribute("index",String.valueOf(i));
								request.setAttribute("parameterDefinition",parameterDefinitions[i]);
								request.setAttribute("parameterValue",parameterValue);
		%>
								<jsp:include page="/private/query/parameter.jsp" flush="true"/>
		<%	
							}
						}
			}
		%>
		<tr>
			<td colspan="4">
				&nbsp;
			</td>
		</tr>
	</table>
</td></tr>
</table>
</logic:present>

