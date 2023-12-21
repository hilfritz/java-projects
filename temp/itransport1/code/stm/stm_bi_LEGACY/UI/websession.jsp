<%-- 
    Document    : websession.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    History     : 

    Date           User        Comments
    15.05.2012      HT         Configures all session for the STM  
                                includes checking of the user
    29.05.2012      HT         Added Logger4j
--%>

<%@ page language="java" 
         import="oracle.sql.*, 
                 itpt.stm.utils.*, 
                 java.sql.*, java.lang.*,
                 itpt.stm.constants.*,
                 itpt.stm.dao.entity.*,
                 com.jspsmart.upload.*, 
                 java.text.*, java.io.*,
                 java.util.*, itpt.stm.*,
                 org.apache.commons.logging.*,
                 itpt.stm.constants.basecode.*,
                 itpt.stm.dao.vo.*,itpt.stm.dao.*, 
                 itpt.stm.commons.dao.hibernate.*,
                 java.math.BigDecimal, oracle.jdbc.*,
                 org.apache.commons.lang.StringUtils" %>

<%! String gKey = ""; %>

<%
   /* Checks for the User Session */
   SessionUtil sessionUtil = SessionUtil.getInstance();
   
   sessionUtil.setHttpResponse(response);
   
   sessionUtil.setHttpRequest(request);
   
   if (!sessionUtil.checkValidSession()){
     return;
   }

   /* Request for the report type*/
   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   
   String paramStr = "?rptType="+rptType;
%>

