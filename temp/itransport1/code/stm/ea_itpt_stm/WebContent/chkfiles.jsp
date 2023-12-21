<%-- hello2.jsp --%>
<%
String file=request.getParameter("file");
out.println("f1="+file);
out.println("f2="+file);
out.flush();
//out.close();
%>

