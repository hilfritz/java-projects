<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description: Displays the error detail.
	
--%>

<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" scope="session" />

<%
	String __serverURL = (String) com.actuate.reportcast.utils.StaticFuncs.getPropertyValue(session.getAttribute("userinfobean"), "serverurl");
	String __volume = (String) com.actuate.reportcast.utils.StaticFuncs.getPropertyValue(session.getAttribute("userinfobean"), "volume");
	
	if(__serverURL == null)
	{
		__serverURL = (String)pageContext.getAttribute("serverURL", pageContext.SESSION_SCOPE);
	}
	if(__volume == null)
	{
		__volume = (String)pageContext.getAttribute("volume", pageContext.SESSION_SCOPE); 	
	}
	com.actuate.reportcast.utils.beans.message.MessageItem __error_message_item = 		(com.actuate.reportcast.utils.beans.message.MessageItem)pageContext.getAttribute("__ERROR__MESSAGE", pageContext.REQUEST_SCOPE);
	
	if(__error_message_item != null)
	{
		__error_message_item.setLocale(userinfobean.getLocale());
%>

<%@ taglib uri="/common" prefix="common" %>
	<Script Language="JavaScript">
		redirectURL = "<%= (__error_message_item.getRedirectURL() == null)?"":__error_message_item.getRedirectURL() %>";
		bRefreshTop = "<%= __error_message_item.getRefreshTopFrame() %>";
		bStayInThisPage = "<%= __error_message_item.isStayInThisPage() %>";

		<common:message id="msg1" baseName="com.actuate.reportcast.resources.ErrorMessages" messageItem="<%= __error_message_item %>" showAlert="true" />
<%
		if( msg1.getMessage() == null )
		{
%>
		<common:message baseName="com.actuate.activeportal.resources.ActivePortalResources" messageItem="<%= __error_message_item %>" showAlert="true" />
<%
		}
%>

		var errorMsg = "<%= msg1.getMessage() %>";
		if (errorMsg.indexOf("The specified user name or password is invalid") > -1) {
			window.close();
		}
		if (errorMsg.indexOf("Cannot find the specified file or folder") > -1) {
			window.close();
		}

		if ("false" == bStayInThisPage)
		{
			if(redirectURL != "")
			{
				if(bRefreshTop == "true")
				{
					top.location.href= redirectURL;
				}
				else
				{
					window.location.href = redirectURL;
				}	
			}
			else
			{
				if(window.history.length > 0)
				{
					top.history.back();
				}
				else
				{
					parent.window.close();
				}
			}
		}
	</Script>
<%
	}
%>