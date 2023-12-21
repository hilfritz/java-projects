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


<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<bean:size id="selectedColumnsCount" name="selectedColumns"/>
<%
	String popUpWindowName = StaticFuncs.jsEncode("BrowserWindow" + String.valueOf(Math.abs(request.getSession().getId().hashCode())) ); 
%>




<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<SCRIPT language="javascript" src="<html:rewrite page="/js/query.js"/>">
</SCRIPT>
<SCRIPT>
// function used specific to this page
function setDocumentSave(form,documentSave)
{
	setControlDisabled(form.documentName,!documentSave.checked);
	setControlDisabled(form.documentVersionName,!documentSave.checked);
<logic:equal name="userinfobean" property="homeFolderSet" value="true">
	form.documentOutputLocation[0].disabled = !documentSave.checked;
</logic:equal>
	form.documentOutputLocation[1].disabled = !documentSave.checked;
	setControlDisabled(form.documentLocation,!documentSave.checked || form.documentOutputLocation[0].checked );
	form.documentVersioning[0].disabled = !documentSave.checked;
	form.documentVersioning[1].disabled = !documentSave.checked;
	form.browseFolderButton.disabled = !documentSave.checked || form.documentOutputLocation[0].checked;
	return false;
}
function browseFolder(workingFolder)
{				
	openPopupWindow('<%= request.getContextPath() %>/browsefile.do?workingFolder='+encode(
  		workingFolder),'<%=popUpWindowName%>',700,500,'status, scrollbars, resizable' );
}
function updateSelect(value)
{
	// THIS FUNCTION IS CALLED when "Ok" in folder browser window is clicked
	document.forms[0].documentLocation.value = value;
}
function onSubmitValidate()
{
	// well we don't validate now, just want to reenable control
	// so we don't lose the value
	document.forms[0].documentName.disabled = false;
	document.forms[0].documentVersionName.disabled = false;
	document.forms[0].documentOutputLocation[0].disabled = false;
	document.forms[0].documentOutputLocation[1].disabled = false;
	document.forms[0].documentLocation.disabled = false;
	document.forms[0].documentVersioning[0].disabled = false;
	document.forms[0].documentVersioning[1].disabled = false;
	return true;
}
</SCRIPT>


<TABLE width="100%" height="450" cellspacing="10" cellpadding="0" valign="top"
	class="propertysheet2" >

	<TR valign="top">
	<TD>
	<TABLE border=0 cellspacing="0" cellpadding=0 width="100%" height="100%">
	
	<TR>
		<TD colspan=4><B><bean:message key="query.run.finish.label.instruction"/>
			<logic:equal name="createQueryBean" property="submitQuery"
				value="false">
				<logic:equal name="createQueryBean" property="promptOutputFormat"
					 value="false">
					 (<bean:write name="createQueryBean" property="query.outputFormat"/>)
				</logic:equal>
			</logic:equal><BR>
		</B></TD>
	</TR>

	<logic:equal name="createQueryBean" property="submitQuery"
		value="false">
		<logic:equal name="createQueryBean" property="promptOutputFormat"
			 value="true">
			<TR height="10"><TD colspan=4></TD></TR> <!-- EMPTY SPACE --> 
			<TR>
				<TD colspan="2" valign="top">
					<bean:message key="query.create.finish.label.outputFormat"/>
				</TD>
				<TD colspan="2" valign="top">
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
					
					<BR>
				</TD>						
			</TR>
			<TR>
				<TD colspan="4">
					<HR>
				</TD>
			</TR>			
		</logic:equal>
	</logic:equal>

	<logic:equal name="createQueryBean" property="submitQuery"
		value="false">
		<TR>
			<TD class="space"><html:checkbox property="documentSave"
				onclick="setDocumentSave(this.form,this)"/></TD>
			<TD colspan="3">
				<bean:message key="CB_SAVE_IN_SERVER"/>
			</TD>
		</TR>
	</logic:equal>
	
	<TR>
		<TD class="space">&nbsp;</TD>
		<TD>
			<bean:message key="LBL_DOCUMENT_NAME"/>
		</TD>
		<TD colspan="2">
			<html:text property="documentName" styleClass="htmlControlFullWidth"/>
		</TD>
	</TR>

	<TR>
		<TD class="space">&nbsp;</TD>
		<TD>
			<bean:message key="LBL_VERSION_NAME"/>
		</TD>
		<TD colspan="2">
			<html:text property="documentVersionName" styleClass="htmlControlFullWidth"/>
		</TD>
	</TR>

	<TR height="10"><TD colspan=4></TD></TR> <!-- EMPTY SPACE --> 

	<TR>
		<TD class="space">&nbsp;</TD>
		<TD>
			<bean:message key="MSGT_OUTPUT_LOCATION"/>
		</TD>
		<TD colspan="2">
			<html:radio property="documentOutputLocation" value="personal" onclick="setControlDisabled(this.form.documentLocation,true);					this.form.browseFolderButton.disabled = true;" />
			<bean:message key="CB_PERSONAL_FOLDER"/>
		</TD>
	</TR>

	<TR>
		<TD colspan="2" class="space">&nbsp;</TD>
		<TD>
			<html:radio property="documentOutputLocation" value="other" onclick="setControlDisabled(this.form.documentLocation,false); this.form.browseFolderButton.disabled = false;" />
			<bean:message key="CB_ABSOLUTE_FOLDER"/>
		</TD>
		<TD nowrap>
			<html:text property="documentLocation" style="width: 216"/>
			<html:button property="browseFolderButton" styleClass="command" 
				onclick="browseFolder(this.form.documentLocation.value);">
				<bean:message key="query.create.finish.button.browse"/>
			</html:button>
		</TD>
	</TR>
	
	<TR>
		<TD class="space">&nbsp;</TD>
		<TD>
			<bean:message key="MSGT_IF_EXISTS"/>
		</TD>
		<TD>
			<html:radio property="documentVersioning" value="create"/>
				<bean:message key="LBL_CREATE_NEW_VERSION"/>
		</TD>
		<TD>&nbsp;</TD>
	</TR>

	<TR>
		<TD colspan="2" class="space">&nbsp;</TD>
		<TD>
			<html:radio property="documentVersioning" value="replace"/>
				<bean:message key="LBL_REPLACE_LATEST_VERSION"/>
		</TD>
		<TD>&nbsp;</TD>
	</TR>

	<TR height="10"><TD colspan=4></TD></TR> <!-- EMPTY SPACE --> 

	<TR>
		<TD colspan="4">
			<DIV align=center>
				<html:submit property="executeQuery" styleClass="command">
					<logic:equal name="createQueryBean" property="submitQuery" value="true">
						<bean:message key="BTN_SUBMIT_REQUEST"/>
					</logic:equal>
					<logic:equal name="createQueryBean" property="submitQuery" value="false">
						<bean:message key="query.create.finish.button.run"/>
					</logic:equal>
				</html:submit>				
			</DIV>
		</TD>
	</TR>
	

	</TD>
	</TR>
	</TABLE>

	</TD></TR>

	<TR height=100% valign="bottom"><TD>
		<jsp:include page="buttons.jsp" flush="true"/>
	</TD></TR>

</TABLE>

<SCRIPT language="javascript">

<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Query_runfinish", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
<%-- --------------------------------------------------------------------- --%>

<logic:equal name="createQueryBean" property="submitQuery"
	value="false">
	// enable/disable saving fields
	setDocumentSave(document.forms[0], document.forms[0].documentSave);
</logic:equal>

<logic:equal name="selectedColumnsCount" value="0">
	// disable run/submit if no columns selected
	setControlDisabled(document.forms[0].executeQuery,true);
</logic:equal>

<logic:equal name="userinfobean" property="homeFolderSet" value="false">
	setControlDisabled2(document.forms[0].documentOutputLocation[0],true);
</logic:equal>

</SCRIPT>
