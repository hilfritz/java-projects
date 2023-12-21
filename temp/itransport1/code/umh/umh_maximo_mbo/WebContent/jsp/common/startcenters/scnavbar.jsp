<!-- begin jsp\common\startcenters\scnavbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: scnavbar.jsp

		
This is the navbar for personalized startcenter.

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/navbarsupport.jsp" %>

<psdi:usembosetbean	scope="sacontext" id="inboxBean" mboname="WFASSIGNMENT" classname="psdi.jsp.app.inbox.InboxBean"  orderby="siteid ASC, priority DESC"/>


<%  
	String userSite = "";
	psdi.util.MXSession mxs = (psdi.util.MXSession)session.getAttribute("MXSession");
	psdi.security.UserInfo userInfo = mxs.getUserInfo();
%>

<table width="100%" cellspacing="0" cellpadding="0" border="0	">
	<tr> <!--  first line of navbar -->
		<td class="bgnavbar" style="border: 1; border-bottom-style: solid;border-color:#000000">
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td rowspan="2" width="1%">
						<img class="appimage" border="0" src="../../images/appimg_dialogs.gif" valign = "bottom" align = "right" vspace = "0" hspace =  "0" alt="">
					</td>
					<td  class="txtappname"  width="80%">
						&nbsp;Welcome, <%= inboxBean.getUserName() %>
					</td>
					
											
					<psdi:appmenu>
						<form name="siteForm" method="post" action="startcenter.jsp?actions=lookupsite&appname=startcenters">
						<td class="menubarlinkbtn" nowrap>
							S<b STYLE="ACCELERATOR:true">i</b>te:&nbsp;<input class="navmenu" accesskey="i" name="site" id="site" size="15" value="<%= userInfo.getSite() %>" style="position:relative;top:-1;color:#000000" onkeydown="clickNewSite()" onclick="this.select()"><input id="sitelookup" type="image" src="../../images/img_valuelist.gif" tooltip="Look Up Site" style="position:relative;cursor:hand;top:2;border:0px">
						</td>
						</form>
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						
						<td class="menubarlinkbtn" nowrap >
							<a id="CHANGE" accesskey="c" class="powerwhite" href="javascript:changeContent();" style="cursor:hand"><img src="../../images/btn_goto.gif"	border="0">&nbsp;<b STYLE="ACCELERATOR:true">C</b>hange Layout / Content</a>
						</td>	
						

						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a id="GOTO_GOTO" accesskey="g" class="powerwhite" href="javascript: noWait();" onclick="showDetailMenu('gotoMenu')" style="cursor:hand"><img src="../../images/btn_goto.gif"	border="0">&nbsp;<b STYLE="ACCELERATOR:true">G</b>o To</a>
						</td>	
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						
						<td class="menubarlinkbtn" nowrap >
							<a id="SIGNOUT" accesskey="s" class="powerwhite"   href="javascript:signOut();" style="cursor:hand"><img src="../../images/btn_signout.gif"  border="0">&nbsp;<b STYLE="ACCELERATOR:true">S</b>ign Out</a>
						</td>	
						
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><img src="../../images/btn_help.gif" border="0">&nbsp;<b STYLE="ACCELERATOR:true">H</b>elp</a>
						</td>
					</psdi:appmenu>
				</tr>
				
				<tr>	<!-- Row 2 for messages -->
					<td id="navbarmsg" colspan="9" class="navrowmessage">
						<psdi:statustext/>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

<% 						 
	if ( InboxHandler.handleRequest( pageContext ) )
		return;
%>

<SCRIPT language="JavaScript">
var oldSite = "<%= userInfo.getSite() %>"
</SCRIPT>

<SCRIPT language="JavaScript" src="../../javascript/changesite.js"></SCRIPT>



<!-- begin jsp\common\startcenters\scnavbar.jsp. -->