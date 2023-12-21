
<%@ include file="../websession.jsp"%>

<HTML>
    
    <HEAD>
        <META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch EMAS Arterial Level 1 Page</title>
        <base target="main">
        <%@ include file="../webaddress.jsp"%>
    </HEAD>

    <BODY>

        <%
            String redirectedPath = request.getParameter("Sel");

            if(redirectedPath.equals("1")){
                    response.sendRedirect(EAReport + "EA801_IRcfg.jsp" + paramStr);	
            }	
            else if(redirectedPath.equals("2")){
                    response.sendRedirect(EAReport + "EA802_TowServCfg.jsp" + paramStr);	
            }
            else if(redirectedPath.equals("3")){
                    response.sendRedirect(EAReport +  "EA803_OpsCfg.jsp" + paramStr);	
            }
            else if(redirectedPath.equals("4")){
                    response.sendRedirect(EAReport +  "EA804_LateCaseCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("5")){
                    response.sendRedirect(EAReport +  "EA805_StatusChgCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("6")){
                    response.sendRedirect(EAReport +  "EA806_CrewCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("7")){
                    response.sendRedirect(EAReport +  "EA807_BDownCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("8")){
                    response.sendRedirect(EAReport +  "EA808_AllAccCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("9")){
                    response.sendRedirect(EAReport +  "EA809_OpLogCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("10")){
                    response.sendRedirect(EAReport +  "EA810_HisIRCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("11")){
                    response.sendRedirect(EAReport +  "EA811_FELSCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("12")){
                    response.sendRedirect(EAReport +  "EA812_VolCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("13")){
                    response.sendRedirect(EAReport +  "EA813_LtmResCfg.jsp" + paramStr);
            }			
            else if(redirectedPath.equals("14")){
                    response.sendRedirect(EAReport +  "EA814_LtmAllCfg.jsp" + paramStr);	
            }		
            else if(redirectedPath.equals("15")){
                    response.sendRedirect(EAReport +  "EA815_PgsCfg.jsp" + paramStr);	
            }				
        %>
    </BODY>
    
</HTML>