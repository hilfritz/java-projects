<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Phase&nbsp; Version</title>
</head>

<%@ include file="webspecifics.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<body leftmargin="20" bgcolor="#CCCCFF">
<%	
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{	
		String routeGroup= request.getParameter("RouteGroup");	
		String routever = request.getParameter("Ver");

	String filename = "";
	String routegroup= "";
	String routedir = "";
	String lastdate = "";
	String routedesc="";
	
	filename = request.getParameter("filename");	
	routegroup = request.getParameter("routegroup");
	routedir = request.getParameter("routedir");	
	lastdate = request.getParameter("lastdate");
	routedesc = request.getParameter("routedesc");
	routever = request.getParameter("routever");

	session.setAttribute("filename", filename);
	session.setAttribute("routegroup", routegroup);
	session.setAttribute("routedir", routedir);
	session.setAttribute("lastdate", lastdate);
	session.setAttribute("routedesc", routedesc);
	session.setAttribute("routever", routever);

	response.sendRedirect(STATweb + "EditRphVer.html");

	}
%>



</body>
</html>
