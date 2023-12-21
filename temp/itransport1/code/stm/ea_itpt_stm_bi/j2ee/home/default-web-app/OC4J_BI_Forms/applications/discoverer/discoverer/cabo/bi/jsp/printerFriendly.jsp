<%@ taglib uri="http://xmlns.oracle.com/bibeans/jsp" prefix="orabi" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=windows-1252"%>

<%-- Start synchronization of the BI tags --%>
<% synchronized(session){ %>
<orabi:BIThinSession id="bisession1_xxx"  configuration="__dynamic__" >
  <%--  Business Intelligence definition tags here --%>
  <orabi:PrinterFriendlyView id="builtin_prnFriendly1" />
</orabi:BIThinSession>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <title>
      BI Beans JSP Page
    </title>
  </head>

  <orabi:BIBody>
    <form name="BIForm" method="POST"  action="printerFriendly.jsp" >
      <orabi:InitBITags parentForm="BIForm"/>    
      <%-- Insert your Business Intelligence tags here --%>
      <orabi:Render targetId="builtin_prnFriendly1" />
      <%-- The InsertHiddenFields tag adds state fields to the parent form tag --%>
      <orabi:InsertHiddenFields biThinSessionId="bisession1" />
    </form>

  </orabi:BIBody>
</html>
<% } %>
<%-- End synchronization of the BI tags --%>
