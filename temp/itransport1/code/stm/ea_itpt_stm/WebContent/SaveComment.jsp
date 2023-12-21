<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Save Major Activity and Events Comments Page</title>

<script>
function closethis(){
	alert('Comment updated');
	window.close();
}
</script>
</head>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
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
		int found = 0;
		String strsql="";
		String yyyymm=request.getParameter("yyyymm");
		String major=request.getParameter("MajorComment");
		String event=request.getParameter("EventComment");
		
		strsql = "SELECT * FROM dbo.EMAS24_COMMENTS WHERE YYYYMM='";
		strsql = strsql.concat(yyyymm);
		strsql = strsql.concat("'");

		MYdboBean.setSQLQuery(strsql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					if(MYdboBean.getNextRec()){									// while get net rec
						found = 1;
					}
				}
			}
		
			if(found == 1){
				strsql = "update dbo.EMAS24_COMMENTS SET MAJOR_ACTIVITY='";
				strsql = strsql.concat(major);
				strsql = strsql.concat("', EVENT='");
				strsql = strsql.concat(event);
				strsql = strsql.concat("' WHERE YYYYMM='");
				strsql = strsql.concat(yyyymm);
				strsql = strsql.concat("'");
				//out.println("sql: " + strsql + "<br>");
			}
			else{
				strsql = "insert into dbo.EMAS24_COMMENTS (YYYYMM,MAJOR_ACTIVITY,EVENT) Values('";
				strsql = strsql.concat(yyyymm);
				strsql = strsql.concat("', '");
				strsql = strsql.concat(major);
				strsql = strsql.concat("', '");
				strsql = strsql.concat(event);
				strsql = strsql.concat("')");
				//out.println("sql: " + strsql + "<br>");
			}
		
			MYdboBean.setSQLQuery(strsql);
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					MYdboBean.getNextRec();									// while get net rec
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

<p><b><font face="Bookman Old Style" size="3" color="#FF3300">Comments updated !! </font><br>

<script>closethis()</script>
<%
	}
%>

</body>

</html>



