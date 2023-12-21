<!-- begin jsp\app\changepwd\navbar.jsp.-->

<%-- 
*********************************************************************************************************
Name: navbar.jsp
Author: Rajesh Gopalakrishnan
		
Navbar for the Change Password page.
*********************************************************************************************************
--%>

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
						Change Password
					</td>
					
				<%
				
				if(!((session.getValue("PasswordWillExpire")==null) && (session.getValue("PasswordExpired") != null)))
				{
				%>
					<td class="navrow1" align="center" width="8%">
						<a href="../main/main.jsp">
						<img border="0" src="../../images/img_home.gif"></a>
					</td>						
				<%
				}
				%>
					<td class="navrow1" align="center" width="8%">
						<a target="Support" href="http://www.mro.com/support/contact">
						<img border="0" src="../../images/img_contactus.gif"></a>
					</td>
					<td class="navrow1" align="center" width="8%">
						<a target="Help" href="../../help/main/mainhelp.htm">
						<img border="0" src="../../images/img_help.gif"></a>
					</td>
					<td class="navrow1" align="center" width="8%">
						<a href="../../common/system/logout.jsp">
						<img border="0" src="../../images/img_signout.gif"></a>
					</td>
				</tr>
			</table>
		</td>
	</tr>

</table>

<!-- end jsp\app\changepwd\navbar.jsp-->