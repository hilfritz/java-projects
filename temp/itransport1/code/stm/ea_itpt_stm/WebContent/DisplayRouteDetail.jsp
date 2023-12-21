<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>TRAFFIC MANAGEMENT - Travel Time (fixed route)</title>
</head>

<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}
</script>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
<%
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){

		String rdver=request.getParameter("SelVer");
		String update=request.getParameter("Update");
%>

<p><b><font color="#2e4057" size="3" face="Arial">TRAFFIC MANAGEMENT - Travel Time (fixed route)</font></b></p>
<p><font face="Bookman Old Style" size="2" color="#FF3300">Route Detail Report
Version : <%=rdver%></font></p>

<table border="1" width="100%">
  <tr>
    <td width="5%" align="center" bgcolor="#000000"><font face="Bookman Old Style" color="#FFFFFF"><b><small>Serial
      No.</small></b></font></td>
    <td width="5%" align="center" bgcolor="#000000"><font face="Bookman Old Style" color="#FFFFFF"><b><small>Route No.</small></b></font></td>
    <td width="75%" align="center" bgcolor="#000000"><font face="Bookman Old Style" color="#FFFFFF"><b><small>Route Description</small></b></font></td>
    <td width="15%" align="center" bgcolor="#000000"><font face="Bookman Old Style" color="#FFFFFF"><b><small>Category</small></b></font></td>
  </tr>

<%
	int i=1;
	String s_no="";
	String route_no="";
	String route_desc="";
	String category="";
	String sql="";

	sql = "SELECT * FROM dbo.ROUTE_DETAILS where VERSION=";
	sql = sql.concat(rdver);
	sql = sql.concat(" order by S_NO");

	MYdboBean.setSQLQuery(sql);	// prepare sql
	try{
		MYdboBean.makeConnection();												// connect
		if(MYdboBean.checkStatement()){											// create stmt
			if(MYdboBean.RunQuery()){											// exe. query, get rs
				while(MYdboBean.getNextRec()){									// while get net rec
					s_no = MYdboBean.getStrColumn("S_NO");
					route_no = MYdboBean.getStrColumn("ROUTE_NO");
					route_desc = MYdboBean.getStrColumn("ROUTE_DESC");
					category = MYdboBean.getStrColumn("CATEGORY");
					if(i == 1){
					%>
						<tr><td width="5%" align="center" bgcolor="#FFFFCC"><%=s_no%></td>
						<td width="5%" bgcolor="#FFFFCC"><%=route_no%></td>
					    <td width="75%" bgcolor="#FFFFCC"><%=route_desc%></td>
					    <td width="15%" bgcolor="#FFFFCC"><%=category%></td>
						</tr>		
					<%
						i = 2;
					}
					else{
					%>
						<tr><td width="5%" align="center" bgcolor="#FFFFFF"><%=s_no%></td>
						<td width="5%" bgcolor="#FFFFFF"><%=route_no%></td>
					    <td width="75%" bgcolor="#FFFFFF"><%=route_desc%></td>
					    <td width="15%" bgcolor="#FFFFFF"><%=category%></td>
						</tr>
					<%
						i = 1;
					}
				}// while(MYdboBean.getNextRec()){	
			}// if(MYdboBean.RunQuery()){
		}// if(MYdboBean.checkStatement()){	
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();
%>

</table>
<p>&nbsp;</p>

<p>&nbsp;</p>
<%
	}
	else{
%>
	<script>popMsg('Request denied!!')</script>
<%
	}
%>
</body>

</html>
