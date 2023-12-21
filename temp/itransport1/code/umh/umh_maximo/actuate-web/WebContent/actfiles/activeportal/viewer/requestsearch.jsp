<%--	
	Actuate Corporation	
	Copyright (C) 2003

	Viewer > Search > Search Result Page
	
--%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<% StaticFuncs.encodePageAsUTF8(response); %> <%-- RESTORE PAGE CONTENT TO UNICODE/UTF8 --%>

<HTML>
	<HEAD>
		<meta http-equiv="Content-Type" content="text/html; charset=unicode">
		<meta http-equiv="Pragma" content="no-cache">
		<meta http-equiv="Cache-Control" content="no-cache">
		<meta http-equiv="Expires" content="-1">
		<STYLE TYPE="text/css">
			TH { color:white;
				 font-family:"Arial";
				 font-weight:bold;
				 font-size:10pt;
				 text-decoration: underline;
				}

			TD { color:white;
				 font-family:"Arial";
				 font-size:11pt; }
		</STYLE>

		<SCRIPT LANGUAGE="JavaScript">
			var g_objectURL = parent.g_objectURL;
			var g_submitSearchURL = "searchframe.jsp" + parent.removeParams(g_objectURL,"format");
			var BTN_SEARCH_NOW = "<bean:message key="BTN_SEARCH_NOW"/>";
		</SCRIPT>

		<SCRIPT LANGUAGE="JavaScript" SRC='../js/encoder.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC="../js/requestsearch.js"></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/search.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/array.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/layer.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/cookie.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/browsertype.js'></SCRIPT>
	</HEAD>

	<BODY BGCOLOR='white' ONLOAD='onLoad(); return false;' ONUNLOAD='onUnload(); return false;' STYLE="font-size:10pt;" marginheight="5" topmargin="5">
		<SCRIPT language="JavaScript">
			var g_searchTipURL= "../<%= sHelpBase %>" + "wwhelp.htm?single=true&context=jsp_viewer&topic=ViewingFramework_search";

			var str = "";
			var ns4 = (document.layers)? true:false

			if ( ns4 )
			{
				// The width of the layer is important.  In Netscape 4, the report frame displays only
				// as much as the width of the layer specifies, regardless of how much the layer contains.
				// So we set the width to 900 pixels to allow a lot of writing within the layer and still
				// have the report frame display all of it.
				// The height is also important. Netscape does not show scrollbars in the search request frame
				// even if the scrollbar is set to auto on the frame. When search items are added to the search
				// display list, and content overflows the height, the scrollbars still don't appear. To workaround
				// this problem we increase the height of the search request page when initially loaded, by
				// setting the height of the layer to a large value. Thus the scrollbars will alwys show.
				str = "<LAYER ID='searchFields' LEFT='10px' TOP='30px'  HEIGHT='6000px' WIDTH='900px'>";
				str += "</LAYER>";
			}
			else
			{
				str = "<DIV ID='searchFields' STYLE=\"left:10px; top:30px; height:20px; width:80px;\">";
				str += "</DIV>";
			}

			document.write(str);

			document.close();
		</SCRIPT>

		<DIV
			STYLE="position:absolute;
			font-family:'Arial';
			font-size:9pt;
			left:10px;
			top:10px;
			text-align:left;
			width:250px;
			height: 12px;">
			<NOBR><bean:message key="TXT_CLICK_ON_RP_FIELD" /></NOBR>
		</DIV>

	</BODY>

</HTML>
