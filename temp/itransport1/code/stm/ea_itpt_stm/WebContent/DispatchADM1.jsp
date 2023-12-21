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
<title>Dispatch TM L1 Page</title>
<base target="main">
<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<%

	String sel;
	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		response.sendRedirect(STATweb + "ADM101_InactiveUserSumCfg.jsp" + paramStr);
	}
	else if(sel.equals("2")){
		response.sendRedirect(STATweb + "ADM102_FuncAccessSumCfg.jsp" + paramStr);
	}
	else if(sel.equals("3")){
		response.sendRedirect(STATweb + "ADM100_AuditTrailCfg.jsp" + paramStr);
	}

%>

</BODY>
</HTML>




