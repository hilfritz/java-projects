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
-------------------------------------------------------------------------- --%>



<TABLE width="100%" border="0" cellspacing="0" cellpadding="10" class="propertysheet">
	<TR>
		<TD>

			<table width="100%" border="0" cellspacing="0" cellpadding="3">
				<TR>
					<TD>
						<font id="fntOptionsBold">
							<bean:message key="MSGT_REQUESTS_SUCCEEDED"/>
						</font>
					</TD>
				</TR>
				<TR>
					<TD>
						<html:checkbox property="succEmail"/>
						<font id="fntOptions">
							<bean:message key="CB_GENERATE_EMAIL_NOTIFICATION"/>
						</font>
					</TD>
				</TR>
				<TR>
					<TD>
						<html:checkbox property="succComp"/>
						<font id="fntOptions">
							<bean:message key="CB_GENERATE_COMPLETION_NOTICE"/>
						</font>
					</TD>
				</TR>
			
				<TR> <TD> <br> </TD> </TR> <%-- SOME VERTICAL SPACE --%>
				
				<TR>
					<TD>
						<font id="fntOptionsBold">
							<bean:message key="MSGT_REQUESTS_FAILED"/>
						</font>
					</TD>
				</TR>
				<TR>
					<TD>
						<html:checkbox property="failEmail"/>
						<font id="fntOptions">
							<bean:message key="CB_GENERATE_EMAIL_NOTIFICATION"/>
						</font>
					</TD>
				</TR>
				<TR>
					<TD>
						<html:checkbox property="failComp"/>
						<font id="fntOptions">
							<bean:message key="CB_GENERATE_COMPLETION_NOTICE"/>
						</font>
					</TD>
				</TR>
			
				<TR> 
					<TD> 
						<br>
						<font id="fntOptions">
							<bean:message key="MSGT_STORED_ON_SERVER" arg0="<B>" arg1="</B>"/>										
						</font>
					</TD> 
				</TR> <%-- SOME VERTICAL SPACE --%>
			
			</table>


		</TD>
	</TR>
</TABLE>

<!-- HELP LINK JAVASCRIPT ---------------------------------------------------->
<SCRIPT language="javascript">
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Options_notification", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
</SCRIPT>
<!---------------------------------------------------------------------------->