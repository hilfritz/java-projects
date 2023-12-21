<html>
<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>uploadtm.jsp";
}

function ConfirmUpload(msg){
	if(confirm(msg) != true){
		document.location="<%=STATweb%>uploadtm.jsp";
	}
}

</script>

<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Travel Time File Uploaded</H1>
<HR>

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

	String sql="";
	String DataFile = request.getParameter("DataFile");
	String RouteFile = request.getParameter("RouteFile");
	String SurveyDate = request.getParameter("SurveyDate");
	String OKstatus = request.getParameter("OKstatus");

	if(!OKstatus.equals("Cancel")){
		try{
			MYdboBean.makeConnection();				
			sql = "delete from dbo.TM_TRAVEL_TIME where to_char(SURVEY_DATE, 'DD/MM/YYYY') ='";
			sql = sql.concat(SurveyDate);
			sql = sql.concat("'");
			MYdboBean.setSQLQuery(sql);
			if(MYdboBean.checkStatement()){	
			//	MYdboBean.RunQuery();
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
		redstr = redstr.concat("ExtractTravel.jsp?DataFile=");
		redstr = redstr.concat(DataFile);
		if(RouteFile.length() > 3){
			redstr = redstr.concat("&RouteFile=");
			redstr = redstr.concat(RouteFile);
		}
		redstr = redstr.concat("&SurveyDate=");
		redstr = redstr.concat(SurveyDate);
		redstr = redstr.concat("&OKstatus=OK");
		response.sendRedirect(redstr);
		//out.println("redstr: " + redstr + "<br>");
	}
	else{
		response.sendRedirect(STATweb + "uploadtm.jsp");
	}
	}
%>

</body>
</html>
