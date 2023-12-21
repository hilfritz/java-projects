<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	Displays the details of the specified file.
-------------------------------------------------------------------------- --%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date,java.util.Properties,java.text.MessageFormat,com.actuate.reportcast.dstruct.*" %>
<%@ page import="java.util.Vector, com.actuate.reportcast.utils.*" %>

<%-- Tag libraries include	 --%>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<%-- Expected JavaBeans: --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session" />
<jsp:useBean id="fileDetails" class="com.actuate.schemas.File" 						scope="request" />
<jsp:useBean id="archiveRule" class="com.actuate.schemas.ArchiveRule" 				scope="request" />

<%	
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale();
	com.actuate.reportcast.utils.FileTypes fileTypeList = 
		(com.actuate.reportcast.utils.FileTypes)request.getAttribute("fileTypeList"); // OC4J requires this
	com.actuate.reportcast.dstruct.FileType fileTypeBean= fileTypeList.getFileTypeNotNull( fileDetails.getFileType() );
	
	String fullFileName = fileDetails.getName();
	if (fileDetails.getVersion()!= null)  fullFileName = fileDetails.getName() + ";" + fileDetails.getVersion().toString();
	String popUpWindowName = StaticFuncs.jsEncode( "AcWizardWindowForJSP"+  String.valueOf(Math.abs(request.getSession().getId().hashCode())) );
%>

<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<SCRIPT>
function gotoFolder(parentFolder,folderName)
{
	var winURL = "<%= request.getContextPath() %>";
	winURL += "/getfolderitems.do?folder=" + encode( parentFolder+folderName); 
	window.location.href = winURL;

}

</SCRIPT>

<form>
	<%-- BUTTONS: Section to display the command buttons:  --%>
	<table width="100%" cellpadding="5" cellspacing="0" border="0" class="filter" bgcolor="#efebde">
		<tr height="5">
			<td colspan="3">
				<%
					if (fileTypeBean.isROI() || fileTypeBean.isROV() || fileTypeBean.isExecutable()) { %>
					<input type="button"
					<%
						if ("DOX".equalsIgnoreCase(fileTypeBean.getName()))
						{
					%>
							value="<bean:message key="query.button.createquery"/>" 
					<%
						}
						else
						{
					%>
							value="<bean:message key="BTN_NEWJOB"/>" 
					<%
						}				
					%>
						onClick='
						javascript:struts_syncRequest(
							"<%= request.getContextPath()%>",
							"<%= StaticFuncs.jsEncode( fullFileName ) %>",
							"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
							"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>",
							"<%= fileTypeBean.isExecutable()%>" )'>
					&nbsp;
				<% }
					if ("DOV".equalsIgnoreCase(fileTypeBean.getName()))
					{
						String jsLinkSubmit = "openPopupWindow('"
												+ request.getContextPath()
												+ "/query/submit.do?__executableId="
												+ fileDetails.getId()
												+ "','"
												+ popUpWindowName
												+ "', 700, 540, 'status, scrollbars, resizable');";

						String jsLinkCreate = "openPopupWindow('"
												+ request.getContextPath()
												+ "/query/create.do?__executableId="
												+ fileDetails.getId()
												+ "','"
												+ popUpWindowName
												+ "', 700, 540, 'status, scrollbars, resizable');";
				%>
					<input type="button" value="<bean:message key="BTN_NEWJOB"/>" onClick="<%= jsLinkSubmit %>">
					&nbsp;
					<input type="button" value="<bean:message key="query.button.editquery"/>" onClick="<%= jsLinkCreate %>">
					&nbsp;
				<%
					}
				%>
				<!-- OPEN DOCUMENT - Only available for viewable documents  > -->
				<%				
					if (fileTypeBean.isDocument() && !fileTypeBean.isROV()			
					&& (!"DOV".equalsIgnoreCase(fileTypeBean.getName()))) { %>
					<input type="button" name="1" value="<bean:message key="BTN_OPEN"/>" onClick='
						javascript:struts_viewDocument(
							"<%= request.getContextPath()%>",
							"<%= StaticFuncs.jsEncode( fullFileName ) %>",
							"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
							"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>")'>
					&nbsp;
				<% } %>
				<!-- DELETE FILE - On clicking the button the file is deleted from encyclopedia -->
					<input type="button" value="<bean:message key="BTN_DELETE"/>" onClick='
						javascript:struts_deleteFile(
							"<%= request.getContextPath()%>",
							"<%= StaticFuncs.jsEncode( fullFileName ) %>",
							"<%= StaticFuncs.jsEncode(userinfobean.getServerurl()) %>",
							"<%= StaticFuncs.jsEncode(userinfobean.getVolume()) %>")'>
			</td>
		</tr>
	</table>
	<br>
	
	
	<%-- GENERAL Section - Display general file details:  --%>
	<table width="100%" cellspacing="0" cellpadding="2">
		<tr>
			<td colspan="2" id="colorBG">
				<font id="fntFilebar">
					<bean:message key="MSGT_GENERAL"/>
				</font>
			</td>
		</tr>
		
		<tr>
			<td>
				<table width="100%" cellspacing="2" cellpadding="2">
					<%-- Name:  --%>
					<tr>
						<td width="20%">
							<font id="fntFileDetail">
								<bean:message key="MSGT_NAME"/>
							</font>
						</td>
						<td width="80%">
							<font id="fntFileDetail">
								<%= StaticFuncs.htmlEncode(StaticFuncs.stripFileExtension(StaticFuncs.stripFolderName(fileDetails.getName(), "/"))) %>
							</font>
						</td>
					</tr>
	
					<%-- Type: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_TYPE"/>
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<bean:write name="fileDetails" property="fileType"/>
							</font>
						</td>
					</tr>
	
					<%-- Location: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_LOCATION"/>
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<%= StaticFuncs.htmlEncode(StaticFuncs.getFolderFromFilename(fileDetails.getName())) %>
							</font>
						</td>
					</tr>
	
					<%-- Version Name: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_VERSION_NAME"/>
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<bean:write name="fileDetails" property="versionName"/>
							</font>
						</td>
					</tr>
	
					<%-- Version Number: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_VERSION" />
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<bean:write name="fileDetails" property="version" />
							</font>
						</td>
					</tr>
	
					<%-- Description: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_DESCRIPTION" />
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<bean:write name="fileDetails" property="description" />
							</font>
						</td>
					</tr>
	
					<%-- Size:  --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_SIZE" />
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<%= StaticFuncs.getFileSize(fileDetails.getSize().longValue(),	acLocale) %>
							</font>
							
						</td>
					</tr>
	
					<%-- Created: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_CREATED"/>
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
									<%= ((SimpleDateFormat) acLocale.getDateTimeInstance(AcLocale.MEDIUM, AcLocale.SHORT)).format(
										StaticFuncs.adjustTimezone(fileDetails.getTimeStamp(),userinfobean.getTimezone()).getTime()
										) %>									
								
							</font>
						</td>
					</tr>
	
					<%-- Created By: --%>
					<tr>
						<td>
							<font id="fntFileDetail">
								<bean:message key="MSGT_CREATED_BY" />
							</font>
						</td>
						<td>
							<font id="fntFileDetail">
								<bean:write name="fileDetails" property="owner" />
							</font>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<br>
	
	<%-- ACCESS RIGHTS - Section to display the access rights --%>
	<table width="100%" cellspacing="0" cellpadding="2">
		<tr>
			<td id="colorBG">
				<font id="fntFilebar">
					<bean:message key="MSGT_ACCESS_RIGHTS"/>
				</font>
			</td>
		</tr>
	
		<tr>
			<td>
				<table width="100%" cellpadding="2" cellspacing="2">
					<tr>
						<td>
							<%
								String sACL = fileDetails.getUserPermissions(); %>
								<bean:define id="aclLen" type="java.lang.String" value="<%=String.valueOf(sACL.length())%>" />
								<logic:equal name="aclLen" value="0" >
									<font id="fntFileDetail">
									<bean:message 	key="MSG_NO_PRIVILEGES_DEFINED" 
													arg0="<%=userinfobean.getUserid()%>" 
									/>
									</font>
								</logic:equal>
								<logic:notEqual name="aclLen" value="0">
									<table border="0" cellspacing="3" cellpadding="3">
										<tr>
											<%
											String sAllACLs = "RWEDGSV";
											for (int i = 0; i < 7; i++)
											{
												char cACL = sAllACLs.charAt(i);
												String sDisplay = "ACL." + cACL;
												%>
												<td align="center">
													<font id="fntFileDetail">
														<u><bean:message  key="<%=sDisplay%>" /></u>
													</font>
												</td>
												<%
											}
											%>
										</tr>
										<tr>
											<%
											for (int i = 0; i < 7; i++)
											{
												char cACL = sAllACLs.charAt(i);
												String sACLIndicator = (sACL.indexOf(cACL) != -1) ? "tick" : "cross";
												sACLIndicator= "/images/" + sACLIndicator + ".gif";
												%>
												<td align="center">
													<font id="fntFileDetail">
														<img src="<html:rewrite page="<%= sACLIndicator %>" />" border="0">
													</font>
												</td>
												<%
											}
											%>
										</tr>
									</table>
								</logic:notEqual>
							<br>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	
	<%-- AUTO ARCHIVE - Section to display auto archive rule --%>
	<table width="100%" cellspacing="0" cellpadding="2">
		
		<tr>
			<td colspan="2" id="colorBG">
				<font id="fntFilebar">
					<bean:message key="MSGT_AUTO_ARCHIVE"/>
				</font>
			</td>
		</tr>
		<tr>
			<td>
				<table width="100%" cellpadding="2" cellspacing="2">
					<tr>
						<td colspan="2">
	
							<%-- PRESENTATION OF ARCHIVE RULE(S) --%>
							<font id="fntFileDetail">
								<logic:notPresent name="archiveRule" >
									<bean:message key="MSG_NO_ARCHIVE_DETAILS" />
								</logic:notPresent>
															
								<logic:present  name="archiveRule" >
									<%-- 0. ARCHIVE RULE: EMPTY --%>
									<logic:notPresent name="archiveRule" property="fileType" >
										<bean:message key="MSG_NO_ARCHIVE_DETAILS" />
									</logic:notPresent>
								
									<%-- 1. ARCHIVE RULE: PROCESSING EXPIRE AGE --%>
									<logic:present name="archiveRule" property="expirationAge" >
										<%
											int iAgeInHours = archiveRule.getExpirationAge().intValue() / 60;	
											int iAgeInDays =  iAgeInHours / 24; // QUOTIENT
											iAgeInHours = iAgeInHours % 24; // REMAINDER
										%>
										<%-- i18n READY: PRESENTATION OF EXPIRATION AGE --%>
										<bean:message key="MSG_ARULE_DELETE_AFTER_DURATION" arg0="<%=String.valueOf(iAgeInDays)%>" arg1="<%=String.valueOf(iAgeInHours)%>" />
										<br>
									</logic:present>
									
									<%-- 2. ARCHIVE RULE: EXPIRATION DATE/TIME --%>
									<logic:present name="archiveRule" property="expirationTime" >
										<%								
											Date dtExpire = archiveRule.getExpirationTime().getTime();
											String sExpireDate = StaticFuncs.getShortLocaleDateString(dtExpire, acLocale);
											String sExpireTime = StaticFuncs.getShortLocaleTimeString(dtExpire, acLocale);
										%>
										<%-- i18n READY: PRESENTATION OF EXPIRATION DATE/TIME --%>
										<bean:message key="MSG_ARULE_DELETE_AT_DATETIME" arg0="<%=sExpireDate%>" arg1="<%=sExpireTime%>"  />
										<br>
									</logic:present>
									
									<% // 3. ARCHIVE RULE: EXPIRE DEPENDENTS %>
									<logic:present name="archiveRule" property="expiredependentfiles" >
										<logic:equal name="archiveRule" property="expiredependentfiles().toString" value="true">
											<%-- i18n READY: PRESENTATION OF EXPIRE DEPENDENTS --%>
											<bean:message key="MSG_ARULE_EXPIRE_DEPENDENTS" arg0="<%=fileDetails.getName()%>" />
											<br>
										</logic:equal>
									</logic:present>
									
									<%--	4. ARCHIVE RULE: CAN OBJECT EXPIRE? --%>
									<logic:present name="archiveRule" property="neverExpire" >
										<bean:define id="neverExpireVar" type="java.lang.String" value="<%=archiveRule.getNeverExpire().toString()%>" />
										<logic:equal name="neverExpireVar" value="true">								
											<bean:message key="MSG_ARULE_CANNOT_EXPIRE" />
											<br>
										</logic:equal>
										<logic:notEqual name="neverExpireVar" value="true"> 
											<bean:message key="MSG_ARULE_CAN_EXPIRE"/>
											<br>
										</logic:notEqual>
									</logic:present>
																	
									<%--  5. ARCHIVE RULE: ARCHIVE ON EXPIRATION --%>
									<logic:present name="archiveRule" property="archiveOnExpiration" >
										<bean:define id="archiveOnExpVar" type="java.lang.String" value="<%=archiveRule.getArchiveOnExpiration().toString()%>" />
										<logic:equal name="archiveOnExpVar" value="true">									
											<bean:message key="MSG_ARULE_ARCHIVE_ON_EXPIRATION" />
											<br>
										</logic:equal>
									</logic:present>
									
									<%-- 6. ARCHIVE RULE: INHERITED ARCHIVE RULE --%>
									<logic:present name="archiveRule" property="isInherited" >
										<bean:define id="isInheritedVar" type="java.lang.String" value="<%=archiveRule.getIsInherited().toString()%>" />
										<logic:equal name="isInheritedVar" value="true">							
											<%-- i18n READY: PRESENTATION OF EXPIRE DEPENDENTS --%>
											<bean:message key="MSG_ARULE_INHERITED_FROM" arg0="<%=archiveRule.getInheritedFrom()%>" />
											<br>
										</logic:equal>
									</logic:present>
									
									<br>
								</logic:present>
							</font>
						</td>
					</tr>
	
				</table>
			</td>
		</tr>
	</table>
</form>
