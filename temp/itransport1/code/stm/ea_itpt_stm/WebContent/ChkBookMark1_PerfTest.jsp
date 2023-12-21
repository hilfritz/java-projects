<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>STM GIS Map</title>
<base target="main">
</HEAD>

<%@ include file="webaddress.jsp"%>

<% 
	session.setAttribute("userId", "statadmin");
	session.setAttribute("password", "stat");
	session.setAttribute("deptId", "STAT");
	session.setAttribute("accLevel","1");
	session.setMaxInactiveInterval(Integer.parseInt("1200"));

%>

<FRAMESET ROWS="0,*" FRAMEBORDER="No" FRAMESPACING="0">
<FRAME NAME="TopFrame" SRC="ChkBookMark1_PerfTest.jsp" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>	
<FRAME NAME="BotFrame" SRC="http://136.10.1.232/website/STMMap/" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>	
</FRAMESET>

<NOFRAMES>
<BODY>

P>
</BODY>
</NOFRAMES>
</HTML>


