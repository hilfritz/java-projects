<!-- begin jsp\common\system\login.jsp -->

<%--
*********************************************************************************************************
Name: login.jsp

This page displays the log in form for users.  It is automatically launched from main.jsp.

Copyright 2001 MRO Software, Inc
*********************************************************************************************************
--%>


<%@ page import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* " %>

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<%
//Reset registeringUser session attribute (set in loginheader.jsp)
String registeringUser = (String) session.getAttribute("registeringUser");
if (!Util.isNull(registeringUser))
{
    session.removeAttribute("registeringUser");
    psdi.util.MXSession mxs = (psdi.util.MXSession) session.getAttribute("MXSession");
	if (mxs != null)
	{
		pageContext.setAttribute("lastloginserver", mxs.getHost() + "/" + mxs.getServer(), pageContext.REQUEST_SCOPE);
		pageContext.setAttribute("lastloginusername", "", pageContext.REQUEST_SCOPE);
	}
	Authenticator.disconnect();
	session.removeAttribute("currentPage");
	session.removeAttribute("previousPage");
    if (Util.isNull(request.getParameter("error")) && Util.isNull(request.getParameter("sessiontimeout"))) {
		Util.refreshSession(pageContext);
    }
}

Login.handleRequest(pageContext, Authenticator);

if ( Login.IsConnect(Authenticator,request))
{
	return;
}
%>

<html>
<head>
<title>Welcome to Unified Maintenance Hub</title>
<link rel="SHORTCUT ICON" href="../../images/favicon.ico">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link rel="stylesheet" href="../../css/power.css" type="text/css"></head>

<script language="javascript">
	var JAVA = window.clientInformation.javaEnabled()
	function userreg()
	{
		var fwdPage = '../../app/userreg/userreg.jsp?init=true&server=' + document.getElementById("server").value;
		window.location = fwdPage;
	}
</script>

<body background="../../images/loginbackgrd.jpg" onkeydown="javascript:enterkey(); event.cancelBubble=true;" style="background-repeat:no-repeat; background-attachment: fixed ; background-position:top left" scroll="no">
<form name="login" method="post" action="../../common/system/login.jsp">
<%
String lastLoginServer = "";
lastLoginServer = (String)pageContext.getAttribute("lastloginserver", pageContext.REQUEST_SCOPE);
if (lastLoginServer == null)
	lastLoginServer = Util.getDefaultMXServerName();

String lastLoginUserName = "";
lastLoginUserName = (String)pageContext.getAttribute("lastloginusername", pageContext.REQUEST_SCOPE);
if (lastLoginUserName == null)
{
	if (Util.isNull(request.getParameter("username")))
		lastLoginUserName = "";
	else
		lastLoginUserName = request.getParameter("username");
}
%>

	<div style="position:relative;top:390;color:#FFFFFF">
	<center>
		<div id="warning" text-align='center' width='100%' style='visibility:hidden'>
			<p><B>UMH</B> REQUIRES A JAVA ENABLED BROWSER!!</p>
			<p>Please check your browser settings to ensure that java is not disabled.<br>If you do not have the Microsoft Virtual Machine
		<a class="loginlinks" href='http://www.microsoft.com/java/download.htm'><b><u>Download the Microsoft JVM Now!</u></b></a>
		</div>
	</center>
	</div>

<div align="right" style="position:relative;top:-130">
  <h4>Welcome to Unified Maintenance Hub</h4>
    <table id="loginControls" width="100%" border="0" cellspacing="0" cellpadding="0" style="position:relative;top:390;visibility:hidden" class="login">
      <tr>
        <td width="471">&nbsp;</td>
        <td width="180" nowrap><span>user name&nbsp;</span>
          <input type="text" name="username" size="15" maxlength="15" value='<%= lastLoginUserName %>' autocomplete="off">
        </td>
        <td width="15">
          <div align="center"></div>
        </td>
        <td width="178">password&nbsp;
          <input type="password" name="password" size="15" maxlength="15" autocomplete="off">
        </td>
        <td colspan="2">
          <div id='loginbutton' class='buttondiv' STYLE='position:relative;top:10; left:10; width:75; height:19; text-align:center; display:block'>
            <div align="center" style="width:75;cursor:hand" onclick="javascript: clickbutton()"><a class="button" style="position:absolute; top:<%=((75 / 6)-13)%>; left:0; width:75; height:20" href="javascript: clickbutton()"><font color=black>Sign
              In</font> </a><img class='buttonimage' id='login_img' SRC='../../images/txt_btn_blank_on_75.gif' style='left:10; width:75; height:19' z-index='4'>
            </div>
            <CENTER>
            </CENTER>
            <div align="center"></div>
          </div>
          <input id='loginbutton_hidden' type='image' src=''border='0' name='login' style='visibility:hidden;height:0'>
        </td>
        <td width="1">&nbsp;</td>
      </tr>
      <tr>
        <td width="471">&nbsp;</td>
        <td width="180" nowrap>&nbsp;</td>
        <td width="15">&nbsp;</td>
        <td width="178">&nbsp;</td>
        <td width="139">&nbsp;</td>
        <td width="19">&nbsp;</td>
        <td width="1">&nbsp;</td>
      </tr>
      <tr>
        <td width="471">&nbsp;</td>
        <td width="180" nowrap>
          <div align="right"><b></b> </div>
        </td>
        <td width="15">
          <div align="center"></div>
        </td>
        <td colspan="2" nowrap>
          <div align="left">
				<INPUT id="changepassword" name="changepassword" type="checkbox" class="readonlycbFALSE" onpropertyChange="toggleCheckBox();" style="position:relative;top:-2">
				<image id="changepassword_image" src="../../images/cb_unchecked.gif" class="checkboximage" onclick="document.getElementById('changepassword').click()" style="position:relative;top:2;left:-12" >
            <span style="position:relative;left:-12">change password</span> </div>
          </td>
        <td width="19">&nbsp;</td>
        <td width="1">&nbsp;</td>
      </tr>
    </table>
    <p align="left">&nbsp;</p>
</div>

<%
if (!Util.isNull(request.getParameter("error"))) {
    Util.showMessageDialog(pageContext, "jspmessages", "invalid_reguser");
%>
      <!--div style="position:relative;top:210;left:200;color:#FFFFFF">
                 Report this error to your system administrator.<br>
                 System reguser name and password are not valid.
                 Please check values for mxe.system.reguser and mxe.system.password.
      </div-->
<%
}
if (!Util.isNull(request.getParameter("sessiontimeout"))) {
    Util.showMessageDialog(pageContext, "jspmessages", "session_timeout");
}
%>
<input type="hidden" name="server" size="15" value="<%= lastLoginServer %>">
<input type="hidden" name="country" size="15" ><BR>
<input type="hidden" name="language" size="15" ><BR>
<input type="hidden" name="timezone" size="15" ><BR>
<input type="hidden" name="variant" size="15" >
<input type="hidden" name="browser" size="15"><BR>
<input type="hidden" name="rawoffset" size="15" >
<input type="hidden" name="usedaylight" size="15"><BR>

</form>
</body>
</html>


<APPLET NAME="localeApplet" CODE="jsp.applet.LocaleApplet" archive="<%= request.getContextPath() + "/dynamic.jar" %>"  WIDTH=0 HEIGHT=0>
</APPLET>

<%@ include file="../../common/system/footer.jsp" %>
<!-- following belongs after footer to ensure field focus.. -->
<SCRIPT LANGUAGE="JavaScript">
<!--

	function getTimeZone()
	{
		var loginApplet = document.localeApplet;
		var tz = loginApplet.getLocaleTimeZone();
		if (tz.indexOf("?") >= 0)
		{
			if (loginApplet.getTZUseDaylightTime())
			{
				switch (parseInt(loginApplet.getTZRawOffset()))
				{
					case 0:
						return "Europe/London";
					case -10800000:
						return "America/Sao_Paulo";
				}
			}
		}
		return tz;
	}

function toggleCheckBox(el)
{

	if(event.propertyName!='checked')
		return

	cbInputField=event.srcElement

	cbImage=document.getElementById(cbInputField.id+"_image")

	if(cbInputField.checked)
	{
		cbImage.src="../../images/cb_checked.gif"
	}
	else
	{
		cbImage.src="../../images/cb_unchecked.gif"
	}

}


	if(JAVA)
		document.getElementById("loginControls").style.visibility="visible"
	else
		document.getElementById("warning").style.visibility="visible"


function enterkey()
{
 	if(event.keyCode == 13 )
	{
		event.returnValue=false;
		clickbutton()
	}
}

function clickbutton()
{
	if(JAVA)
		document.getElementById("loginbutton_hidden").click()
}

function loginFormLoaded()
{
	if(!JAVA)
		return

	var loginApplet = document.localeApplet;
    document.login.language.value = loginApplet.getLocaleLanguage();
    document.login.country.value = loginApplet.getLocaleCountry();
    document.login.rawoffset.value = loginApplet.getTZRawOffset();
    document.login.usedaylight.value = loginApplet.getTZUseDaylightTime();
	document.login.timezone.value = getTimeZone();
    document.login.variant.value = loginApplet.getLocaleVariant();
	

    if ((document.login.username.value == null) || (document.login.username.value == ""))
		document.login.username.focus();
	else
		document.login.password.focus();
    formLoaded();
}
window.onload = loginFormLoaded;
-->
</SCRIPT>

<!-- end jsp\common\system\login.jsp -->

