<!-- begin jsp\common\system\menubar_popup.jsp-->
<%--
*************************************************************************************
Name:	menubar_popup.jsp

Menu Area for lookups and dialogs.

Copyright 2001 MRO Software
*************************************************************************************
--%>
<%-- Menu Bar --%>

<psdi:handlerequest classname="psdi.jsp.common.ApplinkHandler" />

<%	
	String reqURI = (String) request.getRequestURI();
	String lastURI = (String) session.getValue("previousURI");
	
	int slash = reqURI.lastIndexOf("/") + 1;
	int dot = reqURI.lastIndexOf(".");
	String pageName = reqURI.substring(slash, dot);
	String helpLink = null;
	
	String helpURL = "../../help";
	javax.naming.InitialContext ctx = null;
	try
	{
		ctx = new javax.naming.InitialContext();
		helpURL = (String)ctx.lookup("java:comp/env/helpurl");
	}
	catch (Exception ex)
	{
		// Ignore exception. Stack tarce is not printed here
		// because of backward compatibility with Release 5.1
	}
	finally
	{
		try {
			if (ctx != null) ctx.close();
		} catch (Exception ex) { }
	}
	
	if (reqURI.indexOf("common") > -1)
	{
		helpLink = helpURL + "/common/" + Util.getApp(reqURI).toLowerCase() + "/" + pageName + ".htm";	
	}
	else
	{
		helpLink = helpURL + "/" + Util.getApp(reqURI).toLowerCase() + "/" + pageName + ".htm";	
	}

	SAContext lastSac = null;
	
	SAContext sac = null;
	
	sac = SAContext.get(session, reqURI);
	
	if (!Util.isNull(lastURI))
		lastSac = SAContext.get(session, lastURI);

		
%>

<%@ include file="../../common/system/popupsupport.jsp" %>



<!-- end jsp\common\system\menubar_popup.jsp-->