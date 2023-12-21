<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route List version</title>
<%@ page language="java" import="java.sql.*,java.util.Date, oracle.sql.STRUCT, java.math.BigDecimal, oracle.sql.ARRAY,oracle.jdbc.OracleResultSet" %>

</head>

<%@ page language="java" import="java.sql.*,itransport.stm.*, java.io.*, java.util.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<%@ include file="webaddress.jsp"%>

<%
	String ReportName= request.getParameter("ReportName");
	String ReportVer = request.getParameter("ReportVer");
	String LatestVer = request.getParameter("LatestVer");
	String RouteGrp = request.getParameter("SelRouteGrp");
	String routeFile="", routeVer="", routeDesc="";
	String sql="";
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

<body leftmargin="20" bgcolor="#FFFFCC">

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
	%>

<p><b><font face="Times New Roman" size="5" color="#FF0000">Traffic Management
-</font><font face="Times New Roman" size="5" color="#FF9999"> Edit Configuration File : <%=ReportName%> - Version: <%=ReportVer%></font></p>

<%
	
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
	
		//out.println("Report: " + ReportName + " - Version: " + ReportVer + "<br>");
	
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
		/**************************************************************************************/

		// only allowed user to select route groups not belongs to current config file 
		%>
		<form name="SelCfgRouteGrpFrm" method="POST" action="<%=STATweb%>SelCfgRouteFile.jsp">
		<p><b><font color="#6600CC">Select a Route Group</font></b> <select size="1" name="SelRouteGrp">
		<option>Select</option>
		<%
		for(i=0; i<totalAllRouteGroup; i++){
			found = 0;
			for(j=0; j<totalCfgRouteGroup; j++){
				if(AllRouteGrp[i].equals(CfgRouteGrp[j]))	found = 1;
			}
			if(found == 0){
			%>
				<option><%=AllRouteGrp[i]%></option>
			<%
			}
		}
			%>
		</select>		
		<input type="hidden" value="<%=ReportName%>" name="ReportName">
		<input type="hidden" value="<%=ReportVer%>" name="ReportVer">
		<input type="hidden" value="<%=LatestVer%>" name="LatestVer">
		<input type="submit" value="Submit" name="B1"></p>
		</form>
	<%
	
	}
%>

<HR>
<font face="Times New Roman" size="5" color="#FF9999"> Selected Route Group : <%=RouteGrp%></font>

	<form name="SelCfgRouteFileFrm" method="GET" action="<%=STATweb%>AddCfgRouteFile1.jsp">
		<p><b><font color="#6600CC">Select a Route File (Filename * Version * Description)</font></b><br> <select size="10" name="SelRouteFile" multiple>
		<%
			sql = "SELECT * FROM dbo.ROUTE_LINK_MAPPING where ROUTE_GROUP='" ;
			sql = sql.concat(RouteGrp);
			sql = sql.concat("' order by Filename, Version");
						
			MYdboBean.setSQLQuery(sql);	
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){									
							routeFile= MYdboBean.getStrColumn("FILENAME");
							routeVer = MYdboBean.getStrColumn("VERSION");
							routeDesc= MYdboBean.getStrColumn("ROUTE_DESC");
							%>
								<option value="<%=routeFile%>*<%=routeVer%>"><%=routeFile%> * <%=routeVer%> * <%=routeDesc%></option>
							<%
						}
						
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popAlert('Access database error!!')</script>
				<%
			}
			MYdboBean.takeDown();	
		
		%>
		</select>	<br>	
		<input type="hidden" value="<%=ReportName%>" name="ReportName">
		<input type="hidden" value="<%=ReportVer%>" name="ReportVer">
		<input type="hidden" value="<%=LatestVer%>" name="LatestVer">
		<input type="submit" value="Submit" name="B1"></p>
		</form>
</body>
</html>