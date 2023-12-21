<!-- begin jsp\app\changepwd\changepassword.jsp.-->

<%--
**************************************************************************************
Name: changepassword.jsp

This page is used to change the user's  password. The user has to enter his/her current
and new password and confirm his new password.
The user can get to this page from the Login page(Login.jsp) by checking
the "Change Password" box or when the user's password has expired he/she is brought
directly to this page.

**************************************************************************************
Copyright 2000 PSDI and MRO.COM
**************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.*, psdi.jsp.app.changepwd.*,  psdi.util.* " %>


<%@ include file="../../common/system/header.jsp" %>

<%
 if(ChangePasswordHandler.handleRequest(pageContext))
 	return;
%>




<html>
<title>MAXIMO - Change Password</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Change Password" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="changepassword.jsp">

	<psdi:grid id="grid1" title='<%="To change the password for " + ChangePasswordHandler.getUserName(pageContext) + ", choose a new password and click <b>OK</b> to continue."%>' titlealign="center" debug="true" colwidths="156,157,156,157,156,198" vspacing="-10" form="mainForm" border="true">
		<psdi:label text='Current Password:'  gridrow="2" gridcol="1" adjtop="-5" />
		<psdi:label style="promptleft" text="<input type='password' name='oldpassword' title='Current Passport:' size='15' >" gridrow="2" gridcol="2" adjtop="-5"/>
		<psdi:label text='New Password:' gridrow="2" gridcol="3" adjtop="-5" />
		<psdi:label style="promptleft" text="<input type='password' name='newpassword' title='New Passport:' size='15' >" gridrow="2" gridcol="4" adjtop="-5"/>
		<psdi:label text='Verify New Password:' gridrow="2" gridcol="5" adjtop="-5" />
		<psdi:label style="promptleft" text="<input type='password' name='passwordcheck' title='Verify New Passport:' size='15' " gridrow="2" gridcol="6" adjtop="-5"/>

		<psdi:grid id="buttongrid1" buttons="2" colwidths="980" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
			<psdi:button text="Cancel" name="cancel" buttonlink="../../common/startcenters/startcenter.jsp" />
		</psdi:grid>

	</psdi:grid>

</form>
</body>
</html>


<%
	// display message if password has expired or is about to expire
	String pwdExpiryText = (String)session.getValue("MXPasswordMessage");
	if(pwdExpiryText != null)
	{
		out.println("<SCRIPT language=javascript>");
		out.println("alert(\"" + pwdExpiryText + "\");");
		out.println("</SCRIPT>");

		session.removeValue("MXPasswordMessage");
	}

	if(!ChangePasswordHandler.canUserChangePassword(pageContext))
	{
	    String noauthMsg = Resource.getMessage(request,"jspmessages","passwdNoauth");
		out.println("<SCRIPT language=javascript>");
		out.println("alert('" + noauthMsg + "');");
		session.removeValue("MXPasswordMessage");
		session.removeValue("PasswordWillExpire");
		out.println("location.replace('../../common/startcenters/startcenter.jsp')");
		out.println("</SCRIPT>");
	}

%>



<%@ include file="../../common/system/footer.jsp" %>

<script language="javascript" src="../../javascript/dynamic.js">
</script>

<SCRIPT LANGUAGE="JavaScript">
    document.all.item("oldpassword").focus();
</SCRIPT>

<!-- end jsp\app\changepwd\changepassword.jsp-->