<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route List version</title>
<%@ page language="java" import="java.sql.*,java.util.Date, oracle.sql.STRUCT, java.math.BigDecimal, oracle.sql.ARRAY,oracle.jdbc.OracleResultSet,TrafManage.*" %>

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
	//document.location="ConfigList.jsp";
}

function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="Template.html";
}
</script>

<%@ page language="java" import="java.sql.*,itpt.stm.*, java.io.*, java.util.*" %>


<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<body leftmargin="20" bgcolor="#CCCCFF">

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
		<script>popMsg('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{	

	String strQS="";
	String mycfg="";
	String myver="";
	String chkchar="";
	String varName="";
	String varCount="";
	String selName="";
	String strredirect="";
	String sql="";
	String ReportName = "";
	String ReportVer = "";
	String RouteGroup="";
	String selver="";
	String latestver="";
	String temp="";
	int	i=1, j, endStr=0;
	int totroute=0;
	
	ReportName = request.getParameter("ReportName");
	ReportVer = request.getParameter("ReportVer");
	RouteGroup = request.getParameter("RphGrpName");
	selver = request.getParameter("RphGrpVer");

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
		MYdboBean.makeConnection();												// connect
		PreparedStatement ps=null;
		try{
			// ********************* get latest version of configure file ************************** //
			sql = "SELECT VERSION FROM dbo.TM_CONFIG_DATA where reportname='";
			sql = sql.concat(ReportName);
			sql = sql.concat("'");
			MYdboBean.setSQLQuery(sql);												// prepare sql
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						myver = MYdboBean.getStrColumn("VERSION");
					}
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		latestver = "" + (Integer.parseInt(myver) + 1);
		out.println("LatestVer: " + latestver + "<br>");
		// ********************* get latest version of configure file end ************************** //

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
		try{
			ps = MYdboBean.getps(sql);
			ps.executeUpdate();
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}

		// ********************* insert new row inth db ************************** //
		sql = "update table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
		sql = sql.concat(ReportName);
		sql = sql.concat("', AND VERSION=");
		sql = sql.concat(latestver);
		sql = sql.concat(") set file_ver=");
		sql = sql.concat(selver);
		sql = sql.concat(" where filename like '");
		sql = sql.concat(RouteGroup);
		sql = sql.concat("-%'");
	
		try{
			ps = MYdboBean.getps(sql);
			ps.executeUpdate();
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}

	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();


	/*String ReportName= request.getParameter("ReportName");
		String ReportVer = request.getParameter("RpVer");
		String RouteGroup= request.getParameter("RphGrpFile");	
		String RphGrpVer = request.getParameter("Ver");	
	*/
	
	
//		<meta http-equiv=refresh content=1;url="EditCfg.jsp?ReportName=<%=ReportName
%>
	<script>popAlert('Route List Updated !')</script>
	<meta http-equiv=refresh content=1;url="<%=STATweb%>ShowCfgVer.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>">
<%
	}
%>
</body>
</html>
