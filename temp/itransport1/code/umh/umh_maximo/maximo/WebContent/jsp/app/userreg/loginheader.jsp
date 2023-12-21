<!-- begin jsp\app\userreg\loginheader.jsp-->
<%-- Copyright 1999 PSDI and MRO.COM --%>
<%--
*************************************************************************************
Name	:	loginheader.jsp
Author	:	Rajesh Gopalakrishnan

This is an include in userreg.jsp and is used to connect to MXServer
behind the scenes by the user registration wizard.
This serves as a header file and is used only by userreg.jsp.

*************************************************************************************
Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>



<%@ page import= "psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.*" %>
<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>


<%
Header.handleRequest(pageContext);
if(!Authenticator.isConnected())
{
        //Set the registeringUser in session, this attribute is checked in Login class.
        session.setAttribute("registeringUser", "true");

        Header.handleRequest(pageContext);

	HttpSession s = request.getSession();

	Authenticator.setSession(s);

        String reghost = request.getParameter("server");
	String reglogin = System.getProperty("mxe.system.reguser");
	String regpasswd = System.getProperty("mxe.system.regpassword");

	if ( Util.isNull(reglogin))
		reglogin = Resource.getMessage(request,"jspsettings","mxe.system.reguser");
	if ( Util.isNull(regpasswd))
		regpasswd = Resource.getMessage(request,"jspsettings","mxe.system.regpassword");

      if (reghost==null) { //session timeout
          String mainPage = "../../common/system/login.jsp?sessiontimeout=1";
          Util.sendRedirect(request, response, mainPage);
      }

	Authenticator.setHost(reghost);


	Authenticator.setUserName(reglogin);


	Authenticator.setPassword(regpasswd);

        Authenticator.connect(request,false);
}
%>

<%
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

%>
<!-- end jsp\app\userreg\loginheader.jsp-->
