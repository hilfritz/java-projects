<!-- begin jsp\common\system\scnavbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: scnavbar.jsp

		
This is the navbar for dialog pages for startcenter portlets configuration apps.
It only has a the menu bar.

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
		<td class="bgnavbar" style="border: 1; border-bottom-style: solid;border-color:#000000">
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
												
						<td class="menubarlinkbtn" nowrap >
                      		<a href="main.jsp?actions=newapp&appname=startcenter"	id="Start_Center" accesskey="c" class="powerwhite"  style="cursor:hand"><img src="../../images/btn_startcenter.gif"	border="0">&nbsp;Start <b STYLE="ACCELERATOR:true">C</b>enter</a>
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
							<a class="powerwhite" accesskey="s" href="<%= reqURI %>?actions=exitapp"><img src="../../images/btn_signout.gif"  border="0">&nbsp;<b STYLE="ACCELERATOR:true">S</b>ign Out</a>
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

<!-- end jsp\common\system\scnavbar.jsp. -->