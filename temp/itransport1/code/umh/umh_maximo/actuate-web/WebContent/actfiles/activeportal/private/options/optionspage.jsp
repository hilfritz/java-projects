<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		the options page
	
	Supported URL parameters:
		selectedTab, used by ui:tabPanel as selectedTabParameter	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>




<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/actabpanel" prefix="ui" %>

<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>



<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean"
	scope="session"/>
<%
	String rsseTabDisabled = " class=\"lnkTab\" ";
%>


<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<TABLE width=100% cellspacing=0 cellpadding=0 border=0><TR><TD>

<!---------------------------------------------------------------------------->
<!-- THE ONE AND ONLY HTML FORM ---------------------------------------------->
<!---------------------------------------------------------------------------->
<html:form action="/options" scope="session" method="post">
	
	<html:hidden property="selectedTab"/>
	<input type="hidden" name="previousTab" 
		value="<bean:write name="userOptionsActionForm" property="selectedTab"/>">
	



<ui:tabPanel
	selectedTabParameter="selectedTab">

	<ui:tabBegin>
		<SCRIPT>
			function changeTab(selectedTab)
			{
				document.forms[0].selectedTab.value = selectedTab;
				<logic:greaterThan name="userOptionsActionForm" property="securityIntegrationOption"
					value="1"> <%-- Disable tabs for - AC_RSSE_EXTERNAL_REGISTRATION --%>
					if (('notification' == selectedTab) || ('channels' == selectedTab))
						return;
					<%
						rsseTabDisabled = " disabled=\"disabled\" class=\"lnkTabDisabled\"";
					%>
				</logic:greaterThan>
				document.forms[0].submit();
				return true;
			}
		</SCRIPT>
	</ui:tabBegin>
	
	<ui:tabMiddle>
		<TD nowrap height=32 class="newCellInActiveTab">&nbsp;&nbsp;
			<A href="javascript: changeTab(''{4}'');" {2}>
				{0}
			</A>
		</TD>
		<TD width=15><IMG SRC=<html:rewrite page="/images/inactivetab_corner.gif"/> border=0></TD><TD width=1></TD>
	</ui:tabMiddle>
	<ui:tabMiddleSelected>
		<TD nowrap height=32 class="newCellActiveTab">&nbsp;&nbsp;
			<FONT class="lnkTabSelected">{0}</FONT>
		</TD>
		<TD width=15><IMG SRC=<html:rewrite page="/images/activetab_corner.gif"/> border=0></TD><TD width=1></TD>
	</ui:tabMiddleSelected>

	<ui:tab key="general" unselected="class=\"lnkTab\"">
		<bean:message key="TAB_GENERAL"/>
		<ui:content>
			<%@ include file="general.jsp" %>
		</ui:content>
	</ui:tab>
	
	<ui:tab key="notification" unselected="<%= rsseTabDisabled %>">
		<bean:message key="LBL_NOTIFICATION"/>
		<ui:content>
			<%@ include file="notification.jsp" %>
		</ui:content>
	</ui:tab>
	
	<ui:tab key="channels" unselected="<%= rsseTabDisabled %>">
		<bean:message key="LBL_CHANNELS"/>
		<ui:content>
			<%@ include file="channels.jsp" %>
		</ui:content>
	</ui:tab>

	<ui:tab key="about" unselected="class=\"lnkTab\"">
		<bean:message key="TAB_ABOUT"/>
		<ui:content>
			<%@ include file="about.jsp" %>
		</ui:content>
	</ui:tab>
	
</ui:tabPanel>

	<TABLE border="0" cellspacing="0" cellpadding="0">
		<TR>
			<TD style="PADDING-TOP: 5pt">
				<html:submit property="save">
					<bean:message key="BTN_SAVE" />
				</html:submit>
			</TD>
		</TR>
	</TABLE>

</html:form>
<!---------------------------------------------------------------------------->
<!-- THE END OF HTML FORM ---------------------------------------------->
<!---------------------------------------------------------------------------->
</TD></TR></TABLE>



