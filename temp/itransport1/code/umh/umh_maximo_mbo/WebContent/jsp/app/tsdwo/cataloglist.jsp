<!-- begin jsp\app\wotrack\cataloglist.jsp. -->
<%-- 
*********************************************************************************************************
Name: cataloglist.jsp
		
Search a specific catalog.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
 
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.ecatalog.ECatalogHandler" />


<html>
<head>
<title>MAXIMO - Search Catalogs</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">    
</head>
 
<body>


<psdi:dialogtitle title="Search Catalogs" />
<%@ include file="../../common/system/menubar.jsp" %>


<psdi:grid id="grid4" left="8" gridpadding="10" border="true" colwidths="980">
<br>

<table width="100%" cellspacing="0" cellpadding="0" border="0">
	<tr> 
		<form name="cataloglist" method="post"	action="cataloglist.jsp?">
			<td width="25%">&nbsp</td>
			<td class="title">Where do you want to search:
				<select name="catalog" onChange="document.cataloglist.submit()">
					<option>Choose a Catalog
<%
				String catalogs[] = (String[])saContext.getValue("eCatalogList");
				if (catalogs != null)
				{
					for (int x = 0; x < catalogs.length; x ++)
					{ 
%>
					<option><%= catalogs[x] %>
<%		
					} 
				}
%>
				</select>
			</td>
		
	</tr>
</table>

	<input type="hidden" name="databean" value="WPMaterial">
	<input type="hidden" name="carturl" value="../../app/wotrack/plans.jsp">

	<psdi:grid id="TblButtons2" left="0" colwidths="980" buttons="1"  form="cataloglist" > 
		<psdi:button text="Cancel" name="cancel" /> 
	</psdi:grid>

</psdi:grid>
</form>

</body>
</html>
 
<%@ include file="../../common/system/footer.jsp" %>	

<!-- end jsp\app\wotrack\cataloglist.jsp -->

