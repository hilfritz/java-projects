<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route List version</title>
<%@ page language="java" import="java.sql.*,java.util.Date, oracle.sql.STRUCT, java.math.BigDecimal, oracle.sql.ARRAY,oracle.jdbc.OracleResultSet" %>

</head>

<%@ page language="java" import="java.sql.*,itpt.stm.*, java.io.*, java.util.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<%@ include file="webspecifics.jsp"%>

<%
	String ReportName= request.getParameter("ReportName");
	String ReportVer = request.getParameter("ReportVer");
	String LatestVer = request.getParameter("LatestVer");
%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}

function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popCfgSaved(AlertMsg){
	alert(AlertMsg);
	document.location="<%=STATweb%>EditCfg.jsp?ReportName=<%=ReportName%>";
}
</script>

<body leftmargin="20" bgcolor="#CCCCFF">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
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

	String sql="";
	int	i, j, found;
	int totalCfgRouteGroup=0, totalAllRouteGroup=0;
	
	String routeGrp;
	
	String CfgRouteGrp[];
	String AllRouteGrp[];
	String temp="";
	PreparedStatement ps1=null;

	
	CfgRouteGrp = new String[50];
	AllRouteGrp = new String[50];
	
	for(i=0; i<50; i++){
		CfgRouteGrp[i] = "";
		AllRouteGrp[i] = "";
	}

	/************************************************************************/
	
		out.println("Report: " + ReportName + " - Version: " + ReportVer + "<br>");
	
	/************** Get route group information from configure file ********************/
		sql = "SELECT DISTINCT substr(filename,1,(instr(filename,'-'))-1) filename1 FROM dbo.TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
		sql = sql.concat(ReportName);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(ReportVer);
			
		i = 0;
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						routeGrp= MYdboBean.getStrColumn("filename1");
						CfgRouteGrp[i++] = routeGrp;
						
					}
					totalCfgRouteGroup = i;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

		for(i=0; i<totalCfgRouteGroup; i++){
			//out.println("file: " + CfgRouteGrp[i] + "<br>");
		}
	/**************************************************************************************/

	/************** Get All route group information ********************/
		sql = "SELECT DISTINCT ROUTE_GROUP from dbo.ROUTE_LINK_MAPPING";
			
		i = 0;
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						routeGrp= MYdboBean.getStrColumn("ROUTE_GROUP");
						AllRouteGrp[i++] = routeGrp;
						
					}
					totalAllRouteGroup = i;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

		for(i=0; i<totalAllRouteGroup; i++){
			found = 0;
			for(j=0; j<totalCfgRouteGroup; j++){
				if(AllRouteGrp[i].equals(CfgRouteGrp[j]))	found = 1;
			}
			if(found == 0){
				out.println(AllRouteGrp[i] + "<br>");
			}
		}
	/**************************************************************************************/

	
	}
%>

<script>popCfgSaved('Configuration File Saved!!')</script>

</body>
</html>
