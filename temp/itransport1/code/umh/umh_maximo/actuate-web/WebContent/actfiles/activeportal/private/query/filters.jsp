<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		create actuate query page
	
	Supported URL parameters:
		
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.schemas.*,
	com.actuate.activeportal.forms.QueryActionForm" %>


	
<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
		parameterDefinitions	com.actuate.schemas.ParameterDefinition[]
		queryForm				QueryActionForm
-------------------------------------------------------------------------- --%>
<jsp:useBean id="createQueryBean" class="com.actuate.activeportal.beans.CreateQueryBean"
	scope="session"/>
<bean:define id="queryFilters" name="queryForm" property="filters"/>

<%
	boolean filtersNameDisabled = request.getAttribute("createQueryActionForm")==null;
	boolean createQueryActionFormExist =
		null != request.getAttribute("createQueryActionForm");
%>


<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<%@ include file="combostyle.jsp"%>


<%-- --------------------------------------------------------------------------
	HTML PARAMETERS & FILTERS
-------------------------------------------------------------------------- --%>
<TABLE width="100%" height="450" cellspacing="0" cellpadding="0" valign="top"
	class="propertysheet2" >

	<TR valign="top">
	<TD>
	<TABLE border="0" cellspacing="10" cellpadding=0 width="100%" height="100%">
	
	<%-- Enter values for the predefined filters and custom filters --%>
	
	<TR>
		<TD valign="top" colspan=2><B><bean:message key="query.create.filters.label.instruction"/></B></TD>
		<TD>
			<DIV align="right">
			<TABLE width="60" cellspacing="0" cellpadding="0" border="0">
				<TR>
					<TD>
			<logic:present name="createQueryActionForm">
				<DIV align="right">
					<bean:message key="query.create.filters.label.filterPrompt"/>
				</DIV>
			</logic:present>
					</TD>
				</TR>
			</TABLE>
			</DIV>
		</TD>
	</TR>

<%-- logic:greaterThan name="parameterCount" value="0" because of JSP 1.1 flush
	bug in WebSphere 4.0.x --%>
<%
	if (0 < createQueryBean.getVisibleParameterCount()) {
%>
	<%-- Predefined Filters (Parameters) --%>
	<%
		if (0 < createQueryBean.getVisiblePromptParameterCount()
			|| createQueryActionFormExist) {
	%>
		<TR>
			<TD colspan=4 nowrap>
				<IMG SRC="<html:rewrite page="/images/horzline.gif"/>" 
					width=10 height=1 align=middle valign=middle/>
				<bean:message key="query.create.filters.label.parameters"/>
				<IMG SRC="<html:rewrite page="/images/horzline.gif"/>" 
					width=100% height=1 align=middle valign=middle/>
			</TD>
		</TR>	
	
	<%
		}
	%>
	<TR>
		<TD colspan="3">
			<TABLE border="0" cellspacing="8" cellpadding="0" width="100%">
	<%
			ParameterDefinition [] parameterDefinitions = (ParameterDefinition [])
				request.getAttribute("parameterDefinitions");
			QueryActionForm form = (QueryActionForm)
				request.getAttribute("queryForm");
			ParameterValue [] parameterValues =
				form.getParameters();
			if ((null != parameterDefinitions) && (null != parameterValues))
				{
					for (int i=0;i<parameterDefinitions.length;i++) {
						ParameterValue parameterValue = parameterValues[i];
						if (null != parameterValue) {
							request.setAttribute("index",String.valueOf(i));
							request.setAttribute("parameterDefinition",parameterDefinitions[i]);
							request.setAttribute("parameterValue",parameterValue);
							if (createQueryActionFormExist || 
									(parameterValue.getPromptParameter() == Boolean.TRUE)) {
	%>
								<jsp:include page="/private/query/parameter.jsp" flush="true"/>
	<%
							}
						}
					}
				}
	%>
			</TABLE>
		</TD>
	</TR>

<%
	}
%>
<%-- /logic:greaterThan --%>

	<%-- Custom Filters --%>
	<logic:present name="customFiltersAvailable">

		<TR>
			<TD colspan=3 nowrap>
				<A name="filter">
				<IMG SRC="<html:rewrite page="/images/horzline.gif"/>" width=10 height=1 align=middle valign=middle/>
				<bean:message key="query.create.filters.label.filters"/>
				<IMG SRC="<html:rewrite page="/images/horzline.gif"/>" width=100% height=1 align=middle valign=middle/>
			</TD>
		</TR>	

		<TR valign=top>
			<TD colspan=3>
				<TABLE width=100% cellspacing="8" cellpadding=0 border=0>
					<logic:iterate id="filterCriteria" indexId="index"
						type="com.actuate.schemas.FilterCriteria"
						name="queryForm" property="filters">
						<% 
							boolean hideIt = !filterCriteria.isPromptFilterCriteria()
								&& (null == request.getAttribute("createQueryActionForm"));
							if (!hideIt)
							{
						 	%>
								<TR>
									<% 
										String filtersName = "filters["+index+"].name";
										String filtersOperation = "filters["+index+"].operation";
										String filtersValue = "filters["+index+"].value";
										String filtersPrompt = "filters["+index+"].promptFilterCriteria";
									%>
									<TD nowrap width="50%">
										<html:select name="queryForm" property="<%= filtersName %>"
										  	onchange="this.form.submit()"
											styleClass="htmlControlFullWidth"
											disabled="<%= filtersNameDisabled %>">
											<html:option value=""/>
									  		<html:options collection="columnFilters"
												property="name" labelProperty="displayName"/>
										</html:select>			
									</TD>
									<TD nowrap width=50>
										<%
											String [][] filterOperators = (String [][])request.getAttribute("com.actuate.query.filterOperators");
											pageContext.setAttribute("filterOperators",filterOperators[index.intValue()]);
										%>
										<html:select name="queryForm" property="<%= filtersOperation %>"
											onchange="this.form.submit()"
											styleClass="htmlControlFullWidth">
											<html:options name="filterOperators"/>
										</html:select>
									</TD>
									<TD nowrap width="50%">
										<html:text name="queryForm" property="<%= filtersValue %>" 
											styleClass="htmlControlFullWidth"/>
									</TD>
									<TD nowrap width=50>
										<DIV align="right">
											<logic:equal name="queryForm" property="hidePrompt" 
												value="false">
												<html:checkbox name="queryForm" property="<%= filtersPrompt %>"
													onclick="this.form.submit()"
													/>
											</logic:equal>
										</DIV>
									</TD>
								</TR>					 	
							<%
							}
						%>
					</logic:iterate>


					<%-- ---Please pick a column--- --%>
					<logic:present name="createQueryActionForm">
			
						<TR>
							<TD nowrap width="50%">
								<html:select property="filterNewColumn" 
									styleClass="htmlControlFullWidth"
								  	onchange="this.form.submit()">
										<html:option value=""/>
								  		<html:options collection="columnFilters"
											property="name" labelProperty="displayName"/>
								</html:select>
							</TD>							
							<TD nowrap width=50>
								<html:select property="filterNewOperator" styleClass="htmlControlFullWidth">
									<html:option value="="/>
									<html:option value="<"/>
									<html:option value="<="/>
									<html:option value=">"/>
									<html:option value=">="/>
									<html:option value="LIKE"/>
								</html:select>
							</TD>
							<TD nowrap width="50%">
								<html:text property="filterNewValue"
									styleClass="htmlControlFullWidth"/>
							</TD>
							<TD nowrap width=50>
								<DIV align="right">
									<html:checkbox property="filterNewPrompt"/>
								</DIV>
							</TD>
						</TR>
	
					</logic:present>

				</TABLE>
			</TD>
		</TR>	

	</logic:present>


	<TR height=100%><TD colspan=4>&nbsp;</TD></TR> <!-- EMPTY SPACE -->

	<TR><TD colspan="3">
		<jsp:include page="buttons.jsp" flush="true"/>
	</TD></TR>
	
	</TABLE>
	</TD>
	</TR>

</TABLE>

<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
<SCRIPT language="javascript">
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Query_filters", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");

	<logic:present parameter="filterNewColumn">
	// when adding a new filter this will scroll the browser
	// so that the --filter-- label is not the top
	function goHash()
	{
		location.hash = 'filter';
	}
	document.body.onload = goHash;
	</logic:present>

</SCRIPT>
<%-- --------------------------------------------------------------------- --%>