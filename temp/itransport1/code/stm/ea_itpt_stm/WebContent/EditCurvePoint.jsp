<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Edit curve point</title>

<script>
function cancelEdit(){
	window.close();
}
</script>
</head>

<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

<body bgcolor="#CCCCFF">

<script language="JavaScript">
	var queryString="";
	queryString = location.search;
	//document.write ("query: " + queryString + "<br>");
</script>

<%
	String selVer = request.getParameter("SelVer");
	String selType= request.getParameter("Type");
	String latestVer = request.getParameter("LatestVer");
%>

<p><b><font face="Bookman Old Style" size="3" color="#008080">Type: <%=selType%> - Curve point version: <%=selVer%> </font><br>

<%
	Connection myConn=null;
	Statement stmt=null;
	PreparedStatement ps=null;
	ResultSet rs=null;
	String showstr="";
	String sql="";
	String filever="";
	String S_No="";
	String FLAG="";
	String ptX="";
	String ptY="";
	String ptStr="";
	int	start=0;

	if(!(selVer.equals("0"))){
		sql = "SELECT * FROM dbo.TEWG_CURVE where SYSTEM='";
		sql = sql.concat(selType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(selVer);
		sql = sql.concat(" order by Y DESC");
	
		smDboBean.setmyPhaseSQLQuery(sql);
		smDboBean.makeConnection();
		if(smDboBean.getPhase()){
			while(smDboBean.getNextPhase()){
				if(smDboBean.getColumn("SYSTEM").equals(selType)){
					S_No = smDboBean.getColumn("S_No");
					FLAG = smDboBean.getColumn("FLAG");
					ptX	 = smDboBean.getColumn("X");
					ptY	 = smDboBean.getColumn("Y");
					if(start != 0){
						ptStr=ptStr.concat(",");
					}
					else{
						start = 1;
					}
					if(FLAG.equals("0")){}
					else{
						ptStr=ptStr.concat(FLAG);
					}
					ptStr=ptStr.concat("(");
					ptStr=ptStr.concat(ptX);
					ptStr=ptStr.concat(",");
					ptStr=ptStr.concat(ptY);
					ptStr=ptStr.concat(")");
				}
			}

			smDboBean.takeDown();	
		}
	}

%>

<form name="EditRphListfrm" method="POST" action="StoreCurvePoint.jsp">
  <table border="1" width="100%">
  <tr>
    <td width="100%">
      <p align="center"><font face="Bookman Old Style" size="3" color="#800080"><b>LOS
      Speed-Traffic Flow Curve For Expressways Curve points (x1,
      y1),(x2,y2),....</b></font></td>
  </tr>
  <tr>
    <td width="100%"><input type="text" name="Curve" size="141" value="<%=ptStr%>"></td>
  </tr>
  <tr>
    <td width="100%">
      <p align="center">
	  <input type="hidden" name="Type" value="<%=selType%>">
	  <input type="hidden" name="SelVer" value="<%=selVer%>">
	  <input type="hidden" name="LatestVer" value="<%=latestVer%>">
	  <input type="button" name="c1" value="Cancel" onclick="window.close()";>
	  <input type="submit" value="Submit" name="B1"></td>
  </tr>
</table>

</form>
</body>

</html>

