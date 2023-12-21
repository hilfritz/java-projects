<%--	
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	Displays the completed job list ( if filter enabled uses the filter )	
	
									
	Expected beans
	- listOfJobs	It is of type  com.actuate.schemas.JobProperties[]  // could be null
		
--%>

<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date,java.util.Properties,java.util.Vector, com.actuate.reportcast.utils.*" %>
<%@ page import="com.actuate.reportcast.dstruct.*, com.actuate.schemas.*" %>

<%-- Tag libraries include	 --%>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<%-- Expected JavaBeans:  --%>
<jsp:useBean id="userinfobean" 	class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session" />
<jsp:useBean id="generalFilterActionForm" class="com.actuate.activeportal.forms.AcGeneralFilterActionForm"			scope="request" />
<jsp:useBean id="cookieHandlerBean" class="com.actuate.activeportal.forms.AcGeneralFilterActionForm"			scope="request" />
<jsp:useBean id="AcBrowserSettings" class="com.actuate.reportcast.dstruct.JsprcBrowserSettings"					scope="session"/>

<%
	com.actuate.reportcast.utils.FileTypes fileTypeList = 
		(com.actuate.reportcast.utils.FileTypes)request.getAttribute("fileTypeList"); // OC4J requires this
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale();
	String openNewWindow = String.valueOf( AcBrowserSettings.openNewBrowserForViewing());
%>
<bean:size	id="jobCount" name="listOfJobs" />

<input type="hidden" name="subpage" value="_completed">
<%--  FILTER SECTION - DISPLAYS THE FILTERS, APPLY FILTER, CLEAR FILTER button. --%>
<logic:equal name="generalFilterActionForm" property="filterEnabled" value="true" >
	<table width="100%" border="0" cellspacing="0" cellpadding="8">
						
			<%-- FILTER SECTION: THIS ROW IN THE TABLE REPRESENTS THE FILTER COMPONENTS --%>
			<tr>
				<td width="100%" colspan="4" id="colorLightBG">
					<font id="fntFilterElements">
						<bean:message key="FLT_FILTER" />
					</font>
					
					<%-- TEXTFIELD: THE TEXTFIELD CONTAINING THE FILTER STRING --%>
					<html:text property="filter" size="20" />
					&nbsp;&nbsp;

					<%-- CHECKBOX: THE TEXTFIELD CONTAINING THE FILTER STRING --%>
					<html:checkbox property="cbSuccess" accesskey="o" value="true"/>
					<font id="fntFilterElements">
						<bean:message key="CB_SUCCEEDED"/>
					</font>
					
					<%-- CHECKBOX: THE TEXTFIELD CONTAINING THE FILTER STRING --%>
					<html:checkbox property="cbFail" accesskey="o" value="true"/>
					<font id="fntFilterElements">
						<bean:message key="CB_FAILED"/>
					</font>
					&nbsp;&nbsp;

					<%-- BUTTON: APPLY SUBMITS THE MAIN FORM --%>
					<input type="hidden" name="applyFilter"/>
					<html:submit property="" styleClass="fntFilterElements" 
						onclick="this.form.applyFilter.value = true">
						<bean:message key="BTN_APPLY"/>
					</html:submit>
	
					<%-- BUTTON: CLEAR RESETS UI ELEMENT STATES --%>
					<input type="hidden" name="resetFilter"/>
					<html:submit property="" styleClass="fntFilterElements"
						onclick="this.form.resetFilter.value = true">
						<bean:message key="BTN_RESET"/>
					</html:submit>	
										
				</td>
				
			</tr>
	</table>
</logic:equal>

<%-- SECTION DISPLAY JOB LIST - --%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" bgcolor="#ffffff">
	<tr>
		<td>
		
			<%--  JOB LIST CONTAINS JOBS; DISPLAY THE LIST --%>
			<logic:greaterThan name="jobCount" value="0" >	
				<%-- DISPLAY COL HEADER --%>
				<tr id="requestHeading">
					<td width="25%" colspan="2">
						<font id="fntRequestColTitle">
							<bean:message key="COLT_JOB_NAME" />
						</font>
					</td>
					<td width="40%">
						<font id="fntRequestColTitle">
							<bean:message key="COLT_DOCUMENT_NAME" />
						</font>
					</td>
					<td width="15%">
						<font id="fntRequestColTitle">
							<bean:message key="COLT_RESULT"/>
						</font>
					</td>
					<td width="15%">
						<font id="fntRequestColTitle">
							<bean:message key="COLT_COMPLETION_DATE" />
						</font>
					</td>
					<td width="5%">
						<font id="fntRequestColTitle">
							&nbsp;
						</font>
					</td>
				</tr>

				
				<%-- DISPLAY JOB PROPERTIES - ITERATE THE JOB LIST AND DISPLAY CONTENT --%>
				<%-- ITERATE THROUGH THE LIST OF 'COMPLETED' JOBS AND POPULATE THE PAGE --%>
				<logic:iterate id="jobProperty" type="com.actuate.schemas.JobProperties"
								indexId="index" name="listOfJobs">
					
					<%
					    com.actuate.reportcast.dstruct.FileType ftBean= fileTypeList.getFileTypeNotNull( StaticFuncs.getFileExtension( jobProperty.getRequestedOutputFileName() ) );
					    String sSmallIconURL = ftBean.isSmallIconURLDefined() ? ftBean.getSmallIconURL() : "/images/filetypes/" + ftBean.getDefaultSmallIconURL();
						if( jobProperty.getJobType() == JobType.PrintReport )
						{
							sSmallIconURL = "/images/printersicon.gif";
						}
												
						String commonParameter = "id=" + jobProperty.getActualOutputFileId();
						String viewDocumentURL = "javascript:struts_viewDocument('" + StaticFuncs.jsEncode(request.getContextPath()) + "','" 
											+ StaticFuncs.jsEncode(jobProperty.getActualOutputFileName()) + "','" + StaticFuncs.jsEncode( userinfobean.getServerurl()) + "','" 
											+ StaticFuncs.jsEncode(userinfobean.getVolume()) + "','" +  openNewWindow + "','" + jobProperty.getActualOutputFileId() + "');";
						String jobDetailURL = "/getjobdetails.do?jobId=" + jobProperty.getJobId();
					%>
					<tr>
						<td width="1%">
							<font id="fntRequestDetail">&nbsp;</font>
						</td>
						
						<td class="jobName" width="24%">
							<font id="fntRequestDetail">
								<bean:write name="jobProperty" property="jobName" /> 
							</font>
						</td>
													
						<td class="outputFilename" width="40%">
							<logic:equal name="jobProperty" property="jobType" value="<%=JobType.PrintReport.toString()%>" >
								<IMG SRC="<html:rewrite page="<%=sSmallIconURL%>" />" >
								<font id="fntDisabledLink">
									<bean:message key="MSG_NOT_APPLICABLE"/>
								</font>
							</logic:equal>
							<logic:notEqual name="jobProperty" property="jobType" value="<%=JobType.PrintReport.toString()%>" >
								<% if ( jobProperty.getState() == State.Succeeded && jobProperty.getActualOutputFileName().length() > 0 ) { %>
									<IMG SRC="<html:rewrite page="<%=sSmallIconURL%>" />" >  
									<html:link href="<%=viewDocumentURL%>" styleClass="lnkFilename">
										<%=StaticFuncs.stripFileExtension(StaticFuncs.stripFolderName(jobProperty.getActualOutputFileName(), "/")) %>
									</html:link>		
																
								<% } else { %>
									<IMG SRC="<html:rewrite page="<%=sSmallIconURL%>" />" > 
									<font id="fntRequestDetail">&nbsp;
										<%=StaticFuncs.stripFileExtension(StaticFuncs.stripFolderName(jobProperty.getRequestedOutputFileName(), "/")) %>					
									</font>
								<% } %>
							</logic:notEqual>
						</td>
												
						<td class="jobState" width="15%" nowrap>
							<%
								String jobStateStr = jobProperty.getState().toString();
								String sIcon = "/images/" + jobStateStr.toLowerCase() + ".gif";
								String sResource = "STATUS_" + jobStateStr.toUpperCase(); 
							%>
								
							<img src="<html:rewrite page="<%=sIcon%>" />" align="middle" border="0">
							<font id="fntRequestResult">
								&nbsp;<bean:message key="<%=sResource%>"/>&nbsp;
							</font>
						</td>
						
						<td class="FinishedDateTime" NOWRAP width="15%">
							<font id="fntRequestTime">
								<% if ( jobProperty.getState() == State.Failed || jobProperty.getState() == State.Succeeded ) { %>
									<%= ((SimpleDateFormat) acLocale.getDateTimeInstance(AcLocale.SHORT, AcLocale.SHORT)).format(
										StaticFuncs.adjustTimezone(jobProperty.getCompletionTime(),userinfobean.getTimezone()).getTime()
										) %>									
								<% } else { %>
									<bean:message key="MSG_NOT_APPLICABLE"/>
								<% } %>
							</font>
						</td>
													
						<td class="detail" align="center" valign="middle" width="5%" >
						  &nbsp;
						</td>
						
					</tr>		
					
					<%-- RENDER A THIN HORIZONTAL SEPARATOR BETWEEN JOB ENTRIES IN THE LIST --%>
					<tr><td colspan="6"><img src="<html:rewrite page="/images/horzline.gif" />" width="100%" height="1" border="0"></td></tr>
			
					<%--
						<logic:notEqual name="jobCount" value="<%=String.valueOf(( index.intValue() + 1 ))%>" >
						</logic:notEqual>
					--%>
					
				</logic:iterate>
			</logic:greaterThan>
			
			
			<%-- JOB LIST IS EMPTY - DISPLAY AN EMPTY RESULTSET MESSAGE IF REQUIRED --%>
			<logic:equal name="jobCount" value="0" >
				<tr>
					<td colspan="6" class="upperEdge">
						<font id="fntStatus">
							<br>&nbsp;
							
							There are no <b>completed</b> jobs.
							<br><br>
						</font>
					</td>
				</tr>
			</logic:equal>	
					
		</td>
	</tr>
</table>


<SCRIPT>
<!-- HELP LINK JAVASCRIPT ---------------------------------------------------->
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "ActiveRequests_completed_list", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
<!---------------------------------------------------------------------------->
</SCRIPT>
