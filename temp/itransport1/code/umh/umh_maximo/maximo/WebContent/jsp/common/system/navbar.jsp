<!-- begin jsp\common\system\navbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: navbar.jsp

		
This is the navbar for all power apps.  It is included in all power app pages.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%	  String reqURI = (String) session.getValue("currentApp");
      if ( Util.isNull(reqURI))
	     reqURI = request.getRequestURI();

	  String currentPage = (String) session.getValue("currentPage");
	  String thispage = null;
	  if (psdi.jsp.util.Util.isNull(currentPage))
		 thispage = "";
	  else
		 thispage = currentPage.substring(currentPage.lastIndexOf("/") + 1);

	String helpApp = Util.getApp(reqURI);
	helpApp = helpApp.toLowerCase();
	String helpLink = "../../help/" + helpApp + "/" + helpApp + ".htm";
	
	//clear on the input registry only if  the setValue parameter doesn't exist, because if it does
	//then it is an applet request and the registry is needed by the applet.
	//This soves the javascript error than can occur when dynamicaly including jsp pages,
	//with inputs on them, in one main page .  (ie pages with tabletabs)
	if (!Util.isParam(request, "setValue"))
	{
		Util.clearInputRegistry(request);
		pageContext.removeAttribute("clearInputs", PageContext.APPLICATION_SCOPE);
	}
%>


<%@ include file="../../common/system/navbarsupport.jsp" %>

<%  
	String userSite = "";
	psdi.util.MXSession mxs = (psdi.util.MXSession)session.getAttribute("MXSession");
	psdi.security.UserInfo userInfo = mxs.getUserInfo();
%>
<psdi:usembosetbean scope="sacontext" id="userSites" mboname="SITE" classname="psdi.jsp.beans.MboSetBean" />

<table width="100%" cellspacing="0" cellpadding="0" border="0">
	<tr> <!--  first line of navbar -->
		<td class="bgnavbar">
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td rowspan="2" width="1%">
						<a id="appImageAnchor" title="" href='javascript: firstfieldLink(); noWait();'><psdi:appimage/></a>
					</td>
					<td  class="txtappname" align="left" width="80%">
						&nbsp;<psdi:apptitle/>
					</td>

					<psdi:applinkmenu>
						<td class="menubarlinkbtn" nowrap >
							<a class="powerwhite" accesskey="r" href="<%= reqURI %>?actions=handleapplink&returnwithvalue=0"><b STYLE="ACCELERATOR:true">R</b>eturn</a>
						</td>					
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif"alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a class="powerwhite" accesskey="w" href="<%= reqURI %>?actions=handleapplink&returnwithvalue=1">Return <b STYLE="ACCELERATOR:true">W</b>ith Value</a>
						</td>
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif"alt="">
						</td>
						<td class="menubarlinkbtn" nowrap ><img src="../../images/btn_help.gif">
							<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><b STYLE="ACCELERATOR:true">H</b>elp</a>
 						</td>
					</psdi:applinkmenu>
											
					<psdi:appmenu>
						<form name="siteForm" method="post" action="<%= thispage %>?actions=lookupsite&appname=<%= Util.getApp(request) %>">
						<td class="menubarlinkbtn" nowrap>
							S<b STYLE="ACCELERATOR:true">i</b>te:&nbsp;<input class="navmenu" accesskey="i" name="site" id="site" size="15" value="<%= userInfo.getSite() %>" style="position:relative;top:-1;color:#000000" onkeydown="clickNewSite()" onclick="this.select()"><input id="sitelookup" type="image" src="../../images/img_valuelist.gif" tooltip="Look Up Site" style="position:relative;cursor:hand;top:2;border:0px">
						</td>
						</form>
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
                      		<a href="main.jsp?actions=newapp&appname=startcenter"	id="Start_Center" accesskey="c" class="powerwhite"  style="cursor:hand"><img src="../../images/btn_startcenter.gif"	border="0">&nbsp;Start <b STYLE="ACCELERATOR:true">C</b>enter</a>
						</td>
						
						<%-- 				
					
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a id="GOTO_GOTO" accesskey="g" class="powerwhite" href="javascript: noWait();" onclick="showDetailMenu('gotoMenu')" style="cursor:hand"><img src="../../images/btn_goto.gif"	border="0">&nbsp;<b STYLE="ACCELERATOR:true">G</b>o To</a>
						</td>	
					
						--%>
						
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a class="powerwhite" accesskey="s" href="<%= reqURI %>?actions=exitapp"><img src="../../images/btn_signout.gif"  border="0">&nbsp;<b STYLE="ACCELERATOR:true">S</b>ign Out</a>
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
	<tr>  <!-- Row 3 for toolbar -->
	  <td class="bgtoolbar">
	    <table border="0" cellpadding="1" 	align="left" width="100%" cellspacing="0">
		  <tr>
				<form name="queryForm" method="post" action="<%=thispage%>?doingQuery=true">
					<td class="prompt" width="360"	valign="top"	align="left" nowrap>		
						<span class="prompt" >Current Query:&nbsp;</span>
						<!-- get  all stored queries -->	
						<psdi:queryoptioncombobox visibleitems="20"/>	
						<input type="text" size="12" form="queryForm" name="querykey" onkeydown='javascript: clickQuery()'>
						<%
							String findapp = Resource.getMessage(request, "app", "QUERYFIND" );
						%>
						<input id="QueryButton" type="image" valign="bottom" border="0" src="../../images/icon_find.gif" name="find" alt="<%= findapp %>" style="border:0px;cursor:hand">&nbsp;&nbsp;&nbsp;&nbsp;	   
					</td>
				</form>	

				<form name="actionsForm" method="post" action=<%=thispage%>>
					<td width="230"  valign="top"	text-align="left" nowrap>
							<psdi:actioncombobox visibleitems="25" />		
					</td>
				</form>
	
				<form name="iconsForm" method="post" action=<%=thispage%>>	
					<td class="hdrtoolbar" width="10" >&nbsp;</td>
					<psdi:toolbar />
					<td width="*" >&nbsp;</td>					
				</form> 
		  </tr>
		</table>
	  </td>
	</tr>
</table>


<SCRIPT language="JavaScript">
	var oldSite = "<%= userInfo.getSite() %>"
	helpURL=""
	function clickQuery()
	{
		if(event.keyCode == 13)
		{ 
			document.getElementById("QueryButton").click()
			event.cancelBubble = true;
			event.returnValue=false;
		}
	}
</SCRIPT>

<SCRIPT language="JavaScript" src="../../javascript/changesite.js"></SCRIPT>

<!-- end jsp\common\system\navbar.jsp. -->