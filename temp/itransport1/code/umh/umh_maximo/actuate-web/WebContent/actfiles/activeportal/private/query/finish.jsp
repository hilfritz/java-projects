<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		create actuate query page
	
	Supported URL parameters:
		selectedTab, used by ui:tabPanel as selectedTabParameter	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.utils.StaticFuncs"%>

<% String popUpWindowName = StaticFuncs.jsEncode("BrowserWindow"+ request.getSession().getId()); %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<bean:size id="selectedColumnsCount" name="selectedColumns"/>




<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<STYLE>
	INPUT.textInput { width: 70%; }
</STYLE>

<SCRIPT>
// function used specific to this page
function browseFolder(workingFolder)
{				
	openPopupWindow('<%= request.getContextPath() %>/browsefile.do?workingFolder='+encode(
  		workingFolder),'<%=popUpWindowName%>',700,500,'status, scrollbars, resizable' );
}
function updateSelect(value)
{
	// THIS FUNCTION IS CALLED when "Ok" in folder browser window is clicked
	document.forms[0].queryLocation.value = value;
}
</SCRIPT>

<TABLE width="100%" height="450" cellspacing="0" cellpadding="0" valign="top"
	class="propertysheet2" >

	<TR valign="top">
	<TD>
	<TABLE cellspacing="10" cellpadding="0" width="100%" height="100%"><TR valign=top><TD>

	<TABLE border=0 cellspacing="0" cellpadding=0 width="100%" height="100%">
	
	<TR>
		<TD colspan="3">
			<B><bean:message key="query.create.finish.label.instruction"/></B>
		</TD>
	</TR>
	
	<TR height="10"><TD colspan="3">&nbsp;</TD></TR> <!-- EMPTY SPACE -->

	<TR>
		<TD width="15%">
			<bean:message key="query.create.finish.label.pageHeader"/>
		</TD>
		<TD width="85%" colspan="2">
			<html:text property="pageHeader" styleClass="textInput"/>
		</TD>
	</TR>

	<TR>
		<TD colspan="3">
			<HR size="1">
		</TD>
	</TR>

	<TR valign=top>
		<TD>
			<bean:message key="query.create.finish.label.outputFormat"/>
		</TD>
		<TD>
			<TABLE width=100% border=0 cellspacing=0 cellpadding=0>
				<TR>
					<TD width=30% nowrap valign="top">
						<html:radio property="format" value="DHTML"/>			
							<bean:message key="query.create.finish.label.format.DHTML"/><BR>
						<html:radio property="format" value="XLS"/>
							<bean:message key="query.create.finish.label.format.XLS"/><BR>
						<html:radio property="format" value="PDF"/>
							<bean:message key="query.create.finish.label.format.PDF"/><BR>
							
						<logic:equal name="userinfobean" property="eanalysisOptionEnabled" value="true">
							<html:radio property="format" value="EANALYSIS"/>			
								<bean:message key="query.create.finish.label.format.e.Analysis"/><BR>
						</logic:equal>						
					</TD>
					<TD valign="bottom" colspan="3">
						<DIV align="center">
							<html:submit property="run">
								&nbsp;&nbsp;<bean:message key="query.create.finish.button.run"/>&nbsp;&nbsp;
							</html:submit>
						</DIV>
					</TD>
					<TD width=25%>
					</TD>
				</TR>
			</TABLE>
		</TD>
		<TD width=50>
		&nbsp;
		</TD>
	</TR>

	<TR>
		<TD colspan="3">
			<html:checkbox property="formatPrompt"/>
			<bean:message key="query.create.finish.label.format.prompt"/>				
		</TD>
	</TR>

	<TR>
		<TD colspan="3">
			<HR size="1">
		</TD>
	</TR>

	<TR>
		<TD>
			<bean:message key="query.create.finish.label.queryName"/>
		</TD>
		<TD colspan="2">
			<html:text property="queryName" styleClass="textInput"/>
			<html:hidden property="queryOverwrite"/>
		</TD>
	</TR>

	<TR>
		<TD>
			<bean:message key="query.create.finish.label.queryLocation"/>
		</TD>
		<TD colspan="2">
			<html:text property="queryLocation" styleClass="textInput"/>
			<html:button property="browse" styleClass="command" 
				onclick="browseFolder(this.form.queryLocation.value);">
				<bean:message key="query.create.finish.button.browse"/>
			</html:button>
		</TD>
	</TR>

	<TR>
		<TD>
			<bean:message key="query.create.finish.label.description"/>
		</TD>
		<TD colspan="2">
			<html:text property="description" styleClass="textInput"/>
		</TD>
	</TR>

	<TR height="10"><TD colspan="3">&nbsp;</TD></TR> <!-- EMPTY SPACE -->

	<TR>
		<TD colspan="3">
			<DIV align=center>
				<html:submit property="save">
					<bean:message key="query.create.finish.button.saveQuery"/>
				</html:submit>
			</DIV>
		</TD>
	</TR>

	<TR height=100%><TD>&nbsp;</TD></TR> <!-- EMPTY SPACE -->

	<TR><TD colspan="3">
		<jsp:include page="buttons.jsp" flush="true"/>
	</TD></TR>

	</TD></TR></TABLE>

	</TABLE>
	</TD>
	</TR>

</TABLE>

<SCRIPT language="javascript">
<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Query_finish", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
<%-- --------------------------------------------------------------------- --%>
<logic:equal name="selectedColumnsCount" value="0">
	// disable run/save if no columns selected
	document.forms[0].run.disabled = true;
	document.forms[0].save.disabled = true;
</logic:equal>
</SCRIPT>
