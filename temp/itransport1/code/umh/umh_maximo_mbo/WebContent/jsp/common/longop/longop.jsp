<!-- begin jsp\common\longop\longop.jsp.   -->
<%-- 
*********************************************************************************************************
Name: longop.jsp

Generic Dialog page for displaying long opertaions BUSY mode


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.longop.longopHandler" />

<html>

<head>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<Script language="JavaScript">
	function handleOnload(){
		window.setInterval("refreshPage()", 5000);
	}
	function refreshPage(){
		window.document.location = "<%= request.getRequestURI()%>";
	}
</Script>
</head>

<% String dialogTitle = (String) session.getAttribute("dialogTitle");%>
<psdi:dialogtitle title="<%= dialogTitle%>" height="100" width="500"/>

<body onload="handleOnload();">
        <table width="100%" height="100%" valign="middle" align="center">
            <tr valign="middle" align="center">
                <td valign="middle" align="center">
                    <div align="center" valign="middle">
                        <table width="100%" height="100%" valign="middle" align="center">
                            <tr valign="middle" align="center">
                                <td valign="middle" align="center">
                                    <div align="center" valign="middle">
                                        <img src="../../images/retrievinginfo.gif"/>
                                    </div>
                                    <div align="center" valign="middle"><%= session.getAttribute("displayMessage")%></div>
                                </td>
                           </tr>
                        </table>
                    </div>
                </div>
            </tr>    
        </table>
</body>
</html>
<!-- end jsp\app\pm\longop.jsp.   -->