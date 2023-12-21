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
	/*String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");

	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/
%>


<%

	String sel;
	sel = request.getParameter("Sel");

	if(sel.equals("4")){
	    String name1="",name2="",name3="",name4="",name5="";
		String mpsh="00",mpsm="00",mpeh="00",mpem="00",opsh="00",opsm="00",opeh="00",opem="00",epsh="00",epsm="00",epeh="00",epem="00";
		String src="init";
		String redstr= STATweb;
		redstr=redstr.concat("TM504_TrfResZoneMain.jsp"+ paramStr+"&src=");
		redstr=redstr.concat(src);
		redstr=redstr.concat("&mpsh=");
		redstr=redstr.concat(mpsh);
		redstr=redstr.concat("&mpsm=");
		redstr=redstr.concat(mpsm);
		redstr=redstr.concat("&mpeh=");
		redstr=redstr.concat(mpeh);
		redstr=redstr.concat("&mpem=");
		redstr=redstr.concat(mpem);
		redstr=redstr.concat("&opsh=");
		redstr=redstr.concat(opsh);
		redstr=redstr.concat("&opsm=");
		redstr=redstr.concat(opsm);
		redstr=redstr.concat("&opeh=");
		redstr=redstr.concat(opeh);
		redstr=redstr.concat("&opem=");
		redstr=redstr.concat(opem);
		redstr=redstr.concat("&epsh=");
		redstr=redstr.concat(epsh);
		redstr=redstr.concat("&epsm=");
		redstr=redstr.concat(epsm);
		redstr=redstr.concat("&epeh=");
		redstr=redstr.concat(epeh);
		redstr=redstr.concat("&epem=");
		redstr=redstr.concat(epem);
		redstr=redstr.concat("&name1=");
		redstr=redstr.concat(name1);	
		redstr=redstr.concat("&name2=");
		redstr=redstr.concat(name2);	
		redstr=redstr.concat("&name3=");
		redstr=redstr.concat(name3);	
		redstr=redstr.concat("&name4=");
		redstr=redstr.concat(name4);	
		redstr=redstr.concat("&name5=");
		redstr=redstr.concat(name5);					
		response.sendRedirect(redstr);
	}
	else if(sel.equals("5")){
		response.sendRedirect(STATweb + "TM505_LOSMajorExpCfg.jsp" + paramStr + "&firstload="+"1");
	}
	else if(sel.equals("9")){
		response.sendRedirect(STATweb + "TM509_ManualCountCfg.jsp" + paramStr);
	}
	else if(sel.equals("10")){
		response.sendRedirect(STATweb + "TM510_AutoCountCfg.jsp" + paramStr);
	}
	else if(sel.equals("12")){
		response.sendRedirect(STATweb + "TM512_NetInfoJuncSearchBy.jsp" + paramStr);
	}
	else if(sel.equals("13")){
		//response.sendRedirect(STATweb + "TM513_EaSpeedCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Speed&AreaType=EA");
	}
	else if(sel.equals("14")){
		//response.sendRedirect(STATweb + "TM514_EaVolCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Count&AreaType=EA");
	}
	else if(sel.equals("15")){
		//response.sendRedirect(STATweb + "TM515_EaOccCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Occupancy&AreaType=EA");
	}
	else if(sel.equals("16")){
		//response.sendRedirect(STATweb + "TM516_EaHwayCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Headway&AreaType=EA");
	}
	else if(sel.equals("17")){
		response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Speed&AreaType=WVT");
	}
	else if(sel.equals("18")){
		//response.sendRedirect(STATweb + "TM514_WSVVolCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Count&AreaType=WVT");
	}
	else if(sel.equals("19")){
		//response.sendRedirect(STATweb + "TM515_WSVOccCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Occupancy&AreaType=WVT");
	}
	else if(sel.equals("20")){
		//response.sendRedirect(STATweb + "TM516_WSVHwayCfg.jsp" + paramStr);
                response.sendRedirect(STATweb + "TM513_FlexConfig.jsp" + paramStr + "&ReportSelected=Headway&AreaType=WVT");
	}
%>

</BODY>
</HTML>




