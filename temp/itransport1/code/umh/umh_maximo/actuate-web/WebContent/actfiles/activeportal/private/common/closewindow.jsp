<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description: Closes the current window if it is a new window
	
--%>

<%@ page contentType="text/html; charset=utf-8" %>

<%@ taglib uri="/struts-logic" prefix="logic" %>

<%
	com.actuate.reportcast.utils.beans.message.MessageItem __error_message_item = 		(com.actuate.reportcast.utils.beans.message.MessageItem)pageContext.getAttribute("__ERROR__MESSAGE", pageContext.REQUEST_SCOPE);
	if( __error_message_item != null )
	{
		__error_message_item.setStayInThisPage(true);
		pageContext.setAttribute("__ERROR__MESSAGE", __error_message_item, pageContext.REQUEST_SCOPE);

%>

	<jsp:include page="/private/common/errors/error.jsp" flush="true"/>
	<script>
		var curHistoryLength = parent.history.length;
		
		// If the DHTML Client frameset is embedded in another frame, then we are trying to go back using
		// that frame's history list. If the DHTMl Client frameset URL is the first one in the history list
		// of the embedding frame, the exit button will have no action.

		<logic:equal name="userinfobean" property="userAgent.IE" value="false">
			var emptyHistory = 2;
		</logic:equal>
		<logic:equal name="userinfobean" property="userAgent.IE" value="true">
			var emptyHistory = 1;
		</logic:equal>	
		if (curHistoryLength < emptyHistory)
		{
			parent.window.close();
		}
		else
		{
			var goBack = -1;
			parent.history.go( goBack );
		}
		
	</script>
<%
	}
%>
