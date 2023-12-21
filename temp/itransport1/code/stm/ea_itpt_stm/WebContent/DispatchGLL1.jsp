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
<title>Dispatch GLIDE Level 1 Page</title>
<base target="main">
<%@ include file="webaddress.jsp" %>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	/*String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("GLIDE")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>

<%

	String sel;
	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		response.sendRedirect(STATweb + "GLIDE301_DailyCfg.jsp" + paramStr);
	}
	else if(sel.equals("2")){
		response.sendRedirect(STATweb + "GLIDE302_BOFYCfg.jsp" + paramStr);
	}
	else if(sel.equals("3")){
		response.sendRedirect(STATweb + "GLIDE303_TrfLightCfg.jsp" + paramStr);
	}
	else if(sel.equals("4")){
		response.sendRedirect(STATweb + "GLIDE304_TelcomCfg.jsp" + paramStr);
	}
	else if(sel.equals("5")){
		response.sendRedirect(STATweb + "GLIDE305_MaintainCfg.jsp" + paramStr);
	}
	else if(sel.equals("6")){
		response.sendRedirect(STATweb + "GLIDE306_DetectorCfg.jsp" + paramStr);
	}
	else if(sel.equals("7")){
		response.sendRedirect(STATweb + "GLIDE307_SACfg.jsp" + paramStr);
	}
%>

</BODY>
</HTML>




