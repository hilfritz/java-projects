<%-- 
    Document   : TMLogOn.jsp
    Modified on : Feb 6, 2012, 10:22:05 AM
    Author     : HLT
--%>

<%@ page import="itransport.stm.constants.StaticConstant"%>

<%
   String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">

<html>
    
    <head>
        <meta http-equiv=Content-Type content="text/html; charset=windows-1252">
        
        <meta content="_top" http_equiv="window-target">
        
        <%@ include file="webaddress.jsp"%>
        
        <link rel="stylesheet" href="css/login.css" type="text/css">
        
        <title>i-transport Statistical Module Login Page</title>
        
    </head>
 
    

    <body topmargin="0" onload="document.form.userId.focus();"><!--<form action="itransport.stm.Logon" method="POST">-->
    
    <form name="form" action='<%=STATweb%>logon' method="POST">
        
        <div id="outer" style="display: block;" align="center">

            <table>
                <tr>
                    <td width="100%" align="center"><img src="images/stm logo login.jpg" align="center"></td>
                </tr>
            </table>

            <table>
                <tr>
                    <td class="text-font" width="280" align="left" height="50">
                        User Name:<br>
                        <input type="text" name="userId" size="35" maxlength="100" value="" class="text-font-in">
                    </td>
                </tr> 

                <tr>
                    <td class="text-font" width="280" align="left" height="50">
                        Password:<br>
                        <input type="password" name="password" size="35" maxlength="100" value="" class="text-font-in">
                    </td>
                </tr>

                <tr>
                    <td width="280" class="text-font"  align="left" height="60">
                        <input type="submit" id="jButton" style="font-family: Arial; font-size: 8pt" name="B1" value="Log In" onclick="B1.value='Please wait...';submit();">
                    </td>
                </tr>

            </table>
                    <tr>
                    <td  valign="middle" class="text-font" width="280" align="center">
                        &nbsp;<%= (errorMessage!=null)?errorMessage:"" %>
                    </td>
                </tr> 
            <table>

            </table>

            <table>
                <tr>
                    <td valign="middle" class="text-font" align="center">
                        <!--[ Best view in 1024x768 resolution ]<br>-->
                        This is an LTA Computer System and its use is monitored. 
                        Unauthorised access ( including attempts to access ) use or damage to this <br>
                        system are serious offences under the Computer Misuse Act.
                        If you are not authorised to use this system, do not attempt to login.<br>
                    </td>
                </tr>
            </table>

        </div>
         
    </body>

</html>