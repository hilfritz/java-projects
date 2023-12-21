<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Description:	Displays the job/job notice details.
					Section 0 - Displays the command buttons.
					Section 1 - Displays job/job notice details
					Section 2 - Display the Report Execuatable details
					Section 3 - Displays the Report Document details
					Section 4 - Displays the Report Execution Status
					Section 5 - Displays the Report Parameters ( Only for Scheduled, Pending, Running Jobs.)
	
	Expected java beans:
					userinfobean 	- contains session data
					fileTypeList 	- list of fileTypes available on the volume
					jobAttributes 	- details of the job, report executable
					jobInputDetail  - Input detail
					jobSchedules	- details of the job schedule. Its also contains the list of jobSchedule
					listOfSchedules	- list of jobScheduleDetail, type = "com.actuate.schemas.JobScheduleDetail[]"
					scheduleString	- String generated from the listOfSchedules
					status			- String containg the job executation status
					listOfGroupNames- List of parameter group names 
					listOfParameterGroups - List of parameter groups, each group element contains list of parameters
	
-------------------------------------------------------------------------- --%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="java.util.Date,java.util.Properties,java.text.MessageFormat,
	java.text.SimpleDateFormat,java.util.Vector" %>
<%@ page import="com.actuate.reportcast.dstruct.*,
	com.actuate.reportcast.utils.*, com.actuate.schemas.*" %>
<%@ page import="org.apache.struts.util.RequestUtils,
	org.apache.struts.action.Action" %>

<%-- Tag libraries include	 --%>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<%-- Expected JavaBeans: --%>
<jsp:useBean id="userinfobean" 				class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session" />
<jsp:useBean id="jobAttributes" 			class="com.actuate.schemas.JobProperties"				scope="request" />
<jsp:useBean id="jobInputDetail"			class="com.actuate.schemas.JobInputDetail"				scope="request" />
<jsp:useBean id="jobSchedules" 				class="com.actuate.schemas.JobSchedule"					scope="request" />

<jsp:useBean id="scheduleString" 			class="java.lang.String"								scope="request" />
<jsp:useBean id="status" 					class="java.lang.String"								scope="request" />
<jsp:useBean id="listOfGroupNames" 			class="java.util.Vector"								scope="request" />
<jsp:useBean id="listOfParameterGrps" 		class="java.util.Properties"							scope="request" />
<jsp:useBean id="requesthandlerbean" 		class="com.actuate.reportcast.utils.AcRequestHandlerBean" 	scope="request" />

<%	
	com.actuate.reportcast.utils.FileTypes fileTypeList = 
		(com.actuate.reportcast.utils.FileTypes)request.getAttribute("fileTypeList"); // OC4J requires this
	com.actuate.reportcast.utils.AcLocale acLocale 			= userinfobean.getAcLocale();	
	com.actuate.reportcast.dstruct.FileType fileTypeBean	= fileTypeList.getFileTypeNotNull( StaticFuncs.getFileExtension( jobAttributes.getInputFileName()));
	com.actuate.reportcast.dstruct.FileType outputFileType	= fileTypeList.getFileTypeNotNull( StaticFuncs.getFileExtension( jobAttributes.getRequestedOutputFileName()));
	boolean isCompleted = 	( jobAttributes.getState() == State.Succeeded || jobAttributes.getState() == State.Failed 
							|| jobAttributes.getState()== State.Cancelled  || jobAttributes.getState() == State.Expired )? true:false;
	String emptyString = ""; // WEBSPHERE
	String channelName = requesthandlerbean.getParameterFromHttpRequest("channelname", "");
	String userName    = requesthandlerbean.getParameterFromHttpRequest("username", "");
	SimpleDateFormat simpleDateFormat = // for fa_IR locale i18n doesn't work
		(SimpleDateFormat) acLocale.getDateTimeInstance(AcLocale.SHORT, AcLocale.SHORT);
%>

<%-- TABLE: OUTERMOST TABLE THAT HOLDS EVERYTHING --%>
<form>

	<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="7">
		<tr>
			<td valign="top">
					<%-- SECTION 0: COMMAND BUTTONS --%>
					<table width="100%" border="0" cellspacing="5" cellpadding="5" class="filter">
						<tr><td>
							<% if ( isCompleted ) { %>
	
								<% if (jobAttributes.getState() == State.Succeeded && jobAttributes.getJobType() != JobType.PrintReport
										&& !jobAttributes.getActualOutputFileId().equals("0") ) { %>
								<%-- 'OPEN' REDIRECTS TO THE VIEWING FRAMEWORK FOR A SUCCESSFULLY GENERATED OUTPUT FILE --%>
								<input type="button" value="<bean:message key="BTN_OPEN"/>" onClick='
									javascript:struts_viewDocument(
										"<%= request.getContextPath()%>",
										"<%= StaticFuncs.jsEncode(jobAttributes.getActualOutputFileName()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>")'>
								&nbsp;
								<% } %>
								<% if ( channelName.length() > 0  || userName.length() > 0 ) {
										String addPara = "username=" + userName;
										if ( channelName.length() > 0 ) addPara = "channelname=" + channelName;
								 %>
								<%-- 'DELETE NOTICE' CAUSES THIS COMPLETED JOB NOTICE TO BE DELETED --%>
								<input type="button" value="<bean:message key="BTN_DELETE_NOTICE"/>" onClick='
									javascript:struts_deleteJobCompletionNotice(
										"<%= request.getContextPath()%>",
										"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
										"<%= jobAttributes.getJobId() %>",
										"<%= jobAttributes.getState() %>",
										"<%= addPara %>"
										)'>
								&nbsp;
								<% } else { %>
								<%-- 'DELETE JOB' CAUSES THIS JOB TO BE DELETED --%>
								<input type="button" value="<bean:message key="BTN_DELETE_JOB"/>" onClick='
									javascript:struts_deleteJob(
										"<%= request.getContextPath()%>",
										"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
										"<%= jobAttributes.getJobId() %>",
										"<%= jobAttributes.getState() %>")'>
								&nbsp;
								<% } %>
							<% } else if ( jobAttributes.getState() == State.Scheduled ) { %>
								<%-- 'DELETE SCHEDULE' CAUSES THIS JOB TO BE DELETED --%>
								<input type="button" value="<bean:message key="BTN_DELETE_SCHEDULE"/>" onClick='
									javascript:struts_deleteJob(
										"<%= request.getContextPath()%>",
										"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
										"<%= jobAttributes.getJobId() %>",
										"<%= jobAttributes.getState() %>")'>
								&nbsp;
							<% } else { %>
								<%-- 'CANCEL REQUEST' CAUSES THIS ACTIVE QUEUED OR PROCESSING JOB TO BE CANCELLED --%>
								<input type="button" value="<bean:message key="BTN_CANCEL_REQUEST"/>" onClick='
									javascript:struts_cancelRequest(
										"<%= request.getContextPath()%>",
										"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
										"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
										"<%= jobAttributes.getJobId() %>",
										"<%= jobAttributes.getState() %>")'>
							<% } %>
						</td></tr>
					</table>
	
				
				
					<%-- SECTION 1: TO DISPLAY JOB DETAILS : JobName, Owner, NextStartTime, Job Started , Finished .. --%>
					
					<table width="100%" cellspacing="0" cellpadding="2">
						<tr><td>&nbsp;</td></tr>
						<%-- STATIC TEXT: "SCHEDULE" --%>
						<tr>
							<td colspan="2" id="colorBG">
								<font id="fntRequestbar">
									<bean:message  key="MSGT_SCHEDULE" />
									(<bean:message key="<%=StaticFuncs.getMsgKeyForJobState(jobAttributes.getState().toString())%>" />)
								</font>
							</td>
						</tr>
	
						<tr>
							<td>
								<table width="100%" cellspacing="2" cellpadding="2">
	
									<%-- JOB NAME:  --%>
									<tr>
										<td width="20%">
											<font id="fntRequestDetail">
												<bean:message key="MSGT_JOB_NAME" />
											</font>
										</td>
										<td width="80%">
											<font id="fntRequestDetail">
												<bean:write name="jobAttributes" property="jobName" />
											</font>
										</td>
									</tr>
	
									<%-- OWNER:  --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_OWNER"/>
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<bean:write name="jobAttributes" property="owner" />
											</font>
										</td>
									</tr>
	
									<%-- NEXT START:  --%>
									<logic:equal name="jobAttributes" property="state" value="<%=State._Scheduled%>" >
										<% if (jobAttributes.getNextStartTime() != null) { %>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_NEXT_START_DATE"/>
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<logic:present name="jobAttributes" property="nextStartTime">
														<%= simpleDateFormat.format(
															StaticFuncs.adjustTimezone(jobAttributes.getNextStartTime(),userinfobean.getTimezone()).getTime()
															) %>
														<logic:present name="timezonestring">
															<bean:write name="timezonestring" />
														</logic:present>
													</logic:present>
												</font>
											</td>
										</tr>
										<% } %>
									</logic:equal>
									
									<logic:notEqual name="jobAttributes" property="state" value="<%=State._Scheduled%>" >
										<%-- Submitted: FIELD --%>
										<% if (jobAttributes.getSubmissionTime() != null) { %>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_SUBMITTED_DATE"/>
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<%= simpleDateFormat.format(
														StaticFuncs.adjustTimezone(jobAttributes.getSubmissionTime(),userinfobean.getTimezone()).getTime()
														) %>													
													<logic:present name="timezonestring">
														<bean:write name="timezonestring" />
													</logic:present>
												</font>
											</td>
										</tr>
										<% } %>
									</logic:notEqual>

									<%-- JOB STARTED: --%>
									<% if ((jobAttributes.getState() == State.Running || isCompleted )
											&& jobAttributes.getStartTime() != null) { %>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_STARTED_DATE"/>
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<%= simpleDateFormat.format(
													StaticFuncs.adjustTimezone(jobAttributes.getStartTime(),userinfobean.getTimezone()).getTime()
													) %>													
												<logic:present name="timezonestring">
													<bean:write name="timezonestring" />
												</logic:present>
											</font>
										</td>
									</tr>
									<% } %>
	
									<%-- JOB FINISHED:  --%>
									<% if ( isCompleted && jobAttributes.getCompletionTime() != null) { %>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_COMPLETION_DATE" />
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<%= simpleDateFormat.format(
														StaticFuncs.adjustTimezone(jobAttributes.getCompletionTime(),userinfobean.getTimezone()).getTime()
														) %>													
													<logic:present name="timezonestring">
														<bean:write name="timezonestring" />
													</logic:present>
												</font>
											</td>
										</tr>
									<%}%>
	
									<%-- RUN JOB : --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_RUN_JOB"/>
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<bean:write name="scheduleString" />
											</font>
										</td>
									</tr>
	
								</table>
							</td>
						</tr>
					</table>
					
					
					<%-- SECTION 2. TO DISPLAY: REPORT EXECUTABLE DETAILS --%>
					
					<table width="100%" cellspacing="0" cellpadding="2">
						<tr><td>&nbsp;</td></tr>
	
						<%-- STATIC TEXT: "REPORT (EXECUTABLE)" --%>
						<tr>
							<td id="colorBG">
								<font id="fntRequestbar">
									<bean:message key="MSGT_EXECUTABLE" />
								</font>
							</td>
						</tr>
	
						<tr>
							<td>
								<table width="100%" cellspacing="2" cellpadding="2">
									<%-- EXECUTABLE NAME: --%>
									<%
										String sSmallIconURL = fileTypeBean.isSmallIconURLDefined() ? fileTypeBean.getSmallIconURL() : "images/filetypes/" + fileTypeBean.getDefaultSmallIconURL();
										String sDescription =fileTypeBean.getShortDescription();
									%>
									<tr>
										<td width="20%">
											<font id="fntRequestDetail">
												<bean:message key="MSGT_EXEC_NAME"/>
											</font>
										</td>
										<td width="80%">
											<img src="<%= sSmallIconURL %>" align="middle" alt="<%= sDescription %>" TITLE="<%= sDescription %>">
											<font id="fntRequestDetail">
												&nbsp;
												<%= StaticFuncs.htmlEncode(StaticFuncs.stripFileExtension(StaticFuncs.stripFolderName(jobAttributes.getInputFileName(), "/"))) %>
											</font>
										</td>
									</tr>
	
									<%-- EXECUTABLE FILE TYPE: --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_EXEC_TYPE" />
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<%= StaticFuncs.htmlEncode(fileTypeBean.getLongDescription()) %>
											</font>
										</td>
									</tr>
	
									<%-- EXECUTABLE VERSION NUMBER:  --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_EXEC_VERSION" />
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<logic:equal name="jobAttributes" property="runLatestVersion" value="true" >
													<bean:message key="TXT_LATEST_VERSION" />
												</logic:equal>
												<logic:notEqual name="jobAttributes" property="runLatestVersion" value="true" >
													<%= StaticFuncs.getVersionFromFilename(jobAttributes.getInputFileName()) %>	
												</logic:notEqual>
											</font>
										</td>
									</tr>
	
									<%-- EXECUTABLE VERSION NAME:  --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_EXEC_VERSION_NAME" />
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<bean:write name="jobInputDetail" property="inputFileVersionName" />
											</font>
										</td>
									</tr>
	
									<%-- EXECUTABLE DESCRIPTION:  --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_EXEC_DESCRIPTION" />
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<%= StaticFuncs.htmlEncode(jobAttributes.getInputFileName()) %>
											</font>
										</td>
									</tr>
	
									<%-- EXECUTABLE FOLDER: --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<bean:message key="MSGT_EXEC_FOLDER" />
											</font>
										</td>
										<td>
											<font id="fntRequestDetail">
												<%= StaticFuncs.htmlEncode(StaticFuncs.getFolderFromFilename(jobAttributes.getInputFileName())) %>
											</font>
										</td>
									</tr>
	
								</table>
							</td>
						</tr>
					</table>
	
					
					<%-- SECTION 3. TO DISPLAY: OUTPUT DOCUMENT DETAILS --%>
					
					<table width="100%" cellspacing="0" cellpadding="2">
	
						<tr><td>&nbsp;</td></tr>
	
						<%-- STATIC TEXT: "OUTPUT DOCUMENT" --%>
						<tr>
							<td colspan="2" id="colorBG">
								<font id="fntFilebar">
									<bean:message key="MSGT_OUTPUT_DOCUMENT"/>
								</font>
							</td>
						</tr>
	
						<tr>
							<td>
								<%-- JOB TYPE PRINTREPORT --%>
								<logic:equal name="jobAttributes" property="jobType" value="<%=JobType._PrintReport%>" >
									<table width="100%" cellpadding="2" cellspacing="2">
										<tr>
											<td>
												<font id="fntRequestDetail">
													<logic:equal name="jobAttributes" property="state" value="<%=State._Succeeded%>" >
															<bean:message key="MSG_PRINT_JOB_SUCCESS"/>
													</logic:equal>
													<logic:notEqual name="jobAttributes" property="state" value="<%=State._Succeeded%>" >
															<bean:message key="MSG_PRINT_JOB_FAIL" />
													</logic:notEqual>
												</font>
											</td>
										</tr>
									</table>
								</logic:equal>
								
								
								<logic:notEqual name="jobAttributes" property="jobType" value="<%=JobType._PrintReport%>" >
									<table width="100%" cellpadding="2" cellspacing="2">
									
										<%-- OUTPUT NAME :  --%>
										<%	sSmallIconURL = outputFileType.isSmallIconURLDefined() ? outputFileType.getSmallIconURL() : "images/filetypes/" + outputFileType.getDefaultSmallIconURL();
											sDescription = outputFileType.getShortDescription(); %>
										<tr>
											<td width="20%">
												<font id="fntRequestDetail">
													<bean:message key="MSGT_OUTPUT_NAME" />
												</font>
											</td>
											<td width="80%">
												<img src="<%= sSmallIconURL %>" align="middle" alt="<%= sDescription %>" TITLE="<%= sDescription %>">
												<font id="fntRequestDetail">
													&nbsp;
													<%= StaticFuncs.htmlEncode(StaticFuncs.stripFileExtension(StaticFuncs.stripFolderName(jobAttributes.getRequestedOutputFileName(), "/"))) %>
												</font>
											</td>
										</tr>
	
										<%-- OUTPUT TYPE:  --%>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_OUTPUT_TYPE" />
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<%= StaticFuncs.htmlEncode(outputFileType.getLongDescription()) %>
												</font>
											</td>
										</tr>
										
										<%-- OUTPUT VERSION NAME: --%>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_OUTPUT_VERSION_NAME" />
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<%--= StaticFuncs.htmlEncode(jobAttributes.getOutputFileVersionName(StaticFuncs.getVersionFromFilename(jobAttributes.getActualOutputFileName()), true)) --%>
												</font>
											</td>
										</tr>
	
										<%-- HEADLINE:  --%>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_HEADLINE"/>
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<bean:write name="jobAttributes" property="actualHeadline" />
												</font>
											</td>
										</tr>
	
										<%-- FOLDER: --%>
										<tr>
											<td>
												<font id="fntRequestDetail">
													<bean:message key="MSGT_OUTPUT_FOLDER" />
												</font>
											</td>
											<td>
												<font id="fntRequestDetail">
													<%= StaticFuncs.htmlEncode(StaticFuncs.getFolderFromFilename(jobAttributes.getRequestedOutputFileName())) %>
												</font>
											</td>
										</tr>
										
									</table>
								</logic:notEqual>
							</td>
						</tr>
					</table>
					
					<%-- SECTION 4: TO DISPLAY: STATUS --%>
					
					<% if (( isCompleted || jobAttributes.getState() == State.Running ) && ( jobAttributes.getState() != State.Expired )) { %>
					<table width="100%" cellspacing="0" cellpadding="2">
						<tr><td>&nbsp;</td></tr>
						<tr>
							<td colspan="2" id="colorBG">
								<font id="fntFilebar">
									<bean:message key="MSGT_STATUS" />
								</font>
							</td>
						</tr>
						<tr>
							<td>
								<%-- DISPLAY THE STATUS --%>
								<table width="100%" cellpadding="2" cellspacing="2">
									<%-- Output Name: FIELD --%>
									<tr>
										<td>
											<font id="fntRequestDetail">
												<%= StaticFuncs.htmlEncode(status) %>
											</font>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<% } %>
	
					<%-- SECTION 5: REPORT PARAMETER VALUES/GROUPS --%>
					<% if ( !isCompleted ) { %>
					<table width="100%" cellspacing="0" cellpadding="2">
						<tr><td>&nbsp;</td></tr>
	
						<%-- STATIC TEXT: "PARAMETERS" --%>
						<tr>
							<td colspan="3" id="colorBG">
								<font id="fntFilebar">
									<bean:message key="MSGT_PARAMETERS" />
								</font>
							</td>
						</tr>
	
						<%-- ITERATE THROUGH ALL THE PARAMETER GROUPS --%>
						
						<logic:iterate id="grpname" type="java.lang.String"
								indexId="index" collection="<%= listOfGroupNames %>">
	
							<% 
							Vector listParameters = (Vector ) listOfParameterGrps.get( grpname );
							if ( listParameters != null )
							{%>
								<logic:notEqual name="grpname" value="<%= emptyString %>" >
									<tr>
										<%-- FIELD: Parameter Group --%>
										<td colspan="3">
											<font id="fntParameterGroup">
												<bean:write name="grpname" />
											</font>
										</td>
									</tr>
								</logic:notEqual>
								
								<logic:iterate id="parameter" type="com.actuate.schemas.ParameterValue"
										indexId="index2" collection="<%= listParameters %>">
									<tr>
										<%-- FIELD: Parameter Name --%>
										<td width="35%" nowrap>
											&nbsp;&nbsp;
											<font id="fntParameter">
												<%= com.actuate.activeportal.utils.Parameter.stripFullyQualifiedName(parameter.getName()) %>:
											</font>
										</td>

										<td width="15%" nowrap>
											&nbsp;
										</td>

										<%-- FIELD: Parameter Value --%>
										<td width="50%" align="left" nowrap>
											<font id="fntParameter">
												<bean:write name="parameter" property="value" />
											</font>
										</td>
									</tr>
								</logic:iterate>
								
								<%-- LEAVE A BLANK LINE BETWEEN GROUPS --%>
								<tr><td colspan="3"><br></td></tr>
							<%}%>
						</logic:iterate>
					</table>
					<% } %>
			</td>
		</tr>
	</table>

</form>


