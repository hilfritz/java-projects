<!-- begin jsp\common\assetcatalog\assetcatalog.jsp -->

<%-- 
*********************************************************************************************************
Name: assetcatalog.jsp
		
This page displays the correct Asset Catalog page based on mbo attribute from which it was called.
Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.jsp.common.assetcatalog.*"%>


<%@ include file="../../common/system/header.jsp" %>


<!-- The assetcatalogHandler will forward to assetmain.jsp -->
<psdi:handlerequest classname="psdi.jsp.common.assetcatalog.AssetCatalogHandler" />

<%@ include file="../../common/system/footer.jsp" %>
  
<!-- end jsp\common\assetcatalog\assetcatalog.jsp -->