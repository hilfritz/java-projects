<%@ page language="java" import="itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>

<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>STM GIS Map</title>
<base target="main">
</HEAD>

<%@ include file="webaddress.jsp"%>

<FRAMESET ROWS="0,*" FRAMEBORDER="No" FRAMESPACING="0">

<FRAME NAME="TopFrame" SRC="ChkBookMark1.jsp" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>	

<FRAME NAME="BotFrame" SRC="http://136.10.1.232/website/STMMap/" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>	
</FRAMESET>
	


<NOFRAMES>
<BODY>
<P>This page required frames
</BODY>
</NOFRAMES>
</HTML>




