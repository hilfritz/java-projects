<!-- begin jsp\common\ecatalog\retryrequest.jsp-->
<%--
*************************************************************************************
Name	:	retryrequest.jsp
	
Page displayed to user if they want to retry or cancel the initial catalog request

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.common.ecatalog.*" %>
<%@ include file="../../common/ecatalog/header.jsp" %>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<style type="text/css">
<!--
a:link {color: #000000}
a:visited {color: #000000}
a:hover {color: #336699}
a:active {color: #336699}
.hdr1 {  font-family: Arial, Helvetica, sans-serif; font-size: 12px; font-style: normal; font-weight: bold; color: #000000}
body {  font-family: Arial, Helvetica, sans-serif; font-size: 11px; font-style: normal; font-weight: normal; color: #000000; background-color: #FFFFFF}
table {  font-family: Arial, Helvetica, sans-serif; font-size: 11px; font-style: normal; font-weight: normal; color: #000000; background-color: #FFFFFF}
.hdr2 {  font-family: Arial, Helvetica, sans-serif; font-size: 11px; font-style: normal; line-height: normal; font-weight: bold; color: #336699}
.hdr3 {  font-family: Arial, Helvetica, sans-serif; font-size: 11px; font-style: italic; font-weight: bold; color: #000000}
.dividerline1 {  line-height: 1px; background-color: #CCCCCC; height: 1px}
.hdrerror1 {  font-family: Arial, Helvetica, sans-serif; font-size: 12px; font-style: normal; font-weight: bold; color: #CC6600; line-height: 18px}
.spacerrow1 {  line-height: 10px; height: 10px}
-->
</style>
</head>

<body><br><br>
<table width="575" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr> 
    <td><span class="hdrerror1">The system was unable to establish a link with 
      the catalog provider.</span>      <br>
      If your MAXIMO is configured for electronic procurement, you can 
    <a href="initiateframe.jsp?catalog=<%=request.getParameter("catalog")%>">retry</a>.
    Click <a href="initiaterequest.jsp?exit=true" target="_top">cancel</a> to
    return to the previous page.</td>
  </tr>
  <tr> 
    <td height="25"><p align="center"><em><font color="#FF0000">Error: <%=InitiateRequest.getErrorMessage(pageContext)%>
    </font></em><font color="#FF0000"> </font></p></td>
  </tr>
  <tr> 
    <td>If you have not already configured MAXIMO for electronic commerce, read
      how  below.</td>
  </tr>
  <tr> 
    <td class="dividerline1">&nbsp;</td>
  </tr>
  <tr> 
    <td class="spacerrow1">&nbsp;</td>
  </tr>
  <tr> 
    <td class="hdr1">MAXIMO Procurement Solutions - for Your Company</td>
  </tr>
  <tr> 
    <td>&nbsp;</td>
  </tr>
  <tr> 
    <td class="hdr2">MAXIMO Extended Enterprise</td>
  </tr>
  <tr> 
    <td>Extend your MRO supply chain processes outside 
      your &quot;four walls&quot; to collaborate more efficiently with suppliers.</td>
  </tr>
  <tr> 
    <td>&nbsp;</td>
  </tr>
  <tr> 
    <td> 
      <table width="96%" border="0" cellspacing="0" cellpadding="2" align="right">
        <tr valign="top"> 
          <td nowrap class="hdr3" align="right">MAXIMO e-Commerce Adapter:</td>
          <td>Infrastructure that facilitates the exchange of transactions with 
            suppliers, partners and marketplaces.</td>
        </tr>
        <tr valign="top"> 
          <td nowrap class="hdr3" align="right">Desktop Requisitions:</td>
          <td>Application used to search for and request materials from internal
             storerooms, suppliers' online catalogs and electronic commerce
            sites, and marketplaces. 
          </td>
        </tr>
        <tr valign="top"> 
          <td nowrap class="hdr3" align="right">MAXIMO Workflow:</td>
          <td>Application for dynamically defining and managing purchasing processes 
            and employee notification.</td>
        </tr>
      </table>
    </td>
  </tr>
  <tr> 
    <td>&nbsp;</td>
  </tr>
  <tr> 
    <td class="hdr2">Build-a-Bridge</td>
  </tr>
  <tr> 
    <td>Build-a-Bridge gives MAXIMO customers an easy 
      way to get started with electronic procurement. Build-a-Bridge automates
      the MRO replenishment  process with your suppliers. We can implement this
      solution in one week and guarantee your satisfaction.</td>
  </tr>
  <tr> 
    <td>&nbsp;</td>
  </tr>
  <tr> 
    <td class="dividerline1">&nbsp;</td>
  </tr>
  <tr> 
    <td>&nbsp;</td>
  </tr>
  <tr> 
    <td class="hdr1" height="30" valign="top"><span class="hdrerror1">&gt;&gt; </span><a href="http://ocs.mro.com/solutions" target="main">Online
         Commerce Services Solutions - for Your Suppliers</A></td>
  </tr>
  <tr> 
    <td class="hdr1" height="30" valign="top"><span class="hdrerror1">&gt;&gt; </span><a href="http://ocs.mro.com/register" target="main">Become
         a registered buyer on network.mro.com</a> </td>
  </tr>
  <tr> 
    <td class="hdr1" height="30" valign="top"><span class="hdrerror1">&gt;&gt; </span><a href="http://ocs.mro.com/supplierlisting" target="main">View
         a list of participating OCS suppliers</a></td>
  </tr>
  <tr> 
    <td>&nbsp;</td>
  </tr>
</table>
<p>&nbsp;</p>
</body>
</html>

	

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\retryrequest.jsp-->
