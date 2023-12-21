<%@ page import="itransport.stm.constants.StaticConstant"%>
<%
   String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML><HEAD><TITLE>i-transport Statistical Module</TITLE>
<META http-equiv=Content-Type content="text/html; charset=windows-1252">
<META content="_top" http_equiv="window-target">
<link rel="stylesheet" href="css/statLogon.css" type="text/css">
</HEAD>

<script language="JavaScript1.2">
<!--

/*
Auto Maximize Window Script- By Nick Lowe (nicklowe@ukonline.co.uk)
For full source code, 100's more free DHTML scripts, and Terms Of Use
Visit http://www.dynamicdrive.com
*/
top.window.moveTo(0,0);
if (document.all) 
{
  top.window.resizeTo(screen.availWidth,screen.availHeight);
}
else if (document.layers||document.getElementById) 
{
  if (top.window.outerHeight<screen.availHeight||top.window.outerWidth<screen.availWidth)
  {
     top.window.outerHeight = screen.availHeight;
     top.window.outerWidth = screen.availWidth;
  }
}
//-->
</script>
<%@ include file="webaddress.jsp"%>


<BODY  topmargin="0" onload="document.form.userId.focus();">
<div align="center" width="100%" height="100%">
<form name="form" action='<%=STATweb%>logon' method="POST" ><!--<form action="itransport.stm.Logon" method="POST">-->
<table width="1000" border="0" align="center" valign="top" height="100%">

	<tr><td width="1000" height="20%"> 
	<table width="1000" border="0" ><tr><td>&nbsp;<br>&nbsp;<br>&nbsp;<br>&nbsp;<br></td></tr></table>
	</td></tr>
	
	<tr><td width="1000" height="70%" valign="top">
	<table width="1000" border="0" valign="top" align="left" >
	<!-- error message -->
	<tr><td width="1000" colspan="2">
	<table width="1000" height="60">
	<tr><td width="450" height="60" >&nbsp;
	<font color="red" size="2"><b><%= (errorMessage!=null)?errorMessage:"" %></b></font></td></tr>
	</table>
	</td></tr>
	
	<!--logon -->
	<tr><td width="1000" > 
	<table  border="1" cellpadding="0" width="280" align="left" valign="top" cellspacing="0" 
	bgcolor="#F2F2F2" style="border-style:solid; border-color:#F7F7F7;">
	<tr><td width="100%" align="center">
	<table border="0">
	<tr><td width="280" valign="middle" class="name2" height="20">&nbsp;&nbsp;&nbsp;</td></tr>
	<tr>
      <td valign="middle" class="name" width="280" align="left" height="50">&nbsp;&nbsp;&nbsp;Enter User Name<br>
      &nbsp;&nbsp;&nbsp;<input type="text" name="userId" size="35" maxlength="20" value=""></td>
    </tr>
    <tr>
      <td valign="middle" class="name" width="280" align="left" height="50">&nbsp;&nbsp;&nbsp;Enter Password<br>
      &nbsp;&nbsp;&nbsp;<input type="password" name="password" size="35" maxlength="20" value=""></td>
    </tr>
    <tr>
      <td valign="middle" width="280" class="name"  align="left" height="60">
	  &nbsp;&nbsp;&nbsp;<input type="submit" class="button" name="B1" value="Log In" onclick="B1.bgcolor='#ABB4CC';B1.value='Please wait...';submit();">
      </td>
    </tr>
	</table>
	</td></tr>
	</table> 
	</td></tr>
	
	<!--discover link -->
	<!--<tr><td width="1000" > 
	<table width="280" height="60" valign="top"><tr><td width="280" height="60" align="right">
	    <font size="1">For&nbsp; Ad Hoc Query, <br>
        please click on&nbsp;<A href="<%=DISCOVERweb%>"><font color="#08088A" size="2"><b>[ Discoverer Plus. ]</b></font></a> </font>	
	</td></tr></table>
	</td>
	</tr>-->	
	
	</table>
	</td></tr>
	
	<tr><td width="1000" height="10%" valign="bottom">
	<!--footer-->
	<table width="800" align="center" valign="bottom" >
	<tr><td width="800" align="center" style="font-size: 70%; font-spacing: 80%; color:blue; ">
     [ Best view in 1024x768 resolution ]<br>
	<font size="1" color="#7B849C">
		This is an
        LTA Computer System and its use is monitored. Unauthorised access ( including
        attempts to access ), use or damage to this system are serious offences
        under the Computer Misuse Act. If you are not authorised to use this system,
        do not attempt to login.
		</font><br>&nbsp;
	</td></tr>
	</table></td></tr>
	<!--end of body -->
	</table>
</FORM>
</div>
</BODY>
</HTML>
