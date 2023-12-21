<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.security.*,
		  psdi.server.*, psdi.util.*, ste.umh.crypt.*"%>

<%@ include file="ipAddr.jsp" %>
<%
   String saltkey="P@$$w0rd";
%>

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

     //?username=<%= Authenticator.getUserName() %>&password=<%= password %>
%> 

<SCRIPT LANGUAGE="JavaScript">



	function redirect()
	{
		var loc = document.location.search;
		var ht = window.screen.availHeight - (window.screen.availHeight * .1);
		var wdth = window.screen.availWidth - (window.screen.availWidth * .25);
		
		x = (window.screen.width - wdth) / 2;
		y = (window.screen.height - ht) / 2;
		newWin = window.open("https://<%= ip %>:443/user/checkuser/?username=<%= AESCrypt.encrypt(Authenticator.getUserName(), saltkey) %>&password=<%= AESCrypt.encrypt(password, saltkey) %>" + loc, "_blank", "toolbar=yes,location=no, menubar=yes, resizable=yes, scrollbars=yes, status=yes, titlebar=no");
				
		document.location="<%=retLink%>";
		
	}

	<% session.setAttribute("focusoff","true"); %>	
	window.onload = redirect;
</SCRIPT>

<%	}	%>
