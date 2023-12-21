<%@ page language="java" import="java.util.Date, 
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil" %>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>
<%
	String ReportName = (request.getParameter("ReportName") != null)?request.getParameter("ReportName"): "";
	String ReportVer  = (request.getParameter("ReportVer") !=null)? request.getParameter("ReportVer") : "-1";
	String LatestVer= request.getParameter("LatestVer");
	String DelRouteFile = (request.getParameter("DelRouteFile")!=null) ? request.getParameter("DelRouteFile"): "";
	String DelRouteVer= (request.getParameter("DelRouteVer") != null)?request.getParameter("DelRouteVer"):"-1";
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
	document.location="<%=STATweb%>ShowCfgRoute.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>";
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

//delete from table(select route_file from dbo.TM_CONFIG_DATA where reportname='ERP TRIGGER' AND VERSION=3)
//where filename='phase2A-7' and file_ver=1

		sql = "delete from table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
		sql = sql.concat(ReportName);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(ReportVer);
		sql = sql.concat(") where filename='");
		sql = sql.concat(DelRouteFile);
		sql = sql.concat("' and file_ver=");
		sql = sql.concat(DelRouteVer);

		out.println("sql: " + sql + "<br>");
		
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();
			//out.println("<br>connected<br>");
			if(MYdboBean.checkStatement()){	
				//out.println("<br>statement checked<br>");
		//		MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
				//out.println("<br>run query<br>");
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
		//out.println("Route file deleted!!");
%>
<script>popMsg('Route file deleted!!')</script>

</font>
</body>

</html>

