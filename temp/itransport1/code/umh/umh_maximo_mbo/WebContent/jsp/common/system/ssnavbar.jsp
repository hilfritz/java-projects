<!-- begin jsp\common\system\ssnavbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: ssnavbar.jsp

		
This is the navbar for the self service apps.  It is included in all self service app pages.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<psdi:handlerequest classname="psdi.jsp.common.ApplinkHandler" />

<%	
	String reqURI = (String) request.getRequestURI();
	String lastURI = (String) session.getValue("previousURI");
	
	int slash = reqURI.lastIndexOf("/") + 1;
	int dot = reqURI.lastIndexOf(".");
	String pageName = reqURI.substring(slash, dot);
	String helpLink = null;
	
	String helpURL = "../../help";
	javax.naming.InitialContext ctx = null;
	
	try
	{
		ctx = new javax.naming.InitialContext();
		helpURL = (String)ctx.lookup("java:comp/env/helpurl");
	}
	catch (Exception ex)
	{
		// Ignore exception. Stack tarce is not printed here
		// because of backward compatibility with Release 5.1
	}
	finally
	{
		try {
			if (ctx != null) ctx.close();
		} catch (Exception ex) { }
	}
	
	if (reqURI.indexOf("common") > -1)
	{
		helpLink = helpURL + "/common/" + Util.getApp(reqURI).toLowerCase() + "/" + pageName + ".htm";	
	}
	else
	{
		helpLink = helpURL + "/" + Util.getApp(reqURI).toLowerCase() + "/" + pageName + ".htm";	
	}

	SAContext lastSac = null;
	
	SAContext sac = null;
	
	sac = SAContext.get(session, reqURI);
	
	if (!Util.isNull(lastURI))
		lastSac = SAContext.get(session, lastURI);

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


<psdi:usembosetbean scope="sacontext" id="userSites" mboname="SITE" classname="psdi.jsp.beans.MboSetBean" />

<table class="bgnavbar"	style="border-bottom:1px solid black;" 	width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td>
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td rowspan="2" width="1%">
						<a id="appImageAnchor" title="" href='javascript: firstfieldLink(); noWait();'><psdi:appimage/></a>
					</td>
					<td  class="txtappname" align="left" width="80%">
				      <%	String pageTitle = 	(String)sac.getValue("pagetitle");
										if(pageTitle==null)
										{	%>
				      &nbsp;<psdi:apptitle/> 
				      <%	}	
										else
										{	%>
				      <%	if (sac !=null && sac.getAppTitle() != null)
											{	%>
				      <a span class="txtbreadcrumbs"> 
				      <%= sac.getAppTitle() %></a>&nbsp;<font style="font:'normal bold 10pt'; color:'orange'">></font></span> 
				      <%	}
											else if(lastSac !=null && lastSac.getAppTitle() != null)
											{	%>
				      <a span class="txtbreadcrumbs"> 
				      <%= lastSac.getAppTitle() %></a>&nbsp;<font style="font:'normal bold 10pt'; color:'orange'">></font></span> 
				      <%	}	%>
				      <%= pageTitle %> 
				      <%	 sac.removeValue("pagetitle"); 
										}	%>
				    </td>
					
					<psdi:applinkmenu>
						<td class="menubarlinkbtn"  valign="top" width="15%">
							<table width="100%" cellspacing="0" cellpadding="2" border="0" align="right">
								<tr>  
									<td class="menubarlinkbtn" nowrap >
				                  		<a href="main.jsp?actions=newapp&appname=startcenter"	id="Start_Center" accesskey="c" class="powerwhite"  style="cursor:hand"><img src="../../images/btn_startcenter.gif"	border="0">&nbsp;Start <b STYLE="ACCELERATOR:true">C</b>enter</a>
									</td>
									<td>
										<img border="0" src="../../images/menubar_divider.gif" alt="">
									</td>
									<td class="menubarlinkbtn" nowrap >
										<a id="GOTO_GOTO" accesskey="g" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("gotoMenu")' style="cursor:hand"><b STYLE="ACCELERATOR:true" onclick='javascript:showDetailMenu("gotoMenu")'><img border="0" src="../../images/btn_goto.gif"></a> 
										<a id="GOTO_GOTO" accesskey="g" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("gotoMenu")' style="cursor:hand"><b STYLE="ACCELERATOR:true" onclick='javascript:showDetailMenu("gotoMenu")'>G</b>o To</a>
									</td>
									<td>
										<img border="0" src="../../images/menubar_divider.gif" alt="">
									</td>
									<td	class="menubarlinkbtn" nowrap>
										<a class="powerwhite" accesskey="s" href="../../common/system/logout.jsp"><img border="0" src="../../images/btn_signout.gif"></a>
										<a class="powerwhite" accesskey="s" href="../../common/system/logout.jsp"><b STYLE="ACCELERATOR:true">S</b>ign Out</a>&nbsp
									</td>
									<td>
										<img border="0" src="../../images/menubar_divider.gif" alt="">
									</td>
									<td	class="menubarlinkbtn" nowrap>
										<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><img border="0" src="../../images/btn_help.gif"></a>
										<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><b STYLE="ACCELERATOR:true">H</b>elp</a>
									</td>
								</tr>
							</table>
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
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><img src="../../images/btn_help.gif" border="0">&nbsp;<b STYLE="ACCELERATOR:true">H</b>elp</a>
						</td>
					</psdi:appmenu>
				</tr>
				<tr><!-- Row 2 for messages -->
					<td id="navbarmsg"  colspan="9"	class="navrowmessage">
						<psdi:statustext/>
					</td>
				</tr>
			</table>
		</td>
	</tr>	
</table>


<SCRIPT language="JavaScript">
function clickQuery()
{
	if(event.keyCode == 13)
	{ 
		document.getElementById("QueryButton").focus()
	}
}

</SCRIPT>

<!-- end jsp\common\system\ssnavbar.jsp. -->