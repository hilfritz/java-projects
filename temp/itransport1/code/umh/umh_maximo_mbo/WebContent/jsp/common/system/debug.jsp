<%@ page buffer="256kb" autoFlush="false" import="java.util.*, psdi.jsp.beans.*" %>

<HTML>
	<BODY>
	<CENTER>
		<h1>Debug Information</h1>
		<HR>
		<HEADING1>Session</HEADING1>
		<HR>
	</CENTER>


<%
	String[] vals = session.getValueNames();

	for (int i=0;i<vals.length;i++)
	{
		%>
		Session variable : <%=vals[i]%>
		 , Value : <%=session.getValue(vals[i])%><BR>
		<%
	}
%>
<BR>
<%
	Throwable t = (Throwable) session.getValue("lastException");
	if (t!=null)
	{
	%>
	<CENTER>
		<BR>
		<HR>
		<HEADING1>Last Exception</HEADING1>
		<HR>
	</CENTER><BR>
	<%= HTML.getStackTrace(t) %>
<%
	}
%>
	<CENTER>
		<BR>
		<HR>
		<HEADING1>Global InputField Registry</HEADING1>
		<HR>
	</CENTER><BR>
		
	<%= InputRegistry.dumpInputRegistryTable() %>
	
	<BR>
	<BR>

	<CENTER>
		<BR>
		<HR>
		<HEADING1>Application context</HEADING1>
		<HR>
	</CENTER>
<%
	Enumeration e = application.getAttributeNames();
		
	while(e.hasMoreElements())
	{
		String s = (String) e.nextElement();
		%>
		Application variable : <%= s%>
		 , Value : <%=application.getAttribute(s)%><BR>
		<%
	}
%>
	<CENTER>
		<BR>
		<HR>
		<HEADING1>Request Headers</HEADING1>
		<HR>
	</CENTER>
<%
	Enumeration e2 = request.getHeaderNames();
		
	while(e2.hasMoreElements())
	{
		String s = (String) e2.nextElement();
		%>
		Header Name : <%= s%>
		 , Value : <%= request.getHeader(s)%><BR>
		<%
	}
%>
	<CENTER>
		<BR>
		<HR>
		<HEADING1>Cookies</HEADING1>
		<HR>
	</CENTER>
<%
	Cookie[] c = request.getCookies();

	for (int i=0;i< c.length;i++)
	{
	%>
	Cookie : <%= c[i].getName()%><BR>
	<%
	}
%>

	<CENTER>
		<BR>
		<HR>
		<HEADING1>Versions</HEADING1>
		<HR>
	</CENTER>
	Java - <%= System.getProperties().get("java.version") %><BR>
	MXServer - <%= psdi.util.Version.getString() %><BR>
	Server OS - <%= System.getProperties().get("os.name") %><BR>

	</BODY>
</HTML>
