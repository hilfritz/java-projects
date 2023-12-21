<%@ page language="java" 
         import="java.util.*, java.text.*
                itransport.stm.constants.basecode.FunctionTypeCode,
                itransport.stm.DboBean,
                itransport.stm.utils.SessionUtil,
                itransport.stm.constants.basecode.AccessLevelCode" %>

<%

   SessionUtil sessionUtil = SessionUtil.getInstance();

   sessionUtil.setHttpResponse(response);
   
   sessionUtil.setHttpRequest(request);

   /* Check Session */
   if (!sessionUtil.checkValidSession())
     return;
   
   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   
   String paramStr = "?rptType="+rptType;
   
%>

