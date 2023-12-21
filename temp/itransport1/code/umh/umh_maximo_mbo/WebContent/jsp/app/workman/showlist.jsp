<!-- begin jsp\app\workman\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Normally, this would be the Results tab in a regular app, but in the case of Assignment 
Manager, the Results table would be identical to the Work List on the main tab, so there 
was no need for it.  However, the app was trying to return to the Results tab when one 
tried to go *back* to the Search tab from the main page, which couldn't work because the 
tab doesn't exist.  The solution is to have this file which bounces the app to the main 
page when Find is clicked.  Since the page exists, the return to the Search tab also now 
works correctly.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>


<%
String thePage = "main.jsp";	
Util.setSelectedTab(pageContext,"search","qbe");
%>

<form name="mainForm" action="<%=thePage%>" method="post" >
</form>
				
<SCRIPT LANGUAGE="JavaScript">

function redirect()
{
	document.mainForm.submit();
}

window.onload = redirect();

</SCRIPT>


<!-- end jsp\app\workman\showlist.jsp. -->
