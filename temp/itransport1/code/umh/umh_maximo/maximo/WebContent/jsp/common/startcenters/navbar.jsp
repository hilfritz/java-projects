<!-- begin navbar.jsp -->

<%-- 
*********************************************************************************************************
Name: navbar.jsp
		
Navbar for Start Centers

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/navbarsupport.jsp" %>

<%  
	String userSite = "";
	psdi.util.MXSession mxsession = (psdi.util.MXSession)session.getAttribute("MXSession");
	psdi.security.UserInfo uInfo = mxsession.getUserInfo();
%>


<table class="navmenuschome"  width="100%" cellspacing="0" cellpadding="0" border="0">
	<tr> <!--  row 1 swirl + first line of navbar -->
		<td class="navrow" rowspan="2" width="5%" colspan="1" align="left">
			<!-- <img src="../../images/img_logo_4i.gif" valign="bottom" align="left" vspace="0" hspace="0"> -->
		</td>
		<td align="left">
			&nbsp;
		</td>
		<td class="navrow" valign="bottom" width="30%">
			<table class="navmenuschome"  width="100%" cellspacing="0" cellpadding="2" border="0">
					<form name="siteForm" method="post" action="startcenter.jsp?actions=lookupsite&appname=startcenters">
					<td nowrap>
						S<u STYLE="ACCELERATOR:true">i</u>te:&nbsp;<input class="navmenu" accesskey="i" name="site" id="siteField" size="15" value="<%= uInfo.getSite() %>" style="position:relative;top:-1;color:#000000" onkeydown="clickNewSite()" onclick="this.select()"><input id="sitelookup" type="image" src="../../images/startcenters/img_valuelist.gif" tooltip="Look Up Site" style="position:relative;cursor:hand;top:2;border:0px">
					</td>
					</form>
					
					
<%-- 				
					
  				    <td class="navmenu" nowrap>
						&nbsp;<img border="0" src="../../images/startcenters/menubar_divider_schome.gif">					
					</td>	
					<td class="navmenu" nowrap>
						&nbsp;&nbsp;<a id="GOTO_GOTO" accesskey="g" class="menubarschome" href="javascript: noWait();" onclick='javascript:showDetailMenu("gotoMenu")' style="cursor:hand"><b STYLE="ACCELERATOR:true" onclick='javascript:showDetailMenu("gotoMenu")'><img border="0" src="../../images/startcenters/btn_goto_schome.gif"></a> 
						<a id="GOTO_GOTO" accesskey="g" class="menubarschome" href="javascript: noWait();" onclick='javascript:showDetailMenu("gotoMenu")' style="cursor:hand"><u STYLE="ACCELERATOR:true" onclick='javascript:showDetailMenu("gotoMenu")'>G</u>o To</a>&nbsp;&nbsp;
					</td>	
--%>
					
  				    <td class="navmenu" nowrap>
						&nbsp;<img border="0" src="../../images/startcenters/menubar_divider_schome.gif">					
					</td>
					<td class="navmenu" nowrap>
						&nbsp;&nbsp;<a class="menubarschome" accesskey="s" href="../../common/system/logout.jsp"><img border="0" src="../../images/startcenters/btn_signout_schome.gif"></a>
						<a class="menubarschome" accesskey="s" href="../../common/system/logout.jsp"><u STYLE="ACCELERATOR:true">S</u>ign Out</a>&nbsp&nbsp
					</td>
  				    <td class="navmenu" nowrap>
						&nbsp;<img border="0" src="../../images/startcenters/menubar_divider_schome.gif">					
					</td>
					<td class="navmenu" nowrap>
						&nbsp;&nbsp;<a id="HELP" accesskey="h" class="menubarschome" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><img border="0" src="../../images/startcenters/btn_help_schome.gif"></a>
						<a id="HELP" accesskey="h" class="menubarschome" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><u STYLE="ACCELERATOR:true">H</u>elp</a>&nbsp&nbsp&nbsp
					</td>
				</tr>
			</table>
		</td>
	</tr>
	
	<tr>	<!-- Row 2 for messages and logo -->
		<td class="navrow" align="center">
			<%= Util.displayNavBarMessage(pageContext) %>
		</td>
		<td class="navrow" colspan="3" align="right">
			<!-- <img src="../../images/img_logo_maximo.gif" valign="bottom" align="right" vspace="0" hspace="0"> -->
		</td>
	</tr>
</table>

<psdi:usembosetbean	scope="sacontext" id="inboxBean" mboname="WFASSIGNMENT" classname="psdi.jsp.app.inbox.InboxBean"  orderby="siteid ASC, priority DESC"/>
<psdi:usembosetbean scope="sacontext" id="kpiBean" mboname="kpi" classname="psdi.jsp.beans.MboSetBean"/>

<% 						 
	if ( InboxHandler.handleRequest( pageContext ) )
		return;
%>

<SCRIPT language="JavaScript">
var oldSite = "<%= uInfo.getSite() %>"
</SCRIPT>

<SCRIPT language="JavaScript" src="../../javascript/changesite.js"></SCRIPT>
<!-- end navbar.jsp -->