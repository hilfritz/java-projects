<%-- Copyright 1999 PSDI and MRO.COM --%>
<%-- No alterations should be made to this file --%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>
<psdi:handlerequest classname="psdi.jsp.common.Header" />

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<%@ page import= "psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.*" %>
<%

	String registeringUser = (String) session.getAttribute("registeringUser");
	if ( (!Util.isNull(registeringUser) && !Util.getApp(request.getRequestURI()).equals("LOOKUP") ) || !Login.IsConnect(Authenticator,request) )
	{
		JspWriter writer = pageContext.getOut();
		writer.println("<script language='JavaScript'>");
		writer.println("	top.window.location = \"../../common/system/login.jsp\";");
		writer.println("</script>");
		return;
	}

	SAContext saContext = SAContext.get(request);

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
			Util.sendRedirect(pageContext, response.encodeURL(returnPage));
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


<html xmlns:mro>

<style>

@media all
{
mro\:iframez {position:absolute; behavior: url(<%= request.getContextPath() %>/jsp/javascript/winlessmovable.htc);}
.iframez{background:#80A0C0 ; border:1px solid black; position:absolute; cursor:hand; color:black}
.iframepage{background:#80A0C0 ; border:1px solid black; cursor:hand; color:black;}
}

</style>


