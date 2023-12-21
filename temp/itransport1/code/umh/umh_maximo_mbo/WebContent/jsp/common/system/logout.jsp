<%-- Copyright 1999 PSDI and MRO.COM --%>
<%-- No alterations should be made to this file --%>

<%@ page import= "psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.*, psdi.util.* " %>

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<%
	MXSession mxs = (MXSession)session.getAttribute("MXSession");
	if (mxs != null)
	{
		pageContext.setAttribute("lastloginserver", mxs.getHost() + "/" + mxs.getServer(), pageContext.REQUEST_SCOPE);
		pageContext.setAttribute("lastloginusername", mxs.getUserName(), pageContext.REQUEST_SCOPE);
	}

	Authenticator.disconnect();
	session.removeAttribute("currentPage");
	session.removeAttribute("previousPage");
	session.invalidate();
%>
<jsp:forward page="../../common/system/login.jsp" />
