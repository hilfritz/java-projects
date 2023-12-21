<!-- begin jsp\app\woreq\navbar.jsp -->

<%-- 
*********************************************************************************************************
Name: navbar.jsp
		
Navbar for Work Requests

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<table width="100%" cellspacing="0" cellpadding="0" border="0">
	<tr> <!--  row 1 swirl + first line of navbar -->
		<td align="left" class="navrow">&nbsp;</td>
		<td class="navrow" valign="bottom" width="25%">
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>  
					<td class="navmenu" valign="bottom">
						<img src="../../images/img_header_curve.gif" valign="bottom" align="left" vspace="0" hspace="0">
					</td>
					<td class="navmenu" nowrap >
						<a class="powerwhite" href="main.jsp">Go to Start Center</a>
					</td>
					<td class="navmenu">
						<img border="0" src="../../images/img_topnav_separator.gif">
					</td>
					<td class="navmenu" nowrap >
						<a class="powerwhite" accesskey="s" href="../../common/system/logout.jsp"><b STYLE="ACCELERATOR:true">S</b>ign Out</a>
					</td>
					<td class="navmenu">
						<img border="0" src="../../images/img_topnav_separator.gif">
					</td>
					<td class="navmenu" nowrap >
						<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><b STYLE="ACCELERATOR:true">H</b>elp</a>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	
	<tr>	<!-- Row 2 for messages and logo -->
		<td class="navrow" align="center">
			<psdi:statustext/>
		</td>
		<td class="navrow" colspan="3" align="right">
			<!-- <img src="../../images/img_logo_maximo.gif" valign="bottom" align="right" vspace="0" hspace="0"> -->
		</td>
	</tr>
</table>

<psdi:usembosetbean	scope="sacontext" id="inboxBean" mboname="WFASSIGNMENT" classname="psdi.jsp.app.inbox.InboxBean"/>



<!-- end jsp\app\woreq\navbar.jsp -->