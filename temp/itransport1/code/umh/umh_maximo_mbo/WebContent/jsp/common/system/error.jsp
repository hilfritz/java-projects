<%@ page isErrorPage="true" %>
<html>
<body>
<center><h1>Unexpected Exception</h1></center>
<HR>
<BR>
<pre>
The exception is :-<BR><BR> <%= exception.getMessage() %>
<%= psdi.jsp.beans.HTML.getStackTrace(exception) %>
</pre>
<BR>
<BR>
Report this error to your system administrator<BR>
<BR>
For more information, click <a href="../../common/system/debug.jsp">here </a>
<BR>

<a href="../../common/system/logout.jsp" >Logout</a>

</body>
</html>

