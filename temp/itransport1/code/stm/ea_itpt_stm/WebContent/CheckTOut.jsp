<HTML>
<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	//top.document.location = "<%=STATweb%>CheckNull.jsp?Type=POPUP";
}
</script>

<BODY BGCOLOR="#CCCCFF">
<%
	String deptId = (String) session.getAttribute("deptId"); 
        if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp?Type=1");
	
	}
%>

</BODY>
</HTML>
