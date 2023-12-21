<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Edit Major Activity and Events Comments Page</title>

<script>
function cancelEdit(){
	window.close();
}
</script>
</head>

<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


<body bgcolor="#FFFFCC">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("EMAS")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{
		String strsql="";
		String yyyymm="";
		String major="";
		String event="";
		String yyyy = request.getParameter("SelYear");
		String mm = request.getParameter("SelMonth");

		/*java.util.Calendar currcal = java.util.Calendar.getInstance();
		int currMon = currcal.get(currcal.MONTH);
		int currYer = currcal.get(currcal.YEAR);
		currMon = currMon + 1;

		yyyymm = "" + currYer;
		yyyymm = yyyymm.concat("" + currMon);
		*/
		yyyymm = yyyy;
		yyyymm = yyyymm.concat(mm);

		out.println("Month: " + yyyymm + "<br>");

		String sql="";

		sql = "SELECT * FROM dbo.EMAS24_COMMENTS WHERE YYYYMM='";
		sql = sql.concat(yyyymm);
		sql = sql.concat("'");
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					if(MYdboBean.getNextRec()){									// while get net rec
						major = MYdboBean.getStrColumn("MAJOR_ACTIVITY");
						event = MYdboBean.getStrColumn("EVENT");	
					}
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
%>

<p><b><font face="Bookman Old Style" size="3" color="#FF3300">Edit comments for
Major Maintenance Activity and Events : </font><br>

<form name="EditCommentFrm" method="POST" action="<%=STATweb%>SaveComment.jsp">
<font face="Bookman Old Style" size="2" color="#000000">Comments for Major
Maintenance Activity: <br>
<%
	out.println("<textarea rows=8 name=MajorComment cols=108>" + major + "</textarea><br>");
%>
<br>
Comments for Event: <br>
<%
	out.println("<textarea rows=8 name=EventComment cols=108>" + event + "</textarea><br>");
%>
</font></b>
<input type="hidden" name="yyyymm" value="<%=yyyymm%>">
<input type="submit" value="Submit" name="B1">

</form>
<b><u><a href="<%=STATweb%>EditCommentCfg.jsp"><font face="Times New Roman" size="3" color="#800080">Back
to select another month</font></a></u></b>
<%
	}
%>

</body>

</html>



