<%@ taglib uri="http://xmlns.oracle.com/bibeans/jsp" prefix="orabi" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=windows-1252"%>

<%-- Start synchronization of the BI tags --%>
<% synchronized(session){ %>
<orabi:BIThinSession id="bisession1_xxx"  configuration="__dynamic__" >
  <%--  Business Intelligence definition tags here --%>
  <orabi:FindMember id="findMember1" />
</orabi:BIThinSession>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <title>
      BI Beans JSP Page
    </title>
  </head>

  <orabi:BIBody>
    <form name="BIForm" method="POST"  action="findMember.jsp" >
      <%-- Insert your Business Intelligence tags here --%>
      <p/>
      <p/>

      <orabi:Render parentForm="BIForm" targetId="findMember1"/>
      <orabi:InsertHiddenFields biThinSessionId="bisession1" />
    </form>

  </orabi:BIBody>
</html>
<% } %>
<%-- End synchronization of the BI tags --%>
