<%-- Copyright 2001 MRO Software, Inc. --%>
<%-- No alterations should be made to this file --%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>
<psdi:handlerequest classname="psdi.jsp.common.Header" />

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<%@ page import= "psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.*" %>

<%
	if ( !Login.IsConnect(Authenticator,request))
	{ 
%>
		<jsp:forward page="../../common/system/login.jsp" />
<%
		return;
	}

	SAContext saContext = SAContext.get(request);


	// begin - code added for punchout capability
	response.setHeader("Pragma", "No-cache");
	response.setDateHeader("Expires", 0);
	response.setHeader("Cache-Control", "no-cache");
	// end - code added for punchout capability


	if (!saContext.canAccessApp())
	{
		request.getSession().putValue("MXMessage", Resource.getMessage(request, "jspmessages", "noaccesstoapp"));
		String returnPage = (String)request.getSession().getValue("previousURI");
		session.removeAttribute("AppLink");

		if (returnPage == null || Util.getApp(returnPage).equalsIgnoreCase("startcenters"))
		{
			Login.showMainPage(pageContext);
		}
		else
		{
			response.sendRedirect(response.encodeURL(returnPage));
		}
		return;
	}

	if (Lookup.determineLookupPage(pageContext))
	{
		out.flush();
		return;
	}
	
	if (Longdesc.CallLongdescPage(pageContext))
	{
		out.flush();
		return;
	}

	if (Util.isParam(request, "clickmessage"))
	{
		session.setAttribute("NavMessage", request.getParameter("clickmessage"));
	}

%>

