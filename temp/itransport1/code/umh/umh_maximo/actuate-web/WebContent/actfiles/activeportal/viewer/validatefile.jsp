<%
	com.actuate.reportcast.utils.beans.message.MessageItem message = null;
	com.actuate.reportcast.dstruct.FileFolder file = null;
	
	String sConnectionHandleToValidate = paramBean.getParameter("connectionhandle");
%>

<viewer:getPageCount authID="<%= sAuthID %>" volume="<%= sVolume %>" serverURL="<%= sServerURL %>" locale="<%= acLocale %>"
	connectionHandle="<%= sConnectionHandleToValidate %>" id="<%= sId %>" name="<%= sName %>" type="<%= sType %>" version="<%= sVersionId %>" />


<%-- 
	Now we need to see whether we have managed to retrieve the file details.
	If not then we display an error message and close this window if applicable
--%>

<%
	if (errorPageCount != null || connectError != null)
	{
		message = new com.actuate.reportcast.utils.beans.message.MessageItem();
		if (errorPageCount != null)
		{
			message.setKey(errorPageCount.getErrorCode());
			message.setLocale(acLocale.getJavaLocale());
			message.setMessage(errorPageCount.getDescription());
			// errorPageCount returns "&nbsp;" a converted "" when property null
			String value;
			value = errorPageCount.getProperty("PARAMETER1");
			if (!"&nbsp;".equals(value)) message.addArgument(value);
			value = errorPageCount.getProperty("PARAMETER2");
			if (!"&nbsp;".equals(value)) message.addArgument(value);
			value = errorPageCount.getProperty("PARAMETER3");
			if (!"&nbsp;".equals(value)) message.addArgument(value);
			value = errorPageCount.getProperty("PARAMETER4");
			if (!"&nbsp;".equals(value)) message.addArgument(value);
			value = errorPageCount.getProperty("PARAMETER5");
			if (!"&nbsp;".equals(value)) message.addArgument(value);
		}
		else
		{
			message.setKey("error.ConnectionError");
			message.setLocale(acLocale.getJavaLocale());
			message.setMessage(connectError.getDescription());
		}
	}
	
	if(message != null)
	{
		pageContext.setAttribute("__ERROR__MESSAGE", message, pageContext.REQUEST_SCOPE);
	}
%>

<jsp:include page="/private/common/closewindow.jsp" flush="true"/>
