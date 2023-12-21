<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		create actuate query page
	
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
		columnDefinitions	com.actuate.schemas.ColumnDefinition[]
		sortColumns			java.util.Vector of SortColumn
-------------------------------------------------------------------------- --%>
<jsp:useBean id="sortColumns"
	class="java.util.Vector" scope="request"/>
<bean:size id="columnDefinitionsCount" name="columnDefinitions"/>



<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<STYLE>
</STYLE>

<TABLE width="100%" height="450" cellspacing="0" cellpadding="0" valign="top"
	class="propertysheet2" >

	<TR valign="top">
	<TD>
	<TABLE border=0 cellspacing="10" cellpadding=0 width="100%" height="100%">

	<!-- Specify the sort order -->
	
	<TR>
		<TD><B><bean:message key="query.create.sort.label.instruction"/></B></TD>
	</TR>

	<logic:iterate id="sortColumn" indexId="index" 
		name="sortColumns">
		<TR>
			<TD>
				<html:select name="sortColumn" property="name"
				  	onchange="this.form.submit();"
				  	styleClass="htmlControlFullWidth">
						<html:option value=""/>
				  		<html:options collection="columnDefinitions"
							property="name" labelProperty="displayName"/>
				</html:select>
			</TD>
			<TD> 
				<html:select name="sortColumn" property="sortOrder"
					styleClass="htmlControl">
					<html:option value="ASC">
						<bean:message key="query.create.sort.option.ascending"/>
					</html:option>
					<html:option value="DES">
						<bean:message key="query.create.sort.option.descending"/>
					</html:option>
				</html:select>
			</TD>
		</TR>
	</logic:iterate>

	<logic:notEqual name="columnDefinitionsCount"
		value="<%= String.valueOf(sortColumns.size()) %>">

	<!-- ---Please pick a column--- only shown when there
		are other columns to choose from -->
	
	<TR>
		<TD>
			<html:select property="sortNewColumn" styleClass="htmlControlFullWidth"
				onchange="this.form.submit();">
					<html:option value=""/>
			  		<html:options collection="columnDefinitions"
						property="name" labelProperty="displayName"/>
			</html:select>		
		</TD>
		<TD valign="top"> 
			<html:select property="sortNewSortOrder"
				styleClass="htmlControl">
				<html:option value="ASC">
					<bean:message key="query.create.sort.option.ascending"/>
				</html:option>
				<html:option value="DES">
					<bean:message key="query.create.sort.option.descending"/>
				</html:option>
			</html:select>
	</TD></TR>

	</logic:notEqual>
	

	<TR height=100%><TD>&nbsp;</TD></TR> <!-- EMPTY SPACE -->

	<TR><TD>
		<logic:present name="createQueryActionForm">
			<html:checkbox property="sortPrompt"/>
			<bean:message key="query.create.sort.label.prompt"/>
		</logic:present>
	</TD></TR>

	<TR><TD colspan="2">
		<jsp:include page="buttons.jsp" flush="true"/>
	</TD></TR>

	</TABLE>
	</TD>
	</TR>

</TABLE>

<!-- HELP LINK JAVASCRIPT ---------------------------------------------------->
<SCRIPT language="javascript">
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Query_sorting", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
</SCRIPT>
<!---------------------------------------------------------------------------->