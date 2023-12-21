<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>

<%
	String routeFile = request.getParameter("RouteFile");
	String routeVer  = request.getParameter("RouteVer");
	String routeGroup= request.getParameter("RouteGroup");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Store Configured Performance Analysis Information Page</title>
<head>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}

function popMsg(msg){
	alert(msg);
	document.location = "<%=STATweb%>ShowRouteFile.jsp?SelRouteGroup=<%=routeGroup%>";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#CCFFFF">

<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{*/
		String sql="";

		sql = "delete From dbo.ROUTE_LINK_MAPPING where FILENAME='";
		if (routeFile != null)
		{
			sql = sql.concat(routeFile);
		}
		sql = sql.concat("' AND VERSION=");
		if (routeVer != null)
		{
			sql = sql.concat(routeVer);
		}
		else
		{
			//modified by suharman 5/10/2011
			sql = sql.concat("-1");
		}

		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
			//	MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
	%>
		<script>popMsg('Route file deleted!!')</script>

</font>
</body>

</html>

