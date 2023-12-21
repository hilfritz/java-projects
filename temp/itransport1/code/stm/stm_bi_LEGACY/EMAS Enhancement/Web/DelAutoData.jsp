<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<html>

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
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))&&(!deptId.equals("CONT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	String sql="";
	String strFilename = request.getParameter("File");
	String StartRec = request.getParameter("SREC");
	String StopRec = request.getParameter("EREC");
	String SiteID = request.getParameter("SITEID");
	String OKstatus = request.getParameter("OKstatus");

	if(!OKstatus.equals("Cancel")){
		try{
			MYdboBean.makeConnection();				
			sql = "delete from dbo.TM_SURVEY_CLASS where SITE_ID='";
			sql = sql.concat(SiteID);
			sql = sql.concat("' AND STARTREC='");
			sql = sql.concat(StartRec);
			sql = sql.concat("' AND STOPREC='");
			sql = sql.concat(StopRec);
			sql = sql.concat("'");
			//out.println("sql = " + sql + "<br");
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
		redstr = redstr.concat("ExtractAuto.jsp?File=");
		redstr = redstr.concat(strFilename);
		response.sendRedirect(redstr);
	}
	else{
		if(deptId.equals("CONT"))
			response.sendRedirect(STATweb + "ContUploadList.jsp");
		else
			response.sendRedirect(STATweb + "uploadtm.jsp");
	}
	}
%>

</body>
</html>
