<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		the page
	
	Supported URL parameters:
		loadTab, used by actuate:tabPanel as selectedTabParameter	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>




<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/actabpanel" prefix="actuate" %>

<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>



<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean"
	scope="session"/>
<jsp:useBean id="createQueryActionForm" class="com.actuate.activeportal.forms.QueryActionForm"
	scope="request"/>

<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<TABLE width="100%" height="100%" cellspacing="0" cellpadding="0" border="0">
	<TR>
		<TD valign="top">



<%-- --------------------------------------------------------------------------
			THE ONE AND ONLY HTML FORM, netscape 4.7 requires this type comment
-------------------------------------------------------------------------- --%>
			<html:form action="/query/create" scope="request" method="post" 
				onsubmit="if (window.onSubmitValidate != null) return onSubmitValidate();">
				
				<html:hidden property="loadTab"/>
				<html:hidden property="saveTab"/>
				<html:hidden property="viewInNewWindow" value="true" />
				<input type="hidden" name="executableName" 
					value="<bean:write name="createQueryBean" property="dataSourceName"/>">
			
				<actuate:tabPanel
					selectedTab="<%= createQueryActionForm.getLoadTab() %>">
				
					<actuate:tabBegin>
						<SCRIPT>
							function changeTab(tab)
							{
								document.forms[0].loadTab.value = tab;
								if (window.onSubmitValidate != null)
								{
									if (onSubmitValidate())
										document.forms[0].submit();
								}
								else
								{
									document.forms[0].submit();
								}
							}
						</SCRIPT>
					</actuate:tabBegin>
					
					<actuate:tabMiddle>
						<TD nowrap height=32 class="newCellInActiveTab">&nbsp;&nbsp;
							<A href="javascript: changeTab(''{4}'');" class="lnkTab">
								<FONT class="lnkTab" 
									onMouseOver="this.className=''lnkTabHover'';"
									onMouseOut="this.className=''lnkTab'';">{3}. {0}</FONT>
							</A>
						</TD>
						<TD width=15><IMG SRC=<html:rewrite page="/images/inactivetab_corner.gif"/> border=0></TD><TD width=1></TD>
					</actuate:tabMiddle>
					<actuate:tabMiddleSelected>		
						<TD nowrap height=32 class="newCellActiveTab">&nbsp;&nbsp;
							<FONT class="lnkTabSelected">{3}. {0}</FONT>
						</TD>
						<TD width=15><IMG SRC=<html:rewrite page="/images/activetab_corner.gif"/> border=0></TD><TD width=1></TD>
					</actuate:tabMiddleSelected>
				
<%-- --------------------------------------------------------------------------
	CONTENT TAB
-------------------------------------------------------------------------- --%>
					<actuate:tab key="content">
						<bean:message key="query.create.tab.content"/>
						<actuate:content page="content.jsp"/>
					</actuate:tab>

<%-- --------------------------------------------------------------------------
	SORTING TAB
-------------------------------------------------------------------------- --%>
					<actuate:tab key="sorting">
						<bean:message key="query.create.tab.sorting"/>
						<actuate:content page="sorting.jsp"/>
					</actuate:tab>

<%-- --------------------------------------------------------------------------
	FILTERS TAB
-------------------------------------------------------------------------- --%>
<logic:equal name="createQueryBean" property="promptFilterPage"
	value="true">
					<actuate:tab key="filters">
						<bean:message key="query.create.tab.filters"/>
						<actuate:content page="filters.jsp"/>
					</actuate:tab>
</logic:equal>

<%-- --------------------------------------------------------------------------
	FINISH TAB
-------------------------------------------------------------------------- --%>
					<actuate:tab key="finish">
						<bean:message key="query.create.tab.finish"/>
						<actuate:content page="finish.jsp"/>
					</actuate:tab>
					
				</actuate:tabPanel>
			
			</html:form>

<%-- --------------------------------------------------------------------------
			THE END OF HTML FORM
-------------------------------------------------------------------------- --%>


		</TD>
	</TR>
</TABLE>

</TABLE> <!-- NO WAY !!!! -->

<jsp:include page="parameteradhocmenu.jsp" flush="true"/>
<jsp:include page="calendar.jsp" flush="true"/>