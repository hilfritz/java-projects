<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<HTML>
<head>
<title>Electronic Signature Authentication</title>

<meta http-equiv="Pragma" content="no-cache">
<link rel=stylesheet type="text/css" href="../../css/power.css">
<style media="screen" type="text/css">
<!--
	#esigok  {font-weight:bold; font-family:Arial,Helvetica,sans-serif; font-size:12px; text-decoration: none; padding-top:2 }
	#esigcan {font-family:Arial,Helvetica,sans-serif; font-size:12px; text-decoration: none; padding-top:2 }
	#esigmsg {font-weight:bold; text-align:center; color:red; font-family:Arial,Helvetica,sans-serif; font-size:11px}
-->
</style>
</head>

<%--  Labor bean --%>
<psdi:usembosetbean scope="session" id="esiglabor" mboname="LABOR"  classname="psdi.jsp.beans.MboSetBean" />

<SCRIPT LANGUAGE="JavaScript">
<!--

window.returnValue = -1;

function okclose(userid,passwd,reason,requestURI )
{
		var alertRequiredField = String("<%= Resource.getMessage(request, "jspmessages",  "alertRequiredField")%>");
        var alertBlockedUser = String("<%= Resource.getMessage(request, "jspmessages",  "alertBlockedUser")%>");
        var alertInvalidESig = String("<%= Resource.getMessage(request, "jspmessages",  "alertInvalidESig")%>");
        alertBlockedUser = alertBlockedUser.replace("{0}", String(userid));
										
	if ( reason.length == 0)
	{
		alert(alertRequiredField);
		window.document.getElementById("reason").focus();
		return;
	}

	var applet = getApplet();
	var rtn = applet.authenticateUser(userid,passwd,reason,requestURI);
	window.returnValue = rtn;

	if ( rtn == 0 )
	{
		window.close();
	}
	else if ( rtn == -2 )
	{
		alert(alertBlockedUser);
		window.close();
	}
	else
	{
		alert(alertInvalidESig);
		window.document.getElementById("pwd").focus();
	}
}
document.onkeydown = processEnterKey
document.onreadystatechange=setFullNameInit;

function processEnterKey()
{
	if(event.keyCode==13)
	{
		document.getElementById('hiddenok').click();
	}
}

function setFullNameInit()
{
	if (document.readyState=="complete")
	{
		document.getElementById('username').value=dialogArguments[2];
		setFullName(document.getElementById('username').value, dialogArguments[0]);
	}

}

function setFullName(laborcode,requestURI)
{
	var applet = getApplet();
	applet.setRequestPath('<%=request.getContextPath() + "/dynamic" + Util.getActualURI(request).substring(request.getContextPath().length()) %>');
	document.getElementById('fullname').value=dialogArguments[3];
	document.getElementById('password').focus();

}

// -->
</SCRIPT>



<APPLET NAME='linkApplet' CODE=jsp.applet.DynamicSetValueApplet archive="<%= request.getContextPath() %>/dynamic.jar" WIDTH=0 HEIGHT=0>
</APPLET>
	    
<SCRIPT LANGUAGE="JavaScript" SRC="../../javascript/dynamic.js">
</SCRIPT>

</head>

<BODY class="grid">

<form name="mainForm">

<psdi:grid id="grid1" title="Electronic Signature Authentication" colwidths="140,100,180" vspacing="-30" form="mainForm" >
		<psdi:outputhtml text='User Name:' gridrow="2" gridcol="1" />
        <psdi:outputhtml style="promptleft" text="<INPUT type='input' name='username' size='12' readonly class='readonlyTRUE' value=''>" gridrow="2" gridcol="2" />
        <psdi:outputhtml style="promptleft" text="<INPUT type='input' name='fullname' id='fullname' size='20' readonly class='readonlyTRUE' value=''>" gridrow="2" gridcol="3" />
		<psdi:outputhtml text='Password:' gridrow="3" gridcol="1" />
		<psdi:outputhtml style="promptleft" text="<INPUT type='password' name='password' id='pwd' tabindex='1' size='12' >" gridrow="3" gridcol="2" />
		<psdi:outputhtml text='Reason For Change:' gridrow="4" gridcol="1" />
		<psdi:reasonforchange gridrow="4" gridcol="2"/>
</psdi:grid>
<psdi:grid id="grid2" colwidths="150,100,150"  vspacing="-30" form="mainForm" >
		<psdi:outputhtml style="prompt" text="<INPUT id='esigok' TYPE='button' name='ok' onclick='hiddenok.click()'	tabindex='3' value='   OK   ' >" gridrow="2" gridcol="1" />
		<psdi:outputhtml style="promptleft" text="<INPUT id='esigcan' TYPE='button' name='cancel' onclick='window.close()' tabindex='4' value='Cancel' >" gridrow="2" gridcol="3" />
		<INPUT TYPE='hidden' name='hiddenok' onclick='okclose(username.value,password.value,reason.value,dialogArguments[0])' >
</psdi:grid>
<p id='esigmsg' style="position:relative;top:-30">

<SCRIPT LANGUAGE="JavaScript">
<!--
document.write(dialogArguments[1]);
// -->
</SCRIPT>

</p>
</form>
</BODY>
</HTML>

