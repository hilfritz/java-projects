<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	
		The edit sync/async job page
	
	Supported URL parameters:
		selectedTab, used by ui:tabPanel as selectedTabParameter
		jobType=sync/async
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.utils.*" %>


<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/actabpanel" prefix="ui" %>

<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" scope="session"/>

<%
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale();
%>	

<% 
	String jobType = request.getParameter("jobType");
	if (jobType != null)
		pageContext.setAttribute("jobType", jobType, pageContext.SESSION_SCOPE);	// needed from the action class
	else {
		jobType = (String)pageContext.getAttribute("jobType", pageContext.SESSION_SCOPE);
		if (jobType == null) {
			jobType = "sync";
			pageContext.setAttribute("jobType",jobType,pageContext.SESSION_SCOPE);	// needed from the action class
		}
	}
	
	String target = "submitjob";
%>

<logic:equal name="jobType" value="sync">
	<% target = "executereport"; %>
</logic:equal>

<SCRIPT>
// function used specific to this page
var enterPressed = false;

function onSubmitValidate()
{
	if (enterPressed)
	{
		enterPressed = false;
		return false;
	}
	return true;
}

</SCRIPT>

<html:form action="<%=target%>" name="AcSubmitJobActionForm" type="com.actuate.activeportal.forms.AcSubmitJobActionForm"
	 scope="session" onsubmit="return false;">

<html:hidden property="postback"/>

<html:hidden property="jobType"/>
<html:hidden property="selectedTab"/>
<html:hidden property="invokeSubmit"/>
<html:hidden property="inputfile"/>

<logic:present parameter="__previewMode">
<html:hidden property="__previewMode" value="true"/>
</logic:present>


<TABLE width="100%" border="0" cellspacing="0" cellpadding="0"> <!-- THIS IS EXTRA TABLE FOR NETSCAPE 4.7, calendar.jsp caused this -->
	<TR><TD>
<ui:tabPanel selectedTabParameter="selectedTab">
	
	<ui:tabBegin>
		<script>
			function changeTab(selectedTab)
			{
				document.forms[0].selectedTab.value = selectedTab;
				struts_submitJob(document, false);
			}

			function changeJobType(jobType)
			{
				document.forms[0].jobType.value = jobType;
				document.forms[0].selectedTab.value = "0";
				struts_submitJob(document, false);
			}

			function setDisabled(control,value)
			{
				setControlDisabled(control,value);
			}
		</script>
	</ui:tabBegin>

	<ui:tabMiddle>
		<TD nowrap class="newCellInActiveTab">&nbsp;&nbsp;
			<A href="javascript: changeTab(''{1}'');" class="lnkTab">
				<FONT class="lnkTab" 
					onMouseOver="this.className=''lnkTabHover'';"
					onMouseOut="this.className=''lnkTab'';">{0}</FONT>
			</A>
		</TD>
		<TD width=15><IMG SRC=<html:rewrite page="/images/inactivetab_corner.gif"/> border=0></TD>
		<TD width=1>&nbsp;</TD>
	</ui:tabMiddle>
	<ui:tabMiddleSelected>		
		<TD nowrap class="newCellActiveTab">&nbsp;&nbsp;
			<FONT class="lnkTabSelected">{0}</FONT>
		</TD>
		<TD width=15><IMG SRC=<html:rewrite page="/images/activetab_corner.gif"/> border=0></TD>
		<TD width=1>&nbsp;</TD>
	</ui:tabMiddleSelected>



	<logic:equal name="jobType" value="async">
		<ui:tab><bean:message key="TAB_SCHEDULE"/></ui:tab>
		<ui:content page="schedule.jsp"/>
	</logic:equal>

	<ui:tab><bean:message key="TAB_PARAMETERS"/></ui:tab>
	<ui:content page="parameters.jsp"/>

	<logic:equal name="jobType" value="sync">
		<logic:notPresent parameter="__previewMode">
			<ui:tab><bean:message key="TAB_SAVE_AS"/></ui:tab>
			<ui:content page="saveas.jsp"/>
		</logic:notPresent>
	</logic:equal>

	<logic:equal name="jobType" value="async">
		<ui:tab><bean:message key="TAB_OUTPUT"/></ui:tab>
		<ui:content page="output.jsp"/>
	</logic:equal>

	<ui:tabEnd>
		<TD nowrap="nowrap" width=100%>
			<DIV align=right>
				<logic:notPresent parameter="__previewMode">
				<logic:equal name="jobType" value="async">
					<html:link href="javascript:changeJobType('sync');" styleClass="lnkRequestType" >
						<bean:message key="LNK_SIMPLE_REQUEST"/>
					</html:link>
					&nbsp;
					<font id="fntDisabledLink">
						<bean:message key="LNK_BACKGROUND_JOB"/>
					</font>
				</logic:equal>
				<logic:equal name="jobType" value="sync">
					<font id="fntDisabledLink">
						<bean:message key="LNK_SIMPLE_REQUEST"/>
					</font>
					&nbsp;
						<html:link href="javascript:changeJobType('async');" styleClass="lnkRequestType">
							<bean:message key="LNK_BACKGROUND_JOB"/>
						</html:link>
				</logic:equal>
				</logic:notPresent>

				&nbsp;
				<html:button property="do_submitjob" accesskey="S" onclick=
					'javascript:struts_submitJob(document, true);'>
					<bean:message key="BTN_SUBMIT_REQUEST"/>
				</html:button>
			</DIV>
		</TD>
	</ui:tabEnd>

</ui:tabPanel>

<TABLE width="100%" border="0" cellspacing="0" cellpadding="0">
<TR>
<TD height="36">
	<DIV align=right>
		<html:button property="do_submitjob" accesskey="S" onclick=
					'javascript:struts_submitJob(document, true);'>
					<bean:message key="BTN_SUBMIT_REQUEST"/>
		</html:button>
	</DIV>
</TD>
</TR>
</TABLE>

	</TD></TR>
</TABLE>	<!-- THIS IS EXTRA TABLE FOR NETSCAPE 4.7 -->


</html:form>

<jsp:include page="/private/query/parameteradhocmenu.jsp" flush="true"/>
<jsp:include page="calendar.jsp" flush="true"/>
