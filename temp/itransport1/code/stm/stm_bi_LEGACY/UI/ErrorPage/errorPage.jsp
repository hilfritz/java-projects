<%@ page isErrorPage="true" import="java.io.*" contentType="text/html"%>


<h3><b>ERROR Message:</b></h3><br>
<%=exception.getMessage()%>
<br>

<h3><b>StackTrace:</b></h3><br>
<%
	StringWriter stringWriter = new StringWriter();
	PrintWriter printWriter = new PrintWriter(stringWriter);
	exception.printStackTrace(printWriter);
	out.println(stringWriter);
	printWriter.close();
	stringWriter.close();
%>
