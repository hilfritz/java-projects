<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		create actuate query page &
		run actuate query page &
		schedule actuate query page
	
	Supported URL parameters:
		selectedTab, used by ui:tabPanel as selectedTabParameter	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>




<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="availableColumns" 
	class="java.util.Vector" scope="request"/>
<jsp:useBean id="selectedColumns" 
	class="java.util.Vector" scope="request"/>

<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<SCRIPT language=javascript src="<html:rewrite page="/js/htmlselect.js"/>">
</SCRIPT>

<SCRIPT>
var MSG_NOCOLUMNS = "<bean:message key="query.create.content.popup.nocolumn"/>";

// function used specific to this page

function onSubmitValidate()
{
	selectedColumnControl = document.forms[0].selectedColumn;
	if (selectedColumnControl.options.length == 0) {
		return confirm(MSG_NOCOLUMNS);
	}
	return true;
}

function updateContentColumns(form)
{
	form.availableColumns.value = makeList(form.availableColumn);
	form.selectedColumns.value = makeList(form.selectedColumn);
	if(typeof(form.preview) != "undefined")
	{
		form.preview.disabled = form.selectedColumns.value=="";
	}
}

// source & target are <SELECT 
function moveSelection(source,target)
{
	var targetLength = target.options.length;
	moveSelectedOptions(source,target);
	updateContentColumns(source.form);
	// highlight/select newly moved options
	for (i=0;i<target.options.length;i++)
		target.options[i].selected = i>=targetLength;	
}

function selectAll(selectControl)
{
	for (i=0;i<selectControl.options.length;i++)
		selectControl.options[i].selected = true;
}

</SCRIPT>



<html:hidden property="availableColumns"/>
<html:hidden property="selectedColumns"/>

<TABLE width="100%" height="450" cellspacing="0" cellpadding="0" valign="top"
	class="propertysheet2" >

	<TR valign="top">
	<TD>
	<TABLE border=0 cellspacing="10" cellpadding=0 width="100%" height="100%">

	<%-- Choose the fields to include to your query --%>

	<TR>
		<TD><B><bean:message key="query.create.content.label.instruction"/></B></TD>
	</TR>

	<TR height=100%>
		<TD valign=top>
			<TABLE width=100% height=100% cellspacing=0 cellpadding=0 border="0">
				<TR>
					<TD>
						<bean:message key="query.create.content.label.availableColumns"/><BR>
						<html:select property="availableColumn" size="10" styleClass="columns"
							ondblclick="this.form.Add.click();"
							multiple="true">
							<html:options collection="availableColumns"
								 property="name" labelProperty="displayName" />
						</html:select>
					</TD>

					<TD width="60" align=center>
						<STYLE>
							.buttonArrow { width: 25; }
						</STYLE>
						<TABLE cellspacing="0" cellpadding="0"><TR><TD>
							<INPUT type="button" class="buttonArrow" value=">>" 
							onclick="selectAll(this.form.availableColumn);
								moveSelection(this.form.availableColumn,this.form.selectedColumn);">
						</TD></TR><TR><TD>
							<INPUT type="button" class="buttonArrow" value="&nbsp;>&nbsp;"
							name="Add"
							onclick="moveSelection(this.form.availableColumn,this.form.selectedColumn);">
						</TD></TR><TR><TD>
							<INPUT type="button" class="buttonArrow" value="&nbsp;<&nbsp;"
							name="Remove"
							onclick="moveSelection(this.form.selectedColumn,this.form.availableColumn);">
						</TD></TR><TR><TD>
							<INPUT type="button" class="buttonArrow" value="<<"
							onclick="selectAll(this.form.selectedColumn);
								moveSelection(this.form.selectedColumn,this.form.availableColumn);">
						</TD></TR></TABLE>
					</TD>
					<TD>
						<bean:message key="query.create.content.label.selectedColumns"/><BR>
						<html:select property="selectedColumn" size="10" styleClass="columns"
							ondblclick="this.form.Remove.click()"
							multiple="true">
							<html:options collection="selectedColumns"
								 property="name" labelProperty="displayName" />
						</html:select>
					</TD>
					<TD width="60" align="center">
						<TABLE cellspacing="0" cellpadding="0"><TR><TD>
							<A href="javascript:orderOption(0,document.forms[0].selectedColumn); 
								updateContentColumns(document.forms[0]);" style="text-decoration: none">
								<img src="<html:rewrite page="/images/up.gif"/>" border=0 alt="Up"></a>
						</TD></TR><TR><TD>
							<A href="javascript:orderOption(1,document.forms[0].selectedColumn); 
								updateContentColumns(document.forms[0]);" style="text-decoration: none">
								<img src="<html:rewrite page="/images/dn.gif"/>" border=0 alt="Down"></a>
						</TD></TR></TABLE>
					</TD>
				</TR>
			</TABLE>
		</TD>
	</TR>

	<TR height=100%><TD>&nbsp;</TD></TR> <%-- EMPTY SPACE --%>

	<TR><TD>
		<logic:present name="createQueryActionForm">
			<html:checkbox property="contentPrompt"/>
			<bean:message key="query.create.content.label.prompt"/>
		</logic:present>
	</TD></TR>

	<TR><TD>
		<jsp:include page="buttons.jsp" flush="true"/>
	</TD></TR>

	</TABLE>
	</TD>
	</TR>
	
</TABLE>


<SCRIPT>
	updateContentColumns(document.forms[0]);
	document.forms[0].selectedColumn.focus();	
	document.forms[0].selectedColumn.selectedIndex = 0;	
	document.forms[0].availableColumn.selectedIndex = 0;	
<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Query_content", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
</SCRIPT>
