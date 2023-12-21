<!-- begin jsp\common\assetcatalog\attributes.jsp -->
<%--
*************************************************************************************
Name	:	attributes.jsp

This include is the content of the attributes for the searchresults screen.

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>

<% String ClassStruct = (String)SAContext.get(request).getValue("classstructure"); %>

<%
 	if(Util.isParam(request,"clearattributes"))
	{
		saContext.removeValue("searchformvendor");
		saContext.removeValue("searchformmanuf");
		CatalogSearchHandler.clearFieldValues(request);
	}
%>

<form name="attributes" method="post" action="assetmain.jsp" >

			<br>
			<CENTER> <B> <%= assetCatalogMessage %> </B> </CENTER>
			<br>

<psdi:grid id="Catalogheader0" border="true" top="140" left="15">
	<table class="buttonrow" style="position:relative;width:978;left:0;top:0" cellspacing="0" border="0" >
		<tr valign="top" height="33">
			<td align="center">
				<%= CatalogSearchHandler.generateCategoryPathHTML(request, " > ", "", false) %>
			</td>
		</tr>

	<table class="whitebackgrnd" style="position:relative;top:0;width:978;left:0" border="1" cellspacing="0">
		<tr class="heading" width="100%">
			<td class="heading" width="20%">
				<table cellpadding="0" border="0" align="right">
				<tr>
					<td class="heading">
						Attributes
					</td>
				</tr>
				</table>
			</td>
			<td class="heading" width="80%">
				<table cellpadding="0" border="0" align="left">
				<tr>
					<td class="heading" width="50%" align="left">
						Values
					</td>
				</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td width="25%" class="prompt">Keyword:&nbsp;</td>
			<td width="25%" >&nbsp;
<%-- keyword field MUST be present and correctly valued to redo original query --%>
				<input type="text" name="keyword" size = "25" value="<%= CatalogSearchHandler.getFieldValue(saContext, "keyword") %>">
<%-- search fields MUST be prefixed with "-i-"  --%>
				<!-- <input type="hidden" name="-i-ITEM_DESCRIPTION" size="12"
							value="<%= CatalogSearchHandler.getFieldValue(saContext, "-i-ITEM_DESCRIPTION") %>"> -->
			</td>
		</tr>


	<%
			for(int i=0; i<attribute.count(); i++)
			{
				String assetAttribID = attribute.getString(i, "assetattrid");
				int indexAtt = assetAttribID.indexOf(" ");
				if(fieldType.indexOf("item")>-1)
				{
					if(indexAtt>0)
					{
						assetAttribID = assetAttribID.replace(' ','_');
					}
				}
				int indexSlash = assetAttribID.indexOf("/");
				if(indexSlash>0)
				{
					assetAttribID = assetAttribID.replace('/','_');
				}  	%>
				<tr class="table">
					<td class="prompt" width="25%" align="right">
						<%= attribute.getString(i, "ASSETATTRID") %>:&nbsp;
					</td>
					<td class="table">&nbsp;
				<% 	String catType = (String)saContext.getValue("CatType");
					if(catType.equals("Item"))
					{	%>
						<input type="text" name="-a-ASSETATTRIBUTE_<%= assetAttribID %>_VALUE" size="25"
								value="<%= CatalogSearchHandler.getFieldValue(saContext, "-a-ASSETATTRIBUTE_" + assetAttribID +
								"_VALUE", "attrval" + i) %>" >
				<%	}
					else
					{	%>
						<input type="text" name="-a-<%= assetAttribID %>" size="25"
								value="<%= CatalogSearchHandler.getFieldValue(saContext, "-a-ASSETATTRIBUTE_" + assetAttribID +
								"_VALUE", "attrval" + i) %>" >
				<%	}	%>

						<INPUT type=IMAGE class="detailimageLU" border=0 src="../../images/img_valuelist.gif" name=<%= "\"" + "attrval" + i + "\"" %> ALT="Lookup" value="Find">
						<INPUT type=HIDDEN size=0 name="attrLookupBtnNames" value=<%= "\"" + "attrval" + i + "\"" %>>
						<INPUT type=HIDDEN size=0 name=<%= "\"" + "attrval" + i + "__Target" + "\"" %> value="<%= attribute.getString("DATATYPE").toLowerCase()%>attrlookup">
						<INPUT type=HIDDEN size=0 name=<%= "\"" + "attrval" + i + "__AssetAttrID" + "\"" %> value="<%= attribute.getString( i, "assetattrid") %>">
						<INPUT type=HIDDEN size=0 name=<%= "\"" + "attrval" + i + "__ClassStructureID" + "\"" %> value="<%= ClassStruct %>">
					</td>
				</tr>
		<%	}	%>


	</table>

</table>


	<psdi:grid id="Attributebuttons" buttons="4" colwidths="980" left="0" vspacing="10" form="attributes" >
		<psdi:button text="Filter" name="refine" default="true" />
		<psdi:button text="Clear" name="clearAttributes1" buttonlink="assetmain.jsp?clearattributes=true&tabletab=attributes" />
		<psdi:button text="Reset" name="reset1" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
		<psdi:button text="Cancel" name="cancel1" buttonlink="assetmain.jsp?cancel=true" />
	</psdi:grid>

</psdi:grid>

</form>

<!-- end jsp\common\assetcatalog\attributes.jsp -->

