<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Select LOS Level version</title>
</head>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#CCFFFF">
<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TEWG")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{
%>
<p><b><font face="Bookman Old Style" size="3" color="#6600CC">Select LOS Level version </font><br>

<form name="EditLOSfrm" method="GET" action="<%=STATweb%>EditLOSInfo.jsp">
  <table border="1" cellpadding="0" cellspacing="0" width="250" bordercolor="#990000">
    <tr>
      <td bgcolor="#000080" width="250" align="center">
        <p><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Version</font></b></td>
    </tr>
	<tr>
      

	<td bgcolor="#CCFFCC" width="250" align="center"><select size="1" name="SelVer">
	<option>0</option>
	<% 
	String curveType = request.getParameter("Type");
	String sql="";
	String filever="";
	int latestver=0;
	
	//if(curveType.equals("Eway")){
		sql = "SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='ARTERIAL'";
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						filever = MYdboBean.getStrColumn("VERSION");
						%>
						<option><%=filever%></option>
						<%
					}
					if(filever != null)		latestver = Integer.parseInt(filever)+1;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();	
	//}
	%>
	</select></td></tr>
	<tr>
		<td bgcolor="#C0C0C0" width="250" align="center">
        <p><input type="hidden" name="Type" value="ARTERIAL">
			<input type="hidden" name="LatestVer" value="<%=latestver%>">
			<input type="hidden" name="SelectedVer" value="EditLOSfrm.SelVer.value">
		<input type="submit" value="OK"></td>
    </tr>
	</table>
</form>
<%
	}
%>

</body>

</html>

