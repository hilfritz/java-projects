<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:
		the small included jsp page, it's the buttons in the bottom
	
	Supported URL parameters:
		
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>




<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="queryForm" class="com.actuate.activeportal.forms.QueryActionForm"
	scope="request"/>
<bean:define id="firstTab" name="createQueryBean" property="displayedTabs[0]"/>
<bean:size id="selectedColumnsCount" name="selectedColumns"/>

<%
	String currentTab = queryForm.getLoadTab();
	boolean backDisabled = firstTab.equals(currentTab);
	boolean nextDisabled = "finish".equals(currentTab) || "run.finish".equals(currentTab);
	boolean createQuery = Boolean.FALSE == queryForm.getHidePrompt();
	boolean previewDisabled = 0 == selectedColumnsCount.intValue();
%>



<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<HR size="1">
<TABLE border="0" width="100%" cellspacing="0" cellpadding="0">
	<TR>
		<TD width=100>
			<% if (!nextDisabled && createQuery) { %>	
				<html:submit property="preview" styleClass="command" disabled="<%= previewDisabled %>">
					<bean:message key="query.create.button.preview"/>
				</html:submit>
			<% } %>
		</TD>
		<TD>&nbsp;</TD>
		<TD width=100>
			<% if (!nextDisabled) { %>				
				<DIV align=right>
					<html:button property="cancel" styleClass="command"
						onclick="window.close()">
						<bean:message key="query.create.button.cancel"/>
					</html:button>
				</DIV>
			<% } %>
		</TD>
		<TD width=120>
			<DIV align=right>
				<html:submit property="back" styleClass="command" disabled="<%= backDisabled %>">
					<bean:message key="query.create.button.back" />
				</html:submit>
			</DIV>
		</TD>
		<TD width=8></TD>
		<TD width=120>
				<html:submit property="next" styleClass="command" disabled="<%= nextDisabled %>">
					<bean:message key="query.create.button.next"/>
				</html:submit>
		</TD>
		<TD align=right width=100>
			<% if (!nextDisabled) { %>
				<DIV align=right>						
					<html:submit property="finish" styleClass="command">
						<bean:message key="query.create.button.finish"/>
					</html:submit>
				</DIV>
			<% } %>
			<% if (nextDisabled) { %>
				<DIV align=right>
					<html:submit property="close" styleClass="command"
						onclick="window.close()">
						<bean:message key="BTN_CLOSE"/>
					</html:submit>
				</DIV>
			<% } %>
		</TD>
	</TR>
</TABLE>
