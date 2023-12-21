<%-- 
*********************************************************************************************************
Name: loginverification.jsp
Author: Rajesh Gopalakrishnan
		
		
This page displays the log in verification form for users. It is to be called by
customer for any process that requires verification of logged-in user to check 
if the user who logs in currently is the same user who logged-in originally.

*********************************************************************************************************
--%>


<%@ page import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* " %>

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<% LoginVerification.handleRequest(request, response, Authenticator); %>

<html>

<head>
<title>User Verification</title>
<link rel=stylesheet type="text/css" href="../../css/maximo.css">
</head>

<body>

<%-- Standard navigation bar for login verification --%>

<table width="100%" cellspacing="0" cellpadding="0" border="0">
			
	<tr> <!--  row 1 swirl + first line of navbar -->
		<td rowspan="2" colspan="1" width="1%" valign="top" align="right">
			<img src="../../images/img_logo_whitebg.gif" valign="bottom" align="right" 
			vspace="0" hspace="0">
		</td>
		
		<td valign="top">
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td class="navrow1" width="65%" height="30">
						User Verification
					</td>
					<td class="navrow1" align="center" width="8%">
						<a target="Help" href="../../help/main/mainhelp.htm">
						<img border="0" src="../../images/img_help.gif"></a>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	
</table>
	
	
	


<form name="login" method="post" action="../../common/system/loginverification.jsp">


<table border="0" cellpadding="0" cellspacing="0" height="20%" width="100%">
	<tr>
		<td align = center>Please re-enter your username and password for verification.</td>
	</tr>
</table>

	
<table border="0" cellpadding="0" cellspacing="0" width="100%">
	<tr>
		<td>
			<table align=center border="0"  style="border: thin inset">
				<tr>
					<td width="30%" align=right>User Name:&nbsp;</td>
					<td width="30%"><input type="text" name="username" size="15" ></td>
					<td width="35%"></td>
				</tr>
				<tr>
					<td width="30%" align=right>Password:&nbsp;</td>
					<td width="30%"><input type="password" name="password" size="15" ></td>
					<td width="35%"><input type="submit" name="login" value=" Continue " ></td>
				</tr>

			</table>
		</td>
		
	</tr>
	
	
</table>



</form>
</body>
</html>


<%	
		
	HttpSession s = request.getSession(true);
	
	String blkdUser  = (String)session.getValue("blockedException");
	if(!Util.isNull(blkdUser))
	{
				
		s.removeValue("blockedException");
		String text = (String)s.getValue("MXMessage");
				
		if(text != null)
		{
			s.removeValue("MXMessage");
					
			Authenticator.disconnect();
			out.println("<SCRIPT language=javascript>");
			out.println("alert(\"" +text + "\");");
			out.println("window.navigate(\"../../common/system/logout.jsp\");");
			out.println("</SCRIPT>");
			
		}
	}
	
%>	




<%@ include file="../../common/system/footer.jsp" %>