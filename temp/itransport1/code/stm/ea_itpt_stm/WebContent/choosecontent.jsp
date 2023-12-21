<%@page import="itransport.stm.constants.StaticConstant, 
                itransport.stm.utils.SessionUtil" %>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>

<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" content="text/html">
<title>Content Page</title>
<%@ include file="webaddress.jsp" %>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
   /*String userId = "";
   String password = "";
   String deptId = "";
   String accLevel = "";*/

   //String userId = (String) stmSession.getAttribute("userId");
   //String password = (String) session.getAttribute("password"); 
   //String deptId = (String) session.getAttribute("deptId"); 
   //String accLevel = (String) session.getAttribute("accLevel"); 

	//out.println("userId: " + userId);

   /*//if(deptId == null)			response.sendRedirect(STATweb + "STATcontent.jsp"); //"LogOnFailed.html");
   if (deptId.equals("EMAS"))		    response.sendRedirect(STATweb + "/EMAScontent.jsp");
   else if (deptId.equals("EA"))		response.sendRedirect(STATweb + "/EAcontent.jsp");
   else if (deptId.equals("GLIDE"))		response.sendRedirect(STATweb + "/GLIDEcontent.jsp");
   else if (deptId.equals("ITSC"))		response.sendRedirect(STATweb + "/ITSCcontent.jsp");
   else if (deptId.equals("TP"))		response.sendRedirect(D00002tp + "TPcontent.jsp");
   else if (deptId.equals("TM"))		response.sendRedirect(STATweb + "/TMcontent.jsp");
   else if (deptId.equals("TEWG"))		response.sendRedirect(STATweb + "/TEWGcontent.jsp");
   else if (deptId.equals("STAT"))		response.sendRedirect(STATweb + "/STATcontent.jsp");
   else if (deptId.equals("CONT"))		response.sendRedirect(STATweb + "/CONTcontent.jsp");
   else if (deptId.equals("RDSEU"))     response.sendRedirect(D00003rs + "RDSEUcontent.jsp");*/

   response.sendRedirect(STATweb + "/STATcontent.jsp");

%>

</BODY>
</HTML>




