<!-- begin jsp\app\userreg\menubar.jsp-->
<%--
*************************************************************************************
Name:	menubar.jsp

Menu Area for lookups and dialogs.

Copyright 2001 MRO Software
*************************************************************************************
--%>
<%-- Menu Bar --%>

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

<table class="bgnavbar"	style="border-bottom:1px solid black;" 	width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
	<td>
		<table width="100%" cellspacing="0" cellpadding="0" border="0">
			<tr>
				<td rowspan="2" align="left" width="1%"	valign="bottom">
					<a href='javascript: firstfieldLink(); noWait();'><img src="../../images/appimg_labor.gif" border="false"></a>&nbsp;
				</td>
				<td  class="txtappname" align="left" width="80%">
			      <%	String pageTitle = 	(String)sac.getValue("pagetitle");
									if(pageTitle==null)
									{	%>
			      <psdi:apptitle/>
			      <%	}
									else
									{	%>
			      <%	if (sac !=null && sac.getAppTitle() != null)
										{	%>
			      &nbsp;<span class="txtbreadcrumbs">
			      <%= sac.getAppTitle() %>&nbsp;<font style="font:'normal bold 10pt'; color:'orange'">></font></span>
			      <%	}
										else if(lastSac !=null && lastSac.getAppTitle() != null)
										{	%>
			      <span class="txtbreadcrumbs">
			      <%= lastSac.getAppTitle() %>&nbsp;<font style="font:'normal bold 10pt'; color:'orange'">></font></span>
			      <%	}	%>
			      <%= pageTitle %>
			      <%	 sac.removeValue("pagetitle");
									}	%>
			    </td>
			</tr>
			<tr>	<!-- Row 2 for messages -->
				<td id="navbarmsg" colspan="2" rowspan="2" class="navrowmessage">
					<psdi:statustext/>
				</td>
			</tr>
		</table>
		<td valign="top" width="15%">
			<table width="50%" cellspacing="3" cellpadding="" border="0" align="right">
				<tr>
					<td class="menubarlinkbtn" align="right"	nowrap >
						<a class="powerwhite" accesskey="h" target="Help" href=<%= helpLink %>><img src="../../images/btn_help.gif"	border="0">&nbsp;&nbsp;<b STYLE="ACCELERATOR:true">H</b>elp</a>
					</td>
				</tr>
			</table>
		</td>
  </tr>
</table>
<!-- end jsp\app\userreg\menubar.jsp-->
