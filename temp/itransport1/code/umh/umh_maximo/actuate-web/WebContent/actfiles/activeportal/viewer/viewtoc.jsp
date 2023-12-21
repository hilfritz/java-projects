<%--
	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>

<%-- SET THE JSP CONTAINER'S ENCODING --%>
<%@ page contentType="text/html; charset=utf-8"
	import="
		java.net.URLEncoder,
		java.util.LinkedList,
		com.actuate.reportcast.dstruct.TocNode,
		com.actuate.reportcast.utils.StaticFuncs
	"
%>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n" %>
<%@ taglib uri="/viewer" prefix="viewer"%>

<%
	String sID = paramBean.getParameter("id");
	String sName = paramBean.getParameter("name");
	String sConnectionHandle = paramBean.getParameter("connectionhandle");
	String sVersionID = StaticFuncs.getVersionFromFilename(sName);
	sName = StaticFuncs.stripVersionNumber(sName);
	String sType = StaticFuncs.getFileExtension(sName);
	String sComponentID = paramBean.getParameter("componentid");
	if (sComponentID == null) sComponentID = "0";

	String sDepth = paramBean.getParameter("depth");
	String sFormat = paramBean.getParameter("format");
	String sEmbsrvrequester = paramBean.getParameter("embsrvrequester");

	try
	{
		Integer.parseInt(sDepth);
	}
	catch (Exception ex)
	{
		sDepth = "1";
	}

	String sFwdURL = paramBean.createQueryString(true);


	if (sEmbsrvrequester != null)
	{
		sFwdURL += "&embsrvrequester=" + URLEncoder.encode(sEmbsrvrequester);
	}
%>

<script>
	var js_ObjectURL = "<%= sFwdURL %>";
</script>

<script src="../js/viewer.js"></script>

<%-- CALLING THE TOC TAG --%>
	<viewer:getTOC authID="<%= sAuthID %>" volume="<%= sVolume %>" serverURL="<%= sServerURL %>"
	locale="<%= acLocale %>" timeZone="<%= tzTimeZone %>" connectionHandle="<%= sConnectionHandle %>" id="<%= sID %>" name="<%= sName %>" type="<%= sType %>" version="<%= sVersionID %>"
	depth="<%= sDepth %>" nodeId="<%= sComponentID %>" />

	<%-- ERROR HANDLING INCASE AN ERROR OCCURS --%>
	<%
		if (errorTOC != null)
		{
			errorTOC.setProperty("clienterrsource", "Custom JSP Tag");
			errorTOC.setProperty("clientrequest", "getTOC");

			if(sName != null)
			{
				errorTOC.setProperty("item", sName);
			}
			errorTOC.setProperty("operation", "GET TOC");
			ErrorObject eo = errorTOC;

			%>
			<script src="../js/help.js"></script>
			<%@ include file="/errors/detail.jsp" %>
			<%

			return;
		}
	%>

<HTML>
<HEAD>
	<%-- SET THE PAGE ENCODING --%>
		<meta http-equiv="Content-Type" content="text/html; charset=unicode">
		<meta http-equiv="Pragma" content="no-cache">
		<meta http-equiv="Cache-Control" content="no-cache">
		<meta http-equiv="Expires" content="-1">
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/encoder.js'></SCRIPT>
		<script src="../js/toctree.js"></script>
		<script src='../js/cookie.js'></script>
		<script src='../js/browsertype.js'></script>

		<SCRIPT LANGUAGE="JavaScript">

			initGlobals();
			g_vp = "../servlet/ViewPage" + replaceDuplicateParams(js_ObjectURL , "format" , "DHTML") ;
			g_vt = "viewtoc.jsp" + replaceDuplicateParams(replaceDuplicateParams(js_ObjectURL , "format" , "XMLDisplay") , "depth" , "1");
			g_n  = g_nodesArray;

			// This string is used in place of empty TOC element.
			var Empty_TOC_Description = "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";

			function emptyString( str )
			{
    			var len = str.length;
    			var i;
    			var newStr;
    			for(i = 0; i < len; i++)
    			{
        			newStr = str.charAt(i).replace(/\s/g, "");
        			if (newStr.length == 0)
            			continue;

        			return false;
    			}
    			return true;
			}

			function xf( p1, p2, p3, p4, p5 )
			{
        			if( emptyString( p2 ) )
	        			return createFolderObject( p1, Empty_TOC_Description, p3, p4, p5 );
				else
	        			return createFolderObject( p1, p2, p3, p4, p5 );
			}

			function xif( p1, p2 )
			{
				return insertFolder( p1, p2 );
			}

			<%
				String CurrentTOCParentID  = sComponentID;
				if (!CurrentTOCParentID.equals("0"))
				{
			%>
					restoreNodes()
			<%
				}
				String InFirst = "TRUE";
				for (int i = 0; i < TOC.size(); i++ )
				{
					TocNode tnNode = (TocNode) TOC.get(i);
    				if (InFirst.equals( "TRUE"))
    				{
            			if( CurrentTOCParentID.equals("0"))
            			{
			%>
            				g_ft = g_Tree = xf("<%= tnNode.getObjID() %>", "<%= StaticFuncs.jsEncode(StaticFuncs.convertUTF8toUCS2(tnNode.getText())) %>", "<%= tnNode.getLinkTo() %>");
            <%
            			}
            			InFirst = "FALSE";
    				}
    				else
    				{
        				if (CurrentTOCParentID.equals("0"))
            			{
			%>
							g_n["var<%= tnNode.getObjID() %>"] = xif(g_ft,
			<%
                		}
                    	else
                		{
			%>
							g_n["var<%= tnNode.getObjID() %>"] = xif(g_n["var<%= tnNode.getParentID() %>"],
			<%
                		}
			%>

			xf("<%= tnNode.getObjID() %>",
        		"<%= StaticFuncs.jsEncode(StaticFuncs.convertUTF8toUCS2(tnNode.getText())) %>",
        		"<%= tnNode.getLinkTo() %>",
        		"<%= tnNode.getObjID() %>",
			<%
        				if ( tnNode.getExpandable().equals("1"))
        				{
			%>
							1));
			<%
        				}
        				else
        				{
			%>
							0));
			<%
        				}
    				}
				}
			%>
			ns4 = (document.layers)? true:false

			if ( ns4 )
			{
				initDocument();
			}

		</SCRIPT>
</HEAD>
<SCRIPT LANGUAGE="JavaScript">
	ns4 = (document.layers)? true:false
	if ( ns4 )
	{
		document.write("<body bgcolor=white onload='initTocScrollBarPositionInfo()'>");
	}
	else
	{
		document.write("<body bgcolor=white onload='initDocument()'>");
		document.write("<div id='toclayer'></div>");
		document.write("</body>");
	}
</SCRIPT>
</HTML>


