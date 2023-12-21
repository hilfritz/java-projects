<%--	
	@Copyright		Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version		1.0
	Description:	Displays the completed job list ( if filter enabled uses the filter )	
	
									
	Expected beans
	- listOfJobNotices	of type  com.actuate.schemas.JobNotices[]  // could be null
	- userinfobean		of type  com.actuate.activeportal.beans.UserInfoBean
	- requesthandlerbean  It is of type com.actuate.reportcast.utils.AcRequestHandlerBean
	Expected Object in request:
	- fileTypeList  	of type  com.actuate.reportcast.utils.FileTypes
	
	TODO
	- Change versionName to version on this page( once proxy and .xsd file is fixed )
	- get filterEnabled from the cookie.
--%>

<%@ page import="java.util.Date,
	java.util.Properties,java.util.Vector, 
	java.text.SimpleDateFormat" %>
<%@ page import="com.actuate.reportcast.utils.*,
	com.actuate.reportcast.dstruct.*, 
	com.actuate.schemas.*" %>
<%@ page import="org.apache.struts.util.RequestUtils, 
	org.apache.struts.action.Action" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<%-- Expected JavaBeans:  --%>
<jsp:useBean id="userinfobean" 	class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session" />
<jsp:useBean id="generalFilterActionForm" class="com.actuate.activeportal.forms.AcGeneralFilterActionForm"	scope="request" />
<jsp:useBean id="requesthandlerbean" 	class="com.actuate.reportcast.utils.AcRequestHandlerBean" 	scope="request" />
<jsp:useBean id="AcBrowserSettings" class="com.actuate.reportcast.dstruct.JsprcBrowserSettings"	scope="session"/>


<logic:notPresent name="listOfJobNotices">
	<jsp:useBean id="listOfJobNotices" class="java.util.Vector" scope="request"/>
</logic:notPresent>

<%
	com.actuate.reportcast.utils.FileTypes fileTypeList = 
		(com.actuate.reportcast.utils.FileTypes)request.getAttribute("fileTypeList"); // OC4J requires this
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale(); 
	String openNewWindow = String.valueOf( AcBrowserSettings.openNewBrowserForViewing());
	String channelName = requesthandlerbean.getGenericParameter("__channel","__personal");
	String displayChannelNm = channelName;
	if ( displayChannelNm.equalsIgnoreCase("__personal") )
	{
		displayChannelNm = RequestUtils.message( pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "INDICATOR_PERSONAL_CHANNEL",  null);
	}
	SimpleDateFormat simpleDateFormat = // for fa_IR locale i18n doesn't work
		(SimpleDateFormat) acLocale.getDateTimeInstance(AcLocale.SHORT, AcLocale.SHORT);
%>
																				
<bean:size	id="jobCount" name="listOfJobNotices" />



<%--  FILTER SECTION - DISPLAYS THE FILTERS, APPLY FILTER, CLEAR FILTER button. --%>
<logic:equal name="generalFilterActionForm" property="filterEnabled" value="true" >
	<table bgcolor="#efebde" width="100%" border="0" cellspacing="0" cellpadding="8" class="filter">
		<html:form action="/selectjobnotices.do"  scope="request" method="get">
			<input type="hidden" name="__channel" value="<%=channelName%>">
			<%-- FILTER SECTION: THIS ROW IN THE TABLE REPRESENTS THE FILTER COMPONENTS --%>
			<tr>
				<td width="100%" colspan="4" id="colorLightBG">
					<font id="fntFilterElements">
						<bean:message key="FLT_FILTER" />
					</font>
					
					<%-- TEXTFIELD: THE TEXTFIELD CONTAINING THE FILTER STRING --%>
					<html:text property="filter" size="20" />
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
		</html:form>
	</table>
</logic:equal>

<%-- SECTION DISPLAY JOB LIST - --%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" bgcolor="#ffffff">
	<tr>
		<td>
		
			<%--  JOB LIST CONTAINS JOBS; DISPLAY THE LIST --%>
			<logic:greaterThan name="jobCount" value="0" >	
								
				<%-- DISPLAY JOB PROPERTIES - ITERATE THE JOB LIST AND DISPLAY CONTENT --%>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
				
					<%-- ITERATE THROUGH THE LIST OF 'COMPLETED' JOBS AND POPULATE THE PAGE --%>
					<logic:iterate 	id="jobNotice" type="com.actuate.schemas.JobNotice"
									indexId="index" name="listOfJobNotices">
						
						<%
						    com.actuate.reportcast.dstruct.FileType ftBean= fileTypeList.getFileTypeNotNull( StaticFuncs.getFileExtension( jobNotice.getOutputFileName() ) );
						    String sSmallIconURL = ftBean.isSmallIconURLDefined() ? ftBean.getSmallIconURL() : "/images/filetypes/" + ftBean.getDefaultSmallIconURL();
						    String commonParameter = "id=" + jobNotice.getActualOutputFileId();
							String jobDetailURL = "/getnoticejobdetails.do?jobId=" + jobNotice.getJobId();
							if ( channelName.equalsIgnoreCase("__personal") ){
								jobDetailURL += "&username=";
								jobDetailURL += StaticFuncs.encode(userinfobean.getUserid());
							}
							else{
								jobDetailURL += "&channelname=";
								jobDetailURL += StaticFuncs.encode(channelName);
							}
							String viewDoc = "javascript:struts_viewDocument('" + StaticFuncs.jsEncode( request.getContextPath()) + "','" 
												+ StaticFuncs.jsEncode(jobNotice.getOutputFileName()) + "','" + StaticFuncs.jsEncode(userinfobean.getServerurl()) + "','" 
												+ StaticFuncs.jsEncode(userinfobean.getVolume()) + "','" +  openNewWindow + "','" + jobNotice.getActualOutputFileId() + "');";
	  					%>
						<tr>
							<%-- THE OUTPUT FILE NAME --%>
							<td class="outputFileName" width="50%" valign="middle">
								
								<% if ( jobNotice.getJobState() == JobState.Succeeded && !jobNotice.getActualOutputFileId().equals("0") ) { %>
									<IMG src="<html:rewrite page="<%=sSmallIconURL%>" />" >
									<html:link href="<%=viewDoc%>" styleClass="lnkFilename">
										<%=StaticFuncs.stripFileExtension(StaticFuncs.stripVersionNumber(StaticFuncs.stripFolderName(jobNotice.getOutputFileName(), "/"))) %>
									</html:link>		
								<% } else { %>
									<IMG src="<html:rewrite page="<%=sSmallIconURL%>" />" > 
									<font id="fntDisabledLink">&nbsp;
										<%=StaticFuncs.stripFileExtension(StaticFuncs.stripVersionNumber(StaticFuncs.stripFolderName(jobNotice.getOutputFileName(), "/"))) %>
									</font>
								<% } %>
							</td>
						
							<%-- VERSION NUMBER --%>
							<td width="20%" valign="middle">
								<logic:notEqual name="jobNotice" property="outputFileVersion" value="0">
									<logic:equal name="jobNotice" property="jobState" value="<%=JobState.Succeeded.toString()%>" >				
										<html:link href="<%=viewDoc%>" styleClass="lnkFilename">
											<bean:message key="LBL_VERSION" />
											<bean:write name="jobNotice" property="outputFileVersion" />
										</html:link>		
									</logic:equal>									
									<logic:notEqual name="jobNotice" property="jobState" value="<%=State.Succeeded.toString()%>" >
										<font id="fntDisabledLink">
											<bean:message key="MSG_NOT_APPLICABLE"/>
										</font>
									</logic:notEqual>	
								</logic:notEqual>
								
								<logic:equal name="jobNotice" property="outputFileVersion" value="0">
									<font id="fntDisabledLink">
										<bean:message key="MSG_NOT_APPLICABLE"/>
									</font>
								</logic:equal>
								
							</td>
						
							<%-- COMPLETION TIME --%>
							<td class="CompletionTime" width="20%" valign="middle">
								<font id="fntFileTime">
									<%= simpleDateFormat.format(
										StaticFuncs.adjustTimezone(jobNotice.getCompletionTime(),userinfobean.getTimezone()).getTime()
										) %>
								</font>
							</td>
	
							<%-- THE FILE SIZE --%>
							<td class="fileSize" width="20%" align="right">
 								<% if ( !ftBean.isROI() && jobNotice.getJobState() == JobState.Succeeded && !jobNotice.getActualOutputFileId().equals("0")) { %>
									<font id="fntFileSize">
										<%= jobNotice.getActualOutputFileSize() %>
									</font>
								<% } else { %>
								&nbsp;
								<% } %>
							</td>
							
							<%-- THE JOB DETAIL LINK --%>
							<td class="jobDetail" width="20%" align="right" valign="middle" >
								<html:link page="<%=jobDetailURL%>">
									<IMG src="<html:rewrite page="/images/detailicon.gif" />" border="0" align="middle" alt="<bean:message key="TTIP_JOB_DETAIL"/>">
								</html:link>
							</td>
							
						</tr>
						
						<%-- THE JOB NAME IF ANY --%>
						<logic:present name="jobNotice" property="jobName" >
							<tr>
								<td colspan="5">
									<font id="fntFileDetail">
										<bean:write name="jobNotice" property="jobName" />
									</font>
								</td>
							</tr>
						</logic:present>
						
						<%-- THE HEADLINE IF ANY --%>
						<logic:present name="jobNotice" property="headline" >
							<tr>
								<td colspan="5">
									<font id="fntFileDetail">
										<bean:write name="jobNotice" property="headline" />
									</font>
								</td>
							</tr>
						</logic:present>
						
						<%-- THE VERTICAL LINE SEPARATOR FOR ALL ROWS EXCEPT THE LAST --%>
						<logic:greaterThan name="jobCount" value="<%=String.valueOf(( index.intValue() + 1 ))%>" >
							<tr><td colspan="5"><img src="<html:rewrite page="/images/vspace.gif" />"  width="100%" height="4" border="0"></td></tr>
							<tr><td colspan="5"><img src="<html:rewrite page="/images/horzline.gif" />" width="100%" height="1" border="0"></td></tr>
							<tr><td colspan="5"><img src="<html:rewrite page="/images/vspace.gif" />" width="100%" height="4" border="0"></td></tr>
						</logic:greaterThan>
											
					</logic:iterate>
				</table>
			</logic:greaterThan>
			
			
			<%-- JOB LIST IS EMPTY - DISPLAY AN EMPTY RESULTSET MESSAGE IF REQUIRED --%>
			<logic:equal name="jobCount" value="0" >
				<tr>
					<td colspan="6" class="upperEdge">
						<font id="fntStatus">
							<br>&nbsp;
								<bean:message key="MSG_NO_NOTICES" arg0="<%=displayChannelNm%>" />
							<br>
						</font>
					</td>
				</tr>
			</logic:equal>	
					
		</td>
	</tr>
</table>


