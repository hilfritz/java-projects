<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	
		included by optionsPage.jsp
		
	Accessed URL parameters:
		none	
-------------------------------------------------------------------------- --%>



<%-- --------------------------------------------------------------------------
	Expected JavaBeans: 
		userinfobean in optionsPage.jsp
		request[listOfChannels] from AcOptionsAction
-------------------------------------------------------------------------- --%>

<logic:notPresent name="listOfChannels">
	<jsp:useBean id="listOfChannels" class="java.util.Vector" scope="request"/>
</logic:notPresent>

<bean:size id="channelCount" name="listOfChannels"/>
 
<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>

<!---------------------------------------------------------------------------->
<!-- EMPTY FOLDER MESSAGE ---------------------------------------------------->
<!---------------------------------------------------------------------------->
<TABLE width="100%" border="0" cellspacing="0" cellpadding="10" class="propertysheet">
	<TR>
		<TD>

			<%-- FILTER TABLE --%>
			<table class="filter" border="0" cellspacing="0" cellpadding="8" width="100%">
				<TR><TD><TABLE cellSpacing="0" cellPadding="0" border="0">
				<TR>
					<TD nowrap>
						<font id="fntFilterElements">
							&nbsp;&nbsp;<bean:message key="FLT_FILTER"/>
						</font>
					</TD>
					<TD>
						<%-- TEXTFIELD: THE TEXTFIELD CONTAINING THE FILTER STRING --%>
						<html:text property="filter" style="width: 120px" 
							styleClass="optionPageInput"
							onkeypress='clickOnEnter(event,this.form.applyFilter)' />
					</TD>
					<TD></TD>
					<TD nowrap>
						&nbsp;
						<%-- BUTTON: APPLY SUBMITS THE MAIN FORM --%>
						<html:submit property="applyFilter" styleClass="fntFilterElements">
							<bean:message key="BTN_APPLY"/>
						</html:submit>
						<%-- BUTTON: CLEAR RESETS UI ELEMENT STATES --%>
						<html:submit property="resetFilter" styleClass="fntFilterElements">
							<bean:message key="BTN_CLEAR"/>
						</html:submit>
					</TD>
					<TD width=100%>&nbsp;</TD>
				</TR>
				</TABLE></TD></TR>
			</table>

			<logic:equal name="channelCount" value="0">
				<%
					String arg0 = "<b>" + userinfobean.getUserid() + "</b>";
				%>				  
				<table width="100%" border="0" cellspacing="3" cellpadding="3">
					<TR width="100%">
						<TD>
							<br>
							<font id="fntChannelDetail">
								<bean:message key="MSGT_NO_CHANNELS" arg0="<%= arg0 %>"/>
							</font>
							<br><br>
						</TD>
					</TR>
				</table>
			</logic:equal>

			
			<logic:notEqual name="channelCount" value="0">


				<table width="100%" border="0" cellspacing="0" cellpadding="3">
					<TR id="colorBG">
						<TD width="25%" nowrap>
							<font id="fntOptionsbar">
								<bean:message key="COLT_CHANNEL_NAME"/>
							</font>
						</TD>
						<TD width="65%" nowrap>
							<font id="fntOptionsbar">
								<bean:message key="COLT_CHANNEL_DESCRIPTION"/>
							</font>
						</TD>
						<TD width="10%" nowrap>
							<font id="fntOptionsbar">
								<bean:message key="COLT_SUBSCRIBE"/>
							</font>
						</TD>
					</TR>
	
	
					<%-- ITERATE THROUGH THE LIST OF ALL CHANNELS --%>
					<logic:iterate id="channel" type="com.actuate.schemas.Channel"
						indexId="index" name="listOfChannels">
						<%
						%>
						<TR>
							<TD width="10%">
								<font id="fntOptions">
									<bean:write name="channel" property="name"/>
								</font>
							</TD>
							<TD width="85%">
								<font id="fntOptions">
									<bean:write name="channel" property="description"/>
								</font>
							</TD>
							<TD width="5%" align="right">
								<% String subscriptionCheckbox = "subscription["+index.toString()+"]"; %>
								<html:checkbox property="<%= subscriptionCheckbox %>" />
							</TD>
						</TR>
					</logic:iterate>
				
	
				</table>



			</logic:notEqual>



		</TD>
	</TR>
</TABLE>

<!-- HELP LINK JAVASCRIPT ---------------------------------------------------->
<SCRIPT language="javascript">
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Options_channels", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
</SCRIPT>
<!---------------------------------------------------------------------------->