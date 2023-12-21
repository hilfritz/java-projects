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
<title>Dispatch EMAS Arterial Level 1 Page</title>
<base target="main">
<%@ include file="webaddress.jsp"%>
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
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");	
	}
	else if(deptId.equals("EA")||deptId.equals("ITSC")||deptId.equals("STAT"))

	{*/
%>

<%
		String sel;	
		sel = request.getParameter("Sel");	
		if(sel.equals("1")){
			response.sendRedirect(STATweb + "EA801_IRcfg.jsp" + paramStr);	}	
		else if(sel.equals("2")){
			response.sendRedirect(STATweb + "EA802_TowServCfg.jsp" + paramStr);	}
		else if(sel.equals("3")){
			response.sendRedirect(STATweb +  "EA803_OpsCfg.jsp" + paramStr);	}
		else if(sel.equals("4")){
			response.sendRedirect(STATweb +  "EA804_LateCaseCfg.jsp" + paramStr);	}		
		else if(sel.equals("5")){
			response.sendRedirect(STATweb +  "EA805_StatusChgCfg.jsp" + paramStr);	}		
		else if(sel.equals("6")){
			response.sendRedirect(STATweb +  "EA806_CrewCfg.jsp" + paramStr);	}		
		else if(sel.equals("7")){
			response.sendRedirect(STATweb +  "EA807_BDownCfg.jsp" + paramStr);	}		
		else if(sel.equals("8")){
			response.sendRedirect(STATweb +  "EA808_AllAccCfg.jsp" + paramStr);	}		
		else if(sel.equals("9")){
			response.sendRedirect(STATweb +  "EA809_OpLogCfg.jsp" + paramStr);	}		
		else if(sel.equals("10")){
			response.sendRedirect(STATweb +  "EA810_HisIRCfg.jsp" + paramStr);	}		
		else if(sel.equals("11")){
			response.sendRedirect(STATweb +  "EA811_FELSCfg.jsp" + paramStr);	}		
		else if(sel.equals("12")){
			response.sendRedirect(STATweb +  "EA812_VolCfg.jsp" + paramStr);	}		
		else if(sel.equals("13")){
			response.sendRedirect(STATweb +  "EA813_LtmResCfg.jsp" + paramStr);}			
		else if(sel.equals("14")){
			response.sendRedirect(STATweb +  "EA814_LtmAllCfg.jsp" + paramStr);	}		
		else if(sel.equals("15")){
			response.sendRedirect(STATweb +  "EA815_PgsCfg.jsp" + paramStr);	}				
%>
</BODY>
</HTML>