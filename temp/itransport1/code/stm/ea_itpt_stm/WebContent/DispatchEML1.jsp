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
<title>Dispatch EMAS Level 1 Page</title>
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
	String sel; 
    sel = request.getParameter("Sel");  
    if(sel.equals("1")){
        response.sendRedirect(STATweb + "EMAS201_IRcfg.jsp" + paramStr);   }   
    else if(sel.equals("2")){
        response.sendRedirect(STATweb + "EMAS202_TowServCfg.jsp" + paramStr);  }
    else if(sel.equals("3")){
        response.sendRedirect(STATweb + "EMAS203_OpsCfg.jsp" + paramStr);  }
    else if(sel.equals("4")){
        response.sendRedirect(STATweb + "EMAS204_TunOpCfg.jsp" + paramStr);    }       
    else if(sel.equals("5")){
        response.sendRedirect(STATweb + "EMAS205_LateCaseCfg.jsp" + paramStr); }
    else if(sel.equals("6")){
        response.sendRedirect(STATweb + "EMAS206_TunLateCaseCfg.jsp" + paramStr);  }       
    else if(sel.equals("7")){
        response.sendRedirect(STATweb + "EMAS207_SumEwyCfg.jsp" + paramStr);   }       
    else if(sel.equals("8")){
        response.sendRedirect(STATweb + "EMAS208_SttCalCfg.jsp" + paramStr);   }       
    else if(sel.equals("9")){
        response.sendRedirect(STATweb + "EMAS209_StatusChgCfg.jsp" + paramStr);    }       
    else if(sel.equals("10")){
        response.sendRedirect(STATweb + "EMAS210_EwyCrewCfg.jsp" + paramStr);  }       
    else if(sel.equals("11")){
        response.sendRedirect(STATweb + "EMAS211_TunCrewCfg.jsp" + paramStr);  } 
    else if(sel.equals("12")){
        response.sendRedirect(STATweb + "EMAS212_BDownCfg.jsp" + paramStr);    }       
    else if(sel.equals("13")){
        response.sendRedirect(STATweb + "EMAS213_AccEwyCfg.jsp" + paramStr);}          
    else if(sel.equals("14")){
        response.sendRedirect(STATweb + "EMAS214_AllAccCfg.jsp" + paramStr);   }       
    else if(sel.equals("15")){
        response.sendRedirect(STATweb + "EMAS215_OpLogCfg.jsp" + paramStr);    }       
    else if(sel.equals("16")){
        response.sendRedirect(STATweb + "EMAS216_TechAlarmCfg.jsp" + paramStr);    }       
    else if(sel.equals("17")){
        response.sendRedirect(STATweb + "EMAS217_HisIRCfg.jsp" + paramStr);    }       
    else if(sel.equals("18")){
        response.sendRedirect(STATweb + "EMAS218_PMCSCfg.jsp" + paramStr); }       
    else if(sel.equals("19")){
        response.sendRedirect(STATweb + "EMAS219_FELSCfg.jsp" + paramStr); }       
    else if(sel.equals("20")){
        response.sendRedirect(STATweb + "EMAS220_TrfAlertCfg.jsp" + paramStr); }       
    else if(sel.equals("21")){
        response.sendRedirect(STATweb + "EMAS221_ITEquipFault.jsp" + paramStr);    }
    else if(sel.equals("24")){
        response.sendRedirect(STATweb + "EMAS24_VolCfg.jsp" + paramStr); }
    else if(sel.equals("25")){
        response.sendRedirect(STATweb + "EMAS25_FCTOpCfg.jsp" + paramStr); }
    else if(sel.equals("26")){		
		response.sendRedirect(STATweb + "EMAS222_LtmResCfg.jsp" + paramStr);}
	else if(sel.equals("27")){		
		response.sendRedirect(STATweb + "EMAS223_LtmAllCfg.jsp" + paramStr);}

    //else if(sel.equals("22")){
    //  response.sendRedirect(STATweb + "EMAS221_ITEquipFault.jsp");  }
    //else if(sel.equals("23")){
    //  response.sendRedirect(STATweb + "EMAS221_ITEquipFault.jsp");  }
%>
</BODY>
</HTML>