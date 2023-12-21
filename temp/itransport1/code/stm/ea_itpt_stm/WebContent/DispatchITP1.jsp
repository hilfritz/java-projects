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
<title>Dispatch ITP 1 Page</title>
<base target="main">
<%@ include file="webaddress.jsp"%>

 <script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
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
	else if(deptId.equals("TEWG")||(deptId.equals("ITSC"))||(deptId.equals("STAT"))){*/
%>

<%

	String sel;
	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		response.sendRedirect(STATweb + "TEWG101_EMASrawCfg.jsp" + paramStr);
	}
	else if(sel.equals("2")){
		response.sendRedirect(STATweb + "TEWG101_ERPrawCfg.jsp" + paramStr);
	}
	else if(sel.equals("3")){	
		response.sendRedirect(STATweb + "TEWG101_GLIDErawCfg.jsp" + paramStr);	
	}
	else if(sel.equals("4")){
		response.sendRedirect(STATweb + "TEWG101_TrfScanRawSearchBy.jsp" + paramStr);
	}
	else if(sel.equals("5")){
		response.sendRedirect(STATweb + "TEWG101_EACrawCfg.jsp" + paramStr);
	}
	else if(sel.equals("6")){
		response.sendRedirect(STATweb + "TEWG101_KPErawCfg.jsp" + paramStr);
	}
	else if(sel.equals("7")){
		response.sendRedirect(STATweb + "TEWG101_WSVrawCfg.jsp" + paramStr);
	}
	else if(sel.equals("8")){
		response.sendRedirect(STATweb + "TEWG101_CTErawCfg.jsp" + paramStr);
	}
	else if(sel.equals("9")){
		response.sendRedirect(STATweb + "TEWG101_FCTrawCfg.jsp" + paramStr);
	}
%>
</BODY>
</HTML>




