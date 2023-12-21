<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		Render HTML control for one report parameter within <TR>
		
		Types of parameter
		1. HIDDEN PARAMETER
		2. NON HIDDEN PARAMETER
			a. controlCheckBox
			b. controlListAllowNew
			c. controlList
			d. controlRadioButton
			e. no control
				i.  adhoc
				ii. non-adhoc
					- password
					- non-password
						+ date
						+ normal
		
		For example it generates the following HTML code:
		
			<TR>
					<TD valign="top">
						default=option2
					</TD>
					<TD valign="top">
							<select name="parameters[0].value">
								<option value="option0">option0</option>
							</select>
					</TD>		
					<TD valign="top">			
					</TD>
					<TD>
						<input type="checkbox" name="parameters[1].promptParameter" value="True">
					</TD>
			</TR>

		
	Requires:
		/js/query.js
		parameteradhocmenu.jsp
		comstyle.jsp

	
	Submitted URL parameters:
		parameterName[index]
		parameterValue[index]
		
		If parameterDefinition.promptParameter != null it will also render
		prompt checkbox.
	
	Date Time is submitted using client locale short format, for example en_US:
		12/25/2002 00:00 AM		(see localemap.xml for DateTime.SHORT)
		1234567890 12345		# of charactesr
		
		They are concatenateed from parameterID0.date and parameterID0.time
		
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.schemas.*,
	java.text.SimpleDateFormat,
	java.util.Calendar,
	java.util.GregorianCalendar, 
	com.actuate.reportcast.utils.AcLocale,
	com.actuate.reportcast.utils.StaticFuncs,
	com.actuate.activeportal.utils.Parameter" %>


<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="oldGroup" class="java.lang.String" scope="request"/>
<jsp:useBean id="index" class="java.lang.String" scope="request"/>
<jsp:useBean id="parameterDefinition" 
	class="com.actuate.schemas.ParameterDefinition" scope="request"/>
<jsp:useBean id="parameterValue" class="com.actuate.schemas.ParameterValue" 
	scope="request"/>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>

<%@ page import="java.util.*"%>

<%
	String indexedProperty = "parameters["+index+"].";
	String controlName = indexedProperty+"name";	// parameters[0].name
	String controlValue = indexedProperty+"value";	// parameters[0].value
	String controlPrompt = indexedProperty+			// parameters[0].promptParameter
		"promptParameter";
	String controlId = "parameterID" + index;
	String defaultValue = parameterDefinition.getDefaultValue();
	com.actuate.reportcast.utils.AcLocale acLocale = 
		userinfobean.getAcLocale();
	Calendar calendar = new GregorianCalendar();

	int browserType = 1;		// 1 is NS4.7
	if (userinfobean.getUserAgent().isIE())
		browserType = 2;
	else if (userinfobean.getUserAgent().isNS6())
		browserType = 3;

	String alignmentString = "top";
%>


<html:hidden property="<%= controlName %>"/>


<%-- HIDDEN PARAMETER ---------------------------------------------------- --%>
<logic:equal name="parameterDefinition" property="isHidden"
	value="true">

	<html:hidden property="<%= controlValue %>" />
	
</logic:equal>

<%-- NON HIDDEN PARAMETER ------------------------------------------------ --%>
<logic:equal name="parameterDefinition" property="isHidden"
	value="false">


	<%	
		// DISPLAY GROUP NAME
		
		String group = parameterDefinition.getGroup();
		if (null == group) group = "";
		if (!group.equals(oldGroup)) {
			request.setAttribute("oldGroup",group);	%>
			<!-- Group -->
			<TR>
				<TD colspan="4">
					&nbsp;
				</TD>
			</TR>
			<TR style="padding-bottom: 2pt;">
				<TD nowrap colspan="4">
					<B><%= group %></B>
				</TD>
			</TR>				
		<% }	
	
	%>

	<%
		// Get Parameter display type if it should be displayed and if Required should be displayed
		
		String sControlType = null;
		if (parameterDefinition.getControlType() != null)
		{
			sControlType = parameterDefinition.getControlType().toString();
		}
		
		String sDataType = null;
		if (parameterDefinition.getDataType() != null)
		{
			sDataType = parameterDefinition.getDataType().toString();
		}
		
		String sColumnType = null;
		if (parameterDefinition.getColumnType() != null)
		{
			sColumnType = parameterDefinition.getColumnType().toString();
		}
		
		String sDefaultValue = parameterDefinition.getDefaultValue();
		
		boolean bIsAdHoc = parameterDefinition.getIsAdHoc().booleanValue();
		boolean bIsRequired = parameterDefinition.getIsRequired().booleanValue();
		
		String sDisplayType = Parameter.getDisplayTypeAndRequiredString(pageContext, sControlType, 
																sDataType, sColumnType, bIsAdHoc, 
																bIsRequired, sDefaultValue);
		if (userinfobean.getUserAgent().isNS4() && !bIsAdHoc) 
			alignmentString= "middle";
	%>

	<TR>
		<TD valign="<%= alignmentString %>">
			<%
				String displayName = parameterDefinition.getDisplayName();
				if ("".equals(displayName))
					displayName = Parameter.stripFullyQualifiedName(
						parameterDefinition.getName());
			%>
		<logic:present name="parameterDefinition" property="controlType">
			<logic:equal name="parameterDefinition" property="controlType"
					value="ControlListAllowNew">
				<DIV style="height:20pt;">
			</logic:equal>
		</logic:present>
			<%= displayName %>
		<logic:present name="parameterDefinition" property="controlType">
			<logic:equal name="parameterDefinition" property="controlType"
					value="ControlListAllowNew">
				</DIV>
			</logic:equal>
		</logic:present>
		</TD>

		<logic:present name="parameterDefinition" property="controlType">
			<logic:notEqual name="parameterDefinition" property="controlType"
				value="ControlListAllowNew">
				<TD valign="top">
			</logic:notEqual>
			<logic:equal name="parameterDefinition" property="controlType"
				value="ControlListAllowNew">

				<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
					<%-- NON NS4 --%>
						<TD valign="top">
				</logic:equal>
				<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
					<%-- NS4 --%>
						<TD width="80%" valign="top">
				</logic:equal>
			</logic:equal>

<%-- ControlCheckBox ----------------------------------------------------- --%>
	
				<logic:equal name="parameterDefinition" property="controlType"
					value="ControlCheckBox">
					<html:checkbox property="<%= controlValue %>" 
						styleId="<%= controlId %>" value="True"/>							
				</logic:equal>
	  		
<%-- ControlListAllowNew (Combo Box)  ------------------------------------------------- --%>
	
				<logic:equal name="parameterDefinition" property="controlType"
					value="ControlListAllowNew">
				
					<%
						String controlIdInput = controlId;
						String controlIdDropdown = controlId + "_Dropdown";
						String javaScriptDropdown = "javascript:updateInput(\'" + controlIdInput + "\', this)";
						String javaScriptInput = "javascript:updateDropdown(\'" + controlIdDropdown + "\', this)";
						String javaScriptDropdownUpdate = "javascript:updateDropdownBySelf(\'" + controlIdInput + "\', this)";

						String javaScriptDropdownNS4 = "javascript:updateInputNS4(this.form, \'" + controlValue + "\', this)";
						String javaScriptDropdownUpdateNS4 = "javascript:updateDropdownBySelfNS4(this.form, \'" + controlValue + "\', this)";
						String javaScriptInputNS4 = "javascript:updateDropdownNS4(this.form, \'" + controlIdDropdown + "\', this)";
						String styleInputBox = "parameterInputBox";
						String styleDropdown = "parameterDropdown";
						String inputBoxValue = parameterValue.getValue();
						if (browserType == 3)
						{
							styleInputBox = "parameterInputBoxNS6";
							styleDropdown = "parameterDropdownNS6";
						}							
					%>
										
					<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
						<%-- NON NS4 --%>
							<SELECT size="1" class="<%= styleDropdown %>" id="<%= controlIdDropdown %>" 
								onchange="<%= javaScriptDropdown %>" onfocus="<%= javaScriptDropdownUpdate %>">
								<logic:present name="parameterDefinition" property="selectValueList">
									<logic:iterate indexId="valueIndex"
										id="selectValue" name="parameterDefinition"
										property="selectValueList.string"
										type="java.lang.String">
										<% if (selectValue.indexOf(inputBoxValue) != -1) {%>
											<OPTION value="<%= selectValue %>" selected="selected"><%= selectValue %></OPTION>
										<% }else{ %>
											<OPTION value="<%= selectValue %>"><%= selectValue %></OPTION>
										<% } %>
									</logic:iterate>
								</logic:present>
							</SELECT>
							<INPUT type="text" name="<%= controlValue %>" value="<%= inputBoxValue %>"
								class="<%= styleInputBox %>" id="<%= controlIdInput %>"
									onblur="<%= javaScriptInput %>">
					</logic:equal>
					<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
						<%-- NS4 --%>
							<table>	
							<tr>
								<td width="25%">
									<INPUT type="text" size=10 value="<%= inputBoxValue %>" name="<%= controlValue %>" onblur="<%= javaScriptInputNS4 %>">
								</td>
								<td width="40%">or select from list:</td>
								<td width="35%" align="right">
									<select name="<%= controlIdDropdown %>" size="1" onchange="<%= javaScriptDropdownNS4 %>" 
											onfocus="<%= javaScriptDropdownUpdateNS4 %>">
										<logic:present name="parameterDefinition" property="selectValueList">
											<logic:iterate indexId="valueIndex"
												id="selectValue" name="parameterDefinition"
												property="selectValueList.string"
												type="java.lang.String">
												<% if (selectValue.indexOf(inputBoxValue) != -1) {%>
													<OPTION value="<%= selectValue %>" selected="selected"><%= selectValue %></OPTION>
												<% }else{ %>
													<OPTION value="<%= selectValue %>"><%= selectValue %></OPTION>
												<% } %>
											</logic:iterate>
										</logic:present>
									</select>
								</td>
							</tr>
						</table>
					</logic:equal>
						
				</logic:equal>
	  		
<%-- ControlList --------------------------------------------------------- --%>
	
				<logic:equal name="parameterDefinition" property="controlType"
					value="ControlList">
	
					<html:select property="<%= controlValue %>" size="1"
						styleClass="parameterInput" styleId="<%= controlId %>">
						<logic:equal name="parameterDefinition" property="defaultValue" value="">
							<html:option value=""/>
						</logic:equal>
						<logic:present name="parameterDefinition" property="selectValueList">
							<html:options name="parameterDefinition" property="selectValueList.string"/>
						</logic:present>
					</html:select>
				</logic:equal>
	  		
<%-- ControlRadioButton -------------------------------------------------- --%>
	
				<logic:equal name="parameterDefinition" property="controlType"
					value="ControlRadioButton">
	
					<logic:present name="parameterDefinition" property="selectValueList">
						<logic:iterate id="selectValue" name="parameterDefinition" 
							property="selectValueList.string"
							type="java.lang.String">
							<html:radio property="<%= controlValue %>" value="<%= selectValue %>"/> 
							<%= selectValue %><BR>
						</logic:iterate>
					</logic:present>
	
				</logic:equal>
	
			</TD>

		</logic:present>

		<logic:notPresent name="parameterDefinition" property="controlType">

			<TD nowrap>
				<logic:equal name="parameterDefinition" property="isAdHoc"
					value="true">				
<%-- Ad Hoc -------------------------------------------------------------- --%>
					<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
						<table width="100%"><tr><td>
					</logic:equal>	
					<html:text property="<%= controlValue %>" size="40"
								styleClass="parameterInput" styleId="<%= controlId %>"/>

					<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
							<input type="image" name="btnAdHoc<%= index %>"
									src="<html:rewrite page="/images/arrow_btn.gif"/>"
									onmousedown="javascript:enableClick(true);"
									onkeypress="javascript:enableClick(false, event);"
									onclick="javascript:activatePopup(this, '<%= controlId %>', null, ''); return false;" 
									onmouseout="javascript:deactivatePopup();" >
					</logic:equal>	

					<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
						</td><td>
							<A name="btnAdHoc<%= index %>"><input type="button" name="btnAdHoc<%= index %>" value="&nbsp>&nbsp"
									onmousedown="javascript:enableClick(true);"
									onmouseup="javascript:activatePopup(this, 'btnAdHoc<%= index %>', this.form, '<%= controlValue %>'); return false;" 
									onmouseout="javascript:deactivatePopup();" >
							</A>
						</td></tr></table>
					</logic:equal>	

				</logic:equal>
				<logic:equal name="parameterDefinition" property="isAdHoc"
					value="false">
					<logic:equal name="parameterDefinition" property="isPassword"
						value="true">
<%-- Password Text Box --------------------------------------------------- --%>
						<html:password property="<%= controlValue %>" size="40"
							styleClass="parameterInput" styleId="<%= controlId %>"/>
					</logic:equal>
					<logic:equal name="parameterDefinition" property="isPassword"
						value="false">
	
<%-- Date Time / Normal Input Text Box ----------------------------------- --%>
	
						<logic:equal name="parameterDefinition" property="dataType"
							value="<%= DataType.Date.toString() %>">
							
							<%
								int timeStyle = Parameter.parseDate(parameterValue.getValue(),calendar,acLocale);
								boolean isDateSet = calendar.isSet(Calendar.DATE);
								boolean isTimeSet = calendar.isSet(Calendar.HOUR);
								String dateValue = "";
								String timeValue = "";
								if (isDateSet)
									dateValue = acLocale.getDateInstance(AcLocale.SHORT).format(calendar.getTime());
								if (isTimeSet)	{
									SimpleDateFormat simpleDateFormat =
										(SimpleDateFormat) acLocale.getTimeInstance(AcLocale.LONG);
									simpleDateFormat.setDateFormatSymbols(acLocale.getDateFormatSymbols());
										timeValue = simpleDateFormat .format(calendar.getTime());
								}
							%>
								
							<input type="text" maxlength="12" style="width: 100pt;"
								value="<%= dateValue %>"
								id="<%= controlId %>.date"
								onFocus="updateDateTime(document.getElementById('<%= controlId %>.date'),
									document.getElementById('<%= controlId %>.time'),
									document.getElementById('<%= controlId %>'));"
								onChange="updateDateTime(document.getElementById('<%= controlId %>.date'),
									document.getElementById('<%= controlId %>.time'),
									document.getElementById('<%= controlId %>'));">

							<A	href="javascript:myvoid();" name="calOnceDate" style="text-decoration: none"
								onclick="javascript:
									clickLocalizedCalendar(event, document.getElementById('<%= controlId %>.date'));">
								<IMG src="<html:rewrite page="/images/calendar.gif"/>" border="0">
							</A>

							<input type="text" maxlength="12" size="20" style="width: 99pt;"
								value="<%= timeValue %>"
								id="<%= controlId %>.time"
								onchange="updateDateTime(document.getElementById('<%= controlId %>.date'),
									document.getElementById('<%= controlId %>.time'),
									document.getElementById('<%= controlId %>'));">
							<input type="hidden"
								name="<%= controlValue %>"
								id="<%= controlId %>"/>
							<SCRIPT>
								updateDateTime(document.getElementById('<%= controlId %>.date'),
									document.getElementById('<%= controlId %>.time'),
									document.getElementById('<%= controlId %>'));
							</SCRIPT>
						</logic:equal>

<%-- Non  Date = Normal Input Text Box ----------------------------------- --%>

						<logic:notEqual name="parameterDefinition" property="dataType"
							value="<%= DataType.Date.toString() %>">
			
							<html:text property="<%= controlValue %>" size="40"
								styleClass="parameterInput" styleId="<%= controlId %>"/>
			
						</logic:notEqual>
					</logic:equal>							
				</logic:equal>
					
			</TD>
			
		</logic:notPresent>

<%-- Display type and required string  -------------------------------------- --%>			
	
			<TD valign="<%= alignmentString %>" nowrap>
				&nbsp;&nbsp;
				<logic:equal name="parameterDefinition" property="dataType"
					value="<%= DataType.Date.toString() %>">
					(<%= acLocale.getTimePattern(AcLocale.LONG) %>)
				</logic:equal>
				<%= sDisplayType %>
			</TD>
  		
		
		<logic:present name="createQueryActionForm">
			<TD>
				<DIV align="right">
					<html:checkbox property="<%= controlPrompt %>"/>
				</DIV>
			</TD>
		</logic:present>
		
	</TR>

	
</logic:equal>



