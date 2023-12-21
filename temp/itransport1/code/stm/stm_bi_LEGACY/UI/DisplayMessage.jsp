<%-- 
    Document    : DisplayMessage.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : This page will be used for displaying of Error Messages
    History     : 

    Date           User        Comments
    16/05/2012      HT         Modified the whole body of the page.
--%>

<%@page import="itpt.stm.constants.StaticConstant, itpt.stm.commons.STMSession, org.apache.commons.lang.StringUtils" %>

<html>
    
    <head>
        <title>i-Transport Statistical Module</title>
        <%@ include file="webaddress.jsp" %>
        <link rel="stylesheet" href="css/stmLogin.css" type="text/css">
    </head>

    <body onload="noBack();" onpageshow="if (event.persisted) noBack();" onunload="" link="#2e4057" vlink="#2e4057" alink="#2e4057">
        
        <%
            String message = (String) request.getAttribute("message");

            if (StringUtils.isEmpty(message))
            {
                    message = request.getParameter("message");
            }

        %>

        <div id="outer" style="display: block;" align="center">

            <table>

                <tr>
                    <td width="100%" align="center"><img src="images/stm_new_logout_logo.jpg" align="center"></td>
                </tr>

                <% if(message.indexOf("Your session has") != -1) {%>
                    <tr>
                        <td valign="middle" class="tr_props" width="280" align="center" style="font-size: 12pt"> 
                            Your session has been expired/timed out, please <a href='<%=ISMLoginLink%>' style="color:#505961;" target="_top">click here</a> to login again. 
                        </td>
                    </tr>
                <%} else {%>
                    <tr>
                        <td width="100%" align="center"><p><font face="Bookman Old Style" color="#2e4057" size="3"><%= message %></font></p></td>
                    </tr>
                <%}%>

            </table>

        </div>

    </body>
    
</html>
