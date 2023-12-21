<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>
 <%@ page import= "psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.*" %>
	   <jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<%
	if ( !Login.IsConnect(Authenticator,request) )
	{
		JspWriter writer = pageContext.getOut();
		writer.println("<script language='JavaScript'>");
		writer.println("	top.window.location = \"../../common/system/login.jsp\";");
		writer.println("</script>");
		return;
	}
	else
	{	%>


<%
	String retLink = (String)session.getAttribute("currentURI")+ "?runningreports=1";
	if (retLink == null || psdi.jsp.util.Util.getApp(retLink).equals("STARTCENTERS"))
	{
		retLink = "../startcenters/startcenter.jsp";
	}

%> 

<SCRIPT LANGUAGE="JavaScript">



	function redirect()
	{
		var loc = document.location.search;
		var ht = window.screen.availHeight - (window.screen.availHeight * .1);
		var wdth = window.screen.availWidth - (window.screen.availWidth * .25);
		
		x = (window.screen.width - wdth) / 2;
		y = (window.screen.height - ht) / 2;
		newWin = window.open("../../common/reports/runreport.jsp" + loc, "_blank", "toolbar=yes,location=no, menubar=yes, resizable=yes, scrollbars=yes, status=yes, titlebar=no");
		newWin.resizeTo(wdth,ht);
		newWin.moveTo(x,y);
				
		document.location="<%=retLink%>";
		
	}

	<% session.setAttribute("focusoff","true"); %>	
	window.onload = redirect;
</SCRIPT>

<%	}	%>