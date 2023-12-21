<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Test GLIDE Phase Diagram</title>
</head>

<%@ page language="java" import="TrafManage.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="TrafManage.DboBean"></jsp:useBean>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "Template.html";
}

</script>

<body bgcolor="#CCCCFF">

<%
	String siteID;
        String strCount = "";
	siteID = request.getParameter("SelSite");
	out.println("Site: " + siteID + "<br>");

	String sql;
	sql = "SELECT DISTINCT PH_NAME FROM PHASE_SIGNAL WHERE SITE_ID=".concat(siteID);

	MYdboBean.setSQLQuery(sql);	// prepare sql
	try{
		MYdboBean.makeConnection();												// connect
		if(MYdboBean.checkStatement()){											// create stmt
			if(MYdboBean.RunQuery()){											// exe. query, get rs
				while(MYdboBean.getNextRec()){									// while get net rec
				%>									
					<option><%=MYdboBean.getStrColumn("EWAY_LAB")%></option>
				<%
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

	//strCount = countPH + "";
	session.setAttribute("siteid", siteID);
	//session.setAttribute("totalph", strCount);
	//session.setAttribute("arminfo", ArmInfoPHA);
%>

<meta http-equiv=refresh content=1;url="ShowGLIDEJunc.htm">


</body>

</html>
