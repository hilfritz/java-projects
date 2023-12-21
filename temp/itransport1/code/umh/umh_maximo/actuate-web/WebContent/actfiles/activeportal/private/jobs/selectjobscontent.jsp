<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description: seletctJobs page - displays the list of job for the selected subpage.
	
	Supported URL parameters:
		subpage, used by ui:tabPanel as selectedTabParameter	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- TAG LIBRARIES 								 --%>
<%@ taglib uri="/actabpanel" prefix="ui" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- Expected JavaBeans:  --%>
<jsp:useBean id="userinfobean" 	class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session" />

<logic:notPresent name="listOfJobs">
	<jsp:useBean id="listOfJobs" class="java.util.Vector" scope="request"/>
</logic:notPresent>

<%-- HTML 			 --%>
<TABLE width=100% cellspacing=0 cellpadding=0 border=0>
<TR><TD>
	<html:form action="/selectjobs.do" scope="request" method="get">
		
		<SCRIPT>
			function gotoFolder(parentFolder,folderName)
			{
				document.forms[0].folder.value = parentFolder+folderName;
				document.forms[0].submit();
			}
		
			function changeTab(selectedTab)
			{
				document.forms[0].subpage.value = selectedTab;
				document.forms[0].submit();
			}
		</SCRIPT>
		
		<ui:tabPanel
			selectedTabParameter="subpage" defaultTab="_completed" >
				
			<ui:tabMiddle>
				<TD nowrap height=32 class="newCellInActiveTab">&nbsp;&nbsp;					
						<A href="javascript:changeTab(''{4}'');" class="lnkTab">
						<FONT class="lnkTab" 
							onMouseOver="this.className=''lnkTabHover'';"
							onMouseOut="this.className=''lnkTab'';">{0}</FONT>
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
			
			<ui:tab key="_scheduled">
				<bean:message key="TAB_SCHEDULES"/>
				<ui:content page="scheduledjob.jsp"/>
			</ui:tab>
			<ui:tab key="_pending" >
				<bean:message key="TAB_PENDING"/>
				<ui:content page="pendingjob.jsp"/>
			</ui:tab>
			
			<ui:tab key="_running" >
				<bean:message key="TAB_RUNNING"/>
				<ui:content page="runningjob.jsp"/>
			</ui:tab>
					
		</ui:tabPanel>
	</html:form>
</TD></TR>
</TABLE>



