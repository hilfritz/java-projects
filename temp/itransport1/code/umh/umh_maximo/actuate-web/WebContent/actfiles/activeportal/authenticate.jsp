<%--
	Instantiate the parameter handler and the cookie handler beans.

	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>

<%@ page import="
	java.io.File,
	java.util.Vector,
	java.util.Locale,
	java.util.TimeZone,
	java.util.LinkedList,
	java.net.URL,
	com.actuate.reportcast.common.AcConstants,
	com.actuate.reportcast.dstruct.ErrorObject,
	com.actuate.reportcast.utils.UserMap,
	com.actuate.reportcast.utils.AcLocale,
	com.actuate.reportcast.utils.AcTimeZone,
	com.actuate.reportcast.utils.StaticFuncs,
	com.actuate.reportcast.utils.LocaleManager,
	com.actuate.reportcast.utils.TimeZoneManager,
	com.actuate.reportcast.utils.ParamHandlerBean
" %>

<% com.actuate.reportcast.dstruct.ErrorObject connectError = null; %>
<jsp:useBean id="cookieBean" scope="request" class="com.actuate.reportcast.utils.CookieHandlerBean" />
<jsp:useBean id="paramBean" scope="request" class="com.actuate.reportcast.utils.ParamHandlerBean" />

<%-- Set the request in the beans --%>
<jsp:setProperty name="paramBean" property="request" value="<%= request %>" />
<jsp:setProperty name="cookieBean" property="request" value="<%= request %>" />


<%-- Instantiate the login tag handler --%>
<%@ taglib uri="/login" prefix="login" %>

<%-- Fix for TOMCAT that incorrectly processes the http command [OPTIONS <file_resource>] command --%>
<%
	String sMethod = request.getMethod();
	if (sMethod.equalsIgnoreCase("OPTIONS"))
	{
		response.sendError(HttpServletResponse.SC_OK, "Accept: GET, HEAD, POST, PUT, DELETE, TRACE, OPTIONS");
		return;
	}
%>

<%--
	Declare variables for authentication id, volume and serverurl.
	These variables will be used by all the other pages.
--%>

<%
    long lTimerAuthenticate = System.currentTimeMillis(); // TIMING ISSUES
	boolean isVolumeAdmin = true;

	// Retrieve any available parameters from the url.
	String sAuthID = null;
	String sDesignation = null;
	String sLoginID = paramBean.getParameter("userID");
	String sPassword = paramBean.getParameter("password");

	// --Start Portlet support
	String sPrefix = paramBean.getParameter("sessionID");
	if ( sPrefix != null )
	{
		//build the key - currently it is the session id
		sPrefix = session.getId();
		com.actuate.activeportal.portlet.PasswordBean pb;
		pb = (com.actuate.activeportal.portlet.PasswordBean) com.actuate.activeportal.portlet.SessionEmulator.getInfo(sPrefix);
		if (pb != null)
		{
			sLoginID = pb.getUserid();
			sPassword = pb.getPassword();
			com.actuate.activeportal.portlet.SessionEmulator.resetInfo(sPrefix);
		}
	}
	// --End Portlet support
		
	String sVolume = paramBean.getParameter("volume");
	String sServer = paramBean.getParameter("server");
	String sServerURL = paramBean.getParameter("serverURL");
	String sSystemName = paramBean.getParameter("systemName");
	String sDaemonURL = paramBean.getParameter("daemonURL");
	boolean bForceLogin = (new Boolean(paramBean.getNonNullParameter("forceLogin"))).booleanValue();
	String sUserHomeFolder = null;
	UserMap userMapObj = null;
	// HANDLE LOCALES IN THIS BLOCK HERE
	LocaleManager lm = LocaleManager.instance();
	TimeZoneManager tzm = TimeZoneManager.instance();

    if (sLoginID != null)
    {
        bForceLogin = true;
    }

    %>
    
  	<%--  check if Struts enabled --%>
	
	<jsp:useBean id="struts_enabled" scope="application" class="java.lang.String"/>

	<% 
		String loginurl;
		boolean basicDisabled;
		
		basicDisabled=true;
	%>
    	<login:login id="login" userID="<%= sLoginID %>" password="<%= sPassword %>" server="<%= sServer %>" force="<%= bForceLogin %>" disableBasicAuthentication="<%= basicDisabled %>" />
	<%
		if (errorLogin != null)
	    {
		        //redirect the browser back to the login page
		        String sErrorCode = errorLogin.getErrorCode();
		        
				String targeturl=HttpUtils.getRequestURL(request)+"?"+request.getQueryString();
			        
				session.removeAttribute("targeturl");
				
				session.setAttribute("targeturl",targeturl);
				
				response.sendRedirect(StaticFuncs.resolveURL(request, "/login.jsp") + paramBean.createQueryString() + "&errorMessage=" + StaticFuncs.encode(errorLogin.getMessage()) + "&errorcode=" + sErrorCode);
				return;
		}
	%>
		
	<%	
    if (!login.isUserCached())
    {
        // ATTN: FLUSH OUT ALL OLD SESSION ENTRIES WHEN A NEW LOGIN IS PERFORMED
        StaticFuncs.removeAttribute(session, "AcLastVisitedFolder");
        StaticFuncs.removeAttribute(session, "AcFilesFoldersFilter");
        StaticFuncs.removeAttribute(session, "AcFilesFoldersTypeFilter");
        
        // Remove current working folder from session - Volume Admin Issue # 44777
        StaticFuncs.removeAttribute(session, "currentWorkingFolder");
    }

    if( sDaemonURL != null )
        userMap.setDaemonURL(sDaemonURL);

    //Update all the variables with the values returned by this tag..
    sAuthID = userMap.getAuthID();
    sVolume = userMap.getVolume();
    sServerURL = userMap.getServerURL();
    sLoginID = userMap.getUserName();
    sDesignation = userMap.getDesignation();
    sUserHomeFolder = userMap.getHomeFolder();
    sPassword = userMap.getPassword();
    sDaemonURL = userMap.getDaemonURL();

    // exposing the user map object so that methods can be called on it to get infomation.
    userMapObj = userMap;
    AcLocale acLocale = userMap.getLocale();
    Locale lLocale = acLocale.getJavaLocale();
    AcTimeZone tzTimeZone = userMap.getTimeZone();


    StaticFuncs.setSystemName(sServerURL, sSystemName);


    // NOTE: JSP RC ONLY (This must be done everytime the login tag is successfully invoked
    // implying that random access to any page will load cookie settings into session)
    cookieBean.loadJsprcBrowserSettings(response, session, acLocale, tzTimeZone);

    if (paramBean.getParameter("servlet_redirect") != null)
    {
        String sRedirect = paramBean.getParameter("servlet_redirect");
        response.sendRedirect(sRedirect);
    }

	// READ VALUE(S) FROM SESSION IF NOT YET INITIALIZED
	if (sPassword == null)
		sPassword = (String) StaticFuncs.getAttribute(session, "password");

	{ // PROTECTED BLOCK FOR ASSIGNING 'sUserHomeFolder'
		String s = (String) StaticFuncs.getAttribute(session, "homeFolder");
		if (s != null) sUserHomeFolder = s;
		if (sUserHomeFolder == null)  sUserHomeFolder = "/";
	}

	// READ VALUE OF SYSTEM NAME
	if (sSystemName == null)
		sSystemName = StaticFuncs.getSystemName(sServerURL);
 %>

 <%@ include file="/common/inithelp.jsp" %>

