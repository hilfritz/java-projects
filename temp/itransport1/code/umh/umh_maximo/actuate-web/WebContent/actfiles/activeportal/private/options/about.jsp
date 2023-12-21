<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:	
		included by optionsPage.jsp
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>
<%@ page import="com.actuate.reportcast.dstruct.VersionInfo" %>
<%@ page import="com.actuate.reportcast.utils.StaticFuncs" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans: userinfobean in optionsPage.jsp
-------------------------------------------------------------------------- --%>



<%
	// QUERY THE WEB.XML FILE TO SEE IF THE "ACTUATE HTTP SERVICE" IS BEING USED 
	// AS THE JSP SERVLET ENGINE. IF SO, "ACTUATE HTTP SERVICE" SHOULD BE PRINTED. 
	// IF NOT, THE SERVLET ENGINE / APP SERVER SHOULD BE QUERIED FOR ITS NAME/VERSION.

	String sAppServer = StaticFuncs.getWebXmlProperty(pageContext, "JSP_SERVLET_ENGINE");
	if (sAppServer == null)
	{
		sAppServer = application.getServerInfo();
	}
	

%>

<TABLE width="100%" border="0" cellspacing="0" cellpadding="10" class="propertysheet">
	<TR>
		<TD>

			<TABLE width="100%" border="0" cellspacing="3" cellpadding="3">
	
				<%-- Active Portal's Version --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
								<bean:message key="MSGT_ACTIVE_PORTAL_VERSION_JSP"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<%= StaticFuncs.htmlEncodeBreakOnSpace(VersionInfo.instance().getFullVersion()) %>
						</font>
					</TD>
				</TR>
	
				<%-- System Name --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
							<bean:message key="MSGT_SYSTEM_NAME"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<bean:write name="userOptionsActionForm"
								property="systemName"/>
						</font>
					</TD>
				</TR>
	
				<%-- Volume Name --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
							<bean:message key="MSGT_VOLUME_NAME"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<%= StaticFuncs.htmlEncodeBreakOnSpace(userinfobean.getVolume()) %>
						</font>
					</TD>
				</TR>
	
				<%-- iServer --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
							<bean:message key="MSGT_ER_SERVER"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<bean:write name="userOptionsActionForm"
								property="systemVersion"/>
						</font>
					</TD>
				</TR>
	
				<%-- Web/Application Server --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
							<bean:message key="MSGT_WEBAPP_SERVER"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<%= StaticFuncs.htmlEncodeBreakOnSpace(sAppServer) %>
						</font>
					</TD>
				</TR>
	
				<%-- User name --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
								<bean:message key="MSGT_USER_NAME"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<%= StaticFuncs.htmlEncodeBreakOnSpace(userinfobean.getUserid()) %>
						</font>
					</TD>
				</TR>

				<%-- Locale --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
								<bean:message key="MSGT_CURRENT_LANGUAGE"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<%= StaticFuncs.htmlEncodeBreakOnSpace(
								userinfobean.getAcLocale().getDisplayName()) %>
						</font>
					</TD>
				</TR>
	
				<%-- TimeZone --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
							<bean:message key="MSGT_CURRENT_TIMEZONE"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">
							<%= StaticFuncs.htmlEncodeBreakOnSpace(
								userinfobean.getTimezone().getName()) %>
						</font>
					</TD>
				</TR>
			
				<%-- Actuate Copyright --%>
				<TR>
					<TD valign="top" nowrap>
						<font id="fntOptions">
							<bean:message key="options.copyright"/>
						</font>
					</TD>
					<TD>
						<font id="fntOptions">&#169 1995 - 2003 Actuate Corporation</font>
					</TD>
				</TR>

			</TABLE>


		</TD>
	</TR>
</TABLE>

<!-- HELP LINK JAVASCRIPT ---------------------------------------------------->
<SCRIPT language="javascript">
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Options_about", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
</SCRIPT>
<!---------------------------------------------------------------------------->