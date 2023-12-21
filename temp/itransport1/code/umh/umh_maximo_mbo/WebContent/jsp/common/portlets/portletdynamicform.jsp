<!-- begin jsp\common\portlet\portletdynamicform.jsp. -->

<%-- 
*********************************************************************************************************
Name: portletdynamicform.jsp

This page is called when a portlet is maximised or minimised. This page gets redrawn

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*"%> 
<html>
<body>

<%			
		String sAction 		= request.getParameter("resizeAction");	//What action Min or Max
		String sPortletId 	= request.getParameter("portletid");	//id of the portlet

		//Set the size of the portlet
		if(sAction != null && sPortletId != null)
		{
			Hashtable htPortlets = (Hashtable)session.getAttribute("portletinfo");
			Properties props = (Properties)htPortlets.get(sPortletId); 
			props.setProperty("size",sAction);
			htPortlets.put(sPortletId,props);
			session.setAttribute("portletinfo",htPortlets);
		}

%>
	<form name='dynamicForm' id='dynamicForm' method='post' action='portletdynamicform.jsp'>
		<input type='hidden' name='resizeAction' value="value">
		<input type='hidden' name='layoutid' value="value">
	</form>
</body></html>

<!-- end jsp\common\system\dynamicform.jsp. -->
