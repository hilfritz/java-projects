<%@ page language="java" import="itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   //String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+request.getParameter("rptType");
%>

<HTML>
    
    <HEAD>
        <META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch RDSEU Level 1 Page</title>
        <base target="main">
        <%@ include file="../webaddress.jsp"%>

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
                response.sendRedirect(D00003rs + "RDSEU701_ExWayCfg.jsp" + paramStr);
            }
            else if(sel.equals("2")){
                response.sendRedirect(D00003rs + "RDSEU702_RdDetSearchBy.jsp" + paramStr);
            }

            else if(sel.equals("3")){
                response.sendRedirect(D00003rs + "RDSEU_AutoCountCfg.jsp" + paramStr);
            }

            else if(sel.equals("4")){
                response.sendRedirect(D00003rs + "RDSEU703_AccRecordSearchBy.jsp" + paramStr);
            } 

            else if(sel.equals("5")){
                response.sendRedirect(D00003rs + "RDSEU701_ArtRdCfg.jsp" + paramStr);
            }	

            else if(sel.equals("6")){
                response.sendRedirect(D00003rs + "RDSEU701_EACfg.jsp" + paramStr);
            }
    %>

    </BODY>
    
</HTML>
