<%@ page import="itransport.stm.constants.StaticConstant"%>
<%
   String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML><HEAD><TITLE>i-transport Statistical Module</TITLE>
<META http-equiv=Content-Type content="text/html; charset=windows-1252">
<META content="_top" http_equiv="window-target">
<link rel="stylesheet" href="css/stat.css" type="text/css">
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


<BODY bgcolor="#FFFFFF" topmargin="0" onload="document.form.userId.focus();">
<form name="form" action='<%=STATweb%>logon' method="POST" ><!--<form action="itransport.stm.Logon" method="POST">-->
  <table background="images/STMpic.JPG" align="center" valign="center" width="900" height="600" border="0" cellpadding="0" cellspacing="0">
    <tr>
      <td width="42" height="77"></td>
      <td width="209" height="77"></td>
      <td width="222" height="77"></td>
      <td width="64" height="77"></td>
      <td width="59" height="77"></td>
      <td width="193" height="77"></td>
      <td width="10" height="77"></td>
    </tr>
    <tr>
      <td height="74"></td>
      <td valign="center" height="74">
	  <!--<img src="images/stat_title1.gif" align="top">-->
	  </td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
    </tr>
    <tr>
      <td height="74"></td>
      <td valign="center" height="74">
	  <!--<img src="images/stat_title1.gif" align="top">-->
	  </td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
    </tr>
    <tr>
      <td height="74"></td>
      <td valign="center" height="74">
	  <!--<img src="images/stat_title1.gif" align="top">-->
	  </td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
      <td height="74"></td>
    </tr>
    <tr>
      <td height="39"></td>
      <td height="39"></td>
      <td height="39"></td>
      <td height="39"></td>
      <td height="39"></td>
      <td height="39" align="right"><font color="red" size="2"><b><%= (errorMessage!=null)?errorMessage:"" %></b></font></td>
      <td height="39"></td>
    </tr>
    <tr>
      <td height="28">&nbsp;</td>
      <td height="28">&nbsp;</td>
      <td height="28">&nbsp;</td>
      <td height="28">&nbsp;</td>
      <td height="28">&nbsp;</td>
      <td valign="top" class="name"  align="right" height="28"> User Name:
        <input type="text" name="userId" size="17" maxlength="20" value="">
      </td>
      <td height="28">&nbsp;</td>
    </tr>
    <tr>
      <td height="29"></td>
      <td height="29"></td>
      <td height="29"></td>
      <td height="29"></td>
      <td height="29"></td>
      <td valign="top" class="name"  align="right" height="29"> Password:
        <input type="password" name="password" size="17" maxlength="20" value="">
      </td>
      <td height="29">&nbsp;</td>
    </tr>
    <tr>
      <td height="40">&nbsp;</td>
      <td height="40">&nbsp;</td>
      <td height="40">&nbsp;</td>
      <td height="40">&nbsp;</td>
      <td height="40">&nbsp;</td>
      <td valign="top" class="name"  align="right" height="40">
        <input type="submit" class="button" name="B1" value="Log In" onclick="B1.bgcolor='#ABB4CC';B1.value='Please wait...';submit();">
      </td>
      <td height="40"></td>
    </tr>
    <tr>
      <td height="29">&nbsp;</td>
      <td height="29">&nbsp;</td>
      <td height="29">&nbsp;</td>
      <td height="29">&nbsp;</td>
      <td height="29">&nbsp;</td>
      <td valign="top" class="name" align="right" height="29"> 
	    <font size="1">For&nbsp; Ad Hoc Query, <br>
        please click on<A href="<%=DISCOVERweb%>"><font color="#000000">[ Discoverer Plus. ]</font></a> </font>
      </td>
      <td height="29"></td>
    </tr>
    <tr>
      <td height="130"></td>
      <td height="130"></td>
      <td height="130"></td>
      <td colspan="3" valign="top" align="right" height="130">
        &nbsp;
      </td>
      <td height="130"></td>
    </tr>
    <tr>
      <td height="93"></td>
      <td height="93"></td>
      <td height="93"></td>
      <td height="93"></td>
      <td height="93"></td>
      <td height="93"></td>
      <td height="93"></td>
    </tr>
    <tr>
      <td height="20"></td>
      <td height="20"></td>
      <td height="20"></td>
      <td height="20"></td>
      <!--<td colspan="2" valign="bottom" class="smalltanbold" align="right" height="20">[ Best view in 1024x768 resolution ]</td>-->
	  <td colspan="2" valign="bottom" class="smallbluebold" align="right" height="20">[ Best view in 1024x768 resolution ]</td>
      <td height="20"></td>
    </tr>
    <tr>
      <td height="41"></td>
      <td height="41"></td>
      <td colspan="4" valign="top" align="right" class="smallblack" height="41">This is an
        LTA Computer System and its use is monitored. Unauthorised access ( including
        attempts to access ), use or damage to this system are serious offences
        under the Computer Misuse Act. If you are not authorised to use this system,
        do not attempt to login.</td>
      <td height="41"></td>
    </tr>
    <tr>
      <td height="8"></td>
      <td height="8"></td>
      <td height="8"></td>
      <td height="8"></td>
      <td height="8"></td>
      <td height="8"></td>
      <td height="8"></td>
    </tr>
  </table>
</FORM>
</BODY>
</HTML>
