<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route List version</title>
<%@ page language="java" import="java.sql.*,java.util.Date, oracle.sql.STRUCT, java.math.BigDecimal, oracle.sql.ARRAY,oracle.jdbc.OracleResultSet" %>

</head>

<%@ include file="webspecifics.jsp"%>

<script Javscrip>
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	
}

function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<%@ page language="java" import="java.sql.*,itpt.stm.*, java.io.*, java.util.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<body leftmargin="20" bgcolor="#CCCCFF">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect("NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popMsg('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{	

	String sql="";
	String strq="";
	String myver="";
	String temp="";
	String chk="";
	int	i, count=0;
	int iv=0;
	String latestver="";
	String strredirect="";
		
	String ReportName= request.getParameter("ReportName");
	String ReportVer = request.getParameter("ReportVer");
	String RouteGroup= request.getParameter("RphGrpName");	
	String RphGrpVer = request.getParameter("RphGrpVer");	

	java.util.Calendar currcal = java.util.Calendar.getInstance();
	int currDay = currcal.get(currcal.DAY_OF_MONTH);
	int currMon = currcal.get(currcal.MONTH);
	int currYer = currcal.get(currcal.YEAR);
	currMon = currMon + 1;

	String tempday="";
	String tempmon="";
	String updatedate="";

	if(currMon < 10)	tempmon="0";
	tempmon = tempmon.concat("" + currMon);

	if(currDay < 10)	tempday="0";
	tempday = tempday.concat("" + currDay);

	updatedate = tempday;
	updatedate = updatedate.concat("/");
	updatedate = updatedate.concat("" + tempmon);
	updatedate = updatedate.concat("/");
	updatedate = updatedate.concat("" + currYer);
	
		
	try{
		MYdboBean.makeConnection();				
		PreparedStatement ps1=null;
		PreparedStatement ps2=null;
		ResultSet rs = null;

		try{
			// ********************* get latest version of configure file ************************** //
			sql = "SELECT VERSION FROM dbo.TM_CONFIG_DATA where reportname='";
			sql = sql.concat(ReportName);
			sql = sql.concat("'");

			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){
						myver = MYdboBean.getStrColumn("VERSION");
					}					
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}

		latestver = "" + (Integer.parseInt(myver) + 1);
		out.println("LatestVer: " + latestver + "<br>");
		
		try{
			// ********************* insert new row into db ************************** //
			temp = "(select route_file from dbo.TM_CONFIG_DATA where reportname='";
			temp = temp.concat(ReportName);
			temp = temp.concat("' AND VERSION=");
			temp = temp.concat(ReportVer);
			temp = temp.concat(")");

			sql = "insert into dbo.TM_CONFIG_DATA (REPORTNAME,VERSION,UPDATE_DATE,ROUTE_FILE) VALUES('";
			sql = sql.concat(ReportName);
			sql = sql.concat("', ");
			sql = sql.concat(latestver);
			sql = sql.concat(", to_date('");
			sql = sql.concat(updatedate);
			sql = sql.concat("','DD/MM/YYYY'), ");
			sql = sql.concat(temp);
			sql = sql.concat(")");
	
			ps1 = MYdboBean.getps(sql);
			ps1.executeUpdate();
			out.println("ps1: " + sql + "<br>");
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
	

		try{
			// ********************* insert new row inth db ************************** //
			sql = "update table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
			sql = sql.concat(ReportName);
			sql = sql.concat("' AND VERSION=");
			sql	= sql.concat(latestver);
			sql = sql.concat(") set file_ver=");
			sql = sql.concat(RphGrpVer);
			sql = sql.concat(" where filename like '");
			sql = sql.concat(RouteGroup);
			sql = sql.concat("-%'");
			
			ps2 = MYdboBean.getps(sql);
			ps2.executeUpdate();
			
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
	
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popAlert('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();

	strredirect = STATweb + "EditCfg.jsp?ReportName=";
	strredirect = strredirect.concat(ReportName);
		
	response.sendRedirect(strredirect);
	}
%>
</body>
</html>
