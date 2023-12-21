<html>
<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>uploadglide.jsp";
}

</script>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Glide File Uploaded</H1>
<HR>

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("GLIDE")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	String sql="";
	String strFilename= request.getParameter("Filename");
	String strRepDate = request.getParameter("RepDate");
	String OKstatus = request.getParameter("OKstatus");

	out.println("Rep date: " + strRepDate + "<br>");
	out.println("Filename: " + strFilename + "<br>");
	
	if(!OKstatus.equals("Cancel")){
		try{
			MYdboBean.makeConnection();				
			sql = "delete from dbo.GLIDE_DAILY_FAULTS where to_char(REP_DATE, 'DD/MM/YY') ='";
			sql = sql.concat(strRepDate);
			sql = sql.concat("'");
			MYdboBean.setSQLQuery(sql);
			if(MYdboBean.checkStatement()){	
		//		MYdboBean.RunQuery();

				MYdboBean.RunUpdate();
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
			<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
		String redstr = "";
		redstr = STATweb;
		redstr = redstr.concat("ExtractGlide.jsp?RepDate=");
		redstr = redstr.concat(strRepDate);
		redstr = redstr.concat("&Filename=");
		redstr = redstr.concat(strFilename);
		redstr = redstr.concat("&OKstatus=OK");
		response.sendRedirect(redstr);
	}
	else{
		response.sendRedirect(STATweb + "uploadglide.jsp");
	}
	}
%>

</body>
</html>
