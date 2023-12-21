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
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg)
{
    alert(Msg);
    top.document.location = "<%=EMASReport%>Template.jsp";
}
</script>
</HEAD>


<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">
<%
	String sel; 
    sel = request.getParameter("Sel");  
    if(sel.equals("1")){
        response.sendRedirect(EMASReport + "EMAS201_IRcfg.jsp" + paramStr);   }   
    else if(sel.equals("2")){
        response.sendRedirect(EMASReport + "EMAS202_TowServCfg.jsp" + paramStr);  }
    else if(sel.equals("3")){
        response.sendRedirect(EMASReport + "EMAS203_OpsCfg.jsp" + paramStr);  }
    else if(sel.equals("4")){
        response.sendRedirect(EMASReport + "EMAS204_TunOpCfg.jsp" + paramStr);    }       
    else if(sel.equals("5")){
        response.sendRedirect(EMASReport + "EMAS205_LateCaseCfg.jsp" + paramStr); }    
    else if(sel.equals("6")){ //7
        response.sendRedirect(EMASReport + "EMAS207_SumEwyCfg.jsp" + paramStr);   }             
    else if(sel.equals("7")){ //9
        response.sendRedirect(EMASReport + "EMAS209_StatusChgCfg.jsp" + paramStr);    }       
    else if(sel.equals("8")){ //10
        response.sendRedirect(EMASReport + "EMAS210_EwyCrewCfg.jsp" + paramStr);  }       
    else if(sel.equals("9")){ //12
        response.sendRedirect(EMASReport + "EMAS212_BDownCfg.jsp" + paramStr);    }       
    else if(sel.equals("10")){ //13
        response.sendRedirect(EMASReport + "EMAS213_AccEwyCfg.jsp" + paramStr);}          
    else if(sel.equals("11")){ //14
        response.sendRedirect(EMASReport + "EMAS214_AllAccCfg.jsp" + paramStr);   }       
    else if(sel.equals("12")){ //15
        response.sendRedirect(EMASReport + "EMAS215_OpLogCfg.jsp" + paramStr);    }       
    else if(sel.equals("13")){ //16
        response.sendRedirect(EMASReport + "EMAS216_TechAlarmCfg.jsp" + paramStr);    }       
    else if(sel.equals("14")){ //17
        response.sendRedirect(EMASReport + "EMAS217_HisIRCfg.jsp" + paramStr);    }       
    else if(sel.equals("15")){ //18
        response.sendRedirect(EMASReport + "EMAS218_PMCSCfg.jsp" + paramStr); }       
    else if(sel.equals("16")){ //19
        response.sendRedirect(EMASReport + "EMAS219_FELSCfg.jsp" + paramStr); }       
    else if(sel.equals("17")){ //20
        response.sendRedirect(EMASReport + "EMAS220_TrfAlertCfg.jsp" + paramStr); }       

    else if(sel.equals("18")){ //24
        response.sendRedirect(EMASReport + "EMAS24_VolCfg.jsp" + paramStr); }

    else if(sel.equals("19")){ //26	
        response.sendRedirect(EMASReport + "EMAS222_LtmResCfg.jsp" + paramStr);}
    else if(sel.equals("20")){ //27	
        response.sendRedirect(EMASReport + "EMAS223_LtmAllCfg.jsp" + paramStr);}
    
    else if(sel.equals("21")){ //6
        response.sendRedirect(EMASReport + "EMAS206_TunLateCaseCfg.jsp" + paramStr);  }  
    else if(sel.equals("22")){ //8
        response.sendRedirect(EMASReport + "EMAS208_SttCalCfg.jsp" + paramStr);   } 
    else if(sel.equals("23")){ //11
        response.sendRedirect(EMASReport + "EMAS211_TunCrewCfg.jsp" + paramStr);  } 
    else if(sel.equals("24")){ //21
        response.sendRedirect(EMASReport + "EMAS221_ITEquipFault.jsp" + paramStr);    }
    else if(sel.equals("25")){ //25
        response.sendRedirect(EMASReport + "EMAS25_FCTOpCfg.jsp" + paramStr); }
        
    //else if(sel.equals("22")){
    //  response.sendRedirect(EMASReport + "EMAS221_ITEquipFault.jsp");  }
    //else if(sel.equals("23")){
    //  response.sendRedirect(EMASReport + "EMAS221_ITEquipFault.jsp");  }
%>
</BODY>
</HTML>