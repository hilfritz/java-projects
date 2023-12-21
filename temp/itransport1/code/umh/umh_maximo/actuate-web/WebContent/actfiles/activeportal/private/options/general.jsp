<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:	
		included by optionsPage.jsp
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>



<%-- --------------------------------------------------------------------------
	Expected JavaBeans: userinfobean in optionsPage.jsp
		localeList from AcOptionsAction
		timezoneList from acOptionsAction
-------------------------------------------------------------------------- --%>



<TABLE width="100%" border="0" cellspacing="0" cellpadding="10" class="propertysheet">
	<TR>
		<TD>


		<table width="100%" border="0" cellspacing="0" cellpadding="3">
        <!-------------------------------------------------------------------->
		<!-- User Settings (stored on the server)  -->
        <!-------------------------------------------------------------------->
		<TR>
			<TD colspan="2" id="colorBG">
				<font id="fntOptionsbar">
					<bean:message key="MSGT_USER_SETTINGS"/>
				</font>
			</TD>
		</TR>
	
        <!-------------------------------------------------------------------->
		<!-- -->
        <!-------------------------------------------------------------------->
		<TR>
			<TD>
				<TABLE width="100%" border="0" cellspacing="7" cellpadding="0">
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_DOCUMENTS_LOCATION"/>
							</font>
						</TD>
						<TD>
							<font id="fntOptions">
								<bean:write name="userinfobean" property="homefolder"/>
							</font>
						</TD>
					</TR>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_EMAIL_ADDRESS"/>
							</font>
						</TD>
						<TD>
							<font id="fntOptions">
								<html:text property="email" styleClass="optionPageInput"/>
							</font>
						</TD>
					</TR>
					
					<TR><TD colspan="2">&nbsp;</TD></TR>
					
					<TR>
						<TD colspan="2">
							<font id="fntOptionsBold">
								<bean:message key="MSGT_UPDATE_PASSWORD"/>
							</font>
						</TD>
					</TR>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_OLD_PASSWORD"/>
							</font>
						</TD>
						<TD>
							<font id="fntOptions">
								<html:password property="oldKey" styleClass="optionPageInput"/>
							</font>
						</TD>
					</TR>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_NEW_PASSWORD"/>
							</font>
						</TD>
						<TD>
							<font id="fntOptions">
								<html:password property="newKey" styleClass="optionPageInput"/>									
							</font>
						</TD>
					</TR>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_REENTER_PASSWORD"/>
							</font>
						</TD>
						<TD>
							<font id="fntOptions">
								<html:password property="confirmKey" styleClass="optionPageInput"/>									
							</font>
						</TD>
					</TR>
	
					<TR><TD colspan="2">&nbsp;</TD></TR>
	
				</table>
			</TD>
		</TR>
	
        <!-------------------------------------------------------------------->
		<!-- Browser/Workstation Settings (stored on the local machine) -->
        <!-------------------------------------------------------------------->
		<TR>
			<TD colspan="2" id="colorBG">
				<font id="fntOptionsbar">
					<bean:message key="MSGT_MACHINE_SETTINGS"/>
				</font>
			</TD>
		</TR>


        <!-------------------------------------------------------------------->
		<!--  -->
        <!-------------------------------------------------------------------->
		<TR>
			<TD>


				<TABLE width="100%" border="0" cellspacing="7" cellpadding="0">
	
					<%-- OPTION: ENABLE FILTERS? --%>
					<TR>
						<TD width="200" valign=top>
							<font id="fntOptions">
								<bean:message key="MSGT_ENABLE_FILTERS"/>
							</font>
						</TD>
						<TD>
							<font id="fntOptions">
								<html:checkbox property="docChanFilters"/>								
									<bean:message key="CB_DOC_CHANNEL_PAGES"/><br>
							</font>
						</TD>
					</TR>
					<TR>
						<TD width="200">
						</TD>
						<TD>
							<font id="fntOptions">
								<html:checkbox property="requestFilters"/>
									<bean:message key="CB_REQUEST_PAGES"/>
							</font>
						</TD>
					</TR>
	
					<%-- OPTION: CHANNEL ICONS' VISIBILITY? --%>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_CHANNEL_ICONS"/>
							</font>
						</TD>
						<TD>
							<html:checkbox property="channelIcons"/>
							<font id="fntOptions">
								<bean:message key="CB_DISPLAY_CHANNEL_ICONS"/>
							</font>
						</TD>
					</TR>

					<%-- OPTION: VIEW DOCS IN NEW BROWSER? --%>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_DOCUMENT_VIEWING"/>
							</font>
						</TD>
						<TD>
							<html:checkbox property="viewNewBrowserWindow"/>
							<font id="fntOptions">
								<bean:message key="CB_OPEN_NEW_BROWSER"/>
							</font>
						</TD>
					</TR>
	
					<%-- OPTION: LOCALE --%>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_LOCALE"/>
							</font>
						</TD>
						<TD>
							<html:select property="newLocale" styleClass="optionPageInput">
								<html:options collection="com.actuate.locales" 
									property="ID"
									labelProperty="displayName" />
							</html:select>
						</TD>
					</TR>
	
					<%-- OPTION: TIMEZONE --%>
					<TR>
						<TD width="200">
							<font id="fntOptions">
								<bean:message key="MSGT_TIMEZONE"/>
							</font>
						</TD>
						<TD>
							<html:select property="newTimeZone" styleClass="optionPageInput">
								<html:options collection="com.actuate.timezones"
									property="ID"
									labelProperty="name" />
							</html:select>
						</TD>
					</TR>
	
				</table>
	
				</TD>
			</TR>
		</table>


		</TD>
	</TR>
</TABLE>


<SCRIPT language="javascript">
	// HELP LINK JAVASCRIPT
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Options_general", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");

	<logic:greaterThan name="userOptionsActionForm" property="securityIntegrationOption" value="1">
		setControlDisabled(document.forms[0].email,true);
	</logic:greaterThan>
	<logic:greaterThan name="userOptionsActionForm" property="securityIntegrationOption" value="0">
		setControlDisabled(document.forms[0].oldKey,true);
		setControlDisabled(document.forms[0].newKey,true);
		setControlDisabled(document.forms[0].confirmKey,true);
	</logic:greaterThan>

</SCRIPT>
<!---------------------------------------------------------------------------->