<%@ page language="java" import="itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;
%>
<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Dispatch TP 1 Page</title>
<base target="main">

<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	/*String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{*/

%>

<%

	String sel;
	sel = request.getParameter("Sel");

	/*if(sel.equals("1"))
	{
		response.sendRedirect(D00002tp + "TP401_ScreenLinesCfg.jsp" + paramStr);
	}
	else*/
    if(sel.equals("2"))
	{
		response.sendRedirect(D00002tp + "TP402_TrfCountLinkCfg.jsp" + paramStr);
	}
	/*else if(sel.equals("3"))
	{
	  // KIV
      //response.sendRedirect(REPORTweb + "?report=ERPRATE.jsp&userid=dbo/jurong@ithisdb");
	}*/
	else if(sel.equals("4"))
	{
		response.sendRedirect(D00002tp + "TP404_TravelTimeCfg.jsp" + paramStr);
	}
	/*else if(sel.equals("5"))
	{
		response.sendRedirect(D00002tp + "TP405_NetInfoLinkCfg.jsp" + paramStr);
	}*/
	else if(sel.equals("6"))
	{
		response.sendRedirect(D00002tp + "TP406_NetInfoJuncSearchBy.jsp" + paramStr);
	}
	/*else if(sel.equals("7"))
	{
		response.sendRedirect(D00002tp + "TP407_ManualCountCfg.jsp" + paramStr);
	}*/
    else if(sel.equals("8"))
	{
		response.sendRedirect(D00002tp + "TP408_JuncCountSearchBy.jsp" + paramStr);
	}

%>
</BODY>
</HTML>




