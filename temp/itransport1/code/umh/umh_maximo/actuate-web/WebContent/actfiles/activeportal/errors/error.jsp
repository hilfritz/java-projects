<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
--%>

<%-- OUTERMOST WRAPPER OVER THE EMBEDDED ERROR PAGE --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.dstruct.ErrorObject, java.text.MessageFormat" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<%@ taglib uri="/i18n" prefix="i18nerror" %>

<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<i18nerror:bundle baseName="com.actuate.reportcast.resources.rc.General" id="bdlError" locale="<%= lLocale %>" />
<% StaticFuncs.encodePageAsUTF8(response); %> <%-- RESTORE PAGE CONTENT TO UNICODE/UTF8 --%>

<%-- BUILD THE ERROR OBJECT 'eo' FROM THE REQUEST/SESSION ATTRIBUTE --%>
<%
	ErrorObject eo = (ErrorObject) request.getAttribute("errormessage");
	if (eo == null)
	{
		eo = (ErrorObject) StaticFuncs.getAttribute(session, "errormessage");
		if (eo == null)
		{
		 %>
			<html><body>
				<head>
					<%-- SET THE PAGE ENCODING --%>
					<%@ include file="/common/dohtmlcaching.jsp" %>
					<title>
						<%=
						StaticFuncs.htmlEncodeBreakOnSpace(
								MessageFormat.format(
									bdlError.getString(StaticFuncs.getBrowserTitle( pageContext )),
									new Object[] { bdlError.getString("TBAR_ERROR") }
								)
							)
						 %>
					</title>
				</head>
				<body>
					<%= StaticFuncs.htmlEncode(bdlError.getString("ERRMSG_CANNOT_BUILD_ERRORPAGE")) %>
				</body>
			</html>
		<%
		}
	}
 %>

<%-- PROVIDE A WRAPPER OVER THE EMBEDDED ERROR STRUCTURE --%>
<html>
	<head>
		<%-- SET THE PAGE ENCODING --%>
		<%@ include file="/common/dohtmlcaching.jsp" %>
		<title>
        <%=
            StaticFuncs.htmlEncodeBreakOnSpace(
                MessageFormat.format(
                    bdlError.getString(StaticFuncs.getBrowserTitle( pageContext )),
                    new Object[] { bdlError.getString("TBAR_ERROR") }
                )
            )
        %>
		</title>

        <% 
            final String sSource = (String) request.getAttribute("source.servlet");
            if (sSource == null || (sSource != null && !sSource.equals("ProcessFileServlet")))
            {
                %>
                <script src="../js/help.js"></script>
                <script src="../js/viewer.js"></script>
                <%
            }
        %>
        <script language="Javascript">
		    var sErrorBackURL;
            function goBackError(id)
            {
                //replace or add the parameter searchError
                sErrorBackURL = replaceDuplicateParams(sErrorBackURL, "searchError", "true");
                
                if (id == 0)
                {
                    //the "go to first page" link clicked. 
                    window.location.href = replaceDuplicateParams(sErrorBackURL, "page", "1");
                }
                else
                {
                    //the "go to last operational page" link clicked.
                    if (parent.bIsLinkInternal)
                    {
                        if (parent.frames.toolbarframe)
                        {
                            //navigation frame shown.
                            window.location.href = replaceDuplicateParams(sErrorBackURL, "page", parent.frames.toolbarframe.hiddenValue);
                        }
                        else
                        {
                            //no navigation frame shown.
                            window.history.back();   
                        }
                    }
                    else
                    {
                        //external link.
                        window.history.back();
                    }
                }
            }
        </script>
	</head>

	<body>
    <%
    if (eo.getErrorCode().equals("5011"))
    {
        String sOriginalQueryString = request.getQueryString();
        String sNewURL = "../servlet/ViewPage?" + sOriginalQueryString;
        %>
        <script>
            sErrorBackURL = "<%= sNewURL %>";
        </script>
        <%=
            MessageFormat.format("<p><center><b>" + StaticFuncs.htmlEncode(bdlError.getString("MSG_NO_MATCH")) + "</b></center></p>",
                new Object[] {"<font color=\"#0000FF\">" 
                + StaticFuncs.htmlEncode(eo.getItem()) + "</font>"}
            )
        %>		
        <%=
            MessageFormat.format("<p><center><b>" + StaticFuncs.htmlEncode(bdlError.getString("MSG_FIRST_PAGE")) + "</b></center></p>",
                new Object[] {"<a class=\"lnkErrorBack\" href=\"javascript:goBackError(0);\">"
                + StaticFuncs.htmlEncode(bdlError.getString("MSG_HERE")) + "</a>"}
            )
        %>
        <%=
            MessageFormat.format("<p><center><b>" + StaticFuncs.htmlEncode(bdlError.getString("MSG_LAST_OP_PAGE")) + "</b></center></p>",
                new Object[] {"<a class=\"lnkErrorBack\" href=\"javascript:goBackError(1);\">"
                + StaticFuncs.htmlEncode(bdlError.getString("MSG_BACK")) + "</a>"}
            )				
        %>						
        <%
    }
    else
    {
        %>
        <%@ include file="/errors/detail.jsp" %>
        <%
    }
    %>
	</body>

</html>
