<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>
<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Phase&nbsp; Version</title>
</head>
<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}
</script>

<body leftmargin="20" bgcolor="#CCCCFF">
<%	
	String routeFile= request.getParameter("RouteFile");	
	String routeVer = request.getParameter("RouteVer");

	session.setAttribute("filename", routeFile);
	session.setAttribute("routever", routeVer);

	response.sendRedirect(STATweb + "EditRphVer.jsp");

%>

</body>
</html>
