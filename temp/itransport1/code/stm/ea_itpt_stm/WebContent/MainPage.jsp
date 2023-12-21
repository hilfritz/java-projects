<%-- 
    Document    : MainPage.jsp
    Description : Login Page for the Module
    History     : 

    Date           User                         Comments
    15.05.2012      HT          Initialization. This will be the main page for the STM.
    21.06.2012      HT          
--%>

<%@ page import="itpt.stm.constants.StaticConstant"%>

<%
   String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
	if(errorMessage != null){
	   if(errorMessage.equals("Wrong username.") || errorMessage.equals("Wrong password.")) {
		   errorMessage = "Wrong username or password.";
  	 }
	}
%>

<html>
    
    <head>
        <meta http-equiv=Content-Type content="text/html; charset=windows-1252">
        
        <meta content="_top" http_equiv="window-target">
        
        <link rel="stylesheet" href="css/login.css" type="text/css">
        
        <title>Welcome to i-Transport Statistical Module</title>    
    
    </head>
        
    <%@ include file="webincludes.jsp"%> 

    <script language="javascript">
        $(function(){
            
            $("#jButton").button();
        });  
        $(document).ready(function(){
        $(document).bind("contextmenu",function(e){
            return false;
        });
    });
    </script>

    <body>
    
        <div align="center" style="margin-top: 10%">
            
            <form name="form" action='http://stm.itransport/j2ee/ISM/StatLogon' method="POST">
        
                <div style="display: block; width: 900px;" align="center">

                    <table enableobjectresizing="false">
                        <tr>
                            <td width="100%" align="center"><img src="images/Welcome_Page.jpg" width="600" height="104" align="center"></td>
                        </tr>
                    </table>

                    <table enableobjectresizing="false">
                        <tr>
                            <td class="text-font" width="280" align="left" height="50">
                                User Name:<br><input type="text" name="userId" size="35" maxlength="100" value="" class="text-font-in">
                            </td>
                        </tr> 

                        <tr>
                            <td class="text-font" width="280" align="left" height="50">
                                Password:<br><input type="password" name="password" size="35" maxlength="100" value="" class="text-font-in">
                            </td>
                        </tr>

                        <tr>
                            <td width="280" class="text-font"  align="center" height="60">
                                <input type="submit" id="jButton" style="font-family: Arial; font-size: 8pt; width: 240px" name="B1" value="Log In" onclick="B1.value='Please wait...';">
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

                    <table enableobjectresizing="false">

                        <tr>

                            <td valign="middle" class="text-font" align="center">
                                This is an LTA Computer System and its use is monitored. <br>
                                Unauthorised access ( including attempts to access ) use or damage to this system are serious offences under the Computer Misuse Act.<br>
                                If you are not authorised to use this system, do not attempt to login.<br>
                            </td>

                        </tr>

                    </table>

                </div>
                            
            </form>
                            
        </div>    
                            
    </body>

</html>
